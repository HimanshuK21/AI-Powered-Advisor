package com.financial.advisor.service;

import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

@Component
public class InjectionService implements CommandLineRunner {
	
	private final VectorStore vectorStore;
	
	@Value("classpath:/docs/uni-report.pdf")
	private Resource marketPDF;
	
	public InjectionService (VectorStore vectorStore) {
		this.vectorStore = vectorStore;
	}

	@Override
	public void run(String... args) throws Exception {
		var pdfReader = new TikaDocumentReader(marketPDF);
		TextSplitter textSplitter = new TokenTextSplitter();
		vectorStore.accept(textSplitter.apply(pdfReader.get()));
	}
	
	

}
