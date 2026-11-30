// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum ywb extends izb {
    public ywb() {
        super("RawtextEndTagOpen", 14);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        if (kk1Var.o()) {
            swbVar.d(false);
            swbVar.c = izb.F;
        } else {
            swbVar.h("</");
            swbVar.c = izb.e;
        }
    }
}
