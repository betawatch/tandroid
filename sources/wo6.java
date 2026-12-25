// default package

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wo6 {
    public static final wo6 b = a(new Locale[0]);
    public final yo6 a;

    public wo6(yo6 yo6Var) {
        this.a = yo6Var;
    }

    public static wo6 a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new wo6(new zo6(gk0.e(localeArr))) : new wo6(new xo6(localeArr));
    }

    public static wo6 b(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = vo6.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof wo6) {
            return this.a.equals(((wo6) obj).a);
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
