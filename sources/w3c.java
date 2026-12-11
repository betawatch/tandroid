// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum w3c extends a5c {
    public w3c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        if (rl1Var.k("--")) {
            k2cVar.n.s();
            k2cVar.c = a5c.i0;
        } else if (rl1Var.l("DOCTYPE")) {
            k2cVar.c = a5c.o0;
        } else if (rl1Var.k("[CDATA[")) {
            k2cVar.e();
            k2cVar.c = a5c.E0;
        } else {
            k2cVar.m(this);
            k2cVar.a(a5c.g0);
        }
    }
}
