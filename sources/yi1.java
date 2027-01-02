// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yi1 extends sdb implements bt4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yi1(Object obj, Object obj2, iw2 iw2Var, byte b) {
        super(2, iw2Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                yi1 yi1Var = new yi1((an4) obj3, (aj1) obj2, iw2Var, (byte) 0);
                yi1Var.c = obj;
                return yi1Var;
            default:
                yi1 yi1Var2 = new yi1((w73) obj3, (bt4) obj2, iw2Var, (byte) 1);
                yi1Var2.c = obj;
                return yi1Var2;
        }
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        egf egfVar = egf.a;
        cx2 cx2Var = (cx2) obj;
        iw2 iw2Var = (iw2) obj2;
        switch (b) {
        }
        return ((yi1) create(cx2Var, iw2Var)).invokeSuspend(egfVar);
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        dx2 dx2Var = dx2.a;
        Object obj3 = this.d;
        iw2 iw2Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                egf egfVar = egf.a;
                if (!z) {
                    d8i.b(obj);
                    cx2 cx2Var = (cx2) this.c;
                    an4 an4Var = (an4) obj3;
                    aj1 aj1Var = (aj1) obj2;
                    uw2 uw2Var = aj1Var.a;
                    int i = aj1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    a21 a21Var = aj1Var.c;
                    bt4 zi1Var = new zi1(aj1Var, iw2Var, (byte) 0);
                    sq8 sq8Var = new sq8(oqh.b(cx2Var, uw2Var), zlh.a(i, a21Var, 4));
                    sq8Var.R(fx2.b, sq8Var, zi1Var);
                    this.b = true;
                    Object a = ixh.a(an4Var, sq8Var, true, this);
                    if (a != dx2Var) {
                        a = egfVar;
                    }
                    if (a == dx2Var) {
                        return dx2Var;
                    }
                } else {
                    if (!z) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d8i.b(obj);
                }
                return egfVar;
            default:
                w73 w73Var = (w73) obj3;
                boolean z2 = this.b;
                if (!z2) {
                    d8i.b(obj);
                    cx2 cx2Var2 = (cx2) this.c;
                    gp2 a2 = yoh.a();
                    k47 k47Var = new k47((bt4) obj2, a2, w73Var.h.r(), cx2Var2.c());
                    f8a f8aVar = w73Var.l;
                    Object d = ((c21) f8aVar.c).d(k47Var);
                    if (d instanceof dk1) {
                        Throwable th = ((dk1) d).a;
                        if (th == null) {
                            throw new gj2("Channel was closed normally");
                        }
                        throw th;
                    }
                    if (!(d instanceof ek1)) {
                        if (((AtomicInteger) ((mm9) f8aVar.d).b).getAndIncrement() == 0) {
                            v4h.b((cx2) f8aVar.a, new tj4(f8aVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        return h == dx2Var ? dx2Var : h;
                    }
                    fce.b("Check failed.");
                } else {
                    if (z2) {
                        d8i.b(obj);
                        return obj;
                    }
                    fce.b("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }
}
