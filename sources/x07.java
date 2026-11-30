// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class x07 {
    public b17 a;

    public x07(String str, int i, int i2) {
        if (str == null) {
            p4d.j("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            wd6.i("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT < 28) {
            this.a = new b17(str, i, i2);
            return;
        }
        a17 a17Var = new a17(str, i, i2);
        m55.b(i, i2, str);
        this.a = a17Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x07) {
            return this.a.equals(((x07) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
