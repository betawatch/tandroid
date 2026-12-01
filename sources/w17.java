// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class w17 {
    public a27 a;

    public w17(String str, int i, int i2) {
        if (str == null) {
            s5d.j("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            ue6.j("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT < 28) {
            this.a = new a27(str, i, i2);
            return;
        }
        z17 z17Var = new z17(str, i, i2);
        k65.b(i, i2, str);
        this.a = z17Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w17) {
            return this.a.equals(((w17) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
