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
import org.telegram.ui.z;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zq8 implements q7, eu8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ zq8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // eu8
    public final boolean A() {
        return this.a.f4.rewinding;
    }

    @Override // eu8
    public final boolean D0() {
        return true;
    }

    @Override // eu8
    public final void E(Rect rect) {
        us8 us8Var;
        PhotoViewer photoViewer = this.a;
        RectF rectF = photoViewer.d9;
        if (!photoViewer.e9 || (us8Var = photoViewer.i0) == null || !us8Var.isAttachedToWindow()) {
            rect.setEmpty();
            return;
        }
        photoViewer.i0.getLocationOnScreen(new int[2]);
        rect.set(Math.round(rectF.left + r1[0]), Math.round(rectF.top + r1[1]), Math.round(rectF.right + r1[0]), Math.round(rectF.bottom + r1[1]));
    }

    @Override // eu8
    public final View F(LaunchActivity launchActivity) {
        return null;
    }

    @Override // eu8
    public final boolean G0() {
        return !a() || this.a.j0.y;
    }

    @Override // eu8
    public final boolean H() {
        return false;
    }

    @Override // eu8
    public final View J() {
        if (a()) {
            return this.a.j0.getWebView();
        }
        return null;
    }

    @Override // eu8
    public final boolean L() {
        z zVar;
        PhotoViewer photoViewer = PhotoViewer.o9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer != photoViewer2 || !photoViewer2.e || photoViewer2.M3 || photoViewer2.b9 || (zVar = photoViewer2.k0) == null || zVar.getParent() == null) {
            return false;
        }
        PhotoViewer photoViewer3 = this.a;
        return !photoViewer3.E3 && photoViewer3.p4 == 0;
    }

    @Override // eu8
    public final void M(iu8 iu8Var) {
        PhotoViewer photoViewer = this.a;
        photoViewer.b9 = true;
        if (photoViewer.H2) {
            cke ckeVar = photoViewer.J2;
            if (ckeVar != null) {
                ckeVar.y0(null);
                photoViewer.J2.z0(null);
                photoViewer.J2.z0(iu8Var);
            }
        } else if (photoViewer.F2 != null) {
            cke ckeVar2 = photoViewer.J2;
            if (ckeVar2 != null) {
                ckeVar2.z0(null);
            }
            an.F2(photoViewer.F2);
            cke ckeVar3 = photoViewer.J2;
            if (ckeVar3 != null) {
                ckeVar3.z0(iu8Var);
            }
        }
        try {
            z zVar = photoViewer.k0;
            if (zVar == null || zVar.getParent() == null) {
                return;
            }
            ((WindowManager) photoViewer.H.getSystemService("window")).removeViewImmediate(photoViewer.k0);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // eu8
    public final int N() {
        return 0;
    }

    @Override // eu8
    public final void P() {
        this.a.f4.cancelRewind();
    }

    @Override // eu8
    public final int R() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getEmbedWidth();
        }
        xr8 xr8Var = photoViewer.C2;
        return (xr8Var == null || xr8Var.getAspectRatio() <= 0.0f) ? photoViewer.Y : Math.round(photoViewer.C2.getAspectRatio() * 1000.0f);
    }

    @Override // eu8
    public final void S(float f) {
        this.a.f4.setX(f);
    }

    @Override // eu8
    public final boolean U() {
        PhotoViewer photoViewer = this.a;
        return photoViewer.v2 && g() && !photoViewer.v4;
    }

    @Override // eu8
    public final boolean V() {
        return false;
    }

    @Override // eu8
    public final zv8 X() {
        cke ckeVar;
        if (a() || (ckeVar = this.a.J2) == null) {
            return null;
        }
        return ckeVar.d;
    }

    public final boolean a() {
        PhotoViewer photoViewer = this.a;
        return photoViewer.v4 && photoViewer.j0 != null;
    }

    @Override // eu8
    public final boolean a0() {
        return false;
    }

    @Override // eu8
    public final void b() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.j0.e();
            return;
        }
        cke ckeVar = photoViewer.J2;
        if (ckeVar != null) {
            ckeVar.f0();
        }
    }

    @Override // eu8
    public final void c(long j) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.j0.i(j);
            return;
        }
        cke ckeVar = photoViewer.J2;
        if (ckeVar != null) {
            ckeVar.o0(j);
        }
    }

    @Override // q7
    public final void d() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o3 && photoViewer.S3) {
            photoViewer.B1();
        }
    }

    @Override // eu8
    public final void e0() {
        this.a.Z8 = null;
        PhotoViewer photoViewer = PhotoViewer.p9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2) {
            photoViewer2.L();
            MediaController.x().D0();
            return;
        }
        PhotoViewer photoViewer3 = PhotoViewer.o9;
        PhotoViewer photoViewer4 = this.a;
        if (photoViewer3 == photoViewer4) {
            if (photoViewer4.b9) {
                photoViewer4.b9 = false;
                try {
                    z zVar = photoViewer4.k0;
                    if (zVar != null && zVar.getParent() == null) {
                        WindowManager windowManager = (WindowManager) this.a.H.getSystemService("window");
                        PhotoViewer photoViewer5 = this.a;
                        windowManager.addView(photoViewer5.k0, photoViewer5.h0);
                    }
                } catch (Exception e) {
                    lk4.g(e, true);
                }
            }
            this.a.B(false, false);
        }
    }

    @Override // q7
    public final void f() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o3 && photoViewer.S3) {
            an.r(photoViewer.B2);
        }
    }

    @Override // eu8
    public final boolean g() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.K;
        }
        cke ckeVar = photoViewer.J2;
        return ckeVar != null && ckeVar.c0();
    }

    @Override // eu8
    public final long getDuration() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getVideoDuration();
        }
        cke ckeVar = photoViewer.J2;
        if (ckeVar != null) {
            return ckeVar.U();
        }
        return 0L;
    }

    @Override // eu8
    public final void i() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.j0.f();
            return;
        }
        cke ckeVar = photoViewer.J2;
        if (ckeVar != null) {
            ckeVar.g0();
        }
    }

    @Override // eu8
    public final long j() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getCurrentPosition();
        }
        cke ckeVar = photoViewer.J2;
        if (ckeVar != null) {
            return ckeVar.S();
        }
        return 0L;
    }

    @Override // eu8
    public final int p() {
        return 0;
    }

    @Override // eu8
    public final void p0() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.M3) {
            if (PhotoViewer.o9 != null) {
                PhotoViewer.o9.B(false, true);
            }
            hs8 hs8Var = photoViewer.j0;
            if (hs8Var != null && hs8Var.f != null) {
                if (a.x) {
                    try {
                        hs8Var.getContext().startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                    } catch (Throwable th) {
                        lk4.g(th, true);
                    }
                }
                hs8Var.h.setVisibility(0);
                ViewGroup viewGroup = (ViewGroup) hs8Var.f.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(hs8Var.f);
                }
                hs8Var.addView(hs8Var.f, 0, hyg.e(-1, -1, 51));
                hu8 hu8Var = hs8Var.b.Z8;
                if (hu8Var != null) {
                    hu8Var.a(new wo0((byte) 19));
                }
            }
            PhotoViewer.o9 = PhotoViewer.p9;
            PhotoViewer.p9 = null;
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
                an.F2(view);
                view.setVisibility(4);
                photoViewer.C2.addView(view);
            }
            if (a.x) {
                try {
                    photoViewer.H.startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                } catch (Throwable th2) {
                    lk4.g(th2, true);
                }
            }
            if (photoViewer.j0 != null) {
                photoViewer.o6 = 0.0f;
            } else if (view != null) {
                photoViewer.E3 = true;
                nm9 v0 = photoViewer.v0(false);
                float f = v0.c / photoViewer.A3.getLayoutParams().width;
                photoViewer.A3.setScaleX(f);
                photoViewer.A3.setScaleY(f);
                photoViewer.A3.setTranslationX(v0.a);
                photoViewer.A3.setTranslationY(v0.b);
                view.setScaleX(f);
                view.setScaleY(f);
                view.setTranslationX(v0.a - photoViewer.C2.getX());
                view.setTranslationY(v0.b - photoViewer.C2.getY());
                ts8 ts8Var = photoViewer.I2;
                if (ts8Var != null) {
                    ts8Var.setScaleX(f);
                    photoViewer.I2.setScaleY(f);
                    photoViewer.I2.setTranslationX(view.getTranslationX());
                    photoViewer.I2.setTranslationY(view.getTranslationY());
                }
                photoViewer.a0 = 0.0f;
                nr8 nr8Var = new nr8(photoViewer, f, (byte) 1);
                view.setOutlineProvider(nr8Var);
                view.setClipToOutline(true);
                photoViewer.A3.setOutlineProvider(nr8Var);
                photoViewer.A3.setClipToOutline(true);
                ts8 ts8Var2 = photoViewer.I2;
                if (ts8Var2 != null) {
                    ts8Var2.setOutlineProvider(nr8Var);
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
                zs8 zs8Var = photoViewer.f5;
                if (zs8Var != null && !zs8Var.s) {
                    zs8Var.a.u0(false, false);
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
            if (photoViewer.H2) {
                sd4 sd4Var = photoViewer.J2.d;
                if (sd4Var != null) {
                    sd4Var.v1(null);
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

    @Override // eu8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        PhotoViewer photoViewer = this.a;
        photoViewer.b9 = false;
        try {
            z zVar = photoViewer.k0;
            if (zVar != null && zVar.getParent() == null) {
                ((WindowManager) photoViewer.H.getSystemService("window")).addView(photoViewer.k0, photoViewer.h0);
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
        boolean z = photoViewer.H2;
        cke ckeVar = photoViewer.J2;
        if (z) {
            if (ckeVar != null) {
                ckeVar.z0(null);
                photoViewer.J2.y0(photoViewer.G2);
            }
            surfaceTexture.release();
            return;
        }
        if (ckeVar != null) {
            ckeVar.z0(null);
        }
        surfaceTexture.release();
        TextureView textureView = photoViewer.F2;
        if (textureView == null || photoViewer.C2 == null) {
            return;
        }
        an.F2(textureView);
        photoViewer.C2.addView(photoViewer.F2, 0, hyg.e(-1, -1, 17));
        cke ckeVar2 = photoViewer.J2;
        if (ckeVar2 != null) {
            ckeVar2.z0(photoViewer.F2);
            if (bitmap == null || photoViewer.J2.c0() || photoViewer.A3 == null || photoViewer.C2 == null) {
                return;
            }
            Bitmap bitmap2 = photoViewer.F3;
            if (bitmap2 != null && bitmap2 != bitmap) {
                bitmap2.recycle();
            }
            photoViewer.F3 = bitmap;
            photoViewer.c9 = true;
            photoViewer.A3.setScaleX(1.0f);
            photoViewer.A3.setScaleY(1.0f);
            photoViewer.A3.setTranslationX(photoViewer.C2.getX());
            photoViewer.A3.setTranslationY(photoViewer.C2.getY());
            photoViewer.A3.setImageBitmap(bitmap);
            photoViewer.A3.setVisibility(0);
        }
    }

    @Override // eu8
    public final int q0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getEmbedHeight();
        }
        xr8 xr8Var = photoViewer.C2;
        if (xr8Var == null || xr8Var.getAspectRatio() <= 0.0f) {
            return photoViewer.Z;
        }
        return 1000;
    }

    @Override // eu8
    public final h5a r0() {
        return null;
    }

    @Override // eu8
    public final boolean t() {
        return false;
    }

    @Override // eu8
    public final float t0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getBufferedPosition();
        }
        cke ckeVar = photoViewer.J2;
        return (ckeVar == null || ckeVar.U() <= 0) ? photoViewer.a9 : Math.max(photoViewer.a9, photoViewer.J2.J() / photoViewer.J2.U());
    }

    @Override // eu8
    public final void x0(Canvas canvas, int i, int i2) {
        this.a.e4.draw(canvas, i, i2);
    }

    @Override // eu8
    public final boolean y() {
        return (a() && this.a.j0.c()) ? false : true;
    }

    @Override // eu8
    public final boolean z(boolean z, float f, ega egaVar) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.f4.startRewind(photoViewer.j0, z, f, photoViewer.x1, egaVar);
            return true;
        }
        cke ckeVar = photoViewer.J2;
        if (ckeVar == null) {
            return false;
        }
        photoViewer.f4.startRewind(ckeVar, z, f, photoViewer.x1, egaVar);
        return true;
    }

    @Override // eu8
    public final boolean z0() {
        return false;
    }

    @Override // eu8
    public final void G(View view) {
    }

    @Override // eu8
    public final void H0(int i) {
    }

    @Override // eu8
    public final void I(View view) {
    }

    @Override // eu8
    public final void i0(View view) {
    }

    @Override // eu8
    public final void m(View view) {
    }

    @Override // eu8
    public final void w0(int i, ArrayList arrayList) {
    }
}
