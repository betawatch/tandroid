// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class zl4 extends ulb implements bv4 {
    public final /* synthetic */ byte a;
    public byte b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zl4(Object obj, Object obj2, xy2 xy2Var, byte b) {
        super(2, xy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new zl4((am4) this.c, (mga) obj2, xy2Var, (byte) 0);
            case 1:
                return new zl4((npa) this.c, (bfa) obj2, xy2Var, (byte) 1);
            default:
                return new zl4((d5d) obj2, xy2Var);
        }
    }

    @Override // bv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        sz2 sz2Var = (sz2) obj;
        xy2 xy2Var = (xy2) obj2;
        switch (b) {
        }
        return ((zl4) create(sz2Var, xy2Var)).invokeSuspend(gfcVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x01d9, code lost:
    
        if (r0.a(r6, r20) == r7) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:?, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0222, code lost:
    
        if (r5.e(r0, kpa.b, r20) == r7) goto L112;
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
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object b;
        gfc gfcVar;
        kj1 kj1Var;
        Object obj2;
        y11 y11Var;
        y11 y11Var2;
        wb1 wb1Var;
        sk1 sk1Var;
        byte b2 = this.a;
        Object obj3 = this.d;
        gfc gfcVar2 = gfc.a;
        tz2 tz2Var = tz2.a;
        byte b3 = 1;
        switch (b2) {
            case 0:
                am4 am4Var = (am4) this.c;
                oga ogaVar = am4Var.b;
                byte b4 = this.b;
                if (b4 == 0) {
                    j4f.b(obj);
                    hm4 hm4Var = hm4.a;
                    this.b = (byte) 1;
                    b = hm4Var.b(this);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j4f.b(obj);
                        Boolean b5 = ogaVar.a.b();
                        if ((b5 == null && (b5 = ogaVar.b.b()) == null) ? true : b5.booleanValue()) {
                            cl4 cl4Var = am4Var.a;
                            el4 el4Var = new el4((byte) 4);
                            cl4Var.a();
                            cl4Var.j.add(el4Var);
                        } else {
                            q0e.a(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                        }
                        return gfcVar2;
                    }
                    j4f.b(obj);
                    b = obj;
                }
                Collection values = ((Map) b).values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        if (((r03) it.next()).a.a()) {
                            this.b = (byte) 2;
                            break;
                        }
                    }
                }
                q0e.a(Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events."));
                return gfcVar2;
            case 1:
                bfa bfaVar = (bfa) obj3;
                npa npaVar = (npa) this.c;
                byte b6 = this.b;
                try {
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App foregrounded, failed to update data. Message: " + e.getMessage());
                    if (npaVar.d(bfaVar)) {
                        ffa a = npaVar.b.a(bfaVar.a);
                        npaVar.h = bfa.a(bfaVar, a, null, null, 4);
                        lfa lfaVar = npaVar.c;
                        j1e.b(hle.a(lfaVar.e), new jfa(lfaVar, a, null));
                        String str = a.a;
                        this.b = (byte) 2;
                        break;
                    }
                }
                if (b6 == 0) {
                    j4f.b(obj);
                    o93 o93Var = npaVar.e;
                    lpa lpaVar = new lpa(npaVar, null, (byte) 1);
                    this.b = (byte) 1;
                    break;
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            j4f.b(obj);
                            return gfcVar2;
                        }
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j4f.b(obj);
                }
                return gfcVar2;
            default:
                d5d d5dVar = (d5d) obj3;
                byte b7 = this.b;
                if (b7 == 0) {
                    j4f.b(obj);
                    if (((AtomicInteger) ((rfd) d5dVar.e).a).get() <= 0) {
                        knb.g("Check failed.");
                    }
                    cxe.a(((sz2) d5dVar.b).c());
                    kj1 kj1Var2 = (kj1) d5dVar.c;
                    y11Var = (y11) d5dVar.d;
                    this.c = kj1Var2;
                    this.b = b3;
                    y11Var.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater = y11.c;
                    Unsafe unsafe = rx.a;
                    long j = y11.x;
                    sk1 sk1Var2 = (sk1) unsafe.getObjectVolatile(y11Var, j);
                    while (!y11Var.s()) {
                    }
                    Throwable l = y11Var.l();
                    int i = dwa.a;
                    throw l;
                }
                if (b7 == 1) {
                    kj1 kj1Var3 = (kj1) this.c;
                    j4f.b(obj);
                    kj1Var = kj1Var3;
                    gfcVar = gfcVar2;
                    obj2 = obj;
                    this.c = null;
                    this.b = (byte) 2;
                } else {
                    if (b7 == 2) {
                        j4f.b(obj);
                        gfcVar = gfcVar2;
                        gfcVar2 = gfcVar;
                        if (((AtomicInteger) ((rfd) d5dVar.e).a).decrementAndGet() == 0) {
                            return gfcVar2;
                        }
                        b3 = 1;
                        cxe.a(((sz2) d5dVar.b).c());
                        kj1 kj1Var22 = (kj1) d5dVar.c;
                        y11Var = (y11) d5dVar.d;
                        this.c = kj1Var22;
                        this.b = b3;
                        y11Var.getClass();
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = y11.c;
                        Unsafe unsafe2 = rx.a;
                        long j2 = y11.x;
                        sk1 sk1Var22 = (sk1) unsafe2.getObjectVolatile(y11Var, j2);
                        while (!y11Var.s()) {
                            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(y11Var);
                            long j3 = a21.b;
                            y11 y11Var3 = y11Var;
                            long j4 = andIncrement / j3;
                            int i2 = (int) (andIncrement % j3);
                            if (sk1Var22.d == j4) {
                                y11Var2 = y11Var3;
                            } else {
                                y11Var2 = y11Var3;
                                sk1 h = y11Var2.h(j4, sk1Var22);
                                if (h == null) {
                                    y11Var = y11Var2;
                                } else {
                                    sk1Var22 = h;
                                }
                            }
                            y11Var = y11Var2;
                            long j5 = j2;
                            sk1 sk1Var3 = sk1Var22;
                            Object C = y11Var.C(sk1Var3, i2, andIncrement, null);
                            ju5 ju5Var = a21.m;
                            if (C != ju5Var) {
                                kj1 kj1Var4 = kj1Var22;
                                ju5 ju5Var2 = a21.o;
                                if (C != ju5Var2) {
                                    gfcVar = gfcVar2;
                                    if (C == a21.n) {
                                        wb1 a2 = a2e.a(qwe.a(this));
                                        try {
                                            Object C2 = y11Var.C(sk1Var3, i2, andIncrement, a2);
                                            wb1Var = a2;
                                            if (C2 != ju5Var) {
                                                if (C2 != ju5Var2) {
                                                    sk1Var3.b();
                                                    wb1Var.A(C2, null);
                                                } else {
                                                    if (andIncrement < y11Var.o()) {
                                                        sk1Var3.b();
                                                    }
                                                    sk1 sk1Var4 = (sk1) rx.a.getObjectVolatile(y11Var, j5);
                                                    while (true) {
                                                        if (y11Var.s()) {
                                                            wb1Var.resumeWith(new rj9(y11Var.l()));
                                                        } else {
                                                            long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(y11Var);
                                                            long j6 = a21.b;
                                                            long j7 = andIncrement2 / j6;
                                                            int i3 = (int) (andIncrement2 % j6);
                                                            if (sk1Var4.d == j7) {
                                                                sk1Var = sk1Var4;
                                                            } else {
                                                                sk1 h2 = y11Var.h(j7, sk1Var4);
                                                                if (h2 != null) {
                                                                    sk1Var = h2;
                                                                } else {
                                                                    continue;
                                                                }
                                                            }
                                                            wb1 wb1Var2 = wb1Var;
                                                            Object C3 = y11Var.C(sk1Var, i3, andIncrement2, wb1Var2);
                                                            sk1 sk1Var5 = sk1Var;
                                                            wb1Var = wb1Var2;
                                                            if (C3 == a21.m) {
                                                                wb1Var.a(sk1Var5, i3);
                                                            } else if (C3 == a21.o) {
                                                                if (andIncrement2 < y11Var.o()) {
                                                                    sk1Var5.b();
                                                                }
                                                                sk1Var4 = sk1Var5;
                                                            } else {
                                                                if (C3 == a21.n) {
                                                                    throw new IllegalStateException("unexpected");
                                                                }
                                                                sk1Var5.b();
                                                                wb1Var.A(C3, null);
                                                            }
                                                        }
                                                    }
                                                }
                                                obj2 = wb1Var.q();
                                            } else {
                                                try {
                                                    wb1Var.a(sk1Var3, i2);
                                                    obj2 = wb1Var.q();
                                                } catch (Throwable th) {
                                                    th = th;
                                                    wb1Var.z();
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            wb1Var = a2;
                                        }
                                    } else {
                                        sk1Var3.b();
                                        obj2 = C;
                                    }
                                    if (obj2 != tz2Var) {
                                        kj1Var = kj1Var4;
                                        this.c = null;
                                        this.b = (byte) 2;
                                        break;
                                    }
                                    return tz2Var;
                                }
                                if (andIncrement < y11Var.o()) {
                                    sk1Var3.b();
                                }
                                kj1Var22 = kj1Var4;
                                sk1Var22 = sk1Var3;
                                j2 = j5;
                            } else {
                                knb.g("unexpected");
                            }
                        }
                        Throwable l2 = y11Var.l();
                        int i4 = dwa.a;
                        throw l2;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zl4(d5d d5dVar, xy2 xy2Var) {
        super(2, xy2Var);
        this.a = (byte) 2;
        this.d = d5dVar;
    }
}
