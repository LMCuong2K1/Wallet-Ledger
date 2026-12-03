package io.github.lmcuong2k1.walletledger.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(
		scanBasePackages = {
				"io.github.lmcuong2k1.walletledger.application",
				"io.github.lmcuong2k1.walletledger.rest",
				"io.github.lmcuong2k1.walletledger.service",
		}
)
public class WalletledgerApplication {

	public static void main(String[] args) {
		SpringApplication.run(WalletledgerApplication.class, args);
	}

}
