// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ya3 extends lsb implements ow4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ boolean c;
    public final /* synthetic */ eb3 d;
    public final /* synthetic */ int e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ya3(eb3 eb3Var, int i, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.d = eb3Var;
        this.e = i;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        byte b = this.a;
        int i = this.e;
        eb3 eb3Var = this.d;
        switch (b) {
            case 0:
                ya3 ya3Var = new ya3(eb3Var, i, nz2Var, (byte) 0);
                ya3Var.c = ((Boolean) obj).booleanValue();
                return ya3Var;
            default:
                ya3 ya3Var2 = new ya3(eb3Var, i, nz2Var, (byte) 1);
                ya3Var2.c = ((Boolean) obj).booleanValue();
                return ya3Var2;
        }
    }

    @Override // ow4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        nz2 nz2Var = (nz2) obj2;
        switch (b) {
        }
        return ((ya3) create(bool, nz2Var)).invokeSuspend(emcVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        acb acbVar;
        boolean z;
        boolean z2;
        Object obj2;
        byte b = this.a;
        int i = this.e;
        j03 j03Var = j03.a;
        eb3 eb3Var = this.d;
        switch (b) {
            case 0:
                boolean z3 = this.b;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (z3 != 0) {
                        ky5 c = eb3Var.c();
                        this.f = th;
                        this.c = z3;
                        this.b = (byte) 2;
                        Object b2 = c.b(this);
                        if (b2 == j03Var) {
                            return j03Var;
                        }
                        obj = b2;
                        th = th;
                        z3 = z3;
                    }
                }
                if (z3 == 0) {
                    jcf.b(obj);
                    boolean z4 = this.c;
                    this.c = z4;
                    this.b = (byte) 1;
                    obj = eb3Var.h(z4, this);
                    z3 = z4;
                    if (obj == j03Var) {
                        return j03Var;
                    }
                } else {
                    if (z3 != 1) {
                        if (z3 != 2) {
                            cub.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z5 = this.c;
                        th = (Throwable) this.f;
                        jcf.b(obj);
                        z3 = z5;
                        i = ((Number) obj).intValue();
                        th = th;
                        acbVar = new zf9(i, th);
                        z = z3;
                        return new z78(acbVar, Boolean.valueOf(z));
                    }
                    boolean z6 = this.c;
                    jcf.b(obj);
                    z3 = z6;
                }
                acbVar = (acb) obj;
                z = z3;
                return new z78(acbVar, Boolean.valueOf(z));
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    jcf.b(obj);
                    z2 = this.c;
                    this.c = z2;
                    this.b = (byte) 1;
                    obj = ((ch4) eb3Var.j.getValue()).a(new na3(3, (nz2) null), this);
                    if (obj == j03Var) {
                        return j03Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            cub.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.f;
                        jcf.b(obj);
                        i = ((Number) obj).intValue();
                        obj = obj2;
                        return new a93(obj == null ? obj.hashCode() : 0, i, obj);
                    }
                    z2 = this.c;
                    jcf.b(obj);
                }
                if (z2) {
                    ky5 c2 = eb3Var.c();
                    this.f = obj;
                    this.b = (byte) 2;
                    Object b4 = c2.b(this);
                    if (b4 == j03Var) {
                        return j03Var;
                    }
                    Object obj3 = obj;
                    obj = b4;
                    obj2 = obj3;
                    i = ((Number) obj).intValue();
                    obj = obj2;
                }
                return new a93(obj == null ? obj.hashCode() : 0, i, obj);
        }
    }
}
