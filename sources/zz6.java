// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zz6 {
    public c07 a;

    public zz6(String str, int i, int i2) {
        if (str == null) {
            tag.j("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            ld6.l("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.a = new b07(str, i, i2);
        } else {
            this.a = new c07(str, i, i2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zz6) {
            return this.a.equals(((zz6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
