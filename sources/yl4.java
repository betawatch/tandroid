// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class yl4 extends tlb implements zu4 {
    public final /* synthetic */ byte a;
    public byte b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yl4(Object obj, Object obj2, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new yl4((zl4) this.c, (lga) obj2, wy2Var, (byte) 0);
            case 1:
                return new yl4((mpa) this.c, (afa) obj2, wy2Var, (byte) 1);
            default:
                return new yl4((c5d) obj2, wy2Var);
        }
    }

    @Override // zu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((yl4) create(rz2Var, wy2Var)).invokeSuspend(ffcVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x01d9, code lost:
    
        if (r0.a(r6, r20) == r7) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:?, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0222, code lost:
    
        if (r5.e(r0, jpa.b, r20) == r7) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x028d, code lost:
    
        if (r4.b(r20) == r7) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:?, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0257, code lost:
    
        if (r5 != r7) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x017c, code lost:
    
        if (r2.invoke(r0, r20) != r7) goto L85;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0078  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x017c -> B:8:0x0180). Please report as a decompilation issue!!! */
    @Override // ng0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object b;
        ffc ffcVar;
        jj1 jj1Var;
        Object obj2;
        x11 x11Var;
        x11 x11Var2;
        vb1 vb1Var;
        rk1 rk1Var;
        byte b2 = this.a;
        Object obj3 = this.d;
        ffc ffcVar2 = ffc.a;
        sz2 sz2Var = sz2.a;
        byte b3 = 1;
        switch (b2) {
            case 0:
                zl4 zl4Var = (zl4) this.c;
                nga ngaVar = zl4Var.b;
                byte b4 = this.b;
                if (b4 == 0) {
                    j4f.b(obj);
                    gm4 gm4Var = gm4.a;
                    this.b = (byte) 1;
                    b = gm4Var.b(this);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            jnb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j4f.b(obj);
                        Boolean b5 = ngaVar.a.b();
                        if ((b5 == null && (b5 = ngaVar.b.b()) == null) ? true : b5.booleanValue()) {
                            bl4 bl4Var = zl4Var.a;
                            dl4 dl4Var = new dl4((byte) 4);
                            bl4Var.a();
                            bl4Var.j.add(dl4Var);
                        } else {
                            q0e.a(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                        }
                        return ffcVar2;
                    }
                    j4f.b(obj);
                    b = obj;
                }
                Collection values = ((Map) b).values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        if (((q03) it.next()).a.a()) {
                            this.b = (byte) 2;
                            break;
                        }
                    }
                }
                q0e.a(Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events."));
                return ffcVar2;
            case 1:
                afa afaVar = (afa) obj3;
                mpa mpaVar = (mpa) this.c;
                byte b6 = this.b;
                try {
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App foregrounded, failed to update data. Message: " + e.getMessage());
                    if (mpaVar.d(afaVar)) {
                        efa a = mpaVar.b.a(afaVar.a);
                        mpaVar.h = afa.a(afaVar, a, null, null, 4);
                        kfa kfaVar = mpaVar.c;
                        j1e.b(hle.a(kfaVar.e), new ifa(kfaVar, a, null));
                        String str = a.a;
                        this.b = (byte) 2;
                        break;
                    }
                }
                if (b6 == 0) {
                    j4f.b(obj);
                    n93 n93Var = mpaVar.e;
                    kpa kpaVar = new kpa(mpaVar, null, (byte) 1);
                    this.b = (byte) 1;
                    break;
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            j4f.b(obj);
                            return ffcVar2;
                        }
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j4f.b(obj);
                }
                return ffcVar2;
            default:
                c5d c5dVar = (c5d) obj3;
                byte b7 = this.b;
                if (b7 == 0) {
                    j4f.b(obj);
                    if (((AtomicInteger) ((rfd) c5dVar.e).a).get() <= 0) {
                        jnb.g("Check failed.");
                    }
                    cxe.a(((rz2) c5dVar.b).c());
                    jj1 jj1Var2 = (jj1) c5dVar.c;
                    x11Var = (x11) c5dVar.d;
                    this.c = jj1Var2;
                    this.b = b3;
                    x11Var.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater = x11.c;
                    Unsafe unsafe = qx.a;
                    long j = x11.x;
                    rk1 rk1Var2 = (rk1) unsafe.getObjectVolatile(x11Var, j);
                    while (!x11Var.s()) {
                    }
                    Throwable l = x11Var.l();
                    int i = cwa.a;
                    throw l;
                }
                if (b7 == 1) {
                    jj1 jj1Var3 = (jj1) this.c;
                    j4f.b(obj);
                    jj1Var = jj1Var3;
                    ffcVar = ffcVar2;
                    obj2 = obj;
                    this.c = null;
                    this.b = (byte) 2;
                } else {
                    if (b7 == 2) {
                        j4f.b(obj);
                        ffcVar = ffcVar2;
                        ffcVar2 = ffcVar;
                        if (((AtomicInteger) ((rfd) c5dVar.e).a).decrementAndGet() == 0) {
                            return ffcVar2;
                        }
                        b3 = 1;
                        cxe.a(((rz2) c5dVar.b).c());
                        jj1 jj1Var22 = (jj1) c5dVar.c;
                        x11Var = (x11) c5dVar.d;
                        this.c = jj1Var22;
                        this.b = b3;
                        x11Var.getClass();
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = x11.c;
                        Unsafe unsafe2 = qx.a;
                        long j2 = x11.x;
                        rk1 rk1Var22 = (rk1) unsafe2.getObjectVolatile(x11Var, j2);
                        while (!x11Var.s()) {
                            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(x11Var);
                            long j3 = z11.b;
                            x11 x11Var3 = x11Var;
                            long j4 = andIncrement / j3;
                            int i2 = (int) (andIncrement % j3);
                            if (rk1Var22.d == j4) {
                                x11Var2 = x11Var3;
                            } else {
                                x11Var2 = x11Var3;
                                rk1 h = x11Var2.h(j4, rk1Var22);
                                if (h == null) {
                                    x11Var = x11Var2;
                                } else {
                                    rk1Var22 = h;
                                }
                            }
                            x11Var = x11Var2;
                            long j5 = j2;
                            rk1 rk1Var3 = rk1Var22;
                            Object C = x11Var.C(rk1Var3, i2, andIncrement, null);
                            hu5 hu5Var = z11.m;
                            if (C != hu5Var) {
                                jj1 jj1Var4 = jj1Var22;
                                hu5 hu5Var2 = z11.o;
                                if (C != hu5Var2) {
                                    ffcVar = ffcVar2;
                                    if (C == z11.n) {
                                        vb1 a2 = a2e.a(qwe.a(this));
                                        try {
                                            Object C2 = x11Var.C(rk1Var3, i2, andIncrement, a2);
                                            vb1Var = a2;
                                            if (C2 != hu5Var) {
                                                if (C2 != hu5Var2) {
                                                    rk1Var3.b();
                                                    vb1Var.A(C2, null);
                                                } else {
                                                    if (andIncrement < x11Var.o()) {
                                                        rk1Var3.b();
                                                    }
                                                    rk1 rk1Var4 = (rk1) qx.a.getObjectVolatile(x11Var, j5);
                                                    while (true) {
                                                        if (x11Var.s()) {
                                                            vb1Var.resumeWith(new qj9(x11Var.l()));
                                                        } else {
                                                            long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(x11Var);
                                                            long j6 = z11.b;
                                                            long j7 = andIncrement2 / j6;
                                                            int i3 = (int) (andIncrement2 % j6);
                                                            if (rk1Var4.d == j7) {
                                                                rk1Var = rk1Var4;
                                                            } else {
                                                                rk1 h2 = x11Var.h(j7, rk1Var4);
                                                                if (h2 != null) {
                                                                    rk1Var = h2;
                                                                } else {
                                                                    continue;
                                                                }
                                                            }
                                                            vb1 vb1Var2 = vb1Var;
                                                            Object C3 = x11Var.C(rk1Var, i3, andIncrement2, vb1Var2);
                                                            rk1 rk1Var5 = rk1Var;
                                                            vb1Var = vb1Var2;
                                                            if (C3 == z11.m) {
                                                                vb1Var.a(rk1Var5, i3);
                                                            } else if (C3 == z11.o) {
                                                                if (andIncrement2 < x11Var.o()) {
                                                                    rk1Var5.b();
                                                                }
                                                                rk1Var4 = rk1Var5;
                                                            } else {
                                                                if (C3 == z11.n) {
                                                                    throw new IllegalStateException("unexpected");
                                                                }
                                                                rk1Var5.b();
                                                                vb1Var.A(C3, null);
                                                            }
                                                        }
                                                    }
                                                }
                                                obj2 = vb1Var.q();
                                            } else {
                                                try {
                                                    vb1Var.a(rk1Var3, i2);
                                                    obj2 = vb1Var.q();
                                                } catch (Throwable th) {
                                                    th = th;
                                                    vb1Var.z();
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            vb1Var = a2;
                                        }
                                    } else {
                                        rk1Var3.b();
                                        obj2 = C;
                                    }
                                    if (obj2 != sz2Var) {
                                        jj1Var = jj1Var4;
                                        this.c = null;
                                        this.b = (byte) 2;
                                        break;
                                    }
                                    return sz2Var;
                                }
                                if (andIncrement < x11Var.o()) {
                                    rk1Var3.b();
                                }
                                jj1Var22 = jj1Var4;
                                rk1Var22 = rk1Var3;
                                j2 = j5;
                            } else {
                                jnb.g("unexpected");
                            }
                        }
                        Throwable l2 = x11Var.l();
                        int i4 = cwa.a;
                        throw l2;
                    }
                    jnb.g("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yl4(c5d c5dVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.a = (byte) 2;
        this.d = c5dVar;
    }
}
