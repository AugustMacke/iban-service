package iban.config;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.UUID;

import iban.infrastructure.BankRepository;
import iban.infrastructure.CountryRepository;
import iban.model.bank.Bank;
import iban.model.country.Country;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
@Slf4j
public class BasicDataGenerator {

    private final CountryRepository countryRepository;
    private final BankRepository bankRepository;

    @PostConstruct
    void generateBasicData() {
        log.info("Generating basic data...");
        createCountries();
        createGermanBanks();
        log.info("Generating basic data finished.");
    }

    private void createGermanBanks() {
        String csvFile = "blz-aktuell-csv-data.csv";
        String line;
        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            while ((line = br.readLine()) != null) {
                String[] columns = line.split(";");
                if (columns.length < 3)
                    continue; // skip invalid lines
                String identificationCodeRaw = columns[0].trim();
                String identificationCode = identificationCodeRaw.substring(1, identificationCodeRaw.length() - 1);
                String nameRaw = columns[2].trim();
                String name = nameRaw.substring(1, nameRaw.length() - 1);
                Bank bank = Bank.builder()
                    .id(UUID.randomUUID())
                    .identificationCode(identificationCode)
                    .name(name)
                    .build();
                log.debug("Saving bank: {} - {}", identificationCode, name);
                bankRepository.save(bank);
            }
        } catch (IOException e) {
            log.error("Error reading bank data CSV", e);
        }
    }

    private void createCountries() {
        Country egypt = Country.builder()
            .id(UUID.randomUUID())
            .name("Ägypten")
            .code("EG")
            .ibanLength(29)
            .ibanFormat("EGpp bbbb ssss kkkk kkkk kkkk kkkk k")
            .build();
        Country albania = Country.builder()
            .id(UUID.randomUUID())
            .name("Albanien")
            .code("AL")
            .ibanLength(28)
            .ibanFormat("ALpp bbbs sssK kkkk kkkk kkkk kkkk")
            .build();
        Country algeria = Country.builder()
            .id(UUID.randomUUID())
            .name("Algerien")
            .code("DZ")
            .ibanLength(24)
            .ibanFormat("DZpp bbbs ssss kkkk kkkk kkKK")
            .build();
        Country andorra = Country.builder()
            .id(UUID.randomUUID())
            .name("Andorra")
            .code("AD")
            .ibanLength(24)
            .ibanFormat("ADpp bbbb ssss kkkk kkkk kkkk")
            .build();
        Country angola = Country.builder()
            .id(UUID.randomUUID())
            .name("Angola")
            .code("AO")
            .ibanLength(25)
            .ibanFormat("AOpp bbbb ssss kkkk kkkk kkkK K")
            .build();
        Country azerbaijan = Country.builder()
            .id(UUID.randomUUID())
            .name("Aserbaidschan")
            .code("AZ")
            .ibanLength(28)
            .ibanFormat("AZpp bbbb kkkk kkkk kkkk kkkk kkkk")
            .build();
        Country bahrain = Country.builder()
            .id(UUID.randomUUID())
            .name("Bahrain")
            .code("BH")
            .ibanLength(22)
            .ibanFormat("BHpp bbbb kkkk kkkk kkkk kk")
            .build();
        Country belarus = Country.builder()
            .id(UUID.randomUUID())
            .name("Belarus")
            .code("BY")
            .ibanLength(28)
            .ibanFormat("BYpp ssss bbbb kkkk kkkk kkkk kkkk")
            .build();
        Country belgium = Country.builder()
            .id(UUID.randomUUID())
            .name("Belgien")
            .code("BE")
            .ibanLength(16)
            .ibanFormat("BEpp bbbk kkkk kkKK")
            .build();
        Country benin = Country.builder()
            .id(UUID.randomUUID())
            .name("Benin")
            .code("BJ")
            .ibanLength(28)
            .ibanFormat("BJpp bbbb bsss sskk kkkk kkkk kkKK")
            .build();
        Country bosnia = Country.builder()
            .id(UUID.randomUUID())
            .name("Bosnien und Herzegowina")
            .code("BA")
            .ibanLength(20)
            .ibanFormat("BApp bbbs sskk kkkk kkKK")
            .build();
        Country brazil = Country.builder()
            .id(UUID.randomUUID())
            .name("Brasilien")
            .code("BR")
            .ibanLength(29)
            .ibanFormat("BRpp bbbb bbbb ssss skkk kkkk kkkk k")
            .build();
        Country virginIslands = Country.builder()
            .id(UUID.randomUUID())
            .name("Britische Jungferninseln")
            .code("VG")
            .ibanLength(24)
            .ibanFormat("VGpp bbbb kkkk kkkk kkkk kkkk")
            .build();
        Country bulgaria = Country.builder()
            .id(UUID.randomUUID())
            .name("Bulgarien")
            .code("BG")
            .ibanLength(22)
            .ibanFormat("BGpp bbbb ssss ddkk kkkk kk")
            .build();
        Country burkinaFaso = Country.builder()
            .id(UUID.randomUUID())
            .name("Burkina Faso")
            .code("BF")
            .ibanLength(27)
            .ibanFormat("BFpp bbbb bsss sskk kkkk kkkk kKK")
            .build();
        Country burundi = Country.builder()
            .id(UUID.randomUUID())
            .name("Burundi")
            .code("BI")
            .ibanLength(27)
            .ibanFormat("BIpp bbbb bsss sskk kkkk kkkk kkk")
            .build();
        Country costaRica = Country.builder()
            .id(UUID.randomUUID())
            .name("Costa Rica")
            .code("CR")
            .ibanLength(22)
            .ibanFormat("CRpp 0kkk kkkk kkkk kkkk kk")
            .build();
        Country ivoryCoast = Country.builder()
            .id(UUID.randomUUID())
            .name("Côte d’Ivoire (Elfenbeinküste)")
            .code("CI")
            .ibanLength(28)
            .ibanFormat("CIpp bbbb bsss sskk kkkk kkkk kkKK")
            .build();
        Country denmark = Country.builder()
            .id(UUID.randomUUID())
            .name("Dänemark")
            .code("DK")
            .ibanLength(18)
            .ibanFormat("DKpp bbbb kkkk kkkk kK")
            .build();
        Country germany = Country.builder()
            .id(UUID.randomUUID())
            .name("Deutschland")
            .code("DE")
            .ibanLength(22)
            .ibanFormat("DEpp bbbb bbbb kkkk kkkk kk")
            .build();
        Country dominicanRepublic = Country.builder()
            .id(UUID.randomUUID())
            .name("Dominikanische Republik")
            .code("DO")
            .ibanLength(28)
            .ibanFormat("DOpp bbbb kkkk kkkk kkkk kkkk kkkk")
            .build();
        Country elSalvador = Country.builder()
            .id(UUID.randomUUID())
            .name("El Salvador")
            .code("SV")
            .ibanLength(28)
            .ibanFormat("SVpp bbbb kkkk kkkk kkkk kkkk kkkk")
            .build();
        Country estonia = Country.builder()
            .id(UUID.randomUUID())
            .name("Estland")
            .code("EE")
            .ibanLength(20)
            .ibanFormat("EEpp bbkk kkkk kkkk kkkK")
            .build();
        Country falklandIslands = Country.builder()
            .id(UUID.randomUUID())
            .name("Falklandinseln")
            .code("FK")
            .ibanLength(18)
            .ibanFormat("FKpp bbkk kkkk kkkk kk")
            .build();
        Country faroeIslands = Country.builder()
            .id(UUID.randomUUID())
            .name("Färöer")
            .code("FO")
            .ibanLength(18)
            .ibanFormat("FOpp bbbb kkkk kkkk kK")
            .build();
        Country finland = Country.builder()
            .id(UUID.randomUUID())
            .name("Finnland")
            .code("FI")
            .ibanLength(18)
            .ibanFormat("FIpp bbbb bbkk kkkk kK")
            .build();
        Country france = Country.builder()
            .id(UUID.randomUUID())
            .name("Frankreich")
            .code("FR")
            .ibanLength(27)
            .ibanFormat("FRpp bbbb bsss sskk kkkk kkkk kKK")
            .build();
        Country gabon = Country.builder()
            .id(UUID.randomUUID())
            .name("Gabun")
            .code("GA")
            .ibanLength(27)
            .ibanFormat("GApp bbbb bsss sskk kkkk kkkk kKK")
            .build();
        Country georgia = Country.builder()
            .id(UUID.randomUUID())
            .name("Georgien")
            .code("GE")
            .ibanLength(22)
            .ibanFormat("GEpp bbkk kkkk kkkk kkkk kk")
            .build();
        Country gibraltar = Country.builder()
            .id(UUID.randomUUID())
            .name("Gibraltar")
            .code("GI")
            .ibanLength(23)
            .ibanFormat("GIpp bbbb kkkk kkkk kkkk kkk")
            .build();
        Country greece = Country.builder()
            .id(UUID.randomUUID())
            .name("Griechenland")
            .code("GR")
            .ibanLength(27)
            .ibanFormat("GRpp bbbs sssk kkkk kkkk kkkk kkk")
            .build();
        Country greenland = Country.builder()
            .id(UUID.randomUUID())
            .name("Grönland")
            .code("GL")
            .ibanLength(18)
            .ibanFormat("GLpp bbbb kkkk kkkk kK")
            .build();
        Country guatemala = Country.builder()
            .id(UUID.randomUUID())
            .name("Guatemala")
            .code("GT")
            .ibanLength(28)
            .ibanFormat("GTpp bbbb kkkk kkkk kkkk kkkk kkkk")
            .build();
        Country iraq = Country.builder()
            .id(UUID.randomUUID())
            .name("Irak")
            .code("IQ")
            .ibanLength(23)
            .ibanFormat("IQpp bbbb sssk kkkk kkkk kkk")
            .build();
        Country iran = Country.builder()
            .id(UUID.randomUUID())
            .name("Iran")
            .code("IR")
            .ibanLength(26)
            .ibanFormat("IRpp kkkk kkkk kkkk kkkk kkkk kk")
            .build();
        Country ireland = Country.builder()
            .id(UUID.randomUUID())
            .name("Irland")
            .code("IE")
            .ibanLength(22)
            .ibanFormat("IEpp bbbb ssss sskk kkkk kk")
            .build();
        Country iceland = Country.builder()
            .id(UUID.randomUUID())
            .name("Island")
            .code("IS")
            .ibanLength(26)
            .ibanFormat("ISpp bbbb sskk kkkk XXXX XXXX XX")
            .build();
        Country israel = Country.builder()
            .id(UUID.randomUUID())
            .name("Israel")
            .code("IL")
            .ibanLength(23)
            .ibanFormat("ILpp bbbs sskk kkkk kkkk kkk")
            .build();
        Country italy = Country.builder()
            .id(UUID.randomUUID())
            .name("Italien")
            .code("IT")
            .ibanLength(27)
            .ibanFormat("ITpp Kbbb bbss sssk kkkk kkkk kkk")
            .build();
        Country jordan = Country.builder()
            .id(UUID.randomUUID())
            .name("Jordanien")
            .code("JO")
            .ibanLength(30)
            .ibanFormat("JOpp bbbb ssss kkkk kkkk kkkk kkkk kk")
            .build();
        Country cameroon = Country.builder()
            .id(UUID.randomUUID())
            .name("Kamerun")
            .code("CM")
            .ibanLength(27)
            .ibanFormat("CMpp bbbb bsss sskk kkkk kkkk kKK")
            .build();
        Country capeVerde = Country.builder()
            .id(UUID.randomUUID())
            .name("Kap Verde")
            .code("CV")
            .ibanLength(25)
            .ibanFormat("CVpp bbbb ssss kkkk kkkk kkkK K")
            .build();
        Country kazakhstan = Country.builder()
            .id(UUID.randomUUID())
            .name("Kasachstan")
            .code("KZ")
            .ibanLength(20)
            .ibanFormat("KZpp bbbk kkkk kkkk kkkk")
            .build();
        Country qatar = Country.builder()
            .id(UUID.randomUUID())
            .name("Katar")
            .code("QA")
            .ibanLength(29)
            .ibanFormat("QApp bbbb kkkk kkkk kkkk kkkk kkkk k")
            .build();
        Country congo = Country.builder()
            .id(UUID.randomUUID())
            .name("Kongo (Brazzaville)")
            .code("CG")
            .ibanLength(27)
            .ibanFormat("CGpp bbbb bsss sskk kkkk kkkk kKK")
            .build();
        Country kosovo = Country.builder()
            .id(UUID.randomUUID())
            .name("Kosovo")
            .code("XK")
            .ibanLength(20)
            .ibanFormat("XKpp bbbb kkkk kkkk kkkk")
            .build();
        Country croatia = Country.builder()
            .id(UUID.randomUUID())
            .name("Kroatien")
            .code("HR")
            .ibanLength(21)
            .ibanFormat("HRpp bbbb bbbk kkkk kkkk k")
            .build();
        Country kuwait = Country.builder()
            .id(UUID.randomUUID())
            .name("Kuwait")
            .code("KW")
            .ibanLength(30)
            .ibanFormat("KWpp bbbb kkkk kkkk kkkk kkkk kkkk kk")
            .build();
        Country latvia = Country.builder()
            .id(UUID.randomUUID())
            .name("Lettland")
            .code("LV")
            .ibanLength(21)
            .ibanFormat("LVpp bbbb kkkk kkkk kkkk k")
            .build();
        Country libya = Country.builder()
            .id(UUID.randomUUID())
            .name("Libyen")
            .code("LY")
            .ibanLength(25)
            .ibanFormat("LYpp bbbs sskk kkkk kkkk kkkk k")
            .build();
        Country lebanon = Country.builder()
            .id(UUID.randomUUID())
            .name("Libanon")
            .code("LB")
            .ibanLength(28)
            .ibanFormat("LBpp bbbb kkkk kkkk kkkk kkkk kkkk")
            .build();
        Country liechtenstein = Country.builder()
            .id(UUID.randomUUID())
            .name("Liechtenstein")
            .code("LI")
            .ibanLength(21)
            .ibanFormat("LIpp bbbb bkkk kkkk kkkk k")
            .build();
        Country lithuania = Country.builder()
            .id(UUID.randomUUID())
            .name("Litauen")
            .code("LT")
            .ibanLength(20)
            .ibanFormat("LTpp bbbb bkkk kkkk kkkk")
            .build();
        Country luxembourg = Country.builder()
            .id(UUID.randomUUID())
            .name("Luxemburg")
            .code("LU")
            .ibanLength(20)
            .ibanFormat("LUpp bbbk kkkk kkkk kkkk")
            .build();
        Country madagascar = Country.builder()
            .id(UUID.randomUUID())
            .name("Madagaskar")
            .code("MG")
            .ibanLength(27)
            .ibanFormat("MGpp bbbb bsss sskk kkkk kkkk kKK")
            .build();
        Country mali = Country.builder()
            .id(UUID.randomUUID())
            .name("Mali")
            .code("ML")
            .ibanLength(28)
            .ibanFormat("MLpp bbbb bsss sskk kkkk kkkk kkKK")
            .build();
        Country malta = Country.builder()
            .id(UUID.randomUUID())
            .name("Malta")
            .code("MT")
            .ibanLength(31)
            .ibanFormat("MTpp bbbb ssss skkk kkkk kkkk kkkk kkk")
            .build();
        Country morocco = Country.builder()
            .id(UUID.randomUUID())
            .name("Marokko")
            .code("MA")
            .ibanLength(28)
            .ibanFormat("MApp kkkk kkkk kkkk kkkk kkkk kkkk")
            .build();
        Country mauritania = Country.builder()
            .id(UUID.randomUUID())
            .name("Mauretanien")
            .code("MR")
            .ibanLength(27)
            .ibanFormat("MRpp bbbb bsss sskk kkkk kkkk kKK")
            .build();
        Country mauritius = Country.builder()
            .id(UUID.randomUUID())
            .name("Mauritius")
            .code("MU")
            .ibanLength(30)
            .ibanFormat("MUpp bbbb bbss kkkk kkkk kkkk kkkK KK")
            .build();
        Country moldova = Country.builder()
            .id(UUID.randomUUID())
            .name("Moldau")
            .code("MD")
            .ibanLength(24)
            .ibanFormat("MDpp bbkk kkkk kkkk kkkk kkkk")
            .build();
        Country monaco = Country.builder()
            .id(UUID.randomUUID())
            .name("Monaco")
            .code("MC")
            .ibanLength(27)
            .ibanFormat("MCpp bbbb bsss sskk kkkk kkkk kKK")
            .build();
        Country mongolia = Country.builder()
            .id(UUID.randomUUID())
            .name("Mongolei")
            .code("MN")
            .ibanLength(20)
            .ibanFormat("MNpp bbbb kkkk kkkk kkkk")
            .build();
        Country montenegro = Country.builder()
            .id(UUID.randomUUID())
            .name("Montenegro")
            .code("ME")
            .ibanLength(22)
            .ibanFormat("MEpp bbbk kkkk kkkk kkkk KK")
            .build();
        Country mozambique = Country.builder()
            .id(UUID.randomUUID())
            .name("Mosambik")
            .code("MZ")
            .ibanLength(25)
            .ibanFormat("MZpp bbbb ssss kkkk kkkk kkkK K")
            .build();
        Country netherlands = Country.builder()
            .id(UUID.randomUUID())
            .name("Niederlande")
            .code("NL")
            .ibanLength(18)
            .ibanFormat("NLpp bbbb kkkk kkkk kk")
            .build();
        Country northMacedonia = Country.builder()
            .id(UUID.randomUUID())
            .name("Nordmazedonien")
            .code("MK")
            .ibanLength(19)
            .ibanFormat("MKpp bbbk kkkk kkkk kKK")
            .build();
        Country nicaragua = Country.builder()
            .id(UUID.randomUUID())
            .name("Nicaragua")
            .code("NI")
            .ibanLength(24)
            .ibanFormat("NIpp bbbb kkkk kkkk kkkk kkkk")
            .build();
        Country norway = Country.builder()
            .id(UUID.randomUUID())
            .name("Norwegen")
            .code("NO")
            .ibanLength(15)
            .ibanFormat("NOpp bbbb kkkk kkK")
            .build();
        Country austria = Country.builder()
            .id(UUID.randomUUID())
            .name("Österreich")
            .code("AT")
            .ibanLength(20)
            .ibanFormat("ATpp bbbb bkkk kkkk kkkk")
            .build();
        Country timorLeste = Country.builder()
            .id(UUID.randomUUID())
            .name("Osttimor")
            .code("TL")
            .ibanLength(23)
            .ibanFormat("TLpp bbbk kkkk kkkk kkkk kKK")
            .build();
        Country pakistan = Country.builder()
            .id(UUID.randomUUID())
            .name("Pakistan")
            .code("PK")
            .ibanLength(24)
            .ibanFormat("PKpp bbbb rrkk kkkk kkkk kkkk")
            .build();
        Country palestine = Country.builder()
            .id(UUID.randomUUID())
            .name("Palästinensische Autonomiegebiete")
            .code("PS")
            .ibanLength(29)
            .ibanFormat("PSpp bbbb rrrr rrrr rkkk kkkk kkkk k")
            .build();
        Country poland = Country.builder()
            .id(UUID.randomUUID())
            .name("Polen")
            .code("PL")
            .ibanLength(28)
            .ibanFormat("PLpp bbbs sssK kkkk kkkk kkkk kkkk")
            .build();

        Country portugal = Country.builder()
            .id(UUID.randomUUID())
            .code("PT")
            .name("Portugal")
            .ibanLength(25)
            .ibanFormat("PTpp bbbb ssss kkkk kkkk kkkK K")
            .build();

        Country rumania = Country.builder()
            .id(UUID.randomUUID())
            .code("RO")
            .name("Rumänien")
            .ibanLength(24)
            .ibanFormat("ROpp bbbb kkkk kkkk kkkk kkkk")
            .build();

        Country russia = Country.builder()
            .id(UUID.randomUUID())
            .code("RU")
            .name("Russland")
            .ibanLength(33)
            .ibanFormat("RUpp bbbb bbbb bsss sskk kkkk kkkk kkkk k")
            .build();

        Country sanMarino = Country.builder()
            .id(UUID.randomUUID())
            .code("SM")
            .name("San Marino")
            .ibanLength(27)
            .ibanFormat("SMpp Kbbb bbss sssk kkkk kkkk kkk")
            .build();

        Country saoTome = Country.builder()
            .id(UUID.randomUUID())
            .code("ST")
            .name("São Tomé und Príncipe")
            .ibanLength(25)
            .ibanFormat("STpp bbbb ssss kkkk kkkk kkkK K")
            .build();

        Country saudiArabia = Country.builder()
            .id(UUID.randomUUID())
            .code("SA")
            .name("Saudi-Arabien")
            .ibanLength(24)
            .ibanFormat("SApp bbkk kkkk kkkk kkkk kkkk")
            .build();

        Country sweden = Country.builder()
            .id(UUID.randomUUID())
            .code("SE")
            .name("Schweden")
            .ibanLength(24)
            .ibanFormat("SEpp bbbk kkkk kkkk kkkk kkkK")
            .build();

        Country schweiz = Country.builder()
            .id(UUID.randomUUID())
            .code("CH")
            .name("Schweiz")
            .ibanLength(21)
            .ibanFormat("CHpp bbbb bkkk kkkk kkkk k")
            .build();
        Country senegal = Country.builder()
            .id(UUID.randomUUID())
            .code("SN")
            .name("Senegal")
            .ibanLength(28)
            .ibanFormat("SNpp bbbb bsss sskk kkkk kkkk kkKK")
            .build();
        Country serbien = Country.builder()
            .id(UUID.randomUUID())
            .code("RS")
            .name("Serbien")
            .ibanLength(22)
            .ibanFormat("RSpp bbbk kkkk kkkk kkkk KK")
            .build();
        Country seychellen = Country.builder()
            .id(UUID.randomUUID())
            .code("SC")
            .name("Seychellen")
            .ibanLength(31)
            .ibanFormat("SCpp bbbb bbbb kkkk kkkk kkkk kkkk XXX")
            .build();
        Country sudan = Country.builder()
            .id(UUID.randomUUID())
            .code("SD")
            .name("Sudan")
            .ibanLength(18)
            .ibanFormat("SDpp bbkk kkkk kkkk kk")
            .build();
        Country slowakei = Country.builder()
            .id(UUID.randomUUID())
            .code("SK")
            .name("Slowakei")
            .ibanLength(24)
            .ibanFormat("SKpp bbbb ssss sskk kkkk kkkk")
            .build();
        Country slowenien = Country.builder()
            .id(UUID.randomUUID())
            .code("SI")
            .name("Slowenien")
            .ibanLength(19)
            .ibanFormat("SIpp bbss skkk kkkk kKK")
            .build();
        Country spanien = Country.builder()
            .id(UUID.randomUUID())
            .code("ES")
            .name("Spanien")
            .ibanLength(24)
            .ibanFormat("ESpp bbbb ssss KKkk kkkk kkkk")
            .build();
        Country stLucia = Country.builder()
            .id(UUID.randomUUID())
            .code("LC")
            .name("St. Lucia")
            .ibanLength(32)
            .ibanFormat("LCpp ssss bbbb kkkk kkkk kkkk kkkk kkkk")
            .build();
        Country tschechien = Country.builder()
            .id(UUID.randomUUID())
            .code("CZ")
            .name("Tschechien")
            .ibanLength(24)
            .ibanFormat("CZpp bbbb kkkk kkkk kkkk kkkk")
            .build();
        Country tunesien = Country.builder()
            .id(UUID.randomUUID())
            .code("TN")
            .name("Tunesien")
            .ibanLength(24)
            .ibanFormat("TNpp bbss skkk kkkk kkkk kkKK")
            .build();
        Country tuerkei = Country.builder()
            .id(UUID.randomUUID())
            .code("TR")
            .name("Türkei")
            .ibanLength(26)
            .ibanFormat("TRpp bbbb brkk kkkk kkkk kkkk kk")
            .build();
        Country ukraine = Country.builder()
            .id(UUID.randomUUID())
            .code("UA")
            .name("Ukraine")
            .ibanLength(29)
            .ibanFormat("UApp bbbb bbkk kkkk kkkk kkkk kkkk k")
            .build();
        Country ungarn = Country.builder()
            .id(UUID.randomUUID())
            .code("HU")
            .name("Ungarn")
            .ibanLength(28)
            .ibanFormat("HUpp bbbs sssK kkkk kkkk kkkk kkkK")
            .build();
        Country vatikanstadt = Country.builder()
            .id(UUID.randomUUID())
            .code("VA")
            .name("Vatikanstadt")
            .ibanLength(22)
            .ibanFormat("VApp bbbk kkkk kkkk kkkk kk")
            .build();
        Country vereinigteArabischeEmirate = Country.builder()
            .id(UUID.randomUUID())
            .code("AE")
            .name("Vereinigte Arabische Emirate")
            .ibanLength(23)
            .ibanFormat("AEpp bbbk kkkk kkkk kkkk kkk")
            .build();
        Country vereinigtesKoenigreich = Country.builder()
            .id(UUID.randomUUID())
            .code("GB")
            .name("Vereinigtes Königreich inkl. Jersey, Guernsey, Isle of Man")
            .ibanLength(22)
            .ibanFormat("GBpp bbbb ssss sskk kkkk kk")
            .build();
        Country zypern = Country.builder()
            .id(UUID.randomUUID())
            .code("CY")
            .name("Zypern")
            .ibanLength(28)
            .ibanFormat("CYpp bbbs ssss kkkk kkkk kkkk kkkk")
            .build();
        Country zentralafrikanischeRepublik = Country.builder()
            .id(UUID.randomUUID())
            .code("CF")
            .name("Zentralafrikanische Republik")
            .ibanLength(27)
            .ibanFormat("CFpp bbbb bsss sskk kkkk kkkk kKK")
            .build();

        countryRepository.save(egypt);
        countryRepository.save(albania);
        countryRepository.save(algeria);
        countryRepository.save(andorra);
        countryRepository.save(angola);
        countryRepository.save(azerbaijan);
        countryRepository.save(bahrain);
        countryRepository.save(belarus);
        countryRepository.save(belgium);
        countryRepository.save(benin);
        countryRepository.save(bosnia);
        countryRepository.save(brazil);
        countryRepository.save(virginIslands);
        countryRepository.save(bulgaria);
        countryRepository.save(burkinaFaso);
        countryRepository.save(burundi);
        countryRepository.save(costaRica);
        countryRepository.save(ivoryCoast);
        countryRepository.save(denmark);
        countryRepository.save(germany);
        countryRepository.save(dominicanRepublic);
        countryRepository.save(elSalvador);
        countryRepository.save(estonia);
        countryRepository.save(falklandIslands);
        countryRepository.save(faroeIslands);
        countryRepository.save(finland);
        countryRepository.save(france);
        countryRepository.save(gabon);
        countryRepository.save(georgia);
        countryRepository.save(gibraltar);
        countryRepository.save(greece);
        countryRepository.save(greenland);
        countryRepository.save(guatemala);
        countryRepository.save(iraq);
        countryRepository.save(iran);
        countryRepository.save(ireland);
        countryRepository.save(iceland);
        countryRepository.save(israel);
        countryRepository.save(italy);
        countryRepository.save(jordan);
        countryRepository.save(cameroon);
        countryRepository.save(capeVerde);
        countryRepository.save(kazakhstan);
        countryRepository.save(qatar);
        countryRepository.save(congo);
        countryRepository.save(kosovo);
        countryRepository.save(croatia);
        countryRepository.save(kuwait);
        countryRepository.save(latvia);
        countryRepository.save(libya);
        countryRepository.save(lebanon);
        countryRepository.save(liechtenstein);
        countryRepository.save(lithuania);
        countryRepository.save(luxembourg);
        countryRepository.save(madagascar);
        countryRepository.save(mali);
        countryRepository.save(malta);
        countryRepository.save(morocco);
        countryRepository.save(mauritania);
        countryRepository.save(mauritius);
        countryRepository.save(moldova);
        countryRepository.save(monaco);
        countryRepository.save(mongolia);
        countryRepository.save(montenegro);
        countryRepository.save(mozambique);
        countryRepository.save(netherlands);
        countryRepository.save(northMacedonia);
        countryRepository.save(nicaragua);
        countryRepository.save(norway);
        countryRepository.save(austria);
        countryRepository.save(timorLeste);
        countryRepository.save(pakistan);
        countryRepository.save(palestine);
        countryRepository.save(poland);
        countryRepository.save(portugal);
        countryRepository.save(rumania);
        countryRepository.save(russia);
        countryRepository.save(sanMarino);
        countryRepository.save(saoTome);
        countryRepository.save(saudiArabia);
        countryRepository.save(sweden);
        countryRepository.save(schweiz);
        countryRepository.save(senegal);
        countryRepository.save(serbien);
        countryRepository.save(seychellen);
        countryRepository.save(sudan);
        countryRepository.save(slowakei);
        countryRepository.save(slowenien);
        countryRepository.save(spanien);
        countryRepository.save(stLucia);
        countryRepository.save(tschechien);
        countryRepository.save(tunesien);
        countryRepository.save(tuerkei);
        countryRepository.save(ukraine);
        countryRepository.save(ungarn);
        countryRepository.save(vatikanstadt);
        countryRepository.save(vereinigteArabischeEmirate);
        countryRepository.save(vereinigtesKoenigreich);
        countryRepository.save(zypern);
        countryRepository.save(zentralafrikanischeRepublik);
    }
}