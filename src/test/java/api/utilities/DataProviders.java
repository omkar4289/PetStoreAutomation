package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name="Data")
	public String[][] getAllData() throws IOException
	{
		XLUtility xlutility=new XLUtility();
		int rows=xlutility.getRowCount("Sheet1");
		int cells=xlutility.getCellCount("Sheet1",0);
		
		String apidata[][]=new String[rows][cells];
		for(int i=1;i<=rows;i++)
		{
			for(int j=0;j<cells;j++)
			{
				apidata[i-1][j]=xlutility.getCellData("Sheet1",i, j);
			}
		}
		return apidata;		
		
	}
	
	@DataProvider(name="UserName")
	public String[] getUserNames() throws IOException
	{
		XLUtility xlutility=new XLUtility();
		int rows=xlutility.getRowCount("Sheet1");
		String apidata[]=new String[rows];
		for(int i=1;i<=rows;i++)
		{
			apidata[i-1]=xlutility.getCellData("Sheet1",i,1);
		}
		return apidata;
	}
	
	
}
