// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public enum v8c extends t9c {
    public v8c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        int[] c = d7cVar.c(null, false);
        if (c == null) {
            d7cVar.f('&');
        } else {
            d7cVar.h(new String(c, 0, c.length));
        }
        d7cVar.c = t9c.c;
    }
}
