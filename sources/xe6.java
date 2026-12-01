// default package

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xe6 {
    public static final xe6 b = a(new Locale[0]);
    public final ze6 a;

    public xe6(ze6 ze6Var) {
        this.a = ze6Var;
    }

    public static xe6 a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new xe6(new af6(vh0.e(localeArr))) : new xe6(new ye6(localeArr));
    }

    public static xe6 b(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = we6.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xe6) {
            return this.a.equals(((xe6) obj).a);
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
