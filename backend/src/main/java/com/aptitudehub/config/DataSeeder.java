package com.aptitudehub.config;

import com.aptitudehub.model.Problem;
import com.aptitudehub.repository.ProblemRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class DataSeeder {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    @Bean
    public CommandLineRunner seedData(ProblemRepository repo) {
        return args -> {
            if (repo.count() > 0) { log.info("DB already seeded ({} problems).", repo.count()); return; }
            log.info("Seeding problems...");
            List<Problem> problems = buildAll();
            repo.saveAll(problems);
            log.info("Seeded {} problems.", problems.size());
        };
    }

    private Problem p(String name, String question, List<String> opts, String answer,
                      String hint, String topic, String tag, Problem.Difficulty diff) {
        return Problem.builder()
                .name(name).question(question).options(opts).answer(answer)
                .hint(hint).topic(topic).tag(tag).difficulty(diff).build();
    }

    private List<String> o(String a, String b, String c, String d) { return List.of(a, b, c, d); }

    private List<Problem> buildAll() {
        List<Problem> ps = new ArrayList<>();

        // ── AREA ──
        ps.add(p("Rectangle Area","One side of a rectangular field is 15m and one diagonal is 17m. Find area.",o("100","110","120","130"),"120 m²","Use Pythagoras","Area","Rectangle",Problem.Difficulty.Easy));
        ps.add(p("Lawn Dimensions","A lawn has sides in ratio 2:3 and area 1/6 hectare. Find dimensions.",o("30m,50m","33⅓m,50m","25m,60m","40m,45m"),"33⅓m and 50m","Let sides=2x,3x","Area","Rectangle",Problem.Difficulty.Medium));
        ps.add(p("Carpeting Cost","Room 13m×9m. Carpet width 75cm at Rs12.40/m. Find cost.",o("1934.40","1834.40","2034.40","1734.40"),"Rs 1934.40","Area×rate","Area","Rectangle",Problem.Difficulty.Hard));
        ps.add(p("Rectangle Dimensions","Diagonal=17cm, perimeter=46cm. Find area.",o("100","110","120","130"),"120 cm²","Use x+y=23 and x²+y²=289","Area","Rectangle",Problem.Difficulty.Easy));
        ps.add(p("Rectangle Change","Breadth=x, length=2x. Length down 5, breadth up 5, area up 75. Find original area.",o("300","400","500","600"),"800 cm²","Form equation","Area","Rectangle",Problem.Difficulty.Medium));
        ps.add(p("Measurement Error","Length 5% excess, breadth 4% deficit. Error % in area?",o("0.8%","1%","1.2%","2%"),"0.8%","Multiply factors","Area","Rectangle",Problem.Difficulty.Hard));
        ps.add(p("Gravel Path","110m×65m plot, path 2.5m wide inside. Cost at 80 paise/m².",o("Rs680","Rs700","Rs720","Rs750"),"Rs680","Outer-inner area","Area","Rectangle",Problem.Difficulty.Easy));
        ps.add(p("Third Square","Perimeters 40cm and 32cm. Third square area=difference. Find perimeter.",o("20","22","24","26"),"24 cm","Find side from area","Area","Square",Problem.Difficulty.Medium));
        ps.add(p("Square Tiles","Room 5m44cm×3m74cm. Least square tiles?",o("160","170","176","180"),"176","Use HCF","Area","Square",Problem.Difficulty.Hard));
        ps.add(p("Square Area","Diagonal of square=3.8m. Find area.",o("7.22","7.5","6.8","8.0"),"7.22 m²","A=d²/2","Area","Square",Problem.Difficulty.Easy));
        ps.add(p("Ratio of Areas","Diagonals of squares in ratio 2:5. Ratio of areas?",o("2:5","4:25","5:4","25:4"),"4:25","Area∝diagonal²","Area","Square",Problem.Difficulty.Medium));
        ps.add(p("Side Increased","Each side increased by 25%. % increase in area?",o("50%","56.25%","62.5%","75%"),"56.25%","Area∝side²","Area","Square",Problem.Difficulty.Hard));
        ps.add(p("Original Perimeter","Length down 4, breadth up 3 → same area. Find original perimeter.",o("40","45","50","55"),"50 cm","Solve xy=(x-4)(y+3)","Area","Rectangle",Problem.Difficulty.Easy));
        ps.add(p("Triangle Area","Sides 13,14,15 cm. Find area.",o("84","86","90","96"),"84 cm²","Use Heron formula","Area","Triangle",Problem.Difficulty.Medium));
        ps.add(p("Right Triangle","Base=12cm hypotenuse=13cm. Find area.",o("30","36","42","48"),"30 cm²","Pythagoras for height","Area","Triangle",Problem.Difficulty.Hard));
        ps.add(p("Isosceles Triangle","Altitude=8cm, perimeter=32cm. Find area.",o("48","60","72","80"),"60 cm²","Altitude bisects base","Area","Triangle",Problem.Difficulty.Easy));
        ps.add(p("Equilateral Altitude","Find altitude of equilateral triangle side 3√3 cm.",o("3","4","4.5","6"),"4.5 cm","h=√3·a/2","Area","Triangle",Problem.Difficulty.Medium));
        ps.add(p("Parallelogram Height","Base twice height, area 72 cm². Find height.",o("4","5","6","8"),"6 cm","Area=bh","Area","Parallelogram",Problem.Difficulty.Hard));
        ps.add(p("Rhombus Area","Side=20cm, one diagonal=24cm. Find area.",o("768","800","840","384"),"384 cm²","Diagonals perpendicular","Area","Rhombus",Problem.Difficulty.Easy));
        ps.add(p("Trapezium Sides","Area=475cm², height=19cm, diff=4cm. Find parallel sides.",o("27,23","25,21","30,26","29,25"),"27 cm and 23 cm","Area formula","Area","Trapezium",Problem.Difficulty.Medium));
        ps.add(p("Rope Length","Area grazed=9856 m². Find rope length.",o("54","56","58","60"),"56 m","Area=πr²","Area","Circle",Problem.Difficulty.Hard));
        ps.add(p("Fencing Cost","Circular field 13.86 hectares. Fencing at Rs4.40/m.",o("5608","5808","6008","6208"),"Rs5808","Find r then circumference","Area","Circle",Problem.Difficulty.Easy));
        ps.add(p("Wheel RPM","Wheel diameter 140cm, speed 66kmph. RPM?",o("200","225","250","275"),"250","Distance/min ÷ circumference","Area","Circle",Problem.Difficulty.Medium));
        ps.add(p("Wheel Radius","1000 revolutions cover 88km. Find radius.",o("10","12","14","16"),"14 m","Distance per revolution","Area","Circle",Problem.Difficulty.Hard));
        ps.add(p("Race Track","Inner circumference 440m, track width 14m. Outer radius?",o("70","78","84","98"),"84 m","Find inner radius first","Area","Circle",Problem.Difficulty.Easy));
        ps.add(p("Sector Radius","120° sector area=9 3/7 cm². Find radius.",o("2","3","4","5"),"3 cm","Sector area formula","Area","Sector",Problem.Difficulty.Medium));
        ps.add(p("Ratio Circles","Ratio of incircle and circumcircle areas of a square.",o("1:2","1:1","2:1","1:4"),"1:2","Use radii of circles","Area","Circle",Problem.Difficulty.Hard));
        ps.add(p("Radius Decreased","Radius decreased by 50%. % decrease in area?",o("25%","50%","75%","80%"),"75%","Area∝r²","Area","Circle",Problem.Difficulty.Easy));

        // ── AVERAGES ──
        ps.add(p("Teacher Weight","Class of 40 avg 55 kg. Teacher added, avg up 0.5. Teacher weight?",o("75 kg","73 kg","77 kg","79 kg"),"77 kg","Compare totals","Averages","Average Addition",Problem.Difficulty.Easy));
        ps.add(p("Error Correction","Avg of 30 students=45. One misread 40 instead of 50. Correct avg?",o("45.33","46","46.33","44.5"),"45.33","Correct the total","Averages","Average Correction",Problem.Difficulty.Medium));
        ps.add(p("New Average Age","25 people avg 30 yrs. 50-yr old enters. New avg?",o("31","32","30.8","30.5"),"30.8","Add age, divide by 26","Averages","Average Addition",Problem.Difficulty.Hard));
        ps.add(p("Manager Salary","10 employees avg ₹40000. Manager added, avg up ₹4000. Manager salary?",o("₹90000","₹88000","₹84000","₹80000"),"₹80000","Compare totals","Averages","Average Addition",Problem.Difficulty.Easy));
        ps.add(p("Friends Age","Avg age of A,B,C is 26. After 4 yrs A=30. Present avg of B and C?",o("27","25","26","28"),"27","Find A's present age","Averages","Average Age",Problem.Difficulty.Medium));
        ps.add(p("Consecutive Numbers","Average of 7 consecutive numbers is 27. Largest?",o("31","32","33","34"),"31","Avg is middle number","Averages","Consecutive Numbers",Problem.Difficulty.Hard));
        ps.add(p("Cricketer Average","Batting avg 50 after 20 innings. Scores 70 next. New avg?",o("50.5","51","51.5","52"),"50.5","New total runs","Averages","Batting Average",Problem.Difficulty.Easy));
        ps.add(p("Removed Number","Avg of 8 numbers=20. One removed, avg=19. Removed number?",o("26","27","28","29"),"28","Diff in totals","Averages","Average Removal",Problem.Difficulty.Medium));
        ps.add(p("Average Speed","3 equal distances at 30,40,60 km/hr. Average speed?",o("40","42","45","46"),"42","Harmonic mean","Averages","Average Speed",Problem.Difficulty.Hard));
        ps.add(p("Natural Numbers","Average of first 10 natural numbers?",o("5","5.5","6","6.5"),"5.5","Sum formula","Averages","Basic Average",Problem.Difficulty.Easy));

        // ── CALENDAR ──
        ps.add(p("Jan 1 2008","Jan 1 2007 was Monday. Jan 1 2008?",o("Monday","Tuesday","Wednesday","Sunday"),"Tuesday","2007=ordinary+1 odd day","Calendar","Calendar",Problem.Difficulty.Easy));
        ps.add(p("Jan 1 2009","Jan 1 2008 was Tuesday. Jan 1 2009?",o("Monday","Wednesday","Thursday","Sunday"),"Thursday","2008=leap+2 odd days","Calendar","Calendar",Problem.Difficulty.Medium));
        ps.add(p("8 Dec 2006","8 Dec 2007=Saturday. 8 Dec 2006?",o("Sunday","Thursday","Tuesday","Friday"),"Friday","Back 1 ordinary year","Calendar","Calendar",Problem.Difficulty.Hard));
        ps.add(p("6 Mar 2004","6 Mar 2005=Monday. 6 Mar 2004?",o("Sunday","Saturday","Tuesday","Wednesday"),"Saturday","2004 leap effect","Calendar","Calendar",Problem.Difficulty.Easy));
        ps.add(p("Same Calendar","Calendar for 2007 same as?",o("2014","2016","2017","2018"),"2018","Total odd days=0","Calendar","Calendar",Problem.Difficulty.Medium));
        ps.add(p("April 2001 Wednesdays","Dates of Wednesday in April 2001?",o("1,8,15,22,29","2,9,16,23,30","4,11,18,25","3,10,17,24"),"4,11,18,25","Find day on 1 April","Calendar","Calendar",Problem.Difficulty.Hard));
        ps.add(p("17 June 1998","Day on 17 June 1998?",o("Monday","Tuesday","Wednesday","Thursday"),"Wednesday","Odd day method","Calendar","Calendar",Problem.Difficulty.Easy));
        ps.add(p("28 May 2006","Day on 28 May 2006?",o("Thursday","Friday","Saturday","Sunday"),"Sunday","Odd day count","Calendar","Calendar",Problem.Difficulty.Medium));
        ps.add(p("15 Aug 2010","Day on 15 August 2010?",o("Sunday","Monday","Tuesday","Friday"),"Sunday","Odd day count","Calendar","Calendar",Problem.Difficulty.Hard));
        ps.add(p("After 61 Days","Today Monday. Day after 61 days?",o("Wednesday","Saturday","Tuesday","Thursday"),"Saturday","61 mod 7=5","Calendar","Calendar",Problem.Difficulty.Easy));
        ps.add(p("Last Century Day","Last day of a century cannot be?",o("Monday","Wednesday","Tuesday","Friday"),"Tuesday","Century odd-day cycle","Calendar","Calendar",Problem.Difficulty.Medium));
        ps.add(p("Leap Year","Which is NOT a leap year?",o("700","800","1200","2000"),"700","Century÷400 rule","Calendar","Calendar",Problem.Difficulty.Hard));
        ps.add(p("Weeks and Days","Days in x weeks x days?",o("7x²","8x","14x","7"),"8x","Convert weeks","Calendar","Calendar",Problem.Difficulty.Easy));
        ps.add(p("Jan 1 2010","Jan 1 2006=Sunday. Jan 1 2010?",o("Sunday","Saturday","Friday","Wednesday"),"Friday","Count 2006-2009 odd days","Calendar","Calendar",Problem.Difficulty.Medium));
        ps.add(p("8 Feb 2004","8 Feb 2005=Tuesday. 8 Feb 2004?",o("Tuesday","Monday","Sunday","Wednesday"),"Sunday","2004 leap year","Calendar","Calendar",Problem.Difficulty.Hard));

        // ── PROFIT & LOSS ──
        ps.add(p("Gain Percent","Buys Rs27.50, sells Rs28.60. Gain%?",o("2%","3%","4%","5%"),"4%","Gain%=(Gain/CP)×100","Profit & Loss","Profit %",Problem.Difficulty.Easy));
        ps.add(p("Loss Percent","Bought Rs490, sold Rs465.50. Loss%?",o("3%","4%","5%","6%"),"5%","Loss%=(Loss/CP)×100","Profit & Loss","Loss %",Problem.Difficulty.Medium));
        ps.add(p("Find SP","CP=Rs56.25, gain=20%. Find SP.",o("Rs65.50","Rs67.50","Rs68.25","Rs70"),"Rs67.50","SP=120% of CP","Profit & Loss","Selling Price",Problem.Difficulty.Hard));
        ps.add(p("Find CP","SP=Rs40.60, gain=16%. Find CP.",o("Rs34","Rs35","Rs36","Rs37"),"Rs35","CP=SP×100/116","Profit & Loss","Cost Price",Problem.Difficulty.Easy));
        ps.add(p("Watch Problem","5% loss at Rs1140. Price for 5% profit?",o("Rs1200","Rs1240","Rs1260","Rs1280"),"Rs1260","Find CP first","Profit & Loss","Profit & Loss",Problem.Difficulty.Medium));
        ps.add(p("Book Profit","Sold Rs27.50 at 10% profit. If sold Rs25.75, gain/loss%?",o("2% profit","3% profit","4% profit","5% loss"),"3% profit","Find CP first","Profit & Loss","Profit %",Problem.Difficulty.Hard));
        ps.add(p("Articles Ratio","CP of 21 articles=SP of 18 articles. Gain%?",o("15%","16.67%","18%","20%"),"16.67%","Assume CP/article=1","Profit & Loss","Profit %",Problem.Difficulty.Easy));
        ps.add(p("Cloth","Selling 33m=CP of 22m. Gain%?",o("40%","50%","60%","70%"),"50%","Compare SP and CP","Profit & Loss","Profit %",Problem.Difficulty.Medium));
        ps.add(p("Bananas","Bought 6 for Rs10, sold 4 for Rs6. Gain/loss%?",o("5% loss","10% loss","10% gain","20% loss"),"10% loss","LCM method","Profit & Loss","Loss %",Problem.Difficulty.Hard));
        ps.add(p("Toffees","Bought 3 for Re1. How many for Re1 to gain 50%?",o("1","2","3","4"),"2","SP of 3=150% CP","Profit & Loss","Unitary Method",Problem.Difficulty.Easy));
        ps.add(p("Sugar Mixture","80kg@Rs13.50 + 120kg@Rs16. SP/kg for 16% gain?",o("Rs16.80","Rs17.20","Rs17.40","Rs17.60"),"Rs17.40","Find mixture CP","Profit & Loss","Mixture Profit",Problem.Difficulty.Medium));
        ps.add(p("Pure Ghee","Ghee Rs100/kg+oil Rs50/kg. Sold Rs96 for 20% profit. Ratio?",o("2:3","3:2","1:2","2:1"),"3:2","Alligation","Profit & Loss","Mixture Profit",Problem.Difficulty.Hard));
        ps.add(p("Dishonest Dealer","Uses 960g instead of 1kg. Gain%?",o("4.17%","4.5%","5%","6%"),"4.17%","False weight formula","Profit & Loss","False Weight",Problem.Difficulty.Easy));
        ps.add(p("Chain Profit","Mfr+10%, whole+15%, retail+25%, price=Rs1265. Production cost?",o("Rs750","Rs800","Rs850","Rs900"),"Rs800","Reverse percentages","Profit & Loss","Successive Profit",Problem.Difficulty.Medium));
        ps.add(p("Cooker","Bought at 9/10 of SP, sold 8% above SP. Gain%?",o("18%","20%","22%","25%"),"20%","Compare CP and receipt","Profit & Loss","Profit %",Problem.Difficulty.Hard));
        ps.add(p("Reduced Price","Selling 2/3 of original SP→10% loss. Gain% at original price?",o("25%","30%","35%","40%"),"35%","Find CP from new SP","Profit & Loss","Profit %",Problem.Difficulty.Easy));
        ps.add(p("Tradesman","20% loss; +Rs100 SP→5% gain. Find CP.",o("Rs300","Rs350","Rs400","Rs450"),"Rs400","Diff=25% CP","Profit & Loss","Cost Price",Problem.Difficulty.Medium));
        ps.add(p("Article Profit","25% profit. If bought 20% less, sold Rs10.50 less→30% gain. Find CP.",o("Rs40","Rs45","Rs50","Rs55"),"Rs50","Form equations","Profit & Loss","Cost Price",Problem.Difficulty.Hard));
        ps.add(p("Two Flats","Gain 16% on one flat and loss 16% on other. Net?",o("2.56% loss","2.56% gain","No profit","1% loss"),"2.56% loss","Equal investment formula","Profit & Loss","Profit & Loss",Problem.Difficulty.Easy));
        ps.add(p("Dealer Articles","3/4 at 20% gain, rest at CP. Overall gain%?",o("10%","12%","15%","20%"),"15%","Weighted average","Profit & Loss","Profit %",Problem.Difficulty.Medium));
        ps.add(p("Horse and Carriage","Bought for Rs3000. Horse+20%, carriage-10%, overall+2%. Horse CP?",o("Rs1000","Rs1200","Rs1500","Rs1800"),"Rs1200","Form equation","Profit & Loss","Profit & Loss",Problem.Difficulty.Hard));
        ps.add(p("Equivalent Discount","Single discount = 20%,10%,5%?",o("30%","31.6%","32%","33%"),"31.6%","Multiply complements","Profit & Loss","Discount",Problem.Difficulty.Easy));
        ps.add(p("Successive Discounts","List Rs150, sold Rs105. Second disc=12.5%. First disc?",o("15%","20%","25%","30%"),"20%","Reverse discount","Profit & Loss","Discount",Problem.Difficulty.Medium));
        ps.add(p("Markup Discount","Marked 50% above CP, 25% discount. Gain%?",o("10%","12.5%","15%","20%"),"12.5%","SP=75% of MP","Profit & Loss","Discount & Profit",Problem.Difficulty.Hard));
        ps.add(p("Marked Price","Mark above CP to gain 33% after 5% discount?",o("35%","38%","40%","42%"),"40%","Assume CP=100","Profit & Loss","Marked Price",Problem.Difficulty.Easy));

        // ── TIME & WORK ──
        ps.add(p("One Day Work","A does a job in 10 days. Work per day?",o("1/8","1/10","1/12","1/15"),"1/10","1-day work=1/n","Time & Work","One Day Work",Problem.Difficulty.Easy));
        ps.add(p("Combined Work","A in 10 days, B in 20 days. Together?",o("5 days","6.67 days","8 days","10 days"),"6.67 days","Add rates","Time & Work","Combined Work",Problem.Difficulty.Medium));
        ps.add(p("A and B","A+B finish in 12 days, A alone in 18 days. B alone?",o("24","30","36","40"),"36","Subtract rates","Time & Work","Combined Work",Problem.Difficulty.Hard));
        ps.add(p("Find C","A+B+C=8 days, A+B=12 days. C alone?",o("18","20","24","30"),"24","Subtract rates","Time & Work","Combined Work",Problem.Difficulty.Easy));
        ps.add(p("Efficiency","A twice as efficient as B. B=12 days. A takes?",o("4","5","6","8"),"6","Efficiency ∝ 1/Time","Time & Work","Efficiency",Problem.Difficulty.Medium));
        ps.add(p("ABC Together","A+B=18d, B+C=24d, A+C=36d. All three?",o("12","14","16","18"),"16","Pairwise rates","Time & Work","Combined Work",Problem.Difficulty.Hard));
        ps.add(p("Men Days","6 men in 9 days. Men needed in 3 days?",o("12","15","18","21"),"18","Men×Days=constant","Time & Work","Men and Days",Problem.Difficulty.Easy));
        ps.add(p("A B C Work","A=5d, B=10d, C=20d. Together?",o("2.5","2.86","3","3.5"),"2.86","Add rates","Time & Work","Combined Work",Problem.Difficulty.Medium));
        ps.add(p("Pipes Fill","Pipe A fills 12hr, B fills 16hr. Together?",o("5.5","6","6.86","7"),"6.86","Add filling rates","Time & Work","Pipes & Cisterns",Problem.Difficulty.Hard));
        ps.add(p("Leak Problem","Pipe fills tank in 10hr. Leak empties in 15hr. Together?",o("20hr","25hr","30hr","40hr"),"30hr","Net rate=1/10-1/15","Time & Work","Pipes & Cisterns",Problem.Difficulty.Easy));

        // ── CLOCKS ──
        ps.add(p("Hour Hand Angle","Started at noon. By 10 min past 5, hour hand turned through?",o("145°","150°","155°","160°"),"155°","Hour hand=0.5°/min","Clocks","Clocks",Problem.Difficulty.Easy));
        ps.add(p("Hour Hand Rotation","Clock at 8am, moved to 2pm. Degrees rotated?",o("144°","150°","168°","180°"),"180°","6 hrs × 30°","Clocks","Clocks",Problem.Difficulty.Medium));
        ps.add(p("Angle at 8:40","Angle between hands at 8:40?",o("120°","125°","130°","135°"),"130°","Use |30H-5.5M|","Clocks","Clocks",Problem.Difficulty.Hard));
        ps.add(p("Angle at 8:30","Angle between hands at 8:30?",o("80°","75°","60°","105°"),"75°","Use clock angle formula","Clocks","Clocks",Problem.Difficulty.Easy));
        ps.add(p("Angle at 4:20","Angle between hands at 4:20?",o("0°","10°","5°","20°"),"10°","Use |30H-5.5M|","Clocks","Clocks",Problem.Difficulty.Medium));
        ps.add(p("Inclined Angle","Angle at 15 min past 5?",o("58.5°","64°","67.5°","72.5°"),"64°","Use angle formula","Clocks","Clocks",Problem.Difficulty.Hard));
        ps.add(p("Reflex Angle","Reflex angle at 10:25?",o("180°","192.5°","195°","197.5°"),"197.5°","360 - smaller angle","Clocks","Clocks",Problem.Difficulty.Easy));
        ps.add(p("Coincidences","How many times hands coincide in a day?",o("20","21","22","24"),"22","Known clock fact","Clocks","Clocks",Problem.Difficulty.Medium));
        ps.add(p("Straight Lines","How many times hands are straight in a day?",o("22","24","44","48"),"44","Opposite + coincide","Clocks","Clocks",Problem.Difficulty.Hard));
        ps.add(p("Right Angles","How many times hands at right angle in a day?",o("22","24","44","48"),"44","Known clock fact","Clocks","Clocks",Problem.Difficulty.Easy));
        ps.add(p("Opposite Straight","Hands in straight line opposite direction per day?",o("20","22","24","48"),"22","Known clock fact","Clocks","Clocks",Problem.Difficulty.Medium));
        ps.add(p("Clock Loss","Hands coincide every 64 min. Loss per day?",o("32 8/11 min","36 5/11 min","90 min","96 min"),"32 8/11 min","Compare to 65 5/11","Clocks","Clocks",Problem.Difficulty.Hard));
        ps.add(p("Coincide 3-4","Hands coincide between 3 and 4 o'clock at?",o("5 1/11 min","12 4/11 min","13 4/11 min","16 4/11 min"),"16 4/11 min","Coincidence formula","Clocks","Clocks",Problem.Difficulty.Easy));
        ps.add(p("Coincide 9-10","Hands together between 9 and 10?",o("45 min past 9","49 1/11 min past 9","50 min past 9","48 2/11 min past 9"),"49 1/11 min past 9","Coincidence formula","Clocks","Clocks",Problem.Difficulty.Medium));
        ps.add(p("Straight Not Together","Straight line but not together between 7 and 8?",o("5 min past 7","5 2/11 min past 7","5 3/11 min past 7","5 5/11 min past 7"),"5 5/11 min past 7","Opposite formula","Clocks","Clocks",Problem.Difficulty.Hard));
        ps.add(p("Opposite 4-5","Hands point opposite between 4 and 5?",o("45 min past 4","40 min past 4","50 4/11 min past 4","54 6/11 min past 4"),"54 6/11 min past 4","Opposite formula","Clocks","Clocks",Problem.Difficulty.Easy));
        ps.add(p("Right Angle 5:30-6","Right angle between 5:30 and 6?",o("43 5/11 min past 5","43 7/11 min past 5","40 min past 5","45 min past 5"),"43 7/11 min past 5","Right-angle condition","Clocks","Clocks",Problem.Difficulty.Medium));
        ps.add(p("Fast Clock","Watch 2min slow Mon noon, 4min 48s fast next Mon 2pm. When correct?",o("2pm Tuesday","2pm Wednesday","3pm Thursday","1pm Friday"),"3pm Thursday","Proportional gain","Clocks","Clocks",Problem.Difficulty.Hard));
        ps.add(p("Gaining Watch","Gains 5s in 3min, set right 7am. Shows 4:15pm. True time?",o("59 7/12 min past 3","58 7/11 min past 3","2 3/11 min past 4","4:00 pm"),"59 7/12 min past 3","Use gain ratio","Clocks","Clocks",Problem.Difficulty.Easy));

        return ps;
    }
}
