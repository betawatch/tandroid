// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yy9 implements am8, nu7 {
    public static yy9 w;
    public dm8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public bm8 e;
    public xy9 f;
    public wy9 h;
    public final int r;
    public long s;
    public final vy9 b = new vy9(this);
    public final ic7 n = new ic7(this, (byte) 23);

    public yy9(int i) {
        this.r = i;
        ru7.f(i).a(this, ru7.x2);
        ru7.f(i).a(this, ru7.C2);
    }

    public static te2 c() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        te2 te2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        if (sharedInstance == null || te2Var == null || (groupCall = te2Var.b) == null || !groupCall.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return te2Var;
    }

    public static boolean d() {
        dm8 dm8Var;
        yy9 yy9Var = w;
        return (yy9Var == null || (dm8Var = yy9Var.a) == null || !dm8Var.g()) ? false : true;
    }

    public static void g(Activity activity) {
        em8 i;
        if (c() != null) {
            yy9 yy9Var = w;
            if (yy9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                yy9 yy9Var2 = new yy9(sharedInstance != null ? sharedInstance.getAccount() : djc.t0);
                w = yy9Var2;
                yy9Var = yy9Var2;
            }
            dm8 dm8Var = yy9Var.a;
            if (dm8Var == null || !dm8Var.f()) {
                yy9Var.a = ne3.b().h(yy9Var);
            }
            dm8 dm8Var2 = yy9Var.a;
            if (dm8Var2.c != 0 || (i = dm8Var2.i(activity, null, true)) == null) {
                return;
            }
            bm8 bm8Var = new bm8(i);
            yy9Var.e = bm8Var;
            yy9Var.b.a = bm8Var;
            yy9Var.a();
            yy9Var.s = SystemClock.elapsedRealtime();
            ic7 ic7Var = yy9Var.n;
            am.r(ic7Var);
            am.g3(ic7Var, 700L);
            xe5 xe5Var = xe5.o5;
            if (xe5Var != null) {
                xe5Var.dismiss();
            }
            uy9 uy9Var = uy9.Q0;
            if (uy9Var != null) {
                uy9Var.dismiss();
            }
            am.f3(new km6((byte) 23));
        }
    }

    public static void j(boolean z) {
        xe5 xe5Var = xe5.o5;
        if (xe5Var != null && xe5Var.getWindow() != null) {
            xe5Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
        }
        uy9 uy9Var = uy9.Q0;
        if (uy9Var == null || uy9Var.getWindow() == null) {
            return;
        }
        uy9Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
    }

    public static void m() {
        te2 c = c();
        yy9 yy9Var = w;
        if (c != null) {
            if (yy9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                yy9Var = new yy9(sharedInstance != null ? sharedInstance.getAccount() : djc.t0);
                w = yy9Var;
            }
            dm8 dm8Var = yy9Var.a;
            if (dm8Var == null || !dm8Var.f()) {
                yy9Var.a = ne3.b().h(yy9Var);
            }
            w.a();
            w.a.e();
            return;
        }
        if (yy9Var != null) {
            w = null;
            int i = yy9Var.r;
            ru7.f(i).n(yy9Var, ru7.x2);
            ru7.f(i).n(yy9Var, ru7.C2);
            dm8 dm8Var2 = yy9Var.a;
            if (dm8Var2 != null) {
                yy9Var.a = null;
                dm8Var2.h();
            }
            yy9Var.h();
        }
    }

    @Override // am8
    public final boolean G() {
        return true;
    }

    @Override // am8
    public final boolean H(boolean z, float f, t6a t6aVar) {
        return false;
    }

    @Override // am8
    public final boolean H0() {
        return true;
    }

    @Override // am8
    public final boolean I() {
        return false;
    }

    @Override // am8
    public final boolean K0() {
        return false;
    }

    @Override // am8
    public final void L(Rect rect) {
        rect.setEmpty();
    }

    @Override // am8
    public final View M(LaunchActivity launchActivity) {
        return new xy9(this, launchActivity);
    }

    @Override // am8
    public final void N(View view) {
        if (view == this.f) {
            j(false);
        }
        xy9 xy9Var = this.f;
        if (view == xy9Var) {
            xy9Var.b = false;
            am.r(xy9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        xy9 xy9Var2 = (xy9) view;
        xy9Var2.b = false;
        am.r(xy9Var2.e);
        xy9Var2.a.d.e();
    }

    @Override // am8
    public final void Q(View view) {
        j(true);
    }

    @Override // am8
    public final View R() {
        return null;
    }

    @Override // am8
    public final boolean S() {
        return uy9.Q0 != null && xe5.p5;
    }

    @Override // am8
    public final void T(em8 em8Var) {
        bm8 bm8Var = new bm8(em8Var);
        this.e = bm8Var;
        this.b.a = bm8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        ic7 ic7Var = this.n;
        am.r(ic7Var);
        am.g3(ic7Var, 700L);
    }

    @Override // am8
    public final int U() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[RETURN] */
    @Override // am8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int X() {
        float f;
        if (this.b.c > 0) {
            return this.b.c;
        }
        te2 c = c();
        if (c != null) {
            ArrayList arrayList = c.f;
            if (!arrayList.isEmpty()) {
                f = ((ue2) arrayList.get(0)).c;
                if (f <= 0.0f) {
                    return Math.round(f * 1000.0f);
                }
                return 16;
            }
        }
        f = 0.0f;
        if (f <= 0.0f) {
        }
    }

    public final void a() {
        TLRPC.GroupCallParticipant groupCallParticipant;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        te2 c = c();
        boolean z = false;
        if (!((this.b.a == null && this.b.b == null) ? false : true) || c == null || c.f.isEmpty()) {
            groupCallParticipant = null;
        } else {
            ue2 ue2Var = (ue2) c.f.get(0);
            groupCallParticipant = ue2Var.a;
            z = ue2Var.b;
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = this.c;
        if (groupCallParticipant == groupCallParticipant2 && z == this.d) {
            return;
        }
        if (groupCallParticipant2 != null) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.removeExtraRemoteSink(this.c, this.d, this.b);
            }
            this.c = null;
        }
        if (groupCallParticipant == null || sharedInstance == null || !sharedInstance.addExtraRemoteSink(groupCallParticipant, z, this.b)) {
            return;
        }
        this.c = groupCallParticipant;
        this.d = z;
        StringBuilder sb = new StringBuilder("bound ");
        sb.append(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
        String sb2 = sb.toString();
        if (o21.a) {
            lf4.b("rtmp pip: ".concat(sb2));
        }
    }

    @Override // am8
    public final boolean a0() {
        return c() != null;
    }

    @Override // am8
    public final boolean b0() {
        return false;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.x2 || i == ru7.C2) {
            a();
            xy9 xy9Var = this.f;
            if (xy9Var != null) {
                xy9Var.a();
            }
        }
    }

    @Override // am8
    public final un8 e0() {
        return null;
    }

    @Override // am8
    public final boolean f() {
        return true;
    }

    @Override // am8
    public final long getDuration() {
        return 0L;
    }

    public final void h() {
        am.r(this.n);
        wy9 wy9Var = this.h;
        if (wy9Var != null) {
            wy9Var.a.K();
            VideoFrame videoFrame = wy9Var.b;
            if (videoFrame != null) {
                videoFrame.release();
                wy9Var.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        bm8 bm8Var = this.e;
        if (bm8Var != null) {
            bm8Var.a();
            this.e = null;
        }
        if (this.c != null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.removeExtraRemoteSink(this.c, this.d, this.b);
            }
            this.c = null;
        }
    }

    @Override // am8
    public final boolean j0() {
        return false;
    }

    @Override // am8
    public final long k() {
        return 0L;
    }

    @Override // am8
    public final void l(View view) {
        j(false);
        xy9 xy9Var = this.f;
        if (view == xy9Var) {
            xy9Var.b = false;
            am.r(xy9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override // am8
    public final void l0() {
        this.a = null;
        if (this.f != null) {
            j(false);
        }
        h();
        am.f3(new km6((byte) 23));
        am.f3(new km6((byte) 22));
    }

    @Override // am8
    public final int p() {
        return 10;
    }

    @Override // am8
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        bm8 bm8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (bm8Var != null) {
            bm8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // am8
    public final void s0(View view) {
        xy9 xy9Var = (xy9) view;
        this.f = xy9Var;
        if (!xy9Var.b) {
            xy9Var.b = true;
            am.g3(xy9Var.e, 500L);
        }
        xy9Var.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override // am8
    public final void t0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (sharedInstance == null || launchActivity == null || c() == null) {
            dm8 dm8Var = this.a;
            if (dm8Var != null) {
                dm8Var.b();
                return;
            }
            return;
        }
        if (xe5.o5 == null && uy9.Q0 == null) {
            xe5.N0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
        }
        if (this.a != null) {
            bm8 bm8Var = this.e;
            this.e = null;
            this.b.a = null;
            this.a.a(new yn9(this, bm8Var, (byte) 2));
            am.f3(new km6((byte) 23));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[RETURN] */
    @Override // am8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int v0() {
        float f;
        if (this.b.d > 0) {
            return this.b.d;
        }
        te2 c = c();
        if (c != null) {
            ArrayList arrayList = c.f;
            if (!arrayList.isEmpty()) {
                f = ((ue2) arrayList.get(0)).c;
                return f <= 0.0f ? 1000 : 9;
            }
        }
        f = 0.0f;
        if (f <= 0.0f) {
        }
    }

    @Override // am8
    public final float x0() {
        return 0.0f;
    }

    @Override // am8
    public final boolean z() {
        return false;
    }

    @Override // am8
    public final void L0(int i) {
    }

    @Override // am8
    public final void W() {
    }

    @Override // am8
    public final void Y(float f) {
    }

    @Override // am8
    public final void b() {
    }

    @Override // am8
    public final void e(long j) {
    }

    @Override // am8
    public final void i() {
    }

    @Override // am8
    public final void B0(int i, ArrayList arrayList) {
    }

    @Override // am8
    public final void E0(Canvas canvas, int i, int i2) {
    }
}
