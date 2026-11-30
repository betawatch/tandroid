// default package

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zd6 {
    public static final zd6 b = a(new Locale[0]);
    public final be6 a;

    public zd6(be6 be6Var) {
        this.a = be6Var;
    }

    public static zd6 a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new zd6(new ce6(lh0.e(localeArr))) : new zd6(new ae6(localeArr));
    }

    public static zd6 b(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = yd6.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zd6) {
            return this.a.equals(((zd6) obj).a);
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
