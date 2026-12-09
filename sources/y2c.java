// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum y2c extends g5c {
    public y2c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d == '!') {
            q2cVar.h("<!");
            q2cVar.c = g5c.J;
        } else if (d == '/') {
            q2cVar.e();
            q2cVar.c = g5c.H;
        } else {
            q2cVar.h("<");
            ul1Var.q();
            q2cVar.c = g5c.f;
        }
    }
}
