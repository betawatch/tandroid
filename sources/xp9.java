// default package

import android.os.Handler;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iq9 b;

    public /* synthetic */ xp9(iq9 iq9Var, byte b) {
        this.a = b;
        this.b = iq9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rq9 rq9Var;
        lq9 lq9Var;
        boolean z;
        byte b = this.a;
        byte b2 = 0;
        iq9 iq9Var = this.b;
        switch (b) {
            case 0:
                iq9Var.U = false;
                iq9Var.f();
                lq9 lq9Var2 = iq9Var.w;
                if (lq9Var2 != null) {
                    long p = lq9Var2.p();
                    rq9 rq9Var2 = iq9Var.v;
                    if (rq9Var2 != null && p != Long.MAX_VALUE) {
                        rq9Var2.q = Math.max(0L, p) * 1000;
                        Handler handler = rq9Var2.u;
                        if (handler != null) {
                            handler.removeCallbacks(rq9Var2.y0);
                        }
                    }
                }
                iq9Var.j();
                lq9 lq9Var3 = iq9Var.w;
                if (lq9Var3 != null) {
                    lq9Var3.u();
                    iq9Var.w = null;
                }
                iq9Var.Y = false;
                bs9 bs9Var = (bs9) iq9Var.k.b;
                bs9Var.i.post(new mr9(bs9Var, (byte) 3));
                return;
            case 1:
                iq9Var.G();
                return;
            case 2:
                iq9Var.q();
                return;
            case 3:
                int w = iq9Var.w();
                if (w == iq9Var.B0 || (rq9Var = iq9Var.v) == null) {
                    return;
                }
                iq9Var.B0 = w;
                rq9Var.s0 = w;
                Handler handler2 = rq9Var.u;
                if (rq9Var.r0 && handler2 != null) {
                    handler2.post(new rg7((Object) rq9Var, w, (byte) 15));
                }
                iq9Var.j.b("display rotation applied: degrees=" + w);
                return;
            case 4:
                iq9Var.a0();
                return;
            case 5:
                Handler handler3 = iq9Var.n;
                if (handler3 != null) {
                    handler3.post(new xp9(iq9Var, (byte) 6));
                    return;
                }
                return;
            case 6:
                if (!iq9Var.U || iq9Var.z == null || (lq9Var = iq9Var.w) == null) {
                    return;
                }
                synchronized (lq9Var) {
                    z = lq9Var.E;
                }
                if (z) {
                    return;
                }
                try {
                    lq9 lq9Var4 = iq9Var.w;
                    iq9Var.x = lq9Var4;
                    Handler handler4 = iq9Var.n;
                    if (handler4 != null) {
                        handler4.removeCallbacks(iq9Var.k1);
                        handler4.postDelayed(iq9Var.k1, 3000L);
                    }
                    lq9Var4.t(new aq9(iq9Var, lq9Var4, b2), new aq9(iq9Var, lq9Var4, (byte) 1));
                    iq9Var.j.b("first camera frame received; audio startup requested: segmentElapsedMs=" + iq9.x(iq9Var.C0));
                    return;
                } catch (RuntimeException e) {
                    iq9Var.f();
                    iq9Var.M(e);
                    return;
                }
            case 7:
                lq9 lq9Var5 = iq9Var.x;
                if (!iq9Var.U || iq9Var.Y || lq9Var5 == null || iq9Var.w != lq9Var5) {
                    return;
                }
                iq9Var.x = null;
                iq9Var.M(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                return;
            default:
                if (!iq9Var.k0 || iq9Var.M <= 0.0f) {
                    iq9Var.a();
                    return;
                } else {
                    if (!iq9Var.U || iq9Var.V || iq9Var.z == null || !iq9Var.l0) {
                        return;
                    }
                    iq9Var.v("zoom requested", null, 5);
                    return;
                }
        }
    }
}
