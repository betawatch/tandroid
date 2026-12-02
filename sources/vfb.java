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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class vfb implements la9 {
    public final /* synthetic */ vgb a;

    public vfb(vgb vgbVar) {
        this.a = vgbVar;
    }

    public final void a() {
        ddb a;
        vgb vgbVar = this.a;
        ArrayList<ddb> content = vgbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            vgbVar.L1 = a;
        } else {
            a = ddb.a(vgbVar.B0.getLayout(), vgbVar.B0.getContent());
            vgbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        vgbVar.P1 = i;
        sfb sfbVar = vgbVar.R0;
        if (sfbVar != null) {
            sfbVar.a(i);
        }
        bfb.a(vgbVar.c, vgbVar.L1);
        vgbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        vgb vgbVar = this.a;
        agb agbVar = vgbVar.C0;
        if (agbVar == null || vgbVar.T1 || vgbVar.Q1 || !agbVar.isInited()) {
            return;
        }
        vgb vgbVar2 = this.a;
        if (vgbVar2.g0 == 0) {
            kj5 kj5Var = vgbVar2.n1;
            if (kj5Var != null) {
                kj5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                vgb vgbVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) vgbVar3.v2.get(vgbVar3.u2)).commit();
            }
            this.a.C0.switchCamera();
            fg7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            pm4 pm4Var = this.a.s;
            if (q0) {
                pm4Var.c(null);
            } else {
                pm4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        vgb vgbVar = this.a;
        if (vgbVar.g0 != 0 || vgbVar.Q1 || vgbVar.R1) {
            return;
        }
        Activity activity = vgbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, or7.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, or7.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            vgbVar.d(true);
        }
    }

    public final void d() {
        agb agbVar;
        vgb vgbVar = this.a;
        if (vgbVar.Q1 || vgbVar.T1 || vgbVar.g0 != 0 || (agbVar = vgbVar.C0) == null || !agbVar.isInited()) {
            return;
        }
        vgbVar.X0.f(true);
        File file = vgbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            vgbVar.H1 = null;
        }
        uc1 uc1Var = vgbVar.D0;
        if (uc1Var != null) {
            uc1Var.g(true);
        }
        vgbVar.H1 = ddb.w(vgbVar.c, "jpg");
        vgbVar.Q1 = true;
        vgbVar.n();
        byte b = 0;
        vgbVar.d2 = false;
        if (vgbVar.C0.isFrontface() && vgbVar.u2 == 1) {
            vgbVar.o();
        }
        if (!vgbVar.q0()) {
            h(null);
            return;
        }
        pm4 pm4Var = vgbVar.s;
        lm9 lm9Var = new lm9(this, (byte) 18);
        pm4Var.h(pm4Var.p);
        pm4Var.e(1.0f, 320L, new km4(pm4Var, lm9Var, b));
    }

    public final void e(boolean z) {
        vgb vgbVar = this.a;
        if (vgbVar.S1 || !vgbVar.R1) {
            return;
        }
        vgbVar.S1 = true;
        gl.e3(new tfb(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        agb agbVar;
        vgb vgbVar = this.a;
        if (vgbVar.R1 || vgbVar.S1 || vgbVar.T1 || vgbVar.g0 != 0 || (agbVar = vgbVar.C0) == null || agbVar.getCameraSession() == null) {
            return;
        }
        kj5 kj5Var = vgbVar.m1;
        if (kj5Var != null) {
            kj5Var.f(true);
        }
        kj5 kj5Var2 = vgbVar.n1;
        if (kj5Var2 != null) {
            kj5Var2.f(true);
        }
        vgbVar.X0.f(true);
        vgbVar.R1 = true;
        uc1 uc1Var = vgbVar.D0;
        if (uc1Var != null) {
            uc1Var.g(true);
        }
        File file = vgbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            vgbVar.H1 = null;
        }
        vgbVar.H1 = ddb.w(vgbVar.c, "mp4");
        vgbVar.n();
        vgbVar.d2 = false;
        if (vgbVar.C0.isFrontface() && vgbVar.u2 == 1) {
            vgbVar.o();
        }
        if (vgbVar.q0()) {
            vgbVar.s.c(new ufb(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        vgb vgbVar = this.a;
        if (vgbVar.C0 != null) {
            CameraController.getInstance().recordVideo(vgbVar.C0.getCameraSessionObject(), vgbVar.H1, false, new ioa(this, (byte) 20), new ufb(this, runnable, z), vgbVar.C0, true);
            if (vgbVar.P1 != 1) {
                vgbVar.P1 = 1;
                vgbVar.J0.a(false, true);
                vgbVar.i0(vgbVar.P1 == 1, true);
                vgbVar.R0.a(vgbVar.P1);
                ma9 ma9Var = vgbVar.P0;
                boolean z2 = vgbVar.P1 == 1;
                ma9Var.o0 = -1.0f;
                ma9Var.p0 = z2;
                ma9Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(vhc vhcVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        vgb vgbVar = this.a;
        int i = vgbVar.c;
        byte b = 1;
        if (!vgbVar.q0()) {
            vgbVar.C0.startTakePictureAnimation(true);
        }
        if ((vgbVar.C0.isDual() && TextUtils.equals(vgbVar.C0.getCameraSession().getCurrentFlashMode(), "off")) || vgbVar.B0.i()) {
            if (!vgbVar.B0.i()) {
                vgbVar.C0.pauseAsTakingPicture();
            }
            Bitmap bitmap = vgbVar.C0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(vgbVar.H1.getAbsoluteFile());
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
                zd4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            uc1 uc1Var = vgbVar.D0;
            if (uc1Var != null) {
                uc1Var.g(true);
            }
            vgbVar.Q1 = CameraController.getInstance().takePicture(vgbVar.H1, true, vgbVar.C0.getCameraSessionObject(), new zv9(this, vhcVar, (byte) 16));
            return;
        }
        vgbVar.Q1 = false;
        uc1 uc1Var2 = vgbVar.D0;
        if (uc1Var2 != null) {
            uc1Var2.g(false);
        }
        ddb m = ddb.m(vgbVar.H1, 0);
        m.J0 = vgbVar.w0;
        m.K0 = vgbVar.x0;
        if (!vgbVar.B0.i()) {
            vgbVar.L1 = m;
            bfb.a(i, m);
            vgbVar.M1 = false;
            if (vhcVar != null) {
                vhcVar.a(new tfb(this, b));
                return;
            } else {
                vgbVar.J(1, true);
                return;
            }
        }
        vgbVar.H1 = null;
        if (vgbVar.B0.l(m)) {
            ddb a = ddb.a(vgbVar.B0.getLayout(), vgbVar.B0.getContent());
            vgbVar.L1 = a;
            bfb.a(i, a);
            vgbVar.M1 = false;
            if (vhcVar != null) {
                vhcVar.a(null);
            }
        } else if (vhcVar != null) {
            vhcVar.a(null);
        }
        vgbVar.m0(true);
    }
}
