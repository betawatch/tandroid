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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yj8 extends Drawable implements qr3, j1a {
    public final boolean E;
    public String F;
    public String G;
    public boolean H;
    public s67 I;
    public double J;
    public int K;
    public final k1a L;
    public float M;
    public float N;
    public gjb O;
    public qk2 P;
    public Drawable Q;
    public be4 R;
    public boolean S;
    public boolean T;
    public TLRPC.MessageMedia U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final fn0 a;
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
    public qnb n;
    public qnb r;
    public qnb s;
    public qnb w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int a0 = 0;
    public int d0 = op7.d4;

    public yj8(int i, ViewGroup viewGroup, wqb wqbVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.q0(hm.L(6.0f));
        this.c = i;
        this.E = z;
        this.y = new RadialProgress2(viewGroup, wqbVar);
        this.d = viewGroup;
        k1a k1aVar = new k1a(viewGroup);
        this.L = k1aVar;
        k1aVar.h = this;
        this.a = new fn0(180L, viewGroup, vo.a);
        this.e0 = sr3.q(i).k();
    }

    @Override // qr3
    public final void A(boolean z) {
        c();
    }

    @Override // qr3
    public final void N(String str) {
        c();
    }

    public final void a() {
        this.b.I();
        this.y.e();
    }

    public final void b(boolean z) {
        qnb qnbVar = this.n;
        if (qnbVar != null) {
            qnbVar.m(brb.w0(null, z ? brb.wc : brb.ue, false));
        }
        this.x.setColor(1711276032);
        qnb qnbVar2 = this.w;
        if (qnbVar2 != null) {
            qnbVar2.m(-1);
        }
        gjb gjbVar = this.O;
        if (gjbVar != null) {
            gjbVar.m = z ? brb.Gc : brb.hf;
        }
        boolean z2 = this.Y;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.X) {
            radialProgress2.g(brb.cf, brb.df, brb.ef, brb.ff);
            return;
        }
        k1a k1aVar = this.L;
        if (z) {
            int w0 = brb.w0(null, brb.nc, false);
            int w02 = brb.w0(null, brb.oc, false);
            int i = brb.qc;
            k1aVar.f(w0, w02, brb.w0(null, i, false), brb.w0(null, i, false), brb.w0(null, brb.pc, false));
            radialProgress2.g(brb.Ec, brb.Fc, brb.Gb, brb.Hb);
            return;
        }
        radialProgress2.g(brb.Ze, brb.af, brb.ld, brb.md);
        int w03 = brb.w0(null, brb.le, false);
        int w04 = brb.w0(null, brb.me, false);
        int i2 = brb.oe;
        k1aVar.f(w03, w04, brb.w0(null, i2, false), brb.w0(null, i2, false), brb.w0(null, brb.ne, false));
    }

    public final void c() {
        be4 be4Var = this.R;
        if (be4Var != null) {
            be4Var.a();
        }
        this.d.invalidate();
    }

    public final void d(boolean z) {
        int width = getBounds().width() - hm.L(this.E ? 64.0f : 72.0f);
        if (this.a0 != width || z) {
            this.a0 = width;
            String str = this.e;
            if (str != null) {
                qnb qnbVar = this.n;
                if (qnbVar == null) {
                    qnbVar = new qnb(str, 15.0f, hm.o());
                    this.n = qnbVar;
                }
                qnbVar.p(TextUtils.ellipsize(this.e, qnbVar.a, width, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                qnb qnbVar2 = this.r;
                if (qnbVar2 == null) {
                    qnbVar2 = new qnb(str2, 14.0f, null);
                    this.r = qnbVar2;
                }
                qnbVar2.p(TextUtils.ellipsize(this.f, qnbVar2.a, width, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                qnb qnbVar3 = this.s;
                if (qnbVar3 == null) {
                    qnbVar3 = new qnb(str3, 12.0f, null);
                    this.s = qnbVar3;
                }
                qnbVar3.p(TextUtils.ellipsize(this.h, qnbVar3.a, width, TextUtils.TruncateAt.END));
            }
            if (this.H && this.w == null) {
                this.w = new qnb(hm.g0(this.K, true, false), 12.0f, null);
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
            int L = i2 + (z2 ? 0 : hm.L(8.0f));
            int L2 = bounds.top + (z2 ? 0 : hm.L(3.0f));
            int L3 = this.Y ? 0 : hm.L(3.0f);
            qnb qnbVar = this.n;
            if (qnbVar != null) {
                qnbVar.e(canvas, hm.L(56.0f) + L, hm.L(15.0f) + L2 + L3);
            }
            if (this.Y) {
                float f = this.a.e;
                if (this.r != null && f < 1.0f) {
                    canvas.save();
                    float f2 = 1.0f - f;
                    int i3 = L2 + L3;
                    canvas.scale(f2, f2, hm.L(56.0f) + L, hm.L(35.0f) + i3);
                    this.r.a.setAlpha((int) (f2 * 255.0f));
                    this.r.e(canvas, hm.L(56.0f) + L, hm.L(35.0f) + i3);
                    canvas.restore();
                }
                if (f > 0.0f) {
                    k1a k1aVar = this.L;
                    k1aVar.t = f;
                    k1aVar.h(um8.B(56.0f, L, bounds.right), hm.L(30.0f));
                    canvas.save();
                    float L4 = hm.L(45.0f) + L;
                    this.M = L4;
                    float L5 = hm.L(21.0f) + L2 + L3;
                    this.N = L5;
                    canvas.translate(L4, L5);
                    k1aVar.b(canvas);
                    canvas.restore();
                }
            }
            qnb qnbVar2 = this.s;
            if (qnbVar2 != null) {
                qnbVar2.e(canvas, hm.L(56.0f) + L, hm.L((this.Y ? 20 : 2) + 34) + L3 + L2);
            }
            int L6 = hm.L(2.0f) + L;
            this.b0 = L6;
            int L7 = hm.L(5.0f) + L2;
            this.c0 = L7;
            radialProgress2.p(L6, L7, hm.L(44.0f) + hm.L(2.0f) + L, hm.L(44.0f) + hm.L(5.0f) + L2);
        } else {
            ImageReceiver imageReceiver = this.b;
            imageReceiver.setAlpha(this.d0 / 255.0f);
            imageReceiver.j0(bounds);
            imageReceiver.h(canvas, null);
            if (this.Z && (drawable = this.Q) != null) {
                int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
                int intrinsicHeight = (int) (this.Q.getIntrinsicHeight() * 0.8f);
                int z3 = (int) bq1.z(imageReceiver.N0, intrinsicWidth, 2.0f, imageReceiver.L0);
                int interpolation = (int) ((((imageReceiver.O0 / 2.0f) - intrinsicHeight) + imageReceiver.M0) - ((1.0f - r53.k.getInterpolation(imageReceiver.i1)) * hm.L(16.0f)));
                this.Q.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.i1 * 5.0f) * 255.0f));
                this.Q.setBounds(z3, interpolation, intrinsicWidth + z3, intrinsicHeight + interpolation);
                this.Q.draw(canvas);
            }
            radialProgress2.p(bounds.centerX() - hm.L(22.0f), bounds.centerY() - hm.L(22.0f), hm.L(22.0f) + bounds.centerX(), hm.L(22.0f) + bounds.centerY());
            if (this.H && this.w != null) {
                canvas.drawRoundRect(hm.L(6.0f) + bounds.left, hm.L(6.0f) + bounds.top, bounds.left + this.w.c + hm.L(18.0f), hm.L(23.0f) + bounds.top, hm.L(8.5f), hm.L(8.5f), this.x);
                this.w.e(canvas, hm.L(12.0f) + bounds.left, hm.L(15.0f) + bounds.top);
            }
        }
        if (this.Z) {
            return;
        }
        s67 s67Var = this.I;
        if (s67Var == null || !s67Var.n4()) {
            be4 be4Var = this.R;
            if (be4Var == null || !be4Var.g) {
                if (this.Y) {
                    if (be4Var != null && be4Var.f) {
                        i = 4;
                    }
                    n(i, true);
                } else {
                    m(e());
                }
            } else if (this.Y) {
                n(3, true);
            } else {
                m(3);
            }
        } else if (dp5.z().t(this.G) == null) {
            radialProgress2.o(true, 1.0f);
            if (this.Y) {
                n(6, true);
            } else {
                m(6);
            }
        }
        if (this.Y) {
            m(e());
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
        be4 be4Var = this.R;
        return (be4Var == null || !be4Var.f) ? 2 : 5;
    }

    public final int f(int i) {
        if (this.Y) {
            return hm.L(63.0f);
        }
        if (this.X) {
            return hm.L(56.0f);
        }
        int i2 = this.V;
        if (i2 == 0) {
            return hm.L(100.0f);
        }
        return Math.min(Math.round((i / i2) * this.W), this.E ? (i << 2) / 5 : (i * 5) / 4);
    }

    @Override // j1a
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

    @Override // qr3
    public final int getObserverTag() {
        return this.e0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // qr3
    public final void h(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.o(true, min);
        be4 be4Var = this.R;
        if (be4Var != null) {
            be4Var.a();
        }
        if (this.Y) {
            n(min >= 1.0f ? 4 : 3, true);
        } else {
            m(min >= 1.0f ? e() : 3);
        }
        this.d.invalidate();
    }

    @Override // j1a
    public final void i(float f) {
        if (j()) {
            s67 s67Var = MediaController.z().v0;
            s67Var.b0 = f;
            s67Var.i0 = (int) (s67Var.L0() * f);
            p(true);
        }
    }

    public final boolean j() {
        return this.Y && MediaController.z().H(this.I) && MediaController.z().v0 != null && MediaController.z().v0.m0 == this.E;
    }

    public final boolean k(float f, float f2, int i) {
        if (!this.Y || this.g0 == 4) {
            return false;
        }
        if (i == 0) {
            int L = hm.L(36.0f);
            int L2 = hm.L(27.0f);
            if (f >= this.b0 + L2 && f <= r4 + L) {
                if (f2 >= this.c0 + L2 && f2 <= r7 + L) {
                    this.S = true;
                    return true;
                }
            }
        }
        boolean z = this.S;
        if (z) {
            if (i == 1) {
                be4 be4Var = this.R;
                if (be4Var != null) {
                    TLRPC.Document document = be4Var.b;
                    int i2 = be4Var.a;
                    if (be4Var.g) {
                        ad4.G(i2).f(document);
                        be4Var.a();
                    } else if (!be4Var.f) {
                        ad4.G(i2).X(document, be4Var.d, 2, 0);
                        be4Var.a();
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

    @Override // qr3
    public final void l(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.o(true, min);
        be4 be4Var = this.R;
        if (be4Var != null) {
            be4Var.a();
        }
        if (this.Y) {
            n(min >= 1.0f ? 4 : 3, true);
        } else {
            m(min >= 1.0f ? e() : 3);
        }
        this.d.invalidate();
    }

    public final void m(int i) {
        if (this.f0 != i) {
            this.f0 = i;
            this.y.setIcon(i, true, true);
        }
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
    public final void o(s67 s67Var, TLRPC.MessageMedia messageMedia, s67 s67Var2, int i, String str, boolean z) {
        boolean z2;
        boolean z3;
        TLRPC.Document document;
        int i2;
        double d;
        String str2 = this.F;
        this.V = 0;
        this.W = 0;
        this.I = s67Var;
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
                TLRPC.PhotoSize w = ad4.w(photo.sizes, 40, false, null, false);
                TLRPC.PhotoSize w2 = ad4.w(photo.sizes, hm.Y0(false), true, w, true);
                if (w2 != null) {
                    int i4 = w2.w;
                    this.V = i4;
                    int i5 = w2.h;
                    this.W = i5;
                    Locale locale = Locale.US;
                    float f = hm.p;
                    String m = te4.m((int) (i4 / f), (int) (i5 / f), "_");
                    String concat = m.concat("_b");
                    this.F = !TextUtils.isEmpty(str) ? str : s67.U0(messageMedia);
                    z3 = true;
                    imageReceiver.Z(ep5.f(w2, photo), m, ep5.f(w, photo), concat, null, w2.size, null, s67Var2, 1);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) {
                z3 = true;
                if (messageMedia.geo != null) {
                    if (this.O == null) {
                        gjb c = sq3.c((brb.I.o() ? 3 : 6) * 0.12f, brb.Gc);
                        this.O = c;
                        c.t = true;
                        this.P = new qk2(c);
                    }
                    if (this.Q == null) {
                        this.Q = this.d.getContext().getResources().getDrawable(R.drawable.map_pin).mutate();
                    }
                    this.Z = true;
                    this.V = i;
                    int i6 = (i * 9) / 16;
                    this.W = i6;
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    float f2 = hm.p;
                    imageReceiver.a0(ep5.p(r0d.b(geoPoint, (int) (i / f2), (int) (i6 / f2), 15, Math.min(2, (int) Math.ceil(f2)))), null, null, null, this.P, s67Var2, 0);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) messageMedia).document) != null) {
                this.R = new be4(i3, s67Var, document, str);
                this.F = !TextUtils.isEmpty(str) ? str : s67.U0(messageMedia);
                if (s67.J3(document)) {
                    this.Y = true;
                    this.e = s67.x1(document);
                    this.f = s67.v1(document);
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
                    if (s67.W2(document)) {
                        TLRPC.PhotoSize w3 = ad4.w(document.thumbs, hm.L(22.0f), true, null, false);
                        radialProgress2.j(ad4.w(document.thumbs, hm.L(44.0f), true, w3, true), w3, document, this.I);
                    } else {
                        String t0 = s67.t0(document, true);
                        if (TextUtils.isEmpty(t0)) {
                            radialProgress2.i(null, null, null);
                        } else {
                            radialProgress2.h(t0);
                        }
                    }
                    this.J = d;
                    this.h = hm.k0(j() ? MediaController.z().v0.i0 : 0, (int) this.J);
                    z3 = true;
                } else if (s67.J4(document)) {
                    this.K = (int) Math.max(1L, Math.round(s67.H0(document)));
                    this.H = true;
                    TLRPC.PhotoSize w4 = ad4.w(document.thumbs, hm.Y0(false), true, null, true);
                    float f3 = i;
                    TLRPC.PhotoSize w5 = ad4.w(document.thumbs, (int) (f3 / hm.p), false, w4, false);
                    ep5 c2 = ep5.c(w4, document);
                    ep5 c3 = ep5.c(w5, document);
                    int i8 = (int) (f3 / hm.p);
                    if (w4 != null) {
                        int i9 = w4.w;
                        this.V = i9;
                        int i10 = w4.h;
                        this.W = i10;
                        if (i9 != 0) {
                            i2 = (i10 * i8) / i9;
                            String m2 = te4.m(i8, i2, "_");
                            z3 = true;
                            imageReceiver.Y(null, m2, c2, m2, c3, m2, null, 0L, null, s67Var2, 0);
                        }
                        i2 = i8;
                        String m22 = te4.m(i8, i2, "_");
                        z3 = true;
                        imageReceiver.Y(null, m22, c2, m22, c3, m22, null, 0L, null, s67Var2, 0);
                    } else {
                        if (w5 != null) {
                            int i11 = w5.w;
                            this.V = i11;
                            int i12 = w5.h;
                            this.W = i12;
                            if (i11 != 0) {
                                i2 = (i12 * i8) / i11;
                                String m222 = te4.m(i8, i2, "_");
                                z3 = true;
                                imageReceiver.Y(null, m222, c2, m222, c3, m222, null, 0L, null, s67Var2, 0);
                            }
                        }
                        i2 = i8;
                        String m2222 = te4.m(i8, i2, "_");
                        z3 = true;
                        imageReceiver.Y(null, m2222, c2, m2222, c3, m2222, null, 0L, null, s67Var2, 0);
                    }
                } else {
                    z3 = true;
                    this.X = true;
                    this.e = ad4.B(document);
                    String str3 = hm.i0(document.size, false, false) + " " + ad4.A(document);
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
                    sr3.q(i3).v(this);
                }
                if (!TextUtils.isEmpty(this.F)) {
                    sr3.q(i3).a(this.F, null, this);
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
        s67 s67Var = MediaController.z().v0;
        boolean j = j();
        this.a.a(j, z);
        if (s67Var == null || !j) {
            i = 0;
        } else {
            i = s67Var.i0;
            k1a k1aVar = this.L;
            if (!k1aVar.e) {
                k1aVar.g(s67Var.b0);
                k1aVar.q = s67Var.g0;
            }
            k1aVar.i(s67Var);
        }
        if (this.h0 != i) {
            this.h0 = i;
            this.h = hm.k0(i, (int) this.J);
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
