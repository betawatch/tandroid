// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum yte extends wue {
    public yte() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        int[] c = gseVar.c(null, false);
        if (c == null) {
            gseVar.f('&');
        } else {
            gseVar.h(new String(c, 0, c.length));
        }
        gseVar.c = wue.c;
    }
}
