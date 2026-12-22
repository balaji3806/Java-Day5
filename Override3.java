package DAY5;


class Examination {
    void calculateResult() {
        System.out.println("General Result");
    }
}

class TheoryExamination extends Examination {
    void calculateResult() {
        System.out.println("Theory Result: 78");
    }
}

class PracticalExamination extends Examination {
    void calculateResult() {
        System.out.println("Practical Result: 86");
    }
}

class ProjectExamination extends Examination {
    void calculateResult() {
        System.out.println("Project Result: 87");
    }
}

public class Override3 {
    public static void main(String[] args) {

        Examination e[] = {
            new TheoryExamination(),
            new PracticalExamination(),
            new ProjectExamination()
        };

        for (int i = 0; i < 3; i++) {
            e[i].calculateResult();
        }
    }
}
