// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.View;
import android.view.WindowManager;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wtc implements km8 {
    public static wtc h;
    public nm8 a;
    public bb1 b;
    public long c;
    public boolean d;
    public final fsa e = new fsa((Object) this, (byte) 15);
    public boolean f;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static void c() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (etc.m1 == null && vtc.d() == null) ? false : true;
        if (sharedInstance == null || !z) {
            wtc wtcVar = h;
            if (wtcVar != null) {
                h = null;
                nm8 nm8Var = wtcVar.a;
                if (nm8Var != null) {
                    wtcVar.a = null;
                    nm8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        wtc wtcVar2 = h;
        if (wtcVar2 == null) {
            wtcVar2 = new wtc();
            h = wtcVar2;
        }
        nm8 nm8Var2 = wtcVar2.a;
        if (nm8Var2 == null || !nm8Var2.f()) {
            wtcVar2.a = pe3.b().h(wtcVar2);
        }
        nm8 nm8Var3 = wtcVar2.a;
        if (nm8Var3.c == 2) {
            nm8Var3.e();
            return;
        }
        vtc d = etc.m1 == null ? vtc.d() : null;
        nm8 nm8Var4 = wtcVar2.a;
        ?? r5 = d != null ? 1 : 0;
        boolean z2 = d != null && d.e;
        byte b = nm8Var4.c;
        if (b != 3) {
            nm8Var4.g = r5;
            nm8Var4.h = z2;
            if (b == 2) {
                nm8Var4.d = r5;
            } else {
                nm8Var4.c = r5;
            }
            nm8Var4.b.d();
        }
        wtcVar2.a.e();
    }

    @Override // km8
    public final boolean B() {
        return false;
    }

    @Override // km8
    public final void B0(int i, ArrayList arrayList) {
        va1.a(i, arrayList, false);
    }

    @Override // km8
    public final boolean H0() {
        return true;
    }

    @Override // km8
    public final boolean I() {
        return true;
    }

    @Override // km8
    public final boolean J(boolean z, float f, z6a z6aVar) {
        return false;
    }

    @Override // km8
    public final boolean K() {
        return false;
    }

    @Override // km8
    public final boolean K0() {
        return true;
    }

    @Override // km8
    public final void L0(int i) {
        va1.b(i, false);
        bm.g3(new mta((byte) 15), 300L);
    }

    @Override // km8
    public final void N(Rect rect) {
        rect.setEmpty();
    }

    @Override // km8
    public final View O(LaunchActivity launchActivity) {
        return new bb1(launchActivity);
    }

    @Override // km8
    public final void P(View view) {
        bm.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        bb1 bb1Var = (bb1) view;
        bb1Var.f.b();
        bb1Var.a.d.e();
    }

    @Override // km8
    public final void S(View view) {
        bb1 bb1Var;
        etc etcVar = etc.m1;
        if (etcVar == null || (bb1Var = this.b) != view || this.f) {
            return;
        }
        this.f = true;
        bb1Var.getClass();
        bb1Var.r = SystemClock.elapsedRealtime();
        bb1Var.b();
        etcVar.k1 = this.b.a;
        etcVar.l1 = true;
        etcVar.y();
        try {
            ((WindowManager) etcVar.b.getSystemService("window")).removeView(etcVar.u0);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // km8
    public final View T() {
        return null;
    }

    @Override // km8
    public final boolean U() {
        etc etcVar = etc.m1;
        return etcVar != null && etcVar.d0.isAttachedToWindow();
    }

    @Override // km8
    public final int W() {
        return 0;
    }

    @Override // km8
    public final int Z() {
        int i;
        if (!bb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        xuc a = a();
        if (a == null || (i = a.e) <= 0) {
            return 9;
        }
        return i;
    }

    public final xuc a() {
        yuc yucVar;
        bb1 bb1Var = this.b;
        if (bb1Var != null) {
            xuc xucVar = bb1Var.a.d;
            if (xucVar.e > 0) {
                return xucVar;
            }
        }
        etc etcVar = etc.m1;
        if (etcVar != null && (yucVar = etcVar.d0) != null) {
            return yucVar.d;
        }
        vtc d = vtc.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override // km8
    public final boolean d0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 11 || sharedInstance.getCallState() == 10) ? false : true;
    }

    @Override // km8
    public final boolean e0() {
        return false;
    }

    @Override // km8
    public final boolean g() {
        return true;
    }

    @Override // km8
    public final long getDuration() {
        return 0L;
    }

    @Override // km8
    public final eo8 h0() {
        return null;
    }

    @Override // km8
    public final long k() {
        return 0L;
    }

    @Override // km8
    public final boolean k0() {
        return false;
    }

    @Override // km8
    public final void l(View view) {
        va1.a = false;
        bm.r(this.e);
        this.b = null;
        etc etcVar = etc.m1;
        if (etcVar != null) {
            try {
                if (etcVar.u0.getParent() == null) {
                    WindowManager windowManager = (WindowManager) etcVar.b.getSystemService("window");
                    xsc xscVar = etcVar.u0;
                    xscVar.getClass();
                    windowManager.addView(xscVar, hvc.a());
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
            etcVar.l1 = false;
            etcVar.k1 = null;
            etcVar.y();
            etcVar.u0.invalidate();
            return;
        }
        if (vtc.d() != null) {
            vtc d = vtc.d();
            gyb gybVar = d.a;
            try {
                if (gybVar.getParent() == null) {
                    d.c.addView(gybVar, d.d);
                }
            } catch (Exception e2) {
                mf4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override // km8
    public final void m0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        etc etcVar = etc.m1;
        if (etcVar != null) {
            etcVar.G0 = true;
            etcVar.d0.d.e();
            etcVar.e0.d.e();
            etcVar.c0.e();
            etcVar.b();
            etcVar.u0.d();
            etc.m1 = null;
            c();
        }
        vtc.b();
    }

    @Override // km8
    public final int q() {
        return 10;
    }

    @Override // km8
    public final void t(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // km8
    public final void t0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        va1.a = (sharedInstance == null || sharedInstance.getVideoState(false) == 0) ? false : true;
        bb1 bb1Var = (bb1) view;
        this.b = bb1Var;
        bb1Var.b();
        this.c = va1.c();
        this.d = bb1.a(VoIPService.getSharedInstance());
        fsa fsaVar = this.e;
        bm.r(fsaVar);
        bm.g3(fsaVar, 500L);
        this.f = false;
        if (etc.m1 != null || vtc.d() == null) {
            return;
        }
        vtc d = vtc.d();
        yuc yucVar = this.b.a;
        d.getClass();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            sharedInstance2.setSinks(d.r.d, yucVar.d);
        }
        try {
            d.c.removeView(d.a);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // km8
    public final int x0() {
        int i;
        if (!bb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        xuc a = a();
        if (a == null || (i = a.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // km8
    public final float y0() {
        return 0.0f;
    }

    @Override // km8
    public final void V(om8 om8Var) {
    }

    @Override // km8
    public final void Y() {
    }

    @Override // km8
    public final void a0(float f) {
    }

    @Override // km8
    public final void b() {
    }

    @Override // km8
    public final void f(long j) {
    }

    @Override // km8
    public final void i() {
    }

    @Override // km8
    public final void v0() {
    }

    @Override // km8
    public final void D0(Canvas canvas, int i, int i2) {
    }
}
