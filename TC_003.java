package testCaseRepo;

import org.testng.annotations.Test;

import ObjectRepo.CreatingNewLeadPage;
import ObjectRepo.HomePage;
import ObjectRepo.LeadPage;
import genericUtility.BaseClass;

public class TC_003 extends BaseClass{
	@Test(groups= {"Regression"})
	public void  LE_003() throws Exception{
		HomePage   hp=new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadPage lp=new LeadPage(driver);
		lp.clickOnCreateNewLeadIcon();
		String lName=eUtil.getSingleCellDataFromExcelFile("Leads", 7, 1);
		String company=eUtil.getSingleCellDataFromExcelFile("Leads", 7, 2);
		String title=eUtil.getSingleCellDataFromExcelFile("Leads", 7, 3);
		String mobile=eUtil.getSingleCellDataFromExcelFile("Leads", 7, 4);
		String email=eUtil.getSingleCellDataFromExcelFile("Leads", 7, 5);
		String city=eUtil.getSingleCellDataFromExcelFile("Leads", 7, 6);
		String state=eUtil.getSingleCellDataFromExcelFile("Leads", 7, 7);
		
		CreatingNewLeadPage cnlp=new CreatingNewLeadPage(driver);

		cnlp.createNewLead(lName,company,title,mobile,email,city,state);

}
}
