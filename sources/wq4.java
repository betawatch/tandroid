// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wq4 extends gyb implements l05 {
    public final /* synthetic */ byte a;
    public byte b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wq4(Object obj, Object obj2, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new wq4((xq4) this.c, (esa) obj2, v03Var, (byte) 0);
            case 1:
                return new wq4((e1b) this.c, (tqa) obj2, v03Var, (byte) 1);
            default:
                return new wq4((zjd) obj2, v03Var);
        }
    }

    @Override // l05
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        q13 q13Var = (q13) obj;
        v03 v03Var = (v03) obj2;
        switch (b) {
        }
        return ((wq4) create(q13Var, v03Var)).invokeSuspend(fscVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x01d5, code lost:
    
        if (r0.a(r5, r20) == r6) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:?, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x021f, code lost:
    
        if (r4.e(r0, b1b.b, r20) == r6) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x028a, code lost:
    
        if (r3.b(r20) == r6) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:?, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0254, code lost:
    
        if (r4 != r6) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0177, code lost:
    
        if (r2.invoke(r0, r20) != r6) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0077  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0177 -> B:8:0x017b). Please report as a decompilation issue!!! */
    @Override // jh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object b;
        fsc fscVar;
        ok1 ok1Var;
        Object obj2;
        a31 a31Var;
        a31 a31Var2;
        yl1 yl1Var;
        byte b2 = this.a;
        Object obj3 = this.d;
        fsc fscVar2 = fsc.a;
        r13 r13Var = r13.a;
        byte b3 = 1;
        switch (b2) {
            case 0:
                xq4 xq4Var = (xq4) this.c;
                gsa gsaVar = xq4Var.b;
                byte b4 = this.b;
                if (b4 == 0) {
                    wjf.b(obj);
                    er4 er4Var = er4.a;
                    this.b = (byte) 1;
                    b = er4Var.b(this);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            wzb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        wjf.b(obj);
                        Boolean b5 = gsaVar.a.b();
                        if ((b5 == null && (b5 = gsaVar.b.b()) == null) ? true : b5.booleanValue()) {
                            aq4 aq4Var = xq4Var.a;
                            cq4 cq4Var = new cq4((byte) 8);
                            aq4Var.a();
                            aq4Var.j.add(cq4Var);
                        } else {
                            bge.a(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                        }
                        return fscVar2;
                    }
                    wjf.b(obj);
                    b = obj;
                }
                Collection values = ((Map) b).values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        if (((p23) it.next()).a.a()) {
                            this.b = (byte) 2;
                            break;
                        }
                    }
                }
                bge.a(Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events."));
                return fscVar2;
            case 1:
                tqa tqaVar = (tqa) obj3;
                e1b e1bVar = (e1b) this.c;
                byte b6 = this.b;
                try {
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App foregrounded, failed to update data. Message: " + e.getMessage());
                    if (e1bVar.d(tqaVar)) {
                        xqa a = e1bVar.b.a(tqaVar.a);
                        e1bVar.h = tqa.a(tqaVar, a, null, null, 4);
                        dra draVar = e1bVar.c;
                        lge.b(h1f.a(draVar.e), new bra(draVar, a, null));
                        String str = a.a;
                        this.b = (byte) 2;
                        break;
                    }
                }
                if (b6 == 0) {
                    wjf.b(obj);
                    pb3 pb3Var = e1bVar.e;
                    c1b c1bVar = new c1b(e1bVar, null, (byte) 1);
                    this.b = (byte) 1;
                    break;
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            wjf.b(obj);
                            return fscVar2;
                        }
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wjf.b(obj);
                }
                return fscVar2;
            default:
                zjd zjdVar = (zjd) obj3;
                byte b7 = this.b;
                if (b7 == 0) {
                    wjf.b(obj);
                    if (((AtomicInteger) ((sud) zjdVar.e).b).get() <= 0) {
                        wzb.b("Check failed.");
                    }
                    ddf.a(((q13) zjdVar.b).c());
                    ok1 ok1Var2 = (ok1) zjdVar.c;
                    a31Var = (a31) zjdVar.d;
                    this.c = ok1Var2;
                    this.b = b3;
                    a31Var.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater = a31.c;
                    Unsafe unsafe = ey.a;
                    long j = a31.x;
                    yl1 yl1Var2 = (yl1) unsafe.getObjectVolatile(a31Var, j);
                    while (!a31Var.s()) {
                    }
                    Throwable l = a31Var.l();
                    int i = z7b.a;
                    throw l;
                }
                if (b7 == 1) {
                    ok1 ok1Var3 = (ok1) this.c;
                    wjf.b(obj);
                    ok1Var = ok1Var3;
                    fscVar = fscVar2;
                    obj2 = obj;
                    this.c = null;
                    this.b = (byte) 2;
                } else {
                    if (b7 == 2) {
                        wjf.b(obj);
                        fscVar = fscVar2;
                        fscVar2 = fscVar;
                        if (((AtomicInteger) ((sud) zjdVar.e).b).decrementAndGet() == 0) {
                            return fscVar2;
                        }
                        b3 = 1;
                        ddf.a(((q13) zjdVar.b).c());
                        ok1 ok1Var22 = (ok1) zjdVar.c;
                        a31Var = (a31) zjdVar.d;
                        this.c = ok1Var22;
                        this.b = b3;
                        a31Var.getClass();
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = a31.c;
                        Unsafe unsafe2 = ey.a;
                        long j2 = a31.x;
                        yl1 yl1Var22 = (yl1) unsafe2.getObjectVolatile(a31Var, j2);
                        while (!a31Var.s()) {
                            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(a31Var);
                            long j3 = c31.b;
                            a31 a31Var3 = a31Var;
                            long j4 = andIncrement / j3;
                            int i2 = (int) (andIncrement % j3);
                            if (yl1Var22.d == j4) {
                                a31Var2 = a31Var3;
                            } else {
                                a31Var2 = a31Var3;
                                yl1 h = a31Var2.h(j4, yl1Var22);
                                if (h == null) {
                                    a31Var = a31Var2;
                                } else {
                                    yl1Var22 = h;
                                }
                            }
                            long j5 = j2;
                            yl1 yl1Var3 = yl1Var22;
                            a31Var = a31Var2;
                            Object C = a31Var.C(yl1Var3, i2, andIncrement, null);
                            cv3 cv3Var = c31.m;
                            if (C != cv3Var) {
                                ok1 ok1Var4 = ok1Var22;
                                cv3 cv3Var2 = c31.o;
                                if (C != cv3Var2) {
                                    fscVar = fscVar2;
                                    if (C == c31.n) {
                                        ad1 a2 = dhe.a(wbf.a(this));
                                        try {
                                            Object C2 = a31Var.C(yl1Var3, i2, andIncrement, a2);
                                            if (C2 == cv3Var) {
                                                a2.a(yl1Var3, i2);
                                            } else if (C2 != cv3Var2) {
                                                yl1Var3.b();
                                                a2.A(C2, null);
                                            } else {
                                                if (andIncrement < a31Var.o()) {
                                                    yl1Var3.b();
                                                }
                                                yl1 yl1Var4 = (yl1) ey.a.getObjectVolatile(a31Var, j5);
                                                while (true) {
                                                    if (a31Var.s()) {
                                                        a2.resumeWith(new cu9(a31Var.l()));
                                                    } else {
                                                        long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(a31Var);
                                                        long j6 = c31.b;
                                                        long j7 = andIncrement2 / j6;
                                                        int i3 = (int) (andIncrement2 % j6);
                                                        if (yl1Var4.d == j7) {
                                                            yl1Var = yl1Var4;
                                                        } else {
                                                            yl1 h2 = a31Var.h(j7, yl1Var4);
                                                            if (h2 != null) {
                                                                yl1Var = h2;
                                                            } else {
                                                                continue;
                                                            }
                                                        }
                                                        Object C3 = a31Var.C(yl1Var, i3, andIncrement2, a2);
                                                        yl1 yl1Var5 = yl1Var;
                                                        if (C3 == c31.m) {
                                                            a2.a(yl1Var5, i3);
                                                        } else if (C3 == c31.o) {
                                                            if (andIncrement2 < a31Var.o()) {
                                                                yl1Var5.b();
                                                            }
                                                            yl1Var4 = yl1Var5;
                                                        } else {
                                                            if (C3 == c31.n) {
                                                                throw new IllegalStateException("unexpected");
                                                            }
                                                            yl1Var5.b();
                                                            a2.A(C3, null);
                                                        }
                                                    }
                                                }
                                            }
                                            obj2 = a2.q();
                                        } catch (Throwable th) {
                                            a2.z();
                                            throw th;
                                        }
                                    } else {
                                        yl1Var3.b();
                                        obj2 = C;
                                    }
                                    if (obj2 != r13Var) {
                                        ok1Var = ok1Var4;
                                        this.c = null;
                                        this.b = (byte) 2;
                                        break;
                                    }
                                    return r13Var;
                                }
                                if (andIncrement < a31Var.o()) {
                                    yl1Var3.b();
                                }
                                ok1Var22 = ok1Var4;
                                yl1Var22 = yl1Var3;
                                j2 = j5;
                            } else {
                                wzb.b("unexpected");
                            }
                        }
                        Throwable l2 = a31Var.l();
                        int i4 = z7b.a;
                        throw l2;
                    }
                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wq4(zjd zjdVar, v03 v03Var) {
        super(2, v03Var);
        this.a = (byte) 2;
        this.d = zjdVar;
    }
}
