// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum v5c extends t6c {
    public v5c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override // t6c
    public final void c(d4c d4cVar, ul1 ul1Var) {
        int[] c = d4cVar.c(null, false);
        if (c == null) {
            d4cVar.f('&');
        } else {
            d4cVar.h(new String(c, 0, c.length));
        }
        d4cVar.c = t6c.c;
    }
}
