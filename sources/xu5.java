// default package

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.TextureView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.Intro;
import org.webrtc.EglRenderer;
import org.webrtc.ThreadUtils;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xu5 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xu5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [fsb] */
    /* JADX WARN: Type inference failed for: r7v0, types: [fsb] */
    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Object[] objArr = 0;
        final byte b = 1;
        switch (this.a) {
            case 0:
                zu5 zu5Var = (zu5) this.b;
                if (zu5Var.J == null && surfaceTexture != null) {
                    zu5Var.J = new yu5(zu5Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    zu5Var.J.postRunnable(new kc5(this, (byte) 17));
                    yu5 yu5Var = zu5Var.J;
                    yu5Var.postRunnable(yu5Var.x);
                    break;
                }
                break;
            case 1:
                yi8 yi8Var = (yi8) this.b;
                EglRenderer eglRenderer = yi8Var.a;
                if (!yi8Var.c && yi8Var.b != surfaceTexture) {
                    yi8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    break;
                }
                break;
            case 2:
                is9 is9Var = (is9) this.b;
                is9Var.j.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = is9Var.n;
                if (is9Var.U && handler != null && is9Var.c.isAvailable()) {
                    handler.post(new xr9(is9Var, b));
                    break;
                }
                break;
            case 3:
                kua kuaVar = (kua) this.b;
                if (kuaVar.f == null) {
                    jua juaVar = new jua(kuaVar, surfaceTexture, i, i2, new iua(kuaVar, (byte) 1));
                    kuaVar.f = juaVar;
                    juaVar.start();
                    break;
                }
                break;
            case 4:
                ((esb) this.b).c.a(surfaceTexture, true);
                break;
            case 5:
                final ksb ksbVar = (ksb) this.b;
                ArrayList arrayList = ksbVar.c;
                isb isbVar = ksbVar.a;
                if (isbVar != null) {
                    isbVar.g();
                    ksbVar.a = null;
                }
                final Object[] objArr2 = objArr == true ? 1 : 0;
                isb isbVar2 = new isb(surfaceTexture, new Runnable() { // from class: fsb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = objArr2;
                        ksb ksbVar2 = ksbVar;
                        switch (b2) {
                            case 0:
                                ksbVar2.invalidate();
                                break;
                            default:
                                Boolean bool = ksb.f;
                                Runnable runnable = ksbVar2.d;
                                if (runnable != null) {
                                    ksbVar2.e = true;
                                    ksbVar2.d = null;
                                    ksb.b(runnable);
                                    break;
                                }
                                break;
                        }
                    }
                }, new Runnable() { // from class: fsb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        ksb ksbVar2 = ksbVar;
                        switch (b2) {
                            case 0:
                                ksbVar2.invalidate();
                                break;
                            default:
                                Boolean bool = ksb.f;
                                Runnable runnable = ksbVar2.d;
                                if (runnable != null) {
                                    ksbVar2.e = true;
                                    ksbVar2.d = null;
                                    ksb.b(runnable);
                                    break;
                                }
                                break;
                        }
                    }
                }, i, i2);
                ksbVar.a = isbVar2;
                isbVar2.a = l44.l(ksbVar.getContext()).h();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        jsb jsbVar = (jsb) arrayList.get(i3);
                        Bitmap bitmap = jsbVar.e;
                        if (bitmap != null) {
                            ksbVar.a.c(jsbVar.f, bitmap, jsbVar.c, jsbVar.d);
                        } else {
                            ArrayList arrayList2 = jsbVar.b;
                            isb isbVar3 = ksbVar.a;
                            if (arrayList2 != null) {
                                isbVar3.d(arrayList2, jsbVar.d);
                            } else {
                                isbVar3.b(jsbVar.g, jsbVar.a, jsbVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(ksbVar.b);
                    break;
                }
                break;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 0:
                zu5 zu5Var = (zu5) this.b;
                yu5 yu5Var = zu5Var.J;
                if (yu5Var != null) {
                    yu5Var.postRunnable(new kc5(yu5Var, (byte) 19));
                    zu5Var.J = null;
                }
                return true;
            case 2:
                ((is9) this.b).j.b("preview surface destroyed: active=" + ((is9) this.b).U);
                if (((is9) this.b).U) {
                    ((is9) this.b).M(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                }
            case 1:
                return true;
            case 3:
                jua juaVar = ((kua) this.b).f;
                if (juaVar != null) {
                    juaVar.a = false;
                    ((kua) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((esb) this.b).c.f(null, true);
                return false;
            case 5:
                ksb ksbVar = (ksb) this.b;
                isb isbVar = ksbVar.a;
                if (isbVar != null) {
                    isbVar.g();
                    ksbVar.a = null;
                }
                Runnable runnable = ksbVar.d;
                if (runnable != null) {
                    ksbVar.d = null;
                    ksb.b(runnable);
                }
                return false;
            default:
                z3d z3dVar = (z3d) this.b;
                TextureView textureView = z3dVar.d;
                if (!z3dVar.T) {
                    return true;
                }
                if (z3dVar.a0) {
                    z3dVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                z3dVar.T = false;
                return false;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((zu5) this.b).J != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                yi8 yi8Var = (yi8) this.b;
                if (i <= 0 || i2 <= 0) {
                    return;
                }
                yi8Var.a.setLayoutAspectRatio(i / i2);
                return;
            case 2:
                is9 is9Var = (is9) this.b;
                is9Var.j.b("preview surface size changed: view=" + i + "x" + i2);
                is9Var.a0();
                return;
            case 3:
                jua juaVar = ((kua) this.b).f;
                if (juaVar != null) {
                    synchronized (juaVar.e) {
                        juaVar.f = true;
                        juaVar.h = i;
                        juaVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                isb isbVar = ((ksb) this.b).a;
                if (isbVar == null || (handler = isbVar.getHandler()) == null || !isbVar.b.get()) {
                    return;
                }
                handler.sendMessage(handler.obtainMessage(1, i, i2));
                return;
            default:
                return;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        long j;
        long j2;
        float f;
        switch (this.a) {
            case 0:
            case 1:
                break;
            case 2:
                if (((is9) this.b).X) {
                    ((is9) this.b).X = false;
                    ms9 ms9Var = ((is9) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    sb.append(((is9) this.b).k0 ? "DUAL_ACTIVE" : "SEQUENTIAL");
                    sb.append(", totalElapsedMs=");
                    sb.append(is9.x(((is9) this.b).F0));
                    ms9Var.b(sb.toString());
                    cu9 cu9Var = (cu9) ((is9) this.b).k.b;
                    Handler handler = cu9Var.i;
                    uh4 uh4Var = cu9Var.d;
                    Objects.requireNonNull(uh4Var);
                    handler.post(new ba9(uh4Var, (byte) 20));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp = surfaceTexture.getTimestamp();
                is9 is9Var = (is9) this.b;
                if (is9Var.G0 == 0) {
                    is9Var.G0 = elapsedRealtimeNanos;
                    ms9 ms9Var2 = is9Var.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((is9) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((is9) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    vt5 vt5Var = ((is9) this.b).c;
                    sb2.append(Math.max(1, Math.min(720, Math.min(vt5Var.getWidth(), vt5Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((is9) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((is9) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((is9) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((is9) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    sb2.append(((is9) this.b).c.getDisplay() == null ? "unknown" : Float.valueOf(((is9) this.b).c.getDisplay().getRefreshRate()));
                    ms9Var2.b(sb2.toString());
                }
                is9 is9Var2 = (is9) this.b;
                long j3 = is9Var2.I0;
                if (j3 != 0) {
                    long j4 = elapsedRealtimeNanos - j3;
                    j = 0;
                    is9Var2.K0++;
                    is9Var2.L0 += j4;
                    j2 = 1;
                    double d = j4;
                    is9Var2.M0 = (d * d) + is9Var2.M0;
                    long j5 = is9Var2.N0;
                    if (j5 == 0 || j4 < j5) {
                        is9Var2.N0 = j4;
                    }
                    is9Var2.O0 = Math.max(is9Var2.O0, j4);
                    if (j4 > 50000000) {
                        is9Var2.P0++;
                    }
                    if (j4 > 100000000) {
                        is9Var2.Q0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                is9 is9Var3 = (is9) this.b;
                is9Var3.I0 = elapsedRealtimeNanos;
                long j6 = is9Var3.J0;
                if (timestamp > j6) {
                    if (is9Var3.S0 == j) {
                        is9Var3.S0 = timestamp;
                    }
                    is9Var3.T0 = timestamp;
                    is9Var3.R0 += j2;
                } else if (j6 != j) {
                    is9Var3.U0 += j2;
                }
                is9Var3.J0 = timestamp;
                is9Var3.H0 += j2;
                long j7 = elapsedRealtimeNanos - is9Var3.G0;
                if (j7 >= 5000000000L) {
                    vt5 vt5Var2 = is9Var3.c;
                    long j8 = is9Var3.T0 - is9Var3.S0;
                    if (j8 > j) {
                        if (is9Var3.R0 > j2) {
                            f = ((r11 - j2) * 1.0E9f) / j8;
                            is9Var3.j.b("preview frame delivery: callbackFps=" + ((is9Var3.H0 * 1.0E9f) / j7) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + is9.d(is9Var3.L0, is9Var3.K0) + ", min=" + (is9Var3.N0 / 1000000.0f) + ", max=" + (is9Var3.O0 / 1000000.0f) + ", jitter=" + is9.U(is9Var3.M0, is9Var3.L0, is9Var3.K0) + "}, gaps={over50ms=" + is9Var3.P0 + ", over100ms=" + is9Var3.Q0 + "}, nonMonotonicTimestamps=" + is9Var3.U0 + ", viewState={shown=" + vt5Var2.isShown() + ", alpha=" + vt5Var2.getAlpha() + ", windowVisibility=" + vt5Var2.getWindowVisibility() + "}");
                            is9Var3.O();
                            is9Var3.G0 = elapsedRealtimeNanos;
                            break;
                        }
                    }
                    f = 0.0f;
                    is9Var3.j.b("preview frame delivery: callbackFps=" + ((is9Var3.H0 * 1.0E9f) / j7) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + is9.d(is9Var3.L0, is9Var3.K0) + ", min=" + (is9Var3.N0 / 1000000.0f) + ", max=" + (is9Var3.O0 / 1000000.0f) + ", jitter=" + is9.U(is9Var3.M0, is9Var3.L0, is9Var3.K0) + "}, gaps={over50ms=" + is9Var3.P0 + ", over100ms=" + is9Var3.Q0 + "}, nonMonotonicTimestamps=" + is9Var3.U0 + ", viewState={shown=" + vt5Var2.isShown() + ", alpha=" + vt5Var2.getAlpha() + ", windowVisibility=" + vt5Var2.getWindowVisibility() + "}");
                    is9Var3.O();
                    is9Var3.G0 = elapsedRealtimeNanos;
                }
                break;
            case 3:
            case 4:
            case 5:
                break;
            default:
                z3d z3dVar = (z3d) this.b;
                if (z3dVar.r == 1) {
                    z3dVar.n.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 13));
                    z3dVar.n.invalidate();
                    break;
                }
                break;
        }
    }

    private final void d(SurfaceTexture surfaceTexture) {
    }

    private final void e(SurfaceTexture surfaceTexture) {
    }

    private final void f(SurfaceTexture surfaceTexture) {
    }

    private final void g(SurfaceTexture surfaceTexture) {
    }

    private final void h(SurfaceTexture surfaceTexture) {
    }

    private final void a(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    private final void b(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    private final void c(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
