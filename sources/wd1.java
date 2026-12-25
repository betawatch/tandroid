// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class wd1 implements q15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wd1(ix7 ix7Var, hx7 hx7Var) {
        this.a = (byte) 1;
        this.b = ix7Var;
    }

    @Override // q15
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        etc etcVar = etc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((z1) obj4).invoke((Throwable) obj);
                break;
            case 1:
                ix7 ix7Var = (ix7) obj4;
                ix7.h.set(ix7Var, null);
                ix7Var.f(null);
                break;
            default:
                ((xla) obj4).b();
                break;
        }
        return etcVar;
    }

    public /* synthetic */ wd1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
