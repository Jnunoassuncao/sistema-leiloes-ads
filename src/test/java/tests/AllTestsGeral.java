package tests;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

@RunWith(Suite.class)
@SuiteClasses({
    LicitacaoTestValores.class,
    LicitacaoTestReputacoes.class,
    ReputacaoTest1.class,
    LeilaoTest.class,
    UserTest.class
})
public class AllTestsGeral {

}