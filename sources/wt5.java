// default package

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wt5 {
    public final gx4 a;
    public final String b;
    public final String c;

    public wt5(gx4 gx4Var, String str, String str2) {
        fx4 a = gx4Var.a();
        a.a = null;
        a.l = null;
        this.a = new gx4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wt5)) {
            return false;
        }
        wt5 wt5Var = (wt5) obj;
        return this.a.equals(wt5Var.a) && Objects.equals(this.b, wt5Var.b) && Objects.equals(this.c, wt5Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
