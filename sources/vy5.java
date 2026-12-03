// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class vy5 extends tlb implements zu4 {
    public /* synthetic */ Object a;
    public final /* synthetic */ ep8 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vy5(ep8 ep8Var, Long l, wy2 wy2Var) {
        super(2, wy2Var);
        this.b = ep8Var;
        this.c = l;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        vy5 vy5Var = new vy5(this.b, this.c, wy2Var);
        vy5Var.a = obj;
        return vy5Var;
    }

    @Override // zu4
    public final Object invoke(Object obj, Object obj2) {
        vy5 vy5Var = (vy5) create((sn7) obj, (wy2) obj2);
        ffc ffcVar = ffc.a;
        vy5Var.invokeSuspend(ffcVar);
        return ffcVar;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        j4f.b(obj);
        sn7 sn7Var = (sn7) this.a;
        sn7Var.getClass();
        sn7Var.d(this.b, this.c);
        return ffc.a;
    }
}
