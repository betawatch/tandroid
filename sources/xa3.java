// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class xa3 extends lsb implements aw4 {
    public Throwable a;
    public byte b;
    public final /* synthetic */ eb3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa3(eb3 eb3Var, nz2 nz2Var) {
        super(1, nz2Var);
        this.c = eb3Var;
    }

    @Override // yg0
    public final nz2 create(nz2 nz2Var) {
        return new xa3(this.c, nz2Var);
    }

    @Override // aw4
    public final Object invoke(Object obj) {
        return ((xa3) create((nz2) obj)).invokeSuspend(emc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
    
        if (r7 != r4) goto L14;
     */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        acb acbVar;
        byte b = this.b;
        eb3 eb3Var = this.c;
        j03 j03Var = j03.a;
        try {
        } catch (Throwable th2) {
            ky5 c = eb3Var.c();
            this.a = th2;
            this.b = (byte) 2;
            Object b2 = c.b(this);
            if (b2 != j03Var) {
                obj = b2;
                th = th2;
            }
            return j03Var;
        }
        if (b == 0) {
            jcf.b(obj);
            this.b = (byte) 1;
            obj = eb3Var.h(true, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    cub.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.a;
                jcf.b(obj);
                acbVar = new zf9(((Number) obj).intValue(), th);
                return new z78(acbVar, Boolean.TRUE);
            }
            jcf.b(obj);
        }
        acbVar = (acb) obj;
        return new z78(acbVar, Boolean.TRUE);
    }
}
