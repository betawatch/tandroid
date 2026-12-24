// default package

import android.os.Handler;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky9 b;

    public /* synthetic */ zx9(ky9 ky9Var, byte b) {
        this.a = b;
        this.b = ky9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ty9 ty9Var;
        byte b = this.a;
        ky9 ky9Var = this.b;
        switch (b) {
            case 0:
                ky9Var.U = false;
                ky9Var.f();
                ny9 ny9Var = ky9Var.w;
                if (ny9Var != null) {
                    long p = ny9Var.p();
                    ty9 ty9Var2 = ky9Var.v;
                    if (ty9Var2 != null && p != Long.MAX_VALUE) {
                        ty9Var2.q = Math.max(0L, p) * 1000;
                        Handler handler = ty9Var2.u;
                        if (handler != null) {
                            handler.removeCallbacks(ty9Var2.y0);
                        }
                    }
                }
                ky9Var.k();
                ny9 ny9Var2 = ky9Var.w;
                if (ny9Var2 != null) {
                    ny9Var2.u();
                    ky9Var.w = null;
                }
                ky9Var.Y = false;
                c0a c0aVar = (c0a) ky9Var.k.b;
                c0aVar.i.post(new oz9(c0aVar, (byte) 3));
                break;
            case 1:
                ky9Var.H();
                break;
            case 2:
                ky9Var.r();
                break;
            case 3:
                int x = ky9Var.x();
                if (x != ky9Var.D0 && (ty9Var = ky9Var.v) != null) {
                    ky9Var.D0 = x;
                    ty9Var.s0 = x;
                    Handler handler2 = ty9Var.u;
                    if (ty9Var.r0 && handler2 != null) {
                        handler2.post(new cm7((Object) ty9Var, x, (byte) 19));
                    }
                    ky9Var.j.b("display rotation applied: degrees=" + x);
                    break;
                }
                break;
            case 4:
                ky9Var.c0();
                break;
            case 5:
                ky9Var.d0 = true;
                Handler handler3 = ky9Var.n;
                if (handler3 != null) {
                    handler3.post(new zx9(ky9Var, (byte) 6));
                    break;
                }
                break;
            case 6:
                ky9Var.W();
                break;
            case 7:
                ny9 ny9Var3 = ky9Var.x;
                if (ky9Var.U && !ky9Var.Y && ny9Var3 != null && ky9Var.w == ny9Var3) {
                    ky9Var.x = null;
                    ky9Var.N(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    break;
                }
                break;
            case 8:
                if (ky9Var.U && !ky9Var.Y && !ky9Var.d0 && ky9Var.z != null) {
                    ky9Var.j.b("active camera first frame timeout: dualActive=" + ky9Var.m0 + ", captureFrames=" + ky9Var.Z0 + ", retried=" + ky9Var.e0 + ", segmentElapsedMs=" + ky9.y(ky9Var.E0));
                    if (!ky9Var.e0) {
                        ky9Var.e0 = true;
                        if (!ky9Var.m0) {
                            ky9Var.j("active camera delivered no frames", null);
                            break;
                        } else {
                            ky9Var.z("active camera delivered no frames", null, false);
                            break;
                        }
                    }
                }
                break;
            default:
                if (ky9Var.m0 && ky9Var.M > 0.0f) {
                    if (ky9Var.U && !ky9Var.V && ky9Var.z != null && ky9Var.n0) {
                        ky9Var.w("zoom requested", null, 5);
                        break;
                    }
                } else {
                    ky9Var.a();
                    break;
                }
                break;
        }
    }
}
