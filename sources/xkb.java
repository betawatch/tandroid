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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class xkb implements ve9 {
    public final /* synthetic */ xlb a;

    public xkb(xlb xlbVar) {
        this.a = xlbVar;
    }

    public final void a() {
        gib a;
        xlb xlbVar = this.a;
        ArrayList<gib> content = xlbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            xlbVar.L1 = a;
        } else {
            a = gib.a(xlbVar.B0.getLayout(), xlbVar.B0.getContent());
            xlbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        xlbVar.P1 = i;
        ukb ukbVar = xlbVar.R0;
        if (ukbVar != null) {
            ukbVar.a(i);
        }
        dkb.a(xlbVar.c, xlbVar.L1);
        xlbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        xlb xlbVar = this.a;
        clb clbVar = xlbVar.C0;
        if (clbVar == null || xlbVar.T1 || xlbVar.Q1 || !clbVar.isInited()) {
            return;
        }
        xlb xlbVar2 = this.a;
        if (xlbVar2.g0 == 0) {
            vm5 vm5Var = xlbVar2.n1;
            if (vm5Var != null) {
                vm5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                xlb xlbVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) xlbVar3.v2.get(xlbVar3.u2)).commit();
            }
            this.a.C0.switchCamera();
            mj7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            po4 po4Var = this.a.s;
            if (q0) {
                po4Var.c(null);
            } else {
                po4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        xlb xlbVar = this.a;
        if (xlbVar.g0 != 0 || xlbVar.Q1 || xlbVar.R1) {
            return;
        }
        Activity activity = xlbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, sv7.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, sv7.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            xlbVar.d(true);
        }
    }

    public final void d() {
        clb clbVar;
        xlb xlbVar = this.a;
        if (xlbVar.Q1 || xlbVar.T1 || xlbVar.g0 != 0 || (clbVar = xlbVar.C0) == null || !clbVar.isInited()) {
            return;
        }
        xlbVar.X0.f(true);
        File file = xlbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            xlbVar.H1 = null;
        }
        ud1 ud1Var = xlbVar.D0;
        if (ud1Var != null) {
            ud1Var.h(true);
        }
        xlbVar.H1 = gib.w(xlbVar.c, "jpg");
        xlbVar.Q1 = true;
        xlbVar.n();
        byte b = 0;
        xlbVar.d2 = false;
        if (xlbVar.C0.isFrontface() && xlbVar.u2 == 1) {
            xlbVar.o();
        }
        if (!xlbVar.q0()) {
            h(null);
            return;
        }
        po4 po4Var = xlbVar.s;
        ip9 ip9Var = new ip9(this, (byte) 20);
        po4Var.h(po4Var.p);
        po4Var.e(1.0f, 320L, new ko4(po4Var, ip9Var, b));
    }

    public final void e(boolean z) {
        xlb xlbVar = this.a;
        if (xlbVar.S1 || !xlbVar.R1) {
            return;
        }
        xlbVar.S1 = true;
        bm.g3(new vkb(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        clb clbVar;
        xlb xlbVar = this.a;
        if (xlbVar.R1 || xlbVar.S1 || xlbVar.T1 || xlbVar.g0 != 0 || (clbVar = xlbVar.C0) == null || clbVar.getCameraSession() == null) {
            return;
        }
        vm5 vm5Var = xlbVar.m1;
        if (vm5Var != null) {
            vm5Var.f(true);
        }
        vm5 vm5Var2 = xlbVar.n1;
        if (vm5Var2 != null) {
            vm5Var2.f(true);
        }
        xlbVar.X0.f(true);
        xlbVar.R1 = true;
        ud1 ud1Var = xlbVar.D0;
        if (ud1Var != null) {
            ud1Var.h(true);
        }
        File file = xlbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            xlbVar.H1 = null;
        }
        xlbVar.H1 = gib.w(xlbVar.c, "mp4");
        xlbVar.n();
        xlbVar.d2 = false;
        if (xlbVar.C0.isFrontface() && xlbVar.u2 == 1) {
            xlbVar.o();
        }
        if (xlbVar.q0()) {
            xlbVar.s.c(new wkb(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        xlb xlbVar = this.a;
        if (xlbVar.C0 != null) {
            CameraController.getInstance().recordVideo(xlbVar.C0.getCameraSessionObject(), xlbVar.H1, false, new npa(this, (byte) 21), new wkb(this, runnable, z), xlbVar.C0, true);
            if (xlbVar.P1 != 1) {
                xlbVar.P1 = 1;
                xlbVar.J0.a(false, true);
                xlbVar.i0(xlbVar.P1 == 1, true);
                xlbVar.R0.a(xlbVar.P1);
                we9 we9Var = xlbVar.P0;
                boolean z2 = xlbVar.P1 == 1;
                we9Var.o0 = -1.0f;
                we9Var.p0 = z2;
                we9Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(zmc zmcVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        xlb xlbVar = this.a;
        int i = xlbVar.c;
        byte b = 1;
        if (!xlbVar.q0()) {
            xlbVar.C0.startTakePictureAnimation(true);
        }
        if ((xlbVar.C0.isDual() && TextUtils.equals(xlbVar.C0.getCameraSession().getCurrentFlashMode(), "off")) || xlbVar.B0.i()) {
            if (!xlbVar.B0.i()) {
                xlbVar.C0.pauseAsTakingPicture();
            }
            Bitmap bitmap = xlbVar.C0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(xlbVar.H1.getAbsoluteFile());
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
                cg4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            ud1 ud1Var = xlbVar.D0;
            if (ud1Var != null) {
                ud1Var.h(true);
            }
            xlbVar.Q1 = CameraController.getInstance().takePicture(xlbVar.H1, true, xlbVar.C0.getCameraSessionObject(), new uo9(this, zmcVar, (byte) 19));
            return;
        }
        xlbVar.Q1 = false;
        ud1 ud1Var2 = xlbVar.D0;
        if (ud1Var2 != null) {
            ud1Var2.h(false);
        }
        gib m = gib.m(xlbVar.H1, 0);
        m.J0 = xlbVar.w0;
        m.K0 = xlbVar.x0;
        if (!xlbVar.B0.i()) {
            xlbVar.L1 = m;
            dkb.a(i, m);
            xlbVar.M1 = false;
            if (zmcVar != null) {
                zmcVar.a(new vkb(this, b));
                return;
            } else {
                xlbVar.J(1, true);
                return;
            }
        }
        xlbVar.H1 = null;
        if (xlbVar.B0.l(m)) {
            gib a = gib.a(xlbVar.B0.getLayout(), xlbVar.B0.getContent());
            xlbVar.L1 = a;
            dkb.a(i, a);
            xlbVar.M1 = false;
            if (zmcVar != null) {
                zmcVar.a(null);
            }
        } else if (zmcVar != null) {
            zmcVar.a(null);
        }
        xlbVar.m0(true);
    }
}
