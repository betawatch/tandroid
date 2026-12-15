// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class z16 extends wm9 implements ew4 {
    public uu7 b;
    public ij2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ d26 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z16(qz2 qz2Var, d26 d26Var) {
        super(2, qz2Var);
        this.f = d26Var;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        z16 z16Var = new z16(qz2Var, this.f);
        z16Var.e = obj;
        return z16Var;
    }

    @Override // ew4
    public final Object invoke(Object obj, Object obj2) {
        return ((z16) create((dha) obj, (qz2) obj2)).invokeSuspend(fjc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        uu7 b;
        uu7 uu7Var;
        mk6 mk6Var;
        dha dhaVar;
        byte b2 = this.d;
        m03 m03Var = m03.a;
        if (b2 == 0) {
            q8f.b(obj);
            dha dhaVar2 = (dha) this.e;
            Object v = this.f.v();
            if (v instanceof ij2) {
                kj2 kj2Var = ((ij2) v).e;
                this.d = (byte) 1;
                dhaVar2.c(kj2Var, this);
                return m03Var;
            }
            if ((v instanceof ov5) && (b = ((ov5) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                mk6 mk6Var2 = (mk6) f;
                uu7Var = b;
                mk6Var = mk6Var2;
                dhaVar = dhaVar2;
                if (!mk6Var.equals(uu7Var)) {
                }
            }
        } else if (b2 == 1) {
            q8f.b(obj);
        } else {
            if (b2 != 2) {
                irb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mk6Var = this.c;
            uu7Var = this.b;
            dhaVar = (dha) this.e;
            q8f.b(obj);
            mk6Var = mk6Var.g();
            if (!mk6Var.equals(uu7Var)) {
                if (mk6Var instanceof ij2) {
                    ij2 ij2Var = (ij2) mk6Var;
                    kj2 kj2Var2 = ij2Var.e;
                    this.e = dhaVar;
                    this.b = uu7Var;
                    this.c = ij2Var;
                    this.d = (byte) 2;
                    dhaVar.c(kj2Var2, this);
                    return m03Var;
                }
                mk6Var = mk6Var.g();
                if (!mk6Var.equals(uu7Var)) {
                }
            }
        }
        return fjc.a;
    }
}
