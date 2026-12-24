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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class xmb implements sg9 {
    public final /* synthetic */ xnb a;

    public xmb(xnb xnbVar) {
        this.a = xnbVar;
    }

    public final void a() {
        hkb a;
        xnb xnbVar = this.a;
        ArrayList<hkb> content = xnbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            xnbVar.L1 = a;
        } else {
            a = hkb.a(xnbVar.B0.getLayout(), xnbVar.B0.getContent());
            xnbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        xnbVar.P1 = i;
        umb umbVar = xnbVar.R0;
        if (umbVar != null) {
            umbVar.a(i);
        }
        dmb.a(xnbVar.c, xnbVar.L1);
        xnbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        xnb xnbVar = this.a;
        cnb cnbVar = xnbVar.C0;
        if (cnbVar == null || xnbVar.T1 || xnbVar.Q1 || !cnbVar.isInited()) {
            return;
        }
        xnb xnbVar2 = this.a;
        if (xnbVar2.g0 == 0) {
            in5 in5Var = xnbVar2.n1;
            if (in5Var != null) {
                in5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                xnb xnbVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) xnbVar3.v2.get(xnbVar3.u2)).commit();
            }
            this.a.C0.switchCamera();
            pk7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            no4 no4Var = this.a.s;
            if (q0) {
                no4Var.c(null);
            } else {
                no4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        xnb xnbVar = this.a;
        if (xnbVar.g0 != 0 || xnbVar.Q1 || xnbVar.R1) {
            return;
        }
        Activity activity = xnbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, xw7.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, xw7.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            xnbVar.d(true);
        }
    }

    public final void d() {
        cnb cnbVar;
        xnb xnbVar = this.a;
        if (xnbVar.Q1 || xnbVar.T1 || xnbVar.g0 != 0 || (cnbVar = xnbVar.C0) == null || !cnbVar.isInited()) {
            return;
        }
        xnbVar.X0.f(true);
        File file = xnbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            xnbVar.H1 = null;
        }
        rd1 rd1Var = xnbVar.D0;
        if (rd1Var != null) {
            rd1Var.g(true);
        }
        xnbVar.H1 = hkb.w(xnbVar.c, "jpg");
        xnbVar.Q1 = true;
        xnbVar.n();
        byte b = 0;
        xnbVar.d2 = false;
        if (xnbVar.C0.isFrontface() && xnbVar.u2 == 1) {
            xnbVar.o();
        }
        if (!xnbVar.q0()) {
            h(null);
            return;
        }
        no4 no4Var = xnbVar.s;
        gr9 gr9Var = new gr9(this, (byte) 23);
        no4Var.h(no4Var.p);
        no4Var.e(1.0f, 320L, new io4(no4Var, gr9Var, b));
    }

    public final void e(boolean z) {
        xnb xnbVar = this.a;
        if (xnbVar.S1 || !xnbVar.R1) {
            return;
        }
        xnbVar.S1 = true;
        bm.h3(new vmb(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        cnb cnbVar;
        xnb xnbVar = this.a;
        if (xnbVar.R1 || xnbVar.S1 || xnbVar.T1 || xnbVar.g0 != 0 || (cnbVar = xnbVar.C0) == null || cnbVar.getCameraSession() == null) {
            return;
        }
        in5 in5Var = xnbVar.m1;
        if (in5Var != null) {
            in5Var.f(true);
        }
        in5 in5Var2 = xnbVar.n1;
        if (in5Var2 != null) {
            in5Var2.f(true);
        }
        xnbVar.X0.f(true);
        xnbVar.R1 = true;
        rd1 rd1Var = xnbVar.D0;
        if (rd1Var != null) {
            rd1Var.g(true);
        }
        File file = xnbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            xnbVar.H1 = null;
        }
        xnbVar.H1 = hkb.w(xnbVar.c, "mp4");
        xnbVar.n();
        xnbVar.d2 = false;
        if (xnbVar.C0.isFrontface() && xnbVar.u2 == 1) {
            xnbVar.o();
        }
        if (xnbVar.q0()) {
            xnbVar.s.c(new wmb(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        xnb xnbVar = this.a;
        if (xnbVar.C0 != null) {
            CameraController.getInstance().recordVideo(xnbVar.C0.getCameraSessionObject(), xnbVar.H1, false, new eea(this, (byte) 25), new wmb(this, runnable, z), xnbVar.C0, true);
            if (xnbVar.P1 != 1) {
                xnbVar.P1 = 1;
                xnbVar.J0.a(false, true);
                xnbVar.i0(xnbVar.P1 == 1, true);
                xnbVar.R0.a(xnbVar.P1);
                tg9 tg9Var = xnbVar.P0;
                boolean z2 = xnbVar.P1 == 1;
                tg9Var.o0 = -1.0f;
                tg9Var.p0 = z2;
                tg9Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(cqc cqcVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        xnb xnbVar = this.a;
        int i = xnbVar.c;
        byte b = 1;
        if (!xnbVar.q0()) {
            xnbVar.C0.startTakePictureAnimation(true);
        }
        if ((xnbVar.C0.isDual() && TextUtils.equals(xnbVar.C0.getCameraSession().getCurrentFlashMode(), "off")) || xnbVar.B0.i()) {
            if (!xnbVar.B0.i()) {
                xnbVar.C0.pauseAsTakingPicture();
            }
            Bitmap bitmap = xnbVar.C0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(xnbVar.H1.getAbsoluteFile());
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
                zf4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            rd1 rd1Var = xnbVar.D0;
            if (rd1Var != null) {
                rd1Var.g(true);
            }
            xnbVar.Q1 = CameraController.getInstance().takePicture(xnbVar.H1, true, xnbVar.C0.getCameraSessionObject(), new co9(this, cqcVar, (byte) 24));
            return;
        }
        xnbVar.Q1 = false;
        rd1 rd1Var2 = xnbVar.D0;
        if (rd1Var2 != null) {
            rd1Var2.g(false);
        }
        hkb m = hkb.m(xnbVar.H1, 0);
        m.J0 = xnbVar.w0;
        m.K0 = xnbVar.x0;
        if (!xnbVar.B0.i()) {
            xnbVar.L1 = m;
            dmb.a(i, m);
            xnbVar.M1 = false;
            if (cqcVar != null) {
                cqcVar.a(new vmb(this, b));
                return;
            } else {
                xnbVar.J(1, true);
                return;
            }
        }
        xnbVar.H1 = null;
        if (xnbVar.B0.l(m)) {
            hkb a = hkb.a(xnbVar.B0.getLayout(), xnbVar.B0.getContent());
            xnbVar.L1 = a;
            dmb.a(i, a);
            xnbVar.M1 = false;
            if (cqcVar != null) {
                cqcVar.a(null);
            }
        } else if (cqcVar != null) {
            cqcVar.a(null);
        }
        xnbVar.m0(true);
    }
}
