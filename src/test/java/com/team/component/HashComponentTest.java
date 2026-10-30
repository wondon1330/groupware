package com.team.component;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import org.junit.Test;

public class HashComponentTest {

	private HashComponent hashComponent = new HashComponent();

	@Test
	public void 기존_로그인_방식과_같은_해시를_반환한다() {
		// 이미 DB에 저장된 비밀번호가 계속 로그인되려면 기존 계산 방식과 결과가 같아야 한다
		String expected = hashComponent.getHash("password1!" + "SALT1234");
		for(int i = 0; i < 10000; i++) {
			expected = hashComponent.getHash(expected);
		}
		assertEquals(expected, hashComponent.getSaltedHash("password1!", "SALT1234"));
	}

	@Test
	public void 솔트가_다르면_다른_해시를_반환한다() {
		String hash1 = hashComponent.getSaltedHash("password1!", "SALT1234");
		String hash2 = hashComponent.getSaltedHash("password1!", "SALT5678");
		assertFalse(hash1.equals(hash2));
	}

	@Test
	public void SHA512_해시는_128자리_16진수다() {
		assertEquals(128, hashComponent.getSaltedHash("a", "b").length());
	}
}
