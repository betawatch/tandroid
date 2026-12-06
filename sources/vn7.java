// default package

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vn7 extends m36 implements av4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vn7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override // av4
    public final Object invoke(Object obj) {
        Object uk1Var;
        xk1 xk1Var;
        chc chcVar;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        chc chcVar2 = chc.a;
        bz2 bz2Var = null;
        switch (b) {
            case 0:
                if (dw5.a((String) obj, ((File) serializable).getName())) {
                    ov8 ov8Var = (ov8) obj2;
                    Object d = ov8Var.d(chcVar2);
                    if (!(d instanceof vk1)) {
                        break;
                    } else {
                        Object obj3 = ((wk1) z2e.a(new pj1(ov8Var, bz2Var, (byte) 2))).a;
                        break;
                    }
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                ((pa3) serializable).invoke(th);
                d21 d21Var = (d21) ((z6d) obj2).d;
                d21Var.c(th, false);
                do {
                    d21Var.getClass();
                    Unsafe unsafe = wx.a;
                    long longVolatile = unsafe.getLongVolatile(d21Var, d21.y);
                    long longVolatile2 = unsafe.getLongVolatile(d21Var, d21.F);
                    if (d21Var.r(longVolatile2, true)) {
                        uk1Var = new uk1(d21Var.k());
                    } else {
                        long j = longVolatile2 & 1152921504606846975L;
                        vk1 vk1Var = wk1.b;
                        if (longVolatile < j) {
                            Object obj4 = f21.k;
                            xk1 xk1Var2 = (xk1) unsafe.getObjectVolatile(d21Var, d21.x);
                            while (true) {
                                if (d21Var.s()) {
                                    uk1Var = new uk1(d21Var.k());
                                } else {
                                    long andIncrement = d21.c.getAndIncrement(d21Var);
                                    long j2 = f21.b;
                                    long j3 = andIncrement / j2;
                                    int i = (int) (andIncrement % j2);
                                    if (xk1Var2.d != j3) {
                                        xk1 h = d21Var.h(j3, xk1Var2);
                                        if (h != null) {
                                            xk1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        xk1Var = xk1Var2;
                                    }
                                    uk1Var = d21Var.C(xk1Var, i, andIncrement, obj4);
                                    xk1Var2 = xk1Var;
                                    if (uk1Var == f21.m) {
                                        nwc nwcVar = obj4 instanceof nwc ? (nwc) obj4 : null;
                                        if (nwcVar != null) {
                                            nwcVar.a(xk1Var2, i);
                                        }
                                        d21Var.F(andIncrement);
                                        xk1Var2.i();
                                    } else if (uk1Var == f21.o) {
                                        if (andIncrement < d21Var.o()) {
                                            xk1Var2.b();
                                        }
                                    } else if (uk1Var != f21.n) {
                                        xk1Var2.b();
                                    } else {
                                        fpb.c("unexpected");
                                        uk1Var = null;
                                    }
                                }
                            }
                        }
                        uk1Var = vk1Var;
                    }
                    if (uk1Var instanceof vk1) {
                        uk1Var = null;
                    }
                    if (uk1Var != null) {
                        ((z77) uk1Var).b.P(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                        chcVar = chcVar2;
                    } else {
                        chcVar = null;
                    }
                } while (chcVar != null);
        }
        return chcVar2;
    }
}
