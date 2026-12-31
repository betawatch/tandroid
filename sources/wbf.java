// default package

import java.lang.Character;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wbf {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();

    public static Character.UnicodeScript b(String str) {
        HashMap hashMap = new HashMap();
        Character.UnicodeScript unicodeScript = null;
        int i = 0;
        while (i < str.length()) {
            int codePointAt = str.codePointAt(i);
            if (Character.isLetter(codePointAt)) {
                Character.UnicodeScript of = Character.UnicodeScript.of(codePointAt);
                if (of == Character.UnicodeScript.HIRAGANA || of == Character.UnicodeScript.KATAKANA || of == Character.UnicodeScript.HANGUL) {
                    of = Character.UnicodeScript.HAN;
                }
                Integer num = (Integer) hashMap.get(of);
                hashMap.put(of, Integer.valueOf((num == null ? 0 : num.intValue()) + 1));
                if (unicodeScript == null || ((Integer) hashMap.get(of)).intValue() > ((Integer) hashMap.get(unicodeScript)).intValue()) {
                    unicodeScript = of;
                }
            }
            i += Character.charCount(codePointAt);
        }
        return unicodeScript;
    }

    public final boolean a(String str) {
        if (str != null) {
            int i = 0;
            int i2 = 0;
            for (vbf vbfVar : this.a.values()) {
                if (vbfVar.d) {
                    i2++;
                    if (str.equals(vbfVar.e)) {
                        i++;
                    }
                }
            }
            float f = i;
            float f2 = i2;
            if (f > Math.max(3.0f, 0.1f * f2) || f > f2 * 0.5f) {
                return true;
            }
        }
        return false;
    }
}
