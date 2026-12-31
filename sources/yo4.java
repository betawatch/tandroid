// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class yo4 implements to4 {
    public final /* synthetic */ tq9 a;
    public final /* synthetic */ j83 b;

    public yo4(tq9 tq9Var, j83 j83Var) {
        this.a = tq9Var;
        this.b = j83Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(5:(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|30|31|(3:33|15|16)|34))|30|31|(0)|34)|45|6|7|(0)(0)|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r10.o(r9, r0) != r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
    
        r10 = new dye(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (nxh.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // to4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(uo4 uo4Var, hx2 hx2Var) {
        xo4 xo4Var;
        int i;
        dy2 dy2Var;
        ew9 ew9Var;
        ew9 ew9Var2;
        j83 j83Var;
        try {
            if (hx2Var instanceof xo4) {
                xo4Var = (xo4) hx2Var;
                int i2 = xo4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    xo4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = xo4Var.a;
                    i = xo4Var.b;
                    dy2Var = dy2.a;
                    if (i != 0) {
                        x7i.b(obj);
                        tq9 tq9Var = this.a;
                        xo4Var.d = this;
                        xo4Var.e = uo4Var;
                        xo4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) xo4Var.d;
                                x7i.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                une.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ew9Var2 = (ew9) xo4Var.d;
                            try {
                                x7i.b(obj);
                                ew9Var2.releaseIntercepted();
                                return fgf.a;
                            } catch (Throwable th2) {
                                th = th2;
                                ew9Var2.releaseIntercepted();
                                throw th;
                            }
                        }
                        uo4Var = xo4Var.e;
                        this = (yo4) xo4Var.d;
                        x7i.b(obj);
                    }
                    ew9Var = new ew9(uo4Var, xo4Var.getContext());
                    j83Var = this.b;
                    xo4Var.d = ew9Var;
                    xo4Var.e = null;
                    xo4Var.b = 3;
                    if (j83Var.a(ew9Var, null, xo4Var) != dy2Var) {
                        ew9Var2 = ew9Var;
                        ew9Var2.releaseIntercepted();
                        return fgf.a;
                    }
                    return dy2Var;
                }
            }
            j83Var = this.b;
            xo4Var.d = ew9Var;
            xo4Var.e = null;
            xo4Var.b = 3;
            if (j83Var.a(ew9Var, null, xo4Var) != dy2Var) {
            }
            return dy2Var;
        } catch (Throwable th3) {
            th = th3;
            ew9Var2 = ew9Var;
            ew9Var2.releaseIntercepted();
            throw th;
        }
        xo4Var = new xo4(this, hx2Var);
        Object obj2 = xo4Var.a;
        i = xo4Var.b;
        dy2Var = dy2.a;
        if (i != 0) {
        }
        ew9Var = new ew9(uo4Var, xo4Var.getContext());
    }
}
