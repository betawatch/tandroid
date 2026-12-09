// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum x3c extends g5c {
    public x3c() {
        super("Rcdata", 2);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i == 0) {
            q2cVar.m(this);
            ul1Var.a();
            q2cVar.f((char) 65533);
        } else {
            if (i == '&') {
                q2cVar.a(g5c.d);
                return;
            }
            if (i == '<') {
                q2cVar.a(g5c.s);
            } else if (i != 65535) {
                q2cVar.h(ul1Var.g('&', '<', 0));
            } else {
                q2cVar.g(new i2c());
            }
        }
    }
}
