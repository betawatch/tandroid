// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class z83 {
    public final /* synthetic */ am7 a;
    public final /* synthetic */ eb9 b;
    public final /* synthetic */ hb9 c;
    public final /* synthetic */ w93 d;

    public z83(am7 am7Var, eb9 eb9Var, hb9 hb9Var, w93 w93Var) {
        this.a = am7Var;
        this.b = eb9Var;
        this.c = hb9Var;
        this.d = w93Var;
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
    /* JADX WARN: Type inference failed for: r4v3, types: [am7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(g83 g83Var, gy2 gy2Var) {
        y83 y83Var;
        int i;
        eb9 eb9Var;
        hb9 hb9Var;
        w93 w93Var;
        cm7 cm7Var;
        kt4 kt4Var;
        am7 am7Var;
        am7 am7Var2;
        hb9 hb9Var2;
        Object obj;
        try {
            if (gy2Var instanceof y83) {
                y83Var = (y83) gy2Var;
                int i2 = y83Var.n;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    y83Var.n = i2 - TLObject.FLAG_31;
                    Object obj2 = y83Var.f;
                    i = y83Var.n;
                    bz2 bz2Var = bz2.a;
                    if (i != 0) {
                        w0f.b(obj2);
                        y83Var.a = g83Var;
                        am7 am7Var3 = this.a;
                        y83Var.b = am7Var3;
                        eb9Var = this.b;
                        y83Var.c = eb9Var;
                        hb9Var = this.c;
                        y83Var.d = hb9Var;
                        w93Var = this.d;
                        y83Var.e = w93Var;
                        y83Var.n = 1;
                        cm7Var = (cm7) am7Var3;
                        kt4Var = g83Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    okb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = y83Var.c;
                                hb9Var2 = (hb9) y83Var.b;
                                am7Var = (am7) y83Var.a;
                                try {
                                    w0f.b(obj2);
                                    hb9Var2.a = obj;
                                    Object obj3 = hb9Var2.a;
                                    ((cm7) am7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((cm7) am7Var).f(null);
                                    throw th;
                                }
                            }
                            w93Var = (w93) y83Var.c;
                            hb9Var2 = (hb9) y83Var.b;
                            am7Var2 = (am7) y83Var.a;
                            try {
                                w0f.b(obj2);
                                if (!pt5.a(obj2, hb9Var2.a)) {
                                    am7Var = am7Var2;
                                    Object obj32 = hb9Var2.a;
                                    ((cm7) am7Var).f(null);
                                    return obj32;
                                }
                                y83Var.a = am7Var2;
                                y83Var.b = hb9Var2;
                                y83Var.c = obj2;
                                y83Var.n = 3;
                                if (w93Var.i(obj2, false, y83Var) != bz2Var) {
                                    obj = obj2;
                                    am7Var = am7Var2;
                                    hb9Var2.a = obj;
                                    Object obj322 = hb9Var2.a;
                                    ((cm7) am7Var).f(null);
                                    return obj322;
                                }
                                return bz2Var;
                            } catch (Throwable th2) {
                                th = th2;
                                am7Var = am7Var2;
                                ((cm7) am7Var).f(null);
                                throw th;
                            }
                        }
                        w93Var = y83Var.e;
                        hb9 hb9Var3 = y83Var.d;
                        eb9Var = (eb9) y83Var.c;
                        ?? r4 = (am7) y83Var.b;
                        kt4 kt4Var2 = (kt4) y83Var.a;
                        w0f.b(obj2);
                        hb9Var = hb9Var3;
                        kt4Var = kt4Var2;
                        cm7Var = r4;
                    }
                    if (!eb9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = hb9Var.a;
                    y83Var.a = cm7Var;
                    y83Var.b = hb9Var;
                    y83Var.c = w93Var;
                    y83Var.d = null;
                    y83Var.e = null;
                    y83Var.n = 2;
                    Object invoke = kt4Var.invoke(obj4, y83Var);
                    if (invoke != bz2Var) {
                        am7Var2 = cm7Var;
                        obj2 = invoke;
                        hb9Var2 = hb9Var;
                        if (!pt5.a(obj2, hb9Var2.a)) {
                        }
                    }
                    return bz2Var;
                }
            }
            if (!eb9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            am7Var = cm7Var;
            ((cm7) am7Var).f(null);
            throw th;
        }
        y83Var = new y83(this, gy2Var);
        Object obj22 = y83Var.f;
        i = y83Var.n;
        bz2 bz2Var2 = bz2.a;
        if (i != 0) {
        }
    }
}
