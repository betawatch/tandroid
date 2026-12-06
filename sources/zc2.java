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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zc2 {
    public final qd2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public zc2(qd2 qd2Var) {
        this.a = qd2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x01cb, code lost:
    
        if (r3 < 1.0f) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, float f, float f2) {
        Drawable drawable;
        k97 k97Var;
        qd2 qd2Var = this.a;
        fd2 fd2Var = qd2Var.F4;
        xd2 xd2Var = qd2Var.xb;
        RadialProgress2 radialProgress2 = qd2Var.P0;
        if (qd2Var.S5.P3()) {
            svb.O2.setColor(svb.w0(svb.kc, qd2Var.fc));
            svb.P2.setColor(svb.w0(qd2Var.y2() ? svb.dc : svb.cc, qd2Var.fc));
            svb.N2.setColor(svb.w0(qd2Var.y2() ? svb.mc : svb.lc, qd2Var.fc));
            radialProgress2.d = svb.w0((qd2Var.y2() || qd2Var.R3) ? svb.ic : svb.hc, qd2Var.fc);
        } else {
            ai9 ai9Var = qd2Var.q8;
            if (ai9Var == null || !qd2Var.Q1) {
                svb.O2.setColor(svb.w0(svb.ie, qd2Var.fc));
                svb.P2.setColor(svb.w0(qd2Var.y2() ? svb.he : svb.ge, qd2Var.fc));
                svb.N2.setColor(svb.w0(qd2Var.y2() ? svb.ke : svb.je, qd2Var.fc));
                radialProgress2.d = svb.w0((qd2Var.y2() || qd2Var.R3) ? svb.ae : svb.Zd, qd2Var.fc);
            } else {
                svb.O2.setColor(ai9Var.h());
                svb.P2.setColor(svb.b(svb.w0(qd2Var.y2() ? svb.he : svb.ge, qd2Var.fc), qd2Var.q8.h()));
                svb.N2.setColor(svb.b(svb.w0(qd2Var.y2() ? svb.ke : svb.je, qd2Var.fc), qd2Var.q8.h()));
                radialProgress2.d = svb.b(svb.w0((qd2Var.y2() || qd2Var.R3) ? svb.ae : svb.Zd, qd2Var.fc), qd2Var.q8.h());
                fd2 fd2Var2 = qd2Var.F4;
                int b = svb.b(svb.w0(svb.le, qd2Var.fc), qd2Var.q8.h());
                int b2 = svb.b(svb.w0(svb.me, qd2Var.fc), qd2Var.q8.h());
                int i = svb.oe;
                fd2Var2.f(b, b2, svb.b(svb.w0(i, qd2Var.fc), qd2Var.q8.h()), svb.b(svb.w0(i, qd2Var.fc), qd2Var.q8.h()), svb.b(svb.w0(svb.ne, qd2Var.fc), qd2Var.q8.h()));
            }
        }
        float f3 = xd2Var.x0 ? xd2Var.h0 : 0.0f;
        j87 j87Var = qd2Var.y2() ? qd2Var.O6 : qd2Var.N6;
        radialProgress2.i.B = j87Var;
        radialProgress2.j.B = j87Var;
        radialProgress2.I = 1.0f;
        if (qd2Var.N1 && (k97Var = qd2Var.S5) != null && k97Var.u2() && qd2Var.S5.p4()) {
            if (qd2Var.S5.O0) {
                float f4 = qd2Var.ba;
                if (f4 != 0.0f) {
                }
            }
            radialProgress2.I *= qd2Var.ba;
        }
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(qd2Var.Q4 + f3 + this.e, qd2Var.getMediaOffsetY() + ul.M(13.0f) + qd2Var.jb);
        this.d.draw(canvas);
        canvas.restore();
        boolean H = MediaController.z().H(qd2Var.S5);
        float f5 = this.h;
        if (H) {
            if (f5 != 1.0f) {
                float f6 = f5 + 0.16f;
                this.h = f6;
                if (f6 > 1.0f) {
                    this.h = 1.0f;
                }
                qd2Var.invalidate();
            }
        } else if (f5 != 0.0f) {
            float f7 = f5 - 0.16f;
            this.h = f7;
            if (f7 < 0.0f) {
                this.h = 0.0f;
            }
            qd2Var.invalidate();
        }
        float f8 = this.h;
        if (f8 > 0.0f) {
            float f9 = qd2Var.J4;
            if (xd2Var.x0) {
                f9 += xd2Var.k0;
            }
            if (f8 != 1.0f) {
                float f10 = qd2Var.I4 + f3;
                canvas.saveLayerAlpha(f10, f9, (fd2Var.f - u5a.E) + f10 + ul.M(24.0f), ul.M(24.0f) + f9, (int) (this.h * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(qd2Var.I4 + f3, f9);
            fd2Var.b(canvas);
            canvas.restore();
        }
        if (this.h < 1.0f) {
            float f11 = qd2Var.Q4 + f3 + this.g;
            float mediaOffsetY = qd2Var.getMediaOffsetY() + ul.M(35.0f) + qd2Var.jb;
            if (this.h != 0.0f) {
                canvas.saveLayerAlpha(f11, mediaOffsetY, this.f.getWidth() + f11, this.f.getHeight() + mediaOffsetY, (int) ((1.0f - this.h) * 255.0f), 31);
            } else {
                canvas.save();
            }
            float f12 = this.h;
            if (f12 != 0.0f) {
                float A = xg4.A(1.0f, f12, 0.3f, 0.7f);
                canvas.scale(A, A, f11, (this.f.getHeight() / 2.0f) + mediaOffsetY);
            }
            canvas.translate(f11, mediaOffsetY);
            this.f.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(f3 + qd2Var.Q4, qd2Var.getMediaOffsetY() + ul.M(57.0f) + qd2Var.jb);
        qd2Var.N4.draw(canvas);
        canvas.restore();
        if (qd2Var.F3()) {
            if (qd2Var.S5.P3()) {
                drawable = qd2Var.a2(qd2Var.y2() ? "drawableMsgOutMenuSelected" : "drawableMsgOutMenu");
            } else {
                drawable = qd2Var.y2() ? svb.d4 : svb.c4;
            }
            int M = ((((int) f) + qd2Var.d7) - ul.M(qd2Var.S5.D == 0 ? 58.0f : 48.0f)) - ul.M(qd2Var.Q1 ? 18.0f : 0.0f);
            qd2Var.U3 = M;
            int M2 = ((int) f2) - ul.M(2.0f);
            qd2Var.V3 = M2;
            mg0.s(M, M2, drawable);
            float f13 = xd2Var.L1;
            if (f13 != 1.0f && xd2Var.i2) {
                drawable.setAlpha((int) (f13 * 255.0f));
            }
            drawable.draw(canvas);
            if (xd2Var.L1 == 1.0f || !xd2Var.i2) {
                return;
            }
            drawable.setAlpha(yt7.d4);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float T1;
        float f3;
        float f4;
        canvas.save();
        qd2 qd2Var = this.a;
        xd2 xd2Var = qd2Var.xb;
        int M = (ul.M(qd2Var.F ? 6.0f : 0.0f) + (qd2Var.getCurrentBackgroundRight() - qd2Var.getCurrentBackgroundLeft())) - ul.M((qd2Var.Q1 ? 10 : 0) + 128);
        if (qd2Var.L4 == null) {
            yc2 yc2Var = new yc2(this, qd2Var, qd2Var.G4);
            qd2Var.L4 = yc2Var;
            k97 k97Var = qd2Var.S5;
            TLRPC.Message message = k97Var.k;
            yc2Var.y(message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && mac.p(k97Var), false);
            qd2Var.L4.w(mac.o(qd2Var.S5), false);
            qd2Var.L4.x(mac.A(qd2Var.S5), false);
        }
        if (qd2Var.T8 != 0) {
            this.b = ul.T1(to9.w(21.0f, i, M), qd2Var.f9, 1.0f - qd2Var.getVideoTranscriptionProgress());
            T1 = ul.T1(ul.M(3.0f) + qd2Var.J4, qd2Var.g9 - ul.M(40.0f), 1.0f - qd2Var.getVideoTranscriptionProgress());
            this.c = T1;
        } else {
            float w = to9.w(21.0f, i, M);
            k97 k97Var2 = qd2Var.S5;
            this.b = ul.T1(w, (k97Var2 == null || !k97Var2.P3()) ? qd2Var.t2() ? Math.min(qd2Var.getPhotoImage().w() + ul.M(8.0f), qd2Var.getCompactRight() - ul.M(32.0f)) : (ul.M(8.0f) + qd2Var.getCurrentBackgroundRight()) - (ul.M(40.0f) * f2) : (ul.M(28.0f) * f2) + (qd2Var.getCurrentBackgroundLeft() - ul.M(40.0f)), 1.0f - qd2Var.getVideoTranscriptionProgress());
            float M2 = (qd2Var.g7 + xd2Var.j0) - ul.M(28 - (qd2Var.J ? 2 : 0));
            xb9 xb9Var = qd2Var.N;
            if (!xb9Var.p) {
                M2 -= xb9Var.i(xd2Var.L1);
            }
            T1 = ul.T1(ul.M(3.0f) + qd2Var.J4, ((ul.T1(M2, (qd2Var.getMediaOffsetY() + (ul.M(44.0f) + qd2Var.jb)) - ul.M(1.7f), qd2Var.getVideoTranscriptionProgress()) + ul.M(1.7f)) - ul.M(12.0f)) - (qd2Var.S5.P3() ? 0.0f : ul.M(28.0f) * f2), 1.0f - qd2Var.getVideoTranscriptionProgress());
            this.c = T1;
        }
        yc2 yc2Var2 = qd2Var.L4;
        int i2 = (int) this.b;
        int i3 = (int) T1;
        int W1 = ul.W1(1.0f - qd2Var.getVideoTranscriptionProgress(), ul.M(30.0f), ul.M(32.0f));
        int W12 = ul.W1(1.0f - qd2Var.getVideoTranscriptionProgress(), ul.M(24.0f), ul.M(32.0f));
        int W13 = ul.W1(1.0f - qd2Var.getVideoTranscriptionProgress(), ul.M(8.0f), ul.M(16.0f));
        Rect rect = yc2Var2.u;
        if (W1 == rect.width() && W12 == rect.height()) {
            f3 = 8.0f;
            f4 = 1.0f;
        } else {
            float f5 = W1 / 2.0f;
            float f6 = W13;
            float f7 = W12 / 2.0f;
            f3 = 8.0f;
            f4 = 1.0f;
            yc2Var2.G = (float) ((Math.atan((f5 - f6) / f7) * 180.0d) / 3.141592653589793d);
            yc2Var2.H = (float) ((Math.atan(f5 / (f7 - f6)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i2, i3, i2 + W1, i3 + W12);
        int min = Math.min(Math.min(W1, W12) / 2, W13);
        yc2Var2.E = min;
        yc2Var2.F = min << 1;
        yc2 yc2Var3 = qd2Var.L4;
        int f8 = qo2.f(qd2Var.L1 == 3 ? f4 : qd2Var.getVideoTranscriptionProgress(), svb.w0(qd2Var.t2() ? svb.Ta : svb.Zc, qd2Var.fc), svb.w0(qd2Var.S5.P3() ? svb.Jc : svb.rk, qd2Var.fc));
        svb.w0(svb.y6, qd2Var.fc);
        qd2Var.S5.O3();
        float videoTranscriptionProgress = qd2Var.L1 == 3 ? 0.0f : f4 - qd2Var.getVideoTranscriptionProgress();
        d99 d99Var = yc2Var3.p;
        d99 d99Var2 = yc2Var3.n;
        boolean z = yc2Var3.b != f8;
        yc2Var3.b = f8;
        yc2Var3.c = f8;
        int o = qo2.o(f8, (int) (Color.alpha(f8) * 0.156f));
        yc2Var3.a = o;
        yc2Var3.e = videoTranscriptionProgress;
        yc2Var3.d = svb.v(o, qo2.o(f8, (int) (Color.alpha(f8) * (svb.I.o() ? 0.3f : 0.2f))));
        Paint paint = yc2Var3.f;
        if (paint == null) {
            paint = new Paint();
            yc2Var3.f = paint;
        }
        paint.setColor(yc2Var3.a);
        yc2Var3.f.setAlpha((int) ((f4 - videoTranscriptionProgress) * r5.getAlpha()));
        if (z || yc2Var3.q == null) {
            int M3 = ul.M(f3);
            int i4 = yc2Var3.d;
            kg0 i0 = svb.i0(M3, M3, M3, M3, 0, i4, i4);
            yc2Var3.q = i0;
            i0.setCallback(yc2Var3.r);
        }
        if (z) {
            d99Var2.a0 = true;
            d99Var2.M(yc2Var3.c, "Artboard Outlines");
            d99Var2.j();
            d99Var2.F(true);
            d99Var2.R(0L);
            int alpha = Color.alpha(f8);
            yc2Var3.m = alpha;
            d99Var2.setAlpha(alpha);
            d99Var.a0 = true;
            d99Var.M(yc2Var3.c, "Artboard Outlines");
            d99Var.j();
            d99Var.F(true);
            d99Var.R(0L);
            int alpha2 = Color.alpha(f8);
            yc2Var3.o = alpha2;
            d99Var.setAlpha(alpha2);
        }
        if (yc2Var3.g == null) {
            Paint paint2 = new Paint(1);
            yc2Var3.g = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            yc2Var3.g.setStrokeCap(Paint.Cap.ROUND);
        }
        yc2Var3.g.setColor(f8);
        qd2Var.L4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        canvas.save();
        int M = ul.M(44.0f);
        qd2 qd2Var = this.a;
        canvas.translate(i, qd2Var.getMediaOffsetY() + M + qd2Var.jb + f);
        qd2Var.N4.draw(canvas);
        canvas.restore();
        k97 k97Var = qd2Var.S5;
        if (k97Var.D == 0 || !k97Var.k.media_unread) {
            return;
        }
        svb.S1.setColor(svb.w0(k97Var.P3() ? svb.tc : svb.re, qd2Var.fc));
        canvas.drawCircle(ul.M(6.0f) + i + qd2Var.P4, qd2Var.getMediaOffsetY() + ul.M(51.0f) + qd2Var.jb, ul.M(3.0f), svb.S1);
    }

    public final void d(k97 k97Var, boolean z) {
        c97 c97Var;
        int M;
        f97 f97Var;
        qd2 qd2Var = this.a;
        xb9 xb9Var = qd2Var.N;
        int i = 0;
        qd2Var.H9 = (qd2Var.w6 || k97Var.k.fwd_from == null) ? false : true;
        qd2Var.x9 = (qd2Var.j6 && !k97Var.P3() && (k97Var.Q1() < 0 || k97Var.Q1() == 2666000)) || (((k97Var.p3() && k97Var.A4()) || (k97Var.z3() && k97Var.k.fwd_from.from_id == null)) && ((c97Var = qd2Var.L) == null || (c97Var.l & 4) != 0));
        if (ul.Q1()) {
            int Q0 = ul.Q0();
            if (qd2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = Q0 - ul.M(i + 50);
            qd2Var.d7 = Math.min(ul.M(270.0f), M);
        } else {
            int parentWidth = qd2Var.getParentWidth();
            if (qd2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = parentWidth - ul.M(i + 50);
            qd2Var.d7 = Math.min(ul.M(270.0f), M);
        }
        if (qd2Var.L != null) {
            qd2Var.d7 = M;
        }
        int v0 = qd2Var.v0(M, k97Var);
        qd2Var.setMessageObjectInternal(k97Var);
        qd2Var.u0 = ul.M(82.0f) + qd2Var.jb;
        if (ul.M(76.0f) + v0 >= (qd2Var.d7 - qd2Var.P9) - ul.M(12.0f)) {
            qd2Var.u0 = ul.M(14.0f) + qd2Var.u0;
        }
        if (qd2Var.L != null && (f97Var = qd2Var.K) != null && f97Var.d.size() > 1) {
            if ((qd2Var.L.l & 4) == 0) {
                qd2Var.u0 -= ul.M(6.0f);
                qd2Var.W1 -= ul.M(6.0f);
            }
            if ((qd2Var.L.l & 8) == 0) {
                qd2Var.u0 -= ul.M(6.0f);
            }
        }
        if (qd2Var.I) {
            qd2Var.jb -= ul.M(1.0f);
        }
        xb9Var.getClass();
        xb9Var.o(M - ul.M(24.0f), 3);
        if (xb9Var.p) {
            return;
        }
        xb9Var.n = ul.M(12.0f) + xb9Var.m;
        qd2Var.X2(k97Var);
        int i2 = xb9Var.o;
        if (i2 > qd2Var.d7) {
            qd2Var.d7 = i2;
        }
        if (ul.M(24.0f) + xb9Var.r + qd2Var.P9 > qd2Var.d7) {
            xb9Var.n = ul.M(12.0f) + xb9Var.n;
            xb9Var.k -= ul.M(12.0f);
        }
        if (!k97Var.G0 && k97Var.z != null) {
            xb9Var.k = ul.M(14.0f) + xb9Var.k;
        }
        qd2Var.u0 += xb9Var.n;
    }

    public final void e(k97 k97Var, boolean z) {
        int min;
        qd2 qd2Var = this.a;
        xb9 xb9Var = qd2Var.N;
        boolean z2 = true;
        qd2Var.H9 = !qd2Var.w6;
        int i = 0;
        if ((!qd2Var.j6 || k97Var.P3() || (k97Var.Q1() >= 0 && k97Var.Q1() != 2666000)) && ((!k97Var.p3() || !k97Var.A4()) && ((!k97Var.z3() || k97Var.k.fwd_from.from_id != null) && (!qd2Var.a7 || k97Var.P3() || (!qd2Var.n6 && (!qd2Var.o6 || !qd2Var.Y6)))))) {
            z2 = false;
        }
        qd2Var.x9 = z2;
        if (ul.Q1()) {
            int Q0 = ul.Q0();
            if (qd2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(Q0 - ul.M(i + 50), ul.M(270.0f));
            qd2Var.d7 = min;
        } else {
            int parentWidth = qd2Var.getParentWidth();
            if (qd2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - ul.M(i + 50), ul.M(270.0f));
            qd2Var.d7 = min;
        }
        qd2Var.v0(min, k97Var);
        qd2Var.setMessageObjectInternal(k97Var);
        int M = ul.M(70.0f);
        int i2 = qd2Var.jb;
        qd2Var.u0 = M + i2;
        if (qd2Var.I) {
            qd2Var.jb = i2 - ul.M(1.0f);
        }
        xb9Var.getClass();
        xb9Var.o(min - ul.M(k97Var.P3() ? 32.0f : 24.0f), 3);
        if (xb9Var.p) {
            return;
        }
        xb9Var.n = xb9Var.m;
        if (TextUtils.isEmpty(k97Var.z)) {
            xb9Var.n = ul.M(12.0f) + xb9Var.n;
        } else {
            xb9Var.n = ul.M(8.0f) + xb9Var.n;
        }
        int i3 = xb9Var.o;
        if (i3 > qd2Var.d7) {
            qd2Var.d7 = i3;
        }
        int M2 = ul.M(6.0f) + qd2Var.P9;
        if (k97.b4(k97Var.k) && !k97Var.n4()) {
            M2 -= ul.M(3.0f);
        } else if (k97Var.P3()) {
            M2 += ul.M(20.5f);
        }
        int extraTimeX = qd2Var.getExtraTimeX() + M2;
        if (!qd2Var.w2() && xb9Var.r + extraTimeX >= qd2Var.d7) {
            xb9Var.n = ul.M(12.0f) + xb9Var.n;
            xb9Var.k -= ul.M(12.0f);
        }
        qd2Var.u0 += xb9Var.n;
    }
}
