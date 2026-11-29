// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class v93 extends yib implements kt4 {
    public fb9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ fb9 d;
    public final /* synthetic */ w93 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v93(fb9 fb9Var, w93 w93Var, Object obj, boolean z, fy2 fy2Var) {
        super(2, fy2Var);
        this.d = fb9Var;
        this.e = w93Var;
        this.f = obj;
        this.h = z;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        v93 v93Var = new v93(this.d, this.e, this.f, this.h, fy2Var);
        v93Var.c = obj;
        return v93Var;
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        return ((v93) create((se4) obj, (fy2) obj2)).invokeSuspend(icc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // qg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        se4 se4Var;
        fb9 fb9Var;
        byte b = this.b;
        Object obj2 = this.f;
        w93 w93Var = this.e;
        fb9 fb9Var2 = this.d;
        bz2 bz2Var = bz2.a;
        if (b == 0) {
            w0f.b(obj);
            se4 se4Var2 = (se4) this.c;
            it5 c = w93Var.c();
            this.c = se4Var2;
            this.a = fb9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != bz2Var) {
                se4Var = se4Var2;
                obj = a;
                fb9Var = fb9Var2;
            }
            return bz2Var;
        }
        if (b != 1) {
            if (b != 2) {
                okb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            w0f.b(obj);
            if (this.h) {
                w93Var.h.G(new s73(obj2 != null ? obj2.hashCode() : 0, fb9Var2.a, obj2));
            }
            return icc.a;
        }
        fb9Var = this.a;
        se4Var = (se4) this.c;
        w0f.b(obj);
        fb9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
