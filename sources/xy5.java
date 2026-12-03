// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class xy5 extends ulb implements bv4 {
    public /* synthetic */ Object a;
    public final /* synthetic */ fp8 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xy5(fp8 fp8Var, Long l, xy2 xy2Var) {
        super(2, xy2Var);
        this.b = fp8Var;
        this.c = l;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        xy5 xy5Var = new xy5(this.b, this.c, xy2Var);
        xy5Var.a = obj;
        return xy5Var;
    }

    @Override // bv4
    public final Object invoke(Object obj, Object obj2) {
        xy5 xy5Var = (xy5) create((tn7) obj, (xy2) obj2);
        gfc gfcVar = gfc.a;
        xy5Var.invokeSuspend(gfcVar);
        return gfcVar;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        j4f.b(obj);
        tn7 tn7Var = (tn7) this.a;
        tn7Var.getClass();
        tn7Var.d(this.b, this.c);
        return gfc.a;
    }
}
