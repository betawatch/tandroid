// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class vb3 {
    public final String a;
    public final cr4 b;
    public final cr4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public vb3(String str, cr4 cr4Var, cr4 cr4Var2, int i, int i2) {
        v2f.f(i == 0 || i2 == 0);
        v2f.f(!TextUtils.isEmpty(str));
        this.a = str;
        cr4Var.getClass();
        this.b = cr4Var;
        cr4Var2.getClass();
        this.c = cr4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vb3.class != obj.getClass()) {
            return false;
        }
        vb3 vb3Var = (vb3) obj;
        return this.d == vb3Var.d && this.e == vb3Var.e && this.a.equals(vb3Var.a) && this.b.equals(vb3Var.b) && this.c.equals(vb3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + wt2.j((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}
