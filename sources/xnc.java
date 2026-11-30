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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xnc implements lg8 {
    public static xnc h;
    public og8 a;
    public s91 b;
    public long c;
    public boolean d;
    public final pxa e = new pxa(this, (byte) 13);
    public boolean f;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static void c() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (enc.m1 == null && wnc.d() == null) ? false : true;
        if (sharedInstance == null || !z) {
            xnc xncVar = h;
            if (xncVar != null) {
                h = null;
                og8 og8Var = xncVar.a;
                if (og8Var != null) {
                    xncVar.a = null;
                    og8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        xnc xncVar2 = h;
        if (xncVar2 == null) {
            xncVar2 = new xnc();
            h = xncVar2;
        }
        og8 og8Var2 = xncVar2.a;
        if (og8Var2 == null || !og8Var2.f()) {
            xncVar2.a = oc3.b().k(xncVar2);
        }
        og8 og8Var3 = xncVar2.a;
        if (og8Var3.c == 2) {
            og8Var3.e();
            return;
        }
        wnc d = enc.m1 == null ? wnc.d() : null;
        og8 og8Var4 = xncVar2.a;
        ?? r5 = d != null ? 1 : 0;
        boolean z2 = d != null && d.e;
        byte b = og8Var4.c;
        if (b != 3) {
            og8Var4.g = r5;
            og8Var4.h = z2;
            if (b == 2) {
                og8Var4.d = r5;
            } else {
                og8Var4.c = r5;
            }
            og8Var4.b.d();
        }
        xncVar2.a.e();
    }

    @Override // lg8
    public final boolean A0() {
        return true;
    }

    @Override // lg8
    public final boolean E() {
        return true;
    }

    @Override // lg8
    public final boolean E0() {
        return true;
    }

    @Override // lg8
    public final boolean G(boolean z, float f, n1a n1aVar) {
        return false;
    }

    @Override // lg8
    public final void G0(int i) {
        m91.b(i, false);
        gl.e3(new bva((byte) 11), 300L);
    }

    @Override // lg8
    public final boolean H() {
        return false;
    }

    @Override // lg8
    public final void J(Rect rect) {
        rect.setEmpty();
    }

    @Override // lg8
    public final View K(LaunchActivity launchActivity) {
        return new s91(launchActivity);
    }

    @Override // lg8
    public final void L(View view) {
        gl.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        s91 s91Var = (s91) view;
        s91Var.f.b();
        s91Var.a.d.e();
    }

    @Override // lg8
    public final void N(View view) {
        s91 s91Var;
        enc encVar = enc.m1;
        if (encVar == null || (s91Var = this.b) != view || this.f) {
            return;
        }
        this.f = true;
        s91Var.getClass();
        s91Var.r = SystemClock.elapsedRealtime();
        s91Var.b();
        encVar.k1 = this.b.a;
        encVar.l1 = true;
        encVar.y();
        try {
            ((WindowManager) encVar.b.getSystemService("window")).removeView(encVar.u0);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // lg8
    public final View P() {
        return null;
    }

    @Override // lg8
    public final boolean Q() {
        enc encVar = enc.m1;
        return encVar != null && encVar.d0.isAttachedToWindow();
    }

    @Override // lg8
    public final int S() {
        return 0;
    }

    @Override // lg8
    public final int U() {
        int i;
        if (!s91.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        zoc a = a();
        if (a == null || (i = a.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // lg8
    public final boolean X() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 11 || sharedInstance.getCallState() == 10) ? false : true;
    }

    @Override // lg8
    public final boolean Y() {
        return false;
    }

    public final zoc a() {
        apc apcVar;
        s91 s91Var = this.b;
        if (s91Var != null) {
            zoc zocVar = s91Var.a.d;
            if (zocVar.e > 0) {
                return zocVar;
            }
        }
        enc encVar = enc.m1;
        if (encVar != null && (apcVar = encVar.d0) != null) {
            return apcVar.d;
        }
        wnc d = wnc.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override // lg8
    public final fi8 a0() {
        return null;
    }

    @Override // lg8
    public final boolean d0() {
        return false;
    }

    @Override // lg8
    public final void g0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        enc encVar = enc.m1;
        if (encVar != null) {
            encVar.G0 = true;
            encVar.d0.d.e();
            encVar.e0.d.e();
            encVar.c0.e();
            encVar.b();
            encVar.u0.d();
            enc.m1 = null;
            c();
        }
        wnc.b();
    }

    @Override // lg8
    public final long getDuration() {
        return 0L;
    }

    @Override // lg8
    public final boolean i() {
        return true;
    }

    @Override // lg8
    public final long k() {
        return 0L;
    }

    @Override // lg8
    public final void l(View view) {
        m91.a = false;
        gl.r(this.e);
        this.b = null;
        enc encVar = enc.m1;
        if (encVar != null) {
            try {
                if (encVar.u0.getParent() == null) {
                    WindowManager windowManager = (WindowManager) encVar.b.getSystemService("window");
                    xmc xmcVar = encVar.u0;
                    xmcVar.getClass();
                    windowManager.addView(xmcVar, jpc.a());
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
            encVar.l1 = false;
            encVar.k1 = null;
            encVar.y();
            encVar.u0.invalidate();
            return;
        }
        if (wnc.d() != null) {
            wnc d = wnc.d();
            isb isbVar = d.a;
            try {
                if (isbVar.getParent() == null) {
                    d.c.addView(isbVar, d.d);
                }
            } catch (Exception e2) {
                yc4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override // lg8
    public final void o0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        m91.a = (sharedInstance == null || sharedInstance.getVideoState(false) == 0) ? false : true;
        s91 s91Var = (s91) view;
        this.b = s91Var;
        s91Var.b();
        this.c = m91.c();
        this.d = s91.a(VoIPService.getSharedInstance());
        pxa pxaVar = this.e;
        gl.r(pxaVar);
        gl.e3(pxaVar, 500L);
        this.f = false;
        if (enc.m1 != null || wnc.d() == null) {
            return;
        }
        wnc d = wnc.d();
        apc apcVar = this.b.a;
        d.getClass();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            sharedInstance2.setSinks(d.r.d, apcVar.d);
        }
        try {
            d.c.removeView(d.a);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // lg8
    public final int q() {
        return 10;
    }

    @Override // lg8
    public final int q0() {
        int i;
        if (!s91.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        zoc a = a();
        if (a == null || (i = a.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // lg8
    public final float r0() {
        return 0.0f;
    }

    @Override // lg8
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // lg8
    public final void u0(int i, ArrayList arrayList) {
        m91.a(i, arrayList, false);
    }

    @Override // lg8
    public final boolean v() {
        return false;
    }

    @Override // lg8
    public final void T() {
    }

    @Override // lg8
    public final void b() {
    }

    @Override // lg8
    public final void j() {
    }

    @Override // lg8
    public final void p0() {
    }

    @Override // lg8
    public final void R(pg8 pg8Var) {
    }

    @Override // lg8
    public final void V(float f) {
    }

    @Override // lg8
    public final void g(long j) {
    }

    @Override // lg8
    public final void v0(Canvas canvas, int i, int i2) {
    }
}
