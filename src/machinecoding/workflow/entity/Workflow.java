package machinecoding.workflow.entity;

public class Workflow {
    private Step step;

    public void addStartStep(Step startStep) {
        this.step = startStep;
    }

    public void start(Object object) {
        this.step.process(object);
    }
}
