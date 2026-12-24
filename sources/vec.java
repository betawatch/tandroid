// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vec extends wec {
    @Override // wec
    /* renamed from: B */
    public final wec s() {
        super.s();
        this.m = new w00();
        return this;
    }

    @Override // wec, j76
    public final /* bridge */ /* synthetic */ j76 s() {
        s();
        return this;
    }

    @Override // j76
    public final String toString() {
        w00 w00Var = this.m;
        if (w00Var == null || w00Var.a <= 0) {
            return "<" + z() + ">";
        }
        return "<" + z() + " " + this.m.toString() + ">";
    }
}
