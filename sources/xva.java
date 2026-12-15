// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class xva extends spb implements ew4 {
    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new xva(2, qz2Var);
    }

    @Override // ew4
    public final Object invoke(Object obj, Object obj2) {
        xva xvaVar = (xva) create((iq4) obj, (qz2) obj2);
        fjc fjcVar = fjc.a;
        xvaVar.invokeSuspend(fjcVar);
        return fjcVar;
    }
}
