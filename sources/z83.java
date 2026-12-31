// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class z83 extends ajb implements vu4 {
    public ad9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ ad9 d;
    public final /* synthetic */ a93 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z83(ad9 ad9Var, a93 a93Var, Object obj, boolean z, hx2 hx2Var) {
        super(2, hx2Var);
        this.d = ad9Var;
        this.e = a93Var;
        this.f = obj;
        this.h = z;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        z83 z83Var = new z83(this.d, this.e, this.f, this.h, hx2Var);
        z83Var.c = obj;
        return z83Var;
    }

    @Override // vu4
    public final Object invoke(Object obj, Object obj2) {
        return ((z83) create((gg4) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // ih0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        gg4 gg4Var;
        ad9 ad9Var;
        byte b = this.b;
        Object obj2 = this.f;
        a93 a93Var = this.e;
        ad9 ad9Var2 = this.d;
        dy2 dy2Var = dy2.a;
        if (b == 0) {
            x7i.b(obj);
            gg4 gg4Var2 = (gg4) this.c;
            ev5 c = a93Var.c();
            this.c = gg4Var2;
            this.a = ad9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != dy2Var) {
                gg4Var = gg4Var2;
                obj = a;
                ad9Var = ad9Var2;
            }
            return dy2Var;
        }
        if (b != 1) {
            if (b != 2) {
                une.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x7i.b(obj);
            if (this.h) {
                a93Var.h.K(new w63(obj2 != null ? obj2.hashCode() : 0, ad9Var2.a, obj2));
            }
            return fgf.a;
        }
        ad9Var = this.a;
        gg4Var = (gg4) this.c;
        x7i.b(obj);
        ad9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
