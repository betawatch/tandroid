// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class x4b implements g46 {
    public final ix7 a = new ix7();
    public final wvd b = new wvd((byte) 7);
    public final r29 c = new r29((Object) new w4b(2, null), (byte) 10);

    public x4b(String str) {
    }

    @Override // g46
    public final Object a(qd3 qd3Var) {
        return new Integer(((AtomicInteger) this.b.b).incrementAndGet());
    }

    @Override // g46
    public final Object b(v13 v13Var) {
        return new Integer(((AtomicInteger) this.b.b).get());
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        if (r8 != r5) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004e, code lost:
    
        if (r8 != r5) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r6v0, types: [x4b] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [ix7] */
    @Override // g46
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(a15 a15Var, v13 v13Var) {
        u4b u4bVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (v13Var instanceof u4b) {
                u4bVar = (u4b) v13Var;
                int i2 = u4bVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    u4bVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = u4bVar.c;
                    i = u4bVar.e;
                    r23 r23Var = r23.a;
                    if (i != 0) {
                        blf.b(obj3);
                        u4bVar.a = a15Var;
                        ix7 ix7Var = this.a;
                        u4bVar.b = ix7Var;
                        u4bVar.e = 1;
                        Object d = ix7Var.d(u4bVar);
                        obj = ix7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                qac.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (gx7) u4bVar.a;
                            blf.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = u4bVar.b;
                        a15Var = (a15) u4bVar.a;
                        blf.b(obj3);
                        obj = obj5;
                    }
                    u4bVar.a = obj;
                    u4bVar.b = null;
                    u4bVar.e = 2;
                    obj3 = a15Var.invoke(u4bVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            u4bVar.a = obj;
            u4bVar.b = null;
            u4bVar.e = 2;
            obj3 = a15Var.invoke(u4bVar);
            obj2 = obj;
        } finally {
            ((ix7) this).f(null);
        }
        u4bVar = new u4b(this, v13Var);
        Object obj32 = u4bVar.c;
        i = u4bVar.e;
        r23 r23Var2 = r23.a;
    }

    @Override // g46
    public final gv4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // g46
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(o15 o15Var, v13 v13Var) {
        v4b v4bVar;
        int i;
        ix7 ix7Var;
        boolean z;
        Throwable th;
        if (v13Var instanceof v4b) {
            v4bVar = (v4b) v13Var;
            int i2 = v4bVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                v4bVar.e = i2 - TLObject.FLAG_31;
                Object obj = v4bVar.c;
                i = v4bVar.e;
                if (i != 0) {
                    blf.b(obj);
                    ix7 ix7Var2 = this.a;
                    boolean e = ix7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        v4bVar.a = ix7Var2;
                        v4bVar.b = e;
                        v4bVar.e = 1;
                        Object invoke = o15Var.invoke(valueOf, v4bVar);
                        Object obj2 = r23.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        ix7Var = ix7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        ix7Var = ix7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            ix7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = v4bVar.b;
                    ix7Var = v4bVar.a;
                    try {
                        blf.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    ix7Var.f(null);
                }
                return obj;
            }
        }
        v4bVar = new v4b(this, v13Var);
        Object obj3 = v4bVar.c;
        i = v4bVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
