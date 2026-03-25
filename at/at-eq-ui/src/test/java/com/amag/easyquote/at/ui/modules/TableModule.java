package com.amag.easyquote.at.ui.modules;

import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.steps.CommonSteps;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedCondition;

import java.util.*;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TableModule {

   public SelenideElement tableElement;
    List<String> headerTitles;
    public Map<SelenideElement, Map<String, SelenideElement>> rowsMap;

    public TableModule(By elementSelector) {

        this.tableElement = Selenide.$(elementSelector);
        this.headerTitles = getHeaders();
        this.rowsMap = asMap();

    }

    public ExpectedCondition<Boolean> tableIsLoaded(By tableLocator) {
        return new ExpectedCondition<Boolean>() {
            public Boolean apply(WebDriver driver) {
                return driver.findElements(tableLocator).stream().filter(table -> table.isDisplayed()).count() > 0;
            }
        };
    }

    public TableModule(SelenideElement tableElement) {
        this.tableElement = tableElement;
        this.headerTitles = getHeaders();
        this.rowsMap = this.asMap();
    }
    public TableModule unselectAllItems() {
        setSelectAll(false);
       return this;
    }
    public TableModule setSelectAll(boolean isAll) {
        SelenideElement selectAllCheckbox = tableElement.find("th input[type='checkbox']").shouldBe(Condition.visible);
        if (isAll) {
            selectAllCheckbox.setSelected(true);
        }
        else{
            selectAllCheckbox.setSelected(true);
            selectAllCheckbox.setSelected(false);
        }
        return this;
    }

    public TableModule clearTable(){
        while (asList().size()>0){

            if (!asList().get(0).findAll(".fa-trash").isEmpty()) {
                asList().get(0).find(".fa-trash").click();
                BasicPage.waitForSpinnerDisappears();
                Selenide.sleep(1000);
            }else if(!asList().get(0).findAll("button.btn-menu-blue").isEmpty()){
                getTableRowMenuButton(asList().get(0)).click();
                Selenide.$$("div.mat-menu-content button").findBy(Condition.text("Delete")).click();
            }
                else break;
        }
        return this;
    }

    public List<String> getTableColumn(String columnName) {
        return rowsMap.values().stream().map(it -> it.get(columnName).getText()).collect(Collectors.toList());
    }
    public List<SelenideElement> getTableColumnCells(String columnName) {
        return rowsMap.entrySet().stream()
                .filter(it->!it.getKey().getText().contains(LocalizationHelper.getLocValue("COMMON.TOTAL")))
                .map(it->it.getValue().get(columnName)).collect(Collectors.toList());
    }
    /**
     * Find first row that contains text.
     *
     * @param itemText - target row text
     * @return - Array of 2 elements:
     * 0th - SelenideElement relevant to table row
     * 1th - Map<String, SelenideElement> relevant to cells inside the row
     */
    public Object[] findRowWithText(String itemText) {
        SelenideElement rowElement = null;
        try {
            rowElement = (SelenideElement) Arrays.stream(rowsMap.keySet().toArray())
                    .filter(row ->
                            ((SelenideElement) row).getText().contains(itemText)||
                            ((SelenideElement)row).findAll("input").stream().map(SelenideElement::getValue).collect(Collectors.joining()).contains(itemText)
                    ).findFirst().get();
        } catch (NoSuchElementException ex) {

        }
        Object[] resultArray = (rowElement != null) ? new Object[]{rowElement, rowsMap.get(rowElement)} : null;
        return resultArray;
    }

    /**
     * Find first row SelenideElement that contains text.
     *
     * @param itemText - target row text
     * @return - SelenideElement - appropriate row element
     */
    public SelenideElement findRowElementWithText(String itemText) {
        return (SelenideElement) findRowWithText(itemText)[0];
    }


    /**
     * Find all rows that contain text.
     *
     * @param itemText - target row text
     * @return - List<Array of 2 elements>:
     * 0th - SelenideElement relevant to table row
     * 1th - Map<String, SelenideElement> relevant to cells inside the row
     */
    public List<Object[]> findRowsWithText(String itemText) {
        List<Object[]> result = new ArrayList<>();
        Stream rowsStream = Arrays.stream(rowsMap.keySet().toArray());
        List<SelenideElement> rowElements ;
                if (itemText.startsWith("matches:"))
                {
                    rowElements=(List<SelenideElement>) rowsStream.filter(row -> ((SelenideElement) row)
                            .getText().matches(itemText.replace("matches:",""))).collect(Collectors.toList());
                }
                else{
                    rowElements= (List<SelenideElement>) rowsStream.filter(row -> ((SelenideElement) row)
                            .getText().contains(itemText)).collect(Collectors.toList());
                }

        for (SelenideElement rowElement : rowElements) {
            result.add(new Object[]{rowElement, rowsMap.get(rowElement)});
        }
        return result;
    }

    /**
     * Find first row that contains particular cell value.
     *
     * @param cellName  - target cell name
     * @param cellValue - target cell value
     * @return - Array of 2 elements:
     * 0th - SelenideElement relevant to table row
     * 1th - Map<String, SelenideElement> relevant to cells inside the row
     */
    public Object[] findRowWithCellValue(String cellName, String cellValue) {
        SelenideElement rowElement = rowsMap.entrySet().stream()
                .filter(e -> e.getValue().get(cellName).getText().contains(cellValue))
                .map(Map.Entry::getKey).findFirst().orElse(null);
        Object[] resultArray = new Object[]{rowElement, rowsMap.get(rowElement)};
        return (resultArray[0] == null) ? null : resultArray;
    }

    public Object[] findRowWithExactCellValue(String cellName, String cellValue) {
        SelenideElement rowElement = rowsMap.entrySet().stream()
                .filter(e -> e.getValue().get(cellName).getText().trim().equalsIgnoreCase(cellValue))
                .map(Map.Entry::getKey).findFirst().orElse(null);
        Object[] resultArray = new Object[]{rowElement, rowsMap.get(rowElement)};
        return (resultArray[0] == null) ? null : resultArray;
    }

    /**
     * Get row SelenideElement by text
     *
     * @param rowText- target row text
     * @return appropriate SelenideElement
     */
    public SelenideElement getRowElementWithText(String rowText) {
        Object[] result = findRowWithText(rowText);
        return (result == null) ? null : (SelenideElement) findRowWithText(rowText)[0];
    }

    /**
     * Get cells map for row with text
     *
     * @param rowText - target row text
     * @return - Map<String, SelenideElement> relevant to cells inside the row
     */
    @Step
    public Map<String, SelenideElement> getRowCellMapWithText(String rowText) {
        Object[] result = findRowWithText(rowText);
        return (result == null) ? null : ((Map<String, SelenideElement>) (result[1]));
    }

    @Step
    public Map<String, String> getRowCellStringMapWithText(String rowText) {
        Map<String, SelenideElement> targetRow = getRowCellMapWithText(rowText);
        return (targetRow == null) ? null : targetRow.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, e -> e.getValue().getText()));
    }

    /**
     * Get cells map for row with cell value
     *
     * @param cellName  - target cell name
     * @param cellValue - target cell value
     * @return - Map<String, SelenideElement> relevant to cells inside the row
     */
    public Map<String, SelenideElement> getRowCellMapWithCellValue(String cellName, String cellValue) {
        return (Map<String, SelenideElement>) findRowWithCellValue(cellName, cellValue)[1];
    }

    /**
     * Click specific button in row with text
     *
     * @param rowText    - target row text
     * @param buttonText - target bytton text
     */
    public void clickRowButton(String rowText, String buttonText) {
        getRowButton(rowText, buttonText).click();
    }

    public void clickRowMenu(String rowText, String buttonText) {
        String finalButtonText= CommonSteps.processParameter(buttonText);
        getTableRowMenuButton(findRowElementWithText(rowText)).click();
        Selenide.sleep(500);
       List<SelenideElement> menu= Selenide.$$("div.mat-menu-content button").stream()
               .filter(it->it.text().toLowerCase().contains(finalButtonText.toLowerCase())).collect(Collectors.toList());
        if (menu.isEmpty()){
            Selenide.$$("div.mat-menu-content button").findBy(Condition.text(LocalizationHelper.getLocValue("COMMON.SHOW_MORE"))).click();
            Selenide.sleep(500);
            menu= Selenide.$$("div.mat-menu-content button").stream()
                    .filter(it->it.text().toLowerCase().contains(finalButtonText.toLowerCase())).collect(Collectors.toList());
        }
        menu.get(0).click();
        Selenide.sleep(1000);
        //TODO: temporary workaround for non-working menu disappear
//        if ( Selenide.$$(".cdk-overlay-backdrop").size()>0 && Selenide.$$("div[aria-modal='true']").isEmpty())
//            Selenide.$(".cdk-overlay-backdrop").click();
    }

    public void setRowSelect(String rowText, Boolean isSelected) {
        findRowElementWithText(rowText).find("input[type='checkbox']").setSelected(isSelected);
    }
    public void setRowRadioSelect(String rowText) {
        findRowElementWithText(rowText).find("input[type='radio']").setSelected(true);
    }

    /**
     * Get specific button element in row with text
     *
     * @param rowText    - target row text
     * @param buttonText - target button text
     */
    public SelenideElement getRowButton(String rowText, String buttonText) {
        SelenideElement result = null;
        SelenideElement targetRow=getRowElementWithText(rowText);
        if (targetRow==null) throw new AssertionError("Element not found by text ["+rowText+"]");
        result = getTableRowButton(targetRow, buttonText);
        return result;
    }

    /**
     * Click specific button in row element
     *
     * @param webElement - SelenideElement - target row element
     * @param buttonText - target button text
     */
    public void clickRowButton(SelenideElement webElement, String buttonText) {
        getTableRowButton(webElement, buttonText).click();
    }

    /**
     * Click specific button under menu in row with text
     *
     * @param rowText    - target row text
     * @param menuText   - target menu text
     * @param buttonText - target button text
     */
    public void clickRowMenuButton(String rowText, String menuText, String buttonText) {
        getTableRowButton(getRowElementWithText(rowText), menuText).click();
        getTableRowButton(getRowElementWithText(rowText), buttonText).click();
    }

    /**
     * Get first link in row
     *
     * @param rowText - target row text
     * @return - appropriate WebElement
     */
    public SelenideElement getRowLink(String rowText) {
        return getRowElementWithText(rowText).find(By.cssSelector("a:not(btn)"));
    }

    /**
     * Get custom link in row
     *
     * @param rowText    - target row text
     * @param linkColumn - link column name row text
     * @return - appropriate WebElement
     */
    public SelenideElement getRowLink(String rowText, String linkColumn) {
        return ((SelenideElement) ((HashMap) (findRowWithText(rowText)[1])).get(linkColumn)).find(By.cssSelector("a:not(btn)"));
    }

    public SelenideElement getRowLink(WebElement rowElement, String linkColumn) {
        return (rowsMap.get(rowElement).get(linkColumn)).find(By.cssSelector("a:not(btn)"));
    }

    /**
     * Click first link in row
     *
     * @param rowText - target row text
     */

    public void clickRowLink(String rowText) {
        getRowLink(rowText).click();
    }

    /**
     * Custom link column first link in row
     *
     * @param rowText      - target row text
     * @param customColumn - custom link column
     */

    public void clickRowLink(String rowText, String customColumn) {
        getRowLink(rowText, customColumn).click();
    }


    /**
     * Get list of table headers' titles
     *
     * @return - List<String> - appropriate titles
     */
    public List<String> getHeaders() {
        List<String> result = getHeadersElements().texts();
        return result;
    }
    public ElementsCollection getHeadersElements() {
        return tableElement.findAll(By.cssSelector("thead th"));
    }

    /**
     * Get specific row button
     *
     * @param tableRowElement - target row text
     * @param buttonText-     target button text/title
     * @return - SelenideElement related to button
     */
    public SelenideElement getTableRowButton(SelenideElement tableRowElement, String buttonText) {
        return tableRowElement.findAll(By.cssSelector("button.btn,div.btn,a.btn")).stream()
                .filter(button -> button.isDisplayed() && ifButtonHasText(button, buttonText)).findFirst().get();
    }
    public SelenideElement getTableRowMenuButton(SelenideElement tableRowElement) {
        return tableRowElement.find(By.cssSelector("button.btn-menu-blue"));

    }
    public boolean ifButtonHasText(SelenideElement targetButton, String text){
        if (targetButton.getText().startsWith(text)||targetButton.getText().startsWith(text.toUpperCase())){
            return true;
        }else if ( (targetButton.getAttribute("title")!=null) &&targetButton.getAttribute("title").startsWith(text))
        {
            return  true;
        }else if ( (targetButton.getAttribute("tooltip")!=null) &&targetButton.getAttribute("tooltip").startsWith(text))
        {
            return true;
        }
        else return false;
    }

    public SelenideElement getTableRowRadio(String rowText) {
        return getRowElementWithText(rowText).findAll(By.cssSelector("input[type=radio]")).stream()
                .filter(button -> button.isDisplayed()).findFirst().get();
    }
    public TableModule clickTableRowRadio(String rowText) {
        //System.out.println("01:"+new Date().getTime());
         getRowElementWithText(rowText).findAll(By.cssSelector("input[type=radio]")).stream()
                .filter(button -> button.isDisplayed()).findFirst().get().click();
//        System.out.println("02:"+new Date().getTime());
         return this;
    }
    /**
     * Get data table content as Map.
     *
     * @return - content of data table as Map<SelenideElement, Map<String, SelenideElement>>  where:
     * outer map - is map of [row SelenideElement: inner cells Map]
     * inner map - is map of [cell name: cell SelenideElement]
     */
    public Map<SelenideElement, Map<String, SelenideElement>> asMap() {
        Map<SelenideElement, Map<String, SelenideElement>> result = new HashMap();
        List<SelenideElement> rows = tableElement.findAll(By.cssSelector("tbody tr")).stream()
                .filter(row -> row.isDisplayed()&&!row.getText().contains("Totals")).collect(Collectors.toList());
        for (SelenideElement row : rows) {
            List<SelenideElement> cells = row.findAll(By.cssSelector("td"));
            Map<String, SelenideElement> rowMap = new HashMap();
            for (int i = 0; i < this.headerTitles.size(); i++) {
                rowMap.put(this.headerTitles.get(i),
                        (headerTitles.size()== cells.size()) ?cells.get(i):cells.get(i+1));
            }
            //System.out.println("!03:"+new Date().getTime());
            result.put(row, rowMap);
        }
        return result;
    }


    /**
     * Get data table content as list of WebElements.
     *
     * @return - content of data table as List<SelenideElement>
     */
    public List<SelenideElement> asCellsList() {
        return asMap().values().stream().map(Map::values).flatMap(x -> x.stream()).collect(Collectors.toList());
    }
    public ElementsCollection asList() {
        return  tableElement.findAll(By.cssSelector("tbody tr, div[role='row']"));
    }
    
    public List<SelenideElement> getColumnCellsInPresentOrder( String p_columnName ) {
      List<SelenideElement> l_columnCells = new ArrayList<>();
      for( SelenideElement i : asList( )) {
        l_columnCells.add( i.findAll( "td" ).get( headerTitles.indexOf( p_columnName ) ) );
      }
      return l_columnCells;
    }
    
    public void goToLastPage() {
      SelenideElement l_nextPageButton = Selenide.$( ".pagination-next" );
      while( !l_nextPageButton.has( Condition.cssClass( "disabled" ) ) ) {
        l_nextPageButton.click();
      }
    }
    
    public void setRowsPerPage( int p_recordsPerPage ) {
      Selenide.$( By.xpath( "//li[contains(@class,'pagination-page page-item') and contains(.,'" + p_recordsPerPage + "')]" ) ).click();
    }

}
