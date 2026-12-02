// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
