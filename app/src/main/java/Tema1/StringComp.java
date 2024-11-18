package Tema1;

import java.util.ArrayList;

/*
 Aceasta clasa are unicul rol de a compara cnp-urile intre candidat, stiind ca acestea sunt
 valide(au 13 caractere)
 */
public class StringComp {
    public static int strcmp(String s1, String s2) {
        if(s1.length() < s2.length())
            return s1.length() - s2.length();
        if(s1.length() > s2.length())
            return s2.length() - s1.length();
        for(int i = 0; i < s1.length(); i++) {
            if(s1.charAt(i) != s2.charAt(i))
                return (int)s1.charAt(i) - (int)s2.charAt(i);
        }
        return 0;
    }
}