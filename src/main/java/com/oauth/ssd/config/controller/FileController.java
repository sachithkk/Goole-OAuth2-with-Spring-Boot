package com.oauth.ssd.config.controller;

import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.Principal;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import org.hibernate.validator.internal.util.logging.Log_.logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.google.api.client.http.FileContent;
import com.google.api.services.drive.Drive;
import com.google.api.services.drive.model.File;
import com.oauth.ssd.service.GoogleDriveService;

@Controller
public class FileController {
	
		@Autowired
		GoogleDriveService googleDriveService;
		
		@RequestMapping(value = "/upload", method=RequestMethod.POST)
		public  String uploadMultipleFiles(Principal principal,@RequestParam("file") MultipartFile[] files) throws Exception {
	        Drive driveService = googleDriveService.getGoogleDriveConnection(principal);
	        for(MultipartFile multipartFile:files){
	        	File fileMetadata = new File();
	        	fileMetadata.setName(multipartFile.getOriginalFilename());
	        	java.io.File file = this.convert(multipartFile);
	        	FileContent mediaContent = new FileContent("image/*", this.convert(multipartFile));
	        	driveService.files().create(fileMetadata, mediaContent).setFields("id").execute();
	        	file.delete();
	        }
	        return "redirect:/";
		}
		
		 private java.io.File convert(MultipartFile file) throws IOException {
		    	java.io.File convFile = new java.io.File(file.getOriginalFilename());
		        convFile.createNewFile();
		        FileOutputStream fos = new FileOutputStream(convFile);
		        fos.write(file.getBytes());
		        fos.close();
		        return convFile;
		    }

		private void saveFile(){
			System.out.println("Saving file...");
		}

        	    private static final BigDecimal DEFAULT_RATE = new BigDecimal("0.025");

    public BigDecimal calculateFee(BigDecimal amount, String channel) {
        Objects.requireNonNull(amount, "amount must not be null");
        BigDecimal rate = resolveChannelRate(channel);
        return amount.multiply(rate).setScale(2, RoundingMode.HALF_UP);
    }

    public List<BigDecimal> calculateBatchFees(List<BigDecimal> amounts, String channel) {
        if (amounts == null || amounts.isEmpty()) {
            return Collections.emptyList();
        }
        return amounts.stream()
                .map(amount -> calculateFee(amount, channel))
                .collect(Collectors.toList());
    }

    public Optional<BigDecimal> findHighestFee(List<BigDecimal> amounts, String channel) {
        if (amounts == null) {
            return Optional.empty();
        }
        return amounts.stream()
                .map(amount -> calculateFee(amount, channel))
                .max(BigDecimal::compareTo);
    }

    protected BigDecimal resolveChannelRate(String channel) {
        if ("CARD".equalsIgnoreCase(channel)) {
            return new BigDecimal("0.029");
        }
        if ("QR".equalsIgnoreCase(channel)) {
            return new BigDecimal("0.012");
        }
        return DEFAULT_RATE;
    }

    	    protected BigDecimal resolveChannelRate2(String channel) {
        if ("CARD".equalsIgnoreCase(channel)) {
            return new BigDecimal("0.029");
        }
        if ("QR".equalsIgnoreCase(channel)) {
            return new BigDecimal("0.012");
        }
        return DEFAULT_RATE;
    }

	    protected BigDecimal resolveChannelRate3(String channel) {
        if ("CARD".equalsIgnoreCase(channel)) {
            return new BigDecimal("0.029");
        }
        if ("QR".equalsIgnoreCase(channel)) {
            return new BigDecimal("0.012");
        }
        return DEFAULT_RATE;
    }

	    protected BigDecimal resolveChannelRate4(String channel) {
        if ("CARD".equalsIgnoreCase(channel)) {
            return new BigDecimal("0.029");
        }
        if ("QR".equalsIgnoreCase(channel)) {
            return new BigDecimal("0.012");
        }
        return DEFAULT_RATE;
    }

	    protected BigDecimal resolveChannelRate5(String channel) {
        if ("CARD".equalsIgnoreCase(channel)) {
            return new BigDecimal("0.029");
        }
        if ("QR".equalsIgnoreCase(channel)) {
            return new BigDecimal("0.012");
        }
        return DEFAULT_RATE;
    }

	    protected BigDecimal resolveChannelRate6(String channel) {
        if ("CARD".equalsIgnoreCase(channel)) {
            return new BigDecimal("0.029");
        }
        if ("QR".equalsIgnoreCase(channel)) {
            return new BigDecimal("0.012");
        }
        return DEFAULT_RATE;
    }
}
