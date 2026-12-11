// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum y4c extends a5c {
    public y4c() {
        super("TagOpen", 7);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        char i = rl1Var.i();
        if (i == '!') {
            k2cVar.a(a5c.h0);
            return;
        }
        if (i == '/') {
            k2cVar.a(a5c.n);
            return;
        }
        if (i == '?') {
            k2cVar.a(a5c.g0);
            return;
        }
        if (rl1Var.o()) {
            k2cVar.d(true);
            k2cVar.c = a5c.r;
        } else {
            k2cVar.m(this);
            k2cVar.f('<');
            k2cVar.c = a5c.a;
        }
    }
}
