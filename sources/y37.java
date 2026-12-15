// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class y37 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ a47 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y37(a47 a47Var, Looper looper) {
        super(looper);
        this.c = a47Var;
        this.a = true;
        this.b = true;
    }

    public final void a(boolean z, boolean z2) {
        boolean z3 = false;
        this.a = this.a && z;
        if (this.b && z2) {
            z3 = true;
        }
        this.b = z3;
        if (hasMessages(1)) {
            return;
        }
        sendEmptyMessage(1);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        a47 a47Var;
        boolean z;
        wu5 wu5Var;
        pt ptVar;
        int i;
        x27 x27Var;
        ecc eccVar;
        boolean z2;
        int i2;
        a47 a47Var2 = this.c;
        t57 t57Var = a47Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            oad.d(message.what, "Invalid message what=");
            return;
        }
        bp8 bp8Var = a47Var2.s;
        a47Var2.t();
        a2c T0 = a47Var2.t.T0();
        a47Var2.t();
        bp8 c = bp8Var.c(T0, a47Var2.t.R0(), a47Var2.s.k);
        a47Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        bp8 b0 = t57Var.b0(c);
        s37 s37Var = t57Var.b;
        bp8 a0 = t57Var.a0(b0);
        ecc eccVar2 = a0.F;
        a2c a2cVar = a0.j;
        wu5 L = s37Var.L();
        pt ptVar2 = (pt) s37Var.c;
        int i3 = 0;
        while (i3 < L.size()) {
            x27 x27Var2 = (x27) L.get(i3);
            try {
                if (s37Var.X(x27Var2)) {
                    s37Var.y0();
                    kv2 kv2Var = (kv2) ptVar2.get(x27Var2);
                    kv2Var.getClass();
                    a2c a2cVar2 = kv2Var.h;
                    s37Var.y0();
                    kv2 kv2Var2 = (kv2) ptVar2.get(x27Var2);
                    kv2Var2.getClass();
                    ecc eccVar3 = kv2Var2.i;
                    boolean z6 = (z4 && a2cVar.equals(a2cVar2)) ? z3 : false;
                    if (z5 && eccVar2.equals(eccVar3)) {
                        eccVar = eccVar3;
                        z2 = z3;
                    } else {
                        eccVar = eccVar3;
                        z2 = false;
                    }
                    e01 Q = s37Var.Q(x27Var2);
                    if (Q == null) {
                        if (!a47Var2.g(x27Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = Q.d();
                    }
                    s37Var.y0();
                    s37Var.y0();
                    s37Var.y0();
                    kv2 kv2Var3 = (kv2) ptVar2.get(x27Var2);
                    qo8 qo8Var = kv2Var3 != null ? kv2Var3.e : null;
                    a47Var2.t();
                    qo8 a = m4f.a(qo8Var, a47Var2.t.q());
                    wu5Var = L;
                    try {
                        w27 w27Var = x27Var2.e;
                        w27Var.getClass();
                        z = z4;
                        x27Var = x27Var2;
                        boolean z7 = z6;
                        a47Var = a47Var2;
                        ptVar = ptVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            w27Var.h(i4, a0, a, z7, z2);
                            a2c a2cVar3 = z7 ? a2cVar2 : a2cVar;
                            ecc eccVar4 = z2 ? eccVar : eccVar2;
                            s37Var.y0();
                            kv2 kv2Var4 = (kv2) ptVar.get(x27Var);
                            if (kv2Var4 != null) {
                                kv2Var4.h = a2cVar3;
                                kv2Var4.i = eccVar4;
                            }
                        } catch (DeadObjectException unused) {
                            t57Var.b.g0(x27Var);
                            i3 = i + 1;
                            z4 = z;
                            ptVar2 = ptVar;
                            L = wu5Var;
                            a47Var2 = a47Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            zpd.g("MediaSessionImpl", "Exception in " + x27Var, e);
                            i3 = i + 1;
                            z4 = z;
                            ptVar2 = ptVar;
                            L = wu5Var;
                            a47Var2 = a47Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        a47Var = a47Var2;
                        z = z4;
                        ptVar = ptVar2;
                        i = i3;
                        x27Var = x27Var2;
                        t57Var.b.g0(x27Var);
                        i3 = i + 1;
                        z4 = z;
                        ptVar2 = ptVar;
                        L = wu5Var;
                        a47Var2 = a47Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        a47Var = a47Var2;
                        z = z4;
                        ptVar = ptVar2;
                        i = i3;
                        x27Var = x27Var2;
                        zpd.g("MediaSessionImpl", "Exception in " + x27Var, e);
                        i3 = i + 1;
                        z4 = z;
                        ptVar2 = ptVar;
                        L = wu5Var;
                        a47Var2 = a47Var;
                        z3 = true;
                    }
                } else {
                    a47Var = a47Var2;
                    z = z4;
                    wu5Var = L;
                    ptVar = ptVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                a47Var = a47Var2;
                z = z4;
                wu5Var = L;
            } catch (RemoteException e3) {
                e = e3;
                a47Var = a47Var2;
                z = z4;
                wu5Var = L;
            }
            i3 = i + 1;
            z4 = z;
            ptVar2 = ptVar;
            L = wu5Var;
            a47Var2 = a47Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
