package util;

import java.io.*;

import Model.Hospital;

public class HospitalFileManager {
    public static void save(Hospital hospital, String fileName) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName))) {
            out.writeObject(hospital);
        }
    }

    public static Hospital load(String fileName) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName))) {
            in.setObjectInputFilter(ObjectInputFilter.Config.createFilter(
                    "maxdepth=32;maxrefs=100000;maxbytes=10000000;maxarray=100000;Model.*;java.base/java.util.ArrayList;java.base/java.lang.Object;java.base/java.lang.String;!*"));
            if (!(in.readObject() instanceof Hospital hospital)) {
                throw new InvalidObjectException("Snapshot does not contain hospital data");
            }
            return hospital;
        }
    }

    public static void backup(Hospital hospital) throws IOException {
        save(hospital, "HospitalManagementSystem.bak");
    }

    public static void backupAs(Hospital hospital, String fileName) throws IOException {
        save(hospital, fileName + ".bak");
    }
}
