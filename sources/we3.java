// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class we3 {
    public final String a;
    public final bx4 b;
    public final bx4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public we3(String str, bx4 bx4Var, bx4 bx4Var2, int i, int i2) {
        v2h.f(i == 0 || i2 == 0);
        v2h.f(!TextUtils.isEmpty(str));
        this.a = str;
        bx4Var.getClass();
        this.b = bx4Var;
        bx4Var2.getClass();
        this.c = bx4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || we3.class != obj.getClass()) {
            return false;
        }
        we3 we3Var = (we3) obj;
        return this.d == we3Var.d && this.e == we3Var.e && this.a.equals(we3Var.a) && this.b.equals(we3Var.b) && this.c.equals(we3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + rw2.k((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}
