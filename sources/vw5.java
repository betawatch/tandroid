// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vw5 extends yib implements kt4 {
    public /* synthetic */ Object a;
    public final /* synthetic */ lm8 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vw5(lm8 lm8Var, Long l, fy2 fy2Var) {
        super(2, fy2Var);
        this.b = lm8Var;
        this.c = l;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        vw5 vw5Var = new vw5(this.b, this.c, fy2Var);
        vw5Var.a = obj;
        return vw5Var;
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        vw5 vw5Var = (vw5) create((wl7) obj, (fy2) obj2);
        icc iccVar = icc.a;
        vw5Var.invokeSuspend(iccVar);
        return iccVar;
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        w0f.b(obj);
        wl7 wl7Var = (wl7) this.a;
        wl7Var.getClass();
        wl7Var.d(this.b, this.c);
        return icc.a;
    }
}
