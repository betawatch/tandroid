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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class vc2 {
    public final md2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public vc2(md2 md2Var) {
        this.a = md2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x01cb, code lost:
    
        if (r3 < 1.0f) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, float f, float f2) {
        Drawable drawable;
        u87 u87Var;
        md2 md2Var = this.a;
        bd2 bd2Var = md2Var.G4;
        td2 td2Var = md2Var.yb;
        RadialProgress2 radialProgress2 = md2Var.Q0;
        if (md2Var.T5.P3()) {
            wtb.O2.setColor(wtb.v0(wtb.kc, md2Var.gc));
            wtb.P2.setColor(wtb.v0(md2Var.A2() ? wtb.dc : wtb.cc, md2Var.gc));
            wtb.N2.setColor(wtb.v0(md2Var.A2() ? wtb.mc : wtb.lc, md2Var.gc));
            radialProgress2.d = wtb.v0((md2Var.A2() || md2Var.S3) ? wtb.ic : wtb.hc, md2Var.gc);
        } else {
            kg9 kg9Var = md2Var.r8;
            if (kg9Var == null || !md2Var.R1) {
                wtb.O2.setColor(wtb.v0(wtb.ie, md2Var.gc));
                wtb.P2.setColor(wtb.v0(md2Var.A2() ? wtb.he : wtb.ge, md2Var.gc));
                wtb.N2.setColor(wtb.v0(md2Var.A2() ? wtb.ke : wtb.je, md2Var.gc));
                radialProgress2.d = wtb.v0((md2Var.A2() || md2Var.S3) ? wtb.ae : wtb.Zd, md2Var.gc);
            } else {
                wtb.O2.setColor(kg9Var.h());
                wtb.P2.setColor(wtb.b(wtb.v0(md2Var.A2() ? wtb.he : wtb.ge, md2Var.gc), md2Var.r8.h()));
                wtb.N2.setColor(wtb.b(wtb.v0(md2Var.A2() ? wtb.ke : wtb.je, md2Var.gc), md2Var.r8.h()));
                radialProgress2.d = wtb.b(wtb.v0((md2Var.A2() || md2Var.S3) ? wtb.ae : wtb.Zd, md2Var.gc), md2Var.r8.h());
                bd2 bd2Var2 = md2Var.G4;
                int b = wtb.b(wtb.v0(wtb.le, md2Var.gc), md2Var.r8.h());
                int b2 = wtb.b(wtb.v0(wtb.me, md2Var.gc), md2Var.r8.h());
                int i = wtb.oe;
                bd2Var2.f(b, b2, wtb.b(wtb.v0(i, md2Var.gc), md2Var.r8.h()), wtb.b(wtb.v0(i, md2Var.gc), md2Var.r8.h()), wtb.b(wtb.v0(wtb.ne, md2Var.gc), md2Var.r8.h()));
            }
        }
        float f3 = td2Var.x0 ? td2Var.h0 : 0.0f;
        t77 t77Var = md2Var.A2() ? md2Var.P6 : md2Var.O6;
        radialProgress2.i.B = t77Var;
        radialProgress2.j.B = t77Var;
        radialProgress2.I = 1.0f;
        if (md2Var.O1 && (u87Var = md2Var.T5) != null && u87Var.u2() && md2Var.T5.p4()) {
            if (md2Var.T5.O0) {
                float f4 = md2Var.ca;
                if (f4 != 0.0f) {
                }
            }
            radialProgress2.I *= md2Var.ca;
        }
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(md2Var.R4 + f3 + this.e, md2Var.getMediaOffsetY() + pl.M(13.0f) + md2Var.kb);
        this.d.draw(canvas);
        canvas.restore();
        boolean H = MediaController.z().H(md2Var.T5);
        float f5 = this.h;
        if (H) {
            if (f5 != 1.0f) {
                float f6 = f5 + 0.16f;
                this.h = f6;
                if (f6 > 1.0f) {
                    this.h = 1.0f;
                }
                md2Var.invalidate();
            }
        } else if (f5 != 0.0f) {
            float f7 = f5 - 0.16f;
            this.h = f7;
            if (f7 < 0.0f) {
                this.h = 0.0f;
            }
            md2Var.invalidate();
        }
        float f8 = this.h;
        if (f8 > 0.0f) {
            float f9 = md2Var.K4;
            if (td2Var.x0) {
                f9 += td2Var.k0;
            }
            if (f8 != 1.0f) {
                float f10 = md2Var.J4 + f3;
                canvas.saveLayerAlpha(f10, f9, (bd2Var.f - c4a.E) + f10 + pl.M(24.0f), pl.M(24.0f) + f9, (int) (this.h * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(md2Var.J4 + f3, f9);
            bd2Var.b(canvas);
            canvas.restore();
        }
        if (this.h < 1.0f) {
            float f11 = md2Var.R4 + f3 + this.g;
            float mediaOffsetY = md2Var.getMediaOffsetY() + pl.M(35.0f) + md2Var.kb;
            if (this.h != 0.0f) {
                canvas.saveLayerAlpha(f11, mediaOffsetY, this.f.getWidth() + f11, this.f.getHeight() + mediaOffsetY, (int) ((1.0f - this.h) * 255.0f), 31);
            } else {
                canvas.save();
            }
            float f12 = this.h;
            if (f12 != 0.0f) {
                float z = en4.z(1.0f, f12, 0.3f, 0.7f);
                canvas.scale(z, z, f11, (this.f.getHeight() / 2.0f) + mediaOffsetY);
            }
            canvas.translate(f11, mediaOffsetY);
            this.f.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(f3 + md2Var.R4, md2Var.getMediaOffsetY() + pl.M(57.0f) + md2Var.kb);
        md2Var.O4.draw(canvas);
        canvas.restore();
        if (md2Var.I3()) {
            if (md2Var.T5.P3()) {
                drawable = md2Var.b2(md2Var.A2() ? "drawableMsgOutMenuSelected" : "drawableMsgOutMenu");
            } else {
                drawable = md2Var.A2() ? wtb.d4 : wtb.c4;
            }
            int M = ((((int) f) + md2Var.e7) - pl.M(md2Var.T5.D == 0 ? 58.0f : 48.0f)) - pl.M(md2Var.R1 ? 18.0f : 0.0f);
            md2Var.V3 = M;
            int M2 = ((int) f2) - pl.M(2.0f);
            md2Var.W3 = M2;
            hg0.s(M, M2, drawable);
            float f13 = td2Var.L1;
            if (f13 != 1.0f && td2Var.i2) {
                drawable.setAlpha((int) (f13 * 255.0f));
            }
            drawable.draw(canvas);
            if (td2Var.L1 == 1.0f || !td2Var.i2) {
                return;
            }
            drawable.setAlpha(es7.d4);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float T1;
        float f3;
        float f4;
        canvas.save();
        md2 md2Var = this.a;
        td2 td2Var = md2Var.yb;
        int M = (pl.M(md2Var.G ? 6.0f : 0.0f) + (md2Var.getCurrentBackgroundRight() - md2Var.getCurrentBackgroundLeft())) - pl.M((md2Var.R1 ? 10 : 0) + 128);
        if (md2Var.M4 == null) {
            uc2 uc2Var = new uc2(this, md2Var, md2Var.H4);
            md2Var.M4 = uc2Var;
            u87 u87Var = md2Var.T5;
            TLRPC.Message message = u87Var.k;
            uc2Var.y(message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && s8c.p(u87Var), false);
            md2Var.M4.w(s8c.o(md2Var.T5), false);
            md2Var.M4.x(s8c.A(md2Var.T5), false);
        }
        if (md2Var.U8 != 0) {
            this.b = pl.T1(ep9.v(21.0f, i, M), md2Var.g9, 1.0f - md2Var.getVideoTranscriptionProgress());
            T1 = pl.T1(pl.M(3.0f) + md2Var.K4, md2Var.h9 - pl.M(40.0f), 1.0f - md2Var.getVideoTranscriptionProgress());
            this.c = T1;
        } else {
            float v = ep9.v(21.0f, i, M);
            u87 u87Var2 = md2Var.T5;
            this.b = pl.T1(v, (u87Var2 == null || !u87Var2.P3()) ? md2Var.v2() ? Math.min(md2Var.getPhotoImage().w() + pl.M(8.0f), md2Var.getCompactRight() - pl.M(32.0f)) : (pl.M(8.0f) + md2Var.getCurrentBackgroundRight()) - (pl.M(40.0f) * f2) : (pl.M(28.0f) * f2) + (md2Var.getCurrentBackgroundLeft() - pl.M(40.0f)), 1.0f - md2Var.getVideoTranscriptionProgress());
            float M2 = (md2Var.h7 + td2Var.j0) - pl.M(28 - (md2Var.K ? 2 : 0));
            ha9 ha9Var = md2Var.O;
            if (!ha9Var.p) {
                M2 -= ha9Var.i(td2Var.L1);
            }
            T1 = pl.T1(pl.M(3.0f) + md2Var.K4, ((pl.T1(M2, (md2Var.getMediaOffsetY() + (pl.M(44.0f) + md2Var.kb)) - pl.M(1.7f), md2Var.getVideoTranscriptionProgress()) + pl.M(1.7f)) - pl.M(12.0f)) - (md2Var.T5.P3() ? 0.0f : pl.M(28.0f) * f2), 1.0f - md2Var.getVideoTranscriptionProgress());
            this.c = T1;
        }
        uc2 uc2Var2 = md2Var.M4;
        int i2 = (int) this.b;
        int i3 = (int) T1;
        int W1 = pl.W1(1.0f - md2Var.getVideoTranscriptionProgress(), pl.M(30.0f), pl.M(32.0f));
        int W12 = pl.W1(1.0f - md2Var.getVideoTranscriptionProgress(), pl.M(24.0f), pl.M(32.0f));
        int W13 = pl.W1(1.0f - md2Var.getVideoTranscriptionProgress(), pl.M(8.0f), pl.M(16.0f));
        Rect rect = uc2Var2.u;
        if (W1 == rect.width() && W12 == rect.height()) {
            f3 = 8.0f;
            f4 = 1.0f;
        } else {
            float f5 = W1 / 2.0f;
            float f6 = W13;
            float f7 = W12 / 2.0f;
            f3 = 8.0f;
            f4 = 1.0f;
            uc2Var2.G = (float) ((Math.atan((f5 - f6) / f7) * 180.0d) / 3.141592653589793d);
            uc2Var2.H = (float) ((Math.atan(f5 / (f7 - f6)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i2, i3, i2 + W1, i3 + W12);
        int min = Math.min(Math.min(W1, W12) / 2, W13);
        uc2Var2.E = min;
        uc2Var2.F = min << 1;
        uc2 uc2Var3 = md2Var.M4;
        int f8 = mo2.f(md2Var.M1 == 3 ? f4 : md2Var.getVideoTranscriptionProgress(), wtb.v0(md2Var.v2() ? wtb.Ta : wtb.Zc, md2Var.gc), wtb.v0(md2Var.T5.P3() ? wtb.Jc : wtb.tk, md2Var.gc));
        wtb.v0(wtb.y6, md2Var.gc);
        md2Var.T5.O3();
        float videoTranscriptionProgress = md2Var.M1 == 3 ? 0.0f : f4 - md2Var.getVideoTranscriptionProgress();
        l79 l79Var = uc2Var3.p;
        l79 l79Var2 = uc2Var3.n;
        boolean z = uc2Var3.b != f8;
        uc2Var3.b = f8;
        uc2Var3.c = f8;
        int o = mo2.o(f8, (int) (Color.alpha(f8) * 0.156f));
        uc2Var3.a = o;
        uc2Var3.e = videoTranscriptionProgress;
        uc2Var3.d = wtb.v(o, mo2.o(f8, (int) (Color.alpha(f8) * (wtb.I.o() ? 0.3f : 0.2f))));
        Paint paint = uc2Var3.f;
        if (paint == null) {
            paint = new Paint();
            uc2Var3.f = paint;
        }
        paint.setColor(uc2Var3.a);
        uc2Var3.f.setAlpha((int) ((f4 - videoTranscriptionProgress) * r5.getAlpha()));
        if (z || uc2Var3.q == null) {
            int M3 = pl.M(f3);
            int i4 = uc2Var3.d;
            fg0 i0 = wtb.i0(M3, M3, M3, M3, 0, i4, i4);
            uc2Var3.q = i0;
            i0.setCallback(uc2Var3.r);
        }
        if (z) {
            l79Var2.a0 = true;
            l79Var2.M(uc2Var3.c, "Artboard Outlines");
            l79Var2.j();
            l79Var2.F(true);
            l79Var2.R(0L);
            int alpha = Color.alpha(f8);
            uc2Var3.m = alpha;
            l79Var2.setAlpha(alpha);
            l79Var.a0 = true;
            l79Var.M(uc2Var3.c, "Artboard Outlines");
            l79Var.j();
            l79Var.F(true);
            l79Var.R(0L);
            int alpha2 = Color.alpha(f8);
            uc2Var3.o = alpha2;
            l79Var.setAlpha(alpha2);
        }
        if (uc2Var3.g == null) {
            Paint paint2 = new Paint(1);
            uc2Var3.g = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            uc2Var3.g.setStrokeCap(Paint.Cap.ROUND);
        }
        uc2Var3.g.setColor(f8);
        md2Var.M4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        canvas.save();
        int M = pl.M(44.0f);
        md2 md2Var = this.a;
        canvas.translate(i, md2Var.getMediaOffsetY() + M + md2Var.kb + f);
        md2Var.O4.draw(canvas);
        canvas.restore();
        u87 u87Var = md2Var.T5;
        if (u87Var.D == 0 || !u87Var.k.media_unread) {
            return;
        }
        wtb.S1.setColor(wtb.v0(u87Var.P3() ? wtb.tc : wtb.re, md2Var.gc));
        canvas.drawCircle(pl.M(6.0f) + i + md2Var.Q4, md2Var.getMediaOffsetY() + pl.M(51.0f) + md2Var.kb, pl.M(3.0f), wtb.S1);
    }

    public final void d(u87 u87Var, boolean z) {
        m87 m87Var;
        int M;
        p87 p87Var;
        md2 md2Var = this.a;
        ha9 ha9Var = md2Var.O;
        int i = 0;
        md2Var.I9 = (md2Var.x6 || u87Var.k.fwd_from == null) ? false : true;
        md2Var.y9 = (md2Var.k6 && !u87Var.P3() && (u87Var.Q1() < 0 || u87Var.Q1() == 2666000)) || (((u87Var.p3() && u87Var.A4()) || (u87Var.z3() && u87Var.k.fwd_from.from_id == null)) && ((m87Var = md2Var.M) == null || (m87Var.l & 4) != 0));
        if (pl.Q1()) {
            int Q0 = pl.Q0();
            if (md2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = Q0 - pl.M(i + 50);
            md2Var.e7 = Math.min(pl.M(270.0f), M);
        } else {
            int parentWidth = md2Var.getParentWidth();
            if (md2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = parentWidth - pl.M(i + 50);
            md2Var.e7 = Math.min(pl.M(270.0f), M);
        }
        if (md2Var.M != null) {
            md2Var.e7 = M;
        }
        int w0 = md2Var.w0(M, u87Var);
        md2Var.setMessageObjectInternal(u87Var);
        md2Var.v0 = pl.M(82.0f) + md2Var.kb;
        if (pl.M(76.0f) + w0 >= (md2Var.e7 - md2Var.Q9) - pl.M(12.0f)) {
            md2Var.v0 = pl.M(14.0f) + md2Var.v0;
        }
        if (md2Var.M != null && (p87Var = md2Var.L) != null && p87Var.d.size() > 1) {
            if ((md2Var.M.l & 4) == 0) {
                md2Var.v0 -= pl.M(6.0f);
                md2Var.X1 -= pl.M(6.0f);
            }
            if ((md2Var.M.l & 8) == 0) {
                md2Var.v0 -= pl.M(6.0f);
            }
        }
        if (md2Var.J) {
            md2Var.kb -= pl.M(1.0f);
        }
        ha9Var.getClass();
        ha9Var.o(M - pl.M(24.0f), 3);
        if (ha9Var.p) {
            return;
        }
        ha9Var.n = pl.M(12.0f) + ha9Var.m;
        md2Var.Z2(u87Var);
        int i2 = ha9Var.o;
        if (i2 > md2Var.e7) {
            md2Var.e7 = i2;
        }
        if (pl.M(24.0f) + ha9Var.r + md2Var.Q9 > md2Var.e7) {
            ha9Var.n = pl.M(12.0f) + ha9Var.n;
            ha9Var.k -= pl.M(12.0f);
        }
        if (!u87Var.G0 && u87Var.z != null) {
            ha9Var.k = pl.M(14.0f) + ha9Var.k;
        }
        md2Var.v0 += ha9Var.n;
    }

    public final void e(u87 u87Var, boolean z) {
        int min;
        md2 md2Var = this.a;
        ha9 ha9Var = md2Var.O;
        boolean z2 = true;
        md2Var.I9 = !md2Var.x6;
        int i = 0;
        if ((!md2Var.k6 || u87Var.P3() || (u87Var.Q1() >= 0 && u87Var.Q1() != 2666000)) && ((!u87Var.p3() || !u87Var.A4()) && ((!u87Var.z3() || u87Var.k.fwd_from.from_id != null) && (!md2Var.b7 || u87Var.P3() || (!md2Var.o6 && (!md2Var.p6 || !md2Var.Z6)))))) {
            z2 = false;
        }
        md2Var.y9 = z2;
        if (pl.Q1()) {
            int Q0 = pl.Q0();
            if (md2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(Q0 - pl.M(i + 50), pl.M(270.0f));
            md2Var.e7 = min;
        } else {
            int parentWidth = md2Var.getParentWidth();
            if (md2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - pl.M(i + 50), pl.M(270.0f));
            md2Var.e7 = min;
        }
        md2Var.w0(min, u87Var);
        md2Var.setMessageObjectInternal(u87Var);
        int M = pl.M(70.0f);
        int i2 = md2Var.kb;
        md2Var.v0 = M + i2;
        if (md2Var.J) {
            md2Var.kb = i2 - pl.M(1.0f);
        }
        ha9Var.getClass();
        ha9Var.o(min - pl.M(u87Var.P3() ? 32.0f : 24.0f), 3);
        if (ha9Var.p) {
            return;
        }
        ha9Var.n = ha9Var.m;
        if (TextUtils.isEmpty(u87Var.z)) {
            ha9Var.n = pl.M(12.0f) + ha9Var.n;
        } else {
            ha9Var.n = pl.M(8.0f) + ha9Var.n;
        }
        int i3 = ha9Var.o;
        if (i3 > md2Var.e7) {
            md2Var.e7 = i3;
        }
        int M2 = pl.M(6.0f) + md2Var.Q9;
        if (u87.b4(u87Var.k) && !u87Var.n4()) {
            M2 -= pl.M(3.0f);
        } else if (u87Var.P3()) {
            M2 += pl.M(20.5f);
        }
        int extraTimeX = md2Var.getExtraTimeX() + M2;
        if (!md2Var.y2() && ha9Var.r + extraTimeX >= md2Var.e7) {
            ha9Var.n = pl.M(12.0f) + ha9Var.n;
            ha9Var.k -= pl.M(12.0f);
        }
        md2Var.v0 += ha9Var.n;
    }
}
