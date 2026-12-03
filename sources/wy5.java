// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class wy5 extends ulb implements av4 {
    public /* synthetic */ Object a;
    public final /* synthetic */ fp8 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wy5(fp8 fp8Var, Long l, wy2 wy2Var) {
        super(2, wy2Var);
        this.b = fp8Var;
        this.c = l;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        wy5 wy5Var = new wy5(this.b, this.c, wy2Var);
        wy5Var.a = obj;
        return wy5Var;
    }

    @Override // av4
    public final Object invoke(Object obj, Object obj2) {
        wy5 wy5Var = (wy5) create((tn7) obj, (wy2) obj2);
        gfc gfcVar = gfc.a;
        wy5Var.invokeSuspend(gfcVar);
        return gfcVar;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        k4f.b(obj);
        tn7 tn7Var = (tn7) this.a;
        tn7Var.getClass();
        tn7Var.d(this.b, this.c);
        return gfc.a;
    }
}
