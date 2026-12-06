// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class v93 {
    public final /* synthetic */ oo7 a;
    public final /* synthetic */ lf9 b;
    public final /* synthetic */ of9 c;
    public final /* synthetic */ sa3 d;

    public v93(oo7 oo7Var, lf9 lf9Var, of9 of9Var, sa3 sa3Var) {
        this.a = oo7Var;
        this.b = lf9Var;
        this.c = of9Var;
        this.d = sa3Var;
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
    /* JADX WARN: Type inference failed for: r4v3, types: [oo7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(c93 c93Var, cz2 cz2Var) {
        u93 u93Var;
        int i;
        lf9 lf9Var;
        of9 of9Var;
        sa3 sa3Var;
        qo7 qo7Var;
        ov4 ov4Var;
        oo7 oo7Var;
        oo7 oo7Var2;
        of9 of9Var2;
        Object obj;
        try {
            if (cz2Var instanceof u93) {
                u93Var = (u93) cz2Var;
                int i2 = u93Var.n;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    u93Var.n = i2 - TLObject.FLAG_31;
                    Object obj2 = u93Var.f;
                    i = u93Var.n;
                    xz2 xz2Var = xz2.a;
                    if (i != 0) {
                        i6f.b(obj2);
                        u93Var.a = c93Var;
                        oo7 oo7Var3 = this.a;
                        u93Var.b = oo7Var3;
                        lf9Var = this.b;
                        u93Var.c = lf9Var;
                        of9Var = this.c;
                        u93Var.d = of9Var;
                        sa3Var = this.d;
                        u93Var.e = sa3Var;
                        u93Var.n = 1;
                        qo7Var = (qo7) oo7Var3;
                        ov4Var = c93Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = u93Var.c;
                                of9Var2 = (of9) u93Var.b;
                                oo7Var = (oo7) u93Var.a;
                                try {
                                    i6f.b(obj2);
                                    of9Var2.a = obj;
                                    Object obj3 = of9Var2.a;
                                    ((qo7) oo7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((qo7) oo7Var).f(null);
                                    throw th;
                                }
                            }
                            sa3Var = (sa3) u93Var.c;
                            of9Var2 = (of9) u93Var.b;
                            oo7Var2 = (oo7) u93Var.a;
                            try {
                                i6f.b(obj2);
                                if (!dw5.a(obj2, of9Var2.a)) {
                                    oo7Var = oo7Var2;
                                    Object obj32 = of9Var2.a;
                                    ((qo7) oo7Var).f(null);
                                    return obj32;
                                }
                                u93Var.a = oo7Var2;
                                u93Var.b = of9Var2;
                                u93Var.c = obj2;
                                u93Var.n = 3;
                                if (sa3Var.i(obj2, false, u93Var) != xz2Var) {
                                    obj = obj2;
                                    oo7Var = oo7Var2;
                                    of9Var2.a = obj;
                                    Object obj322 = of9Var2.a;
                                    ((qo7) oo7Var).f(null);
                                    return obj322;
                                }
                                return xz2Var;
                            } catch (Throwable th2) {
                                th = th2;
                                oo7Var = oo7Var2;
                                ((qo7) oo7Var).f(null);
                                throw th;
                            }
                        }
                        sa3Var = u93Var.e;
                        of9 of9Var3 = u93Var.d;
                        lf9Var = (lf9) u93Var.c;
                        ?? r4 = (oo7) u93Var.b;
                        ov4 ov4Var2 = (ov4) u93Var.a;
                        i6f.b(obj2);
                        of9Var = of9Var3;
                        ov4Var = ov4Var2;
                        qo7Var = r4;
                    }
                    if (!lf9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = of9Var.a;
                    u93Var.a = qo7Var;
                    u93Var.b = of9Var;
                    u93Var.c = sa3Var;
                    u93Var.d = null;
                    u93Var.e = null;
                    u93Var.n = 2;
                    Object invoke = ov4Var.invoke(obj4, u93Var);
                    if (invoke != xz2Var) {
                        oo7Var2 = qo7Var;
                        obj2 = invoke;
                        of9Var2 = of9Var;
                        if (!dw5.a(obj2, of9Var2.a)) {
                        }
                    }
                    return xz2Var;
                }
            }
            if (!lf9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            oo7Var = qo7Var;
            ((qo7) oo7Var).f(null);
            throw th;
        }
        u93Var = new u93(this, cz2Var);
        Object obj22 = u93Var.f;
        i = u93Var.n;
        xz2 xz2Var2 = xz2.a;
        if (i != 0) {
        }
    }
}
