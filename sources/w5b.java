// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class w5b implements j46 {
    public final wx7 a = new wx7();
    public final fxd b = new fxd((byte) 7);
    public final r39 c = new r39((Object) new v5b(2, null), (byte) 10);

    public w5b(String str) {
    }

    @Override // j46
    public final Object a(sd3 sd3Var) {
        return new Integer(((AtomicInteger) this.b.b).incrementAndGet());
    }

    @Override // j46
    public final Object b(x13 x13Var) {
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
    /* JADX WARN: Type inference failed for: r6v0, types: [w5b] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [wx7] */
    @Override // j46
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(c15 c15Var, x13 x13Var) {
        t5b t5bVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (x13Var instanceof t5b) {
                t5bVar = (t5b) x13Var;
                int i2 = t5bVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    t5bVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = t5bVar.c;
                    i = t5bVar.e;
                    t23 t23Var = t23.a;
                    if (i != 0) {
                        jmf.b(obj3);
                        t5bVar.a = c15Var;
                        wx7 wx7Var = this.a;
                        t5bVar.b = wx7Var;
                        t5bVar.e = 1;
                        Object d = wx7Var.d(t5bVar);
                        obj = wx7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                w5c.h("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (ux7) t5bVar.a;
                            jmf.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = t5bVar.b;
                        c15Var = (c15) t5bVar.a;
                        jmf.b(obj3);
                        obj = obj5;
                    }
                    t5bVar.a = obj;
                    t5bVar.b = null;
                    t5bVar.e = 2;
                    obj3 = c15Var.invoke(t5bVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            t5bVar.a = obj;
            t5bVar.b = null;
            t5bVar.e = 2;
            obj3 = c15Var.invoke(t5bVar);
            obj2 = obj;
        } finally {
            ((wx7) this).f(null);
        }
        t5bVar = new t5b(this, x13Var);
        Object obj32 = t5bVar.c;
        i = t5bVar.e;
        t23 t23Var2 = t23.a;
    }

    @Override // j46
    public final iv4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // j46
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(q15 q15Var, x13 x13Var) {
        u5b u5bVar;
        int i;
        wx7 wx7Var;
        boolean z;
        Throwable th;
        if (x13Var instanceof u5b) {
            u5bVar = (u5b) x13Var;
            int i2 = u5bVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                u5bVar.e = i2 - TLObject.FLAG_31;
                Object obj = u5bVar.c;
                i = u5bVar.e;
                if (i != 0) {
                    jmf.b(obj);
                    wx7 wx7Var2 = this.a;
                    boolean e = wx7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        u5bVar.a = wx7Var2;
                        u5bVar.b = e;
                        u5bVar.e = 1;
                        Object invoke = q15Var.invoke(valueOf, u5bVar);
                        Object obj2 = t23.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        wx7Var = wx7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        wx7Var = wx7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            wx7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = u5bVar.b;
                    wx7Var = u5bVar.a;
                    try {
                        jmf.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    wx7Var.f(null);
                }
                return obj;
            }
        }
        u5bVar = new u5b(this, x13Var);
        Object obj3 = u5bVar.c;
        i = u5bVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
