package com.dsapreparation.javadsa.linkedLists;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
public class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
String replacingString="kkk";
Map<String,String> mp = new HashMap<>();
mp.put("123","AAA");
mp.put("234","BBB");
mp.put("567","EEE");
Set<Map.Entry<String,String>> entries = mp.entrySet();

for(Map.Entry<String,String> entry :entries)
{
    if(entry.getKey().equals("567"))
    {
    	mp.replace(entry.getKey(), replacingString);
        //mp.replaceValue("EEE",replacingString);
    }
}

System.out.println(mp);

	}
}
