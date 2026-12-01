// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class x83 {
    public final /* synthetic */ hn7 a;
    public final /* synthetic */ fd9 b;
    public final /* synthetic */ id9 c;
    public final /* synthetic */ u93 d;

    public x83(hn7 hn7Var, fd9 fd9Var, id9 id9Var, u93 u93Var) {
        this.a = hn7Var;
        this.b = fd9Var;
        this.c = id9Var;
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
        fd9 fd9Var;
        id9 id9Var;
        u93 u93Var;
        jn7 jn7Var;
        hu4 hu4Var;
        hn7 hn7Var;
        hn7 hn7Var2;
        id9 id9Var2;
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
                        l3f.b(obj2);
                        w83Var.a = e83Var;
                        hn7 hn7Var3 = this.a;
                        w83Var.b = hn7Var3;
                        fd9Var = this.b;
                        w83Var.c = fd9Var;
                        id9Var = this.c;
                        w83Var.d = id9Var;
                        u93Var = this.d;
                        w83Var.e = u93Var;
                        w83Var.n = 1;
                        jn7Var = (jn7) hn7Var3;
                        hu4Var = e83Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    qmb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = w83Var.c;
                                id9Var2 = (id9) w83Var.b;
                                hn7Var = (hn7) w83Var.a;
                                try {
                                    l3f.b(obj2);
                                    id9Var2.a = obj;
                                    Object obj3 = id9Var2.a;
                                    ((jn7) hn7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((jn7) hn7Var).f(null);
                                    throw th;
                                }
                            }
                            u93Var = (u93) w83Var.c;
                            id9Var2 = (id9) w83Var.b;
                            hn7Var2 = (hn7) w83Var.a;
                            try {
                                l3f.b(obj2);
                                if (!vu5.a(obj2, id9Var2.a)) {
                                    hn7Var = hn7Var2;
                                    Object obj32 = id9Var2.a;
                                    ((jn7) hn7Var).f(null);
                                    return obj32;
                                }
                                w83Var.a = hn7Var2;
                                w83Var.b = id9Var2;
                                w83Var.c = obj2;
                                w83Var.n = 3;
                                if (u93Var.i(obj2, false, w83Var) != zy2Var) {
                                    obj = obj2;
                                    hn7Var = hn7Var2;
                                    id9Var2.a = obj;
                                    Object obj322 = id9Var2.a;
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
                        id9 id9Var3 = w83Var.d;
                        fd9Var = (fd9) w83Var.c;
                        ?? r4 = (hn7) w83Var.b;
                        hu4 hu4Var2 = (hu4) w83Var.a;
                        l3f.b(obj2);
                        id9Var = id9Var3;
                        hu4Var = hu4Var2;
                        jn7Var = r4;
                    }
                    if (!fd9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = id9Var.a;
                    w83Var.a = jn7Var;
                    w83Var.b = id9Var;
                    w83Var.c = u93Var;
                    w83Var.d = null;
                    w83Var.e = null;
                    w83Var.n = 2;
                    Object invoke = hu4Var.invoke(obj4, w83Var);
                    if (invoke != zy2Var) {
                        hn7Var2 = jn7Var;
                        obj2 = invoke;
                        id9Var2 = id9Var;
                        if (!vu5.a(obj2, id9Var2.a)) {
                        }
                    }
                    return zy2Var;
                }
            }
            if (!fd9Var.a) {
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
