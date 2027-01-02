// default package

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.util.ArrayList;
import org.telegram.messenger.BringAppForegroundService;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.w;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wd8 implements nf5, yg8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ wd8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // yg8
    public final void C(Rect rect) {
        mf8 mf8Var;
        PhotoViewer photoViewer = this.a;
        RectF rectF = photoViewer.h9;
        if (!photoViewer.i9 || (mf8Var = photoViewer.i0) == null || !mf8Var.isAttachedToWindow()) {
            rect.setEmpty();
            return;
        }
        photoViewer.i0.getLocationOnScreen(new int[2]);
        rect.set(Math.round(rectF.left + r1[0]), Math.round(rectF.top + r1[1]), Math.round(rectF.right + r1[0]), Math.round(rectF.bottom + r1[1]));
    }

    @Override // yg8
    public final View D(LaunchActivity launchActivity) {
        return null;
    }

    @Override // yg8
    public final boolean F() {
        return false;
    }

    @Override // yg8
    public final View H() {
        if (a()) {
            return this.a.j0.getWebView();
        }
        return null;
    }

    @Override // yg8
    public final boolean K() {
        w wVar;
        PhotoViewer photoViewer = PhotoViewer.s9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer != photoViewer2 || !photoViewer2.e || photoViewer2.M3 || photoViewer2.f9 || (wVar = photoViewer2.k0) == null || wVar.getParent() == null) {
            return false;
        }
        PhotoViewer photoViewer3 = this.a;
        return !photoViewer3.E3 && photoViewer3.p4 == 0;
    }

    @Override // yg8
    public final void L(ch8 ch8Var) {
        PhotoViewer photoViewer = this.a;
        photoViewer.f9 = true;
        if (photoViewer.H2) {
            aof aofVar = photoViewer.J2;
            if (aofVar != null) {
                aofVar.y0(null);
                photoViewer.J2.z0(null);
                photoViewer.J2.z0(ch8Var);
            }
        } else if (photoViewer.F2 != null) {
            aof aofVar2 = photoViewer.J2;
            if (aofVar2 != null) {
                aofVar2.z0(null);
            }
            pm.F2(photoViewer.F2);
            aof aofVar3 = photoViewer.J2;
            if (aofVar3 != null) {
                aofVar3.z0(ch8Var);
            }
        }
        try {
            w wVar = photoViewer.k0;
            if (wVar == null || wVar.getParent() == null) {
                return;
            }
            ((WindowManager) photoViewer.H.getSystemService("window")).removeViewImmediate(photoViewer.k0);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // yg8
    public final int M() {
        return 0;
    }

    @Override // yg8
    public final void O() {
        this.a.f4.cancelRewind();
    }

    @Override // yg8
    public final int Q() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getEmbedWidth();
        }
        qe8 qe8Var = photoViewer.C2;
        return (qe8Var == null || qe8Var.getAspectRatio() <= 0.0f) ? photoViewer.Y : Math.round(photoViewer.C2.getAspectRatio() * 1000.0f);
    }

    @Override // yg8
    public final void R(float f) {
        this.a.f4.setX(f);
    }

    @Override // yg8
    public final boolean S() {
        PhotoViewer photoViewer = this.a;
        return photoViewer.v2 && j() && !photoViewer.v4;
    }

    @Override // yg8
    public final boolean T() {
        return false;
    }

    @Override // yg8
    public final ti8 V() {
        aof aofVar;
        if (a() || (aofVar = this.a.J2) == null) {
            return null;
        }
        return aofVar.d;
    }

    @Override // yg8
    public final boolean W() {
        return false;
    }

    @Override // yg8
    public final void X() {
        this.a.d9 = null;
        PhotoViewer photoViewer = PhotoViewer.t9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2) {
            photoViewer2.M();
            MediaController.x().D0();
            return;
        }
        PhotoViewer photoViewer3 = PhotoViewer.s9;
        PhotoViewer photoViewer4 = this.a;
        if (photoViewer3 == photoViewer4) {
            if (photoViewer4.f9) {
                photoViewer4.f9 = false;
                try {
                    w wVar = photoViewer4.k0;
                    if (wVar != null && wVar.getParent() == null) {
                        WindowManager windowManager = (WindowManager) this.a.H.getSystemService("window");
                        PhotoViewer photoViewer5 = this.a;
                        windowManager.addView(photoViewer5.k0, photoViewer5.h0);
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            }
            this.a.A(false, false);
        }
    }

    public final boolean a() {
        PhotoViewer photoViewer = this.a;
        return photoViewer.v4 && photoViewer.j0 != null;
    }

    @Override // yg8
    public final void b() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.j0.d();
            return;
        }
        aof aofVar = photoViewer.J2;
        if (aofVar != null) {
            aofVar.f0();
        }
    }

    public final void c(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.R4 = -1;
        xo5 xo5Var = photoViewer.l5;
        if (xo5Var != null) {
            xo5Var.a();
            photoViewer.l5 = null;
        }
        photoViewer.n5 = true;
        photoViewer.L1(i);
        photoViewer.n5 = false;
    }

    @Override // yg8
    public final void e0() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.M3) {
            if (PhotoViewer.s9 != null) {
                PhotoViewer.s9.A(false, true);
            }
            af8 af8Var = photoViewer.j0;
            if (af8Var != null && af8Var.f != null) {
                if (a.x) {
                    try {
                        af8Var.getContext().startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                    } catch (Throwable th) {
                        xc4.g(th, true);
                    }
                }
                af8Var.h.setVisibility(0);
                ViewGroup viewGroup = (ViewGroup) af8Var.f.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(af8Var.f);
                }
                af8Var.addView(af8Var.f, 0, f2i.e(-1, -1, 51));
                bh8 bh8Var = af8Var.b.d9;
                if (bh8Var != null) {
                    bh8Var.a(new rn0((byte) 20));
                }
            }
            PhotoViewer.s9 = PhotoViewer.t9;
            PhotoViewer.t9 = null;
            if (photoViewer.j0 == null) {
                photoViewer.O3 = true;
                Bitmap bitmap = photoViewer.F3;
                if (bitmap != null) {
                    bitmap.recycle();
                    photoViewer.F3 = null;
                }
                photoViewer.I3 = true;
            }
            photoViewer.M3 = false;
            View view = photoViewer.H2 ? photoViewer.G2 : photoViewer.F2;
            if (photoViewer.j0 == null && view != null) {
                pm.F2(view);
                view.setVisibility(4);
                photoViewer.C2.addView(view);
            }
            if (a.x) {
                try {
                    photoViewer.H.startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                } catch (Throwable th2) {
                    xc4.g(th2, true);
                }
            }
            if (photoViewer.j0 != null) {
                photoViewer.o6 = 0.0f;
            } else if (view != null) {
                photoViewer.E3 = true;
                z69 v0 = photoViewer.v0(false);
                float f = v0.c / photoViewer.A3.getLayoutParams().width;
                photoViewer.A3.setScaleX(f);
                photoViewer.A3.setScaleY(f);
                photoViewer.A3.setTranslationX(v0.a);
                photoViewer.A3.setTranslationY(v0.b);
                view.setScaleX(f);
                view.setScaleY(f);
                view.setTranslationX(v0.a - photoViewer.C2.getX());
                view.setTranslationY(v0.b - photoViewer.C2.getY());
                lf8 lf8Var = photoViewer.I2;
                if (lf8Var != null) {
                    lf8Var.setScaleX(f);
                    photoViewer.I2.setScaleY(f);
                    photoViewer.I2.setTranslationX(view.getTranslationX());
                    photoViewer.I2.setTranslationY(view.getTranslationY());
                }
                photoViewer.a0 = 0.0f;
                he8 he8Var = new he8(photoViewer, f, (byte) 1);
                view.setOutlineProvider(he8Var);
                view.setClipToOutline(true);
                photoViewer.A3.setOutlineProvider(he8Var);
                photoViewer.A3.setClipToOutline(true);
                lf8 lf8Var2 = photoViewer.I2;
                if (lf8Var2 != null) {
                    lf8Var2.setOutlineProvider(he8Var);
                    photoViewer.I2.setClipToOutline(true);
                }
            }
            try {
                photoViewer.e = true;
                photoViewer.f = true;
                ((WindowManager) photoViewer.H.getSystemService("window")).addView(photoViewer.k0, photoViewer.h0);
                Activity activity = photoViewer.H;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).d1.add(photoViewer.w1);
                }
                rf8 rf8Var = photoViewer.f5;
                if (rf8Var != null && !rf8Var.s) {
                    rf8Var.a.t0(false, false);
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
            if (photoViewer.H2) {
                m64 m64Var = photoViewer.J2.d;
                if (m64Var != null) {
                    m64Var.v1(null);
                }
                photoViewer.J2.y0(photoViewer.G2);
                photoViewer.G2.setVisibility(4);
                photoViewer.J3 = (byte) 2;
                photoViewer.I3 = false;
                photoViewer.i0.invalidate();
            }
            photoViewer.y3 = 4;
        }
    }

    @Override // yg8
    public final void f(long j) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.j0.h(j);
            return;
        }
        aof aofVar = photoViewer.J2;
        if (aofVar != null) {
            aofVar.o0(j);
        }
    }

    @Override // yg8
    public final int f0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getEmbedHeight();
        }
        qe8 qe8Var = photoViewer.C2;
        if (qe8Var == null || qe8Var.getAspectRatio() <= 0.0f) {
            return photoViewer.Z;
        }
        return 1000;
    }

    @Override // yg8
    public final ko9 g0() {
        return null;
    }

    @Override // yg8
    public final long getDuration() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getVideoDuration();
        }
        aof aofVar = photoViewer.J2;
        if (aofVar != null) {
            return aofVar.U();
        }
        return 0L;
    }

    @Override // yg8
    public final float h0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getBufferedPosition();
        }
        aof aofVar = photoViewer.J2;
        return (aofVar == null || aofVar.U() <= 0) ? photoViewer.e9 : Math.max(photoViewer.e9, photoViewer.J2.J() / photoViewer.J2.U());
    }

    @Override // yg8
    public final boolean j() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.K;
        }
        aof aofVar = photoViewer.J2;
        return aofVar != null && aofVar.c0();
    }

    @Override // yg8
    public final void k() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.j0.e();
            return;
        }
        aof aofVar = photoViewer.J2;
        if (aofVar != null) {
            aofVar.g0();
        }
    }

    @Override // yg8
    public final long l() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getCurrentPosition();
        }
        aof aofVar = photoViewer.J2;
        if (aofVar != null) {
            return aofVar.S();
        }
        return 0L;
    }

    @Override // yg8
    public final void l0(Canvas canvas, int i, int i2) {
        this.a.e4.draw(canvas, i, i2);
    }

    @Override // yg8
    public final boolean p0() {
        return false;
    }

    @Override // yg8
    public final int r() {
        return 0;
    }

    @Override // yg8
    public final boolean r0() {
        return true;
    }

    @Override // yg8
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        PhotoViewer photoViewer = this.a;
        photoViewer.f9 = false;
        try {
            w wVar = photoViewer.k0;
            if (wVar != null && wVar.getParent() == null) {
                ((WindowManager) photoViewer.H.getSystemService("window")).addView(photoViewer.k0, photoViewer.h0);
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        boolean z = photoViewer.H2;
        aof aofVar = photoViewer.J2;
        if (z) {
            if (aofVar != null) {
                aofVar.z0(null);
                photoViewer.J2.y0(photoViewer.G2);
            }
            surfaceTexture.release();
            return;
        }
        if (aofVar != null) {
            aofVar.z0(null);
        }
        surfaceTexture.release();
        TextureView textureView = photoViewer.F2;
        if (textureView == null || photoViewer.C2 == null) {
            return;
        }
        pm.F2(textureView);
        photoViewer.C2.addView(photoViewer.F2, 0, f2i.e(-1, -1, 17));
        aof aofVar2 = photoViewer.J2;
        if (aofVar2 != null) {
            aofVar2.z0(photoViewer.F2);
            if (bitmap == null || photoViewer.J2.c0() || photoViewer.A3 == null || photoViewer.C2 == null) {
                return;
            }
            Bitmap bitmap2 = photoViewer.F3;
            if (bitmap2 != null && bitmap2 != bitmap) {
                bitmap2.recycle();
            }
            photoViewer.F3 = bitmap;
            photoViewer.g9 = true;
            photoViewer.A3.setScaleX(1.0f);
            photoViewer.A3.setScaleY(1.0f);
            photoViewer.A3.setTranslationX(photoViewer.C2.getX());
            photoViewer.A3.setTranslationY(photoViewer.C2.getY());
            photoViewer.A3.setImageBitmap(bitmap);
            photoViewer.A3.setVisibility(0);
        }
    }

    @Override // yg8
    public final boolean s0() {
        return !a() || this.a.j0.y;
    }

    @Override // yg8
    public final boolean u() {
        return false;
    }

    @Override // yg8
    public final boolean v() {
        if (!a()) {
            return true;
        }
        af8 af8Var = this.a.j0;
        return (af8Var.y && "inapp".equals((String) rd7.w1(af8Var.a).r4.a1.g)) ? false : true;
    }

    @Override // yg8
    public final boolean y(boolean z, float f, ty9 ty9Var) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.f4.startRewind(photoViewer.j0, z, f, photoViewer.x1, ty9Var);
            return true;
        }
        aof aofVar = photoViewer.J2;
        if (aofVar == null) {
            return false;
        }
        photoViewer.f4.startRewind(aofVar, z, f, photoViewer.x1, ty9Var);
        return true;
    }

    @Override // yg8
    public final boolean z() {
        return this.a.f4.rewinding;
    }

    @Override // yg8
    public final void E(View view) {
    }

    @Override // yg8
    public final void G(View view) {
    }

    @Override // yg8
    public final void a0(View view) {
    }

    @Override // yg8
    public final void p(View view) {
    }

    @Override // yg8
    public final void v0(int i) {
    }

    @Override // yg8
    public final void j0(int i, ArrayList arrayList) {
    }
}
