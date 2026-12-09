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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class wf6 implements km8 {
    public static wf6 E;
    public nm8 a;
    public sf6 b;
    public zkb c;
    public vf6 d;
    public lm8 e;
    public yf6 f;
    public tf6 h;
    public VideoSink n;
    public oz9 r;
    public boolean s;
    public final uf6 w = new uf6(this, 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(sf6 sf6Var) {
        nm8 nm8Var;
        wf6 wf6Var = E;
        return (sf6Var == null || wf6Var == null || wf6Var.b != sf6Var || (nm8Var = wf6Var.a) == null || !nm8Var.f() || wf6Var.a.c == 0) ? false : true;
    }

    @Override // km8
    public final boolean B() {
        return false;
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
        return false;
    }

    @Override // km8
    public final void N(Rect rect) {
        rect.setEmpty();
    }

    @Override // km8
    public final View O(LaunchActivity launchActivity) {
        sf6 sf6Var = this.b;
        return new tf6(launchActivity, sf6Var != null ? sf6Var.e : njc.t0);
    }

    @Override // km8
    public final void P(View view) {
        if (view == this.h) {
            vf6 vf6Var = this.d;
            if (vf6Var != null) {
                vf6Var.a = null;
            }
            this.h = null;
        }
        tf6 tf6Var = (tf6) view;
        pvb pvbVar = tf6Var.c;
        if (pvbVar != null) {
            pvbVar.e();
        }
        tf6Var.y = false;
        tf6Var.f(false, false);
    }

    @Override // km8
    public final void S(View view) {
        tf6 tf6Var;
        sf6 sf6Var = this.b;
        if (sf6Var == null || view != (tf6Var = this.h)) {
            return;
        }
        if (sf6Var instanceof jy9) {
            this.r = ((jy9) sf6Var).U;
            this.s = true;
            tf6Var.a(sf6Var);
        } else {
            cy9 cy9Var = (cy9) sf6Var;
            this.n = cy9Var.b0;
            e().a = this.h.getSink();
            cy9Var.L(e());
        }
        this.b.F(1.0f);
        d(true);
    }

    @Override // km8
    public final View T() {
        return null;
    }

    @Override // km8
    public final boolean U() {
        sf6 sf6Var;
        zkb zkbVar = this.c;
        return (zkbVar == null || zkbVar.H0 || (sf6Var = this.b) == null || zkbVar.B0 != sf6Var) ? false : true;
    }

    @Override // km8
    public final void V(om8 om8Var) {
        sf6 sf6Var = this.b;
        if (sf6Var == null) {
            return;
        }
        if (sf6Var instanceof jy9) {
            jy9 jy9Var = (jy9) sf6Var;
            this.r = jy9Var.U;
            this.s = true;
            yf6 yf6Var = new yf6(om8Var);
            this.f = yf6Var;
            jy9Var.L(yf6Var);
            return;
        }
        cy9 cy9Var = (cy9) sf6Var;
        this.e = new lm8(om8Var);
        e().a = this.e;
        this.n = cy9Var.b0;
        cy9Var.L(e());
    }

    @Override // km8
    public final int W() {
        return 0;
    }

    @Override // km8
    public final int Z() {
        int i;
        tf6 tf6Var;
        sf6 sf6Var = this.b;
        if (sf6Var instanceof jy9) {
            int i2 = ((jy9) sf6Var).W;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        vf6 vf6Var = this.d;
        if (vf6Var != null && vf6Var.b > 0) {
            return this.d.b;
        }
        zkb zkbVar = this.c;
        pvb pvbVar = (zkbVar == null || (tf6Var = zkbVar.E0) == null) ? null : tf6Var.c;
        if (pvbVar == null || (i = pvbVar.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // km8
    public final void b() {
        if (this.y) {
            return;
        }
        this.y = true;
        sf6 sf6Var = this.b;
        if (sf6Var != null) {
            sf6Var.F(0.0f);
        }
    }

    public final void c(sf6 sf6Var) {
        sf6 sf6Var2 = this.b;
        if (sf6Var2 != sf6Var) {
            if (sf6Var2 instanceof jy9) {
                ((jy9) sf6Var2).Y = null;
            }
            this.b = sf6Var;
            if (sf6Var instanceof jy9) {
                ((jy9) sf6Var).Y = new uf6(this, (byte) 0);
            }
        }
    }

    public final void d(boolean z) {
        nkb nkbVar;
        zkb zkbVar = this.c;
        if (zkbVar == null || (nkbVar = zkbVar.s) == null) {
            return;
        }
        nkbVar.setVisibility(z ? 8 : 0);
    }

    @Override // km8
    public final boolean d0() {
        sf6 sf6Var = this.b;
        return (sf6Var == null || sf6Var.w) ? false : true;
    }

    public final vf6 e() {
        vf6 vf6Var = this.d;
        if (vf6Var != null) {
            return vf6Var;
        }
        vf6 vf6Var2 = new vf6(this);
        this.d = vf6Var2;
        return vf6Var2;
    }

    @Override // km8
    public final boolean e0() {
        return true;
    }

    @Override // km8
    public final boolean g() {
        return !this.y;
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
    public final void i() {
        if (this.y) {
            this.y = false;
            sf6 sf6Var = this.b;
            if (sf6Var != null) {
                sf6Var.F(1.0f);
            }
        }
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
        VideoSink videoSink;
        d(false);
        if (view == this.h) {
            vf6 vf6Var = this.d;
            if (vf6Var != null) {
                vf6Var.a = null;
            }
            sf6 sf6Var = this.b;
            if ((sf6Var instanceof cy9) && (videoSink = this.n) != null) {
                ((cy9) sf6Var).L(videoSink);
            }
            sf6 sf6Var2 = this.b;
            if ((sf6Var2 instanceof jy9) && this.s) {
                ((jy9) sf6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override // km8
    public final void m0() {
        VideoSink videoSink;
        this.y = false;
        sf6 sf6Var = this.b;
        zkb zkbVar = this.c;
        boolean z = (this.h == null && this.n == null && !this.s) ? false : true;
        this.a = null;
        c(null);
        vf6 vf6Var = this.d;
        if (vf6Var != null) {
            vf6Var.a = null;
        }
        lm8 lm8Var = this.e;
        if (lm8Var != null) {
            lm8Var.a();
            this.e = null;
        }
        if (!z || zkbVar == null) {
            this.c = null;
            if (sf6Var != null && !sf6Var.w && (zkbVar == null || zkbVar.B0 != sf6Var)) {
                if (sf6Var.n || sf6Var == sf6.N) {
                    sf6Var.d();
                } else {
                    sf6Var.h();
                }
            }
            yf6 yf6Var = this.f;
            if (yf6Var != null) {
                om8 om8Var = yf6Var.a;
                SurfaceTexture surfaceTexture = om8Var.a;
                om8Var.a = null;
                this.f = null;
                yf6Var.c(surfaceTexture);
                return;
            }
            return;
        }
        d(false);
        if ((sf6Var instanceof cy9) && (videoSink = this.n) != null) {
            ((cy9) sf6Var).L(videoSink);
        }
        if ((sf6Var instanceof jy9) && this.s) {
            ((jy9) sf6Var).L(this.r);
        }
        this.n = null;
        this.r = null;
        this.s = false;
        yf6 yf6Var2 = this.f;
        if (yf6Var2 != null) {
            om8 om8Var2 = yf6Var2.a;
            SurfaceTexture surfaceTexture2 = om8Var2.a;
            om8Var2.a = null;
            this.f = null;
            yf6Var2.c(surfaceTexture2);
        }
        this.c = null;
        zkbVar.o(false);
    }

    @Override // km8
    public final int q() {
        return 0;
    }

    @Override // km8
    public final void t(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            sf6 sf6Var = this.b;
            if ((sf6Var instanceof jy9) && this.s) {
                ((jy9) sf6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            yf6 yf6Var = this.f;
            this.f = null;
            if (yf6Var != null) {
                yf6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        lm8 lm8Var = this.e;
        this.e = null;
        vf6 vf6Var = this.d;
        if (vf6Var != null) {
            vf6Var.a = null;
        }
        sf6 sf6Var2 = this.b;
        if ((sf6Var2 instanceof cy9) && (videoSink = this.n) != null) {
            ((cy9) sf6Var2).L(videoSink);
        }
        this.n = null;
        if (lm8Var != null) {
            lm8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // km8
    public final void t0(View view) {
        this.h = (tf6) view;
    }

    @Override // km8
    public final void v0() {
        LaunchActivity launchActivity;
        sf6 sf6Var = this.b;
        if (sf6Var != null) {
            int i = sf6Var.e;
            if (!sf6Var.w) {
                if (i != njc.t0 && (launchActivity = LaunchActivity.H1) != null) {
                    launchActivity.N0(i);
                }
                e S = LaunchActivity.S();
                TL_stories.StoryItem t = xi7.s1(i).O1().t(sf6Var.c, sf6Var.b);
                if (t == null) {
                    t = sf6Var.a;
                }
                if (S != null && t != null && S.getContext() != null) {
                    S.getOrCreateStoryViewer().E(i, S.getContext(), t, null);
                    return;
                }
                nm8 nm8Var = this.a;
                if (nm8Var != null) {
                    nm8Var.b();
                    return;
                }
                return;
            }
        }
        nm8 nm8Var2 = this.a;
        if (nm8Var2 != null) {
            nm8Var2.b();
        }
    }

    @Override // km8
    public final int x0() {
        int i;
        tf6 tf6Var;
        sf6 sf6Var = this.b;
        if (sf6Var instanceof jy9) {
            int i2 = ((jy9) sf6Var).X;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        vf6 vf6Var = this.d;
        if (vf6Var != null && vf6Var.c > 0) {
            return this.d.c;
        }
        zkb zkbVar = this.c;
        pvb pvbVar = (zkbVar == null || (tf6Var = zkbVar.E0) == null) ? null : tf6Var.c;
        if (pvbVar == null || (i = pvbVar.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // km8
    public final float y0() {
        return 0.0f;
    }

    @Override // km8
    public final void Y() {
    }

    @Override // km8
    public final void L0(int i) {
    }

    @Override // km8
    public final void a0(float f) {
    }

    @Override // km8
    public final void f(long j) {
    }

    @Override // km8
    public final void B0(int i, ArrayList arrayList) {
    }

    @Override // km8
    public final void D0(Canvas canvas, int i, int i2) {
    }
}
