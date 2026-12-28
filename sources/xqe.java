// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum xqe extends vre {
    public xqe() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        int[] c = fpeVar.c(null, false);
        if (c == null) {
            fpeVar.f('&');
        } else {
            fpeVar.h(new String(c, 0, c.length));
        }
        fpeVar.c = vre.c;
    }
}
