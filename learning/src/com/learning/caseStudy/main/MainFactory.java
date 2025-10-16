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