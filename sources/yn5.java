// default package

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class yn5 {
    public final hs4 a;
    public final String b;
    public final String c;

    public yn5(hs4 hs4Var, String str, String str2) {
        gs4 a = hs4Var.a();
        a.a = null;
        a.l = null;
        this.a = new hs4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yn5)) {
            return false;
        }
        yn5 yn5Var = (yn5) obj;
        return this.a.equals(yn5Var.a) && Objects.equals(this.b, yn5Var.b) && Objects.equals(this.c, yn5Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
