// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class y93 {
    public final /* synthetic */ ip7 a;
    public final /* synthetic */ gg9 b;
    public final /* synthetic */ jg9 c;
    public final /* synthetic */ va3 d;

    public y93(ip7 ip7Var, gg9 gg9Var, jg9 jg9Var, va3 va3Var) {
        this.a = ip7Var;
        this.b = gg9Var;
        this.c = jg9Var;
        this.d = va3Var;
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
    /* JADX WARN: Type inference failed for: r4v3, types: [ip7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(f93 f93Var, ez2 ez2Var) {
        x93 x93Var;
        int i;
        gg9 gg9Var;
        jg9 jg9Var;
        va3 va3Var;
        kp7 kp7Var;
        rv4 rv4Var;
        ip7 ip7Var;
        ip7 ip7Var2;
        jg9 jg9Var2;
        Object obj;
        try {
            if (ez2Var instanceof x93) {
                x93Var = (x93) ez2Var;
                int i2 = x93Var.n;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    x93Var.n = i2 - TLObject.FLAG_31;
                    Object obj2 = x93Var.f;
                    i = x93Var.n;
                    zz2 zz2Var = zz2.a;
                    if (i != 0) {
                        w6f.b(obj2);
                        x93Var.a = f93Var;
                        ip7 ip7Var3 = this.a;
                        x93Var.b = ip7Var3;
                        gg9Var = this.b;
                        x93Var.c = gg9Var;
                        jg9Var = this.c;
                        x93Var.d = jg9Var;
                        va3Var = this.d;
                        x93Var.e = va3Var;
                        x93Var.n = 1;
                        kp7Var = (kp7) ip7Var3;
                        rv4Var = f93Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    xpb.d("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = x93Var.c;
                                jg9Var2 = (jg9) x93Var.b;
                                ip7Var = (ip7) x93Var.a;
                                try {
                                    w6f.b(obj2);
                                    jg9Var2.a = obj;
                                    Object obj3 = jg9Var2.a;
                                    ((kp7) ip7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((kp7) ip7Var).f(null);
                                    throw th;
                                }
                            }
                            va3Var = (va3) x93Var.c;
                            jg9Var2 = (jg9) x93Var.b;
                            ip7Var2 = (ip7) x93Var.a;
                            try {
                                w6f.b(obj2);
                                if (!fx5.a(obj2, jg9Var2.a)) {
                                    ip7Var = ip7Var2;
                                    Object obj32 = jg9Var2.a;
                                    ((kp7) ip7Var).f(null);
                                    return obj32;
                                }
                                x93Var.a = ip7Var2;
                                x93Var.b = jg9Var2;
                                x93Var.c = obj2;
                                x93Var.n = 3;
                                if (va3Var.i(obj2, false, x93Var) != zz2Var) {
                                    obj = obj2;
                                    ip7Var = ip7Var2;
                                    jg9Var2.a = obj;
                                    Object obj322 = jg9Var2.a;
                                    ((kp7) ip7Var).f(null);
                                    return obj322;
                                }
                                return zz2Var;
                            } catch (Throwable th2) {
                                th = th2;
                                ip7Var = ip7Var2;
                                ((kp7) ip7Var).f(null);
                                throw th;
                            }
                        }
                        va3Var = x93Var.e;
                        jg9 jg9Var3 = x93Var.d;
                        gg9Var = (gg9) x93Var.c;
                        ?? r4 = (ip7) x93Var.b;
                        rv4 rv4Var2 = (rv4) x93Var.a;
                        w6f.b(obj2);
                        jg9Var = jg9Var3;
                        rv4Var = rv4Var2;
                        kp7Var = r4;
                    }
                    if (!gg9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = jg9Var.a;
                    x93Var.a = kp7Var;
                    x93Var.b = jg9Var;
                    x93Var.c = va3Var;
                    x93Var.d = null;
                    x93Var.e = null;
                    x93Var.n = 2;
                    Object invoke = rv4Var.invoke(obj4, x93Var);
                    if (invoke != zz2Var) {
                        ip7Var2 = kp7Var;
                        obj2 = invoke;
                        jg9Var2 = jg9Var;
                        if (!fx5.a(obj2, jg9Var2.a)) {
                        }
                    }
                    return zz2Var;
                }
            }
            if (!gg9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            ip7Var = kp7Var;
            ((kp7) ip7Var).f(null);
            throw th;
        }
        x93Var = new x93(this, ez2Var);
        Object obj22 = x93Var.f;
        i = x93Var.n;
        zz2 zz2Var2 = zz2.a;
        if (i != 0) {
        }
    }
}
