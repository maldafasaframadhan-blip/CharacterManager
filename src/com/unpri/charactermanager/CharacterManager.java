
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;
import java.util.ArrayList;

/**
 * Mengelola kumpulan karakter dalam aplikasi Character Manager.
 * Menyediakan fitur menambah, mencari, menghapus, dan
 * mengolah data karakter.
 *
 * @author M Aldafa Saf Ramadhan
 * @version 1.0
 */
public class CharacterManager {

    /** Daftar karakter yang dikelola. */
    private ArrayList<Character> characters;

    /**
     * Membuat objek CharacterManager dengan daftar kosong.
     */
    public CharacterManager() {
        characters = new ArrayList<>();
    }

    /**
     * Menambahkan karakter ke dalam daftar.
     *
     * @param character karakter yang akan ditambahkan
     * @return true jika berhasil, false jika null atau duplikat
     */
    public boolean addCharacter(Character character) {
        if (character == null) {
            return false;
        }

        if (characters.contains(character)) {
            System.out.println("Karakter " + character.getName()
                    + " sudah ada!");
            return false;
        }

        characters.add(character);
        return true;
    }

    /**
     * Mencari karakter berdasarkan nama.
     *
     * @param name nama karakter yang dicari
     * @return karakter yang ditemukan atau null jika tidak ditemukan
     */
    public Character findByName(String name) {
        for (Character character : characters) {
            if (character.getName().equalsIgnoreCase(name)) {
                return character;
            }
        }

        return null;
    }

    /**
     * Menghapus karakter berdasarkan nama.
     *
     * @param name nama karakter yang akan dihapus
     * @return true jika berhasil dihapus, false jika tidak ditemukan
     */
    public boolean removeCharacter(String name) {
        Character character = findByName(name);

        if (character != null) {
            characters.remove(character);
            return true;
        }

        return false;
    }

    /**
     * Menghitung jumlah seluruh karakter.
     *
     * @return jumlah karakter dalam daftar
     */
    public int getTotalCharacters() {
        return characters.size();
    }

    /**
     * Mengambil salinan daftar seluruh karakter.
     *
     * @return salinan daftar karakter
     */
    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    /**
     * Menghitung rata-rata level seluruh karakter.
     *
     * @return rata-rata level atau 0 jika daftar kosong
     */
    public double getAverageLevel() {
        if (characters.isEmpty()) {
            return 0;
        }

        int totalLevel = 0;

        for (Character character : characters) {
            totalLevel += character.getLevel();
        }

        return (double) totalLevel / characters.size();
    }

    /**
     * Mencari karakter berdasarkan tipe.
     *
     * @param type tipe karakter yang dicari
     * @return daftar karakter dengan tipe yang sesuai
     */
    public ArrayList<Character> findByType(CharacterType type) {
        ArrayList<Character> result = new ArrayList<>();

        for (Character character : characters) {
            if (character.getType() == type) {
                result.add(character);
            }
        }

        return result;
    }

    /**
     * Mencari karakter dengan nilai attack tertinggi.
     *
     * @return karakter terkuat atau null jika daftar kosong
     */
    public Character findStrongest() {
        if (characters.isEmpty()) {
            return null;
        }

        Character strongest = characters.get(0);

        for (Character character : characters) {
            if (character.getAttack() > strongest.getAttack()) {
                strongest = character;
            }
        }

        return strongest;
    }
}
