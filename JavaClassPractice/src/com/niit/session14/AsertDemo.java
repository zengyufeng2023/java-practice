package com.niit.session14;

import cn.hutool.core.lang.Assert;
//使用第三方包的步骤：
/* 1.下载第三方的jar包
 * 2.在项目根路径创建lib文件夹(folder)
 * 3.把第三方包复制进去
 * 4.右键文件夹内的第三方jar包->build path --> add to build patch
 */
public class AsertDemo {
	public static void main(String[] args) {
		String str = "";
		String username = "trout";
//		断言的用处：判断某个值是否符合预期，如果不符合语句就抛出非法参数异常
//		Assert.notNull(str);
		Assert.notBlank(str);
		System.out.println(str.equals(username));
		
	}

}
