// default package

import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wr2 extends iy5 {
    public final String b;
    public final String c;
    public final String d;

    public wr2(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wr2.class != obj.getClass()) {
            return false;
        }
        wr2 wr2Var = (wr2) obj;
        return this.c.equals(wr2Var.c) && this.b.equals(wr2Var.b) && Objects.equals(this.d, wr2Var.d);
    }

    public final int hashCode() {
        int k = ax2.k(ax2.k(527, 31, this.b), 31, this.c);
        String str = this.d;
        return k + (str != null ? str.hashCode() : 0);
    }

    @Override // iy5
    public final String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
