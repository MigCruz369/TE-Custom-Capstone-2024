
    package com.techelevator.custom.dao;

    import com.techelevator.custom.model.Service;
    import org.junit.jupiter.api.Assertions;
    import org.junit.jupiter.api.BeforeEach;
    import org.junit.jupiter.api.Test;
    import java.util.List;

    public class JdbcServiceDaoTest extends BaseDaoTest {
        private final String T1_Components = "Foam covered detailed hand wash.Paint sealant for protection and longer lasting clean.Complete wheel and tire cleaning and dressing for a fresh, bold, look.Glass, grill, cracks and crevices cleaned for a sleek look in every detail.";
        private final String T2_Components = "Cloth shampoo and stain removal to get rid of oil, grease, grime and odors.Leather cleaning and conditioning for UV protection without that greasy shine.Glass, vinyl, rubber, trim and door jambs scrubbed clean.Dash, center console and steering wheel cleaned to restore elegance of your ride.";
        private final String T3_Components = "All interior and exterior services included.Get a top to bottom make over for your ride with awesome savings on the side.Additional hour of focused cleaning for your booking to guarantee we wash away all of your concerns.V.I.P. scheduling and customer care to provide a stress free experience.";
        private final String T4_Components = "Coming Soon. Still in beta. Currently training associates.";
        private final String [] T1_ARRAY = T1_Components.split("\\.");
        private final String [] T2_ARRAY = T2_Components.split("\\.");
        private final String [] T3_ARRAY = T3_Components.split("\\.");
        private final String [] T4_ARRAY = T4_Components.split("\\.");
        private final Service TESTIE_1 = new Service(1,"Exterior Reset", 25, T1_ARRAY ,
                "Not just a quick wash, but a preservation of your vehicle, satisfaction, and peace of mind!",
                "Exterior cleaning starting at");
        private final Service TESTIE_2 = new Service(2,"Interior Refresh", 35, T2_ARRAY,"A deep reset to remove odors, stains and soiling from every crack and crevice of your interior surfaces!",
                "Interior cleaning starting at");
        private final Service TESTIE_3 = new Service(3,"Complete Detail", 45, T3_ARRAY, "Let us take your vehicle through a complete make over! Removing lingering stains and odors from your interior to eliminating the bug guts and dirt dimming your paint''s shine!",
                "Complete details starting at");
        private final Service TESTIE_4 = new Service(4, "Paint Correction", 65, T4_ARRAY, "Coming Soon!","Call for pricing!");
        private final Service TESTIE_CRUD = new Service(0,"Bodily Fluid Clean Up", 85, T4_ARRAY, "Bodily Fluid Clean Up Coming Soon!","Call for Bodily Fluid pricing!");
        private JdbcServiceDao serviceDao;
        @BeforeEach
        public void setUp() {
            serviceDao = new JdbcServiceDao(dataSource);
        }

        @Test
        public void getServiceById_Hp (){
            Service service = serviceDao.getServiceById(4);

            Assertions.assertEquals(TESTIE_4,service);
            Assertions.assertEquals(TESTIE_4.getServiceRateHourly(),service.getServiceRateHourly());
        }

        @Test
        public void getServiceById_FailCase (){
            Service service = serviceDao.getServiceById(65);

            Assertions.assertNull(service);
        }

        @Test
        public void allServicesOffered_HP (){
            List<Service> allActualServicesPulled = serviceDao.allServicesOffered();

            Assertions.assertEquals(4,allActualServicesPulled.size());
            Assertions.assertEquals(TESTIE_1,allActualServicesPulled.get(0));
            Assertions.assertEquals(TESTIE_4,allActualServicesPulled.get(3));
        }

        @Test
        public void createService (){
            Service service = serviceDao.createService(TESTIE_CRUD);

            Assertions.assertEquals(TESTIE_CRUD.getServiceRateHourly(),service.getServiceRateHourly());
            Assertions.assertEquals(TESTIE_CRUD.getServiceType(),service.getServiceType());
        }

        @Test
        public void updateService (){
            Service service = serviceDao.updateService(4,TESTIE_CRUD);

            Assertions.assertEquals(TESTIE_CRUD.getServiceRateHourly(),service.getServiceRateHourly());
            Assertions.assertEquals(TESTIE_CRUD.getServiceType(),service.getServiceType());
        }

        @Test
        public void deleteService (){
            Assertions.assertTrue(serviceDao.deleteService(3));
            Assertions.assertNull(serviceDao.getServiceById(3));
        }
    }

