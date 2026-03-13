package builderpattern;

import java.util.ArrayList;
import java.util.List;

public class MBAStudentBuilder extends StudentBuilder{
    @Override
    public StudentBuilder setSubjects() {
        List<String> subs = new ArrayList<>();
        subs.add("management");
        subs.add("stats");
        subs.add("leads");
        this.subjects = subs;
        return this;
    }
}
