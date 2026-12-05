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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wsc implements wk8 {
    public static wsc h;
    public zk8 a;
    public ra1 b;
    public long c;
    public boolean d;
    public final wqa e = new wqa((Object) this, (byte) 16);
    public boolean f;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static void c() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (esc.m1 == null && vsc.d() == null) ? false : true;
        if (sharedInstance == null || !z) {
            wsc wscVar = h;
            if (wscVar != null) {
                h = null;
                zk8 zk8Var = wscVar.a;
                if (zk8Var != null) {
                    wscVar.a = null;
                    zk8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        wsc wscVar2 = h;
        if (wscVar2 == null) {
            wscVar2 = new wsc();
            h = wscVar2;
        }
        zk8 zk8Var2 = wscVar2.a;
        if (zk8Var2 == null || !zk8Var2.f()) {
            wscVar2.a = ee3.b().h(wscVar2);
        }
        zk8 zk8Var3 = wscVar2.a;
        if (zk8Var3.c == 2) {
            zk8Var3.e();
            return;
        }
        vsc d = esc.m1 == null ? vsc.d() : null;
        zk8 zk8Var4 = wscVar2.a;
        ?? r5 = d != null ? 1 : 0;
        boolean z2 = d != null && d.e;
        byte b = zk8Var4.c;
        if (b != 3) {
            zk8Var4.g = r5;
            zk8Var4.h = z2;
            if (b == 2) {
                zk8Var4.d = r5;
            } else {
                zk8Var4.c = r5;
            }
            zk8Var4.b.d();
        }
        wscVar2.a.e();
    }

    @Override // wk8
    public final boolean A(boolean z, float f, v5a v5aVar) {
        return false;
    }

    @Override // wk8
    public final boolean B() {
        return false;
    }

    @Override // wk8
    public final boolean B0() {
        return true;
    }

    @Override // wk8
    public final void D0(int i) {
        la1.b(i, false);
        pl.f3(new wua((byte) 14), 300L);
    }

    @Override // wk8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // wk8
    public final View F(LaunchActivity launchActivity) {
        return new ra1(launchActivity);
    }

    @Override // wk8
    public final void G(View view) {
        pl.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        ra1 ra1Var = (ra1) view;
        ra1Var.f.b();
        ra1Var.a.d.e();
    }

    @Override // wk8
    public final void J(View view) {
        ra1 ra1Var;
        esc escVar = esc.m1;
        if (escVar == null || (ra1Var = this.b) != view || this.f) {
            return;
        }
        this.f = true;
        ra1Var.getClass();
        ra1Var.r = SystemClock.elapsedRealtime();
        ra1Var.b();
        escVar.k1 = this.b.a;
        escVar.l1 = true;
        escVar.y();
        try {
            ((WindowManager) escVar.b.getSystemService("window")).removeView(escVar.u0);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // wk8
    public final View K() {
        return null;
    }

    @Override // wk8
    public final boolean L() {
        esc escVar = esc.m1;
        return escVar != null && escVar.d0.isAttachedToWindow();
    }

    @Override // wk8
    public final int N() {
        return 0;
    }

    @Override // wk8
    public final int Q() {
        int i;
        if (!ra1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        ytc a = a();
        if (a == null || (i = a.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // wk8
    public final boolean T() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 11 || sharedInstance.getCallState() == 10) ? false : true;
    }

    @Override // wk8
    public final boolean U() {
        return false;
    }

    @Override // wk8
    public final qm8 Y() {
        return null;
    }

    public final ytc a() {
        ztc ztcVar;
        ra1 ra1Var = this.b;
        if (ra1Var != null) {
            ytc ytcVar = ra1Var.a.d;
            if (ytcVar.e > 0) {
                return ytcVar;
            }
        }
        esc escVar = esc.m1;
        if (escVar != null && (ztcVar = escVar.d0) != null) {
            return ztcVar.d;
        }
        vsc d = vsc.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override // wk8
    public final boolean a0() {
        return false;
    }

    @Override // wk8
    public final void c0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        esc escVar = esc.m1;
        if (escVar != null) {
            escVar.G0 = true;
            escVar.d0.d.e();
            escVar.e0.d.e();
            escVar.c0.e();
            escVar.b();
            escVar.u0.d();
            esc.m1 = null;
            c();
        }
        vsc.b();
    }

    @Override // wk8
    public final boolean g() {
        return true;
    }

    @Override // wk8
    public final long getDuration() {
        return 0L;
    }

    @Override // wk8
    public final void j0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        la1.a = (sharedInstance == null || sharedInstance.getVideoState(false) == 0) ? false : true;
        ra1 ra1Var = (ra1) view;
        this.b = ra1Var;
        ra1Var.b();
        this.c = la1.c();
        this.d = ra1.a(VoIPService.getSharedInstance());
        wqa wqaVar = this.e;
        pl.r(wqaVar);
        pl.f3(wqaVar, 500L);
        this.f = false;
        if (esc.m1 != null || vsc.d() == null) {
            return;
        }
        vsc d = vsc.d();
        ztc ztcVar = this.b.a;
        d.getClass();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            sharedInstance2.setSinks(d.r.d, ztcVar.d);
        }
        try {
            d.c.removeView(d.a);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // wk8
    public final long k() {
        return 0L;
    }

    @Override // wk8
    public final void l(View view) {
        la1.a = false;
        pl.r(this.e);
        this.b = null;
        esc escVar = esc.m1;
        if (escVar != null) {
            try {
                if (escVar.u0.getParent() == null) {
                    WindowManager windowManager = (WindowManager) escVar.b.getSystemService("window");
                    xrc xrcVar = escVar.u0;
                    xrcVar.getClass();
                    windowManager.addView(xrcVar, iuc.a());
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
            escVar.l1 = false;
            escVar.k1 = null;
            escVar.y();
            escVar.u0.invalidate();
            return;
        }
        if (vsc.d() != null) {
            vsc d = vsc.d();
            fxb fxbVar = d.a;
            try {
                if (fxbVar.getParent() == null) {
                    d.c.addView(fxbVar, d.d);
                }
            } catch (Exception e2) {
                ef4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override // wk8
    public final int n0() {
        int i;
        if (!ra1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        ytc a = a();
        if (a == null || (i = a.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // wk8
    public final float o0() {
        return 0.0f;
    }

    @Override // wk8
    public final int p() {
        return 10;
    }

    @Override // wk8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // wk8
    public final boolean s() {
        return false;
    }

    @Override // wk8
    public final void s0(int i, ArrayList arrayList) {
        la1.a(i, arrayList, false);
    }

    @Override // wk8
    public final boolean w0() {
        return true;
    }

    @Override // wk8
    public final boolean z() {
        return true;
    }

    @Override // wk8
    public final void M(al8 al8Var) {
    }

    @Override // wk8
    public final void P() {
    }

    @Override // wk8
    public final void R(float f) {
    }

    @Override // wk8
    public final void b() {
    }

    @Override // wk8
    public final void d(long j) {
    }

    @Override // wk8
    public final void j() {
    }

    @Override // wk8
    public final void l0() {
    }

    @Override // wk8
    public final void u0(Canvas canvas, int i, int i2) {
    }
}
