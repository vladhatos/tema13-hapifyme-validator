package com.qaschool.validators;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class PostValidatorTest {

    private PostValidator validator;

    @BeforeClass
    public void setup() {
        validator = new PostValidator();
    }

    @DataProvider(name = "postDataProvider")
    public Object[][] postDataProvider() {

        return new Object[][] {
            //Exemplul 1: Post valid
            { "Acesta este un post valid", "POST_VALID" },

            //Exemplul 2: String null
            { null, "ERROR_EMPTY" },

            //Exemplul 3: String gol
            { "", "ERROR_EMPTY" },

            //Exemplul 4: Contine "politică"
            { "Acest post vorbește despre politică.", "ERROR_FORBIDDEN" },

            //Exemplul 5: Peste 250 caractere
            { "Acesta este un post lung.................Acesta este un post lung.................Acesta este un post lung.................Acesta este un post lung.................Acesta este un post lung.................Acesta este un post lung.................Acesta este un post lung.................Acesta este un post lung.................Acesta este un post lung.................", "ERROR_TOO_LONG" }
        };
    }

    @Test(dataProvider = "postDataProvider")
    public void testPostValidationScenarios(String postBody, String expectedStatus) {
        String actualStatus = validator.getPostStatus(postBody);
        Assert.assertEquals(actualStatus, expectedStatus,
                "Validarea a eșuat pentru postBody: "
                + postBody );
    }
}
