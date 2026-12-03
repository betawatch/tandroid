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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ye5 implements oj8 {
    public static ye5 e;
    public sj8 a;
    public ve5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, me2 me2Var) {
        ab5 ab5Var;
        ArrayList arrayList = me2Var.f;
        ArrayList arrayList2 = new ArrayList();
        fd5 fd5Var = fd5.o5;
        ne2 ne2Var = null;
        if (fd5Var != null && (ab5Var = fd5Var.P3) != null && ab5Var.b) {
            ne2Var = ab5Var.e;
        }
        if (ne2Var != null && c(me2Var, ne2Var, j)) {
            arrayList2.add(ne2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            ne2 ne2Var2 = (ne2) arrayList.get(i);
            if (ne2Var2 != ne2Var && c(me2Var, ne2Var2, j)) {
                arrayList2.add(ne2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean c(me2 me2Var, ne2 ne2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (ne2Var == me2Var.z || (groupCallParticipant = ne2Var.a) == null || groupCallParticipant.self) {
            return false;
        }
        long C1 = u87.C1(groupCallParticipant.peer);
        if (C1 == j || me2Var.d.f(C1) == null) {
            return false;
        }
        boolean z = ne2Var.b;
        TLRPC.GroupCallParticipant groupCallParticipant2 = ne2Var.a;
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
        ye5 ye5Var = e;
        if (ye5Var == null || (sj8Var = ye5Var.a) == null || !sj8Var.f()) {
            return;
        }
        ne5 ne5Var = ne5.f0;
        sj8 sj8Var2 = e.a;
        boolean z = false;
        ?? r4 = ne5Var != null ? 1 : 0;
        if (ne5Var != null && ne5Var.r) {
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
            ye5 ye5Var = e;
            if (ye5Var != null) {
                e = null;
                sj8 sj8Var = ye5Var.a;
                if (sj8Var != null) {
                    ye5Var.a = null;
                    sj8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        ye5 ye5Var2 = e;
        if (ye5Var2 == null) {
            ye5Var2 = new ye5();
            ye5Var2.c = 1.0f;
            e = ye5Var2;
        }
        sj8 sj8Var2 = ye5Var2.a;
        if (sj8Var2 == null || !sj8Var2.f()) {
            e.a = fe3.b().h(e);
            e();
        }
        ye5 ye5Var3 = e;
        if (ye5Var3.b == null) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            me2 me2Var = sharedInstance3 != null ? sharedInstance3.groupCall : null;
            if (sharedInstance2 != null && me2Var != null) {
                ArrayList a = a(sharedInstance2.getSelfId(), me2Var);
                int max = Math.max(1, a.size());
                float[] fArr = new float[max];
                float[] fArr2 = new float[max];
                Arrays.fill(fArr2, 1.0f);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < a.size(); i++) {
                    ne2 ne2Var = (ne2) a.get(i);
                    float f = ne2Var.c;
                    if (f <= 0.0f) {
                        f = 0.0f;
                    }
                    fArr[i] = f;
                    boolean z = ne2Var.b;
                    fArr2[i] = z ? 2.0f : 1.0f;
                    TLRPC.GroupCallParticipant groupCallParticipant = ne2Var.a;
                    sb.append(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
                    sb.append(':');
                    sb.append(Math.round(fArr[i] * 100.0f));
                    sb.append(';');
                }
                String sb2 = sb.toString();
                if (!sb2.equals(ye5Var3.d)) {
                    ye5Var3.d = sb2;
                    ye5Var3.c = x0f.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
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
        la1.b(i, true);
        pl.f3(new ho3((byte) 16), 300L);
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
        return new ve5(this, launchActivity);
    }

    @Override // oj8
    public final void H(View view) {
        ((ve5) view).h();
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
        return fd5.o5 != null && fd5.p5;
    }

    @Override // oj8
    public final int P() {
        return 0;
    }

    @Override // oj8
    public final int S() {
        ve5 ve5Var = this.b;
        return Math.round((ve5Var != null ? ve5Var.n : this.c) * 1000.0f);
    }

    @Override // oj8
    public final boolean W() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        me2 me2Var = sharedInstance2 != null ? sharedInstance2.groupCall : null;
        if (sharedInstance == null || me2Var == null || sharedInstance.isHangingUp() || me2Var.k()) {
            return false;
        }
        TLRPC.GroupCall groupCall = me2Var.b;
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
        fd5 fd5Var = fd5.o5;
        if (fd5Var != null && fd5Var.getWindow() != null) {
            fd5Var.getWindow().getDecorView().setVisibility(0);
        }
        pl.e3(new ho3((byte) 16));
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
        la1.a = false;
        ((ve5) view).h();
        ve5 ve5Var = this.b;
        if (ve5Var == view) {
            this.c = ve5Var.n;
            this.b = null;
        }
        fd5 fd5Var = fd5.o5;
        if (fd5Var != null) {
            if (fd5Var.getWindow() != null) {
                fd5Var.getWindow().getDecorView().setVisibility(0);
            }
            fd5Var.i1();
        }
        ne5.k(view.getContext());
    }

    @Override // oj8
    public final void l0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        la1.a = z;
        this.b = (ve5) view;
        fd5 fd5Var = fd5.o5;
        if (fd5Var != null) {
            fd5Var.h1();
            if (fd5Var.getWindow() != null) {
                fd5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        ve5 ve5Var = this.b;
        if (!ve5Var.w) {
            ve5Var.w = true;
            ve5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            ve5Var.H = la1.c();
            ve5Var.f.a();
            ve5Var.i(true);
            pl.f3(ve5Var.J, 250L);
        }
        ne5.k(view.getContext());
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
        la1.a(i, arrayList, true);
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
