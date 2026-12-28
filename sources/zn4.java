// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zn4 extends dob implements kx4 {
    public final /* synthetic */ byte a;
    public byte b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zn4(Object obj, Object obj2, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new zn4((ao4) this.c, (fja) obj2, uy2Var, (byte) 0);
            case 1:
                return new zn4((mra) this.c, (uha) obj2, uy2Var, (byte) 1);
            default:
                return new zn4((fha) obj2, uy2Var);
        }
    }

    @Override // kx4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        pz2 pz2Var = (pz2) obj;
        uy2 uy2Var = (uy2) obj2;
        switch (b) {
        }
        return ((zn4) create(pz2Var, uy2Var)).invokeSuspend(j4fVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x01d5, code lost:
    
        if (r0.a(r5, r20) == r6) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:?, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x021f, code lost:
    
        if (r4.e(r0, jra.b, r20) == r6) goto L107;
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
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object b;
        j4f j4fVar;
        wj1 wj1Var;
        Object obj2;
        s21 s21Var;
        s21 s21Var2;
        fl1 fl1Var;
        byte b2 = this.a;
        Object obj3 = this.d;
        j4f j4fVar2 = j4f.a;
        qz2 qz2Var = qz2.a;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ao4 ao4Var = (ao4) this.c;
                hja hjaVar = ao4Var.b;
                byte b4 = this.b;
                if (b4 == 0) {
                    gwh.b(obj);
                    go4 go4Var = go4.a;
                    this.b = (byte) 1;
                    b = go4Var.b(this);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            vce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        gwh.b(obj);
                        Boolean b5 = hjaVar.a.b();
                        if ((b5 == null && (b5 = hjaVar.b.b()) == null) ? true : b5.booleanValue()) {
                            dn4 dn4Var = ao4Var.a;
                            fn4 fn4Var = new fn4((byte) 9);
                            dn4Var.a();
                            dn4Var.j.add(fn4Var);
                        } else {
                            psg.a(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                        }
                        return j4fVar2;
                    }
                    gwh.b(obj);
                    b = obj;
                }
                Collection values = ((Map) b).values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        if (((o03) it.next()).a.a()) {
                            this.b = (byte) 2;
                            break;
                        }
                    }
                }
                psg.a(Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events."));
                return j4fVar2;
            case 1:
                uha uhaVar = (uha) obj3;
                mra mraVar = (mra) this.c;
                byte b6 = this.b;
                try {
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App foregrounded, failed to update data. Message: " + e.getMessage());
                    if (mraVar.d(uhaVar)) {
                        yha a = mraVar.b.a(uhaVar.a);
                        mraVar.h = uha.a(uhaVar, a, null, null, 4);
                        eia eiaVar = mraVar.c;
                        atg.b(bfh.a(eiaVar.e), new cia(eiaVar, a, null));
                        String str = a.a;
                        this.b = (byte) 2;
                        break;
                    }
                }
                if (b6 == 0) {
                    gwh.b(obj);
                    o93 o93Var = mraVar.e;
                    kra kraVar = new kra(mraVar, null, (byte) 1);
                    this.b = (byte) 1;
                    break;
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            gwh.b(obj);
                            return j4fVar2;
                        }
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gwh.b(obj);
                }
                return j4fVar2;
            default:
                fha fhaVar = (fha) obj3;
                byte b7 = this.b;
                if (b7 == 0) {
                    gwh.b(obj);
                    if (((AtomicInteger) ((yu9) fhaVar.e).b).get() <= 0) {
                        vce.b("Check failed.");
                    }
                    tph.a(((pz2) fhaVar.b).c());
                    wj1 wj1Var2 = (wj1) fhaVar.c;
                    s21Var = (s21) fhaVar.d;
                    this.c = wj1Var2;
                    this.b = b3;
                    s21Var.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater = s21.c;
                    Unsafe unsafe = ny.a;
                    long j = s21.x;
                    fl1 fl1Var2 = (fl1) unsafe.getObjectVolatile(s21Var, j);
                    while (!s21Var.s()) {
                    }
                    Throwable l = s21Var.l();
                    int i = nya.a;
                    throw l;
                }
                if (b7 == 1) {
                    wj1 wj1Var3 = (wj1) this.c;
                    gwh.b(obj);
                    wj1Var = wj1Var3;
                    j4fVar = j4fVar2;
                    obj2 = obj;
                    this.c = null;
                    this.b = (byte) 2;
                } else {
                    if (b7 == 2) {
                        gwh.b(obj);
                        j4fVar = j4fVar2;
                        j4fVar2 = j4fVar;
                        if (((AtomicInteger) ((yu9) fhaVar.e).b).decrementAndGet() == 0) {
                            return j4fVar2;
                        }
                        b3 = 1;
                        tph.a(((pz2) fhaVar.b).c());
                        wj1 wj1Var22 = (wj1) fhaVar.c;
                        s21Var = (s21) fhaVar.d;
                        this.c = wj1Var22;
                        this.b = b3;
                        s21Var.getClass();
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = s21.c;
                        Unsafe unsafe2 = ny.a;
                        long j2 = s21.x;
                        fl1 fl1Var22 = (fl1) unsafe2.getObjectVolatile(s21Var, j2);
                        while (!s21Var.s()) {
                            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(s21Var);
                            long j3 = u21.b;
                            s21 s21Var3 = s21Var;
                            long j4 = andIncrement / j3;
                            int i2 = (int) (andIncrement % j3);
                            if (fl1Var22.d == j4) {
                                s21Var2 = s21Var3;
                            } else {
                                s21Var2 = s21Var3;
                                fl1 h = s21Var2.h(j4, fl1Var22);
                                if (h == null) {
                                    s21Var = s21Var2;
                                } else {
                                    fl1Var22 = h;
                                }
                            }
                            long j5 = j2;
                            fl1 fl1Var3 = fl1Var22;
                            s21Var = s21Var2;
                            Object C = s21Var.C(fl1Var3, i2, andIncrement, null);
                            lv2 lv2Var = u21.m;
                            if (C != lv2Var) {
                                wj1 wj1Var4 = wj1Var22;
                                lv2 lv2Var2 = u21.o;
                                if (C != lv2Var2) {
                                    j4fVar = j4fVar2;
                                    if (C == u21.n) {
                                        lc1 a2 = ztg.a(dph.a(this));
                                        try {
                                            Object C2 = s21Var.C(fl1Var3, i2, andIncrement, a2);
                                            if (C2 == lv2Var) {
                                                a2.a(fl1Var3, i2);
                                            } else if (C2 != lv2Var2) {
                                                fl1Var3.b();
                                                a2.A(C2, null);
                                            } else {
                                                if (andIncrement < s21Var.o()) {
                                                    fl1Var3.b();
                                                }
                                                fl1 fl1Var4 = (fl1) ny.a.getObjectVolatile(s21Var, j5);
                                                while (true) {
                                                    if (s21Var.s()) {
                                                        a2.resumeWith(new im9(s21Var.l()));
                                                    } else {
                                                        long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(s21Var);
                                                        long j6 = u21.b;
                                                        long j7 = andIncrement2 / j6;
                                                        int i3 = (int) (andIncrement2 % j6);
                                                        if (fl1Var4.d == j7) {
                                                            fl1Var = fl1Var4;
                                                        } else {
                                                            fl1 h2 = s21Var.h(j7, fl1Var4);
                                                            if (h2 != null) {
                                                                fl1Var = h2;
                                                            } else {
                                                                continue;
                                                            }
                                                        }
                                                        Object C3 = s21Var.C(fl1Var, i3, andIncrement2, a2);
                                                        fl1 fl1Var5 = fl1Var;
                                                        if (C3 == u21.m) {
                                                            a2.a(fl1Var5, i3);
                                                        } else if (C3 == u21.o) {
                                                            if (andIncrement2 < s21Var.o()) {
                                                                fl1Var5.b();
                                                            }
                                                            fl1Var4 = fl1Var5;
                                                        } else {
                                                            if (C3 == u21.n) {
                                                                throw new IllegalStateException("unexpected");
                                                            }
                                                            fl1Var5.b();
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
                                        fl1Var3.b();
                                        obj2 = C;
                                    }
                                    if (obj2 != qz2Var) {
                                        wj1Var = wj1Var4;
                                        this.c = null;
                                        this.b = (byte) 2;
                                        break;
                                    }
                                    return qz2Var;
                                }
                                if (andIncrement < s21Var.o()) {
                                    fl1Var3.b();
                                }
                                wj1Var22 = wj1Var4;
                                fl1Var22 = fl1Var3;
                                j2 = j5;
                            } else {
                                vce.b("unexpected");
                            }
                        }
                        Throwable l2 = s21Var.l();
                        int i4 = nya.a;
                        throw l2;
                    }
                    vce.b("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn4(fha fhaVar, uy2 uy2Var) {
        super(2, uy2Var);
        this.a = (byte) 2;
        this.d = fhaVar;
    }
}
