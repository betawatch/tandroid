// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class xib implements ce9 {
    public final /* synthetic */ xjb a;

    public xib(xjb xjbVar) {
        this.a = xjbVar;
    }

    public final void a() {
        kgb a;
        xjb xjbVar = this.a;
        ArrayList<kgb> content = xjbVar.E0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            xjbVar.O1 = a;
        } else {
            a = kgb.a(xjbVar.E0.getLayout(), xjbVar.E0.getContent());
            xjbVar.O1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        xjbVar.S1 = i;
        uib uibVar = xjbVar.U0;
        if (uibVar != null) {
            uibVar.a(i);
        }
        fb1.a(xjbVar.c, xjbVar.O1);
        xjbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        xjb xjbVar = this.a;
        cjb cjbVar = xjbVar.F0;
        if (cjbVar == null || xjbVar.W1 || xjbVar.T1 || !cjbVar.isInited()) {
            return;
        }
        xjb xjbVar2 = this.a;
        if (xjbVar2.j0 == 0) {
            ym5 ym5Var = xjbVar2.q1;
            if (ym5Var != null) {
                ym5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.y2) != null && !arrayList.isEmpty()) {
                xjb xjbVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) xjbVar3.y2.get(xjbVar3.x2)).commit();
            }
            this.a.F0.switchCamera();
            gj7.g1().edit().putBoolean("stories_camera", this.a.F0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            ip4 ip4Var = this.a.s;
            if (q0) {
                ip4Var.c(null);
            } else {
                ip4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        xjb xjbVar = this.a;
        if (xjbVar.j0 != 0 || xjbVar.T1 || xjbVar.U1) {
            return;
        }
        Activity activity = xjbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, yv7.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, yv7.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            xjbVar.d(true);
        }
    }

    public final void d() {
        cjb cjbVar;
        xjb xjbVar = this.a;
        if (xjbVar.T1 || xjbVar.W1 || xjbVar.j0 != 0 || (cjbVar = xjbVar.F0) == null || !cjbVar.isInited()) {
            return;
        }
        xjbVar.a1.f(true);
        File file = xjbVar.K1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            xjbVar.K1 = null;
        }
        wd1 wd1Var = xjbVar.G0;
        if (wd1Var != null) {
            wd1Var.g(true);
        }
        xjbVar.K1 = kgb.w(xjbVar.c, "jpg");
        xjbVar.T1 = true;
        xjbVar.n();
        byte b = 0;
        xjbVar.g2 = false;
        if (xjbVar.F0.isFrontface() && xjbVar.x2 == 1) {
            xjbVar.o();
        }
        if (!xjbVar.q0()) {
            h(null);
            return;
        }
        ip4 ip4Var = xjbVar.s;
        mo9 mo9Var = new mo9(this, (byte) 22);
        ip4Var.h(ip4Var.p);
        ip4Var.e(1.0f, 320L, new dp4(ip4Var, mo9Var, b));
    }

    public final void e(boolean z) {
        xjb xjbVar = this.a;
        if (xjbVar.V1 || !xjbVar.U1) {
            return;
        }
        xjbVar.V1 = true;
        nm.i3(new vib(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        cjb cjbVar;
        xjb xjbVar = this.a;
        if (xjbVar.U1 || xjbVar.V1 || xjbVar.W1 || xjbVar.j0 != 0 || (cjbVar = xjbVar.F0) == null || cjbVar.getCameraSession() == null) {
            return;
        }
        ym5 ym5Var = xjbVar.p1;
        if (ym5Var != null) {
            ym5Var.f(true);
        }
        ym5 ym5Var2 = xjbVar.q1;
        if (ym5Var2 != null) {
            ym5Var2.f(true);
        }
        xjbVar.a1.f(true);
        xjbVar.U1 = true;
        wd1 wd1Var = xjbVar.G0;
        if (wd1Var != null) {
            wd1Var.g(true);
        }
        File file = xjbVar.K1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            xjbVar.K1 = null;
        }
        xjbVar.K1 = kgb.w(xjbVar.c, "mp4");
        xjbVar.n();
        xjbVar.g2 = false;
        if (xjbVar.F0.isFrontface() && xjbVar.x2 == 1) {
            xjbVar.o();
        }
        if (xjbVar.q0()) {
            xjbVar.s.c(new wib(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        xjb xjbVar = this.a;
        if (xjbVar.F0 != null) {
            CameraController.getInstance().recordVideo(xjbVar.F0.getCameraSessionObject(), xjbVar.K1, false, new saa(this, (byte) 26), new wib(this, runnable, z), xjbVar.F0, true);
            if (xjbVar.S1 != 1) {
                xjbVar.S1 = 1;
                xjbVar.M0.a(false, true);
                xjbVar.i0(xjbVar.S1 == 1, true);
                xjbVar.U0.a(xjbVar.S1);
                de9 de9Var = xjbVar.S0;
                boolean z2 = xjbVar.S1 == 1;
                de9Var.r0 = -1.0f;
                de9Var.s0 = z2;
                de9Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(d8f d8fVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        xjb xjbVar = this.a;
        int i = xjbVar.c;
        byte b = 1;
        if (!xjbVar.q0()) {
            xjbVar.F0.startTakePictureAnimation(true);
        }
        if ((xjbVar.F0.isDual() && TextUtils.equals(xjbVar.F0.getCameraSession().getCurrentFlashMode(), "off")) || xjbVar.E0.i()) {
            if (!xjbVar.E0.i()) {
                xjbVar.F0.pauseAsTakingPicture();
            }
            Bitmap bitmap = xjbVar.F0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(xjbVar.K1.getAbsoluteFile());
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                } finally {
                }
            } catch (Exception e) {
                e = e;
                z = false;
            }
            try {
                fileOutputStream.close();
                z = true;
            } catch (Exception e2) {
                e = e2;
                z = true;
                tg4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            wd1 wd1Var = xjbVar.G0;
            if (wd1Var != null) {
                wd1Var.g(true);
            }
            xjbVar.T1 = CameraController.getInstance().takePicture(xjbVar.K1, true, xjbVar.F0.getCameraSessionObject(), new jl9(this, d8fVar, (byte) 24));
            return;
        }
        xjbVar.T1 = false;
        wd1 wd1Var2 = xjbVar.G0;
        if (wd1Var2 != null) {
            wd1Var2.g(false);
        }
        kgb m = kgb.m(xjbVar.K1, 0);
        m.J0 = xjbVar.z0;
        m.K0 = xjbVar.A0;
        if (!xjbVar.E0.i()) {
            xjbVar.O1 = m;
            fb1.a(i, m);
            xjbVar.P1 = false;
            if (d8fVar != null) {
                d8fVar.a(new vib(this, b));
                return;
            } else {
                xjbVar.J(1, true);
                return;
            }
        }
        xjbVar.K1 = null;
        if (xjbVar.E0.l(m)) {
            kgb a = kgb.a(xjbVar.E0.getLayout(), xjbVar.E0.getContent());
            xjbVar.O1 = a;
            fb1.a(i, a);
            xjbVar.P1 = false;
            if (d8fVar != null) {
                d8fVar.a(null);
            }
        } else if (d8fVar != null) {
            d8fVar.a(null);
        }
        xjbVar.m0(true);
    }
}
