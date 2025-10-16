package com.sadique.ideagen2.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.sadique.ideagen2.dao.BasicChannelElementRepository;
import com.sadique.ideagen2.dao.BasicIdeaElementRepository;
import com.sadique.ideagen2.model.BasicIdeaElement;
import com.sadique.ideagen2.model.IdeaConfig;
import com.sadique.ideagen2.model.IdeaMemo;
import com.sadique.ideagen2.service.NextSequenceService;
import com.sadique.ideagen2.service.RepoService;

@Controller
public class MainController {
	
	@Autowired BasicIdeaElementRepository bieRepo;
	@Autowired BasicChannelElementRepository bceRepo;
	@Autowired NextSequenceService sequenceService;
	@Autowired RepoService repoService;
	
	private String ideaCategory;

	private int ideaLength;
	
	@Value("${ideaSeparator}")
	String ideaSeparator;
	
	@Value("${minElementsForIdeaGen}")
	int minElementsForIdeaGen;
	
	ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
	
    @RequestMapping("/greeting")
    public String greeting(@RequestParam(value="name", required=false, defaultValue="World") String name, Model model) {
        model.addAttribute("name", name);
        return "greeting";
    }

    

//	public ModelAndView indexPage(Map<String, Object> ideaStack) {
	@RequestMapping("/")
	public ModelAndView indexPage(ModelMap modelMap, @ModelAttribute("ideaCategory") IdeaConfig ideaCategory, BindingResult bindResult, ModelMap model) {
//		this is a way to delete specific documents in case of typo or similar reasons
//		BasicIdeaElement obj = (BasicIdeaElement) context.getBean("basicIdeaEntity");
//		bieRepo.delete(obj);
//		System.out.println("reduceSequenceCount = "+ sequenceService.reduceSequenceCount("basicChannelElementSeq"));

		// returning category selecting view in case category is not already selected
		if (categoryNotSelected()) {
			return enforceCategorySelection("");
		}
		else {
			ModelAndView mav = new ModelAndView("index");
			mav.addObject("command", new ArrayList<BasicIdeaElement>());
			mav.addObject("selectedIdeaCategory", this.getIdeaCategory());
			System.out.println("MainController.indexPage() this.getIdeaCategory() = " + this.getIdeaCategory());
			modelMap.addAttribute("selectedIdeaCategory", this.getIdeaCategory());
			return mav;
//			return new ModelAndView("index", "command", new ArrayList<BasicIdeaElement>());	
		}
	}
	
	@RequestMapping("/addBasicIdeaElementPage")
	public ModelAndView addideaElementPage() {
		if (categoryNotSelected())
		{
			return enforceCategorySelection("");
		}
		else {
			ModelAndView mav = new ModelAndView("addBasicIdeaElementPage");
			mav.addObject("command", new BasicIdeaElement());
			mav.addObject("selectedIdeaCategory", this.getIdeaCategory());
			return mav;
		}
		
	}
	
	@RequestMapping(value="/addBasicIdeaElement", method = RequestMethod.POST)
	public ModelAndView addBasicIdeaElement(@ModelAttribute BasicIdeaElement bie) {
		if (categoryNotSelected())
		{
			return enforceCategorySelection("");
		}
		else {
			bie.setIdeaCategory(this.ideaCategory);
			//below for landing on the idea elements list page
			ModelAndView mav = new ModelAndView("listOfBasicIdeaElements");
			mav.addObject("selectedIdeaCategory", this.getIdeaCategory());
			mav.addObject("allBie", repoService.addIdeaElement(bie));
			
			//below for remaining in the same add idea elements page
		/*	ModelAndView mav = new ModelAndView("addBasicIdeaElementPage");
			mav.addObject("command", new BasicIdeaElement());
			mav.addObject("selectedIdeaCategory", this.getIdeaCategory());*/
			
			return mav;
		}
		
	}
	
	@RequestMapping(value="/generateIdea", method = RequestMethod.POST)
	public ModelAndView generateIdea(HttpServletRequest req, @ModelAttribute("idea") IdeaMemo idea, BindingResult bindResult, ModelMap model) {
		ModelAndView mav = new ModelAndView("index");
		List<BasicIdeaElement> generatedIdea = repoService.generateIdea(ideaLength, this.ideaCategory);
		
		// repoService.generateIdea method will return an idea only if the idea elements
		// in the selected category are more than 20
		if (generatedIdea.size() == ideaLength) {
			mav.addObject("ideaElementsList", generatedIdea);
		}
		else {
			mav.addObject("ideaElementsList", null);
			mav.addObject("errorMessage", "Add at least "+  this.minElementsForIdeaGen +" idea elements in <b>" + 
					this.getIdeaCategory() + "</b>  before generating idea");
		}

		mav.addObject("selectedIdeaCategory", this.getIdeaCategory());
		return mav;
			
	}
	
	/*
	 * CLOSURE NOTES:
	 * attemting to get ideaElementsList123 to be shuffled here is sitill not working
	 * MultiEntity wrapping is also not working, the earlier attempt without this wrap was atleast returing an arraylist of
	 * size 3 which is expected but all the constituents were coming null here as well
	 * https://stackoverflow.com/questions/18689860/getting-back-the-object-from-jsp
	 * http://developer.ucsd.edu/develop/user-interface/building-a-form/form-binding-with-collections.html
	 * https://stackoverflow.com/questions/4253660/passing-an-object-from-jsp-page-back-to-servlet
	 * http://docs.spring.io/spring/docs/3.2.x/spring-framework-reference/html/view.html#view-jsp-formtaglib
	 * revert the MiltiEntity and proceed further
	 */
	@RequestMapping(value="/shuffleIdeaElements", method = RequestMethod.POST)
	public ModelAndView shuffleIdeaElements(HttpServletRequest req, @ModelAttribute("idea") IdeaMemo idea, BindingResult bindResult, ModelMap model) {
		
		ModelAndView mav = new ModelAndView("index");
		mav.addObject("selectedIdeaCategory", this.getIdeaCategory());
		if (idea==null || idea.getIdea()==null || idea.getIdea().isEmpty()) {
			mav.addObject("errorMessage", "Nothing to shuffle");
			mav.addObject("ideaElementsList", null);
			return mav;
		}
		List<String> ideaElements = Arrays.asList(idea.getIdea().split(","));
		Collections.shuffle(ideaElements);

		ArrayList<BasicIdeaElement> ideaElementsList = new ArrayList<BasicIdeaElement>();
		for (int i=0; i<ideaLength ; i++) {
			BasicIdeaElement bie = new BasicIdeaElement();	
			bie.setIdeaElement(ideaElements.get(i));
			ideaElementsList.add(bie);
		}
		mav.addObject("ideaElementsList", ideaElementsList);
		return mav;


	}
	

	
	@RequestMapping(value="/saveIdea", method = RequestMethod.POST)
	public ModelAndView saveIdea(HttpServletRequest req, @ModelAttribute("idea") IdeaMemo idea, BindingResult bindResult, ModelMap model) {
		if (idea==null || idea.getIdea()==null || idea.getIdea().isEmpty()) {
			ModelAndView mav = new ModelAndView("index");
			mav.addObject("selectedIdeaCategory", this.getIdeaCategory());
			mav.addObject("ideaElementsList", null);
			mav.addObject("errorMessage", "Nothing to save");
			return mav;
		}
		List<String> ideaElements = Arrays.asList(idea.getIdea().split(","));
		repoService.saveIdea(ideaElements, this.ideaCategory);
		
		ModelAndView mav = new ModelAndView("index");
		mav.addObject("selectedIdeaCategory", this.getIdeaCategory());
		mav.addObject("ideaElementsList", null);
		return mav;

	}
	
	@RequestMapping(value="/viewSavedIdeas", method = RequestMethod.POST)
	public ModelAndView viewSavedIdeas(ModelMap model) {
		
		List<IdeaMemo> ideaElements = repoService.viewIdeas(this.getIdeaCategory());
		System.out.println("MainController.viewSavedIdeas() ideaElements.size()" + ideaElements.size());
		for(int i=0; i<ideaElements.size(); i++) {
			ideaElements.get(i).setIdea(ideaElements.get(i).getIdea().replaceAll(ideaSeparator, "-"));
		}
		
		ModelAndView mav = new ModelAndView("listOfIdeas");
		mav.addObject("selectedIdeaCategory", this.getIdeaCategory());
		mav.addObject("ideaList", ideaElements);
		return mav;

	}
	
	
	@RequestMapping(value="/addIdeaCategoryPage", method = RequestMethod.POST)
	public ModelAndView viewCategories(ModelMap model) {
		return new ModelAndView("addIdeaCategory", "command", new IdeaConfig());

	}
	
	@RequestMapping(value="/addIdeaCategory", method = RequestMethod.POST)
	public ModelAndView addIdeaCategory(@ModelAttribute IdeaConfig ideaCategory) {

		return new ModelAndView("listOfIdeaCategories", "allIdeaCategories", repoService.addIdeaCategory(ideaCategory));

		
	}
	
	@RequestMapping("/selectCategory")
	public ModelAndView selectCategory(@ModelAttribute("ideaCategory") IdeaConfig ideaCategory, BindingResult bindResult, ModelMap model) {

		return enforceCategorySelection("");
	}
	
	@RequestMapping("/categoryChanged")
	public ModelAndView categoryChanged(ModelMap modelMap, @ModelAttribute("ideaCategory") IdeaConfig ideaCategory, BindingResult bindResult, ModelMap model) {

		if(ideaCategory.getCategory()==null || "" == ideaCategory.getCategory()) {
			return enforceCategorySelection("Please select a valid category");
		}
		this.setIdeaCategory(ideaCategory.getCategory());
		this.setIdeaLength(ideaCategory.getIdeaLength());
		ModelAndView mav = new ModelAndView("index");
		mav.addObject("command", new ArrayList<BasicIdeaElement>());
		modelMap.addAttribute("selectedIdeaCategory", this.getIdeaCategory());
		return mav;
	}
	
	
	@RequestMapping(value="/login")
	public ModelAndView login() {
		return new ModelAndView("login", "loginPlaceholder", null);
	}



	public String getIdeaCategory() {
		return ideaCategory;
	}

	public void setIdeaCategory(String ideaCategory) {
		this.ideaCategory = ideaCategory;
	}

	
	public int getIdeaLength() {
		return ideaLength;
	}

	public void setIdeaLength(int ideaLength) {
		this.ideaLength = ideaLength;
	}



	private boolean categoryNotSelected() {
		if (this.getIdeaCategory() == null || this.getIdeaCategory().isEmpty()) {
		return true;}
		else
			return false;
	}
	
	private ModelAndView enforceCategorySelection(String errorMessage) {
		
		List<IdeaConfig> ideaCategories = repoService.viewIdeaCategories();
		if (ideaCategories.size()>0) {
			Map <String, String> categories = new HashMap<String, String>();
			for (IdeaConfig ideaCategoryFromRepo: ideaCategories) {
			categories.put(ideaCategoryFromRepo.getCategory(), ideaCategoryFromRepo.getCategory());
			}
			ModelAndView mav = new ModelAndView("selectIdeaCategory");
			mav.addObject("categories", categories);
			mav.addObject("errorMessage", errorMessage);
			return mav;
		}
		else {
			return new ModelAndView("addIdeaCategory", "command", new IdeaConfig());
		}
			
	}
/*	@InitBinder
	void initBinder(final WebDataBinder binder) {
	    binder.setAllowedFields("testStr", "bieList");
	}*/

}