// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class x47 {
    public b57 a;

    public x47(String str, int i, int i2) {
        if (str == null) {
            zad.f("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            hi6.j("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT < 28) {
            this.a = new b57(str, i, i2);
            return;
        }
        a57 a57Var = new a57(str, i, i2);
        r95.b(i, i2, str);
        this.a = a57Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x47) {
            return this.a.equals(((x47) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
