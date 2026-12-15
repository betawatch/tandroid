// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class za3 extends dqb implements hw4 {
    public final /* synthetic */ byte a;
    public byte b;
    public final /* synthetic */ jb3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ za3(jb3 jb3Var, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = jb3Var;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        jb3 jb3Var = this.c;
        switch (b) {
            case 0:
                return new za3(jb3Var, qz2Var, (byte) 0);
            default:
                return new za3(jb3Var, qz2Var, (byte) 1);
        }
    }

    @Override // hw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((za3) create(l03Var, qz2Var)).invokeSuspend(ojcVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        if (r15 == r3) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003a, code lost:
    
        if (r4.f(r14) != r3) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a9, code lost:
    
        if (r15.g(r0, r14) == r3) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ac, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x007d, code lost:
    
        if (r15 != r3) goto L36;
     */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        m03 m03Var = m03.a;
        jb3 jb3Var = this.c;
        switch (b) {
            case 0:
                byte b2 = this.b;
                ojc ojcVar = ojc.a;
                if (b2 == 0) {
                    c9f.b(obj);
                    aia aiaVar = jb3Var.i;
                    this.b = (byte) 1;
                    Object h = ((gs2) aiaVar.c).h(this);
                    if (h != m03Var) {
                        h = ojcVar;
                        break;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            c9f.b(obj);
                            return ojcVar;
                        }
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c9f.b(obj);
                }
                kq4 d = jb3Var.c().d();
                boolean z = d instanceof uw4;
                g21 g21Var = g21.b;
                kq4 m = z ? ((uw4) d).m(0, g21Var) : new vj1(d, v54.a, 0, g21Var, (byte) 1);
                ua3 ua3Var = new ua3(jb3Var, (byte) 1);
                this.b = (byte) 2;
                break;
            default:
                pv2 pv2Var = jb3Var.h;
                byte b3 = this.b;
                try {
                    if (b3 == 0) {
                        c9f.b(obj);
                        if (!(pv2Var.Q() instanceof tl4)) {
                            this.b = (byte) 1;
                            break;
                        } else {
                            return pv2Var.Q();
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                c9f.b(obj);
                                return (fab) obj;
                            }
                            trb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        c9f.b(obj);
                    }
                    this.b = (byte) 2;
                    obj = jb3Var.g(false, this);
                    break;
                } catch (Throwable th) {
                    return new ce9(-1, th);
                }
        }
    }
}
