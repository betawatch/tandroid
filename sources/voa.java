// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class voa extends oib implements ft4 {
    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        return new voa(2, ix2Var);
    }

    @Override // ft4
    public final Object invoke(Object obj, Object obj2) {
        voa voaVar = (voa) create((kn4) obj, (ix2) obj2);
        xbc xbcVar = xbc.a;
        voaVar.invokeSuspend(xbcVar);
        return xbcVar;
    }
}
