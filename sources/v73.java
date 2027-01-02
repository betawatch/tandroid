// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class v73 extends sdb implements bt4 {
    public h99 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ h99 d;
    public final /* synthetic */ w73 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v73(h99 h99Var, w73 w73Var, Object obj, boolean z, iw2 iw2Var) {
        super(2, iw2Var);
        this.d = h99Var;
        this.e = w73Var;
        this.f = obj;
        this.h = z;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        v73 v73Var = new v73(this.d, this.e, this.f, this.h, iw2Var);
        v73Var.c = obj;
        return v73Var;
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        return ((v73) create((ne4) obj, (iw2) obj2)).invokeSuspend(egf.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // hh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ne4 ne4Var;
        h99 h99Var;
        byte b = this.b;
        Object obj2 = this.f;
        w73 w73Var = this.e;
        h99 h99Var2 = this.d;
        dx2 dx2Var = dx2.a;
        if (b == 0) {
            d8i.b(obj);
            ne4 ne4Var2 = (ne4) this.c;
            ft5 c = w73Var.c();
            this.c = ne4Var2;
            this.a = h99Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != dx2Var) {
                ne4Var = ne4Var2;
                obj = a;
                h99Var = h99Var2;
            }
            return dx2Var;
        }
        if (b != 1) {
            if (b != 2) {
                fce.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d8i.b(obj);
            if (this.h) {
                w73Var.h.D(new s53(obj2 != null ? obj2.hashCode() : 0, h99Var2.a, obj2));
            }
            return egf.a;
        }
        h99Var = this.a;
        ne4Var = (ne4) this.c;
        d8i.b(obj);
        h99Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
