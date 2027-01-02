// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class z63 {
    public final /* synthetic */ xk7 a;
    public final /* synthetic */ g99 b;
    public final /* synthetic */ j99 c;
    public final /* synthetic */ w73 d;

    public z63(xk7 xk7Var, g99 g99Var, j99 j99Var, w73 w73Var) {
        this.a = xk7Var;
        this.b = g99Var;
        this.c = j99Var;
        this.d = w73Var;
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
    /* JADX WARN: Type inference failed for: r4v3, types: [xk7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(g63 g63Var, jw2 jw2Var) {
        y63 y63Var;
        int i;
        g99 g99Var;
        j99 j99Var;
        w73 w73Var;
        zk7 zk7Var;
        bt4 bt4Var;
        xk7 xk7Var;
        xk7 xk7Var2;
        j99 j99Var2;
        Object obj;
        try {
            if (jw2Var instanceof y63) {
                y63Var = (y63) jw2Var;
                int i2 = y63Var.n;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    y63Var.n = i2 - TLObject.FLAG_31;
                    Object obj2 = y63Var.f;
                    i = y63Var.n;
                    dx2 dx2Var = dx2.a;
                    if (i != 0) {
                        d8i.b(obj2);
                        y63Var.a = g63Var;
                        xk7 xk7Var3 = this.a;
                        y63Var.b = xk7Var3;
                        g99Var = this.b;
                        y63Var.c = g99Var;
                        j99Var = this.c;
                        y63Var.d = j99Var;
                        w73Var = this.d;
                        y63Var.e = w73Var;
                        y63Var.n = 1;
                        zk7Var = (zk7) xk7Var3;
                        bt4Var = g63Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    fce.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = y63Var.c;
                                j99Var2 = (j99) y63Var.b;
                                xk7Var = (xk7) y63Var.a;
                                try {
                                    d8i.b(obj2);
                                    j99Var2.a = obj;
                                    Object obj3 = j99Var2.a;
                                    ((zk7) xk7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((zk7) xk7Var).f(null);
                                    throw th;
                                }
                            }
                            w73Var = (w73) y63Var.c;
                            j99Var2 = (j99) y63Var.b;
                            xk7Var2 = (xk7) y63Var.a;
                            try {
                                d8i.b(obj2);
                                if (!mt5.a(obj2, j99Var2.a)) {
                                    xk7Var = xk7Var2;
                                    Object obj32 = j99Var2.a;
                                    ((zk7) xk7Var).f(null);
                                    return obj32;
                                }
                                y63Var.a = xk7Var2;
                                y63Var.b = j99Var2;
                                y63Var.c = obj2;
                                y63Var.n = 3;
                                if (w73Var.i(obj2, false, y63Var) != dx2Var) {
                                    obj = obj2;
                                    xk7Var = xk7Var2;
                                    j99Var2.a = obj;
                                    Object obj322 = j99Var2.a;
                                    ((zk7) xk7Var).f(null);
                                    return obj322;
                                }
                                return dx2Var;
                            } catch (Throwable th2) {
                                th = th2;
                                xk7Var = xk7Var2;
                                ((zk7) xk7Var).f(null);
                                throw th;
                            }
                        }
                        w73Var = y63Var.e;
                        j99 j99Var3 = y63Var.d;
                        g99Var = (g99) y63Var.c;
                        ?? r4 = (xk7) y63Var.b;
                        bt4 bt4Var2 = (bt4) y63Var.a;
                        d8i.b(obj2);
                        j99Var = j99Var3;
                        bt4Var = bt4Var2;
                        zk7Var = r4;
                    }
                    if (!g99Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = j99Var.a;
                    y63Var.a = zk7Var;
                    y63Var.b = j99Var;
                    y63Var.c = w73Var;
                    y63Var.d = null;
                    y63Var.e = null;
                    y63Var.n = 2;
                    Object invoke = bt4Var.invoke(obj4, y63Var);
                    if (invoke != dx2Var) {
                        xk7Var2 = zk7Var;
                        obj2 = invoke;
                        j99Var2 = j99Var;
                        if (!mt5.a(obj2, j99Var2.a)) {
                        }
                    }
                    return dx2Var;
                }
            }
            if (!g99Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            xk7Var = zk7Var;
            ((zk7) xk7Var).f(null);
            throw th;
        }
        y63Var = new y63(this, jw2Var);
        Object obj22 = y63Var.f;
        i = y63Var.n;
        dx2 dx2Var2 = dx2.a;
        if (i != 0) {
        }
    }
}
