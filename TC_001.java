package testCaseRepo;

import org.testng.annotations.Test;

import ObjectRepo.CreatingNewLeadPage;
import ObjectRepo.HomePage;
import ObjectRepo.LeadPage;
import genericUtility.BaseClass;

public class TC_001 extends BaseClass{
	@Test(groups= {"Regression","Sanity"})
	public void LE_001() throws Exception{
		HomePage hp=new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadPage lp=new LeadPage(driver);
		lp.clickOnCreateNewLeadIcon();
		CreatingNewLeadPage cnlp=new CreatingNewLeadPage(driver);
		String fName=eUtil.getSingleCellDataFromExcelFile("Leads", 1, 1);
		String lName=eUtil.getSingleCellDataFromExcelFile("Leads", 1, 2);
		String company=eUtil.getSingleCellDataFromExcelFile("Leads", 1, 3);
		cnlp.createNewLead(fName, lName, company);
		
	}

}
