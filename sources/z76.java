// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class z76 extends bzb implements o15 {
    public /* synthetic */ Object a;
    public final /* synthetic */ b09 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z76(b09 b09Var, Long l, v13 v13Var) {
        super(2, v13Var);
        this.b = b09Var;
        this.c = l;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        z76 z76Var = new z76(this.b, this.c, v13Var);
        z76Var.a = obj;
        return z76Var;
    }

    @Override // o15
    public final Object invoke(Object obj, Object obj2) {
        z76 z76Var = (z76) create((cx7) obj, (v13) obj2);
        etc etcVar = etc.a;
        z76Var.invokeSuspend(etcVar);
        return etcVar;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        blf.b(obj);
        cx7 cx7Var = (cx7) this.a;
        cx7Var.getClass();
        cx7Var.d(this.b, this.c);
        return etc.a;
    }
}
