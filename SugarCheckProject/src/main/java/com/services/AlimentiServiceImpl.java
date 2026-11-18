package com.services;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entities.Alimenti;
import com.repositories.AlimentiCaricamentoRepository;
import com.repositories.AlimentiRepository;

import jakarta.transaction.Transactional;

@Service
public class AlimentiServiceImpl implements AlimentiService {
	
	
	@Autowired
	private AlimentiRepository aRepository;
	@Autowired
	private AlimentiCaricamentoRepository bRepository;
	
	@Override
	public List<Alimenti> findAll() {
		return (List<Alimenti>) aRepository.findAll();
	}
	@Override
	public Alimenti findById(Integer codiceAlimenti) throws Exception {
		Optional <Alimenti> alimenti = aRepository.findById(codiceAlimenti);
		if (alimenti.isPresent()) {
			return alimenti.get();
		}
		throw new Exception("Il codice alimenti con titolo " + codiceAlimenti + " non e' stato trovato");
	}
	@Transactional
	@Override
	public Alimenti save(Alimenti alimenti) {
		return aRepository.save(alimenti);
	}
	
	@Override
	public void deleteById(Integer codiceAlimenti) throws Exception {
		if (!aRepository.existsById(codiceAlimenti)) {
			aRepository.deleteById(codiceAlimenti);
		}	
	}
	@Override
	public Alimenti updateById(Integer codiceAlimenti, Alimenti alimenti) throws Exception {
		if(aRepository.existsById(codiceAlimenti)) {
			return aRepository.save(alimenti);
		}else {
			throw new Exception("Id not Found");
		}
		
	
	}
	@Override
	public void loadDataFromCsv(String filePath) throws Exception {
		  try {	
			  BufferedReader br = new BufferedReader(new FileReader(filePath));
	            String line;
	            br.readLine();
	            while ((line = br.readLine()) != null) {
	                String[] data = line.split(";");
	                Alimenti alimenti = new Alimenti();
	                alimenti.setCodiceAlimenti(Integer.parseInt(data[0]));
	                alimenti.setNomeProdotto(data[1]);
	                alimenti.setMarca(data[2]);
	                String data2 = data[3].replaceAll(".","");
	                double cal =(Double.parseDouble(data[3]));
	                double gra =(Double.parseDouble(data[4]));
	                double car =(Double.parseDouble(data[5]));
	                double zuc =(Double.parseDouble(data[6]));
	                double fib =(Double.parseDouble(data[7]));
	                double pro =(Double.parseDouble(data[8]));
	                double sal =(Double.parseDouble(data[9]));
	                alimenti.setCalorie(cal);
	                alimenti.setGrassi(gra > 100 ? 0 : gra);
	                alimenti.setCarboidrati(car > 100 ? 0 : car);
	                alimenti.setZucchero(zuc > 100 ? 0 : zuc);
	                alimenti.setFibre(fib > 100 ? 0 : fib);
	                alimenti.setProteine(pro > 100 ? 0 : pro);
	                alimenti.setSale(sal > 100 ? 0 : sal);
	                bRepository.save(alimenti);
	             
	            }
	            br.close();
	        } catch (IOException e) {
	            e.printStackTrace();
	            throw new Exception("Errore durante il caricamento del file CSV", e);
	        }
	    }
	
	@Override
	public List<Alimenti> findBynomeProdotto(String nomeProdotto) throws Exception {
		List<Alimenti> alimenti = aRepository.findBynomeProdotto(nomeProdotto);
		if(alimenti.isEmpty()) {
			throw new Exception("Il prodotto chiamato "+ nomeProdotto +" non è stato trovato");
		}
		return alimenti;
	}
	@Override
	public List<Alimenti> findBymarca(String marca) throws Exception {
		List<Alimenti> Brand = aRepository.findBymarca(marca);
		if(Brand.isEmpty()) {
			throw new Exception("Il prodotto dell'azienda "+ marca +" non è stato trovato");
		}
		return Brand;
	}
	  public List<Alimenti> findByNomeProdottoContaining(String nomeProdotto) {
	        return bRepository.findByNomeProdottoContaining(nomeProdotto);
	    }
	  public List<Alimenti> findByNomeProdottoStartingWith(String nomeProdotto) {
	        return bRepository.findByNomeProdottoStartingWith(nomeProdotto);
	    }
	  
	  
	  
	 
	}
	

	
		
	


