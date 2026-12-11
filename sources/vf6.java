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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class vf6 implements am8 {
    public static vf6 E;
    public dm8 a;
    public rf6 b;
    public ukb c;
    public uf6 d;
    public bm8 e;
    public xf6 f;
    public sf6 h;
    public VideoSink n;
    public fz9 r;
    public boolean s;
    public final tf6 w = new tf6(this, 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(rf6 rf6Var) {
        dm8 dm8Var;
        vf6 vf6Var = E;
        return (rf6Var == null || vf6Var == null || vf6Var.b != rf6Var || (dm8Var = vf6Var.a) == null || !dm8Var.f() || vf6Var.a.c == 0) ? false : true;
    }

    @Override // am8
    public final boolean G() {
        return true;
    }

    @Override // am8
    public final boolean H(boolean z, float f, t6a t6aVar) {
        return false;
    }

    @Override // am8
    public final boolean H0() {
        return true;
    }

    @Override // am8
    public final boolean I() {
        return false;
    }

    @Override // am8
    public final boolean K0() {
        return false;
    }

    @Override // am8
    public final void L(Rect rect) {
        rect.setEmpty();
    }

    @Override // am8
    public final View M(LaunchActivity launchActivity) {
        rf6 rf6Var = this.b;
        return new sf6(launchActivity, rf6Var != null ? rf6Var.e : djc.t0);
    }

    @Override // am8
    public final void N(View view) {
        if (view == this.h) {
            uf6 uf6Var = this.d;
            if (uf6Var != null) {
                uf6Var.a = null;
            }
            this.h = null;
        }
        sf6 sf6Var = (sf6) view;
        lvb lvbVar = sf6Var.c;
        if (lvbVar != null) {
            lvbVar.e();
        }
        sf6Var.y = false;
        sf6Var.f(false, false);
    }

    @Override // am8
    public final void Q(View view) {
        sf6 sf6Var;
        rf6 rf6Var = this.b;
        if (rf6Var == null || view != (sf6Var = this.h)) {
            return;
        }
        if (rf6Var instanceof ay9) {
            this.r = ((ay9) rf6Var).U;
            this.s = true;
            sf6Var.a(rf6Var);
        } else {
            tx9 tx9Var = (tx9) rf6Var;
            this.n = tx9Var.b0;
            g().a = this.h.getSink();
            tx9Var.L(g());
        }
        this.b.F(1.0f);
        d(true);
    }

    @Override // am8
    public final View R() {
        return null;
    }

    @Override // am8
    public final boolean S() {
        rf6 rf6Var;
        ukb ukbVar = this.c;
        return (ukbVar == null || ukbVar.H0 || (rf6Var = this.b) == null || ukbVar.B0 != rf6Var) ? false : true;
    }

    @Override // am8
    public final void T(em8 em8Var) {
        rf6 rf6Var = this.b;
        if (rf6Var == null) {
            return;
        }
        if (rf6Var instanceof ay9) {
            ay9 ay9Var = (ay9) rf6Var;
            this.r = ay9Var.U;
            this.s = true;
            xf6 xf6Var = new xf6(em8Var);
            this.f = xf6Var;
            ay9Var.L(xf6Var);
            return;
        }
        tx9 tx9Var = (tx9) rf6Var;
        this.e = new bm8(em8Var);
        g().a = this.e;
        this.n = tx9Var.b0;
        tx9Var.L(g());
    }

    @Override // am8
    public final int U() {
        return 0;
    }

    @Override // am8
    public final int X() {
        int i;
        sf6 sf6Var;
        rf6 rf6Var = this.b;
        if (rf6Var instanceof ay9) {
            int i2 = ((ay9) rf6Var).W;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        uf6 uf6Var = this.d;
        if (uf6Var != null && uf6Var.b > 0) {
            return this.d.b;
        }
        ukb ukbVar = this.c;
        lvb lvbVar = (ukbVar == null || (sf6Var = ukbVar.E0) == null) ? null : sf6Var.c;
        if (lvbVar == null || (i = lvbVar.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // am8
    public final boolean a0() {
        rf6 rf6Var = this.b;
        return (rf6Var == null || rf6Var.w) ? false : true;
    }

    @Override // am8
    public final void b() {
        if (this.y) {
            return;
        }
        this.y = true;
        rf6 rf6Var = this.b;
        if (rf6Var != null) {
            rf6Var.F(0.0f);
        }
    }

    @Override // am8
    public final boolean b0() {
        return true;
    }

    public final void c(rf6 rf6Var) {
        rf6 rf6Var2 = this.b;
        if (rf6Var2 != rf6Var) {
            if (rf6Var2 instanceof ay9) {
                ((ay9) rf6Var2).Y = null;
            }
            this.b = rf6Var;
            if (rf6Var instanceof ay9) {
                ((ay9) rf6Var).Y = new tf6(this, (byte) 0);
            }
        }
    }

    public final void d(boolean z) {
        ikb ikbVar;
        ukb ukbVar = this.c;
        if (ukbVar == null || (ikbVar = ukbVar.s) == null) {
            return;
        }
        ikbVar.setVisibility(z ? 8 : 0);
    }

    @Override // am8
    public final un8 e0() {
        return null;
    }

    @Override // am8
    public final boolean f() {
        return !this.y;
    }

    public final uf6 g() {
        uf6 uf6Var = this.d;
        if (uf6Var != null) {
            return uf6Var;
        }
        uf6 uf6Var2 = new uf6(this);
        this.d = uf6Var2;
        return uf6Var2;
    }

    @Override // am8
    public final long getDuration() {
        return 0L;
    }

    @Override // am8
    public final void i() {
        if (this.y) {
            this.y = false;
            rf6 rf6Var = this.b;
            if (rf6Var != null) {
                rf6Var.F(1.0f);
            }
        }
    }

    @Override // am8
    public final boolean j0() {
        return false;
    }

    @Override // am8
    public final long k() {
        return 0L;
    }

    @Override // am8
    public final void l(View view) {
        VideoSink videoSink;
        d(false);
        if (view == this.h) {
            uf6 uf6Var = this.d;
            if (uf6Var != null) {
                uf6Var.a = null;
            }
            rf6 rf6Var = this.b;
            if ((rf6Var instanceof tx9) && (videoSink = this.n) != null) {
                ((tx9) rf6Var).L(videoSink);
            }
            rf6 rf6Var2 = this.b;
            if ((rf6Var2 instanceof ay9) && this.s) {
                ((ay9) rf6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override // am8
    public final void l0() {
        VideoSink videoSink;
        this.y = false;
        rf6 rf6Var = this.b;
        ukb ukbVar = this.c;
        boolean z = (this.h == null && this.n == null && !this.s) ? false : true;
        this.a = null;
        c(null);
        uf6 uf6Var = this.d;
        if (uf6Var != null) {
            uf6Var.a = null;
        }
        bm8 bm8Var = this.e;
        if (bm8Var != null) {
            bm8Var.a();
            this.e = null;
        }
        if (!z || ukbVar == null) {
            this.c = null;
            if (rf6Var != null && !rf6Var.w && (ukbVar == null || ukbVar.B0 != rf6Var)) {
                if (rf6Var.n || rf6Var == rf6.N) {
                    rf6Var.d();
                } else {
                    rf6Var.h();
                }
            }
            xf6 xf6Var = this.f;
            if (xf6Var != null) {
                em8 em8Var = xf6Var.a;
                SurfaceTexture surfaceTexture = em8Var.a;
                em8Var.a = null;
                this.f = null;
                xf6Var.c(surfaceTexture);
                return;
            }
            return;
        }
        d(false);
        if ((rf6Var instanceof tx9) && (videoSink = this.n) != null) {
            ((tx9) rf6Var).L(videoSink);
        }
        if ((rf6Var instanceof ay9) && this.s) {
            ((ay9) rf6Var).L(this.r);
        }
        this.n = null;
        this.r = null;
        this.s = false;
        xf6 xf6Var2 = this.f;
        if (xf6Var2 != null) {
            em8 em8Var2 = xf6Var2.a;
            SurfaceTexture surfaceTexture2 = em8Var2.a;
            em8Var2.a = null;
            this.f = null;
            xf6Var2.c(surfaceTexture2);
        }
        this.c = null;
        ukbVar.o(false);
    }

    @Override // am8
    public final int p() {
        return 0;
    }

    @Override // am8
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            rf6 rf6Var = this.b;
            if ((rf6Var instanceof ay9) && this.s) {
                ((ay9) rf6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            xf6 xf6Var = this.f;
            this.f = null;
            if (xf6Var != null) {
                xf6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        bm8 bm8Var = this.e;
        this.e = null;
        uf6 uf6Var = this.d;
        if (uf6Var != null) {
            uf6Var.a = null;
        }
        rf6 rf6Var2 = this.b;
        if ((rf6Var2 instanceof tx9) && (videoSink = this.n) != null) {
            ((tx9) rf6Var2).L(videoSink);
        }
        this.n = null;
        if (bm8Var != null) {
            bm8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // am8
    public final void s0(View view) {
        this.h = (sf6) view;
    }

    @Override // am8
    public final void t0() {
        LaunchActivity launchActivity;
        rf6 rf6Var = this.b;
        if (rf6Var != null) {
            int i = rf6Var.e;
            if (!rf6Var.w) {
                if (i != djc.t0 && (launchActivity = LaunchActivity.I1) != null) {
                    launchActivity.N0(i);
                }
                e S = LaunchActivity.S();
                TL_stories.StoryItem t = li7.s1(i).O1().t(rf6Var.c, rf6Var.b);
                if (t == null) {
                    t = rf6Var.a;
                }
                if (S != null && t != null && S.getContext() != null) {
                    S.getOrCreateStoryViewer().E(i, S.getContext(), t, null);
                    return;
                }
                dm8 dm8Var = this.a;
                if (dm8Var != null) {
                    dm8Var.b();
                    return;
                }
                return;
            }
        }
        dm8 dm8Var2 = this.a;
        if (dm8Var2 != null) {
            dm8Var2.b();
        }
    }

    @Override // am8
    public final int v0() {
        int i;
        sf6 sf6Var;
        rf6 rf6Var = this.b;
        if (rf6Var instanceof ay9) {
            int i2 = ((ay9) rf6Var).X;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        uf6 uf6Var = this.d;
        if (uf6Var != null && uf6Var.c > 0) {
            return this.d.c;
        }
        ukb ukbVar = this.c;
        lvb lvbVar = (ukbVar == null || (sf6Var = ukbVar.E0) == null) ? null : sf6Var.c;
        if (lvbVar == null || (i = lvbVar.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // am8
    public final float x0() {
        return 0.0f;
    }

    @Override // am8
    public final boolean z() {
        return false;
    }

    @Override // am8
    public final void W() {
    }

    @Override // am8
    public final void L0(int i) {
    }

    @Override // am8
    public final void Y(float f) {
    }

    @Override // am8
    public final void e(long j) {
    }

    @Override // am8
    public final void B0(int i, ArrayList arrayList) {
    }

    @Override // am8
    public final void E0(Canvas canvas, int i, int i2) {
    }
}
