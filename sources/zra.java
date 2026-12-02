// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class zra extends ulb implements av4 {
    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zra(2, wy2Var);
    }

    @Override // av4
    public final Object invoke(Object obj, Object obj2) {
        zra zraVar = (zra) create((gp4) obj, (wy2) obj2);
        gfc gfcVar = gfc.a;
        zraVar.invokeSuspend(gfcVar);
        return gfcVar;
    }
}
