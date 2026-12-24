// default package

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class xw7 extends dc6 implements c15 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xw7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override // c15
    public final Object invoke(Object obj) {
        Object tm1Var;
        wm1 wm1Var;
        nuc nucVar;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        nuc nucVar2 = nuc.a;
        x13 x13Var = null;
        switch (b) {
            case 0:
                if (q46.a((String) obj, ((File) serializable).getName())) {
                    x59 x59Var = (x59) obj2;
                    Object d = x59Var.d(nucVar2);
                    if (!(d instanceof um1)) {
                        break;
                    } else {
                        Object obj3 = ((vm1) yie.a(new nl1(x59Var, x13Var, (byte) 2))).a;
                        break;
                    }
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                ((qd3) serializable).invoke(th);
                a41 a41Var = (a41) ((omd) obj2).d;
                a41Var.c(th, false);
                do {
                    a41Var.getClass();
                    Unsafe unsafe = ez.a;
                    long longVolatile = unsafe.getLongVolatile(a41Var, a41.y);
                    long longVolatile2 = unsafe.getLongVolatile(a41Var, a41.I);
                    if (a41Var.r(longVolatile2, true)) {
                        tm1Var = new tm1(a41Var.k());
                    } else {
                        long j = longVolatile2 & 1152921504606846975L;
                        um1 um1Var = vm1.b;
                        if (longVolatile < j) {
                            Object obj4 = c41.k;
                            wm1 wm1Var2 = (wm1) unsafe.getObjectVolatile(a41Var, a41.x);
                            while (true) {
                                if (a41Var.s()) {
                                    tm1Var = new tm1(a41Var.k());
                                } else {
                                    long andIncrement = a41.c.getAndIncrement(a41Var);
                                    long j2 = c41.b;
                                    long j3 = andIncrement / j2;
                                    int i = (int) (andIncrement % j2);
                                    if (wm1Var2.d != j3) {
                                        wm1 h = a41Var.h(j3, wm1Var2);
                                        if (h != null) {
                                            wm1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        wm1Var = wm1Var2;
                                    }
                                    tm1Var = a41Var.C(wm1Var, i, andIncrement, obj4);
                                    wm1Var2 = wm1Var;
                                    if (tm1Var == c41.m) {
                                        zbd zbdVar = obj4 instanceof zbd ? (zbd) obj4 : null;
                                        if (zbdVar != null) {
                                            zbdVar.a(wm1Var2, i);
                                        }
                                        a41Var.F(andIncrement);
                                        wm1Var2.i();
                                    } else if (tm1Var == c41.o) {
                                        if (andIncrement < a41Var.o()) {
                                            wm1Var2.b();
                                        }
                                    } else if (tm1Var != c41.n) {
                                        wm1Var2.b();
                                    } else {
                                        w5c.h("unexpected");
                                        tm1Var = null;
                                    }
                                }
                            }
                        }
                        tm1Var = um1Var;
                    }
                    if (tm1Var instanceof um1) {
                        tm1Var = null;
                    }
                    if (tm1Var != null) {
                        ((vg7) tm1Var).b.P(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                        nucVar = nucVar2;
                    } else {
                        nucVar = null;
                    }
                } while (nucVar != null);
        }
        return nucVar2;
    }
}
