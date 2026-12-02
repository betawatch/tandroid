// default package

import android.os.Handler;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ks9 b;

    public /* synthetic */ zr9(ks9 ks9Var, byte b) {
        this.a = b;
        this.b = ks9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ts9 ts9Var;
        ns9 ns9Var;
        boolean z;
        byte b = this.a;
        byte b2 = 0;
        ks9 ks9Var = this.b;
        switch (b) {
            case 0:
                ks9Var.U = false;
                ks9Var.f();
                ns9 ns9Var2 = ks9Var.w;
                if (ns9Var2 != null) {
                    long p = ns9Var2.p();
                    ts9 ts9Var2 = ks9Var.v;
                    if (ts9Var2 != null && p != Long.MAX_VALUE) {
                        ts9Var2.q = Math.max(0L, p) * 1000;
                        Handler handler = ts9Var2.u;
                        if (handler != null) {
                            handler.removeCallbacks(ts9Var2.y0);
                        }
                    }
                }
                ks9Var.j();
                ns9 ns9Var3 = ks9Var.w;
                if (ns9Var3 != null) {
                    ns9Var3.u();
                    ks9Var.w = null;
                }
                ks9Var.Y = false;
                du9 du9Var = (du9) ks9Var.k.b;
                du9Var.i.post(new ot9(du9Var, (byte) 3));
                return;
            case 1:
                ks9Var.G();
                return;
            case 2:
                ks9Var.q();
                return;
            case 3:
                int w = ks9Var.w();
                if (w == ks9Var.B0 || (ts9Var = ks9Var.v) == null) {
                    return;
                }
                ks9Var.B0 = w;
                ts9Var.s0 = w;
                Handler handler2 = ts9Var.u;
                if (ts9Var.r0 && handler2 != null) {
                    handler2.post(new xh7((Object) ts9Var, w, (byte) 15));
                }
                ks9Var.j.b("display rotation applied: degrees=" + w);
                return;
            case 4:
                ks9Var.a0();
                return;
            case 5:
                Handler handler3 = ks9Var.n;
                if (handler3 != null) {
                    handler3.post(new zr9(ks9Var, (byte) 6));
                    return;
                }
                return;
            case 6:
                if (!ks9Var.U || ks9Var.z == null || (ns9Var = ks9Var.w) == null) {
                    return;
                }
                synchronized (ns9Var) {
                    z = ns9Var.E;
                }
                if (z) {
                    return;
                }
                try {
                    ns9 ns9Var4 = ks9Var.w;
                    ks9Var.x = ns9Var4;
                    Handler handler4 = ks9Var.n;
                    if (handler4 != null) {
                        handler4.removeCallbacks(ks9Var.k1);
                        handler4.postDelayed(ks9Var.k1, 3000L);
                    }
                    ns9Var4.t(new cs9(ks9Var, ns9Var4, b2), new cs9(ks9Var, ns9Var4, (byte) 1));
                    ks9Var.j.b("first camera frame received; audio startup requested: segmentElapsedMs=" + ks9.x(ks9Var.C0));
                    return;
                } catch (RuntimeException e) {
                    ks9Var.f();
                    ks9Var.M(e);
                    return;
                }
            case 7:
                ns9 ns9Var5 = ks9Var.x;
                if (!ks9Var.U || ks9Var.Y || ns9Var5 == null || ks9Var.w != ns9Var5) {
                    return;
                }
                ks9Var.x = null;
                ks9Var.M(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                return;
            default:
                if (!ks9Var.k0 || ks9Var.M <= 0.0f) {
                    ks9Var.a();
                    return;
                } else {
                    if (!ks9Var.U || ks9Var.V || ks9Var.z == null || !ks9Var.l0) {
                        return;
                    }
                    ks9Var.v("zoom requested", null, 5);
                    return;
                }
        }
    }
}
