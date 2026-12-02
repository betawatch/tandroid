// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class xp6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public xp6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != xp6.class) {
            return false;
        }
        xp6 xp6Var = (xp6) obj;
        return TextUtils.equals(this.a, xp6Var.a) && this.b == xp6Var.b && this.c == xp6Var.c;
    }

    public final int hashCode() {
        return ((et2.j(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
