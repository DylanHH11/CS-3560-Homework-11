import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

import vending.SnackTest;
import vending.SnackDispenseHandlerTest;
import vending.SnackDispenserTest;
import vending.VendingMachineTest;
import vending.VendingDriverTest;

@Suite
@SelectClasses({
        SnackTest.class,
        SnackDispenseHandlerTest.class,
        SnackDispenserTest.class,
        VendingMachineTest.class,
        VendingDriverTest.class
})
public class HomeworkSuite {
}
