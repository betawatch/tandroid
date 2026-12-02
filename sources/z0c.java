// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public enum z0c extends x1c {
    public z0c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        int[] c = hzbVar.c(null, false);
        if (c == null) {
            hzbVar.f('&');
        } else {
            hzbVar.h(new String(c, 0, c.length));
        }
        hzbVar.c = x1c.c;
    }
}
