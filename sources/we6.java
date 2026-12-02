// default package

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class we6 {
    public static final we6 b = a(new Locale[0]);
    public final ye6 a;

    public we6(ye6 ye6Var) {
        this.a = ye6Var;
    }

    public static we6 a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new we6(new ze6(vh0.e(localeArr))) : new we6(new xe6(localeArr));
    }

    public static we6 b(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = ve6.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof we6) {
            return this.a.equals(((we6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
