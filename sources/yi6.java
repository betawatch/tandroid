// default package

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class yi6 {
    public static final yi6 b = a(new Locale[0]);
    public final aj6 a;

    public yi6(aj6 aj6Var) {
        this.a = aj6Var;
    }

    public static yi6 a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new yi6(new bj6(ui0.e(localeArr))) : new yi6(new zi6(localeArr));
    }

    public static yi6 b(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = xi6.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yi6) {
            return this.a.equals(((yi6) obj).a);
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
