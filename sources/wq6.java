// default package

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class wq6 implements pkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ z77 c;
    public final /* synthetic */ MediaController d;

    public /* synthetic */ wq6(MediaController mediaController, int i, z77 z77Var, byte b) {
        this.a = b;
        this.d = mediaController;
        this.b = i;
        this.c = z77Var;
    }

    @Override // pkc
    public final void onError(rkc rkcVar, Exception exc) {
        switch (this.a) {
            case 0:
                break;
            default:
                zd4.g(exc, true);
                break;
        }
    }

    @Override // pkc
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                break;
            default:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                MediaController mediaController = this.d;
                mediaController.E();
                hx hxVar = mediaController.M0;
                if (hxVar != null && !hxVar.d) {
                    mediaController.N0 = true;
                    hxVar.setDrawingReady(true);
                    mediaController.O0.setTag(1);
                    break;
                }
                break;
        }
    }

    @Override // pkc
    public final void onSeekFinished(tj tjVar) {
        byte b = this.a;
    }

    @Override // pkc
    public final void onSeekStarted(tj tjVar) {
        byte b = this.a;
    }

    @Override // pkc
    public final void onStateChanged(boolean z, int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                MediaController mediaController = this.d;
                ArrayList arrayList = mediaController.S0;
                if (i2 == mediaController.n0) {
                    z77 z77Var = this.c;
                    if (i == 4 || ((i == 1 || i == 2) && z && z77Var.b0 >= 0.999f)) {
                        z77Var.b0 = 1.0f;
                        or7.f(z77Var.K1).k(or7.e2, Integer.valueOf(z77Var.e1()), 0);
                        if (!mediaController.d0()) {
                            if (arrayList.isEmpty() || (arrayList.size() <= 1 && z77.Q4(z77Var.k))) {
                                mediaController.m(true, mediaController.D(), z77.Q4(z77Var.k), false);
                            } else {
                                mediaController.X(true);
                            }
                        }
                    } else {
                        if (mediaController.j0 != null && mediaController.u0 != 0.0f && (i == 3 || i == 1)) {
                            mediaController.j0.p0((int) (r8.U() * mediaController.u0), false);
                            mediaController.u0 = 0.0f;
                        }
                    }
                    if (mediaController.j0 != null && fo.w()) {
                        mediaController.j0.s0(true);
                        break;
                    }
                }
                break;
            default:
                MediaController mediaController2 = this.d;
                if (i2 == mediaController2.n0) {
                    mediaController2.L0(this.c, null, true, z, i);
                    break;
                }
                break;
        }
    }

    @Override // pkc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 0:
                return false;
            default:
                if (this.d.F0 == null || !PhotoViewer.C0() || PhotoViewer.r0().S2 == null) {
                    return false;
                }
                PhotoViewer.r0().T2 = surfaceTexture;
                return true;
        }
    }

    @Override // pkc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        byte b = this.a;
    }

    @Override // pkc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 0:
                break;
            default:
                float f2 = i2 == 0 ? 1.0f : (i * f) / i2;
                MediaController mediaController = this.d;
                mediaController.P0 = f2;
                hx hxVar = mediaController.M0;
                if (hxVar != null) {
                    hxVar.a(f2, 0);
                    break;
                }
                break;
        }
    }

    private final void b() {
    }

    private final void c(tj tjVar) {
    }

    private final void d(tj tjVar) {
    }

    private final void e(tj tjVar) {
    }

    private final void f(tj tjVar) {
    }

    private final void g(tj tjVar) {
    }

    private final void h(tj tjVar) {
    }

    private final void i(SurfaceTexture surfaceTexture) {
    }

    private final void j(SurfaceTexture surfaceTexture) {
    }

    @Override // pkc
    public final void onRenderedFirstFrame(tj tjVar) {
        byte b = this.a;
    }

    private final void a(rkc rkcVar, Exception exc) {
    }

    private final void k(int i, int i2, float f, int i3) {
    }
}
