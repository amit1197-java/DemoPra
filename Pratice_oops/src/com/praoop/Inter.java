package com.praoop;

interface Inter 

{
	void move();
	
	default void start()
	{
		System.out.print("engine");
	}
	
	static void end()
	{
		System.out.print("eendd");
	}
	
}

class bike implements Inter
{

	@Override
	public void move() {
		// TODO Auto-generated method stub
		
	}
	
}


