// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum vyb extends p0c {
    public vyb() {
        super("CharacterReferenceInData", 1);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        int[] c = zxbVar.c(null, false);
        if (c == null) {
            zxbVar.f('&');
        } else {
            zxbVar.h(new String(c, 0, c.length));
        }
        zxbVar.c = p0c.a;
    }
}
