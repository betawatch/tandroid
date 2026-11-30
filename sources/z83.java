// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class z83 extends vjb implements kt4 {
    public cc9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ cc9 d;
    public final /* synthetic */ a93 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z83(cc9 cc9Var, a93 a93Var, Object obj, boolean z, kx2 kx2Var) {
        super(2, kx2Var);
        this.d = cc9Var;
        this.e = a93Var;
        this.f = obj;
        this.h = z;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        z83 z83Var = new z83(this.d, this.e, this.f, this.h, kx2Var);
        z83Var.c = obj;
        return z83Var;
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        return ((z83) create((re4) obj, (kx2) obj2)).invokeSuspend(edc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        re4 re4Var;
        cc9 cc9Var;
        byte b = this.b;
        Object obj2 = this.f;
        a93 a93Var = this.e;
        cc9 cc9Var2 = this.d;
        gy2 gy2Var = gy2.a;
        if (b == 0) {
            e2f.b(obj);
            re4 re4Var2 = (re4) this.c;
            qt5 c = a93Var.c();
            this.c = re4Var2;
            this.a = cc9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != gy2Var) {
                re4Var = re4Var2;
                obj = a;
                cc9Var = cc9Var2;
            }
            return gy2Var;
        }
        if (b != 1) {
            if (b != 2) {
                llb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            e2f.b(obj);
            if (this.h) {
                a93Var.h.G(new w63(obj2 != null ? obj2.hashCode() : 0, cc9Var2.a, obj2));
            }
            return edc.a;
        }
        cc9Var = this.a;
        re4Var = (re4) this.c;
        e2f.b(obj);
        cc9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
