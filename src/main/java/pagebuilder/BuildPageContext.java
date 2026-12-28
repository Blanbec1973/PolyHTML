package pagebuilder;

public class BuildPageContext {
	protected BuildPageStrategy buildPageStrategy;
	
	public BuildPageContext() {
		buildPageStrategy = new HomePageBuilder();
	}
	
	public void applyBuildPageStrategy(Object o) {
		buildPageStrategy.buildPage(o);
	}

	public void setBuildPageStrategy(BuildPageStrategy strategy) {
		this.buildPageStrategy = strategy;
	}
}
