package com.amag.easyquote.at.api.steps;

import com.amag.easyquote.at.api.entities.*;
import com.amag.easyquote.at.api.entities.discounts.Discount;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.amag.easyquote.at.utils.PropertiesHelper;
import com.amag.easyquote.at.utils.rest.GenericRESTHelper;
import com.amag.easyquote.at.utils.StringHelper;

import io.qameta.allure.internal.shadowed.jackson.core.JsonProcessingException;
import io.qameta.allure.internal.shadowed.jackson.databind.ObjectMapper;
import io.restassured.response.ValidatableResponse;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.BaseStream;

public class BaseSteps {

    private static final Logger logger = LoggerFactory.getLogger(BaseStream.class);
    public static ThreadLocal<User> currentUser = new ThreadLocal();
    public static ThreadLocal<String> currentPassword = new ThreadLocal();
    public static ThreadLocal<List<Company>> currentCompanies = ThreadLocal.withInitial(ArrayList::new);
    public static ThreadLocal<List<Contact>> currentContacts = ThreadLocal.withInitial(ArrayList::new);
    public static ThreadLocal<List<Customer>> currentCustomers = ThreadLocal.withInitial(ArrayList::new);
    public static ThreadLocal<List<Address>> currentAddresses = ThreadLocal.withInitial(ArrayList::new);
    public static ThreadLocal<List<Asset>> currentAssets = ThreadLocal.withInitial(ArrayList::new);
    public static ThreadLocal<List<Opportunity>> currentOpportunities = ThreadLocal.withInitial(ArrayList::new);
    public static ThreadLocal<List<Note>> currentNotes = ThreadLocal.withInitial(ArrayList::new);
    public static ThreadLocal<List<File>> currentDownloads = ThreadLocal.withInitial(ArrayList::new);
    public static ThreadLocal<List<Task>> currentTasks = ThreadLocal.withInitial(ArrayList::new);
    public static ThreadLocal<List<Appointment>> currentAppointments = ThreadLocal.withInitial(ArrayList::new);
    public static ThreadLocal<List<Attachment>> currentAttachments = ThreadLocal.withInitial(ArrayList::new);
    public static ThreadLocal<List<WWQuote>> currentWWQuotes = ThreadLocal.withInitial(ArrayList::new);
    public static ThreadLocal<List<Quote>> currentQuotes = ThreadLocal.withInitial(ArrayList::new);
    public static ThreadLocal<List<Discount>> currentDiscounts = ThreadLocal.withInitial(ArrayList::new);
    public static ThreadLocal<List<Margin>> currentMargins = ThreadLocal.withInitial(ArrayList::new);
    public static ThreadLocal<List<Vendor>> currentVendors = ThreadLocal.withInitial(ArrayList::new);
    public static ThreadLocal<List<Country>> currentCountries = ThreadLocal.withInitial(ArrayList::new);
    public static ThreadLocal<List<HashMap>> commonMails = new ThreadLocal<>();
    
    public static ThreadLocal<User> defaultUser= new ThreadLocal(){
        @Override
        public User initialValue() {
            return new User(
                    PropertiesHelper.getPropValueWithPlaceholder(PropertiesHelper.DEFAULT_USER_TEMPLATE_PROP_NAME,currentForkIndex),
                    PropertiesHelper.getPropValue(PropertiesHelper.DEFAULT_PASSWORD_PROP_NAME));
        }
    };
    
    public static ThreadLocal<HashMap<String, Object>> savedFiles = ThreadLocal.withInitial( HashMap::new );

    public static String defaultFork=(System.getProperty("defaultFork")==null)?"1":System.getProperty("defaultFork");

    //TODO: max number of threads controlled bellow
    public static String currentForkIndex=""+((System.getProperty("currentFork")!=null)?System.getProperty("currentFork"):((System.getProperty("org.gradle.test.worker")==null)?defaultFork:(Integer.parseInt(System.getProperty("org.gradle.test.worker"))%3+1)));
    public static ThreadLocal<ValidatableResponse> currentResponse = new ThreadLocal();
    public static User getCurrentUser() {
        return currentUsers.get().get(currentUsers.get().size() - 1);
    }
    public static  String commonCompanyName="AT Company "+BaseSteps.currentForkIndex;
    public static ThreadLocal<List<User>> currentUsers = new ThreadLocal() {
        protected Object initialValue() {
            return new ArrayList<User>();
        }
    };

    public static Asset getCurrentAsset() {
        return currentAssets.get().get(currentAssets.get().size() - 1);
    }
    public static Address getCurrentAddress() {
        return currentAddresses.get().get(currentAddresses.get().size() - 1);
    }
    public static Contact getCurrentContact() {
        return currentContacts.get().get(currentContacts.get().size() - 1);
    }
    public static Company getCurrentCompany() {
        return currentCompanies.get().get(currentCompanies.get().size() - 1);
    }
    public static Company getCurrentCustomer() {
        return currentCustomers.get().get(currentCustomers.get().size() - 1);
    }
    public static Margin getCurrentMargin() {
      return currentMargins.get().get(currentMargins.get().size() - 1);
    }
    public static Discount getCurrentDiscount() {
      return currentDiscounts.get().get(currentDiscounts.get().size() - 1);
    }
    public static Vendor getCurrentVendor() {
      return currentVendors.get().get(currentVendors.get().size() - 1);
    }
    public static Country getCurrentCountry() {
      return currentCountries.get().get(currentCountries.get().size() - 1);
    }
    public static Opportunity getCurrentOpportunity() {
        return (!currentOpportunities.get().isEmpty())?currentOpportunities.get().get(currentOpportunities.get().size() - 1):null;
    }

    public static Opportunity getCurrentWWQuote() {
        return (!currentWWQuotes.get().isEmpty())?currentWWQuotes.get().get(currentWWQuotes.get().size() - 1):null;
    }

    public static Opportunity getCurrentQuote() {
        return (!currentQuotes.get().isEmpty())?currentQuotes.get().get(currentQuotes.get().size() - 1):null;
    }
    public static String getDefaultUserToken() {
        return getDefaultUserToken(false);
    }

    public static String getDefaultUserToken(Boolean forcibly) {
        User user = defaultUser.get();
        if ((user.authToken == null) || (forcibly)) {
            user.authToken = null;
            try {
                user.authToken = getUserAuthToken(user);
            } catch (Throwable t) {
                if (t.getLocalizedMessage().contains("Expected status code <200> but was <429>.")) {
                    logger.warn("Too many requests submitted to API interface. Retrying one more time");
                    waitForTimeout(1);
                    user.authToken = getUserAuthToken(user);
                }
            }
            defaultUser.set(user);
        }
        return defaultUser.get().authToken;
    }
    public static BasicEntity getCurrentEntity(BasicEntity.BasicEntityTypeEnum entityType) {
        try {
            switch (entityType) {
                case ADDRESS:
                    return currentAddresses.get().get(currentAddresses.get().size() - 1);
                case ASSET:
                    return currentAssets.get().get(currentAssets.get().size() - 1);
                case CONTACT:
                    return currentContacts.get().get(currentContacts.get().size() - 1);
                case CUSTOMER:
                    return currentCustomers.get().get(currentCustomers.get().size() - 1);
                case OPPORTUNITY:
                    return currentOpportunities.get().get(currentOpportunities.get().size() - 1);
                case COMPANY:
                    return currentCompanies.get().get(currentCompanies.get().size() - 1);
                case NOTE:
                    return currentNotes.get().get(currentNotes.get().size() - 1);
                case ATTACHMENT:
                    return currentAttachments.get().get(currentAttachments.get().size() - 1);
                case TASK:
                    return currentTasks.get().get(currentTasks.get().size() - 1);
                case WW_QUOTE:
                    return currentWWQuotes.get().get(currentWWQuotes.get().size() - 1);
                case QUOTE:
                    return currentQuotes.get().get(currentQuotes.get().size() - 1);
                case MARGIN:
                    return getCurrentMargin();
                case PROMOTION:
                case PREPAY:
                case MULTIYEAR:
                case SND:
                  return getCurrentDiscount();
                case VENDOR:
                  return getCurrentVendor();
                case COUNTRY:
                  return getCurrentCountry();
                default:
                    throw new RuntimeException("Attempt to get unknown type of entity " + entityType);
            }
        }catch (ArrayIndexOutOfBoundsException ex){
            throw new RuntimeException("No current entities of type " + entityType+" identified yet");
        }
    }
    public static void addCurrentDownloads(File download) {
        List<File> downloads = currentDownloads.get();
        downloads.add( download);
        currentDownloads.set(downloads);
    }
    public static File getCurrentDownload() {
        return currentDownloads.get().get(currentDownloads.get().size() - 1);
    }

    public static void saveFile( String p_fileName, Object p_file ) {
      savedFiles.get().put( p_fileName, p_file );
    }
    public static Object getSavedFile( String p_name ) {
      return savedFiles.get().get( p_name );
    }
    public static byte[] getSavedFileBytes( String p_name ) {
      try {
        return new ObjectMapper().writeValueAsBytes( getSavedFile( p_name ) );
      } catch( JsonProcessingException e_jsonProcessingException ) {
        throw new RuntimeException( "Couldn't get bytes from file " + p_name, e_jsonProcessingException );
      }
    }

    public static void addCurrentEntity(BasicEntity entity) {
        switch (entity.entityType){
            case ADDRESS:
                List<Address> addresses = currentAddresses.get();
                addresses.add((Address) entity);
                currentAddresses.set(addresses);
                break;
            case ASSET:
                List<Asset> assets = currentAssets.get();
                assets.add((Asset) entity);
                currentAssets.set(assets);
                break;
            case COMPANY:
                List<Company> companies = currentCompanies.get();
                companies.add((Company) entity);
                currentCompanies.set(companies);
                break;
            case CUSTOMER:
                List<Customer> customers = currentCustomers.get();
                customers.add((Customer) entity);
                currentCustomers.set(customers);
                break;
            case CONTACT:
                List<Contact> contacts = currentContacts.get();
                contacts.add((Contact) entity);
                currentContacts.set(contacts);
                break;
            case OPPORTUNITY:
                List<Opportunity> opportunities = currentOpportunities.get();
                opportunities.add((Opportunity) entity);
                currentOpportunities.set(opportunities);
                break;
            case WW_QUOTE:
                List<WWQuote> wwQuotes = currentWWQuotes.get();
                wwQuotes.add((WWQuote) entity);
                currentWWQuotes.set(wwQuotes);
                break;
            case QUOTE:
                List<Quote> quotes = currentQuotes.get();
                quotes.add((Quote) entity);
                currentQuotes.set(quotes);
                break;
            case PROMOTION:
            case PREPAY:
            case MULTIYEAR:
            case SND:
                List<Discount> discounts = currentDiscounts.get();
                discounts.add((Discount) entity);
                currentDiscounts.set(discounts);
                break;
            case NOTE:
                List<Note> notes = currentNotes.get();
                notes.add((Note) entity);
                currentNotes.set(notes);
                break;
            case ATTACHMENT:
                List<Attachment> attachments = currentAttachments.get();
                attachments.add((Attachment) entity);
                currentAttachments.set(attachments);
                break;
            case TASK:
                List<Task> tasks = currentTasks.get();
                tasks.add((Task) entity);
                currentTasks.set(tasks);
                break;
            case MARGIN:
                List<Margin> l_margins = currentMargins.get();
                l_margins.add( (Margin) entity );
                currentMargins.set( l_margins );
                break;
            case APPOINTMENT:
                List<Appointment> appointments = currentAppointments.get();
                appointments.add((Appointment) entity);
                currentAppointments.set(appointments);
                break;
            case VENDOR:
                List<Vendor> l_vendors = currentVendors.get();
                l_vendors.add( (Vendor) entity );
                currentVendors.set( l_vendors );
                break;
            case COUNTRY:
                List<Country> l_countries = currentCountries.get();
                l_countries.add( (Country) entity );
                currentCountries.set( l_countries );
                break;
            default: throw  new RuntimeException("Attempt to add unknown type of entity "+entity.entityType);
        }

    }

    public static Map<String, String> processParameter(Map<String, String> sourceMap) {
        Map<String, String> result = new HashMap<>();
        for (Map.Entry<String, String> entry : sourceMap.entrySet()) {
            result.put(processParameter(entry.getKey()), processParameter(entry.getValue()));
        }
        return result;
    }
    public static String processParameter(String initialParam) {
        return processParameter(initialParam, 5);
    }
    private static String doProcessParameter(String initialParam) {
        String result = initialParam.trim();
        if (initialParam.contains("[*")) {
            // initialParam.substring(initialParam.indexOf("[") + 1, initialParam.indexOf("]"));
            Pattern pattern = Pattern.compile("([^\"]*)\\[\\*(\\d*+)\\]");
            Matcher matcher = pattern.matcher(initialParam);
            if (matcher.find()) {
                String originalPlaceholder=matcher.group(0);
                StringBuffer tmpRes=new StringBuffer();
                String valueToMultiply=matcher.group(1);
                String multiplyTimes=matcher.group(2);
                for (int i = 0; i < Integer.parseInt(multiplyTimes); i++) {
                    tmpRes.append(valueToMultiply);
                }
                result = result.replace(originalPlaceholder, tmpRes);
            } else {

               throw new AssertionError("Incorrect placeholder specified. Please check original value "+initialParam);
            }
        } else if (initialParam.contains("[prop.")) {
            Matcher m = Pattern.compile("\\[prop\\.(.*?)\\]").matcher(initialParam);
            while (m.find()) {
                String matchGroup = m.group();
                String clearVarName = matchGroup.replace("[prop.", "").replace("]", "");
               result = result.replace(matchGroup, PropertiesHelper.getPropValue(clearVarName));
            }
        } else if (initialParam.contains("[loc.")) {
            Matcher m = Pattern.compile("\\[loc\\.(.*?)\\]").matcher(initialParam);
            while (m.find()) {
                String matchGroup = m.group();
                String clearVarName = matchGroup.replace("[loc.", "").replace("]", "");
                result = result.replace(matchGroup, LocalizationHelper.getLocValue(clearVarName));
            }
        } else if (initialParam.contains("[UNIQUE]")) {
            while (initialParam.contains("[UNIQUE]")) {
                initialParam = StringUtils.replaceOnce(initialParam, "[UNIQUE]", "" + new Date().getTime());
                try {Thread.sleep(100);}catch (Throwable t){}

            }
            result = initialParam;
        } else if (initialParam.contains("[UNIQUESTR]")) {
            while (initialParam.contains("[UNIQUESTR]")) {
                initialParam = StringUtils.replaceOnce(initialParam, "[UNIQUESTR]", StringHelper.getRandomString("", 8));
            }
            result = initialParam;
        } else if (initialParam.contains("[TODAY]")) {
            while (initialParam.contains("[TODAY]")) {
                initialParam = StringUtils.replaceOnce(initialParam, "[TODAY]", new SimpleDateFormat("MM/dd/yyyy").format(new Date()));
            }
            result = initialParam;
        } else if (initialParam.contains("[INDEX]")) {
            while (initialParam.contains("[INDEX]")) {
                initialParam = StringUtils.replaceOnce(initialParam, "[INDEX]", BaseSteps.currentForkIndex);
            }
            result = initialParam;
        }
        else if (initialParam.contains("[TODAY.")) {
            String fullDateFormat = StringHelper.extractSubstringByRegexp(initialParam, "\\[TODAY\\..+\\]");
            initialParam = StringUtils.replace(initialParam, fullDateFormat,
                    new SimpleDateFormat(fullDateFormat.split("\\.")[1].split("\\]")[0]).format(new Date()));
            result = initialParam;
        }
        else if (initialParam.contains("[TOMORROW.")) {
            String fullDateFormat = StringHelper.extractSubstringByRegexp(initialParam, "\\[TOMORROW\\..+\\]");
            initialParam = StringUtils.replace(initialParam, fullDateFormat,
                    initialParam.toUpperCase().contains("EPOCH")?
                          ""+DateUtils.addDays(new Date(),1).getTime():
                           new SimpleDateFormat(fullDateFormat.split("\\.")[1].split("\\]")[0]).format(DateUtils.addDays(new Date(),1)));
            result = initialParam;
        }
        else if (initialParam.contains("[YESTERDAY.")) {
            String fullDateFormat = StringHelper.extractSubstringByRegexp(initialParam, "\\[YESTERDAY\\..+\\]");
            initialParam = StringUtils.replace(initialParam, fullDateFormat,
                    new SimpleDateFormat(fullDateFormat.split("\\.")[1].split("\\]")[0]).format(DateUtils.addDays(new Date(),-1)));
            result = initialParam;
        }
        return result;
    }

     public static String processParameter(String initialParam, int times) {
        String paramsStr = initialParam;
        for (int i = 0; i < times; i++) {
            paramsStr = doProcessParameter(paramsStr);
        }
        return paramsStr;
    }

    public static String processStringParameter(String initialParam) {
        return  processParameter(initialParam);
    }

    /**
     * Wait for timeout
     *
     * @param secondsToWait - int - seconds to wait
     */
    public static void waitForTimeout(int secondsToWait) {
        waitForTimeout(secondsToWait, "");
    }

    public static void waitForTimeout(int secondsToWait, String comment) {
        try {
            if (comment!=null) {
                //logger.info(String.format(comment,secondsToWait));
                logger.info("Waiting for "+comment);
            }
            Thread.sleep(secondsToWait * 1000);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }
    public static void waitForTimeout(int secondsToWait, String comment, Boolean newLine) {
        try {
            if (comment!=null) {

                logger.info(("Wait for " + secondsToWait + " second(s)" + (comment.equalsIgnoreCase("") ? "" : "for " + comment))+"\r");
            }
            Thread.sleep(secondsToWait * 1000);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }

    public static String getUserAuthToken(User user) {
        ValidatableResponse resp = GenericRESTHelper.userTriesToLogin(user);
        resp.assertThat().statusCode(200);
        return (String)resp.extract().response().as(HashMap.class).get("access_token");
    }
}
