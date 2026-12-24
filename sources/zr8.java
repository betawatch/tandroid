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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class zr8 extends Drawable implements mt3, m9a {
    public final boolean E;
    public String F;
    public String G;
    public boolean H;
    public fc7 I;
    public double J;
    public int K;
    public final n9a L;
    public float M;
    public float N;
    public tsb O;
    public tl2 P;
    public Drawable Q;
    public wg4 R;
    public boolean S;
    public boolean T;
    public TLRPC.MessageMedia U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final mn0 a;
    public final ImageReceiver b;
    public int b0;
    public final int c;
    public int c0;
    public final ViewGroup d;
    public String e;
    public final int e0;
    public String f;
    public int f0;
    public byte g0;
    public String h;
    public int h0;
    public dxb n;
    public dxb r;
    public dxb s;
    public dxb w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int a0 = 0;
    public int d0 = xw7.d4;

    public zr8(int i, ViewGroup viewGroup, k0c k0cVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.o0(bm.M(6.0f));
        this.c = i;
        this.E = z;
        this.y = new RadialProgress2(viewGroup, k0cVar);
        this.d = viewGroup;
        n9a n9aVar = new n9a(viewGroup);
        this.L = n9aVar;
        n9aVar.h = this;
        this.a = new mn0(180L, viewGroup, vo.a);
        this.e0 = ot3.q(i).k();
    }

    @Override // mt3
    public final void C(boolean z) {
        d();
    }

    @Override // mt3
    public final void N(String str) {
        d();
    }

    public final void a() {
        this.b.H();
        this.y.d();
    }

    public final void b(boolean z) {
        dxb dxbVar = this.n;
        if (dxbVar != null) {
            dxbVar.m(p0c.v0(null, z ? p0c.qc : p0c.oe, false));
        }
        this.x.setColor(1711276032);
        dxb dxbVar2 = this.w;
        if (dxbVar2 != null) {
            dxbVar2.m(-1);
        }
        tsb tsbVar = this.O;
        if (tsbVar != null) {
            tsbVar.l = z ? p0c.Ac : p0c.bf;
        }
        boolean z2 = this.Y;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.X) {
            radialProgress2.f(p0c.We, p0c.Xe, p0c.Ye, p0c.Ze);
            return;
        }
        n9a n9aVar = this.L;
        if (z) {
            int v0 = p0c.v0(null, p0c.hc, false);
            int v02 = p0c.v0(null, p0c.ic, false);
            int i = p0c.kc;
            n9aVar.f(v0, v02, p0c.v0(null, i, false), p0c.v0(null, i, false), p0c.v0(null, p0c.jc, false));
            radialProgress2.f(p0c.yc, p0c.zc, p0c.Ab, p0c.Bb);
            return;
        }
        radialProgress2.f(p0c.Te, p0c.Ue, p0c.fd, p0c.gd);
        int v03 = p0c.v0(null, p0c.fe, false);
        int v04 = p0c.v0(null, p0c.ge, false);
        int i2 = p0c.ie;
        n9aVar.f(v03, v04, p0c.v0(null, i2, false), p0c.v0(null, i2, false), p0c.v0(null, p0c.he, false));
    }

    @Override // m9a
    public final void c(float f) {
        if (j()) {
            MediaController.y().f0(MediaController.y().v0, f);
            p(true);
        }
    }

    public final void d() {
        wg4 wg4Var = this.R;
        if (wg4Var != null) {
            wg4Var.a();
        }
        this.d.invalidate();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable;
        Rect bounds = getBounds();
        if (this.d0 == 0 || bounds.isEmpty()) {
            return;
        }
        e(false);
        boolean z = this.X;
        int i = 2;
        RadialProgress2 radialProgress2 = this.y;
        if (z || this.Y) {
            int i2 = bounds.left;
            boolean z2 = this.E;
            int M = i2 + (z2 ? 0 : bm.M(8.0f));
            int M2 = bounds.top + (z2 ? 0 : bm.M(3.0f));
            int M3 = this.Y ? 0 : bm.M(3.0f);
            dxb dxbVar = this.n;
            if (dxbVar != null) {
                dxbVar.e(canvas, bm.M(56.0f) + M, bm.M(15.0f) + M2 + M3);
            }
            if (this.Y) {
                float f = this.a.e;
                if (this.r != null && f < 1.0f) {
                    canvas.save();
                    float f2 = 1.0f - f;
                    int i3 = M2 + M3;
                    canvas.scale(f2, f2, bm.M(56.0f) + M, bm.M(35.0f) + i3);
                    this.r.a.setAlpha((int) (f2 * 255.0f));
                    this.r.e(canvas, bm.M(56.0f) + M, bm.M(35.0f) + i3);
                    canvas.restore();
                }
                if (f > 0.0f) {
                    n9a n9aVar = this.L;
                    n9aVar.t = f;
                    n9aVar.h(vu8.C(56.0f, M, bounds.right), bm.M(30.0f));
                    canvas.save();
                    float M4 = bm.M(45.0f) + M;
                    this.M = M4;
                    float M5 = bm.M(21.0f) + M2 + M3;
                    this.N = M5;
                    canvas.translate(M4, M5);
                    n9aVar.b(canvas);
                    canvas.restore();
                }
            }
            dxb dxbVar2 = this.s;
            if (dxbVar2 != null) {
                dxbVar2.e(canvas, bm.M(56.0f) + M, bm.M((this.Y ? 20 : 2) + 34) + M3 + M2);
            }
            int M6 = bm.M(2.0f) + M;
            this.b0 = M6;
            int M7 = bm.M(5.0f) + M2;
            this.c0 = M7;
            radialProgress2.o(M6, M7, bm.M(44.0f) + bm.M(2.0f) + M, bm.M(44.0f) + bm.M(5.0f) + M2);
        } else {
            ImageReceiver imageReceiver = this.b;
            imageReceiver.setAlpha(this.d0 / 255.0f);
            imageReceiver.h0(bounds);
            imageReceiver.g(canvas);
            if (this.Z && (drawable = this.Q) != null) {
                int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
                int intrinsicHeight = (int) (this.Q.getIntrinsicHeight() * 0.8f);
                int y = (int) xr1.y(imageReceiver.N0, intrinsicWidth, 2.0f, imageReceiver.L0);
                int interpolation = (int) ((((imageReceiver.O0 / 2.0f) - intrinsicHeight) + imageReceiver.M0) - ((1.0f - a73.k.getInterpolation(imageReceiver.i1)) * bm.M(16.0f)));
                this.Q.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.i1 * 5.0f) * 255.0f));
                this.Q.setBounds(y, interpolation, intrinsicWidth + y, intrinsicHeight + interpolation);
                this.Q.draw(canvas);
            }
            radialProgress2.o(bounds.centerX() - bm.M(22.0f), bounds.centerY() - bm.M(22.0f), bm.M(22.0f) + bounds.centerX(), bm.M(22.0f) + bounds.centerY());
            if (this.H && this.w != null) {
                canvas.drawRoundRect(bm.M(6.0f) + bounds.left, bm.M(6.0f) + bounds.top, bounds.left + this.w.c + bm.M(18.0f), bm.M(23.0f) + bounds.top, bm.M(8.5f), bm.M(8.5f), this.x);
                this.w.e(canvas, bm.M(12.0f) + bounds.left, bm.M(15.0f) + bounds.top);
            }
        }
        if (this.Z) {
            return;
        }
        fc7 fc7Var = this.I;
        if (fc7Var == null || !fc7Var.x4()) {
            wg4 wg4Var = this.R;
            if (wg4Var == null || !wg4Var.g) {
                if (this.Y) {
                    if (wg4Var != null && wg4Var.f) {
                        i = 4;
                    }
                    n(i, true);
                } else {
                    l(f());
                }
            } else if (this.Y) {
                n(3, true);
            } else {
                l(3);
            }
        } else if (fu5.z().t(this.G) == null) {
            radialProgress2.n(true, 1.0f);
            if (this.Y) {
                n(6, true);
            } else {
                l(6);
            }
        }
        if (this.Y) {
            l(f());
        }
        radialProgress2.draw(canvas);
    }

    public final void e(boolean z) {
        int width = getBounds().width() - bm.M(this.E ? 64.0f : 72.0f);
        if (this.a0 != width || z) {
            this.a0 = width;
            String str = this.e;
            if (str != null) {
                dxb dxbVar = this.n;
                if (dxbVar == null) {
                    dxbVar = new dxb(str, 15.0f, bm.o());
                    this.n = dxbVar;
                }
                dxbVar.p(TextUtils.ellipsize(this.e, dxbVar.a, width, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                dxb dxbVar2 = this.r;
                if (dxbVar2 == null) {
                    dxbVar2 = new dxb(str2, 14.0f, null);
                    this.r = dxbVar2;
                }
                dxbVar2.p(TextUtils.ellipsize(this.f, dxbVar2.a, width, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                dxb dxbVar3 = this.s;
                if (dxbVar3 == null) {
                    dxbVar3 = new dxb(str3, 12.0f, null);
                    this.s = dxbVar3;
                }
                dxbVar3.p(TextUtils.ellipsize(this.h, dxbVar3.a, width, TextUtils.TruncateAt.END));
            }
            if (this.H && this.w == null) {
                this.w = new dxb(bm.h0(this.K, true, false), 12.0f, null);
            }
        }
    }

    public final int f() {
        boolean z = this.Y;
        if (z && this.a.f) {
            return !MediaController.y().G() ? 1 : 0;
        }
        if (this.H || z) {
            return 0;
        }
        if (!this.X) {
            return 4;
        }
        wg4 wg4Var = this.R;
        return (wg4Var == null || !wg4Var.f) ? 2 : 5;
    }

    @Override // m9a
    public final void g(float f) {
        if (j()) {
            fc7 fc7Var = MediaController.y().v0;
            fc7Var.b0 = f;
            fc7Var.i0 = (int) (fc7Var.P0() * f);
            p(true);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.d0;
    }

    @Override // mt3
    public final int getObserverTag() {
        return this.e0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // mt3
    public final void h(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.n(true, min);
        wg4 wg4Var = this.R;
        if (wg4Var != null) {
            wg4Var.a();
        }
        if (this.Y) {
            n(min >= 1.0f ? 4 : 3, true);
        } else {
            l(min >= 1.0f ? f() : 3);
        }
        this.d.invalidate();
    }

    public final int i(int i) {
        if (this.Y) {
            return bm.M(63.0f);
        }
        if (this.X) {
            return bm.M(56.0f);
        }
        int i2 = this.V;
        if (i2 == 0) {
            return bm.M(100.0f);
        }
        return Math.min(Math.round((i / i2) * this.W), this.E ? (i << 2) / 5 : (i * 5) / 4);
    }

    public final boolean j() {
        return this.Y && MediaController.y().H(this.I) && MediaController.y().v0 != null && MediaController.y().v0.m0 == this.E;
    }

    public final boolean k(float f, float f2, int i) {
        if (!this.Y || this.g0 == 4) {
            return false;
        }
        if (i == 0) {
            int M = bm.M(36.0f);
            int M2 = bm.M(27.0f);
            if (f >= this.b0 + M2 && f <= r4 + M) {
                if (f2 >= this.c0 + M2 && f2 <= r7 + M) {
                    this.S = true;
                    return true;
                }
            }
        }
        boolean z = this.S;
        if (z) {
            if (i == 1) {
                wg4 wg4Var = this.R;
                if (wg4Var != null) {
                    TLRPC.Document document = wg4Var.b;
                    int i2 = wg4Var.a;
                    if (wg4Var.g) {
                        uf4.I(i2).g(document);
                        wg4Var.a();
                    } else if (!wg4Var.f) {
                        uf4.I(i2).a0(document, wg4Var.d, 2, 0);
                        wg4Var.a();
                    }
                    d();
                }
                this.S = false;
                return true;
            }
            if (i == 3) {
                this.S = false;
                return true;
            }
        }
        return z;
    }

    public final void l(int i) {
        if (this.f0 != i) {
            this.f0 = i;
            this.y.setIcon(i, true, true);
        }
    }

    @Override // mt3
    public final void m(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.n(true, min);
        wg4 wg4Var = this.R;
        if (wg4Var != null) {
            wg4Var.a();
        }
        if (this.Y) {
            n(min >= 1.0f ? 4 : 3, true);
        } else {
            l(min >= 1.0f ? f() : 3);
        }
        this.d.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(int i, boolean z) {
        if (this.g0 != i) {
            this.g0 = i;
            this.y.j(i, true, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x02a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(fc7 fc7Var, TLRPC.MessageMedia messageMedia, Object obj, int i, String str, boolean z) {
        boolean z2;
        boolean z3;
        TLRPC.Document document;
        int i2;
        double d;
        String str2 = this.F;
        this.V = 0;
        this.W = 0;
        this.I = fc7Var;
        this.U = messageMedia;
        this.X = false;
        this.Y = false;
        this.H = false;
        this.Z = false;
        this.J = 0.0d;
        this.K = 0;
        this.G = str;
        this.F = null;
        this.R = null;
        int i3 = this.c;
        RadialProgress2 radialProgress2 = this.y;
        ImageReceiver imageReceiver = this.b;
        if (messageMedia != null && !(messageMedia instanceof TLRPC.TL_messageMediaEmpty)) {
            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) messageMedia).photo;
                TLRPC.PhotoSize y = uf4.y(photo.sizes, 40, false, null, false);
                TLRPC.PhotoSize y2 = uf4.y(photo.sizes, bm.b1(false), true, y, true);
                if (y2 != null) {
                    int i4 = y2.w;
                    this.V = i4;
                    int i5 = y2.h;
                    this.W = i5;
                    Locale locale = Locale.US;
                    float f = bm.p;
                    String m = ho4.m((int) (i4 / f), (int) (i5 / f), "_");
                    String concat = m.concat("_b");
                    this.F = !TextUtils.isEmpty(str) ? str : fc7.Y0(messageMedia);
                    z3 = true;
                    imageReceiver.X(gu5.f(y2, photo), m, gu5.f(y, photo), concat, null, y2.size, null, obj, 1);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) {
                z3 = true;
                if (messageMedia.geo != null) {
                    if (this.O == null) {
                        tsb c = os3.c((p0c.I.o() ? 3 : 6) * 0.12f, p0c.Ac);
                        this.O = c;
                        c.s = true;
                        this.P = new tl2(c);
                    }
                    if (this.Q == null) {
                        this.Q = this.d.getContext().getResources().getDrawable(R.drawable.map_pin).mutate();
                    }
                    this.Z = true;
                    this.V = i;
                    int i6 = (i * 9) / 16;
                    this.W = i6;
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    float f2 = bm.p;
                    imageReceiver.Y(gu5.p(vbd.b(geoPoint, (int) (i / f2), (int) (i6 / f2), 15, Math.min(2, (int) Math.ceil(f2)))), null, null, null, this.P, obj, 0);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) messageMedia).document) != null) {
                this.R = new wg4(i3, fc7Var, document, str);
                this.F = !TextUtils.isEmpty(str) ? str : fc7.Y0(messageMedia);
                if (fc7.T3(document)) {
                    this.Y = true;
                    this.e = fc7.B1(document);
                    this.f = fc7.z1(document);
                    int i7 = 0;
                    while (true) {
                        if (i7 >= document.attributes.size()) {
                            d = 0.0d;
                            break;
                        }
                        TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i7);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                            d = documentAttribute.duration;
                            break;
                        }
                        i7++;
                    }
                    if (fc7.g3(document)) {
                        TLRPC.PhotoSize y3 = uf4.y(document.thumbs, bm.M(22.0f), true, null, false);
                        radialProgress2.i(uf4.y(document.thumbs, bm.M(44.0f), true, y3, true), y3, document, this.I);
                    } else {
                        String u0 = fc7.u0(document, true);
                        if (TextUtils.isEmpty(u0)) {
                            radialProgress2.h(null, null, null);
                        } else {
                            radialProgress2.g(u0);
                        }
                    }
                    this.J = d;
                    this.h = bm.l0(j() ? MediaController.y().v0.i0 : 0, (int) this.J);
                    z3 = true;
                } else if (fc7.U4(document)) {
                    this.K = (int) Math.max(1L, Math.round(fc7.K0(document)));
                    this.H = true;
                    TLRPC.PhotoSize y4 = uf4.y(document.thumbs, bm.b1(false), true, null, true);
                    float f3 = i;
                    TLRPC.PhotoSize y5 = uf4.y(document.thumbs, (int) (f3 / bm.p), false, y4, false);
                    gu5 c2 = gu5.c(y4, document);
                    gu5 c3 = gu5.c(y5, document);
                    int i8 = (int) (f3 / bm.p);
                    if (y4 != null) {
                        int i9 = y4.w;
                        this.V = i9;
                        int i10 = y4.h;
                        this.W = i10;
                        if (i9 != 0) {
                            i2 = (i10 * i8) / i9;
                            String m2 = ho4.m(i8, i2, "_");
                            z3 = true;
                            imageReceiver.W(null, m2, c2, m2, c3, m2, null, 0L, null, obj, 0);
                        }
                        i2 = i8;
                        String m22 = ho4.m(i8, i2, "_");
                        z3 = true;
                        imageReceiver.W(null, m22, c2, m22, c3, m22, null, 0L, null, obj, 0);
                    } else {
                        if (y5 != null) {
                            int i11 = y5.w;
                            this.V = i11;
                            int i12 = y5.h;
                            this.W = i12;
                            if (i11 != 0) {
                                i2 = (i12 * i8) / i11;
                                String m222 = ho4.m(i8, i2, "_");
                                z3 = true;
                                imageReceiver.W(null, m222, c2, m222, c3, m222, null, 0L, null, obj, 0);
                            }
                        }
                        i2 = i8;
                        String m2222 = ho4.m(i8, i2, "_");
                        z3 = true;
                        imageReceiver.W(null, m2222, c2, m2222, c3, m2222, null, 0L, null, obj, 0);
                    }
                } else {
                    z3 = true;
                    this.X = true;
                    this.e = uf4.D(document);
                    String str3 = bm.j0(document.size, false, false) + " " + uf4.C(document);
                    this.h = str3;
                    this.f = str3;
                }
                e(z3);
                z2 = z3;
            }
            this.T = z2;
            if (!z2) {
                imageReceiver.f();
            }
            if (!TextUtils.equals(str2, this.F)) {
                if (!TextUtils.isEmpty(str2)) {
                    ot3.q(i3).v(this);
                }
                if (!TextUtils.isEmpty(this.F)) {
                    ot3.q(i3).a(this.F, null, this);
                }
            }
            if (!this.Y) {
                radialProgress2.h(null, null, null);
                n(4, false);
            }
            p(z);
        }
        z2 = false;
        this.T = z2;
        if (!z2) {
        }
        if (!TextUtils.equals(str2, this.F)) {
        }
        if (!this.Y) {
        }
        p(z);
    }

    public final void p(boolean z) {
        int i;
        if (!this.Y || this.I == null) {
            return;
        }
        fc7 fc7Var = MediaController.y().v0;
        boolean j = j();
        this.a.a(j, z);
        if (fc7Var == null || !j) {
            i = 0;
        } else {
            i = fc7Var.i0;
            n9a n9aVar = this.L;
            if (!n9aVar.e) {
                n9aVar.g(fc7Var.b0);
                n9aVar.q = fc7Var.g0;
            }
            n9aVar.i(fc7Var);
        }
        if (this.h0 != i) {
            this.h0 = i;
            this.h = bm.l0(i, (int) this.J);
            e(true);
            this.d.invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.d0 = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
