// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum wse extends wue {
    public wse() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        if (yl1Var.j()) {
            gseVar.l(this);
            gseVar.c = wue.a;
            return;
        }
        char d = yl1Var.d();
        use useVar = wue.O;
        if (d == 0) {
            gseVar.m(this);
            gseVar.f((char) 65533);
            gseVar.c = useVar;
        } else {
            if (d == '-') {
                gseVar.f(d);
                return;
            }
            if (d == '<') {
                gseVar.c = wue.R;
            } else if (d != '>') {
                gseVar.f(d);
                gseVar.c = useVar;
            } else {
                gseVar.f(d);
                gseVar.c = wue.f;
            }
        }
    }
}
