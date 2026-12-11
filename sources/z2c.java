// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum z2c extends a5c {
    public z2c() {
        super("ScriptDataEscapedDash", 22);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        if (rl1Var.j()) {
            k2cVar.l(this);
            k2cVar.c = a5c.a;
            return;
        }
        char d = rl1Var.d();
        y2c y2cVar = a5c.L;
        if (d == 0) {
            k2cVar.m(this);
            k2cVar.f((char) 65533);
            k2cVar.c = y2cVar;
        } else if (d == '-') {
            k2cVar.f(d);
            k2cVar.c = a5c.N;
        } else if (d == '<') {
            k2cVar.c = a5c.O;
        } else {
            k2cVar.f(d);
            k2cVar.c = y2cVar;
        }
    }
}
