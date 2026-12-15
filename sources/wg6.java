// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class wg6 implements gn8 {
    public static wg6 E;
    public jn8 a;
    public sg6 b;
    public smb c;
    public vg6 d;
    public hn8 e;
    public yg6 f;
    public tg6 h;
    public VideoSink n;
    public q0a r;
    public boolean s;
    public final ug6 w = new ug6(this, 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(sg6 sg6Var) {
        jn8 jn8Var;
        wg6 wg6Var = E;
        return (sg6Var == null || wg6Var == null || wg6Var.b != sg6Var || (jn8Var = wg6Var.a) == null || !jn8Var.f() || wg6Var.a.c == 0) ? false : true;
    }

    @Override // gn8
    public final void A0(View view) {
        tg6 tg6Var;
        sg6 sg6Var = this.b;
        if (sg6Var == null || view != (tg6Var = this.h)) {
            return;
        }
        if (sg6Var instanceof lz9) {
            this.r = ((lz9) sg6Var).U;
            this.s = true;
            tg6Var.a(sg6Var);
        } else {
            ez9 ez9Var = (ez9) sg6Var;
            this.n = ez9Var.b0;
            d().a = this.h.getSink();
            ez9Var.L(d());
        }
        this.b.F(1.0f);
        c(true);
    }

    @Override // gn8
    public final boolean C2() {
        return false;
    }

    @Override // gn8
    public final View E0() {
        return null;
    }

    @Override // gn8
    public final boolean F() {
        return false;
    }

    @Override // gn8
    public final boolean J0() {
        sg6 sg6Var;
        smb smbVar = this.c;
        return (smbVar == null || smbVar.H0 || (sg6Var = this.b) == null || smbVar.B0 != sg6Var) ? false : true;
    }

    @Override // gn8
    public final void K0(kn8 kn8Var) {
        sg6 sg6Var = this.b;
        if (sg6Var == null) {
            return;
        }
        if (sg6Var instanceof lz9) {
            lz9 lz9Var = (lz9) sg6Var;
            this.r = lz9Var.U;
            this.s = true;
            yg6 yg6Var = new yg6(kn8Var);
            this.f = yg6Var;
            lz9Var.L(yg6Var);
            return;
        }
        ez9 ez9Var = (ez9) sg6Var;
        this.e = new hn8(kn8Var);
        d().a = this.e;
        this.n = ez9Var.b0;
        ez9Var.L(d());
    }

    @Override // gn8
    public final void K1(View view) {
        this.h = (tg6) view;
    }

    @Override // gn8
    public final int L0() {
        return 0;
    }

    @Override // gn8
    public final void O1() {
        LaunchActivity launchActivity;
        sg6 sg6Var = this.b;
        if (sg6Var != null) {
            int i = sg6Var.e;
            if (!sg6Var.w) {
                if (i != ilc.t0 && (launchActivity = LaunchActivity.I1) != null) {
                    launchActivity.N0(i);
                }
                e S = LaunchActivity.S();
                TL_stories.StoryItem t = oj7.s1(i).O1().t(sg6Var.c, sg6Var.b);
                if (t == null) {
                    t = sg6Var.a;
                }
                if (S != null && t != null && S.getContext() != null) {
                    S.getOrCreateStoryViewer().E(i, S.getContext(), t, null);
                    return;
                }
                jn8 jn8Var = this.a;
                if (jn8Var != null) {
                    jn8Var.b();
                    return;
                }
                return;
            }
        }
        jn8 jn8Var2 = this.a;
        if (jn8Var2 != null) {
            jn8Var2.b();
        }
    }

    @Override // gn8
    public final int R1() {
        int i;
        tg6 tg6Var;
        sg6 sg6Var = this.b;
        if (sg6Var instanceof lz9) {
            int i2 = ((lz9) sg6Var).X;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        vg6 vg6Var = this.d;
        if (vg6Var != null && vg6Var.c > 0) {
            return this.d.c;
        }
        smb smbVar = this.c;
        jxb jxbVar = (smbVar == null || (tg6Var = smbVar.E0) == null) ? null : tg6Var.c;
        if (jxbVar == null || (i = jxbVar.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // gn8
    public final boolean S() {
        return true;
    }

    @Override // gn8
    public final boolean T(boolean z, float f, d8a d8aVar) {
        return false;
    }

    @Override // gn8
    public final boolean U() {
        return false;
    }

    @Override // gn8
    public final int U0() {
        int i;
        tg6 tg6Var;
        sg6 sg6Var = this.b;
        if (sg6Var instanceof lz9) {
            int i2 = ((lz9) sg6Var).W;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        vg6 vg6Var = this.d;
        if (vg6Var != null && vg6Var.b > 0) {
            return this.d.b;
        }
        smb smbVar = this.c;
        jxb jxbVar = (smbVar == null || (tg6Var = smbVar.E0) == null) ? null : tg6Var.c;
        if (jxbVar == null || (i = jxbVar.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // gn8
    public final float Z1() {
        return 0.0f;
    }

    public final void b(sg6 sg6Var) {
        sg6 sg6Var2 = this.b;
        if (sg6Var2 != sg6Var) {
            if (sg6Var2 instanceof lz9) {
                ((lz9) sg6Var2).Y = null;
            }
            this.b = sg6Var;
            if (sg6Var instanceof lz9) {
                ((lz9) sg6Var).Y = new ug6(this, (byte) 0);
            }
        }
    }

    public final void c(boolean z) {
        gmb gmbVar;
        smb smbVar = this.c;
        if (smbVar == null || (gmbVar = smbVar.s) == null) {
            return;
        }
        gmbVar.setVisibility(z ? 8 : 0);
    }

    public final vg6 d() {
        vg6 vg6Var = this.d;
        if (vg6Var != null) {
            return vg6Var;
        }
        vg6 vg6Var2 = new vg6(this);
        this.d = vg6Var2;
        return vg6Var2;
    }

    @Override // gn8
    public final boolean d1() {
        sg6 sg6Var = this.b;
        return (sg6Var == null || sg6Var.w) ? false : true;
    }

    @Override // gn8
    public final void f() {
        if (this.y) {
            return;
        }
        this.y = true;
        sg6 sg6Var = this.b;
        if (sg6Var != null) {
            sg6Var.F(0.0f);
        }
    }

    @Override // gn8
    public final boolean g1() {
        return true;
    }

    @Override // gn8
    public final long getDuration() {
        return 0L;
    }

    @Override // gn8
    public final boolean k() {
        return !this.y;
    }

    @Override // gn8
    public final void l() {
        if (this.y) {
            this.y = false;
            sg6 sg6Var = this.b;
            if (sg6Var != null) {
                sg6Var.F(1.0f);
            }
        }
    }

    @Override // gn8
    public final ap8 m1() {
        return null;
    }

    @Override // gn8
    public final long n() {
        return 0L;
    }

    @Override // gn8
    public final void o(View view) {
        VideoSink videoSink;
        c(false);
        if (view == this.h) {
            vg6 vg6Var = this.d;
            if (vg6Var != null) {
                vg6Var.a = null;
            }
            sg6 sg6Var = this.b;
            if ((sg6Var instanceof ez9) && (videoSink = this.n) != null) {
                ((ez9) sg6Var).L(videoSink);
            }
            sg6 sg6Var2 = this.b;
            if ((sg6Var2 instanceof lz9) && this.s) {
                ((lz9) sg6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override // gn8
    public final void p0(Rect rect) {
        rect.setEmpty();
    }

    @Override // gn8
    public final View r0(LaunchActivity launchActivity) {
        sg6 sg6Var = this.b;
        return new tg6(launchActivity, sg6Var != null ? sg6Var.e : ilc.t0);
    }

    @Override // gn8
    public final boolean r1() {
        return false;
    }

    @Override // gn8
    public final void s0(View view) {
        if (view == this.h) {
            vg6 vg6Var = this.d;
            if (vg6Var != null) {
                vg6Var.a = null;
            }
            this.h = null;
        }
        tg6 tg6Var = (tg6) view;
        jxb jxbVar = tg6Var.c;
        if (jxbVar != null) {
            jxbVar.e();
        }
        tg6Var.y = false;
        tg6Var.f(false, false);
    }

    @Override // gn8
    public final int v() {
        return 0;
    }

    @Override // gn8
    public final void v1() {
        VideoSink videoSink;
        this.y = false;
        sg6 sg6Var = this.b;
        smb smbVar = this.c;
        boolean z = (this.h == null && this.n == null && !this.s) ? false : true;
        this.a = null;
        b(null);
        vg6 vg6Var = this.d;
        if (vg6Var != null) {
            vg6Var.a = null;
        }
        hn8 hn8Var = this.e;
        if (hn8Var != null) {
            hn8Var.a();
            this.e = null;
        }
        if (!z || smbVar == null) {
            this.c = null;
            if (sg6Var != null && !sg6Var.w && (smbVar == null || smbVar.B0 != sg6Var)) {
                if (sg6Var.n || sg6Var == sg6.N) {
                    sg6Var.d();
                } else {
                    sg6Var.h();
                }
            }
            yg6 yg6Var = this.f;
            if (yg6Var != null) {
                kn8 kn8Var = yg6Var.a;
                SurfaceTexture surfaceTexture = kn8Var.a;
                kn8Var.a = null;
                this.f = null;
                yg6Var.c(surfaceTexture);
                return;
            }
            return;
        }
        c(false);
        if ((sg6Var instanceof ez9) && (videoSink = this.n) != null) {
            ((ez9) sg6Var).L(videoSink);
        }
        if ((sg6Var instanceof lz9) && this.s) {
            ((lz9) sg6Var).L(this.r);
        }
        this.n = null;
        this.r = null;
        this.s = false;
        yg6 yg6Var2 = this.f;
        if (yg6Var2 != null) {
            kn8 kn8Var2 = yg6Var2.a;
            SurfaceTexture surfaceTexture2 = kn8Var2.a;
            kn8Var2.a = null;
            this.f = null;
            yg6Var2.c(surfaceTexture2);
        }
        this.c = null;
        smbVar.o(false);
    }

    @Override // gn8
    public final boolean v2() {
        return true;
    }

    @Override // gn8
    public final void y(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            sg6 sg6Var = this.b;
            if ((sg6Var instanceof lz9) && this.s) {
                ((lz9) sg6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            yg6 yg6Var = this.f;
            this.f = null;
            if (yg6Var != null) {
                yg6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        hn8 hn8Var = this.e;
        this.e = null;
        vg6 vg6Var = this.d;
        if (vg6Var != null) {
            vg6Var.a = null;
        }
        sg6 sg6Var2 = this.b;
        if ((sg6Var2 instanceof ez9) && (videoSink = this.n) != null) {
            ((ez9) sg6Var2).L(videoSink);
        }
        this.n = null;
        if (hn8Var != null) {
            hn8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // gn8
    public final void P0() {
    }

    @Override // gn8
    public final void D2(int i) {
    }

    @Override // gn8
    public final void W0(float f) {
    }

    @Override // gn8
    public final void g(long j) {
    }

    @Override // gn8
    public final void m2(int i, ArrayList arrayList) {
    }

    @Override // gn8
    public final void p2(Canvas canvas, int i, int i2) {
    }
}
