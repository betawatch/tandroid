// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class yra extends tlb implements zu4 {
    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new yra(2, wy2Var);
    }

    @Override // zu4
    public final Object invoke(Object obj, Object obj2) {
        yra yraVar = (yra) create((fp4) obj, (wy2) obj2);
        ffc ffcVar = ffc.a;
        yraVar.invokeSuspend(ffcVar);
        return ffcVar;
    }
}
