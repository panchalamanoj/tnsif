package com.learning.caseStudy.main;

import com.learning.caseStudy.application.*;


public class MainFactory {

	public static void main(String[] args) {
		GSPrimeAcc gsprime = new GSPrimeAcc(2001,"Rahul",2500.0f,true);
		GSNormalAcc gsnormal = new GSNormalAcc(2002,"Priya",3200.5f,75.0f);

		gsprime.bookProduct(1250.0f);
		gsnormal.bookProduct(450.0f);
	}

}


/*
 * output
 * 
 * Hey Rahul your accno is : 2001 your charges are: 1250.0 Hey Priya your accno
 * is : 2002 and charges are : 450.0 and the delivery charges are : 75.0
 */