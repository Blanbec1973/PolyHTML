package catalog;

import java.nio.file.Path;

public class CatalogElement implements Comparable<CatalogElement> {
    private Path path;
    private int courseNumber;
    private Domain domain;
    private String subject;
    private int fileNumber;
    private int tpNumber;
    private int indexFile;

    public CatalogElement(Path path, int courseNumber, Domain domain, String subject, int fileNumber, int tpNumber) {
        this.path = path;
        this.courseNumber = courseNumber;
        this.domain = domain;
        this.subject = subject;
        this.fileNumber = fileNumber;
        this.tpNumber = tpNumber;
    }

    protected void calculateIndexFile() {
        if (this.domain == Domain.CONTREPOINT) {
            this.indexFile = this.courseNumber * 10000 + this.fileNumber;
            return;
        }
        if (this.domain == Domain.ARRANGEMENT) {
            this.indexFile = this.courseNumber * 10000 + 5000 + this.fileNumber;
            return;
        }

        int result;
        result = this.courseNumber * 100 ;
        if (this.domain == Domain.HARMONIE)
            result+=50;
        this.indexFile = result + this.fileNumber;
    }

    @Override
    public String toString() {
        return "CatalogElement{" +
                indexFile +
                ", path=" + path +
                ", courseNumber=" + courseNumber +
                ", domain=" + domain +
                ", subject='" + subject + '\'' +
                ", fileNumber=" + fileNumber +
                ", tpNumber=" + tpNumber +
                '}';
    }

    public Path getPath() {
        return path;
    }

    public int getCourseNumber() {
        return courseNumber;
    }

    public Domain getDomain() {
        return domain;
    }

    public String getSubject() {
        return subject;
    }

    public int getFileNumber() {
        return fileNumber;
    }

    public int getTpNumber() {
        return tpNumber;
    }
    public void setPath(Path path) {
        this.path = path;
    }

    public void setCourseNumber(int courseNumber) {
        this.courseNumber = courseNumber;
    }

    public void setDomain(Domain domain) {
        this.domain = domain;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setFileNumber(int fileNumber) {
        this.fileNumber = fileNumber;
    }

    public void setTpNumber(int tpNumber) {
        this.tpNumber = tpNumber;
    }


    @Override
    public int compareTo(CatalogElement o) {
        return Integer.compare(this.indexFile, o.indexFile);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null) {
            return false;
        }
        if (this.getClass() != o.getClass()) {
            return false;
        }
        CatalogElement o2 = (CatalogElement) o;
        return ((this.indexFile) == (o2.indexFile));
    }

    @Override
    public int hashCode() {
        return indexFile;
    }
    public void setCatalogElement(CatalogElement c) {
        this.path = c.getPath();
        this.courseNumber = c.courseNumber;
        this.domain = c.domain;
        this.subject = c.subject;
        this.fileNumber = c.fileNumber;
        this.tpNumber = c.tpNumber;
        this.indexFile = c.indexFile;
    }
}
