// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum y2c extends a5c {
    public y2c() {
        super("ScriptDataEscaped", 21);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        if (rl1Var.j()) {
            k2cVar.l(this);
            k2cVar.c = a5c.a;
            return;
        }
        char i = rl1Var.i();
        if (i == 0) {
            k2cVar.m(this);
            rl1Var.a();
            k2cVar.f((char) 65533);
        } else if (i == '-') {
            k2cVar.f('-');
            k2cVar.a(a5c.M);
        } else if (i != '<') {
            k2cVar.h(rl1Var.g('-', '<', 0));
        } else {
            k2cVar.a(a5c.O);
        }
    }
}
