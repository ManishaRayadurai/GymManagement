package com.gym.util;

public class MembershipLimitExceededException extends Exception{
	public MembershipLimitExceededException(String msg) {
		super(msg);
	}
}
