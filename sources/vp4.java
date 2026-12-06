// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vp4 implements qp4 {
    public final /* synthetic */ in6 a;
    public final /* synthetic */ ba3 b;

    public vp4(in6 in6Var, ba3 ba3Var) {
        this.a = in6Var;
        this.b = ba3Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(5:(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|30|31|(3:33|15|16)|34))|30|31|(0)|34)|45|6|7|(0)(0)|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r10.j(r9, r0) != r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
    
        r10 = new czb(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (eve.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // qp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(rp4 rp4Var, bz2 bz2Var) {
        up4 up4Var;
        int i;
        xz2 xz2Var;
        iz9 iz9Var;
        iz9 iz9Var2;
        ba3 ba3Var;
        try {
            if (bz2Var instanceof up4) {
                up4Var = (up4) bz2Var;
                int i2 = up4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    up4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = up4Var.a;
                    i = up4Var.b;
                    xz2Var = xz2.a;
                    if (i != 0) {
                        i6f.b(obj);
                        in6 in6Var = this.a;
                        up4Var.d = this;
                        up4Var.e = rp4Var;
                        up4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) up4Var.d;
                                i6f.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                fpb.c("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            iz9Var2 = (iz9) up4Var.d;
                            try {
                                i6f.b(obj);
                                iz9Var2.releaseIntercepted();
                                return chc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                iz9Var2.releaseIntercepted();
                                throw th;
                            }
                        }
                        rp4Var = up4Var.e;
                        this = (vp4) up4Var.d;
                        i6f.b(obj);
                    }
                    iz9Var = new iz9(rp4Var, up4Var.getContext());
                    ba3Var = this.b;
                    up4Var.d = iz9Var;
                    up4Var.e = null;
                    up4Var.b = 3;
                    if (ba3Var.a(iz9Var, null, up4Var) != xz2Var) {
                        iz9Var2 = iz9Var;
                        iz9Var2.releaseIntercepted();
                        return chc.a;
                    }
                    return xz2Var;
                }
            }
            ba3Var = this.b;
            up4Var.d = iz9Var;
            up4Var.e = null;
            up4Var.b = 3;
            if (ba3Var.a(iz9Var, null, up4Var) != xz2Var) {
            }
            return xz2Var;
        } catch (Throwable th3) {
            th = th3;
            iz9Var2 = iz9Var;
            iz9Var2.releaseIntercepted();
            throw th;
        }
        up4Var = new up4(this, bz2Var);
        Object obj2 = up4Var.a;
        i = up4Var.b;
        xz2Var = xz2.a;
        if (i != 0) {
        }
        iz9Var = new iz9(rp4Var, up4Var.getContext());
    }
}
