// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum ywd extends izd {
    public ywd() {
        super("RawtextEndTagOpen", 14);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        if (hn1Var.o()) {
            swdVar.d(false);
            swdVar.c = izd.I;
        } else {
            swdVar.h("</");
            swdVar.c = izd.e;
        }
    }
}
