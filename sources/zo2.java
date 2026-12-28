// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zo2 extends ks5 {
    public final String b;
    public final String c;
    public final String d;

    public zo2(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zo2.class != obj.getClass()) {
            return false;
        }
        zo2 zo2Var = (zo2) obj;
        return this.c.equals(zo2Var.c) && this.b.equals(zo2Var.b) && Objects.equals(this.d, zo2Var.d);
    }

    public final int hashCode() {
        int k = du2.k(du2.k(527, 31, this.b), 31, this.c);
        String str = this.d;
        return k + (str != null ? str.hashCode() : 0);
    }

    @Override // ks5
    public final String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
