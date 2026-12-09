// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum z2c extends g5c {
    public z2c() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            q2cVar.d(false);
            q2cVar.c = g5c.I;
        } else {
            q2cVar.h("</");
            q2cVar.c = g5c.f;
        }
    }
}
