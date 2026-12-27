// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xe3 {
    public final String a;
    public final cx4 b;
    public final cx4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public xe3(String str, cx4 cx4Var, cx4 cx4Var2, int i, int i2) {
        i4h.f(i == 0 || i2 == 0);
        i4h.f(!TextUtils.isEmpty(str));
        this.a = str;
        cx4Var.getClass();
        this.b = cx4Var;
        cx4Var2.getClass();
        this.c = cx4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xe3.class != obj.getClass()) {
            return false;
        }
        xe3 xe3Var = (xe3) obj;
        return this.d == xe3Var.d && this.e == xe3Var.e && this.a.equals(xe3Var.a) && this.b.equals(xe3Var.b) && this.c.equals(xe3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + sw2.k((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}
