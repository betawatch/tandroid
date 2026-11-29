// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wc5 implements ug8 {
    public static wc5 e;
    public xg8 a;
    public tc5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, be2 be2Var) {
        y85 y85Var;
        ArrayList arrayList = be2Var.f;
        ArrayList arrayList2 = new ArrayList();
        db5 db5Var = db5.s5;
        ce2 ce2Var = null;
        if (db5Var != null && (y85Var = db5Var.T3) != null && y85Var.b) {
            ce2Var = y85Var.e;
        }
        if (ce2Var != null && c(be2Var, ce2Var, j)) {
            arrayList2.add(ce2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            ce2 ce2Var2 = (ce2) arrayList.get(i);
            if (ce2Var2 != ce2Var && c(be2Var, ce2Var2, j)) {
                arrayList2.add(ce2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean c(be2 be2Var, ce2 ce2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (ce2Var == be2Var.z || (groupCallParticipant = ce2Var.a) == null || groupCallParticipant.self) {
            return false;
        }
        long B1 = s67.B1(groupCallParticipant.peer);
        if (B1 == j || be2Var.d.f(B1) == null) {
            return false;
        }
        boolean z = ce2Var.b;
        TLRPC.GroupCallParticipant groupCallParticipant2 = ce2Var.a;
        if ((z ? groupCallParticipant2.presentation : groupCallParticipant2.video) != null) {
            return (z ? groupCallParticipant2.presentationEndpoint : groupCallParticipant2.videoEndpoint) != null;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public static void d() {
        xg8 xg8Var;
        wc5 wc5Var = e;
        if (wc5Var == null || (xg8Var = wc5Var.a) == null || !xg8Var.f()) {
            return;
        }
        mc5 mc5Var = mc5.f0;
        xg8 xg8Var2 = e.a;
        boolean z = false;
        ?? r4 = mc5Var != null ? 1 : 0;
        if (mc5Var != null && mc5Var.r) {
            z = true;
        }
        byte b = xg8Var2.c;
        if (b != 3) {
            xg8Var2.g = r4;
            xg8Var2.h = z;
            if (b == 2) {
                xg8Var2.d = r4;
            } else {
                xg8Var2.c = r4;
            }
            xg8Var2.b.d();
        }
    }

    public static void e() {
        bu9.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) {
            wc5 wc5Var = e;
            if (wc5Var != null) {
                e = null;
                xg8 xg8Var = wc5Var.a;
                if (xg8Var != null) {
                    wc5Var.a = null;
                    xg8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        wc5 wc5Var2 = e;
        if (wc5Var2 == null) {
            wc5Var2 = new wc5();
            wc5Var2.c = 1.0f;
            e = wc5Var2;
        }
        xg8 xg8Var2 = wc5Var2.a;
        if (xg8Var2 == null || !xg8Var2.f()) {
            e.a = nd3.b().k(e);
            d();
        }
        wc5 wc5Var3 = e;
        if (wc5Var3.b == null) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            be2 be2Var = sharedInstance3 != null ? sharedInstance3.groupCall : null;
            if (sharedInstance2 != null && be2Var != null) {
                ArrayList a = a(sharedInstance2.getSelfId(), be2Var);
                int max = Math.max(1, a.size());
                float[] fArr = new float[max];
                float[] fArr2 = new float[max];
                Arrays.fill(fArr2, 1.0f);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < a.size(); i++) {
                    ce2 ce2Var = (ce2) a.get(i);
                    float f = ce2Var.c;
                    if (f <= 0.0f) {
                        f = 0.0f;
                    }
                    fArr[i] = f;
                    boolean z = ce2Var.b;
                    fArr2[i] = z ? 2.0f : 1.0f;
                    TLRPC.GroupCallParticipant groupCallParticipant = ce2Var.a;
                    sb.append(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
                    sb.append(':');
                    sb.append(Math.round(fArr[i] * 100.0f));
                    sb.append(';');
                }
                String sb2 = sb.toString();
                if (!sb2.equals(wc5Var3.d)) {
                    wc5Var3.d = sb2;
                    wc5Var3.c = lxe.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                }
            }
        }
        e.a.e();
    }

    @Override // ug8
    public final void B0(int i) {
        ma1.b(i, true);
        hm.d3(new qn3((byte) 16), 300L);
    }

    @Override // ug8
    public final boolean D() {
        return true;
    }

    @Override // ug8
    public final boolean F(boolean z, float f, v1a v1aVar) {
        return false;
    }

    @Override // ug8
    public final boolean G() {
        return false;
    }

    @Override // ug8
    public final void I(Rect rect) {
        rect.setEmpty();
    }

    @Override // ug8
    public final View J(LaunchActivity launchActivity) {
        return new tc5(this, launchActivity);
    }

    @Override // ug8
    public final void K(View view) {
        ((tc5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override // ug8
    public final View O() {
        return null;
    }

    @Override // ug8
    public final boolean P() {
        return db5.s5 != null && db5.t5;
    }

    @Override // ug8
    public final int R() {
        return 0;
    }

    @Override // ug8
    public final int T() {
        tc5 tc5Var = this.b;
        return Math.round((tc5Var != null ? tc5Var.n : this.c) * 1000.0f);
    }

    @Override // ug8
    public final boolean W() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        be2 be2Var = sharedInstance2 != null ? sharedInstance2.groupCall : null;
        if (sharedInstance == null || be2Var == null || sharedInstance.isHangingUp() || be2Var.k()) {
            return false;
        }
        TLRPC.GroupCall groupCall = be2Var.b;
        return groupCall == null || !groupCall.rtmp_stream;
    }

    @Override // ug8
    public final boolean X() {
        return false;
    }

    @Override // ug8
    public final oi8 Z() {
        return null;
    }

    @Override // ug8
    public final boolean b0() {
        return true;
    }

    @Override // ug8
    public final void e0() {
        this.a = null;
        db5 db5Var = db5.s5;
        if (db5Var != null && db5Var.getWindow() != null) {
            db5Var.getWindow().getDecorView().setVisibility(0);
        }
        hm.c3(new qn3((byte) 16));
    }

    @Override // ug8
    public final long getDuration() {
        return 0L;
    }

    @Override // ug8
    public final boolean i() {
        return true;
    }

    @Override // ug8
    public final long k() {
        return 0L;
    }

    @Override // ug8
    public final void l(View view) {
        ma1.a = false;
        ((tc5) view).h();
        tc5 tc5Var = this.b;
        if (tc5Var == view) {
            this.c = tc5Var.n;
            this.b = null;
        }
        db5 db5Var = db5.s5;
        if (db5Var != null) {
            if (db5Var.getWindow() != null) {
                db5Var.getWindow().getDecorView().setVisibility(0);
            }
            db5Var.o1();
        }
        mc5.k(view.getContext());
    }

    @Override // ug8
    public final void m0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        ma1.a = z;
        this.b = (tc5) view;
        db5 db5Var = db5.s5;
        if (db5Var != null) {
            db5Var.n1();
            if (db5Var.getWindow() != null) {
                db5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        tc5 tc5Var = this.b;
        if (!tc5Var.w) {
            tc5Var.w = true;
            tc5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            tc5Var.H = ma1.c();
            tc5Var.f.a();
            tc5Var.i(true);
            hm.d3(tc5Var.J, 250L);
        }
        mc5.k(view.getContext());
    }

    @Override // ug8
    public final int o0() {
        return 1000;
    }

    @Override // ug8
    public final float p0() {
        return 0.0f;
    }

    @Override // ug8
    public final int q() {
        return 10;
    }

    @Override // ug8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // ug8
    public final void r0(int i, ArrayList arrayList) {
        ma1.a(i, arrayList, true);
    }

    @Override // ug8
    public final boolean v() {
        return false;
    }

    @Override // ug8
    public final boolean y0() {
        return true;
    }

    @Override // ug8
    public final boolean z0() {
        return true;
    }

    @Override // ug8
    public final void S() {
    }

    @Override // ug8
    public final void b() {
    }

    @Override // ug8
    public final void j() {
    }

    @Override // ug8
    public final void n0() {
    }

    @Override // ug8
    public final void M(View view) {
    }

    @Override // ug8
    public final void Q(yg8 yg8Var) {
    }

    @Override // ug8
    public final void U(float f) {
    }

    @Override // ug8
    public final void g(long j) {
    }

    @Override // ug8
    public final void v0(Canvas canvas, int i, int i2) {
    }
}
