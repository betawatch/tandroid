// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wc3 {
    public final /* synthetic */ ux7 a;
    public final /* synthetic */ cq9 b;
    public final /* synthetic */ fq9 c;
    public final /* synthetic */ td3 d;

    public wc3(ux7 ux7Var, cq9 cq9Var, fq9 fq9Var, td3 td3Var) {
        this.a = ux7Var;
        this.b = cq9Var;
        this.c = fq9Var;
        this.d = td3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0084, code lost:
    
        if (r10.d(r0) != r6) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a9 A[Catch: all -> 0x00c9, TRY_LEAVE, TryCatch #2 {all -> 0x00c9, blocks: (B:27:0x004b, B:28:0x00a1, B:30:0x00a9), top: B:26:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008a A[Catch: all -> 0x00d4, TRY_LEAVE, TryCatch #0 {all -> 0x00d4, blocks: (B:40:0x0086, B:42:0x008a, B:45:0x00cc, B:46:0x00d3), top: B:39:0x0086 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cc A[Catch: all -> 0x00d4, TRY_ENTER, TryCatch #0 {all -> 0x00d4, blocks: (B:40:0x0086, B:42:0x008a, B:45:0x00cc, B:46:0x00d3), top: B:39:0x0086 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r4v3, types: [ux7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dc3 dc3Var, y13 y13Var) {
        vc3 vc3Var;
        int i;
        cq9 cq9Var;
        fq9 fq9Var;
        td3 td3Var;
        wx7 wx7Var;
        q15 q15Var;
        ux7 ux7Var;
        ux7 ux7Var2;
        fq9 fq9Var2;
        Object obj;
        try {
            if (y13Var instanceof vc3) {
                vc3Var = (vc3) y13Var;
                int i2 = vc3Var.n;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    vc3Var.n = i2 - TLObject.FLAG_31;
                    Object obj2 = vc3Var.f;
                    i = vc3Var.n;
                    t23 t23Var = t23.a;
                    if (i != 0) {
                        jmf.b(obj2);
                        vc3Var.a = dc3Var;
                        ux7 ux7Var3 = this.a;
                        vc3Var.b = ux7Var3;
                        cq9Var = this.b;
                        vc3Var.c = cq9Var;
                        fq9Var = this.c;
                        vc3Var.d = fq9Var;
                        td3Var = this.d;
                        vc3Var.e = td3Var;
                        vc3Var.n = 1;
                        wx7Var = (wx7) ux7Var3;
                        q15Var = dc3Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = vc3Var.c;
                                fq9Var2 = (fq9) vc3Var.b;
                                ux7Var = (ux7) vc3Var.a;
                                try {
                                    jmf.b(obj2);
                                    fq9Var2.a = obj;
                                    Object obj3 = fq9Var2.a;
                                    ((wx7) ux7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((wx7) ux7Var).f(null);
                                    throw th;
                                }
                            }
                            td3Var = (td3) vc3Var.c;
                            fq9Var2 = (fq9) vc3Var.b;
                            ux7Var2 = (ux7) vc3Var.a;
                            try {
                                jmf.b(obj2);
                                if (!q46.a(obj2, fq9Var2.a)) {
                                    ux7Var = ux7Var2;
                                    Object obj32 = fq9Var2.a;
                                    ((wx7) ux7Var).f(null);
                                    return obj32;
                                }
                                vc3Var.a = ux7Var2;
                                vc3Var.b = fq9Var2;
                                vc3Var.c = obj2;
                                vc3Var.n = 3;
                                if (td3Var.i(obj2, false, vc3Var) != t23Var) {
                                    obj = obj2;
                                    ux7Var = ux7Var2;
                                    fq9Var2.a = obj;
                                    Object obj322 = fq9Var2.a;
                                    ((wx7) ux7Var).f(null);
                                    return obj322;
                                }
                                return t23Var;
                            } catch (Throwable th2) {
                                th = th2;
                                ux7Var = ux7Var2;
                                ((wx7) ux7Var).f(null);
                                throw th;
                            }
                        }
                        td3Var = vc3Var.e;
                        fq9 fq9Var3 = vc3Var.d;
                        cq9Var = (cq9) vc3Var.c;
                        ?? r4 = (ux7) vc3Var.b;
                        q15 q15Var2 = (q15) vc3Var.a;
                        jmf.b(obj2);
                        fq9Var = fq9Var3;
                        q15Var = q15Var2;
                        wx7Var = r4;
                    }
                    if (!cq9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = fq9Var.a;
                    vc3Var.a = wx7Var;
                    vc3Var.b = fq9Var;
                    vc3Var.c = td3Var;
                    vc3Var.d = null;
                    vc3Var.e = null;
                    vc3Var.n = 2;
                    Object invoke = q15Var.invoke(obj4, vc3Var);
                    if (invoke != t23Var) {
                        ux7Var2 = wx7Var;
                        obj2 = invoke;
                        fq9Var2 = fq9Var;
                        if (!q46.a(obj2, fq9Var2.a)) {
                        }
                    }
                    return t23Var;
                }
            }
            if (!cq9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            ux7Var = wx7Var;
            ((wx7) ux7Var).f(null);
            throw th;
        }
        vc3Var = new vc3(this, y13Var);
        Object obj22 = vc3Var.f;
        i = vc3Var.n;
        t23 t23Var2 = t23.a;
        if (i != 0) {
        }
    }
}
