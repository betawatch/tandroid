// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class w47 {
    public z47 a;

    public w47(String str, int i, int i2) {
        if (str == null) {
            zad.f("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            hi6.j("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.a = new y47(str, i, i2);
        } else {
            this.a = new z47(str, i, i2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w47) {
            return this.a.equals(((w47) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
