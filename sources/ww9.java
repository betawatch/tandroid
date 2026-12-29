// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ww9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix9 b;

    public /* synthetic */ ww9(ix9 ix9Var, byte b) {
        this.a = b;
        this.b = ix9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yx9 yx9Var;
        byte b = this.a;
        ix9 ix9Var = this.b;
        switch (b) {
            case 0:
                ix9Var.V = false;
                ix9Var.f();
                kx9 kx9Var = ix9Var.w;
                if (kx9Var != null) {
                    long r = kx9Var.r();
                    yx9 yx9Var2 = ix9Var.v;
                    if (yx9Var2 != null && r != Long.MAX_VALUE) {
                        yx9Var2.A = Math.max(0L, r) * 1000;
                        Handler handler = yx9Var2.E;
                        if (handler != null) {
                            handler.removeCallbacks(yx9Var2.d1);
                        }
                    }
                }
                ArrayList P = ix9Var.P();
                kx9 kx9Var2 = ix9Var.w;
                if (kx9Var2 != null) {
                    kx9Var2.w();
                    ix9Var.w = null;
                }
                ix9Var.Z = false;
                iz9 iz9Var = (iz9) ix9Var.k.b;
                iz9Var.i.post(new uy9(iz9Var, (byte) 3));
                ix9Var.m(P);
                break;
            case 1:
                ix9Var.K();
                break;
            case 2:
                ix9Var.r();
                break;
            case 3:
                int x = ix9Var.x();
                if (x != ix9Var.F0 && (yx9Var = ix9Var.v) != null) {
                    ix9Var.F0 = x;
                    yx9Var.X0 = x;
                    Handler handler2 = yx9Var.E;
                    if (yx9Var.W0 && handler2 != null) {
                        handler2.post(new yl7((Object) yx9Var, x, (byte) 19));
                    }
                    ix9Var.j.b("display rotation applied: degrees=" + x);
                    break;
                }
                break;
            case 4:
                ix9Var.f0();
                break;
            case 5:
                ix9Var.e0 = true;
                Handler handler3 = ix9Var.n;
                if (handler3 != null) {
                    handler3.post(new ww9(ix9Var, (byte) 6));
                    break;
                }
                break;
            case 6:
                ix9Var.Z();
                break;
            case 7:
                kx9 kx9Var3 = ix9Var.x;
                if (ix9Var.V && !ix9Var.Z && kx9Var3 != null && ix9Var.w == kx9Var3) {
                    ix9Var.x = null;
                    ix9Var.R(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    break;
                }
                break;
            case 8:
                if (ix9Var.V && !ix9Var.Z && !ix9Var.e0 && ix9Var.z != null) {
                    ix9Var.j.b("active camera first frame timeout: dualActive=" + ix9Var.n0 + ", captureFrames=" + ix9Var.b1 + ", retried=" + ix9Var.f0 + ", segmentElapsedMs=" + ix9.y(ix9Var.G0));
                    if (!ix9Var.f0) {
                        ix9Var.f0 = true;
                        if (!ix9Var.n0) {
                            ix9Var.j("active camera delivered no frames", null);
                            break;
                        } else {
                            ix9Var.z("active camera delivered no frames", null, false);
                            break;
                        }
                    } else {
                        ix9Var.R(new IllegalStateException("The camera delivered no frames"));
                        break;
                    }
                }
                break;
            default:
                if (ix9Var.n0 && ix9Var.M > 0.0f) {
                    if (ix9Var.V && !ix9Var.W && ix9Var.z != null && ix9Var.p0) {
                        ix9Var.o0 = true;
                        ix9Var.w("zoom requested", null, 5);
                        break;
                    }
                } else {
                    ix9Var.a();
                    break;
                }
                break;
        }
    }
}
