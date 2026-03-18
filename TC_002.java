package testCaseRepo;

import org.testng.annotations.Test;

import ObjectRepo.CreatingNewLeadPage;
import ObjectRepo.HomePage;
import ObjectRepo.LeadPage;
import genericUtility.BaseClass;

public class TC_002 extends BaseClass{
	@Test(groups= {"Smoke"})
	public void  LE_002() throws Exception{
		HomePage   hp=new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadPage lp=new LeadPage(driver);
		lp.clickOnCreateNewLeadIcon();
		String lName=eUtil.getSingleCellDataFromExcelFile("Leads", 4, 1);
		String company=eUtil.getSingleCellDataFromExcelFile("Leads", 4, 2);
		String title=eUtil.getSingleCellDataFromExcelFile("Leads", 4, 3);
		String leadSource=eUtil.getSingleCellDataFromExcelFile("Leads", 4, 4);
		String mobile=eUtil.getSingleCellDataFromExcelFile("Leads", 4, 5);
		CreatingNewLeadPage cnlp=new CreatingNewLeadPage(driver);

		cnlp.createNewLead(lName,company,title,leadSource,mobile);
	}
	

}
