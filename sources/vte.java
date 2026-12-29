// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum vte extends wue {
    public vte() {
        super("Comment", 46);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        wre wreVar = gseVar.n;
        char i = yl1Var.i();
        if (i == 0) {
            gseVar.m(this);
            yl1Var.a();
            wreVar.e.append((char) 65533);
        } else if (i == '-') {
            gseVar.a(wue.o0);
        } else {
            if (i != 65535) {
                wreVar.e.append(yl1Var.g('-', 0));
                return;
            }
            gseVar.l(this);
            gseVar.i();
            gseVar.c = wue.a;
        }
    }
}
