// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum wzd extends u0e {
    public wzd() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        int[] c = eydVar.c(null, false);
        if (c == null) {
            eydVar.f('&');
        } else {
            eydVar.h(new String(c, 0, c.length));
        }
        eydVar.c = u0e.c;
    }
}
