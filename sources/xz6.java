// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xz6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public xz6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != xz6.class) {
            return false;
        }
        xz6 xz6Var = (xz6) obj;
        return TextUtils.equals(this.a, xz6Var.a) && this.b == xz6Var.b && this.c == xz6Var.c;
    }

    public final int hashCode() {
        return ((rw2.k(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
