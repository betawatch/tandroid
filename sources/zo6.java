// default package

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zo6 {
    public static final zo6 b = a(new Locale[0]);
    public final bp6 a;

    public zo6(bp6 bp6Var) {
        this.a = bp6Var;
    }

    public static zo6 a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new zo6(new cp6(gk0.e(localeArr))) : new zo6(new ap6(localeArr));
    }

    public static zo6 b(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = yo6.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zo6) {
            return this.a.equals(((zo6) obj).a);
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
