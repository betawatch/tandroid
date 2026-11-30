// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wz6 {
    public a07 a;

    public wz6(String str, int i, int i2) {
        if (str == null) {
            m6d.h("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            kr5.i("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT < 28) {
            this.a = new a07(str, i, i2);
            return;
        }
        zz6 zz6Var = new zz6(str, i, i2);
        i45.b(i, i2, str);
        this.a = zz6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wz6) {
            return this.a.equals(((wz6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
