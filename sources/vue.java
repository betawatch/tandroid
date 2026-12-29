// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum vue extends wue {
    public vue() {
        super("EndTagOpen", 8);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        boolean j = yl1Var.j();
        rse rseVar = wue.a;
        if (j) {
            gseVar.l(this);
            gseVar.h("</");
            gseVar.c = rseVar;
        } else if (yl1Var.o()) {
            gseVar.d(false);
            gseVar.c = wue.r;
        } else if (yl1Var.m('>')) {
            gseVar.m(this);
            gseVar.a(rseVar);
        } else {
            gseVar.m(this);
            gseVar.a(wue.j0);
        }
    }
}
