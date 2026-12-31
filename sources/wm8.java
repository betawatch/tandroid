// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wm8 extends Drawable implements js3, q2a {
    public final boolean H;
    public String I;
    public String J;
    public boolean K;
    public z77 L;
    public double M;
    public int N;
    public final r2a O;
    public float P;
    public float Q;
    public ijb R;
    public qj2 S;
    public Drawable T;
    public pf4 U;
    public boolean V;
    public boolean W;
    public mfc X;
    public int Y;
    public int Z;
    public final zn0 a;
    public boolean a0;
    public final ImageReceiver b;
    public boolean b0;
    public final int c;
    public boolean c0;
    public final ViewGroup d;
    public String e;
    public int e0;
    public String f;
    public int f0;
    public String h;
    public final int h0;
    public int i0;
    public byte j0;
    public int k0;
    public ore n;
    public ore r;
    public ore s;
    public ore w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int d0 = 0;
    public int g0 = ws7.d4;

    public wm8(int i, ViewGroup viewGroup, wue wueVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.o0(pm.M(6.0f));
        this.c = i;
        this.H = z;
        this.y = new RadialProgress2(viewGroup, wueVar);
        this.d = viewGroup;
        r2a r2aVar = new r2a(viewGroup);
        this.O = r2aVar;
        r2aVar.h = this;
        this.a = new zn0(180L, viewGroup, jp.a);
        this.h0 = ls3.q(i).k();
    }

    @Override // js3
    public final void G(boolean z) {
        c();
    }

    @Override // js3
    public final void S(String str) {
        c();
    }

    public final void a() {
        this.b.H();
        this.y.d();
    }

    public final void b(boolean z) {
        ore oreVar = this.n;
        if (oreVar != null) {
            oreVar.m(ave.v0(null, z ? ave.qc : ave.oe, false));
        }
        this.x.setColor(1711276032);
        ore oreVar2 = this.w;
        if (oreVar2 != null) {
            oreVar2.m(-1);
        }
        ijb ijbVar = this.R;
        if (ijbVar != null) {
            ijbVar.l = z ? ave.Ac : ave.bf;
        }
        boolean z2 = this.b0;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.a0) {
            radialProgress2.f(ave.We, ave.Xe, ave.Ye, ave.Ze);
            return;
        }
        r2a r2aVar = this.O;
        if (z) {
            int v0 = ave.v0(null, ave.hc, false);
            int v02 = ave.v0(null, ave.ic, false);
            int i = ave.kc;
            r2aVar.f(v0, v02, ave.v0(null, i, false), ave.v0(null, i, false), ave.v0(null, ave.jc, false));
            radialProgress2.f(ave.yc, ave.zc, ave.Ab, ave.Bb);
            return;
        }
        radialProgress2.f(ave.Te, ave.Ue, ave.fd, ave.gd);
        int v03 = ave.v0(null, ave.fe, false);
        int v04 = ave.v0(null, ave.ge, false);
        int i2 = ave.ie;
        r2aVar.f(v03, v04, ave.v0(null, i2, false), ave.v0(null, i2, false), ave.v0(null, ave.he, false));
    }

    public final void c() {
        pf4 pf4Var = this.U;
        if (pf4Var != null) {
            pf4Var.a();
        }
        this.d.invalidate();
    }

    public final void d(boolean z) {
        int width = getBounds().width() - pm.M(this.H ? 64.0f : 72.0f);
        if (this.d0 != width || z) {
            this.d0 = width;
            String str = this.e;
            if (str != null) {
                ore oreVar = this.n;
                if (oreVar == null) {
                    oreVar = new ore(str, 15.0f, pm.o());
                    this.n = oreVar;
                }
                oreVar.p(TextUtils.ellipsize(this.e, oreVar.a, width, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                ore oreVar2 = this.r;
                if (oreVar2 == null) {
                    oreVar2 = new ore(str2, 14.0f, null);
                    this.r = oreVar2;
                }
                oreVar2.p(TextUtils.ellipsize(this.f, oreVar2.a, width, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                ore oreVar3 = this.s;
                if (oreVar3 == null) {
                    oreVar3 = new ore(str3, 12.0f, null);
                    this.s = oreVar3;
                }
                oreVar3.p(TextUtils.ellipsize(this.h, oreVar3.a, width, TextUtils.TruncateAt.END));
            }
            if (this.K && this.w == null) {
                this.w = new ore(pm.h0(this.N, true, false), 12.0f, null);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable;
        Rect bounds = getBounds();
        if (this.g0 == 0 || bounds.isEmpty()) {
            return;
        }
        d(false);
        boolean z = this.a0;
        int i = 2;
        RadialProgress2 radialProgress2 = this.y;
        if (z || this.b0) {
            int i2 = bounds.left;
            boolean z2 = this.H;
            int M = i2 + (z2 ? 0 : pm.M(8.0f));
            int M2 = bounds.top + (z2 ? 0 : pm.M(3.0f));
            int M3 = this.b0 ? 0 : pm.M(3.0f);
            ore oreVar = this.n;
            if (oreVar != null) {
                oreVar.e(canvas, pm.M(56.0f) + M, pm.M(15.0f) + M2 + M3);
            }
            if (this.b0) {
                float f = this.a.e;
                if (this.r != null && f < 1.0f) {
                    canvas.save();
                    float f2 = 1.0f - f;
                    int i3 = M2 + M3;
                    canvas.scale(f2, f2, pm.M(56.0f) + M, pm.M(35.0f) + i3);
                    this.r.a.setAlpha((int) (f2 * 255.0f));
                    this.r.e(canvas, pm.M(56.0f) + M, pm.M(35.0f) + i3);
                    canvas.restore();
                }
                if (f > 0.0f) {
                    r2a r2aVar = this.O;
                    r2aVar.t = f;
                    r2aVar.h(qp8.C(56.0f, M, bounds.right), pm.M(30.0f));
                    canvas.save();
                    float M4 = pm.M(45.0f) + M;
                    this.P = M4;
                    float M5 = pm.M(21.0f) + M2 + M3;
                    this.Q = M5;
                    canvas.translate(M4, M5);
                    r2aVar.b(canvas);
                    canvas.restore();
                }
            }
            ore oreVar2 = this.s;
            if (oreVar2 != null) {
                oreVar2.e(canvas, pm.M(56.0f) + M, pm.M((this.b0 ? 20 : 2) + 34) + M3 + M2);
            }
            int M6 = pm.M(2.0f) + M;
            this.e0 = M6;
            int M7 = pm.M(5.0f) + M2;
            this.f0 = M7;
            radialProgress2.o(M6, M7, pm.M(44.0f) + pm.M(2.0f) + M, pm.M(44.0f) + pm.M(5.0f) + M2);
        } else {
            ImageReceiver imageReceiver = this.b;
            imageReceiver.setAlpha(this.g0 / 255.0f);
            imageReceiver.h0(bounds);
            imageReceiver.g(canvas);
            if (this.c0 && (drawable = this.T) != null) {
                int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
                int intrinsicHeight = (int) (this.T.getIntrinsicHeight() * 0.8f);
                int x = (int) vp1.x(imageReceiver.Q0, intrinsicWidth, 2.0f, imageReceiver.O0);
                int interpolation = (int) ((((imageReceiver.R0 / 2.0f) - intrinsicHeight) + imageReceiver.P0) - ((1.0f - t43.k.getInterpolation(imageReceiver.l1)) * pm.M(16.0f)));
                this.T.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.l1 * 5.0f) * 255.0f));
                this.T.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
                this.T.draw(canvas);
            }
            radialProgress2.o(bounds.centerX() - pm.M(22.0f), bounds.centerY() - pm.M(22.0f), pm.M(22.0f) + bounds.centerX(), pm.M(22.0f) + bounds.centerY());
            if (this.K && this.w != null) {
                canvas.drawRoundRect(pm.M(6.0f) + bounds.left, pm.M(6.0f) + bounds.top, bounds.left + this.w.c + pm.M(18.0f), pm.M(23.0f) + bounds.top, pm.M(8.5f), pm.M(8.5f), this.x);
                this.w.e(canvas, pm.M(12.0f) + bounds.left, pm.M(15.0f) + bounds.top);
            }
        }
        if (this.c0) {
            return;
        }
        z77 z77Var = this.L;
        if (z77Var == null || !z77Var.B4()) {
            pf4 pf4Var = this.U;
            if (pf4Var == null || !pf4Var.g) {
                if (this.b0) {
                    if (pf4Var != null && pf4Var.f) {
                        i = 4;
                    }
                    n(i, true);
                } else {
                    l(e());
                }
            } else if (this.b0) {
                n(3, true);
            } else {
                l(3);
            }
        } else if (sq5.z().t(this.J) == null) {
            radialProgress2.n(true, 1.0f);
            if (this.b0) {
                n(6, true);
            } else {
                l(6);
            }
        }
        if (this.b0) {
            l(e());
        }
        radialProgress2.draw(canvas);
    }

    public final int e() {
        boolean z = this.b0;
        if (z && this.a.f) {
            return !MediaController.x().G() ? 1 : 0;
        }
        if (this.K || z) {
            return 0;
        }
        if (!this.a0) {
            return 4;
        }
        pf4 pf4Var = this.U;
        return (pf4Var == null || !pf4Var.f) ? 2 : 5;
    }

    public final int f(int i) {
        if (this.b0) {
            return pm.M(63.0f);
        }
        if (this.a0) {
            return pm.M(56.0f);
        }
        int i2 = this.Y;
        if (i2 == 0) {
            return pm.M(100.0f);
        }
        return Math.min(Math.round((i / i2) * this.Z), this.H ? (i << 2) / 5 : (i * 5) / 4);
    }

    @Override // q2a
    public final void g(float f) {
        if (j()) {
            MediaController.x().f0(MediaController.x().y0, f);
            p(true);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.g0;
    }

    @Override // js3
    public final int getObserverTag() {
        return this.h0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // q2a
    public final void h(float f) {
        if (j()) {
            z77 z77Var = MediaController.x().y0;
            z77Var.b0 = f;
            z77Var.i0 = (int) (z77Var.P0() * f);
            p(true);
        }
    }

    @Override // js3
    public final void i(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.n(true, min);
        pf4 pf4Var = this.U;
        if (pf4Var != null) {
            pf4Var.a();
        }
        if (this.b0) {
            n(min >= 1.0f ? 4 : 3, true);
        } else {
            l(min >= 1.0f ? e() : 3);
        }
        this.d.invalidate();
    }

    public final boolean j() {
        return this.b0 && MediaController.x().H(this.L) && MediaController.x().y0 != null && MediaController.x().y0.m0 == this.H;
    }

    public final boolean k(float f, float f2, int i) {
        if (!this.b0 || this.j0 == 4) {
            return false;
        }
        if (i == 0) {
            int M = pm.M(36.0f);
            int M2 = pm.M(27.0f);
            if (f >= this.e0 + M2 && f <= r4 + M) {
                if (f2 >= this.f0 + M2 && f2 <= r7 + M) {
                    this.V = true;
                    return true;
                }
            }
        }
        boolean z = this.V;
        if (z) {
            if (i == 1) {
                pf4 pf4Var = this.U;
                if (pf4Var != null) {
                    TLRPC.Document document = pf4Var.b;
                    int i2 = pf4Var.a;
                    if (pf4Var.g) {
                        le4.I(i2).g(document);
                        pf4Var.a();
                    } else if (!pf4Var.f) {
                        le4.I(i2).a0(document, pf4Var.d, 2, 0);
                        pf4Var.a();
                    }
                    c();
                }
                this.V = false;
                return true;
            }
            if (i == 3) {
                this.V = false;
                return true;
            }
        }
        return z;
    }

    public final void l(int i) {
        if (this.i0 != i) {
            this.i0 = i;
            this.y.setIcon(i, true, true);
        }
    }

    @Override // js3
    public final void m(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.n(true, min);
        pf4 pf4Var = this.U;
        if (pf4Var != null) {
            pf4Var.a();
        }
        if (this.b0) {
            n(min >= 1.0f ? 4 : 3, true);
        } else {
            l(min >= 1.0f ? e() : 3);
        }
        this.d.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(int i, boolean z) {
        if (this.j0 != i) {
            this.j0 = i;
            this.y.j(i, true, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x02a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(z77 z77Var, mfc mfcVar, Object obj, int i, String str, boolean z) {
        boolean z2;
        boolean z3;
        TLRPC.Document document;
        int i2;
        double d;
        String str2 = this.I;
        this.Y = 0;
        this.Z = 0;
        this.L = z77Var;
        this.X = mfcVar;
        this.a0 = false;
        this.b0 = false;
        this.K = false;
        this.c0 = false;
        this.M = 0.0d;
        this.N = 0;
        this.J = str;
        this.I = null;
        this.U = null;
        int i3 = this.c;
        RadialProgress2 radialProgress2 = this.y;
        ImageReceiver imageReceiver = this.b;
        if (mfcVar != null && !(mfcVar instanceof vfc)) {
            if (mfcVar instanceof fgc) {
                TLRPC.Photo photo = ((fgc) mfcVar).photo;
                TLRPC.PhotoSize y = le4.y(photo.sizes, 40, false, null, false);
                TLRPC.PhotoSize y2 = le4.y(photo.sizes, pm.b1(false), true, y, true);
                if (y2 != null) {
                    int i4 = y2.w;
                    this.Y = i4;
                    int i5 = y2.h;
                    this.Z = i5;
                    Locale locale = Locale.US;
                    float f = pm.p;
                    String p = of4.p((int) (i4 / f), (int) (i5 / f), "_");
                    String concat = p.concat("_b");
                    this.I = !TextUtils.isEmpty(str) ? str : z77.Y0(mfcVar);
                    z3 = true;
                    imageReceiver.X(tq5.f(y2, photo), p, tq5.f(y, photo), concat, null, y2.size, null, obj, 1);
                    z2 = z3;
                }
            } else if ((mfcVar instanceof xfc) || (mfcVar instanceof mgc)) {
                z3 = true;
                if (mfcVar.geo != null) {
                    if (this.R == null) {
                        ijb c = lr3.c((ave.I.o() ? 3 : 6) * 0.12f, ave.Ac);
                        this.R = c;
                        c.s = true;
                        this.S = new qj2(c);
                    }
                    if (this.T == null) {
                        this.T = this.d.getContext().getResources().getDrawable(R.drawable.map_pin).mutate();
                    }
                    this.c0 = true;
                    this.Y = i;
                    int i6 = (i * 9) / 16;
                    this.Z = i6;
                    lyb lybVar = mfcVar.geo;
                    float f2 = pm.p;
                    imageReceiver.Y(tq5.p(o6g.b(lybVar, (int) (i / f2), (int) (i6 / f2), 15, Math.min(2, (int) Math.ceil(f2)))), null, null, null, this.S, obj, 0);
                    z2 = z3;
                }
            } else if ((mfcVar instanceof rfc) && (document = ((rfc) mfcVar).document) != null) {
                this.U = new pf4(i3, z77Var, document, str);
                this.I = !TextUtils.isEmpty(str) ? str : z77.Y0(mfcVar);
                if (z77.X3(document)) {
                    this.b0 = true;
                    this.e = z77.C1(document);
                    this.f = z77.A1(document);
                    int i7 = 0;
                    while (true) {
                        if (i7 >= document.attributes.size()) {
                            d = 0.0d;
                            break;
                        }
                        jvb jvbVar = document.attributes.get(i7);
                        if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                            d = jvbVar.duration;
                            break;
                        }
                        i7++;
                    }
                    if (z77.k3(document)) {
                        TLRPC.PhotoSize y3 = le4.y(document.thumbs, pm.M(22.0f), true, null, false);
                        radialProgress2.i(le4.y(document.thumbs, pm.M(44.0f), true, y3, true), y3, document, this.L);
                    } else {
                        String u0 = z77.u0(document, true);
                        if (TextUtils.isEmpty(u0)) {
                            radialProgress2.h(null, null, null);
                        } else {
                            radialProgress2.g(u0);
                        }
                    }
                    this.M = d;
                    this.h = pm.l0(j() ? MediaController.x().y0.i0 : 0, (int) this.M);
                    z3 = true;
                } else if (z77.Y4(document)) {
                    this.N = (int) Math.max(1L, Math.round(z77.K0(document)));
                    this.K = true;
                    TLRPC.PhotoSize y4 = le4.y(document.thumbs, pm.b1(false), true, null, true);
                    float f3 = i;
                    TLRPC.PhotoSize y5 = le4.y(document.thumbs, (int) (f3 / pm.p), false, y4, false);
                    tq5 d2 = tq5.d(y4, document);
                    tq5 d3 = tq5.d(y5, document);
                    int i8 = (int) (f3 / pm.p);
                    if (y4 != null) {
                        int i9 = y4.w;
                        this.Y = i9;
                        int i10 = y4.h;
                        this.Z = i10;
                        if (i9 != 0) {
                            i2 = (i10 * i8) / i9;
                            String p2 = of4.p(i8, i2, "_");
                            z3 = true;
                            imageReceiver.W(null, p2, d2, p2, d3, p2, null, 0L, null, obj, 0);
                        }
                        i2 = i8;
                        String p22 = of4.p(i8, i2, "_");
                        z3 = true;
                        imageReceiver.W(null, p22, d2, p22, d3, p22, null, 0L, null, obj, 0);
                    } else {
                        if (y5 != null) {
                            int i11 = y5.w;
                            this.Y = i11;
                            int i12 = y5.h;
                            this.Z = i12;
                            if (i11 != 0) {
                                i2 = (i12 * i8) / i11;
                                String p222 = of4.p(i8, i2, "_");
                                z3 = true;
                                imageReceiver.W(null, p222, d2, p222, d3, p222, null, 0L, null, obj, 0);
                            }
                        }
                        i2 = i8;
                        String p2222 = of4.p(i8, i2, "_");
                        z3 = true;
                        imageReceiver.W(null, p2222, d2, p2222, d3, p2222, null, 0L, null, obj, 0);
                    }
                } else {
                    z3 = true;
                    this.a0 = true;
                    this.e = le4.D(document);
                    String str3 = pm.j0(document.size, false, false) + " " + le4.C(document);
                    this.h = str3;
                    this.f = str3;
                }
                d(z3);
                z2 = z3;
            }
            this.W = z2;
            if (!z2) {
                imageReceiver.f();
            }
            if (!TextUtils.equals(str2, this.I)) {
                if (!TextUtils.isEmpty(str2)) {
                    ls3.q(i3).v(this);
                }
                if (!TextUtils.isEmpty(this.I)) {
                    ls3.q(i3).a(this.I, null, this);
                }
            }
            if (!this.b0) {
                radialProgress2.h(null, null, null);
                n(4, false);
            }
            p(z);
        }
        z2 = false;
        this.W = z2;
        if (!z2) {
        }
        if (!TextUtils.equals(str2, this.I)) {
        }
        if (!this.b0) {
        }
        p(z);
    }

    public final void p(boolean z) {
        int i;
        if (!this.b0 || this.L == null) {
            return;
        }
        z77 z77Var = MediaController.x().y0;
        boolean j = j();
        this.a.a(j, z);
        if (z77Var == null || !j) {
            i = 0;
        } else {
            i = z77Var.i0;
            r2a r2aVar = this.O;
            if (!r2aVar.e) {
                r2aVar.g(z77Var.b0);
                r2aVar.q = z77Var.g0;
            }
            r2aVar.i(z77Var);
        }
        if (this.k0 != i) {
            this.k0 = i;
            this.h = pm.l0(i, (int) this.M);
            d(true);
            this.d.invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.g0 = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
