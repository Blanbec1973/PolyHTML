package view;

import catalog.Catalog;
import catalog.Domain;
import pagebuilder.BuildPageContext;
import pagebuilder.CoursePageBuilder;
import pagebuilder.DomainPageBuilder;

public class View {
    private final Catalog catalog;

    public View(Catalog catalog) {
        this.catalog = catalog;
    }

    public void buildSite() {
        BuildPageContext ctx = new BuildPageContext();
        ctx.applyBuildPageStrategy("Polyphonies");

        ctx.setBuildPageStrategy(new DomainPageBuilder(Domain.HARMONIE));
        ctx.applyBuildPageStrategy(this.catalog);

        ctx.setBuildPageStrategy(new DomainPageBuilder(Domain.CONTREPOINT));
        ctx.applyBuildPageStrategy(this.catalog);

        ctx.setBuildPageStrategy(new DomainPageBuilder(Domain.MELODIE));
        ctx.applyBuildPageStrategy(this.catalog);

        ctx.setBuildPageStrategy(new DomainPageBuilder(Domain.ARRANGEMENT));
        ctx.applyBuildPageStrategy(this.catalog);

        ctx.setBuildPageStrategy(new CoursePageBuilder());
        ctx.applyBuildPageStrategy(this.catalog);


    }



}
