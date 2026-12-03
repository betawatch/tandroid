// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class zra extends ulb implements bv4 {
    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        return new zra(2, xy2Var);
    }

    @Override // bv4
    public final Object invoke(Object obj, Object obj2) {
        zra zraVar = (zra) create((hp4) obj, (xy2) obj2);
        gfc gfcVar = gfc.a;
        zraVar.invokeSuspend(gfcVar);
        return gfcVar;
    }
}
