# Tests for the checksum calculator

This folder/package contains tests based on TestFX and JUnit for the Checksum Calculator application.

## What is tested

### [FileSizeUtilTest.java](/javafx-app/src/test/java/ntnu/it1901/core/utils/FileSizeUtilTest.java)

This is the test suite for the class dealing with producing human readable file sizes.

### [ChecksumCalculatorTest.java](/javafx-app/src/test/java/ntnu/it1901/core/utils/ChecksumCalculatorTest.java)

This is the test suite for the class dealing with producing human file hashes with the MD5 and SHA256 algorithms.
In the folder [`javafx-app\src\test\resources\it1901\`](/javafx-app/src/test/resources/it1901/) there are the input files for the tests. The expected hashes are produced with command line tools like md5sum and sha256sum.

### UI Tests

The tests simulate clicks on the buttons and other elements to check if the UI  behaves as expected.

#### [AppTest.java](/javafx-app/src/test/java/ntnu/it1901/ui/AppTest.java)

This suite tests basic elements to verify that the UI is loaded as expected.

#### [PrimaryControllerTest.java](/javafx-app/src/test/java/ntnu/it1901/ui/PrimaryControllerTest.java)

This test suite checks the primary view (Overview). There are tests for checking basic interactions as loading files, copying to clipboard and labels.

For example the test for copy to clipboard will attempt to press the "Copy" button and then will look for expected elements in the clipboard contents such as content labels and the hashes themselves.

#### [SecondaryControllerTest.java](/javafx-app/src/test/java/ntnu/it1901/ui/SecondaryControllerTest.java)

This test suite checks the secondary view (Details). There are tests for checking basic interactions as verifying the hash values using the text inputs and also label content.
