// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zp4 implements up4 {
    public final /* synthetic */ xhd a;
    public final /* synthetic */ ea3 b;

    public zp4(xhd xhdVar, ea3 ea3Var) {
        this.a = xhdVar;
        this.b = ea3Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(5:(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|30|31|(3:33|15|16)|34))|30|31|(0)|34)|45|6|7|(0)(0)|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r10.i(r9, r0) != r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
    
        r10 = new rzb(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (pve.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // up4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(vp4 vp4Var, dz2 dz2Var) {
        yp4 yp4Var;
        int i;
        zz2 zz2Var;
        uz9 uz9Var;
        uz9 uz9Var2;
        ea3 ea3Var;
        try {
            if (dz2Var instanceof yp4) {
                yp4Var = (yp4) dz2Var;
                int i2 = yp4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    yp4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = yp4Var.a;
                    i = yp4Var.b;
                    zz2Var = zz2.a;
                    if (i != 0) {
                        w6f.b(obj);
                        xhd xhdVar = this.a;
                        yp4Var.d = this;
                        yp4Var.e = vp4Var;
                        yp4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) yp4Var.d;
                                w6f.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                xpb.d("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            uz9Var2 = (uz9) yp4Var.d;
                            try {
                                w6f.b(obj);
                                uz9Var2.releaseIntercepted();
                                return mhc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                uz9Var2.releaseIntercepted();
                                throw th;
                            }
                        }
                        vp4Var = yp4Var.e;
                        this = (zp4) yp4Var.d;
                        w6f.b(obj);
                    }
                    uz9Var = new uz9(vp4Var, yp4Var.getContext());
                    ea3Var = this.b;
                    yp4Var.d = uz9Var;
                    yp4Var.e = null;
                    yp4Var.b = 3;
                    if (ea3Var.a(uz9Var, null, yp4Var) != zz2Var) {
                        uz9Var2 = uz9Var;
                        uz9Var2.releaseIntercepted();
                        return mhc.a;
                    }
                    return zz2Var;
                }
            }
            ea3Var = this.b;
            yp4Var.d = uz9Var;
            yp4Var.e = null;
            yp4Var.b = 3;
            if (ea3Var.a(uz9Var, null, yp4Var) != zz2Var) {
            }
            return zz2Var;
        } catch (Throwable th3) {
            th = th3;
            uz9Var2 = uz9Var;
            uz9Var2.releaseIntercepted();
            throw th;
        }
        yp4Var = new yp4(this, dz2Var);
        Object obj2 = yp4Var.a;
        i = yp4Var.b;
        zz2Var = zz2.a;
        if (i != 0) {
        }
        uz9Var = new uz9(vp4Var, yp4Var.getContext());
    }
}
