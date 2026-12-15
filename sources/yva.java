// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class yva implements ux5 {
    public final gq7 a = new gq7();
    public final rjd b = new rjd((byte) 7);
    public final uz8 c = new uz8(new xva(2, null), 9);

    public yva(String str) {
    }

    @Override // ux5
    public final Object a(ib3 ib3Var) {
        return new Integer(((AtomicInteger) this.b.a).incrementAndGet());
    }

    @Override // ux5
    public final Object b(qz2 qz2Var) {
        return new Integer(((AtomicInteger) this.b.a).get());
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
    /* JADX WARN: Type inference failed for: r6v0, types: [yva] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [gq7] */
    @Override // ux5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(qv4 qv4Var, qz2 qz2Var) {
        vva vvaVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (qz2Var instanceof vva) {
                vvaVar = (vva) qz2Var;
                int i2 = vvaVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    vvaVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = vvaVar.c;
                    i = vvaVar.e;
                    m03 m03Var = m03.a;
                    if (i != 0) {
                        q8f.b(obj3);
                        vvaVar.a = qv4Var;
                        gq7 gq7Var = this.a;
                        vvaVar.b = gq7Var;
                        vvaVar.e = 1;
                        Object d = gq7Var.d(vvaVar);
                        obj = gq7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                irb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (eq7) vvaVar.a;
                            q8f.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = vvaVar.b;
                        qv4Var = (qv4) vvaVar.a;
                        q8f.b(obj3);
                        obj = obj5;
                    }
                    vvaVar.a = obj;
                    vvaVar.b = null;
                    vvaVar.e = 2;
                    obj3 = qv4Var.invoke(vvaVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            vvaVar.a = obj;
            vvaVar.b = null;
            vvaVar.e = 2;
            obj3 = qv4Var.invoke(vvaVar);
            obj2 = obj;
        } finally {
            ((gq7) this).f(null);
        }
        vvaVar = new vva(this, qz2Var);
        Object obj32 = vvaVar.c;
        i = vvaVar.e;
        m03 m03Var2 = m03.a;
    }

    @Override // ux5
    public final hq4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // ux5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ew4 ew4Var, qz2 qz2Var) {
        wva wvaVar;
        int i;
        gq7 gq7Var;
        boolean z;
        Throwable th;
        if (qz2Var instanceof wva) {
            wvaVar = (wva) qz2Var;
            int i2 = wvaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                wvaVar.e = i2 - TLObject.FLAG_31;
                Object obj = wvaVar.c;
                i = wvaVar.e;
                if (i != 0) {
                    q8f.b(obj);
                    gq7 gq7Var2 = this.a;
                    boolean e = gq7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        wvaVar.a = gq7Var2;
                        wvaVar.b = e;
                        wvaVar.e = 1;
                        Object invoke = ew4Var.invoke(valueOf, wvaVar);
                        Object obj2 = m03.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        gq7Var = gq7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        gq7Var = gq7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            gq7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = wvaVar.b;
                    gq7Var = wvaVar.a;
                    try {
                        q8f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    gq7Var.f(null);
                }
                return obj;
            }
        }
        wvaVar = new wva(this, qz2Var);
        Object obj3 = wvaVar.c;
        i = wvaVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
