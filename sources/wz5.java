// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class wz5 extends wk9 implements jv4 {
    public ys7 b;
    public ni2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ a06 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz5(wy2 wy2Var, a06 a06Var) {
        super(2, wy2Var);
        this.f = a06Var;
    }

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        wz5 wz5Var = new wz5(wy2Var, this.f);
        wz5Var.e = obj;
        return wz5Var;
    }

    @Override // jv4
    public final Object invoke(Object obj, Object obj2) {
        return ((wz5) create((afa) obj, (wy2) obj2)).invokeSuspend(vgc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ys7 b;
        ys7 ys7Var;
        hi6 hi6Var;
        afa afaVar;
        byte b2 = this.d;
        sz2 sz2Var = sz2.a;
        if (b2 == 0) {
            e6f.b(obj);
            afa afaVar2 = (afa) this.e;
            Object v = this.f.v();
            if (v instanceof ni2) {
                pi2 pi2Var = ((ni2) v).e;
                this.d = (byte) 1;
                afaVar2.c(pi2Var, this);
                return sz2Var;
            }
            if ((v instanceof jt5) && (b = ((jt5) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                hi6 hi6Var2 = (hi6) f;
                ys7Var = b;
                hi6Var = hi6Var2;
                afaVar = afaVar2;
                if (!hi6Var.equals(ys7Var)) {
                }
            }
        } else if (b2 == 1) {
            e6f.b(obj);
        } else {
            if (b2 != 2) {
                xob.c("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hi6Var = this.c;
            ys7Var = this.b;
            afaVar = (afa) this.e;
            e6f.b(obj);
            hi6Var = hi6Var.g();
            if (!hi6Var.equals(ys7Var)) {
                if (hi6Var instanceof ni2) {
                    ni2 ni2Var = (ni2) hi6Var;
                    pi2 pi2Var2 = ni2Var.e;
                    this.e = afaVar;
                    this.b = ys7Var;
                    this.c = ni2Var;
                    this.d = (byte) 2;
                    afaVar.c(pi2Var2, this);
                    return sz2Var;
                }
                hi6Var = hi6Var.g();
                if (!hi6Var.equals(ys7Var)) {
                }
            }
        }
        return vgc.a;
    }
}
