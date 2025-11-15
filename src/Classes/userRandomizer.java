/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

import java.io.*;
import java.util.*;

public class userRandomizer {
    
    // For the CRN Number
    public static String generateUniqueRefNum() {
        String refNum;
        boolean exists;
        do {
            refNum = generateReferenceNumber();
            exists = checkIfRefExists(refNum);
        } while (exists);
        saveRefNum(refNum);
        return refNum;
    }
    private static String generateReferenceNumber() {
        Random rand = new Random();
        long num = 100000000000L + (long)(rand.nextDouble() * 899999999999L);
        return String.valueOf(num);
    }
    private static boolean checkIfRefExists(String refNum) {
        File file = new File("registered_crns.txt");
        if (!file.exists()) return false;

        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                if (reader.nextLine().trim().equals(refNum)) return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    private static void saveRefNum(String refNum) {
        try (FileWriter writer = new FileWriter("registered_crns.txt", true)) {
            writer.write(refNum + "\n");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // For the SSS ID
    public static String generateUniqueSSSNum() {
        String sssNum;
        boolean exists;
        do {
            sssNum = generateSSSNumber();
            exists = checkIfSSSExists(sssNum);
        } while (exists);
        saveSSSNum(sssNum);
        return sssNum;
    }

    private static String generateSSSNumber() {
        Random rand = new Random();
        int part1 = 10 + rand.nextInt(90); // 2 digits
        int part2 = 1000000 + rand.nextInt(9000000); // 7 digits
        int part3 = rand.nextInt(10); // 1 digit
        return String.format("%02d-%07d-%d", part1, part2, part3);
    }

    private static boolean checkIfSSSExists(String sssNum) {
        File file = new File("registered_sss.txt");
        if (!file.exists()) return false;

        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                if (reader.nextLine().trim().equals(sssNum)) return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    private static void saveSSSNum(String sssNum) {
        try (FileWriter writer = new FileWriter("registered_sss.txt", true)) {
            writer.write(sssNum + "\n");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // For the PRN
    public static String generateUniquePRN() {
        String prn;
        boolean exists;
        do {
            prn = generatePRNNumber();
            exists = checkIfPRNExists(prn);
        } while (exists);
        savePRN(prn);
        return prn;
    }

    private static String generatePRNNumber() {
        Random rand = new Random();
        long num = 100000000000L + (long)(rand.nextDouble() * 899999999999L);
        return String.valueOf(num);  // ✅ Just numbers, no "PRN-" prefix
    }

    private static boolean checkIfPRNExists(String prn) {
        File file = new File("generated_prns.txt");
        if (!file.exists()) return false;

        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                if (reader.nextLine().trim().equals(prn)) return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    private static void savePRN(String prn) {
        try (FileWriter writer = new FileWriter("generated_prns.txt", true)) {
            writer.write(prn + "\n");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


