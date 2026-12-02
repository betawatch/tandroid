// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class x83 {
    public final /* synthetic */ hn7 a;
    public final /* synthetic */ gd9 b;
    public final /* synthetic */ jd9 c;
    public final /* synthetic */ u93 d;

    public x83(hn7 hn7Var, gd9 gd9Var, jd9 jd9Var, u93 u93Var) {
        this.a = hn7Var;
        this.b = gd9Var;
        this.c = jd9Var;
        this.d = u93Var;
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
    /* JADX WARN: Type inference failed for: r4v3, types: [hn7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(e83 e83Var, ey2 ey2Var) {
        w83 w83Var;
        int i;
        gd9 gd9Var;
        jd9 jd9Var;
        u93 u93Var;
        jn7 jn7Var;
        gu4 gu4Var;
        hn7 hn7Var;
        hn7 hn7Var2;
        jd9 jd9Var2;
        Object obj;
        try {
            if (ey2Var instanceof w83) {
                w83Var = (w83) ey2Var;
                int i2 = w83Var.n;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    w83Var.n = i2 - TLObject.FLAG_31;
                    Object obj2 = w83Var.f;
                    i = w83Var.n;
                    zy2 zy2Var = zy2.a;
                    if (i != 0) {
                        m3f.b(obj2);
                        w83Var.a = e83Var;
                        hn7 hn7Var3 = this.a;
                        w83Var.b = hn7Var3;
                        gd9Var = this.b;
                        w83Var.c = gd9Var;
                        jd9Var = this.c;
                        w83Var.d = jd9Var;
                        u93Var = this.d;
                        w83Var.e = u93Var;
                        w83Var.n = 1;
                        jn7Var = (jn7) hn7Var3;
                        gu4Var = e83Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    rmb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = w83Var.c;
                                jd9Var2 = (jd9) w83Var.b;
                                hn7Var = (hn7) w83Var.a;
                                try {
                                    m3f.b(obj2);
                                    jd9Var2.a = obj;
                                    Object obj3 = jd9Var2.a;
                                    ((jn7) hn7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((jn7) hn7Var).f(null);
                                    throw th;
                                }
                            }
                            u93Var = (u93) w83Var.c;
                            jd9Var2 = (jd9) w83Var.b;
                            hn7Var2 = (hn7) w83Var.a;
                            try {
                                m3f.b(obj2);
                                if (!uu5.a(obj2, jd9Var2.a)) {
                                    hn7Var = hn7Var2;
                                    Object obj32 = jd9Var2.a;
                                    ((jn7) hn7Var).f(null);
                                    return obj32;
                                }
                                w83Var.a = hn7Var2;
                                w83Var.b = jd9Var2;
                                w83Var.c = obj2;
                                w83Var.n = 3;
                                if (u93Var.i(obj2, false, w83Var) != zy2Var) {
                                    obj = obj2;
                                    hn7Var = hn7Var2;
                                    jd9Var2.a = obj;
                                    Object obj322 = jd9Var2.a;
                                    ((jn7) hn7Var).f(null);
                                    return obj322;
                                }
                                return zy2Var;
                            } catch (Throwable th2) {
                                th = th2;
                                hn7Var = hn7Var2;
                                ((jn7) hn7Var).f(null);
                                throw th;
                            }
                        }
                        u93Var = w83Var.e;
                        jd9 jd9Var3 = w83Var.d;
                        gd9Var = (gd9) w83Var.c;
                        ?? r4 = (hn7) w83Var.b;
                        gu4 gu4Var2 = (gu4) w83Var.a;
                        m3f.b(obj2);
                        jd9Var = jd9Var3;
                        gu4Var = gu4Var2;
                        jn7Var = r4;
                    }
                    if (!gd9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = jd9Var.a;
                    w83Var.a = jn7Var;
                    w83Var.b = jd9Var;
                    w83Var.c = u93Var;
                    w83Var.d = null;
                    w83Var.e = null;
                    w83Var.n = 2;
                    Object invoke = gu4Var.invoke(obj4, w83Var);
                    if (invoke != zy2Var) {
                        hn7Var2 = jn7Var;
                        obj2 = invoke;
                        jd9Var2 = jd9Var;
                        if (!uu5.a(obj2, jd9Var2.a)) {
                        }
                    }
                    return zy2Var;
                }
            }
            if (!gd9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            hn7Var = jn7Var;
            ((jn7) hn7Var).f(null);
            throw th;
        }
        w83Var = new w83(this, ey2Var);
        Object obj22 = w83Var.f;
        i = w83Var.n;
        zy2 zy2Var2 = zy2.a;
        if (i != 0) {
        }
    }
}
