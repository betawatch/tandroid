// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wa3 extends lob implements tv4 {
    public qg9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ qg9 d;
    public final /* synthetic */ xa3 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa3(qg9 qg9Var, xa3 xa3Var, Object obj, boolean z, gz2 gz2Var) {
        super(2, gz2Var);
        this.d = qg9Var;
        this.e = xa3Var;
        this.f = obj;
        this.h = z;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        wa3 wa3Var = new wa3(this.d, this.e, this.f, this.h, gz2Var);
        wa3Var.c = obj;
        return wa3Var;
    }

    @Override // tv4
    public final Object invoke(Object obj, Object obj2) {
        return ((wa3) create((ah4) obj, (gz2) obj2)).invokeSuspend(whc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ah4 ah4Var;
        qg9 qg9Var;
        byte b = this.b;
        Object obj2 = this.f;
        xa3 xa3Var = this.e;
        qg9 qg9Var2 = this.d;
        c03 c03Var = c03.a;
        if (b == 0) {
            f7f.b(obj);
            ah4 ah4Var2 = (ah4) this.c;
            ax5 c = xa3Var.c();
            this.c = ah4Var2;
            this.a = qg9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != c03Var) {
                ah4Var = ah4Var2;
                obj = a;
                qg9Var = qg9Var2;
            }
            return c03Var;
        }
        if (b != 1) {
            if (b != 2) {
                bqb.d("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f7f.b(obj);
            if (this.h) {
                xa3Var.h.G(new t83(obj2 != null ? obj2.hashCode() : 0, qg9Var2.a, obj2));
            }
            return whc.a;
        }
        qg9Var = this.a;
        ah4Var = (ah4) this.c;
        f7f.b(obj);
        qg9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
