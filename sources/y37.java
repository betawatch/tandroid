// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class y37 {
    public c47 a;

    public y37(String str, int i, int i2) {
        if (str == null) {
            t8d.i("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            ih6.i("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT < 28) {
            this.a = new c47(str, i, i2);
            return;
        }
        b47 b47Var = new b47(str, i, i2);
        x85.b(i, i2, str);
        this.a = b47Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y37) {
            return this.a.equals(((y37) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
