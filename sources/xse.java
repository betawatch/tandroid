// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum xse extends wue {
    public xse() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        if (yl1Var.o()) {
            gseVar.e();
            gseVar.h.append(yl1Var.i());
            gseVar.h("<" + yl1Var.i());
            gseVar.a(wue.U);
            return;
        }
        if (yl1Var.m('/')) {
            gseVar.e();
            gseVar.a(wue.S);
        } else {
            gseVar.f('<');
            gseVar.c = wue.O;
        }
    }
}
