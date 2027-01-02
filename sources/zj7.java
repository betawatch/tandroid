// default package

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zj7 extends k06 implements ns4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zj7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override // ns4
    public final Object invoke(Object obj) {
        Object dk1Var;
        gk1 gk1Var;
        egf egfVar;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        egf egfVar2 = egf.a;
        iw2 iw2Var = null;
        switch (b) {
            case 0:
                if (mt5.a((String) obj, ((File) serializable).getName())) {
                    sq8 sq8Var = (sq8) obj2;
                    Object d = sq8Var.d(egfVar2);
                    if (!(d instanceof ek1)) {
                        break;
                    } else {
                        Object obj3 = ((fk1) p4h.a(new zi1(sq8Var, iw2Var, (byte) 2))).a;
                        break;
                    }
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                ((t73) serializable).invoke(th);
                c21 c21Var = (c21) ((f8a) obj2).c;
                c21Var.c(th, false);
                do {
                    c21Var.getClass();
                    Unsafe unsafe = iy.a;
                    long longVolatile = unsafe.getLongVolatile(c21Var, c21.y);
                    long longVolatile2 = unsafe.getLongVolatile(c21Var, c21.I);
                    if (c21Var.r(longVolatile2, true)) {
                        dk1Var = new dk1(c21Var.k());
                    } else {
                        long j = longVolatile2 & 1152921504606846975L;
                        ek1 ek1Var = fk1.b;
                        if (longVolatile < j) {
                            Object obj4 = e21.k;
                            gk1 gk1Var2 = (gk1) unsafe.getObjectVolatile(c21Var, c21.x);
                            while (true) {
                                if (c21Var.s()) {
                                    dk1Var = new dk1(c21Var.k());
                                } else {
                                    long andIncrement = c21.c.getAndIncrement(c21Var);
                                    long j2 = e21.b;
                                    long j3 = andIncrement / j2;
                                    int i = (int) (andIncrement % j2);
                                    if (gk1Var2.d != j3) {
                                        gk1 h = c21Var.h(j3, gk1Var2);
                                        if (h != null) {
                                            gk1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        gk1Var = gk1Var2;
                                    }
                                    dk1Var = c21Var.C(gk1Var, i, andIncrement, obj4);
                                    gk1Var2 = gk1Var;
                                    if (dk1Var == e21.m) {
                                        oxf oxfVar = obj4 instanceof oxf ? (oxf) obj4 : null;
                                        if (oxfVar != null) {
                                            oxfVar.a(gk1Var2, i);
                                        }
                                        c21Var.F(andIncrement);
                                        gk1Var2.i();
                                    } else if (dk1Var == e21.o) {
                                        if (andIncrement < c21Var.o()) {
                                            gk1Var2.b();
                                        }
                                    } else if (dk1Var != e21.n) {
                                        gk1Var2.b();
                                    } else {
                                        fce.b("unexpected");
                                        dk1Var = null;
                                    }
                                }
                            }
                        }
                        dk1Var = ek1Var;
                    }
                    if (dk1Var instanceof ek1) {
                        dk1Var = null;
                    }
                    if (dk1Var != null) {
                        ((k47) dk1Var).b.P(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                        egfVar = egfVar2;
                    } else {
                        egfVar = null;
                    }
                } while (egfVar != null);
        }
        return egfVar2;
    }
}
