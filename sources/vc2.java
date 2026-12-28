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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vc2 {
    public final od2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public vc2(od2 od2Var) {
        this.a = od2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x01cb, code lost:
    
        if (r3 < 1.0f) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, float f, float f2) {
        Drawable drawable;
        xa7 xa7Var;
        od2 od2Var = this.a;
        dd2 dd2Var = od2Var.J4;
        vd2 vd2Var = od2Var.Hb;
        RadialProgress2 radialProgress2 = od2Var.T0;
        if (od2Var.W5.b4()) {
            aje.I2.setColor(aje.u0(aje.ec, od2Var.pc));
            aje.J2.setColor(aje.u0(od2Var.K2() ? aje.Xb : aje.Wb, od2Var.pc));
            aje.H2.setColor(aje.u0(od2Var.K2() ? aje.gc : aje.fc, od2Var.pc));
            radialProgress2.d = aje.u0((od2Var.K2() || od2Var.V3) ? aje.cc : aje.bc, od2Var.pc);
        } else {
            ij9 ij9Var = od2Var.w8;
            if (ij9Var == null || !od2Var.U1) {
                aje.I2.setColor(aje.u0(aje.ce, od2Var.pc));
                aje.J2.setColor(aje.u0(od2Var.K2() ? aje.be : aje.ae, od2Var.pc));
                aje.H2.setColor(aje.u0(od2Var.K2() ? aje.ee : aje.de, od2Var.pc));
                radialProgress2.d = aje.u0((od2Var.K2() || od2Var.V3) ? aje.Ud : aje.Td, od2Var.pc);
            } else {
                aje.I2.setColor(ij9Var.h());
                aje.J2.setColor(aje.b(aje.u0(od2Var.K2() ? aje.be : aje.ae, od2Var.pc), od2Var.w8.h()));
                aje.H2.setColor(aje.b(aje.u0(od2Var.K2() ? aje.ee : aje.de, od2Var.pc), od2Var.w8.h()));
                radialProgress2.d = aje.b(aje.u0((od2Var.K2() || od2Var.V3) ? aje.Ud : aje.Td, od2Var.pc), od2Var.w8.h());
                dd2 dd2Var2 = od2Var.J4;
                int b = aje.b(aje.u0(aje.fe, od2Var.pc), od2Var.w8.h());
                int b2 = aje.b(aje.u0(aje.ge, od2Var.pc), od2Var.w8.h());
                int i = aje.ie;
                dd2Var2.f(b, b2, aje.b(aje.u0(i, od2Var.pc), od2Var.w8.h()), aje.b(aje.u0(i, od2Var.pc), od2Var.w8.h()), aje.b(aje.u0(aje.he, od2Var.pc), od2Var.w8.h()));
            }
        }
        float f3 = vd2Var.x0 ? vd2Var.h0 : 0.0f;
        x97 x97Var = od2Var.K2() ? od2Var.U6 : od2Var.T6;
        radialProgress2.i.B = x97Var;
        radialProgress2.j.B = x97Var;
        radialProgress2.I = 1.0f;
        if (od2Var.R1 && (xa7Var = od2Var.W5) != null && xa7Var.D2() && od2Var.W5.B4()) {
            if (od2Var.W5.O0) {
                float f4 = od2Var.la;
                if (f4 != 0.0f) {
                }
            }
            radialProgress2.I *= od2Var.la;
        }
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(od2Var.U4 + f3 + this.e, od2Var.getMediaOffsetY() + nm.M(13.0f) + od2Var.tb);
        this.d.draw(canvas);
        canvas.restore();
        boolean H = MediaController.x().H(od2Var.W5);
        float f5 = this.h;
        if (H) {
            if (f5 != 1.0f) {
                float f6 = f5 + 0.16f;
                this.h = f6;
                if (f6 > 1.0f) {
                    this.h = 1.0f;
                }
                od2Var.invalidate();
            }
        } else if (f5 != 0.0f) {
            float f7 = f5 - 0.16f;
            this.h = f7;
            if (f7 < 0.0f) {
                this.h = 0.0f;
            }
            od2Var.invalidate();
        }
        float f8 = this.h;
        if (f8 > 0.0f) {
            float f9 = od2Var.N4;
            if (vd2Var.x0) {
                f9 += vd2Var.k0;
            }
            if (f8 != 1.0f) {
                float f10 = od2Var.M4 + f3;
                canvas.saveLayerAlpha(f10, f9, (dd2Var.f - x6a.E) + f10 + nm.M(24.0f), nm.M(24.0f) + f9, (int) (this.h * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(od2Var.M4 + f3, f9);
            dd2Var.b(canvas);
            canvas.restore();
        }
        if (this.h < 1.0f) {
            float f11 = od2Var.U4 + f3 + this.g;
            float mediaOffsetY = od2Var.getMediaOffsetY() + nm.M(35.0f) + od2Var.tb;
            if (this.h != 0.0f) {
                canvas.saveLayerAlpha(f11, mediaOffsetY, this.f.getWidth() + f11, this.f.getHeight() + mediaOffsetY, (int) ((1.0f - this.h) * 255.0f), 31);
            } else {
                canvas.save();
            }
            float f12 = this.h;
            if (f12 != 0.0f) {
                float z = rh4.z(1.0f, f12, 0.3f, 0.7f);
                canvas.scale(z, z, f11, (this.f.getHeight() / 2.0f) + mediaOffsetY);
            }
            canvas.translate(f11, mediaOffsetY);
            this.f.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(f3 + od2Var.U4, od2Var.getMediaOffsetY() + nm.M(57.0f) + od2Var.tb);
        od2Var.R4.draw(canvas);
        canvas.restore();
        if (od2Var.Y3()) {
            if (od2Var.W5.b4()) {
                drawable = od2Var.g2(od2Var.K2() ? "drawableMsgOutMenuSelected" : "drawableMsgOutMenu");
            } else {
                drawable = od2Var.K2() ? aje.X3 : aje.W3;
            }
            int M = ((((int) f) + od2Var.j7) - nm.M(od2Var.W5.D == 0 ? 58.0f : 48.0f)) - nm.M(od2Var.U1 ? 18.0f : 0.0f);
            od2Var.Y3 = M;
            int M2 = ((int) f2) - nm.M(2.0f);
            od2Var.Z3 = M2;
            hh0.r(M, M2, drawable);
            float f13 = vd2Var.N1;
            if (f13 != 1.0f && vd2Var.k2) {
                drawable.setAlpha((int) (f13 * 255.0f));
            }
            drawable.draw(canvas);
            if (vd2Var.N1 == 1.0f || !vd2Var.k2) {
                return;
            }
            drawable.setAlpha(yv7.d4);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float V1;
        float f3;
        float f4;
        float f5;
        canvas.save();
        od2 od2Var = this.a;
        vd2 vd2Var = od2Var.Hb;
        int min = Math.min(od2Var.k2(i), nm.M(od2Var.I ? 6.0f : 0.0f) + (od2Var.getCurrentBackgroundRight() - od2Var.getCurrentBackgroundLeft())) - nm.M((od2Var.U1 ? 10 : 0) + 128);
        if (od2Var.P4 == null) {
            uc2 uc2Var = new uc2(this, od2Var, od2Var.K4);
            od2Var.P4 = uc2Var;
            xa7 xa7Var = od2Var.W5;
            TLRPC.Message message = xa7Var.k;
            uc2Var.y(message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && xxe.p(xa7Var), false);
            od2Var.P4.w(xxe.o(od2Var.W5), false);
            od2Var.P4.x(xxe.A(od2Var.W5), false);
        }
        if (od2Var.Z8 != 0) {
            this.b = nm.V1(g59.v(21.0f, i, min), od2Var.l9, 1.0f - od2Var.getVideoTranscriptionProgress());
            V1 = nm.V1(nm.M(3.0f) + od2Var.N4, od2Var.m9 - nm.M(40.0f), 1.0f - od2Var.getVideoTranscriptionProgress());
            this.c = V1;
        } else {
            float v = g59.v(21.0f, i, min);
            xa7 xa7Var2 = od2Var.W5;
            this.b = nm.V1(v, (xa7Var2 == null || !xa7Var2.b4()) ? od2Var.C2() ? Math.min(od2Var.getPhotoImage().v() + nm.M(8.0f), od2Var.getCompactRight() - nm.M(32.0f)) : (nm.M(8.0f) + od2Var.getCurrentBackgroundRight()) - (nm.M(40.0f) * f2) : (nm.M(28.0f) * f2) + (od2Var.getCurrentBackgroundLeft() - nm.M(40.0f)), 1.0f - od2Var.getVideoTranscriptionProgress());
            float M = (od2Var.m7 + vd2Var.j0) - nm.M(28 - (od2Var.M ? 2 : 0));
            jd9 jd9Var = od2Var.R;
            if (!jd9Var.p) {
                M -= jd9Var.i(vd2Var.N1);
            }
            V1 = nm.V1(nm.M(3.0f) + od2Var.N4, ((nm.V1(M, (od2Var.getMediaOffsetY() + (nm.M(44.0f) + od2Var.tb)) - nm.M(1.7f), od2Var.getVideoTranscriptionProgress()) + nm.M(1.7f)) - nm.M(12.0f)) - (od2Var.W5.b4() ? 0.0f : nm.M(28.0f) * f2), 1.0f - od2Var.getVideoTranscriptionProgress());
            this.c = V1;
        }
        uc2 uc2Var2 = od2Var.P4;
        int i2 = (int) this.b;
        int i3 = (int) V1;
        int Y1 = nm.Y1(1.0f - od2Var.getVideoTranscriptionProgress(), nm.M(30.0f), nm.M(32.0f));
        int Y12 = nm.Y1(1.0f - od2Var.getVideoTranscriptionProgress(), nm.M(24.0f), nm.M(32.0f));
        int Y13 = nm.Y1(1.0f - od2Var.getVideoTranscriptionProgress(), nm.M(8.0f), nm.M(16.0f));
        Rect rect = uc2Var2.u;
        if (Y1 == rect.width() && Y12 == rect.height()) {
            f3 = 8.0f;
            f4 = 1.0f;
        } else {
            float f6 = Y1 / 2.0f;
            float f7 = Y13;
            float f8 = Y12 / 2.0f;
            f3 = 8.0f;
            f4 = 1.0f;
            uc2Var2.H = (float) ((Math.atan((f6 - f7) / f8) * 180.0d) / 3.141592653589793d);
            uc2Var2.I = (float) ((Math.atan(f6 / (f8 - f7)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i2, i3, i2 + Y1, i3 + Y12);
        int min2 = Math.min(Math.min(Y1, Y12) / 2, Y13);
        uc2Var2.F = min2;
        uc2Var2.G = min2 << 1;
        uc2 uc2Var3 = od2Var.P4;
        if (od2Var.D2()) {
            f5 = (od2Var.W5.b4() ? 0.02f : 0.0f) + 0.06f;
        } else {
            f5 = 0.156f;
        }
        uc2Var3.B = f5;
        uc2 uc2Var4 = od2Var.P4;
        int f9 = ro2.f(od2Var.P1 == 3 ? f4 : od2Var.getVideoTranscriptionProgress(), aje.u0(od2Var.C2() ? aje.Na : aje.Tc, od2Var.pc), aje.u0(od2Var.W5.b4() ? aje.Dc : aje.lk, od2Var.pc));
        aje.u0(aje.s6, od2Var.pc);
        od2Var.W5.a4();
        float videoTranscriptionProgress = od2Var.P1 == 3 ? 0.0f : f4 - od2Var.getVideoTranscriptionProgress();
        pa9 pa9Var = uc2Var4.p;
        pa9 pa9Var2 = uc2Var4.n;
        boolean z = uc2Var4.b != f9;
        uc2Var4.b = f9;
        uc2Var4.c = f9;
        int p = ro2.p(f9, (int) (Color.alpha(f9) * uc2Var4.B));
        uc2Var4.a = p;
        uc2Var4.e = videoTranscriptionProgress;
        uc2Var4.d = aje.s(p, ro2.p(f9, (int) (Color.alpha(f9) * (aje.I.o() ? 0.3f : 0.2f))));
        Paint paint = uc2Var4.f;
        if (paint == null) {
            paint = new Paint();
            uc2Var4.f = paint;
        }
        paint.setColor(uc2Var4.a);
        uc2Var4.f.setAlpha((int) ((f4 - videoTranscriptionProgress) * r5.getAlpha()));
        if (z || uc2Var4.q == null) {
            int M2 = nm.M(f3);
            int i4 = uc2Var4.d;
            wu9 h0 = aje.h0(M2, M2, M2, M2, 0, i4, i4);
            uc2Var4.q = h0;
            h0.setCallback(uc2Var4.r);
        }
        if (z) {
            pa9Var2.d0 = true;
            pa9Var2.M(uc2Var4.c, "Artboard Outlines");
            pa9Var2.j();
            pa9Var2.F(true);
            pa9Var2.R(0L);
            int alpha = Color.alpha(f9);
            uc2Var4.m = alpha;
            pa9Var2.setAlpha(alpha);
            pa9Var.d0 = true;
            pa9Var.M(uc2Var4.c, "Artboard Outlines");
            pa9Var.j();
            pa9Var.F(true);
            pa9Var.R(0L);
            int alpha2 = Color.alpha(f9);
            uc2Var4.o = alpha2;
            pa9Var.setAlpha(alpha2);
        }
        if (uc2Var4.g == null) {
            Paint paint2 = new Paint(1);
            uc2Var4.g = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            uc2Var4.g.setStrokeCap(Paint.Cap.ROUND);
        }
        uc2Var4.g.setColor(f9);
        od2Var.P4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        canvas.save();
        int M = nm.M(44.0f);
        od2 od2Var = this.a;
        canvas.translate(i, od2Var.getMediaOffsetY() + M + od2Var.tb + f);
        od2Var.R4.draw(canvas);
        canvas.restore();
        xa7 xa7Var = od2Var.W5;
        if (xa7Var.D == 0 || !xa7Var.k.media_unread) {
            return;
        }
        aje.Q1.setColor(aje.u0(xa7Var.b4() ? aje.nc : aje.le, od2Var.pc));
        canvas.drawCircle(nm.M(6.0f) + i + od2Var.T4, od2Var.getMediaOffsetY() + nm.M(51.0f) + od2Var.tb, nm.M(3.0f), aje.Q1);
    }

    public final void d(xa7 xa7Var, boolean z) {
        oa7 oa7Var;
        int M;
        ra7 ra7Var;
        od2 od2Var = this.a;
        jd9 jd9Var = od2Var.R;
        boolean z2 = false;
        od2Var.N9 = (od2Var.A6 || xa7Var.k.fwd_from == null) ? false : true;
        if ((od2Var.n6 && !xa7Var.b4() && (xa7Var.X1() < 0 || xa7Var.X1() == 2666000)) || (((xa7Var.B3() && xa7Var.M4()) || (xa7Var.L3() && xa7Var.k.fwd_from.from_id == null)) && ((oa7Var = od2Var.O) == null || (oa7Var.l & 4) != 0))) {
            z2 = true;
        }
        od2Var.D9 = z2;
        int i = 52;
        if (nm.S1()) {
            int S0 = nm.S0();
            if (od2Var.f7) {
                i = 71;
            } else if (!z) {
                i = od2Var.getCompactAvatarColumnDp();
            }
            M = S0 - nm.M(i + 50);
            od2Var.j7 = Math.min(nm.M(270.0f), M);
        } else {
            int parentWidth = od2Var.getParentWidth();
            if (od2Var.f7) {
                i = 71;
            } else if (!z) {
                i = od2Var.getCompactAvatarColumnDp();
            }
            M = parentWidth - nm.M(i + 50);
            od2Var.j7 = Math.min(nm.M(270.0f), M);
        }
        if (od2Var.O != null) {
            od2Var.j7 = M;
        }
        int x0 = od2Var.x0(M, xa7Var);
        od2Var.setMessageObjectInternal(xa7Var);
        od2Var.y0 = nm.M(82.0f) + od2Var.tb;
        if (nm.M(76.0f) + x0 >= (od2Var.j7 - od2Var.V9) - nm.M(12.0f)) {
            od2Var.y0 = nm.M(14.0f) + od2Var.y0;
        }
        if (od2Var.O != null && (ra7Var = od2Var.N) != null && ra7Var.d.size() > 1) {
            if ((od2Var.O.l & 4) == 0) {
                od2Var.y0 -= nm.M(6.0f);
                od2Var.a2 -= nm.M(6.0f);
            }
            if ((od2Var.O.l & 8) == 0) {
                od2Var.y0 -= nm.M(6.0f);
            }
        }
        if (od2Var.L) {
            od2Var.tb -= nm.M(1.0f);
        }
        jd9Var.getClass();
        jd9Var.o(M - nm.M(24.0f), 3);
        if (jd9Var.p) {
            return;
        }
        jd9Var.n = nm.M(12.0f) + jd9Var.m;
        od2Var.l3(xa7Var);
        int i2 = jd9Var.o;
        if (i2 > od2Var.j7) {
            od2Var.j7 = i2;
        }
        if (nm.M(24.0f) + jd9Var.r + od2Var.V9 > od2Var.j7) {
            jd9Var.n = nm.M(12.0f) + jd9Var.n;
            jd9Var.k -= nm.M(12.0f);
        }
        if (!xa7Var.G0 && xa7Var.z != null) {
            jd9Var.k = nm.M(14.0f) + jd9Var.k;
        }
        od2Var.y0 += jd9Var.n;
    }

    public final void e(xa7 xa7Var, boolean z) {
        int min;
        od2 od2Var = this.a;
        jd9 jd9Var = od2Var.R;
        boolean z2 = true;
        od2Var.N9 = !od2Var.A6;
        if ((!od2Var.n6 || xa7Var.b4() || (xa7Var.X1() >= 0 && xa7Var.X1() != 2666000)) && ((!xa7Var.B3() || !xa7Var.M4()) && ((!xa7Var.L3() || xa7Var.k.fwd_from.from_id != null) && (!od2Var.g7 || xa7Var.b4() || (!od2Var.r6 && (!od2Var.s6 || !od2Var.e7)))))) {
            z2 = false;
        }
        od2Var.D9 = z2;
        int i = 52;
        if (nm.S1()) {
            int S0 = nm.S0();
            if (od2Var.f7) {
                i = 71;
            } else if (!z) {
                i = od2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(S0 - nm.M(i + 50), nm.M(270.0f));
            od2Var.j7 = min;
        } else {
            int parentWidth = od2Var.getParentWidth();
            if (od2Var.f7) {
                i = 71;
            } else if (!z) {
                i = od2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(parentWidth - nm.M(i + 50), nm.M(270.0f));
            od2Var.j7 = min;
        }
        od2Var.x0(min, xa7Var);
        od2Var.setMessageObjectInternal(xa7Var);
        int M = nm.M(70.0f);
        int i2 = od2Var.tb;
        od2Var.y0 = M + i2;
        if (od2Var.L) {
            od2Var.tb = i2 - nm.M(1.0f);
        }
        jd9Var.getClass();
        jd9Var.o(min - nm.M(xa7Var.b4() ? 32.0f : 24.0f), 3);
        if (jd9Var.p) {
            return;
        }
        jd9Var.n = jd9Var.m;
        if (TextUtils.isEmpty(xa7Var.z)) {
            jd9Var.n = nm.M(12.0f) + jd9Var.n;
        } else {
            jd9Var.n = nm.M(8.0f) + jd9Var.n;
        }
        int i3 = jd9Var.o;
        if (i3 > od2Var.j7) {
            od2Var.j7 = i3;
        }
        int M2 = nm.M(6.0f) + od2Var.V9;
        if (xa7.n4(xa7Var.k) && !xa7Var.z4()) {
            M2 -= nm.M(3.0f);
        } else if (xa7Var.b4()) {
            M2 += nm.M(20.5f);
        }
        int extraTimeX = od2Var.getExtraTimeX() + M2;
        if (!od2Var.H2() && jd9Var.r + extraTimeX >= od2Var.j7) {
            jd9Var.n = nm.M(12.0f) + jd9Var.n;
            jd9Var.k -= nm.M(12.0f);
        }
        od2Var.y0 += jd9Var.n;
    }
}
