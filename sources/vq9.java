// default package

import android.os.Handler;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr9 b;

    public /* synthetic */ vq9(gr9 gr9Var, byte b) {
        this.a = b;
        this.b = gr9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pr9 pr9Var;
        jr9 jr9Var;
        boolean z;
        byte b = this.a;
        byte b2 = 0;
        gr9 gr9Var = this.b;
        switch (b) {
            case 0:
                gr9Var.U = false;
                gr9Var.f();
                jr9 jr9Var2 = gr9Var.w;
                if (jr9Var2 != null) {
                    long p = jr9Var2.p();
                    pr9 pr9Var2 = gr9Var.v;
                    if (pr9Var2 != null && p != Long.MAX_VALUE) {
                        pr9Var2.q = Math.max(0L, p) * 1000;
                        Handler handler = pr9Var2.u;
                        if (handler != null) {
                            handler.removeCallbacks(pr9Var2.y0);
                        }
                    }
                }
                gr9Var.j();
                jr9 jr9Var3 = gr9Var.w;
                if (jr9Var3 != null) {
                    jr9Var3.u();
                    gr9Var.w = null;
                }
                gr9Var.Y = false;
                at9 at9Var = (at9) gr9Var.k.b;
                at9Var.i.post(new ls9(at9Var, (byte) 3));
                return;
            case 1:
                gr9Var.G();
                return;
            case 2:
                gr9Var.q();
                return;
            case 3:
                int w = gr9Var.w();
                if (w == gr9Var.B0 || (pr9Var = gr9Var.v) == null) {
                    return;
                }
                gr9Var.B0 = w;
                pr9Var.s0 = w;
                Handler handler2 = pr9Var.u;
                if (pr9Var.r0 && handler2 != null) {
                    handler2.post(new yg7((Object) pr9Var, w, (byte) 15));
                }
                gr9Var.j.b("display rotation applied: degrees=" + w);
                return;
            case 4:
                gr9Var.a0();
                return;
            case 5:
                Handler handler3 = gr9Var.n;
                if (handler3 != null) {
                    handler3.post(new vq9(gr9Var, (byte) 6));
                    return;
                }
                return;
            case 6:
                if (!gr9Var.U || gr9Var.z == null || (jr9Var = gr9Var.w) == null) {
                    return;
                }
                synchronized (jr9Var) {
                    z = jr9Var.E;
                }
                if (z) {
                    return;
                }
                try {
                    jr9 jr9Var4 = gr9Var.w;
                    gr9Var.x = jr9Var4;
                    Handler handler4 = gr9Var.n;
                    if (handler4 != null) {
                        handler4.removeCallbacks(gr9Var.k1);
                        handler4.postDelayed(gr9Var.k1, 3000L);
                    }
                    jr9Var4.t(new yq9(gr9Var, jr9Var4, b2), new yq9(gr9Var, jr9Var4, (byte) 1));
                    gr9Var.j.b("first camera frame received; audio startup requested: segmentElapsedMs=" + gr9.x(gr9Var.C0));
                    return;
                } catch (RuntimeException e) {
                    gr9Var.f();
                    gr9Var.M(e);
                    return;
                }
            case 7:
                jr9 jr9Var5 = gr9Var.x;
                if (!gr9Var.U || gr9Var.Y || jr9Var5 == null || gr9Var.w != jr9Var5) {
                    return;
                }
                gr9Var.x = null;
                gr9Var.M(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                return;
            default:
                if (!gr9Var.k0 || gr9Var.M <= 0.0f) {
                    gr9Var.a();
                    return;
                } else {
                    if (!gr9Var.U || gr9Var.V || gr9Var.z == null || !gr9Var.l0) {
                        return;
                    }
                    gr9Var.v("zoom requested", null, 5);
                    return;
                }
        }
    }
}
