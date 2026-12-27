// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ya7 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ ab7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya7(ab7 ab7Var, Looper looper) {
        super(looper);
        this.c = ab7Var;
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
        ab7 ab7Var;
        boolean z;
        t06 t06Var;
        pu puVar;
        int i;
        z97 z97Var;
        g6e g6eVar;
        boolean z2;
        int i2;
        ab7 ab7Var2 = this.c;
        uc7 uc7Var = ab7Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            yaf.f(message.what, "Invalid message what=");
            return;
        }
        gx8 gx8Var = ab7Var2.s;
        ab7Var2.t();
        awd T0 = ab7Var2.t.T0();
        ab7Var2.t();
        gx8 c = gx8Var.c(T0, ab7Var2.t.R0(), ab7Var2.s.k);
        ab7Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        gx8 b0 = uc7Var.b0(c);
        ta7 ta7Var = uc7Var.b;
        gx8 a0 = uc7Var.a0(b0);
        g6e g6eVar2 = a0.F;
        awd awdVar = a0.j;
        t06 K = ta7Var.K();
        pu puVar2 = (pu) ta7Var.c;
        int i3 = 0;
        while (i3 < K.size()) {
            z97 z97Var2 = (z97) K.get(i3);
            try {
                if (ta7Var.a0(z97Var2)) {
                    ta7Var.L0();
                    lx2 lx2Var = (lx2) puVar2.get(z97Var2);
                    lx2Var.getClass();
                    awd awdVar2 = lx2Var.h;
                    ta7Var.L0();
                    lx2 lx2Var2 = (lx2) puVar2.get(z97Var2);
                    lx2Var2.getClass();
                    g6e g6eVar3 = lx2Var2.i;
                    boolean z6 = (z4 && awdVar.equals(awdVar2)) ? z3 : false;
                    if (z5 && g6eVar2.equals(g6eVar3)) {
                        g6eVar = g6eVar3;
                        z2 = z3;
                    } else {
                        g6eVar = g6eVar3;
                        z2 = false;
                    }
                    m11 T = ta7Var.T(z97Var2);
                    if (T == null) {
                        if (!ab7Var2.g(z97Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = T.d();
                    }
                    ta7Var.L0();
                    ta7Var.L0();
                    ta7Var.L0();
                    lx2 lx2Var3 = (lx2) puVar2.get(z97Var2);
                    vw8 vw8Var = lx2Var3 != null ? lx2Var3.e : null;
                    ab7Var2.t();
                    vw8 a = l1h.a(vw8Var, ab7Var2.t.q());
                    t06Var = K;
                    try {
                        y97 y97Var = z97Var2.e;
                        y97Var.getClass();
                        z = z4;
                        z97Var = z97Var2;
                        boolean z7 = z6;
                        ab7Var = ab7Var2;
                        puVar = puVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            y97Var.i(i4, a0, a, z7, z2);
                            awd awdVar3 = z7 ? awdVar2 : awdVar;
                            g6e g6eVar4 = z2 ? g6eVar : g6eVar2;
                            ta7Var.L0();
                            lx2 lx2Var4 = (lx2) puVar.get(z97Var);
                            if (lx2Var4 != null) {
                                lx2Var4.h = awdVar3;
                                lx2Var4.i = g6eVar4;
                            }
                        } catch (DeadObjectException unused) {
                            uc7Var.b.k0(z97Var);
                            i3 = i + 1;
                            z4 = z;
                            puVar2 = puVar;
                            K = t06Var;
                            ab7Var2 = ab7Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            rmf.h("MediaSessionImpl", "Exception in " + z97Var, e);
                            i3 = i + 1;
                            z4 = z;
                            puVar2 = puVar;
                            K = t06Var;
                            ab7Var2 = ab7Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        ab7Var = ab7Var2;
                        z = z4;
                        puVar = puVar2;
                        i = i3;
                        z97Var = z97Var2;
                        uc7Var.b.k0(z97Var);
                        i3 = i + 1;
                        z4 = z;
                        puVar2 = puVar;
                        K = t06Var;
                        ab7Var2 = ab7Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        ab7Var = ab7Var2;
                        z = z4;
                        puVar = puVar2;
                        i = i3;
                        z97Var = z97Var2;
                        rmf.h("MediaSessionImpl", "Exception in " + z97Var, e);
                        i3 = i + 1;
                        z4 = z;
                        puVar2 = puVar;
                        K = t06Var;
                        ab7Var2 = ab7Var;
                        z3 = true;
                    }
                } else {
                    ab7Var = ab7Var2;
                    z = z4;
                    t06Var = K;
                    puVar = puVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                ab7Var = ab7Var2;
                z = z4;
                t06Var = K;
            } catch (RemoteException e3) {
                e = e3;
                ab7Var = ab7Var2;
                z = z4;
                t06Var = K;
            }
            i3 = i + 1;
            z4 = z;
            puVar2 = puVar;
            K = t06Var;
            ab7Var2 = ab7Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
