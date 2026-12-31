// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xq6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public xq6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != xq6.class) {
            return false;
        }
        xq6 xq6Var = (xq6) obj;
        return TextUtils.equals(this.a, xq6Var.a) && this.b == xq6Var.b && this.c == xq6Var.c;
    }

    public final int hashCode() {
        return ((os2.k(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
