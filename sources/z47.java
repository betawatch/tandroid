// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class z47 {
    public d57 a;

    public z47(String str, int i, int i2) {
        if (str == null) {
            bbd.f("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            ji6.j("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT < 28) {
            this.a = new d57(str, i, i2);
            return;
        }
        c57 c57Var = new c57(str, i, i2);
        t95.b(i, i2, str);
        this.a = c57Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof z47) {
            return this.a.equals(((z47) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
