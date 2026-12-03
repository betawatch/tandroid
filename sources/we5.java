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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class we5 implements nj8 {
    public static we5 e;
    public rj8 a;
    public te5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, le2 le2Var) {
        ya5 ya5Var;
        ArrayList arrayList = le2Var.f;
        ArrayList arrayList2 = new ArrayList();
        dd5 dd5Var = dd5.o5;
        me2 me2Var = null;
        if (dd5Var != null && (ya5Var = dd5Var.P3) != null && ya5Var.b) {
            me2Var = ya5Var.e;
        }
        if (me2Var != null && c(le2Var, me2Var, j)) {
            arrayList2.add(me2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            me2 me2Var2 = (me2) arrayList.get(i);
            if (me2Var2 != me2Var && c(le2Var, me2Var2, j)) {
                arrayList2.add(me2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean c(le2 le2Var, me2 me2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (me2Var == le2Var.z || (groupCallParticipant = me2Var.a) == null || groupCallParticipant.self) {
            return false;
        }
        long B1 = s87.B1(groupCallParticipant.peer);
        if (B1 == j || le2Var.d.f(B1) == null) {
            return false;
        }
        boolean z = me2Var.b;
        TLRPC.GroupCallParticipant groupCallParticipant2 = me2Var.a;
        if ((z ? groupCallParticipant2.presentation : groupCallParticipant2.video) != null) {
            return (z ? groupCallParticipant2.presentationEndpoint : groupCallParticipant2.videoEndpoint) != null;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public static void e() {
        rj8 rj8Var;
        we5 we5Var = e;
        if (we5Var == null || (rj8Var = we5Var.a) == null || !rj8Var.f()) {
            return;
        }
        le5 le5Var = le5.f0;
        rj8 rj8Var2 = e.a;
        boolean z = false;
        ?? r4 = le5Var != null ? 1 : 0;
        if (le5Var != null && le5Var.r) {
            z = true;
        }
        byte b = rj8Var2.c;
        if (b != 3) {
            rj8Var2.g = r4;
            rj8Var2.h = z;
            if (b == 2) {
                rj8Var2.d = r4;
            } else {
                rj8Var2.c = r4;
            }
            rj8Var2.b.d();
        }
    }

    public static void f() {
        sw9.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) {
            we5 we5Var = e;
            if (we5Var != null) {
                e = null;
                rj8 rj8Var = we5Var.a;
                if (rj8Var != null) {
                    we5Var.a = null;
                    rj8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        we5 we5Var2 = e;
        if (we5Var2 == null) {
            we5Var2 = new we5();
            we5Var2.c = 1.0f;
            e = we5Var2;
        }
        rj8 rj8Var2 = we5Var2.a;
        if (rj8Var2 == null || !rj8Var2.f()) {
            e.a = ee3.b().h(e);
            e();
        }
        we5 we5Var3 = e;
        if (we5Var3.b == null) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            le2 le2Var = sharedInstance3 != null ? sharedInstance3.groupCall : null;
            if (sharedInstance2 != null && le2Var != null) {
                ArrayList a = a(sharedInstance2.getSelfId(), le2Var);
                int max = Math.max(1, a.size());
                float[] fArr = new float[max];
                float[] fArr2 = new float[max];
                Arrays.fill(fArr2, 1.0f);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < a.size(); i++) {
                    me2 me2Var = (me2) a.get(i);
                    float f = me2Var.c;
                    if (f <= 0.0f) {
                        f = 0.0f;
                    }
                    fArr[i] = f;
                    boolean z = me2Var.b;
                    fArr2[i] = z ? 2.0f : 1.0f;
                    TLRPC.GroupCallParticipant groupCallParticipant = me2Var.a;
                    sb.append(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
                    sb.append(':');
                    sb.append(Math.round(fArr[i] * 100.0f));
                    sb.append(';');
                }
                String sb2 = sb.toString();
                if (!sb2.equals(we5Var3.d)) {
                    we5Var3.d = sb2;
                    we5Var3.c = x0f.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                }
            }
        }
        e.a.e();
    }

    @Override // nj8
    public final boolean B() {
        return true;
    }

    @Override // nj8
    public final boolean B0() {
        return true;
    }

    @Override // nj8
    public final boolean C(boolean z, float f, m4a m4aVar) {
        return false;
    }

    @Override // nj8
    public final void C0(int i) {
        ka1.b(i, true);
        ol.e3(new go3((byte) 16), 300L);
    }

    @Override // nj8
    public final boolean D() {
        return false;
    }

    @Override // nj8
    public final void F(Rect rect) {
        rect.setEmpty();
    }

    @Override // nj8
    public final View G(LaunchActivity launchActivity) {
        return new te5(this, launchActivity);
    }

    @Override // nj8
    public final void H(View view) {
        ((te5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override // nj8
    public final View M() {
        return null;
    }

    @Override // nj8
    public final boolean N() {
        return dd5.o5 != null && dd5.p5;
    }

    @Override // nj8
    public final int P() {
        return 0;
    }

    @Override // nj8
    public final int S() {
        te5 te5Var = this.b;
        return Math.round((te5Var != null ? te5Var.n : this.c) * 1000.0f);
    }

    @Override // nj8
    public final boolean W() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        le2 le2Var = sharedInstance2 != null ? sharedInstance2.groupCall : null;
        if (sharedInstance == null || le2Var == null || sharedInstance.isHangingUp() || le2Var.k()) {
            return false;
        }
        TLRPC.GroupCall groupCall = le2Var.b;
        return groupCall == null || !groupCall.rtmp_stream;
    }

    @Override // nj8
    public final boolean X() {
        return false;
    }

    @Override // nj8
    public final il8 a0() {
        return null;
    }

    @Override // nj8
    public final boolean c0() {
        return true;
    }

    @Override // nj8
    public final void e0() {
        this.a = null;
        dd5 dd5Var = dd5.o5;
        if (dd5Var != null && dd5Var.getWindow() != null) {
            dd5Var.getWindow().getDecorView().setVisibility(0);
        }
        ol.d3(new go3((byte) 16));
    }

    @Override // nj8
    public final boolean g() {
        return true;
    }

    @Override // nj8
    public final long getDuration() {
        return 0L;
    }

    @Override // nj8
    public final long k() {
        return 0L;
    }

    @Override // nj8
    public final void l(View view) {
        ka1.a = false;
        ((te5) view).h();
        te5 te5Var = this.b;
        if (te5Var == view) {
            this.c = te5Var.n;
            this.b = null;
        }
        dd5 dd5Var = dd5.o5;
        if (dd5Var != null) {
            if (dd5Var.getWindow() != null) {
                dd5Var.getWindow().getDecorView().setVisibility(0);
            }
            dd5Var.i1();
        }
        le5.k(view.getContext());
    }

    @Override // nj8
    public final void l0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        ka1.a = z;
        this.b = (te5) view;
        dd5 dd5Var = dd5.o5;
        if (dd5Var != null) {
            dd5Var.h1();
            if (dd5Var.getWindow() != null) {
                dd5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        te5 te5Var = this.b;
        if (!te5Var.w) {
            te5Var.w = true;
            te5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            te5Var.H = ka1.c();
            te5Var.f.a();
            te5Var.i(true);
            ol.e3(te5Var.J, 250L);
        }
        le5.k(view.getContext());
    }

    @Override // nj8
    public final int o0() {
        return 1000;
    }

    @Override // nj8
    public final int p() {
        return 10;
    }

    @Override // nj8
    public final float q0() {
        return 0.0f;
    }

    @Override // nj8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // nj8
    public final void t0(int i, ArrayList arrayList) {
        ka1.a(i, arrayList, true);
    }

    @Override // nj8
    public final boolean u() {
        return false;
    }

    @Override // nj8
    public final boolean x0() {
        return true;
    }

    @Override // nj8
    public final void L(View view) {
    }

    @Override // nj8
    public final void O(sj8 sj8Var) {
    }

    @Override // nj8
    public final void R() {
    }

    @Override // nj8
    public final void T(float f) {
    }

    @Override // nj8
    public final void b() {
    }

    @Override // nj8
    public final void d(long j) {
    }

    @Override // nj8
    public final void j() {
    }

    @Override // nj8
    public final void n0() {
    }

    @Override // nj8
    public final void w0(Canvas canvas, int i, int i2) {
    }
}
