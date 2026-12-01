// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class yp6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public yp6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != yp6.class) {
            return false;
        }
        yp6 yp6Var = (yp6) obj;
        return TextUtils.equals(this.a, yp6Var.a) && this.b == yp6Var.b && this.c == yp6Var.c;
    }

    public final int hashCode() {
        return ((et2.j(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
