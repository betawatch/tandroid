// default package

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
import android.view.TextureView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.Intro;
import org.telegram.messenger.voip.VoIPService;
import org.webrtc.EglRenderer;
import org.webrtc.ThreadUtils;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zy5 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zy5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [cle] */
    /* JADX WARN: Type inference failed for: r7v0, types: [cle] */
    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        switch (this.a) {
            case 0:
                bz5 bz5Var = (bz5) this.b;
                if (bz5Var.M == null && surfaceTexture != null) {
                    bz5Var.M = new az5(bz5Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    bz5Var.M.postRunnable(new yy5(this, objArr == true ? 1 : 0));
                    az5 az5Var = bz5Var.M;
                    az5Var.postRunnable(az5Var.x);
                    break;
                }
                break;
            case 1:
                no8 no8Var = (no8) this.b;
                EglRenderer eglRenderer = no8Var.a;
                if (!no8Var.c && no8Var.b != surfaceTexture) {
                    no8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    break;
                }
                break;
            case 2:
                ix9 ix9Var = (ix9) this.b;
                ix9Var.j.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = ix9Var.n;
                if (ix9Var.V && handler != null && ix9Var.c.isAvailable()) {
                    handler.post(new ww9(ix9Var, b));
                    break;
                }
                break;
            case 3:
                d1a d1aVar = (d1a) this.b;
                d1aVar.u0 = new Surface(surfaceTexture);
                d1aVar.v();
                break;
            case 4:
                jza jzaVar = (jza) this.b;
                if (jzaVar.f == null) {
                    iza izaVar = new iza(jzaVar, surfaceTexture, i, i2, new hza(jzaVar, (byte) 1));
                    jzaVar.f = izaVar;
                    izaVar.start();
                    break;
                }
                break;
            case 5:
                ((ble) this.b).c.a(surfaceTexture, true);
                break;
            case 6:
                final hle hleVar = (hle) this.b;
                ArrayList arrayList = hleVar.c;
                fle fleVar = hleVar.a;
                if (fleVar != null) {
                    fleVar.g();
                    hleVar.a = null;
                }
                final Object[] objArr3 = objArr2 == true ? 1 : 0;
                fle fleVar2 = new fle(surfaceTexture, new Runnable() { // from class: cle
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = objArr3;
                        hle hleVar2 = hleVar;
                        switch (b2) {
                            case 0:
                                hleVar2.invalidate();
                                break;
                            default:
                                Boolean bool = hle.f;
                                Runnable runnable = hleVar2.d;
                                if (runnable != null) {
                                    hleVar2.e = true;
                                    hleVar2.d = null;
                                    hle.b(runnable);
                                    break;
                                }
                                break;
                        }
                    }
                }, new Runnable() { // from class: cle
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        hle hleVar2 = hleVar;
                        switch (b2) {
                            case 0:
                                hleVar2.invalidate();
                                break;
                            default:
                                Boolean bool = hle.f;
                                Runnable runnable = hleVar2.d;
                                if (runnable != null) {
                                    hleVar2.e = true;
                                    hleVar2.d = null;
                                    hle.b(runnable);
                                    break;
                                }
                                break;
                        }
                    }
                }, i, i2);
                hleVar.a = fleVar2;
                fleVar2.a = i64.m(hleVar.getContext()).i();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        gle gleVar = (gle) arrayList.get(i3);
                        Bitmap bitmap = gleVar.e;
                        if (bitmap != null) {
                            hleVar.a.c(gleVar.f, bitmap, gleVar.c, gleVar.d);
                        } else {
                            ArrayList arrayList2 = gleVar.b;
                            fle fleVar3 = hleVar.a;
                            if (arrayList2 != null) {
                                fleVar3.d(arrayList2, gleVar.d);
                            } else {
                                fleVar3.b(gleVar.g, gleVar.a, gleVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(hleVar.b);
                    break;
                }
                break;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        byte b = 2;
        switch (this.a) {
            case 0:
                bz5 bz5Var = (bz5) this.b;
                az5 az5Var = bz5Var.M;
                if (az5Var != null) {
                    az5Var.postRunnable(new yy5(az5Var, b));
                    bz5Var.M = null;
                }
                return true;
            case 2:
                ((ix9) this.b).j.b("preview surface destroyed: active=" + ((ix9) this.b).V + ", stopping=" + ((ix9) this.b).Z);
                if (((ix9) this.b).V && !((ix9) this.b).Z) {
                    ((ix9) this.b).R(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                }
                break;
            case 1:
                return true;
            case 3:
                d1a d1aVar = (d1a) this.b;
                Surface surface = d1aVar.u0;
                d1aVar.u0 = null;
                bh6 bh6Var = new bh6(surface, surfaceTexture, (byte) 3);
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (!d1aVar.v0 || sharedInstance == null) {
                    d1aVar.v0 = false;
                    bh6Var.run();
                } else {
                    d1aVar.v0 = false;
                    sharedInstance.setRtmpStreamVideoOutput(null, bh6Var);
                }
                return false;
            case 4:
                iza izaVar = ((jza) this.b).f;
                if (izaVar != null) {
                    izaVar.a = false;
                    ((jza) this.b).f = null;
                }
                return true;
            case 5:
                ThreadUtils.checkIsOnMainThread();
                ((ble) this.b).c.f(null, true);
                return false;
            case 6:
                hle hleVar = (hle) this.b;
                fle fleVar = hleVar.a;
                if (fleVar != null) {
                    fleVar.g();
                    hleVar.a = null;
                }
                Runnable runnable = hleVar.d;
                if (runnable != null) {
                    hleVar.d = null;
                    hle.b(runnable);
                }
                return false;
            default:
                vzf vzfVar = (vzf) this.b;
                TextureView textureView = vzfVar.d;
                if (!vzfVar.W) {
                    return true;
                }
                if (vzfVar.d0) {
                    vzfVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                vzfVar.W = false;
                return false;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((bz5) this.b).M != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                no8 no8Var = (no8) this.b;
                if (i <= 0 || i2 <= 0) {
                    return;
                }
                no8Var.a.setLayoutAspectRatio(i / i2);
                return;
            case 2:
                ix9 ix9Var = (ix9) this.b;
                ix9Var.j.b("preview surface size changed: view=" + i + "x" + i2);
                ix9Var.f0();
                return;
            case 3:
                return;
            case 4:
                iza izaVar = ((jza) this.b).f;
                if (izaVar != null) {
                    synchronized (izaVar.e) {
                        izaVar.f = true;
                        izaVar.h = i;
                        izaVar.n = i2;
                    }
                    return;
                }
                return;
            case 5:
                return;
            case 6:
                fle fleVar = ((hle) this.b).a;
                if (fleVar == null || (handler = fleVar.getHandler()) == null || !fleVar.b.get()) {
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
        byte b = 1;
        switch (this.a) {
            case 0:
            case 1:
                break;
            case 2:
                yx9 yx9Var = ((ix9) this.b).v;
                if (yx9Var != null) {
                    long timestamp = surfaceTexture.getTimestamp();
                    long j3 = yx9Var.I1;
                    if (j3 != 0 && timestamp >= j3) {
                        yx9Var.J1 = true;
                    }
                    if (yx9Var.D1) {
                        yx9Var.Q1++;
                        if (timestamp != yx9Var.S1) {
                            yx9Var.R1++;
                        }
                        yx9Var.S1 = timestamp;
                    }
                }
                if (((ix9) this.b).Y) {
                    byte b2 = 0;
                    ((ix9) this.b).Y = false;
                    lx9 lx9Var = ((ix9) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    sb.append(((ix9) this.b).n0 ? "DUAL_ACTIVE" : "SEQUENTIAL");
                    sb.append(", totalElapsedMs=");
                    sb.append(ix9.y(((ix9) this.b).J0));
                    lx9Var.b(sb.toString());
                    iz9 iz9Var = (iz9) ((ix9) this.b).k.b;
                    Handler handler = iz9Var.i;
                    nk4 nk4Var = iz9Var.d;
                    Objects.requireNonNull(nk4Var);
                    handler.post(new zy9(nk4Var, b2));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp2 = surfaceTexture.getTimestamp();
                ix9 ix9Var = (ix9) this.b;
                if (!ix9Var.C1 && ix9Var.e0) {
                    ix9 ix9Var2 = (ix9) this.b;
                    ix9Var2.C1 = true;
                    iz9 iz9Var2 = (iz9) ix9Var2.k.b;
                    Handler handler2 = iz9Var2.i;
                    nk4 nk4Var2 = iz9Var2.d;
                    Objects.requireNonNull(nk4Var2);
                    handler2.post(new zy9(nk4Var2, b));
                }
                ix9 ix9Var3 = (ix9) this.b;
                if (ix9Var3.K0 == 0) {
                    ix9Var3.K0 = elapsedRealtimeNanos;
                    lx9 lx9Var2 = ix9Var3.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((ix9) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((ix9) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    sx5 sx5Var = ((ix9) this.b).c;
                    sb2.append(Math.max(1, Math.min(1080, Math.min(sx5Var.getWidth(), sx5Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((ix9) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((ix9) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((ix9) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((ix9) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    sb2.append(((ix9) this.b).c.getDisplay() == null ? "unknown" : Float.valueOf(((ix9) this.b).c.getDisplay().getRefreshRate()));
                    lx9Var2.b(sb2.toString());
                }
                ix9 ix9Var4 = (ix9) this.b;
                long j4 = ix9Var4.M0;
                if (j4 != 0) {
                    long j5 = elapsedRealtimeNanos - j4;
                    j = 0;
                    ix9Var4.O0++;
                    ix9Var4.P0 += j5;
                    j2 = 1;
                    double d = j5;
                    ix9Var4.Q0 = (d * d) + ix9Var4.Q0;
                    long j6 = ix9Var4.R0;
                    if (j6 == 0 || j5 < j6) {
                        ix9Var4.R0 = j5;
                    }
                    ix9Var4.S0 = Math.max(ix9Var4.S0, j5);
                    if (j5 > 50000000) {
                        ix9Var4.T0++;
                    }
                    if (j5 > 100000000) {
                        ix9Var4.U0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                ix9 ix9Var5 = (ix9) this.b;
                ix9Var5.M0 = elapsedRealtimeNanos;
                long j7 = ix9Var5.N0;
                if (timestamp2 > j7) {
                    if (ix9Var5.W0 == j) {
                        ix9Var5.W0 = timestamp2;
                    }
                    ix9Var5.X0 = timestamp2;
                    ix9Var5.V0 += j2;
                } else if (j7 != j) {
                    ix9Var5.Y0 += j2;
                }
                ix9Var5.N0 = timestamp2;
                ix9Var5.L0 += j2;
                long j8 = elapsedRealtimeNanos - ix9Var5.K0;
                if (j8 >= 5000000000L) {
                    sx5 sx5Var2 = ix9Var5.c;
                    long j9 = ix9Var5.X0 - ix9Var5.W0;
                    if (j9 > j) {
                        if (ix9Var5.V0 > j2) {
                            f = ((r11 - j2) * 1.0E9f) / j9;
                            ix9Var5.j.b("preview frame delivery: callbackFps=" + ((ix9Var5.L0 * 1.0E9f) / j8) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + ix9.d(ix9Var5.P0, ix9Var5.O0) + ", min=" + (ix9Var5.R0 / 1000000.0f) + ", max=" + (ix9Var5.S0 / 1000000.0f) + ", jitter=" + ix9.Y(ix9Var5.Q0, ix9Var5.P0, ix9Var5.O0) + "}, gaps={over50ms=" + ix9Var5.T0 + ", over100ms=" + ix9Var5.U0 + "}, nonMonotonicTimestamps=" + ix9Var5.Y0 + ", viewState={shown=" + sx5Var2.isShown() + ", alpha=" + sx5Var2.getAlpha() + ", windowVisibility=" + sx5Var2.getWindowVisibility() + "}");
                            ix9Var5.T();
                            ix9Var5.K0 = elapsedRealtimeNanos;
                            break;
                        }
                    }
                    f = 0.0f;
                    ix9Var5.j.b("preview frame delivery: callbackFps=" + ((ix9Var5.L0 * 1.0E9f) / j8) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + ix9.d(ix9Var5.P0, ix9Var5.O0) + ", min=" + (ix9Var5.R0 / 1000000.0f) + ", max=" + (ix9Var5.S0 / 1000000.0f) + ", jitter=" + ix9.Y(ix9Var5.Q0, ix9Var5.P0, ix9Var5.O0) + "}, gaps={over50ms=" + ix9Var5.T0 + ", over100ms=" + ix9Var5.U0 + "}, nonMonotonicTimestamps=" + ix9Var5.Y0 + ", viewState={shown=" + sx5Var2.isShown() + ", alpha=" + sx5Var2.getAlpha() + ", windowVisibility=" + sx5Var2.getWindowVisibility() + "}");
                    ix9Var5.T();
                    ix9Var5.K0 = elapsedRealtimeNanos;
                }
                break;
            case 3:
                d1a d1aVar = (d1a) this.b;
                if (!d1aVar.x0) {
                    d1aVar.x0 = true;
                    nm.r(d1aVar.P0);
                    d1aVar.w.setVisibility(8);
                    d1aVar.x.setVisibility(8);
                    d1aVar.p();
                    d1aVar.j();
                    break;
                }
                break;
            case 4:
            case 5:
            case 6:
                break;
            default:
                vzf vzfVar = (vzf) this.b;
                if (vzfVar.r == 1) {
                    vzfVar.n.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 12));
                    vzfVar.n.invalidate();
                    break;
                }
                break;
        }
    }

    private final void e(SurfaceTexture surfaceTexture) {
    }

    private final void f(SurfaceTexture surfaceTexture) {
    }

    private final void g(SurfaceTexture surfaceTexture) {
    }

    private final void h(SurfaceTexture surfaceTexture) {
    }

    private final void i(SurfaceTexture surfaceTexture) {
    }

    private final void a(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    private final void b(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    private final void c(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    private final void d(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
