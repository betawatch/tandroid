// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class x37 {
    public a47 a;

    public x37(String str, int i, int i2) {
        if (str == null) {
            t8d.i("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            ih6.i("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.a = new z37(str, i, i2);
        } else {
            this.a = new a47(str, i, i2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x37) {
            return this.a.equals(((x37) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
