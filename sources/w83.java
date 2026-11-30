// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class w83 extends oib implements ft4 {
    public va9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ va9 d;
    public final /* synthetic */ x83 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w83(va9 va9Var, x83 x83Var, Object obj, boolean z, ix2 ix2Var) {
        super(2, ix2Var);
        this.d = va9Var;
        this.e = x83Var;
        this.f = obj;
        this.h = z;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        w83 w83Var = new w83(this.d, this.e, this.f, this.h, ix2Var);
        w83Var.c = obj;
        return w83Var;
    }

    @Override // ft4
    public final Object invoke(Object obj, Object obj2) {
        return ((w83) create((le4) obj, (ix2) obj2)).invokeSuspend(xbc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        le4 le4Var;
        va9 va9Var;
        byte b = this.b;
        Object obj2 = this.f;
        x83 x83Var = this.e;
        va9 va9Var2 = this.d;
        ey2 ey2Var = ey2.a;
        if (b == 0) {
            k0f.b(obj);
            le4 le4Var2 = (le4) this.c;
            ns5 c = x83Var.c();
            this.c = le4Var2;
            this.a = va9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != ey2Var) {
                le4Var = le4Var2;
                obj = a;
                va9Var = va9Var2;
            }
            return ey2Var;
        }
        if (b != 1) {
            if (b != 2) {
                wtb.i("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            k0f.b(obj);
            if (this.h) {
                x83Var.h.H(new t63(obj2 != null ? obj2.hashCode() : 0, va9Var2.a, obj2));
            }
            return xbc.a;
        }
        va9Var = this.a;
        le4Var = (le4) this.c;
        k0f.b(obj);
        va9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
