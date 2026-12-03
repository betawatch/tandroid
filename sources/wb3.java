// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class wb3 {
    public final String a;
    public final er4 b;
    public final er4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public wb3(String str, er4 er4Var, er4 er4Var2, int i, int i2) {
        v2f.f(i == 0 || i2 == 0);
        v2f.f(!TextUtils.isEmpty(str));
        this.a = str;
        er4Var.getClass();
        this.b = er4Var;
        er4Var2.getClass();
        this.c = er4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wb3.class != obj.getClass()) {
            return false;
        }
        wb3 wb3Var = (wb3) obj;
        return this.d == wb3Var.d && this.e == wb3Var.e && this.a.equals(wb3Var.a) && this.b.equals(wb3Var.b) && this.c.equals(wb3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + zt2.i((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}
