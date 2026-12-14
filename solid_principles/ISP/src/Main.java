package ISP.src;

import ISP.src.isp.BackendDeveloper;
import ISP.src.isp.DevOpsEngineer;
import ISP.src.isp.QAEngineer;


public class Main {
    public static void main(String[] args) {
        BackendDeveloper backendDeveloper = new BackendDeveloper();
        backendDeveloper.writeCode();
        backendDeveloper.testCode();

        QAEngineer qaEngineer = new QAEngineer();
        qaEngineer.testCode();

        DevOpsEngineer devOpsEngineer = new DevOpsEngineer();
        devOpsEngineer.deployCode();
    }
}
