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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ws5 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ws5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [spb] */
    /* JADX WARN: Type inference failed for: r7v0, types: [spb] */
    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Object[] objArr = 0;
        final byte b = 1;
        switch (this.a) {
            case 0:
                ys5 ys5Var = (ys5) this.b;
                if (ys5Var.J == null && surfaceTexture != null) {
                    ys5Var.J = new xs5(ys5Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    ys5Var.J.postRunnable(new ib5(this, (byte) 14));
                    xs5 xs5Var = ys5Var.J;
                    xs5Var.postRunnable(xs5Var.x);
                    break;
                }
                break;
            case 1:
                mg8 mg8Var = (mg8) this.b;
                EglRenderer eglRenderer = mg8Var.a;
                if (!mg8Var.c && mg8Var.b != surfaceTexture) {
                    mg8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    break;
                }
                break;
            case 2:
                yp9 yp9Var = (yp9) this.b;
                yp9Var.j.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = yp9Var.n;
                if (yp9Var.U && handler != null && yp9Var.c.isAvailable()) {
                    handler.post(new op9(yp9Var, b));
                    break;
                }
                break;
            case 3:
                yra yraVar = (yra) this.b;
                if (yraVar.f == null) {
                    xra xraVar = new xra(yraVar, surfaceTexture, i, i2, new wra(yraVar, (byte) 1));
                    yraVar.f = xraVar;
                    xraVar.start();
                    break;
                }
                break;
            case 4:
                ((rpb) this.b).c.a(surfaceTexture, true);
                break;
            case 5:
                final xpb xpbVar = (xpb) this.b;
                ArrayList arrayList = xpbVar.c;
                vpb vpbVar = xpbVar.a;
                if (vpbVar != null) {
                    vpbVar.g();
                    xpbVar.a = null;
                }
                final Object[] objArr2 = objArr == true ? 1 : 0;
                vpb vpbVar2 = new vpb(surfaceTexture, new Runnable() { // from class: spb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = objArr2;
                        xpb xpbVar2 = xpbVar;
                        switch (b2) {
                            case 0:
                                xpbVar2.invalidate();
                                break;
                            default:
                                Boolean bool = xpb.f;
                                Runnable runnable = xpbVar2.d;
                                if (runnable != null) {
                                    xpbVar2.e = true;
                                    xpbVar2.d = null;
                                    xpb.b(runnable);
                                    break;
                                }
                                break;
                        }
                    }
                }, new Runnable() { // from class: spb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        xpb xpbVar2 = xpbVar;
                        switch (b2) {
                            case 0:
                                xpbVar2.invalidate();
                                break;
                            default:
                                Boolean bool = xpb.f;
                                Runnable runnable = xpbVar2.d;
                                if (runnable != null) {
                                    xpbVar2.e = true;
                                    xpbVar2.d = null;
                                    xpb.b(runnable);
                                    break;
                                }
                                break;
                        }
                    }
                }, i, i2);
                xpbVar.a = vpbVar2;
                vpbVar2.a = l34.l(xpbVar.getContext()).h();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        wpb wpbVar = (wpb) arrayList.get(i3);
                        Bitmap bitmap = wpbVar.e;
                        if (bitmap != null) {
                            xpbVar.a.c(wpbVar.f, bitmap, wpbVar.c, wpbVar.d);
                        } else {
                            ArrayList arrayList2 = wpbVar.b;
                            vpb vpbVar3 = xpbVar.a;
                            if (arrayList2 != null) {
                                vpbVar3.d(arrayList2, wpbVar.d);
                            } else {
                                vpbVar3.b(wpbVar.g, wpbVar.a, wpbVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(xpbVar.b);
                    break;
                }
                break;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 0:
                ys5 ys5Var = (ys5) this.b;
                xs5 xs5Var = ys5Var.J;
                if (xs5Var != null) {
                    xs5Var.postRunnable(new ib5(xs5Var, (byte) 16));
                    ys5Var.J = null;
                }
                return true;
            case 2:
                ((yp9) this.b).j.b("preview surface destroyed: active=" + ((yp9) this.b).U);
                if (((yp9) this.b).U) {
                    ((yp9) this.b).M(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                }
            case 1:
                return true;
            case 3:
                xra xraVar = ((yra) this.b).f;
                if (xraVar != null) {
                    xraVar.a = false;
                    ((yra) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((rpb) this.b).c.f(null, true);
                return false;
            case 5:
                xpb xpbVar = (xpb) this.b;
                vpb vpbVar = xpbVar.a;
                if (vpbVar != null) {
                    vpbVar.g();
                    xpbVar.a = null;
                }
                Runnable runnable = xpbVar.d;
                if (runnable != null) {
                    xpbVar.d = null;
                    xpb.b(runnable);
                }
                return false;
            default:
                e1d e1dVar = (e1d) this.b;
                TextureView textureView = e1dVar.d;
                if (!e1dVar.T) {
                    return true;
                }
                if (e1dVar.a0) {
                    e1dVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                e1dVar.T = false;
                return false;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((ys5) this.b).J != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                mg8 mg8Var = (mg8) this.b;
                if (i <= 0 || i2 <= 0) {
                    return;
                }
                mg8Var.a.setLayoutAspectRatio(i / i2);
                return;
            case 2:
                yp9 yp9Var = (yp9) this.b;
                yp9Var.j.b("preview surface size changed: view=" + i + "x" + i2);
                yp9Var.a0();
                return;
            case 3:
                xra xraVar = ((yra) this.b).f;
                if (xraVar != null) {
                    synchronized (xraVar.e) {
                        xraVar.f = true;
                        xraVar.h = i;
                        xraVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                vpb vpbVar = ((xpb) this.b).a;
                if (vpbVar == null || (handler = vpbVar.getHandler()) == null || !vpbVar.b.get()) {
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
                if (((yp9) this.b).X) {
                    ((yp9) this.b).X = false;
                    cq9 cq9Var = ((yp9) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    sb.append(((yp9) this.b).k0 ? "DUAL_ACTIVE" : "SEQUENTIAL");
                    sb.append(", totalElapsedMs=");
                    sb.append(yp9.x(((yp9) this.b).F0));
                    cq9Var.b(sb.toString());
                    tr9 tr9Var = (tr9) ((yp9) this.b).k.b;
                    Handler handler = tr9Var.i;
                    hk4 hk4Var = tr9Var.d;
                    Objects.requireNonNull(hk4Var);
                    handler.post(new d89(hk4Var, (byte) 18));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp = surfaceTexture.getTimestamp();
                yp9 yp9Var = (yp9) this.b;
                if (yp9Var.G0 == 0) {
                    yp9Var.G0 = elapsedRealtimeNanos;
                    cq9 cq9Var2 = yp9Var.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((yp9) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((yp9) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    ur5 ur5Var = ((yp9) this.b).c;
                    sb2.append(Math.max(1, Math.min(720, Math.min(ur5Var.getWidth(), ur5Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((yp9) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((yp9) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((yp9) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((yp9) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    sb2.append(((yp9) this.b).c.getDisplay() == null ? "unknown" : Float.valueOf(((yp9) this.b).c.getDisplay().getRefreshRate()));
                    cq9Var2.b(sb2.toString());
                }
                yp9 yp9Var2 = (yp9) this.b;
                long j3 = yp9Var2.I0;
                if (j3 != 0) {
                    long j4 = elapsedRealtimeNanos - j3;
                    j = 0;
                    yp9Var2.K0++;
                    yp9Var2.L0 += j4;
                    j2 = 1;
                    double d = j4;
                    yp9Var2.M0 = (d * d) + yp9Var2.M0;
                    long j5 = yp9Var2.N0;
                    if (j5 == 0 || j4 < j5) {
                        yp9Var2.N0 = j4;
                    }
                    yp9Var2.O0 = Math.max(yp9Var2.O0, j4);
                    if (j4 > 50000000) {
                        yp9Var2.P0++;
                    }
                    if (j4 > 100000000) {
                        yp9Var2.Q0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                yp9 yp9Var3 = (yp9) this.b;
                yp9Var3.I0 = elapsedRealtimeNanos;
                long j6 = yp9Var3.J0;
                if (timestamp > j6) {
                    if (yp9Var3.S0 == j) {
                        yp9Var3.S0 = timestamp;
                    }
                    yp9Var3.T0 = timestamp;
                    yp9Var3.R0 += j2;
                } else if (j6 != j) {
                    yp9Var3.U0 += j2;
                }
                yp9Var3.J0 = timestamp;
                yp9Var3.H0 += j2;
                long j7 = elapsedRealtimeNanos - yp9Var3.G0;
                if (j7 >= 5000000000L) {
                    ur5 ur5Var2 = yp9Var3.c;
                    long j8 = yp9Var3.T0 - yp9Var3.S0;
                    if (j8 > j) {
                        if (yp9Var3.R0 > j2) {
                            f = ((r11 - j2) * 1.0E9f) / j8;
                            yp9Var3.j.b("preview frame delivery: callbackFps=" + ((yp9Var3.H0 * 1.0E9f) / j7) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + yp9.d(yp9Var3.L0, yp9Var3.K0) + ", min=" + (yp9Var3.N0 / 1000000.0f) + ", max=" + (yp9Var3.O0 / 1000000.0f) + ", jitter=" + yp9.U(yp9Var3.M0, yp9Var3.L0, yp9Var3.K0) + "}, gaps={over50ms=" + yp9Var3.P0 + ", over100ms=" + yp9Var3.Q0 + "}, nonMonotonicTimestamps=" + yp9Var3.U0 + ", viewState={shown=" + ur5Var2.isShown() + ", alpha=" + ur5Var2.getAlpha() + ", windowVisibility=" + ur5Var2.getWindowVisibility() + "}");
                            yp9Var3.O();
                            yp9Var3.G0 = elapsedRealtimeNanos;
                            break;
                        }
                    }
                    f = 0.0f;
                    yp9Var3.j.b("preview frame delivery: callbackFps=" + ((yp9Var3.H0 * 1.0E9f) / j7) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + yp9.d(yp9Var3.L0, yp9Var3.K0) + ", min=" + (yp9Var3.N0 / 1000000.0f) + ", max=" + (yp9Var3.O0 / 1000000.0f) + ", jitter=" + yp9.U(yp9Var3.M0, yp9Var3.L0, yp9Var3.K0) + "}, gaps={over50ms=" + yp9Var3.P0 + ", over100ms=" + yp9Var3.Q0 + "}, nonMonotonicTimestamps=" + yp9Var3.U0 + ", viewState={shown=" + ur5Var2.isShown() + ", alpha=" + ur5Var2.getAlpha() + ", windowVisibility=" + ur5Var2.getWindowVisibility() + "}");
                    yp9Var3.O();
                    yp9Var3.G0 = elapsedRealtimeNanos;
                }
                break;
            case 3:
            case 4:
            case 5:
                break;
            default:
                e1d e1dVar = (e1d) this.b;
                if (e1dVar.r == 1) {
                    e1dVar.n.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 13));
                    e1dVar.n.invalidate();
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
