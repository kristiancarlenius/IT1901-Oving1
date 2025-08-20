package ntnu.it1901.core.utils;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.File;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.aggregator.ArgumentsAccessor;
import org.junit.jupiter.params.provider.CsvSource;


/**
 * Test suite for the checksum calculator.
 */
class ChecksumCalculatorTest {

  
  @ParameterizedTest
  @DisplayName("Checksum calculator should give the same results as other tools / file constructor")
  @CsvSource({
    //"992c2e4f9976a47af83a70433bf4ada8,"
    //  + "58746c9adee181bfca6e26d55285730e8ba781a380d419e0b2a44686fd31d1d3,"
    //  + "DEX.djvu",
    "9a5ea2774b4c77924d1239487d41f46d," 
      + "9b7b202637fa682c8a407c669873f6a302c800856d3d63c57b9f158e5187752f,"
      + "agile-manifesto-download-2019.pdf",
    "b895e39a1aac2b23716c883d11f49fd5,"
      + "78b89a9e008c9ab832a7d92bdf45de378c94d813364b5b83506c7896b62399c7,"
      + "pg27238-images-3.epub",
    "ba9329afc353917b980a637da6eea02b,"
      + "4f5f560b04346781ed7c54383970cc23e1e2031baa49f5011fb792211fb2215d,"
      + "pg39272-images-3.epub",
    "a5945bdb40076cb44f3a5ceaaf2e8c8d,"
      + "0a67ebbafcc21b5a87df8f7ff97278b3937d0e0ebe10dd352c5874f444c3c958," 
      + "pg5000-images-3.epub"
  })
  void checksum_calculator_hash_should_match_other_tools(ArgumentsAccessor argumentsAccessor) {
    String expectedMd5 = argumentsAccessor.getString(0);
    String expectedSha256 = argumentsAccessor.getString(1);
    String fileName = argumentsAccessor.getString(2);
    try {
      File file = new File("src/test/resources/it1901/" + fileName);
      assertTrue(file.exists());
      ChecksumCalculator cc = new ChecksumCalculator(file);
      cc.calculate();
      assertEquals(expectedMd5, cc.getMd5());
      assertEquals(expectedSha256, cc.getSha256());  
    } catch (Exception e) {
      fail(e);
    }
  }

  @ParameterizedTest
  @DisplayName("Checksum calculator default constructor")
  @CsvSource({
    //"992c2e4f9976a47af83a70433bf4ada8,"
    //  + "58746c9adee181bfca6e26d55285730e8ba781a380d419e0b2a44686fd31d1d3,"
    //  + "DEX.djvu",
    "9a5ea2774b4c77924d1239487d41f46d," 
      + "9b7b202637fa682c8a407c669873f6a302c800856d3d63c57b9f158e5187752f,"
      + "agile-manifesto-download-2019.pdf",
    "b895e39a1aac2b23716c883d11f49fd5,"
      + "78b89a9e008c9ab832a7d92bdf45de378c94d813364b5b83506c7896b62399c7,"
      + "pg27238-images-3.epub",
    "ba9329afc353917b980a637da6eea02b,"
      + "4f5f560b04346781ed7c54383970cc23e1e2031baa49f5011fb792211fb2215d,"
      + "pg39272-images-3.epub",
    "a5945bdb40076cb44f3a5ceaaf2e8c8d,"
      + "0a67ebbafcc21b5a87df8f7ff97278b3937d0e0ebe10dd352c5874f444c3c958," 
      + "pg5000-images-3.epub"
  })
  void checksum_calculator_default_constructor(ArgumentsAccessor argumentsAccessor) {
    String expectedMd5 = argumentsAccessor.getString(0);
    String expectedSha256 = argumentsAccessor.getString(1);
    String fileName = argumentsAccessor.getString(2);
    try {
      File file = new File("src/test/resources/it1901/" + fileName);
      assertTrue(file.exists());
      ChecksumCalculator cc = new ChecksumCalculator();
      cc.setFile(file);
      cc.calculate();
      assertEquals(expectedMd5, cc.getMd5());
      assertEquals(expectedSha256, cc.getSha256());  
    } catch (Exception e) {
      fail(e);
    }
  }


  @ParameterizedTest
  @DisplayName("Checksum calculator path constructor")
  @CsvSource({
    //"992c2e4f9976a47af83a70433bf4ada8,"
    //  + "58746c9adee181bfca6e26d55285730e8ba781a380d419e0b2a44686fd31d1d3,"
    //  + "DEX.djvu",
    "9a5ea2774b4c77924d1239487d41f46d," 
      + "9b7b202637fa682c8a407c669873f6a302c800856d3d63c57b9f158e5187752f,"
      + "agile-manifesto-download-2019.pdf",
    "b895e39a1aac2b23716c883d11f49fd5,"
      + "78b89a9e008c9ab832a7d92bdf45de378c94d813364b5b83506c7896b62399c7,"
      + "pg27238-images-3.epub",
    "ba9329afc353917b980a637da6eea02b,"
      + "4f5f560b04346781ed7c54383970cc23e1e2031baa49f5011fb792211fb2215d,"
      + "pg39272-images-3.epub",
    "a5945bdb40076cb44f3a5ceaaf2e8c8d,"
      + "0a67ebbafcc21b5a87df8f7ff97278b3937d0e0ebe10dd352c5874f444c3c958," 
      + "pg5000-images-3.epub"
  })
  void checksum_calculator_path_constructor(ArgumentsAccessor argumentsAccessor) {
    String expectedMd5 = argumentsAccessor.getString(0);
    String expectedSha256 = argumentsAccessor.getString(1);
    String fileName = argumentsAccessor.getString(2);
    try {
      File file = new File("src/test/resources/it1901/" + fileName);
      assertTrue(file.exists());
      ChecksumCalculator cc = new ChecksumCalculator(file.getAbsolutePath());
      cc.calculate();
      assertEquals(expectedMd5, cc.getMd5());
      assertEquals(expectedSha256, cc.getSha256());  
    } catch (Exception e) {
      fail(e);
    }
  }

  @Test
  @DisplayName("check invalid file")
  void check_invalid_file() {
    assertDoesNotThrow(() -> { 
      new ChecksumCalculator(new File("src/test/resources/it1901/filenotthere.pdf"));
    });
    
    assertDoesNotThrow(() -> { 
      new ChecksumCalculator((File) null);
    });
  }

  @Test
  @DisplayName("check invalid path")
  void check_invalid_path() {
    assertDoesNotThrow(() -> { 
      new ChecksumCalculator("src/test/resources/it1901/filenotthere.pdf");
    });
    assertDoesNotThrow(() -> { 
      new ChecksumCalculator((String) null);
    });
  }

  @Test
  @DisplayName("check hash for file")
  @Disabled("moved to parameterized")
  void check_small_file() {
    try {
      File file = new File("src/test/resources/it1901/"
                                    + "agile-manifesto-download-2019.pdf");
      assertTrue(file.exists());
      ChecksumCalculator cc = new ChecksumCalculator(file);
      cc.calculate();
      assertEquals("9a5ea2774b4c77924d1239487d41f46d", cc.getMd5());
      assertEquals("9b7b202637fa682c8a407c669873f6a302c800856d3d63c57b9f158e5187752f", 
                    cc.getSha256());  
    } catch (Exception e) {
      fail(e);
    }
  }

  @Test
  @Disabled("moved to parameterized, large file only local")
  void check_big_file() {
    try {
      File file = new File("src/test/resources/it1901/DEX.djvu");
      assertTrue(file.exists());
      ChecksumCalculator cc = new ChecksumCalculator(file);
      cc.calculate();
      assertEquals("992c2e4f9976a47af83a70433bf4ada8", cc.getMd5());
      assertEquals("58746c9adee181bfca6e26d55285730e8ba781a380d419e0b2a44686fd31d1d3", 
                    cc.getSha256());
    } catch (Exception e) {
      fail(e);
    }
  }
}
