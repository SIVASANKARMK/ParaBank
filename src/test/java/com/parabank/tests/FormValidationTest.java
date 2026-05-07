package com.parabank.tests;

import com.parabank.base.BaseTest;
import com.parabank.pages.BillPayPage;
import com.parabank.pages.RegisterPage;
import com.parabank.pages.TransferFundsPage;
import com.parabank.pages.UpdateContactInfoPage;
import com.parabank.utils.CustomerData;
import com.parabank.utils.TestDataFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormValidationTest extends BaseTest {
    @Test
    public void submitRegistrationFormWithEmptyFieldsAndVerifyValidations() {
        RegisterPage registerPage = homePage()
                .openRegistrationPage()
                .submitEmptyRegistration();

        Assert.assertTrue(registerPage.validationMessageCount() >= 1);
    }

    @Test
    public void enterInvalidAccountNumbersAndVerifyErrorHandling() {
        BillPayPage billPayPage = registeredUser()
                .navigation()
                .openBillPay()
                .submitWithInvalidAccountNumbers();

        Assert.assertTrue(billPayPage.validationMessageCount() >= 1);
    }

    @Test
    public void verifyMandatoryFieldsDisplayValidationMessages() {
        UpdateContactInfoPage updateContactInfoPage = registeredUser()
                .navigation()
                .openUpdateContactInfo()
                .clearMandatoryNameAndSubmit();

        Assert.assertFalse(updateContactInfoPage.firstNameValidationMessage().isBlank());
    }

    @Test
    public void submitTransferFormWithoutAmountAndVerifyValidationMessage() {
        TransferFundsPage transferFundsPage = registeredUser()
                .navigation()
                .openTransferFunds()
                .submitWithInvalidAmount();

        Assert.assertFalse(transferFundsPage.errorMessage().isBlank());
    }

    private RegisterPage registeredUser() {
        CustomerData customer = TestDataFactory.uniqueCustomer();
        return homePage()
                .openRegistrationPage()
                .register(customer);
    }
}
