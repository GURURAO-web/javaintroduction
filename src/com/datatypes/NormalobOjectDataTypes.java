package com.datatypes;

import java.math.BigDecimal;
import java.math.BigInteger;

public class NormalobOjectDataTypes {
	BigInteger b=new BigInteger("12345678432");
	BigInteger b1=new BigInteger("987654321346");
	BigDecimal bd=new BigDecimal("987654.422367843");
	BigDecimal bd1=new BigDecimal("1234567.895668");
	
	
	public static void main(String[] args) {
		NormalobOjectDataTypes o =new NormalobOjectDataTypes();
		System.out.println(o.b.add(o.b1));
		System.out.println(o.b.multiply(o.b1));
		
		System.out.println(o.bd.add(o.bd1));
		
	}

}
