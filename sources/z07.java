// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class z07 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ b17 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z07(b17 b17Var, Looper looper) {
        super(looper);
        this.c = b17Var;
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
        b17 b17Var;
        boolean z;
        or5 or5Var;
        os osVar;
        int i;
        a07 a07Var;
        k7c k7cVar;
        boolean z2;
        int i2;
        b17 b17Var2 = this.c;
        v27 v27Var = b17Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            u5d.g(message.what, "Invalid message what=");
            return;
        }
        al8 al8Var = b17Var2.s;
        b17Var2.t();
        exb T0 = b17Var2.t.T0();
        b17Var2.t();
        al8 c = al8Var.c(T0, b17Var2.t.R0(), b17Var2.s.k);
        b17Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        al8 b0 = v27Var.b0(c);
        u07 u07Var = v27Var.b;
        al8 a0 = v27Var.a0(b0);
        k7c k7cVar2 = a0.F;
        exb exbVar = a0.j;
        or5 N = u07Var.N();
        os osVar2 = (os) u07Var.c;
        int i3 = 0;
        while (i3 < N.size()) {
            a07 a07Var2 = (a07) N.get(i3);
            try {
                if (u07Var.Y(a07Var2)) {
                    u07Var.F0();
                    xt2 xt2Var = (xt2) osVar2.get(a07Var2);
                    xt2Var.getClass();
                    exb exbVar2 = xt2Var.h;
                    u07Var.F0();
                    xt2 xt2Var2 = (xt2) osVar2.get(a07Var2);
                    xt2Var2.getClass();
                    k7c k7cVar3 = xt2Var2.i;
                    boolean z6 = (z4 && exbVar.equals(exbVar2)) ? z3 : false;
                    if (z5 && k7cVar2.equals(k7cVar3)) {
                        k7cVar = k7cVar3;
                        z2 = z3;
                    } else {
                        k7cVar = k7cVar3;
                        z2 = false;
                    }
                    hz0 S = u07Var.S(a07Var2);
                    if (S == null) {
                        if (!b17Var2.g(a07Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = S.d();
                    }
                    u07Var.F0();
                    u07Var.F0();
                    u07Var.F0();
                    xt2 xt2Var3 = (xt2) osVar2.get(a07Var2);
                    pk8 pk8Var = xt2Var3 != null ? xt2Var3.e : null;
                    b17Var2.t();
                    pk8 a = mze.a(pk8Var, b17Var2.t.q());
                    or5Var = N;
                    try {
                        zz6 zz6Var = a07Var2.e;
                        zz6Var.getClass();
                        z = z4;
                        a07Var = a07Var2;
                        boolean z7 = z6;
                        b17Var = b17Var2;
                        osVar = osVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            zz6Var.h(i4, a0, a, z7, z2);
                            exb exbVar3 = z7 ? exbVar2 : exbVar;
                            k7c k7cVar4 = z2 ? k7cVar : k7cVar2;
                            u07Var.F0();
                            xt2 xt2Var4 = (xt2) osVar.get(a07Var);
                            if (xt2Var4 != null) {
                                xt2Var4.h = exbVar3;
                                xt2Var4.i = k7cVar4;
                            }
                        } catch (DeadObjectException unused) {
                            v27Var.b.j0(a07Var);
                            i3 = i + 1;
                            z4 = z;
                            osVar2 = osVar;
                            N = or5Var;
                            b17Var2 = b17Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            bld.g("MediaSessionImpl", "Exception in " + a07Var, e);
                            i3 = i + 1;
                            z4 = z;
                            osVar2 = osVar;
                            N = or5Var;
                            b17Var2 = b17Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        b17Var = b17Var2;
                        z = z4;
                        osVar = osVar2;
                        i = i3;
                        a07Var = a07Var2;
                        v27Var.b.j0(a07Var);
                        i3 = i + 1;
                        z4 = z;
                        osVar2 = osVar;
                        N = or5Var;
                        b17Var2 = b17Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        b17Var = b17Var2;
                        z = z4;
                        osVar = osVar2;
                        i = i3;
                        a07Var = a07Var2;
                        bld.g("MediaSessionImpl", "Exception in " + a07Var, e);
                        i3 = i + 1;
                        z4 = z;
                        osVar2 = osVar;
                        N = or5Var;
                        b17Var2 = b17Var;
                        z3 = true;
                    }
                } else {
                    b17Var = b17Var2;
                    z = z4;
                    or5Var = N;
                    osVar = osVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                b17Var = b17Var2;
                z = z4;
                or5Var = N;
            } catch (RemoteException e3) {
                e = e3;
                b17Var = b17Var2;
                z = z4;
                or5Var = N;
            }
            i3 = i + 1;
            z4 = z;
            osVar2 = osVar;
            N = or5Var;
            b17Var2 = b17Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
