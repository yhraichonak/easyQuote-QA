package com.amag.easyquote.at.utils;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.extensions.java6.auth.oauth2.AuthorizationCodeInstalledApp;
import com.google.api.client.extensions.jetty.auth.oauth2.LocalServerReceiver;
import com.google.api.client.googleapis.auth.oauth2.GoogleAuthorizationCodeFlow;
import com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.client.util.StringUtils;
import com.google.api.client.util.store.FileDataStoreFactory;
import com.google.api.services.gmail.Gmail;
import com.google.api.services.gmail.GmailScopes;
import com.google.api.services.gmail.model.ListMessagesResponse;
import com.google.api.services.gmail.model.Message;
import com.google.api.services.gmail.model.ModifyMessageRequest;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.GeneralSecurityException;
import java.util.*;
import java.util.stream.Collectors;



/**
 * Utility class work with Gmail mailboxes
 *
 * @author Evgeniy Hraichonak
 * @date   02/28/2023
 */
public class GmailClient {

    private static GmailClient gMailClientInstance;
    private static final String APPLICATION_NAME = "EQAT";
    private static final JsonFactory JSON_FACTORY = GsonFactory.getDefaultInstance();
    private static final String TOKENS_DIRECTORY_PATH = "tokens";
    private static final List<String> SCOPES = Arrays.asList(GmailScopes.GMAIL_LABELS, GmailScopes.GMAIL_MODIFY,
            GmailScopes.GMAIL_READONLY, GmailScopes.GMAIL_SEND, GmailScopes.MAIL_GOOGLE_COM, GmailScopes.GMAIL_COMPOSE);
    private static final String CREDENTIALS_FILE_PATH = "/credentials.json";
    private static final String userId = "me";
    private Gmail gmailService;

    private GmailClient() {
        try {
            final NetHttpTransport HTTP_TRANSPORT = GoogleNetHttpTransport.newTrustedTransport();
            this.gmailService = new Gmail.Builder(HTTP_TRANSPORT, JSON_FACTORY, getCredentials(HTTP_TRANSPORT))
                    .setApplicationName(APPLICATION_NAME)
                    .build();
        } catch (GeneralSecurityException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static GmailClient getInstance() {
        if (gMailClientInstance == null) {
            gMailClientInstance = new GmailClient();
        }
        return gMailClientInstance;
    }

    public Gmail getGmailService() {
        return gmailService;
    }

    private static Credential getCredentials(final NetHttpTransport HTTP_TRANSPORT) throws IOException {
        InputStream in = GmailClient.class.getResourceAsStream(CREDENTIALS_FILE_PATH);
        if (in == null) {
            throw new FileNotFoundException("Resource not found: " + CREDENTIALS_FILE_PATH);
        }
        GoogleClientSecrets clientSecrets = GoogleClientSecrets.load(JSON_FACTORY, new InputStreamReader(in));
        GoogleAuthorizationCodeFlow flow = new GoogleAuthorizationCodeFlow.Builder(
                HTTP_TRANSPORT, JSON_FACTORY, clientSecrets, SCOPES)
                .setDataStoreFactory(new FileDataStoreFactory(new java.io.File(TOKENS_DIRECTORY_PATH)))
                .setAccessType("offline")
                .build();
        LocalServerReceiver receiver = new LocalServerReceiver.Builder().setPort(8888).build();
        Credential credentials = new AuthorizationCodeInstalledApp(flow, receiver).authorize("user");
        return credentials;
    }

    public ListMessagesResponse getAllMessages() {
        try {
            return getGmailService().users().messages().list(userId).execute();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public ListMessagesResponse getAllUnreadMessages() {
        try {
            return gmailService.users().messages().list(userId).setQ("is:unread").execute();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public ListMessagesResponse searchMessagesByFilter(String filter) {
        try {
            return getGmailService().users().messages().list(userId).setQ(filter).execute();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public String getMessageBodyContent(Message message) {
        String base64Data = message.getPayload().getParts().get(0).getBody().getData();
        return StringUtils.newStringUtf8(Base64.getUrlDecoder().decode(base64Data));
    }

    public String getMessageHeader(Message message) {
        return message.getPayload().getHeaders().get(21).getValue();
    }

    public List<Message> retrieveFullInfoForMessages(ListMessagesResponse listMessagesResponse) {
        List<Message> fullInfoMsgList = new ArrayList<>();
        if (listMessagesResponse.size() > 0) {
            for (Message msg : listMessagesResponse.getMessages()) {
                fullInfoMsgList.add(getMessageById(msg.getId()));
            }
        }
        return fullInfoMsgList;
    }

    public GmailClient makeMessageRead(String messageId) {
        ModifyMessageRequest modifyMessageRequest = new ModifyMessageRequest().setRemoveLabelIds(Arrays.asList("UNREAD"));
        try {
            getGmailService().users().messages().modify(userId, messageId, modifyMessageRequest).execute();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return this;
    }

    public GmailClient removeMessages(List<Message> msgList) {
        for (Message msg : msgList) {
            try {
                getGmailService().users().messages().delete(userId, msg.getId()).execute();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return this;
    }

    public Message waitForMessageWithSubject(String subject, int timeout) {
        Date startDate = new Date();
        Message message;
        while ((new Date().getTime() - startDate.getTime()) < timeout*1000) {
            if (searchMessagesByFilter(String.format("is:unread subject: %s", subject)).getResultSizeEstimate() > 0) {
                message = searchMessagesByFilter(String.format("is:unread subject: %s", subject)).getMessages().get(0);
                makeMessageRead(message.getId());
                return getMessageById(message.getId());
            }
        }
        throw new AssertionError(String.format("There are no emails with subject <%s> appeared " +
                "during timeout of %s seconds", subject, timeout));
    }

    public Message waitForMessageWithText(String subject, int timeout) {
        subject=subject.replace("matches:(?s)","");
        Date startDate = new Date();
        Message message;
        while ((new Date().getTime() - startDate.getTime()) < timeout*1000) {
            if (searchMessagesByFilter(String.format("is:unread \"%s\"", subject)).getResultSizeEstimate() > 0) {
                message = searchMessagesByFilter(String.format("is:unread \"%s\"", subject)).getMessages().get(0);
                makeMessageRead(message.getId());
                return getMessageById(message.getId());
            }
        }
        throw new AssertionError(String.format("There are no emails with subject <%s> appeared " +
                "during timeout of %s seconds", subject, timeout));
    }
    public void markAllAsRead() {
        Message message;
        if (searchMessagesByFilter("is:unread").getResultSizeEstimate() > 0) {
            for (Message msg:searchMessagesByFilter("is:unread").getMessages())
            {
                makeMessageRead(msg.getId());
            }
        }
    }
    public Message getMessageById(String msgId) {
        Message result;
        try {
            result = getGmailService().users().messages().get("me", msgId).execute();
        } catch (Throwable t) {
            throw new RuntimeException("Unable to get message by ID", t);
        }
        return result;
    }

    public HashMap<String, String> getMessageAttributesById(String  messageId) {
        Message message=getMessageById(messageId);
        HashMap<String,String> result=new HashMap<>();
        String subject=message.getPayload().getHeaders().stream().filter(it->it.toString().contains("\"Subject\"")).map(it->it.getValue()).collect(Collectors.joining());
        String recipient=message.getPayload().getHeaders().stream().filter(it->it.toString().contains("\"Delivered-To\"")).map(it->it.getValue()).collect(Collectors.joining());
        String body=new String(Base64.getUrlDecoder().decode(message.getPayload().getParts().get(0).getBody().getData()));
        result.put("subject",subject);
        result.put("recipient",recipient);
        result.put("content",body);
        return result;
    }
    public static void main(String args[])
    {
        String mailbox="qat";
        new GmailClient().waitForMessageWithSubject("Request Password Change",100);
    }
}
