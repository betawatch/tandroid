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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class v7a implements wt8, r18 {
    public static v7a w;
    public zt8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public xt8 e;
    public u7a f;
    public t7a h;
    public final int r;
    public long s;
    public final s7a b = new s7a(this);
    public final zi7 n = new zi7(this, (byte) 23);

    public v7a(int i) {
        this.r = i;
        v18.f(i).a(this, v18.x2);
        v18.f(i).a(this, v18.C2);
    }

    public static bg2 d() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        bg2 bg2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        if (sharedInstance == null || bg2Var == null || (groupCall = bg2Var.b) == null || !groupCall.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return bg2Var;
    }

    public static boolean e() {
        zt8 zt8Var;
        v7a v7aVar = w;
        return (v7aVar == null || (zt8Var = v7aVar.a) == null || !zt8Var.g()) ? false : true;
    }

    public static void f(Activity activity) {
        au8 i;
        if (d() != null) {
            v7a v7aVar = w;
            if (v7aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                v7a v7aVar2 = new v7a(sharedInstance != null ? sharedInstance.getAccount() : ztc.w0);
                w = v7aVar2;
                v7aVar = v7aVar2;
            }
            zt8 zt8Var = v7aVar.a;
            if (zt8Var == null || !zt8Var.f()) {
                v7aVar.a = vg3.c().h(v7aVar);
            }
            zt8 zt8Var2 = v7aVar.a;
            if (zt8Var2.c != 0 || (i = zt8Var2.i(activity, null, true)) == null) {
                return;
            }
            xt8 xt8Var = new xt8(i);
            v7aVar.e = xt8Var;
            v7aVar.b.a = xt8Var;
            v7aVar.b();
            v7aVar.s = SystemClock.elapsedRealtime();
            zi7 zi7Var = v7aVar.n;
            cm.r(zi7Var);
            cm.g3(zi7Var, 700L);
            rk5 rk5Var = rk5.r5;
            if (rk5Var != null) {
                rk5Var.dismiss();
            }
            r7a r7aVar = r7a.T0;
            if (r7aVar != null) {
                r7aVar.dismiss();
            }
            cm.f3(new us6((byte) 22));
        }
    }

    public static void j(boolean z) {
        rk5 rk5Var = rk5.r5;
        if (rk5Var != null && rk5Var.getWindow() != null) {
            rk5Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
        }
        r7a r7aVar = r7a.T0;
        if (r7aVar == null || r7aVar.getWindow() == null) {
            return;
        }
        r7aVar.getWindow().getDecorView().setVisibility(z ? 4 : 0);
    }

    public static void m() {
        bg2 d = d();
        v7a v7aVar = w;
        if (d != null) {
            if (v7aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                v7aVar = new v7a(sharedInstance != null ? sharedInstance.getAccount() : ztc.w0);
                w = v7aVar;
            }
            zt8 zt8Var = v7aVar.a;
            if (zt8Var == null || !zt8Var.f()) {
                v7aVar.a = vg3.c().h(v7aVar);
            }
            w.b();
            w.a.e();
            return;
        }
        if (v7aVar != null) {
            w = null;
            int i = v7aVar.r;
            v18.f(i).n(v7aVar, v18.x2);
            v18.f(i).n(v7aVar, v18.C2);
            zt8 zt8Var2 = v7aVar.a;
            if (zt8Var2 != null) {
                v7aVar.a = null;
                zt8Var2.h();
            }
            v7aVar.h();
        }
    }

    @Override // wt8
    public final boolean A() {
        return false;
    }

    @Override // wt8
    public final void C(Rect rect) {
        rect.setEmpty();
    }

    @Override // wt8
    public final View E(LaunchActivity launchActivity) {
        return new u7a(this, launchActivity);
    }

    @Override // wt8
    public final void G(View view) {
        if (view == this.f) {
            j(false);
        }
        u7a u7aVar = this.f;
        if (view == u7aVar) {
            u7aVar.b = false;
            cm.r(u7aVar.e);
            this.f = null;
            this.b.b = null;
            b();
        }
        u7a u7aVar2 = (u7a) view;
        u7aVar2.b = false;
        cm.r(u7aVar2.e);
        u7aVar2.a.d.e();
    }

    @Override // wt8
    public final boolean I() {
        return false;
    }

    @Override // wt8
    public final void J(View view) {
        j(true);
    }

    @Override // wt8
    public final View L() {
        return null;
    }

    @Override // wt8
    public final boolean M() {
        return r7a.T0 != null && rk5.s5;
    }

    @Override // wt8
    public final void P(au8 au8Var) {
        xt8 xt8Var = new xt8(au8Var);
        this.e = xt8Var;
        this.b.a = xt8Var;
        b();
        this.s = SystemClock.elapsedRealtime();
        zi7 zi7Var = this.n;
        cm.r(zi7Var);
        cm.g3(zi7Var, 700L);
    }

    @Override // wt8
    public final int Q() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[RETURN] */
    @Override // wt8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int V() {
        float f;
        if (this.b.c > 0) {
            return this.b.c;
        }
        bg2 d = d();
        if (d != null) {
            ArrayList arrayList = d.f;
            if (!arrayList.isEmpty()) {
                f = ((cg2) arrayList.get(0)).c;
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

    @Override // wt8
    public final boolean X() {
        return d() != null;
    }

    @Override // wt8
    public final boolean Y() {
        return false;
    }

    @Override // wt8
    public final rv8 Z() {
        return null;
    }

    @Override // wt8
    public final boolean a0() {
        return false;
    }

    public final void b() {
        TLRPC.GroupCallParticipant groupCallParticipant;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        bg2 d = d();
        boolean z = false;
        if (!((this.b.a == null && this.b.b == null) ? false : true) || d == null || d.f.isEmpty()) {
            groupCallParticipant = null;
        } else {
            cg2 cg2Var = (cg2) d.f.get(0);
            groupCallParticipant = cg2Var.a;
            z = cg2Var.b;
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
        if (g31.a) {
            pj4.b("rtmp pip: ".concat(sb2));
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.x2 || i == v18.C2) {
            b();
            u7a u7aVar = this.f;
            if (u7aVar != null) {
                u7aVar.a();
            }
        }
    }

    @Override // wt8
    public final void e0() {
        this.a = null;
        if (this.f != null) {
            j(false);
        }
        h();
        cm.f3(new us6((byte) 22));
        cm.f3(new us6((byte) 21));
    }

    @Override // wt8
    public final void f0(View view) {
        u7a u7aVar = (u7a) view;
        this.f = u7aVar;
        if (!u7aVar.b) {
            u7aVar.b = true;
            cm.g3(u7aVar.e, 500L);
        }
        u7aVar.a();
        this.b.b = this.f.a.d;
        b();
    }

    @Override // wt8
    public final boolean g() {
        return true;
    }

    @Override // wt8
    public final long getDuration() {
        return 0L;
    }

    public final void h() {
        cm.r(this.n);
        t7a t7aVar = this.h;
        if (t7aVar != null) {
            t7aVar.a.J();
            VideoFrame videoFrame = t7aVar.b;
            if (videoFrame != null) {
                videoFrame.release();
                t7aVar.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        xt8 xt8Var = this.e;
        if (xt8Var != null) {
            xt8Var.a();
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

    @Override // wt8
    public final void h0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (sharedInstance == null || launchActivity == null || d() == null) {
            zt8 zt8Var = this.a;
            if (zt8Var != null) {
                zt8Var.b();
                return;
            }
            return;
        }
        if (rk5.r5 == null && r7a.T0 == null) {
            rk5.N0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
        }
        if (this.a != null) {
            xt8 xt8Var = this.e;
            this.e = null;
            this.b.a = null;
            this.a.a(new tv9(this, xt8Var, (byte) 3));
            cm.f3(new us6((byte) 22));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[RETURN] */
    @Override // wt8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i0() {
        float f;
        if (this.b.d > 0) {
            return this.b.d;
        }
        bg2 d = d();
        if (d != null) {
            ArrayList arrayList = d.f;
            if (!arrayList.isEmpty()) {
                f = ((cg2) arrayList.get(0)).c;
                return f <= 0.0f ? 1000 : 9;
            }
        }
        f = 0.0f;
        if (f <= 0.0f) {
        }
    }

    @Override // wt8
    public final long k() {
        return 0L;
    }

    @Override // wt8
    public final void l(View view) {
        j(false);
        u7a u7aVar = this.f;
        if (view == u7aVar) {
            u7aVar.b = false;
            cm.r(u7aVar.e);
            this.f = null;
            this.b.b = null;
            b();
        }
    }

    @Override // wt8
    public final a5a o0() {
        return null;
    }

    @Override // wt8
    public final int p() {
        return 10;
    }

    @Override // wt8
    public final float p0() {
        return 0.0f;
    }

    @Override // wt8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        xt8 xt8Var = this.e;
        this.e = null;
        this.b.a = null;
        b();
        if (xt8Var != null) {
            xt8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // wt8
    public final boolean s() {
        return false;
    }

    @Override // wt8
    public final boolean t() {
        return true;
    }

    @Override // wt8
    public final boolean u0() {
        return false;
    }

    @Override // wt8
    public final boolean x0() {
        return true;
    }

    @Override // wt8
    public final boolean y(boolean z, float f, vfa vfaVar) {
        return false;
    }

    @Override // wt8
    public final boolean y0() {
        return false;
    }

    @Override // wt8
    public final void T() {
    }

    @Override // wt8
    public final void a() {
    }

    @Override // wt8
    public final void i() {
    }

    @Override // wt8
    public final void W(float f) {
    }

    @Override // wt8
    public final void c(long j) {
    }

    @Override // wt8
    public final void z0(int i) {
    }

    @Override // wt8
    public final void q0(int i, ArrayList arrayList) {
    }

    @Override // wt8
    public final void t0(Canvas canvas, int i, int i2) {
    }
}
