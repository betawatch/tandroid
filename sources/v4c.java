// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum v4c extends g5c {
    public v4c() {
        super("AfterDoctypeSystemKeyword", 60);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            q2cVar.c = g5c.z0;
            return;
        }
        if (d == '\"') {
            q2cVar.m(this);
            q2cVar.c = g5c.A0;
            return;
        }
        if (d == '\'') {
            q2cVar.m(this);
            q2cVar.c = g5c.B0;
            return;
        }
        b3c b3cVar = g5c.a;
        if (d == '>') {
            q2cVar.m(this);
            q2cVar.j();
            q2cVar.c = b3cVar;
        } else if (d != 65535) {
            q2cVar.m(this);
            q2cVar.j();
        } else {
            q2cVar.l(this);
            q2cVar.j();
            q2cVar.c = b3cVar;
        }
    }
}
