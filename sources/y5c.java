// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum y5c extends e7c {
    public y5c() {
        super("SelfClosingStartTag", 41);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        z4c z4cVar = e7c.a;
        if (d == '>') {
            o4cVar.i.l = true;
            o4cVar.k();
            o4cVar.c = z4cVar;
        } else if (d == 65535) {
            o4cVar.l(this);
            o4cVar.c = z4cVar;
        } else {
            o4cVar.m(this);
            ul1Var.q();
            o4cVar.c = e7c.X;
        }
    }
}
