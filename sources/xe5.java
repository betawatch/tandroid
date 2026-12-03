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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class xe5 implements oj8 {
    public static xe5 e;
    public sj8 a;
    public ue5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, le2 le2Var) {
        za5 za5Var;
        ArrayList arrayList = le2Var.f;
        ArrayList arrayList2 = new ArrayList();
        ed5 ed5Var = ed5.o5;
        me2 me2Var = null;
        if (ed5Var != null && (za5Var = ed5Var.P3) != null && za5Var.b) {
            me2Var = za5Var.e;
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
        long B1 = t87.B1(groupCallParticipant.peer);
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
        sj8 sj8Var;
        xe5 xe5Var = e;
        if (xe5Var == null || (sj8Var = xe5Var.a) == null || !sj8Var.f()) {
            return;
        }
        me5 me5Var = me5.f0;
        sj8 sj8Var2 = e.a;
        boolean z = false;
        ?? r4 = me5Var != null ? 1 : 0;
        if (me5Var != null && me5Var.r) {
            z = true;
        }
        byte b = sj8Var2.c;
        if (b != 3) {
            sj8Var2.g = r4;
            sj8Var2.h = z;
            if (b == 2) {
                sj8Var2.d = r4;
            } else {
                sj8Var2.c = r4;
            }
            sj8Var2.b.d();
        }
    }

    public static void f() {
        tw9.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) {
            xe5 xe5Var = e;
            if (xe5Var != null) {
                e = null;
                sj8 sj8Var = xe5Var.a;
                if (sj8Var != null) {
                    xe5Var.a = null;
                    sj8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        xe5 xe5Var2 = e;
        if (xe5Var2 == null) {
            xe5Var2 = new xe5();
            xe5Var2.c = 1.0f;
            e = xe5Var2;
        }
        sj8 sj8Var2 = xe5Var2.a;
        if (sj8Var2 == null || !sj8Var2.f()) {
            e.a = ee3.b().h(e);
            e();
        }
        xe5 xe5Var3 = e;
        if (xe5Var3.b == null) {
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
                if (!sb2.equals(xe5Var3.d)) {
                    xe5Var3.d = sb2;
                    xe5Var3.c = y0f.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                }
            }
        }
        e.a.e();
    }

    @Override // oj8
    public final boolean B() {
        return true;
    }

    @Override // oj8
    public final boolean B0() {
        return true;
    }

    @Override // oj8
    public final boolean C(boolean z, float f, n4a n4aVar) {
        return false;
    }

    @Override // oj8
    public final void C0(int i) {
        ka1.b(i, true);
        ol.e3(new go3((byte) 16), 300L);
    }

    @Override // oj8
    public final boolean D() {
        return false;
    }

    @Override // oj8
    public final void F(Rect rect) {
        rect.setEmpty();
    }

    @Override // oj8
    public final View G(LaunchActivity launchActivity) {
        return new ue5(this, launchActivity);
    }

    @Override // oj8
    public final void H(View view) {
        ((ue5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override // oj8
    public final View M() {
        return null;
    }

    @Override // oj8
    public final boolean N() {
        return ed5.o5 != null && ed5.p5;
    }

    @Override // oj8
    public final int P() {
        return 0;
    }

    @Override // oj8
    public final int S() {
        ue5 ue5Var = this.b;
        return Math.round((ue5Var != null ? ue5Var.n : this.c) * 1000.0f);
    }

    @Override // oj8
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

    @Override // oj8
    public final boolean X() {
        return false;
    }

    @Override // oj8
    public final jl8 a0() {
        return null;
    }

    @Override // oj8
    public final boolean c0() {
        return true;
    }

    @Override // oj8
    public final void e0() {
        this.a = null;
        ed5 ed5Var = ed5.o5;
        if (ed5Var != null && ed5Var.getWindow() != null) {
            ed5Var.getWindow().getDecorView().setVisibility(0);
        }
        ol.d3(new go3((byte) 16));
    }

    @Override // oj8
    public final boolean g() {
        return true;
    }

    @Override // oj8
    public final long getDuration() {
        return 0L;
    }

    @Override // oj8
    public final long k() {
        return 0L;
    }

    @Override // oj8
    public final void l(View view) {
        ka1.a = false;
        ((ue5) view).h();
        ue5 ue5Var = this.b;
        if (ue5Var == view) {
            this.c = ue5Var.n;
            this.b = null;
        }
        ed5 ed5Var = ed5.o5;
        if (ed5Var != null) {
            if (ed5Var.getWindow() != null) {
                ed5Var.getWindow().getDecorView().setVisibility(0);
            }
            ed5Var.i1();
        }
        me5.k(view.getContext());
    }

    @Override // oj8
    public final void l0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        ka1.a = z;
        this.b = (ue5) view;
        ed5 ed5Var = ed5.o5;
        if (ed5Var != null) {
            ed5Var.h1();
            if (ed5Var.getWindow() != null) {
                ed5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        ue5 ue5Var = this.b;
        if (!ue5Var.w) {
            ue5Var.w = true;
            ue5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            ue5Var.H = ka1.c();
            ue5Var.f.a();
            ue5Var.i(true);
            ol.e3(ue5Var.J, 250L);
        }
        me5.k(view.getContext());
    }

    @Override // oj8
    public final int o0() {
        return 1000;
    }

    @Override // oj8
    public final int p() {
        return 10;
    }

    @Override // oj8
    public final float q0() {
        return 0.0f;
    }

    @Override // oj8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // oj8
    public final void t0(int i, ArrayList arrayList) {
        ka1.a(i, arrayList, true);
    }

    @Override // oj8
    public final boolean u() {
        return false;
    }

    @Override // oj8
    public final boolean x0() {
        return true;
    }

    @Override // oj8
    public final void L(View view) {
    }

    @Override // oj8
    public final void O(tj8 tj8Var) {
    }

    @Override // oj8
    public final void R() {
    }

    @Override // oj8
    public final void T(float f) {
    }

    @Override // oj8
    public final void b() {
    }

    @Override // oj8
    public final void d(long j) {
    }

    @Override // oj8
    public final void j() {
    }

    @Override // oj8
    public final void n0() {
    }

    @Override // oj8
    public final void w0(Canvas canvas, int i, int i2) {
    }
}
