package com.sadique.ideagen2.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.stream.IntStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import com.mongodb.MongoClient;
import com.sadique.ideagen2.dao.BasicChannelElementRepository;
import com.sadique.ideagen2.dao.BasicIdeaElementRepository;
import com.sadique.ideagen2.dao.IdeaConfigRepository;
import com.sadique.ideagen2.dao.IdeaRepository;
import com.sadique.ideagen2.model.BasicChannelElement;
import com.sadique.ideagen2.model.BasicIdeaElement;
import com.sadique.ideagen2.model.IdeaConfig;
import com.sadique.ideagen2.model.IdeaMemo;

@Service
public class RepoService {

	@Autowired BasicIdeaElementRepository bieRepo;
	@Autowired BasicChannelElementRepository bceRepo;
	@Autowired IdeaRepository ideaRepo;
	@Autowired IdeaConfigRepository ideaCategoryRepo;
	@Autowired NextSequenceService sequenceService;
	@Value("${ideaSeparator}")
	String ideaSeparator;
	
	@Value("${minElementsForIdeaGen}")
	int minElementsForIdeaGen;
	
	public List<BasicIdeaElement> addIdeaElement(BasicIdeaElement bie) {
			int ideaElementExistsCount;
			List<BasicIdeaElement> allBie = new ArrayList<BasicIdeaElement>();
			ideaElementExistsCount = bieRepo.findByIdeaElement(bie.getIdeaElement().toLowerCase()).size();
			
			// inserting only if the ideaElement doesn't already exist
			if(ideaElementExistsCount == 0)
			{
				bie.set_id(sequenceService.getNextSequence("basicIdeaElementSeq"));
				bie.setIdeaElement(bie.getIdeaElement().toLowerCase());
				bieRepo.save(bie);
			}
			for(BasicIdeaElement bieListItem : bieRepo.findByIdeaCategory(bie.getIdeaCategory()))
			{
				allBie.add(bieListItem);				
			}
			return allBie;
	}
	
	
	public List<IdeaConfig> addIdeaCategory(IdeaConfig ideaCategory) {
		int ideaCategoryExistsCount;
		List<IdeaConfig> allIdeaCategories = new ArrayList<IdeaConfig>();
		ideaCategoryExistsCount = ideaCategoryRepo.findByCategory(ideaCategory.getCategory().toLowerCase()).size();
		
		// inserting only if the ideaElement doesn't already exist
		if(ideaCategoryExistsCount == 0)
		{
			ideaCategory.set_id(sequenceService.getNextSequence("ideaCategorySeq"));
			ideaCategory.setCategory(ideaCategory.getCategory().toLowerCase());
			ideaCategoryRepo.save(ideaCategory);
		}
		for(IdeaConfig category : ideaCategoryRepo.findAll())
		{
			allIdeaCategories.add(category);	
		}
		return allIdeaCategories;
}
	
	public List<IdeaConfig> listCategory() {
		List<IdeaConfig> allIdeaCategories = new ArrayList<IdeaConfig>();
		for(IdeaConfig category : ideaCategoryRepo.findAll())
		{
			allIdeaCategories.add(category);
		}
		return allIdeaCategories;
}
	
	public List<BasicChannelElement> addChannelIdea(BasicIdeaElement bie) {
			BasicChannelElement bce = new BasicChannelElement();	
		int ideaElementExistsCount;
			List<BasicChannelElement> allBcie = new ArrayList<BasicChannelElement>();
			ideaElementExistsCount = bceRepo.findByIdeaElement(bie.getIdeaElement().toLowerCase()).size();
			
			// inserting only if the ideaElement doesn't already exist
			if(ideaElementExistsCount == 0)
			{
				bce.set_id(sequenceService.getNextSequence("basicChannelElementSeq"));
				bce.setIdeaElement(bie.getIdeaElement().toLowerCase());
				bceRepo.save(bce);
			}
			for(BasicChannelElement bieListItem : bceRepo.findAll())
			{
				allBcie.add(bieListItem);
				
			}
			return allBcie;
		
	}
	
	public List<BasicIdeaElement> generateIdea(int ideaLength, String ideaCategory) {
		List<BasicIdeaElement> allBie= bieRepo.findByIdeaCategory(ideaCategory);
		int totalElements = (int) allBie.size();
		if (totalElements < minElementsForIdeaGen) {
			return new ArrayList<BasicIdeaElement>();
		}
		System.out.println("RepoService.generateIdea() totalElements = " + totalElements);
		Random r1 = new Random();
		ArrayList<Integer> randomHolder = new ArrayList<Integer>(ideaLength);
		IntStream elementsStream = null;
		boolean duplicateFound = true;
		HashSet<Integer> dupCheck = new HashSet<Integer>();
		ArrayList<BasicIdeaElement> ideaElementsList;
		
		while (duplicateFound) {
			// generating an integer stream of size ideaLength with values ranging from 1 to total number of idea elements in db
			elementsStream =  r1.ints(1, totalElements).limit(ideaLength);
			randomHolder.clear();
			
			for (int i:elementsStream.toArray()) {
				duplicateFound = dupCheck.add(i) ? false : true;
				if (duplicateFound) {
					break;
				}
				else {
					randomHolder.add(i);
				}
			}
		}
		
		ideaElementsList = new ArrayList<BasicIdeaElement>();
		for (int i:randomHolder) {
			ideaElementsList.add(allBie.get(i));
		}
		/*MultiEntity mE = new MultiEntity();
		mE.setBieList(ideaElementsList);*/
		return ideaElementsList;
	}
	
	public List<BasicChannelElement> generateChannelIdea(int ideaLength) {
		int totalElements = (int) bceRepo.count();
		Random r1 = new Random();
		ArrayList<Integer> randomHolder = new ArrayList<Integer>(ideaLength);
		IntStream elementsStream = null;
		boolean duplicateFound = true;
		HashSet<Integer> dupCheck = new HashSet<Integer>();
		ArrayList<BasicChannelElement> ideaElementsList;
		
		while (duplicateFound) {
			// generating an integer stream of size ideaLength with values ranging from 1 to total number of idea elements in db
			elementsStream =  r1.ints(1, totalElements).limit(ideaLength);
			randomHolder.clear();
			
			for (int i:elementsStream.toArray()) {
				duplicateFound = dupCheck.add(i) ? false : true;
				if (duplicateFound) {
					break;
				}
				else {
					randomHolder.add(i);
				}
			}
		}
		
		ideaElementsList = new ArrayList<BasicChannelElement>();
		for (int i:randomHolder) {
			ideaElementsList.add(bceRepo.findBy_id(i));
		}
		/*MultiEntity mE = new MultiEntity();
		mE.setBieList(ideaElementsList);*/
		return ideaElementsList;
	}
	
	public List<IdeaMemo> saveIdea(List<String> ideaElements, String targetEntity) {
		String idea = new String();
		System.out.println("RepoService.saveIdea() ideaElements.size = " + ideaElements.size());
		for(String ideaElement: ideaElements) {
			idea = idea.concat(ideaElement).concat(ideaSeparator);
		}
		idea=idea.substring(0, idea.lastIndexOf(ideaSeparator));
		System.out.println("RepoService.saveIdea() idea = " + idea);
		List<String> testAll = Arrays.asList(idea.split(ideaSeparator));
		System.out.println("RepoService.saveIdea() testAll.size = " + testAll.size());
		for(String ideaElement: testAll) {
			System.out.println("RepoService.saveIdea() ideaElement = " + ideaElement);
		}
		// checking if there is an existing idea for the given category
		Query checkExistingIdeaQuery = new Query();
		checkExistingIdeaQuery.addCriteria(Criteria.where("ideaCategory").is(targetEntity).and("idea").is(idea));
		MongoOperations mongoOperation =
                (MongoOperations)
			    new MongoTemplate(new MongoClient("127.0.0.1"),"test");
			
		List<IdeaMemo> existingIdeas = mongoOperation.find(checkExistingIdeaQuery, IdeaMemo.class);
		System.out.println("RepoService.saveIdea() existingIdeas.size = " + existingIdeas.size());
		if(existingIdeas.size()==0) {
			IdeaMemo keeperIdea = new IdeaMemo();
			keeperIdea.set_id(sequenceService.getNextSequence("ideaSeq"));
			keeperIdea.setIdeaCategory(targetEntity);
			keeperIdea.setIdea(idea);
			ideaRepo.save(keeperIdea);
		}
		
		List<IdeaMemo> allIdeas = new ArrayList<IdeaMemo>();
		for(IdeaMemo fetchedIdea : ideaRepo.findByIdeaCategory(targetEntity))
		{
			allIdeas.add(fetchedIdea);
			
		}
		return allIdeas;
	}
	
	public List<IdeaMemo> viewIdeas(String targetEntity) {
		
		List<IdeaMemo> allIdeas = new ArrayList<IdeaMemo>();
		for(IdeaMemo fetchedIdea : ideaRepo.findByIdeaCategory(targetEntity))
		{
			allIdeas.add(fetchedIdea);			
		}
		return allIdeas;
	}
	
	public List<IdeaConfig> viewIdeaCategories() {

		return ideaCategoryRepo.findAll();
	}

	
	
}
