// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xn6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public xn6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != xn6.class) {
            return false;
        }
        xn6 xn6Var = (xn6) obj;
        return TextUtils.equals(this.a, xn6Var.a) && this.b == xn6Var.b && this.c == xn6Var.c;
    }

    public final int hashCode() {
        return ((ks2.j(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
