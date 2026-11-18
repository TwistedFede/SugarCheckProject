package com;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import com.services.AlimentiServiceImpl;
@SpringBootApplication
public class DataLoaderRunner implements CommandLineRunner{

	@Autowired
    private AlimentiServiceImpl alimentiaerviceImpl;
	
	@Override
	public void run(String... args) throws Exception {
		alimentiaerviceImpl.loadDataFromCsv("src/main/resources/DatasetCompleto2.csv");
		
	}

}
