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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class zkb implements xe9 {
    public final /* synthetic */ zlb a;

    public zkb(zlb zlbVar) {
        this.a = zlbVar;
    }

    public final void a() {
        iib a;
        zlb zlbVar = this.a;
        ArrayList<iib> content = zlbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            zlbVar.L1 = a;
        } else {
            a = iib.a(zlbVar.B0.getLayout(), zlbVar.B0.getContent());
            zlbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        zlbVar.P1 = i;
        wkb wkbVar = zlbVar.R0;
        if (wkbVar != null) {
            wkbVar.a(i);
        }
        fkb.a(zlbVar.c, zlbVar.L1);
        zlbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        zlb zlbVar = this.a;
        elb elbVar = zlbVar.C0;
        if (elbVar == null || zlbVar.T1 || zlbVar.Q1 || !elbVar.isInited()) {
            return;
        }
        zlb zlbVar2 = this.a;
        if (zlbVar2.g0 == 0) {
            xm5 xm5Var = zlbVar2.n1;
            if (xm5Var != null) {
                xm5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                zlb zlbVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) zlbVar3.v2.get(zlbVar3.u2)).commit();
            }
            this.a.C0.switchCamera();
            oj7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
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
        zlb zlbVar = this.a;
        if (zlbVar.g0 != 0 || zlbVar.Q1 || zlbVar.R1) {
            return;
        }
        Activity activity = zlbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, uv7.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, uv7.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            zlbVar.d(true);
        }
    }

    public final void d() {
        elb elbVar;
        zlb zlbVar = this.a;
        if (zlbVar.Q1 || zlbVar.T1 || zlbVar.g0 != 0 || (elbVar = zlbVar.C0) == null || !elbVar.isInited()) {
            return;
        }
        zlbVar.X0.f(true);
        File file = zlbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            zlbVar.H1 = null;
        }
        ud1 ud1Var = zlbVar.D0;
        if (ud1Var != null) {
            ud1Var.h(true);
        }
        zlbVar.H1 = iib.w(zlbVar.c, "jpg");
        zlbVar.Q1 = true;
        zlbVar.n();
        byte b = 0;
        zlbVar.d2 = false;
        if (zlbVar.C0.isFrontface() && zlbVar.u2 == 1) {
            zlbVar.o();
        }
        if (!zlbVar.q0()) {
            h(null);
            return;
        }
        po4 po4Var = zlbVar.s;
        kp9 kp9Var = new kp9(this, (byte) 20);
        po4Var.h(po4Var.p);
        po4Var.e(1.0f, 320L, new ko4(po4Var, kp9Var, b));
    }

    public final void e(boolean z) {
        zlb zlbVar = this.a;
        if (zlbVar.S1 || !zlbVar.R1) {
            return;
        }
        zlbVar.S1 = true;
        bm.g3(new xkb(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        elb elbVar;
        zlb zlbVar = this.a;
        if (zlbVar.R1 || zlbVar.S1 || zlbVar.T1 || zlbVar.g0 != 0 || (elbVar = zlbVar.C0) == null || elbVar.getCameraSession() == null) {
            return;
        }
        xm5 xm5Var = zlbVar.m1;
        if (xm5Var != null) {
            xm5Var.f(true);
        }
        xm5 xm5Var2 = zlbVar.n1;
        if (xm5Var2 != null) {
            xm5Var2.f(true);
        }
        zlbVar.X0.f(true);
        zlbVar.R1 = true;
        ud1 ud1Var = zlbVar.D0;
        if (ud1Var != null) {
            ud1Var.h(true);
        }
        File file = zlbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            zlbVar.H1 = null;
        }
        zlbVar.H1 = iib.w(zlbVar.c, "mp4");
        zlbVar.n();
        zlbVar.d2 = false;
        if (zlbVar.C0.isFrontface() && zlbVar.u2 == 1) {
            zlbVar.o();
        }
        if (zlbVar.q0()) {
            zlbVar.s.c(new ykb(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        zlb zlbVar = this.a;
        if (zlbVar.C0 != null) {
            CameraController.getInstance().recordVideo(zlbVar.C0.getCameraSessionObject(), zlbVar.H1, false, new ppa(this, (byte) 21), new ykb(this, runnable, z), zlbVar.C0, true);
            if (zlbVar.P1 != 1) {
                zlbVar.P1 = 1;
                zlbVar.J0.a(false, true);
                zlbVar.i0(zlbVar.P1 == 1, true);
                zlbVar.R0.a(zlbVar.P1);
                ye9 ye9Var = zlbVar.P0;
                boolean z2 = zlbVar.P1 == 1;
                ye9Var.o0 = -1.0f;
                ye9Var.p0 = z2;
                ye9Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(cnc cncVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        zlb zlbVar = this.a;
        int i = zlbVar.c;
        byte b = 1;
        if (!zlbVar.q0()) {
            zlbVar.C0.startTakePictureAnimation(true);
        }
        if ((zlbVar.C0.isDual() && TextUtils.equals(zlbVar.C0.getCameraSession().getCurrentFlashMode(), "off")) || zlbVar.B0.i()) {
            if (!zlbVar.B0.i()) {
                zlbVar.C0.pauseAsTakingPicture();
            }
            Bitmap bitmap = zlbVar.C0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(zlbVar.H1.getAbsoluteFile());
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
            ud1 ud1Var = zlbVar.D0;
            if (ud1Var != null) {
                ud1Var.h(true);
            }
            zlbVar.Q1 = CameraController.getInstance().takePicture(zlbVar.H1, true, zlbVar.C0.getCameraSessionObject(), new wo9(this, cncVar, (byte) 19));
            return;
        }
        zlbVar.Q1 = false;
        ud1 ud1Var2 = zlbVar.D0;
        if (ud1Var2 != null) {
            ud1Var2.h(false);
        }
        iib m = iib.m(zlbVar.H1, 0);
        m.J0 = zlbVar.w0;
        m.K0 = zlbVar.x0;
        if (!zlbVar.B0.i()) {
            zlbVar.L1 = m;
            fkb.a(i, m);
            zlbVar.M1 = false;
            if (cncVar != null) {
                cncVar.a(new xkb(this, b));
                return;
            } else {
                zlbVar.J(1, true);
                return;
            }
        }
        zlbVar.H1 = null;
        if (zlbVar.B0.l(m)) {
            iib a = iib.a(zlbVar.B0.getLayout(), zlbVar.B0.getContent());
            zlbVar.L1 = a;
            fkb.a(i, a);
            zlbVar.M1 = false;
            if (cncVar != null) {
                cncVar.a(null);
            }
        } else if (cncVar != null) {
            cncVar.a(null);
        }
        zlbVar.m0(true);
    }
}
