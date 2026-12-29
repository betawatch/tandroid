// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextUtils;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wc2 {
    public final pd2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public wc2(pd2 pd2Var) {
        this.a = pd2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x01cb, code lost:
    
        if (r3 < 1.0f) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, float f, float f2) {
        Drawable drawable;
        dc7 dc7Var;
        pd2 pd2Var = this.a;
        ed2 ed2Var = pd2Var.J4;
        wd2 wd2Var = pd2Var.Vb;
        RadialProgress2 radialProgress2 = pd2Var.T0;
        if (pd2Var.W5.c4()) {
            yle.I2.setColor(yle.u0(yle.ec, pd2Var.Dc));
            yle.J2.setColor(yle.u0(pd2Var.M2() ? yle.Xb : yle.Wb, pd2Var.Dc));
            yle.H2.setColor(yle.u0(pd2Var.M2() ? yle.gc : yle.fc, pd2Var.Dc));
            radialProgress2.d = yle.u0((pd2Var.M2() || pd2Var.V3) ? yle.cc : yle.bc, pd2Var.Dc);
        } else {
            al9 al9Var = pd2Var.w8;
            if (al9Var == null || !pd2Var.U1) {
                yle.I2.setColor(yle.u0(yle.ce, pd2Var.Dc));
                yle.J2.setColor(yle.u0(pd2Var.M2() ? yle.be : yle.ae, pd2Var.Dc));
                yle.H2.setColor(yle.u0(pd2Var.M2() ? yle.ee : yle.de, pd2Var.Dc));
                radialProgress2.d = yle.u0((pd2Var.M2() || pd2Var.V3) ? yle.Ud : yle.Td, pd2Var.Dc);
            } else {
                yle.I2.setColor(al9Var.h());
                yle.J2.setColor(yle.b(yle.u0(pd2Var.M2() ? yle.be : yle.ae, pd2Var.Dc), pd2Var.w8.h()));
                yle.H2.setColor(yle.b(yle.u0(pd2Var.M2() ? yle.ee : yle.de, pd2Var.Dc), pd2Var.w8.h()));
                radialProgress2.d = yle.b(yle.u0((pd2Var.M2() || pd2Var.V3) ? yle.Ud : yle.Td, pd2Var.Dc), pd2Var.w8.h());
                ed2 ed2Var2 = pd2Var.J4;
                int b = yle.b(yle.u0(yle.fe, pd2Var.Dc), pd2Var.w8.h());
                int b2 = yle.b(yle.u0(yle.ge, pd2Var.Dc), pd2Var.w8.h());
                int i = yle.ie;
                ed2Var2.f(b, b2, yle.b(yle.u0(i, pd2Var.Dc), pd2Var.w8.h()), yle.b(yle.u0(i, pd2Var.Dc), pd2Var.w8.h()), yle.b(yle.u0(yle.he, pd2Var.Dc), pd2Var.w8.h()));
            }
        }
        float f3 = wd2Var.x0 ? wd2Var.h0 : 0.0f;
        db7 db7Var = pd2Var.M2() ? pd2Var.U6 : pd2Var.T6;
        radialProgress2.i.B = db7Var;
        radialProgress2.j.B = db7Var;
        radialProgress2.I = 1.0f;
        if (pd2Var.R1 && (dc7Var = pd2Var.W5) != null && dc7Var.E2() && pd2Var.W5.C4()) {
            if (pd2Var.W5.O0) {
                float f4 = pd2Var.ya;
                if (f4 != 0.0f) {
                }
            }
            radialProgress2.I *= pd2Var.ya;
        }
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(pd2Var.U4 + f3 + this.e, pd2Var.getMediaOffsetY() + nm.M(13.0f) + pd2Var.Gb);
        this.d.draw(canvas);
        canvas.restore();
        boolean H = MediaController.x().H(pd2Var.W5);
        float f5 = this.h;
        if (H) {
            if (f5 != 1.0f) {
                float f6 = f5 + 0.16f;
                this.h = f6;
                if (f6 > 1.0f) {
                    this.h = 1.0f;
                }
                pd2Var.invalidate();
            }
        } else if (f5 != 0.0f) {
            float f7 = f5 - 0.16f;
            this.h = f7;
            if (f7 < 0.0f) {
                this.h = 0.0f;
            }
            pd2Var.invalidate();
        }
        float f8 = this.h;
        if (f8 > 0.0f) {
            float f9 = pd2Var.N4;
            if (wd2Var.x0) {
                f9 += wd2Var.k0;
            }
            if (f8 != 1.0f) {
                float f10 = pd2Var.M4 + f3;
                canvas.saveLayerAlpha(f10, f9, (ed2Var.f - s8a.E) + f10 + nm.M(24.0f), nm.M(24.0f) + f9, (int) (this.h * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(pd2Var.M4 + f3, f9);
            ed2Var.b(canvas);
            canvas.restore();
        }
        if (this.h < 1.0f) {
            float f11 = pd2Var.U4 + f3 + this.g;
            float mediaOffsetY = pd2Var.getMediaOffsetY() + nm.M(35.0f) + pd2Var.Gb;
            if (this.h != 0.0f) {
                canvas.saveLayerAlpha(f11, mediaOffsetY, this.f.getWidth() + f11, this.f.getHeight() + mediaOffsetY, (int) ((1.0f - this.h) * 255.0f), 31);
            } else {
                canvas.save();
            }
            float f12 = this.h;
            if (f12 != 0.0f) {
                float z = sh4.z(1.0f, f12, 0.3f, 0.7f);
                canvas.scale(z, z, f11, (this.f.getHeight() / 2.0f) + mediaOffsetY);
            }
            canvas.translate(f11, mediaOffsetY);
            this.f.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(f3 + pd2Var.U4, pd2Var.getMediaOffsetY() + nm.M(57.0f) + pd2Var.Gb);
        pd2Var.R4.draw(canvas);
        canvas.restore();
        if (pd2Var.b4()) {
            if (pd2Var.W5.c4()) {
                drawable = pd2Var.i2(pd2Var.M2() ? "drawableMsgOutMenuSelected" : "drawableMsgOutMenu");
            } else {
                drawable = pd2Var.M2() ? yle.X3 : yle.W3;
            }
            int M = ((((int) f) + pd2Var.j7) - nm.M(pd2Var.W5.D == 0 ? 58.0f : 48.0f)) - nm.M(pd2Var.U1 ? 18.0f : 0.0f);
            pd2Var.Y3 = M;
            int M2 = ((int) f2) - nm.M(2.0f);
            pd2Var.Z3 = M2;
            hh0.r(M, M2, drawable);
            float f13 = wd2Var.N1;
            if (f13 != 1.0f && wd2Var.k2) {
                drawable.setAlpha((int) (f13 * 255.0f));
            }
            drawable.draw(canvas);
            if (wd2Var.N1 == 1.0f || !wd2Var.k2) {
                return;
            }
            drawable.setAlpha(ex7.d4);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float V1;
        float f3;
        float f4;
        float f5;
        canvas.save();
        pd2 pd2Var = this.a;
        wd2 wd2Var = pd2Var.Vb;
        int min = Math.min(pd2Var.m2(i), nm.M(pd2Var.I ? 6.0f : 0.0f) + (pd2Var.getCurrentBackgroundRight() - pd2Var.getCurrentBackgroundLeft())) - nm.M((pd2Var.U1 ? 10 : 0) + 128);
        if (pd2Var.P4 == null) {
            vc2 vc2Var = new vc2(this, pd2Var, pd2Var.K4);
            pd2Var.P4 = vc2Var;
            dc7 dc7Var = pd2Var.W5;
            TLRPC.Message message = dc7Var.k;
            vc2Var.y(message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && a1f.p(dc7Var), false);
            pd2Var.P4.w(a1f.o(pd2Var.W5), false);
            pd2Var.P4.x(a1f.A(pd2Var.W5), false);
        }
        if (pd2Var.m9 != 0) {
            this.b = nm.V1(y69.v(21.0f, i, min), pd2Var.y9, 1.0f - pd2Var.getVideoTranscriptionProgress());
            V1 = nm.V1(nm.M(3.0f) + pd2Var.N4, pd2Var.z9 - nm.M(40.0f), 1.0f - pd2Var.getVideoTranscriptionProgress());
            this.c = V1;
        } else {
            float v = y69.v(21.0f, i, min);
            dc7 dc7Var2 = pd2Var.W5;
            this.b = nm.V1(v, (dc7Var2 == null || !dc7Var2.c4()) ? pd2Var.E2() ? Math.min(pd2Var.getPhotoImage().v() + nm.M(8.0f), pd2Var.getCompactRight() - nm.M(32.0f)) : (nm.M(8.0f) + pd2Var.getCurrentBackgroundRight()) - (nm.M(40.0f) * f2) : (nm.M(28.0f) * f2) + (pd2Var.getCurrentBackgroundLeft() - nm.M(40.0f)), 1.0f - pd2Var.getVideoTranscriptionProgress());
            float M = (pd2Var.m7 + wd2Var.j0) - nm.M(28 - (pd2Var.M ? 2 : 0));
            bf9 bf9Var = pd2Var.R;
            if (!bf9Var.p) {
                M -= bf9Var.i(wd2Var.N1);
            }
            V1 = nm.V1(nm.M(3.0f) + pd2Var.N4, ((nm.V1(M, (pd2Var.getMediaOffsetY() + (nm.M(44.0f) + pd2Var.Gb)) - nm.M(1.7f), pd2Var.getVideoTranscriptionProgress()) + nm.M(1.7f)) - nm.M(12.0f)) - (pd2Var.W5.c4() ? 0.0f : nm.M(28.0f) * f2), 1.0f - pd2Var.getVideoTranscriptionProgress());
            this.c = V1;
        }
        vc2 vc2Var2 = pd2Var.P4;
        int i2 = (int) this.b;
        int i3 = (int) V1;
        int Y1 = nm.Y1(1.0f - pd2Var.getVideoTranscriptionProgress(), nm.M(30.0f), nm.M(32.0f));
        int Y12 = nm.Y1(1.0f - pd2Var.getVideoTranscriptionProgress(), nm.M(24.0f), nm.M(32.0f));
        int Y13 = nm.Y1(1.0f - pd2Var.getVideoTranscriptionProgress(), nm.M(8.0f), nm.M(16.0f));
        Rect rect = vc2Var2.u;
        if (Y1 == rect.width() && Y12 == rect.height()) {
            f3 = 8.0f;
            f4 = 1.0f;
        } else {
            float f6 = Y1 / 2.0f;
            float f7 = Y13;
            float f8 = Y12 / 2.0f;
            f3 = 8.0f;
            f4 = 1.0f;
            vc2Var2.H = (float) ((Math.atan((f6 - f7) / f8) * 180.0d) / 3.141592653589793d);
            vc2Var2.I = (float) ((Math.atan(f6 / (f8 - f7)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i2, i3, i2 + Y1, i3 + Y12);
        int min2 = Math.min(Math.min(Y1, Y12) / 2, Y13);
        vc2Var2.F = min2;
        vc2Var2.G = min2 << 1;
        vc2 vc2Var3 = pd2Var.P4;
        if (pd2Var.F2()) {
            f5 = (pd2Var.W5.c4() ? 0.02f : 0.0f) + 0.06f;
        } else {
            f5 = 0.156f;
        }
        vc2Var3.B = f5;
        vc2 vc2Var4 = pd2Var.P4;
        int f9 = so2.f(pd2Var.P1 == 3 ? f4 : pd2Var.getVideoTranscriptionProgress(), yle.u0(pd2Var.E2() ? yle.Na : yle.Tc, pd2Var.Dc), yle.u0(pd2Var.W5.c4() ? yle.Dc : yle.lk, pd2Var.Dc));
        yle.u0(yle.s6, pd2Var.Dc);
        pd2Var.W5.b4();
        float videoTranscriptionProgress = pd2Var.P1 == 3 ? 0.0f : f4 - pd2Var.getVideoTranscriptionProgress();
        ic9 ic9Var = vc2Var4.p;
        ic9 ic9Var2 = vc2Var4.n;
        boolean z = vc2Var4.b != f9;
        vc2Var4.b = f9;
        vc2Var4.c = f9;
        int p = so2.p(f9, (int) (Color.alpha(f9) * vc2Var4.B));
        vc2Var4.a = p;
        vc2Var4.e = videoTranscriptionProgress;
        vc2Var4.d = yle.s(p, so2.p(f9, (int) (Color.alpha(f9) * (yle.I.o() ? 0.3f : 0.2f))));
        Paint paint = vc2Var4.f;
        if (paint == null) {
            paint = new Paint();
            vc2Var4.f = paint;
        }
        paint.setColor(vc2Var4.a);
        vc2Var4.f.setAlpha((int) ((f4 - videoTranscriptionProgress) * r5.getAlpha()));
        if (z || vc2Var4.q == null) {
            int M2 = nm.M(f3);
            int i4 = vc2Var4.d;
            qw9 h0 = yle.h0(M2, M2, M2, M2, 0, i4, i4);
            vc2Var4.q = h0;
            h0.setCallback(vc2Var4.r);
        }
        if (z) {
            ic9Var2.d0 = true;
            ic9Var2.M(vc2Var4.c, "Artboard Outlines");
            ic9Var2.j();
            ic9Var2.F(true);
            ic9Var2.R(0L);
            int alpha = Color.alpha(f9);
            vc2Var4.m = alpha;
            ic9Var2.setAlpha(alpha);
            ic9Var.d0 = true;
            ic9Var.M(vc2Var4.c, "Artboard Outlines");
            ic9Var.j();
            ic9Var.F(true);
            ic9Var.R(0L);
            int alpha2 = Color.alpha(f9);
            vc2Var4.o = alpha2;
            ic9Var.setAlpha(alpha2);
        }
        if (vc2Var4.g == null) {
            Paint paint2 = new Paint(1);
            vc2Var4.g = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            vc2Var4.g.setStrokeCap(Paint.Cap.ROUND);
        }
        vc2Var4.g.setColor(f9);
        pd2Var.P4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        canvas.save();
        int M = nm.M(44.0f);
        pd2 pd2Var = this.a;
        canvas.translate(i, pd2Var.getMediaOffsetY() + M + pd2Var.Gb + f);
        pd2Var.R4.draw(canvas);
        canvas.restore();
        dc7 dc7Var = pd2Var.W5;
        if (dc7Var.D == 0 || !dc7Var.k.media_unread) {
            return;
        }
        yle.Q1.setColor(yle.u0(dc7Var.c4() ? yle.nc : yle.le, pd2Var.Dc));
        canvas.drawCircle(nm.M(6.0f) + i + pd2Var.T4, pd2Var.getMediaOffsetY() + nm.M(51.0f) + pd2Var.Gb, nm.M(3.0f), yle.Q1);
    }

    public final void d(dc7 dc7Var, boolean z) {
        ub7 ub7Var;
        int M;
        xb7 xb7Var;
        pd2 pd2Var = this.a;
        bf9 bf9Var = pd2Var.R;
        boolean z2 = false;
        pd2Var.aa = (pd2Var.A6 || dc7Var.k.fwd_from == null) ? false : true;
        if ((pd2Var.n6 && !dc7Var.c4() && (dc7Var.X1() < 0 || dc7Var.X1() == 2666000)) || (((dc7Var.C3() && dc7Var.N4()) || (dc7Var.M3() && dc7Var.k.fwd_from.from_id == null)) && ((ub7Var = pd2Var.O) == null || (ub7Var.l & 4) != 0))) {
            z2 = true;
        }
        pd2Var.Q9 = z2;
        int i = 52;
        if (nm.S1()) {
            int S0 = nm.S0();
            if (pd2Var.f7) {
                i = 71;
            } else if (!z) {
                i = pd2Var.getCompactAvatarColumnDp();
            }
            M = S0 - nm.M(i + 50);
            pd2Var.j7 = Math.min(nm.M(270.0f), M);
        } else {
            int parentWidth = pd2Var.getParentWidth();
            if (pd2Var.f7) {
                i = 71;
            } else if (!z) {
                i = pd2Var.getCompactAvatarColumnDp();
            }
            M = parentWidth - nm.M(i + 50);
            pd2Var.j7 = Math.min(nm.M(270.0f), M);
        }
        if (pd2Var.O != null) {
            pd2Var.j7 = M;
        }
        int x0 = pd2Var.x0(M, dc7Var);
        pd2Var.setMessageObjectInternal(dc7Var);
        pd2Var.y0 = nm.M(82.0f) + pd2Var.Gb;
        if (nm.M(76.0f) + x0 >= (pd2Var.j7 - pd2Var.ia) - nm.M(12.0f)) {
            pd2Var.y0 = nm.M(14.0f) + pd2Var.y0;
        }
        if (pd2Var.O != null && (xb7Var = pd2Var.N) != null && xb7Var.d.size() > 1) {
            if ((pd2Var.O.l & 4) == 0) {
                pd2Var.y0 -= nm.M(6.0f);
                pd2Var.a2 -= nm.M(6.0f);
            }
            if ((pd2Var.O.l & 8) == 0) {
                pd2Var.y0 -= nm.M(6.0f);
            }
        }
        if (pd2Var.L) {
            pd2Var.Gb -= nm.M(1.0f);
        }
        bf9Var.getClass();
        bf9Var.o(M - nm.M(24.0f), 3);
        if (bf9Var.p) {
            return;
        }
        bf9Var.n = nm.M(12.0f) + bf9Var.m;
        pd2Var.n3(dc7Var);
        int i2 = bf9Var.o;
        if (i2 > pd2Var.j7) {
            pd2Var.j7 = i2;
        }
        if (nm.M(24.0f) + bf9Var.r + pd2Var.ia > pd2Var.j7) {
            bf9Var.n = nm.M(12.0f) + bf9Var.n;
            bf9Var.k -= nm.M(12.0f);
        }
        if (!dc7Var.G0 && dc7Var.z != null) {
            bf9Var.k = nm.M(14.0f) + bf9Var.k;
        }
        pd2Var.y0 += bf9Var.n;
    }

    public final void e(dc7 dc7Var, boolean z) {
        int min;
        pd2 pd2Var = this.a;
        bf9 bf9Var = pd2Var.R;
        boolean z2 = true;
        pd2Var.aa = !pd2Var.A6;
        if ((!pd2Var.n6 || dc7Var.c4() || (dc7Var.X1() >= 0 && dc7Var.X1() != 2666000)) && ((!dc7Var.C3() || !dc7Var.N4()) && ((!dc7Var.M3() || dc7Var.k.fwd_from.from_id != null) && (!pd2Var.g7 || dc7Var.c4() || (!pd2Var.r6 && (!pd2Var.s6 || !pd2Var.e7)))))) {
            z2 = false;
        }
        pd2Var.Q9 = z2;
        int i = 52;
        if (nm.S1()) {
            int S0 = nm.S0();
            if (pd2Var.f7) {
                i = 71;
            } else if (!z) {
                i = pd2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(S0 - nm.M(i + 50), nm.M(270.0f));
            pd2Var.j7 = min;
        } else {
            int parentWidth = pd2Var.getParentWidth();
            if (pd2Var.f7) {
                i = 71;
            } else if (!z) {
                i = pd2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(parentWidth - nm.M(i + 50), nm.M(270.0f));
            pd2Var.j7 = min;
        }
        pd2Var.x0(min, dc7Var);
        pd2Var.setMessageObjectInternal(dc7Var);
        int M = nm.M(70.0f);
        int i2 = pd2Var.Gb;
        pd2Var.y0 = M + i2;
        if (pd2Var.L) {
            pd2Var.Gb = i2 - nm.M(1.0f);
        }
        bf9Var.getClass();
        bf9Var.o(min - nm.M(dc7Var.c4() ? 32.0f : 24.0f), 3);
        if (bf9Var.p) {
            return;
        }
        bf9Var.n = bf9Var.m;
        if (TextUtils.isEmpty(dc7Var.z)) {
            bf9Var.n = nm.M(12.0f) + bf9Var.n;
        } else {
            bf9Var.n = nm.M(8.0f) + bf9Var.n;
        }
        int i3 = bf9Var.o;
        if (i3 > pd2Var.j7) {
            pd2Var.j7 = i3;
        }
        int M2 = nm.M(6.0f) + pd2Var.ia;
        if (dc7.o4(dc7Var.k) && !dc7Var.A4()) {
            M2 -= nm.M(3.0f);
        } else if (dc7Var.c4()) {
            M2 += nm.M(20.5f);
        }
        int extraTimeX = pd2Var.getExtraTimeX() + M2;
        if (!pd2Var.J2() && bf9Var.r + extraTimeX >= pd2Var.j7) {
            bf9Var.n = nm.M(12.0f) + bf9Var.n;
            bf9Var.k -= nm.M(12.0f);
        }
        pd2Var.y0 += bf9Var.n;
    }
}
