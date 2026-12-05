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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zn8 extends Drawable implements ms3, j5a {
    public final boolean E;
    public String F;
    public String G;
    public boolean H;
    public e97 I;
    public double J;
    public int K;
    public final k5a L;
    public float M;
    public float N;
    public pnb O;
    public yk2 P;
    public Drawable Q;
    public bg4 R;
    public boolean S;
    public boolean T;
    public TLRPC.MessageMedia U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final dn0 a;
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
    public asb n;
    public asb r;
    public asb s;
    public asb w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int a0 = 0;
    public int d0 = rt7.d4;

    public zn8(int i, ViewGroup viewGroup, hvb hvbVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.q0(pl.M(6.0f));
        this.c = i;
        this.E = z;
        this.y = new RadialProgress2(viewGroup, hvbVar);
        this.d = viewGroup;
        k5a k5aVar = new k5a(viewGroup);
        this.L = k5aVar;
        k5aVar.h = this;
        this.a = new dn0(180L, viewGroup, io.a);
        this.e0 = os3.q(i).k();
    }

    @Override // ms3
    public final void C(boolean z) {
        c();
    }

    @Override // ms3
    public final void O(String str) {
        c();
    }

    public final void a() {
        this.b.I();
        this.y.e();
    }

    public final void b(boolean z) {
        asb asbVar = this.n;
        if (asbVar != null) {
            asbVar.m(lvb.w0(null, z ? lvb.wc : lvb.ue, false));
        }
        this.x.setColor(1711276032);
        asb asbVar2 = this.w;
        if (asbVar2 != null) {
            asbVar2.m(-1);
        }
        pnb pnbVar = this.O;
        if (pnbVar != null) {
            pnbVar.m = z ? lvb.Gc : lvb.hf;
        }
        boolean z2 = this.Y;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.X) {
            radialProgress2.g(lvb.cf, lvb.df, lvb.ef, lvb.ff);
            return;
        }
        k5a k5aVar = this.L;
        if (z) {
            int w0 = lvb.w0(null, lvb.nc, false);
            int w02 = lvb.w0(null, lvb.oc, false);
            int i = lvb.qc;
            k5aVar.f(w0, w02, lvb.w0(null, i, false), lvb.w0(null, i, false), lvb.w0(null, lvb.pc, false));
            radialProgress2.g(lvb.Ec, lvb.Fc, lvb.Gb, lvb.Hb);
            return;
        }
        radialProgress2.g(lvb.Ze, lvb.af, lvb.ld, lvb.md);
        int w03 = lvb.w0(null, lvb.le, false);
        int w04 = lvb.w0(null, lvb.me, false);
        int i2 = lvb.oe;
        k5aVar.f(w03, w04, lvb.w0(null, i2, false), lvb.w0(null, i2, false), lvb.w0(null, lvb.ne, false));
    }

    public final void c() {
        bg4 bg4Var = this.R;
        if (bg4Var != null) {
            bg4Var.a();
        }
        this.d.invalidate();
    }

    public final void d(boolean z) {
        int width = getBounds().width() - pl.M(this.E ? 64.0f : 72.0f);
        if (this.a0 != width || z) {
            this.a0 = width;
            String str = this.e;
            if (str != null) {
                asb asbVar = this.n;
                if (asbVar == null) {
                    asbVar = new asb(str, 15.0f, pl.o());
                    this.n = asbVar;
                }
                asbVar.p(TextUtils.ellipsize(this.e, asbVar.a, width, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                asb asbVar2 = this.r;
                if (asbVar2 == null) {
                    asbVar2 = new asb(str2, 14.0f, null);
                    this.r = asbVar2;
                }
                asbVar2.p(TextUtils.ellipsize(this.f, asbVar2.a, width, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                asb asbVar3 = this.s;
                if (asbVar3 == null) {
                    asbVar3 = new asb(str3, 12.0f, null);
                    this.s = asbVar3;
                }
                asbVar3.p(TextUtils.ellipsize(this.h, asbVar3.a, width, TextUtils.TruncateAt.END));
            }
            if (this.H && this.w == null) {
                this.w = new asb(pl.h0(this.K, true, false), 12.0f, null);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable;
        Rect bounds = getBounds();
        if (this.d0 == 0 || bounds.isEmpty()) {
            return;
        }
        d(false);
        boolean z = this.X;
        int i = 2;
        RadialProgress2 radialProgress2 = this.y;
        if (z || this.Y) {
            int i2 = bounds.left;
            boolean z2 = this.E;
            int M = i2 + (z2 ? 0 : pl.M(8.0f));
            int M2 = bounds.top + (z2 ? 0 : pl.M(3.0f));
            int M3 = this.Y ? 0 : pl.M(3.0f);
            asb asbVar = this.n;
            if (asbVar != null) {
                asbVar.e(canvas, pl.M(56.0f) + M, pl.M(15.0f) + M2 + M3);
            }
            if (this.Y) {
                float f = this.a.e;
                if (this.r != null && f < 1.0f) {
                    canvas.save();
                    float f2 = 1.0f - f;
                    int i3 = M2 + M3;
                    canvas.scale(f2, f2, pl.M(56.0f) + M, pl.M(35.0f) + i3);
                    this.r.a.setAlpha((int) (f2 * 255.0f));
                    this.r.e(canvas, pl.M(56.0f) + M, pl.M(35.0f) + i3);
                    canvas.restore();
                }
                if (f > 0.0f) {
                    k5a k5aVar = this.L;
                    k5aVar.t = f;
                    k5aVar.h(xq8.B(56.0f, M, bounds.right), pl.M(30.0f));
                    canvas.save();
                    float M4 = pl.M(45.0f) + M;
                    this.M = M4;
                    float M5 = pl.M(21.0f) + M2 + M3;
                    this.N = M5;
                    canvas.translate(M4, M5);
                    k5aVar.b(canvas);
                    canvas.restore();
                }
            }
            asb asbVar2 = this.s;
            if (asbVar2 != null) {
                asbVar2.e(canvas, pl.M(56.0f) + M, pl.M((this.Y ? 20 : 2) + 34) + M3 + M2);
            }
            int M6 = pl.M(2.0f) + M;
            this.b0 = M6;
            int M7 = pl.M(5.0f) + M2;
            this.c0 = M7;
            radialProgress2.p(M6, M7, pl.M(44.0f) + pl.M(2.0f) + M, pl.M(44.0f) + pl.M(5.0f) + M2);
        } else {
            ImageReceiver imageReceiver = this.b;
            imageReceiver.setAlpha(this.d0 / 255.0f);
            imageReceiver.j0(bounds);
            imageReceiver.h(canvas, null);
            if (this.Z && (drawable = this.Q) != null) {
                int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
                int intrinsicHeight = (int) (this.Q.getIntrinsicHeight() * 0.8f);
                int y = (int) cq1.y(imageReceiver.N0, intrinsicWidth, 2.0f, imageReceiver.L0);
                int interpolation = (int) ((((imageReceiver.O0 / 2.0f) - intrinsicHeight) + imageReceiver.M0) - ((1.0f - j63.k.getInterpolation(imageReceiver.i1)) * pl.M(16.0f)));
                this.Q.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.i1 * 5.0f) * 255.0f));
                this.Q.setBounds(y, interpolation, intrinsicWidth + y, intrinsicHeight + interpolation);
                this.Q.draw(canvas);
            }
            radialProgress2.p(bounds.centerX() - pl.M(22.0f), bounds.centerY() - pl.M(22.0f), pl.M(22.0f) + bounds.centerX(), pl.M(22.0f) + bounds.centerY());
            if (this.H && this.w != null) {
                canvas.drawRoundRect(pl.M(6.0f) + bounds.left, pl.M(6.0f) + bounds.top, bounds.left + this.w.c + pl.M(18.0f), pl.M(23.0f) + bounds.top, pl.M(8.5f), pl.M(8.5f), this.x);
                this.w.e(canvas, pl.M(12.0f) + bounds.left, pl.M(15.0f) + bounds.top);
            }
        }
        if (this.Z) {
            return;
        }
        e97 e97Var = this.I;
        if (e97Var == null || !e97Var.o4()) {
            bg4 bg4Var = this.R;
            if (bg4Var == null || !bg4Var.g) {
                if (this.Y) {
                    if (bg4Var != null && bg4Var.f) {
                        i = 4;
                    }
                    n(i, true);
                } else {
                    l(e());
                }
            } else if (this.Y) {
                n(3, true);
            } else {
                l(3);
            }
        } else if (kr5.z().t(this.G) == null) {
            radialProgress2.o(true, 1.0f);
            if (this.Y) {
                n(6, true);
            } else {
                l(6);
            }
        }
        if (this.Y) {
            l(e());
        }
        radialProgress2.draw(canvas);
    }

    public final int e() {
        boolean z = this.Y;
        if (z && this.a.f) {
            return !MediaController.z().G() ? 1 : 0;
        }
        if (this.H || z) {
            return 0;
        }
        if (!this.X) {
            return 4;
        }
        bg4 bg4Var = this.R;
        return (bg4Var == null || !bg4Var.f) ? 2 : 5;
    }

    public final int f(int i) {
        if (this.Y) {
            return pl.M(63.0f);
        }
        if (this.X) {
            return pl.M(56.0f);
        }
        int i2 = this.V;
        if (i2 == 0) {
            return pl.M(100.0f);
        }
        return Math.min(Math.round((i / i2) * this.W), this.E ? (i << 2) / 5 : (i * 5) / 4);
    }

    @Override // j5a
    public final void g(float f) {
        if (j()) {
            MediaController.z().k0(MediaController.z().v0, f);
            p(true);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.d0;
    }

    @Override // ms3
    public final int getObserverTag() {
        return this.e0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // j5a
    public final void h(float f) {
        if (j()) {
            e97 e97Var = MediaController.z().v0;
            e97Var.b0 = f;
            e97Var.i0 = (int) (e97Var.M0() * f);
            p(true);
        }
    }

    @Override // ms3
    public final void i(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.o(true, min);
        bg4 bg4Var = this.R;
        if (bg4Var != null) {
            bg4Var.a();
        }
        if (this.Y) {
            n(min >= 1.0f ? 4 : 3, true);
        } else {
            l(min >= 1.0f ? e() : 3);
        }
        this.d.invalidate();
    }

    public final boolean j() {
        return this.Y && MediaController.z().H(this.I) && MediaController.z().v0 != null && MediaController.z().v0.m0 == this.E;
    }

    public final boolean k(float f, float f2, int i) {
        if (!this.Y || this.g0 == 4) {
            return false;
        }
        if (i == 0) {
            int M = pl.M(36.0f);
            int M2 = pl.M(27.0f);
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
                bg4 bg4Var = this.R;
                if (bg4Var != null) {
                    TLRPC.Document document = bg4Var.b;
                    int i2 = bg4Var.a;
                    if (bg4Var.g) {
                        ze4.H(i2).g(document);
                        bg4Var.a();
                    } else if (!bg4Var.f) {
                        ze4.H(i2).Z(document, bg4Var.d, 2, 0);
                        bg4Var.a();
                    }
                    c();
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

    @Override // ms3
    public final void m(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.o(true, min);
        bg4 bg4Var = this.R;
        if (bg4Var != null) {
            bg4Var.a();
        }
        if (this.Y) {
            n(min >= 1.0f ? 4 : 3, true);
        } else {
            l(min >= 1.0f ? e() : 3);
        }
        this.d.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(int i, boolean z) {
        if (this.g0 != i) {
            this.g0 = i;
            this.y.k(i, true, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x02a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(e97 e97Var, TLRPC.MessageMedia messageMedia, e97 e97Var2, int i, String str, boolean z) {
        boolean z2;
        boolean z3;
        TLRPC.Document document;
        int i2;
        double d;
        String str2 = this.F;
        this.V = 0;
        this.W = 0;
        this.I = e97Var;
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
                TLRPC.PhotoSize x = ze4.x(photo.sizes, 40, false, null, false);
                TLRPC.PhotoSize x2 = ze4.x(photo.sizes, pl.Z0(false), true, x, true);
                if (x2 != null) {
                    int i4 = x2.w;
                    this.V = i4;
                    int i5 = x2.h;
                    this.W = i5;
                    Locale locale = Locale.US;
                    float f = pl.p;
                    String n = tg4.n((int) (i4 / f), (int) (i5 / f), "_");
                    String concat = n.concat("_b");
                    this.F = !TextUtils.isEmpty(str) ? str : e97.V0(messageMedia);
                    z3 = true;
                    imageReceiver.Z(lr5.f(x2, photo), n, lr5.f(x, photo), concat, null, x2.size, null, e97Var2, 1);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) {
                z3 = true;
                if (messageMedia.geo != null) {
                    if (this.O == null) {
                        pnb c = nr3.c((lvb.I.o() ? 3 : 6) * 0.12f, lvb.Gc);
                        this.O = c;
                        c.t = true;
                        this.P = new yk2(c);
                    }
                    if (this.Q == null) {
                        this.Q = this.d.getContext().getResources().getDrawable(R.drawable.map_pin).mutate();
                    }
                    this.Z = true;
                    this.V = i;
                    int i6 = (i * 9) / 16;
                    this.W = i6;
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    float f2 = pl.p;
                    imageReceiver.a0(lr5.p(q5d.b(geoPoint, (int) (i / f2), (int) (i6 / f2), 15, Math.min(2, (int) Math.ceil(f2)))), null, null, null, this.P, e97Var2, 0);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) messageMedia).document) != null) {
                this.R = new bg4(i3, e97Var, document, str);
                this.F = !TextUtils.isEmpty(str) ? str : e97.V0(messageMedia);
                if (e97.K3(document)) {
                    this.Y = true;
                    this.e = e97.y1(document);
                    this.f = e97.w1(document);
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
                    if (e97.X2(document)) {
                        TLRPC.PhotoSize x3 = ze4.x(document.thumbs, pl.M(22.0f), true, null, false);
                        radialProgress2.j(ze4.x(document.thumbs, pl.M(44.0f), true, x3, true), x3, document, this.I);
                    } else {
                        String t0 = e97.t0(document, true);
                        if (TextUtils.isEmpty(t0)) {
                            radialProgress2.i(null, null, null);
                        } else {
                            radialProgress2.h(t0);
                        }
                    }
                    this.J = d;
                    this.h = pl.l0(j() ? MediaController.z().v0.i0 : 0, (int) this.J);
                    z3 = true;
                } else if (e97.K4(document)) {
                    this.K = (int) Math.max(1L, Math.round(e97.H0(document)));
                    this.H = true;
                    TLRPC.PhotoSize x4 = ze4.x(document.thumbs, pl.Z0(false), true, null, true);
                    float f3 = i;
                    TLRPC.PhotoSize x5 = ze4.x(document.thumbs, (int) (f3 / pl.p), false, x4, false);
                    lr5 c2 = lr5.c(x4, document);
                    lr5 c3 = lr5.c(x5, document);
                    int i8 = (int) (f3 / pl.p);
                    if (x4 != null) {
                        int i9 = x4.w;
                        this.V = i9;
                        int i10 = x4.h;
                        this.W = i10;
                        if (i9 != 0) {
                            i2 = (i10 * i8) / i9;
                            String n2 = tg4.n(i8, i2, "_");
                            z3 = true;
                            imageReceiver.Y(null, n2, c2, n2, c3, n2, null, 0L, null, e97Var2, 0);
                        }
                        i2 = i8;
                        String n22 = tg4.n(i8, i2, "_");
                        z3 = true;
                        imageReceiver.Y(null, n22, c2, n22, c3, n22, null, 0L, null, e97Var2, 0);
                    } else {
                        if (x5 != null) {
                            int i11 = x5.w;
                            this.V = i11;
                            int i12 = x5.h;
                            this.W = i12;
                            if (i11 != 0) {
                                i2 = (i12 * i8) / i11;
                                String n222 = tg4.n(i8, i2, "_");
                                z3 = true;
                                imageReceiver.Y(null, n222, c2, n222, c3, n222, null, 0L, null, e97Var2, 0);
                            }
                        }
                        i2 = i8;
                        String n2222 = tg4.n(i8, i2, "_");
                        z3 = true;
                        imageReceiver.Y(null, n2222, c2, n2222, c3, n2222, null, 0L, null, e97Var2, 0);
                    }
                } else {
                    z3 = true;
                    this.X = true;
                    this.e = ze4.C(document);
                    String str3 = pl.j0(document.size, false, false) + " " + ze4.B(document);
                    this.h = str3;
                    this.f = str3;
                }
                d(z3);
                z2 = z3;
            }
            this.T = z2;
            if (!z2) {
                imageReceiver.f();
            }
            if (!TextUtils.equals(str2, this.F)) {
                if (!TextUtils.isEmpty(str2)) {
                    os3.q(i3).v(this);
                }
                if (!TextUtils.isEmpty(this.F)) {
                    os3.q(i3).a(this.F, null, this);
                }
            }
            if (!this.Y) {
                radialProgress2.i(null, null, null);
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
        e97 e97Var = MediaController.z().v0;
        boolean j = j();
        this.a.a(j, z);
        if (e97Var == null || !j) {
            i = 0;
        } else {
            i = e97Var.i0;
            k5a k5aVar = this.L;
            if (!k5aVar.e) {
                k5aVar.g(e97Var.b0);
                k5aVar.q = e97Var.g0;
            }
            k5aVar.i(e97Var);
        }
        if (this.h0 != i) {
            this.h0 = i;
            this.h = pl.l0(i, (int) this.J);
            d(true);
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
