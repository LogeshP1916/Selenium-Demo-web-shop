package Com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Add_new_address_page {

	public Add_new_address_page(WebDriver driver) {

		PageFactory.initElements(driver, this);

	}

	@FindBy(id = "Address_FirstName")
	private WebElement FirstNameTextField;

	@FindBy(id = "Address_LastName")
	private WebElement LastNameTextField;

	@FindBy(id = "Address_Email")
	private WebElement emailTextField;

	@FindBy(id = "Address_Company")
	private WebElement companyTextField;

	@FindBy(id = "Address_CountryId")
	private WebElement countryDropDown;

	@FindBy(id = "Address_StateProvinceId")
	private WebElement StateDropDown;

	@FindBy(id = "Address_City")
	private WebElement cityTextField;

	@FindBy(id = "Address_Address1")
	private WebElement address1TextField;

	@FindBy(id = "Address_ZipPostalCode")
	private WebElement zipTextField;

	@FindBy(id = "Address_PhoneNumber")
	private WebElement phoneNumberTextField;

	@FindBy(xpath = "//input[@value='Save']")
	private WebElement saveBtn;

	public WebElement getFirstNameTextField() {
		return FirstNameTextField;
	}

	public WebElement getLastNameTextField() {
		return LastNameTextField;
	}

	public WebElement getEmailTextField() {
		return emailTextField;
	}

	public WebElement getCompanyTextField() {
		return companyTextField;
	}

	public WebElement getCountryDropDown() {
		return countryDropDown;
	}

	public WebElement getStateDropDown() {
		return StateDropDown;
	}

	public WebElement getCityTextField() {
		return cityTextField;
	}

	public WebElement getAddress1TextField() {
		return address1TextField;
	}

	public WebElement getZipTextField() {
		return zipTextField;
	}

	public WebElement getPhoneNumberTextField() {
		return phoneNumberTextField;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

}
