// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class zm4 extends lsb implements ow4 {
    public final /* synthetic */ byte a;
    public byte b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zm4(Object obj, Object obj2, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new zm4((an4) this.c, (fma) obj2, nz2Var, (byte) 0);
            case 1:
                return new zm4((cva) this.c, (ska) obj2, nz2Var, (byte) 1);
            default:
                return new zm4((yja) obj2, nz2Var);
        }
    }

    @Override // ow4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        i03 i03Var = (i03) obj;
        nz2 nz2Var = (nz2) obj2;
        switch (b) {
        }
        return ((zm4) create(i03Var, nz2Var)).invokeSuspend(emcVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x01d5, code lost:
    
        if (r0.a(r5, r20) == r6) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:?, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x021f, code lost:
    
        if (r4.e(r0, zua.b, r20) == r6) goto L107;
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
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object b;
        emc emcVar;
        rj1 rj1Var;
        Object obj2;
        f21 f21Var;
        f21 f21Var2;
        zk1 zk1Var;
        byte b2 = this.a;
        Object obj3 = this.d;
        emc emcVar2 = emc.a;
        j03 j03Var = j03.a;
        byte b3 = 1;
        switch (b2) {
            case 0:
                an4 an4Var = (an4) this.c;
                hma hmaVar = an4Var.b;
                byte b4 = this.b;
                if (b4 == 0) {
                    icf.b(obj);
                    in4 in4Var = in4.a;
                    this.b = (byte) 1;
                    b = in4Var.b(this);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            cub.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        icf.b(obj);
                        Boolean b5 = hmaVar.a.b();
                        if ((b5 == null && (b5 = hmaVar.b.b()) == null) ? true : b5.booleanValue()) {
                            dm4 dm4Var = an4Var.a;
                            nm4 nm4Var = new nm4((byte) 3);
                            dm4Var.a();
                            dm4Var.j.add(nm4Var);
                        } else {
                            c8e.a(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                        }
                        return emcVar2;
                    }
                    icf.b(obj);
                    b = obj;
                }
                Collection values = ((Map) b).values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        if (((h13) it.next()).a.a()) {
                            this.b = (byte) 2;
                            break;
                        }
                    }
                }
                c8e.a(Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events."));
                return emcVar2;
            case 1:
                ska skaVar = (ska) obj3;
                cva cvaVar = (cva) this.c;
                byte b6 = this.b;
                try {
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App foregrounded, failed to update data. Message: " + e.getMessage());
                    if (cvaVar.d(skaVar)) {
                        wka a = cvaVar.b.a(skaVar.a);
                        cvaVar.h = ska.a(skaVar, a, null, null, 4);
                        cla claVar = cvaVar.c;
                        y8e.b(use.a(claVar.e), new ala(claVar, a, null));
                        String str = a.a;
                        this.b = (byte) 2;
                        break;
                    }
                }
                if (b6 == 0) {
                    icf.b(obj);
                    ea3 ea3Var = cvaVar.e;
                    ava avaVar = new ava(cvaVar, null, (byte) 1);
                    this.b = (byte) 1;
                    break;
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            icf.b(obj);
                            return emcVar2;
                        }
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    icf.b(obj);
                }
                return emcVar2;
            default:
                yja yjaVar = (yja) obj3;
                byte b7 = this.b;
                if (b7 == 0) {
                    icf.b(obj);
                    if (((AtomicInteger) ((mnd) yjaVar.e).b).get() <= 0) {
                        cub.b("Check failed.");
                    }
                    x4f.a(((i03) yjaVar.b).c());
                    rj1 rj1Var2 = (rj1) yjaVar.c;
                    f21Var = (f21) yjaVar.d;
                    this.c = rj1Var2;
                    this.b = b3;
                    f21Var.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater = f21.c;
                    Unsafe unsafe = cy.a;
                    long j = f21.x;
                    zk1 zk1Var2 = (zk1) unsafe.getObjectVolatile(f21Var, j);
                    while (!f21Var.s()) {
                    }
                    Throwable l = f21Var.l();
                    int i = b2b.a;
                    throw l;
                }
                if (b7 == 1) {
                    rj1 rj1Var3 = (rj1) this.c;
                    icf.b(obj);
                    rj1Var = rj1Var3;
                    emcVar = emcVar2;
                    obj2 = obj;
                    this.c = null;
                    this.b = (byte) 2;
                } else {
                    if (b7 == 2) {
                        icf.b(obj);
                        emcVar = emcVar2;
                        emcVar2 = emcVar;
                        if (((AtomicInteger) ((mnd) yjaVar.e).b).decrementAndGet() == 0) {
                            return emcVar2;
                        }
                        b3 = 1;
                        x4f.a(((i03) yjaVar.b).c());
                        rj1 rj1Var22 = (rj1) yjaVar.c;
                        f21Var = (f21) yjaVar.d;
                        this.c = rj1Var22;
                        this.b = b3;
                        f21Var.getClass();
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f21.c;
                        Unsafe unsafe2 = cy.a;
                        long j2 = f21.x;
                        zk1 zk1Var22 = (zk1) unsafe2.getObjectVolatile(f21Var, j2);
                        while (!f21Var.s()) {
                            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(f21Var);
                            long j3 = h21.b;
                            f21 f21Var3 = f21Var;
                            long j4 = andIncrement / j3;
                            int i2 = (int) (andIncrement % j3);
                            if (zk1Var22.d == j4) {
                                f21Var2 = f21Var3;
                            } else {
                                f21Var2 = f21Var3;
                                zk1 h = f21Var2.h(j4, zk1Var22);
                                if (h == null) {
                                    f21Var = f21Var2;
                                } else {
                                    zk1Var22 = h;
                                }
                            }
                            long j5 = j2;
                            zk1 zk1Var3 = zk1Var22;
                            f21Var = f21Var2;
                            Object C = f21Var.C(zk1Var3, i2, andIncrement, null);
                            kf3 kf3Var = h21.m;
                            if (C != kf3Var) {
                                rj1 rj1Var4 = rj1Var22;
                                kf3 kf3Var2 = h21.o;
                                if (C != kf3Var2) {
                                    emcVar = emcVar2;
                                    if (C == h21.n) {
                                        gc1 a2 = o9e.a(l4f.a(this));
                                        try {
                                            Object C2 = f21Var.C(zk1Var3, i2, andIncrement, a2);
                                            if (C2 == kf3Var) {
                                                a2.a(zk1Var3, i2);
                                            } else if (C2 != kf3Var2) {
                                                zk1Var3.b();
                                                a2.A(C2, null);
                                            } else {
                                                if (andIncrement < f21Var.o()) {
                                                    zk1Var3.b();
                                                }
                                                zk1 zk1Var4 = (zk1) cy.a.getObjectVolatile(f21Var, j5);
                                                while (true) {
                                                    if (f21Var.s()) {
                                                        a2.resumeWith(new ap9(f21Var.l()));
                                                    } else {
                                                        long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(f21Var);
                                                        long j6 = h21.b;
                                                        long j7 = andIncrement2 / j6;
                                                        int i3 = (int) (andIncrement2 % j6);
                                                        if (zk1Var4.d == j7) {
                                                            zk1Var = zk1Var4;
                                                        } else {
                                                            zk1 h2 = f21Var.h(j7, zk1Var4);
                                                            if (h2 != null) {
                                                                zk1Var = h2;
                                                            } else {
                                                                continue;
                                                            }
                                                        }
                                                        Object C3 = f21Var.C(zk1Var, i3, andIncrement2, a2);
                                                        zk1 zk1Var5 = zk1Var;
                                                        if (C3 == h21.m) {
                                                            a2.a(zk1Var5, i3);
                                                        } else if (C3 == h21.o) {
                                                            if (andIncrement2 < f21Var.o()) {
                                                                zk1Var5.b();
                                                            }
                                                            zk1Var4 = zk1Var5;
                                                        } else {
                                                            if (C3 == h21.n) {
                                                                throw new IllegalStateException("unexpected");
                                                            }
                                                            zk1Var5.b();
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
                                        zk1Var3.b();
                                        obj2 = C;
                                    }
                                    if (obj2 != j03Var) {
                                        rj1Var = rj1Var4;
                                        this.c = null;
                                        this.b = (byte) 2;
                                        break;
                                    }
                                    return j03Var;
                                }
                                if (andIncrement < f21Var.o()) {
                                    zk1Var3.b();
                                }
                                rj1Var22 = rj1Var4;
                                zk1Var22 = zk1Var3;
                                j2 = j5;
                            } else {
                                cub.b("unexpected");
                            }
                        }
                        Throwable l2 = f21Var.l();
                        int i4 = b2b.a;
                        throw l2;
                    }
                    cub.b("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm4(yja yjaVar, nz2 nz2Var) {
        super(2, nz2Var);
        this.a = (byte) 2;
        this.d = yjaVar;
    }
}
