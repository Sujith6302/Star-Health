package org.healthcare.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.healthcare.utils.ConfigReader;

public class LoginPage {

    private Page page;

    public LoginPage(Page page){
        this.page = page;
    }

    public void enterEmail(){
        page.locator("input[type='email']")
                .waitFor();

        page.locator("input[type='email']")
                .fill(ConfigReader.getUsername());
    }

    public void enterPassword(){
        page.locator("input[type='password']")
                .waitFor();

        page.locator("input[type='password']")
                .fill(ConfigReader.getPassword());
    }

    public void clickLogin(){
        page.locator("button[type='submit']").click();
    }

    public void login(){
        enterEmail();
        enterPassword();
        clickLogin();
    }
}