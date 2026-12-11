// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum z3c extends a5c {
    public z3c() {
        super("Comment", 46);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        a2c a2cVar = k2cVar.n;
        char i = rl1Var.i();
        if (i == 0) {
            k2cVar.m(this);
            rl1Var.a();
            a2cVar.e.append((char) 65533);
        } else if (i == '-') {
            k2cVar.a(a5c.l0);
        } else {
            if (i != 65535) {
                a2cVar.e.append(rl1Var.g('-', 0));
                return;
            }
            k2cVar.l(this);
            k2cVar.i();
            k2cVar.c = a5c.a;
        }
    }
}
