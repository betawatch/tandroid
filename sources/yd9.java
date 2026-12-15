// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class yd9 {
    public int A;
    public final ImageReceiver B;
    public final qm C;
    public int D;
    public final u03 E;
    public final io F;
    public final io G;
    public boolean H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public final boolean P;
    public boolean Q;
    public boolean R;
    public rd0 S;
    public ArrayList T;
    public final int U;
    public final View V;
    public final cyb W;
    public final e61 X;
    public final x9b Y;
    public final gb9 Z;
    public final TLRPC.ReactionCount a;
    public byte b;
    public int c;
    public int d;
    public boolean d0;
    public int e;
    public ImageReceiver e0;
    public int f;
    public qm f0;
    public int g;
    public int h;
    public final int i;
    public final int j;
    public final boolean l;
    public boolean m;
    public final String n;
    public boolean o;
    public boolean p;
    public final TLRPC.Reaction q;
    public final ae9 r;
    public boolean t;
    public final String u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;
    public boolean k = true;
    public final Rect s = new Rect();
    public final RectF a0 = new RectF();
    public final RectF b0 = new RectF();
    private final Path c0 = new Path();

    public yd9(yd9 yd9Var, int i, View view, TLRPC.ReactionCount reactionCount, boolean z, cyb cybVar) {
        x9b x9bVar;
        gb9 gb9Var;
        ko koVar = new ko(this, (byte) 8);
        this.U = i;
        this.V = view;
        this.X = new e61(view);
        this.W = cybVar;
        this.R = z;
        if (yd9Var != null) {
            this.E = yd9Var.E;
        }
        if (this.B == null) {
            this.B = new ImageReceiver(null);
        }
        if (this.E == null) {
            this.E = new u03(null, view, false);
        }
        if (this.F == null) {
            io ioVar = new io(true, true, true);
            this.F = ioVar;
            ioVar.L = true;
            ioVar.n(0.4f, 320L, f73.h);
            ioVar.w(bm.M(13.0f));
            ioVar.setCallback(koVar);
            ioVar.x(bm.o());
            ioVar.N = bm.q.x;
        }
        if (this.G == null) {
            io ioVar2 = new io(false, false, false, true, false);
            this.G = ioVar2;
            ioVar2.w(bm.M(12.0f));
            ioVar2.setCallback(koVar);
            ioVar2.x(bm.o());
            ioVar2.N = bm.q.x;
            ioVar2.B = 0.35f;
        }
        this.a = reactionCount;
        TLRPC.Reaction reaction = reactionCount.reaction;
        this.q = reaction;
        ae9 d = ae9.d(reaction);
        this.r = d;
        int i2 = reactionCount.count;
        this.v = i2;
        this.o = reactionCount.chosen;
        this.i = i2;
        this.j = reactionCount.chosen_order;
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            this.n = "stars";
        } else if (reaction instanceof TLRPC.TL_reactionEmoji) {
            this.n = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
        } else {
            if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji)) {
                lm4.j("unsupported");
                throw null;
            }
            this.n = Long.toString(((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
        }
        this.B.p0(view);
        this.P = reactionCount.chosen;
        u03 u03Var = this.E;
        u03Var.E = false;
        u03Var.a = true;
        if (reaction != null) {
            if (d.a) {
                this.l = true;
                if (bf6.e(8200)) {
                    if (yd9Var == null || (gb9Var = yd9Var.Z) == null) {
                        gb9Var = new gb9(R.raw.star_reaction_click, bm.M(40.0f), bm.M(40.0f));
                        this.Z = gb9Var;
                    } else {
                        this.Z = gb9Var;
                    }
                    this.B.g0(gb9Var);
                } else {
                    this.B.g0(a.b.getResources().getDrawable(R.drawable.star_reaction).mutate());
                }
                if (yd9Var == null || (x9bVar = yd9Var.Y) == null) {
                    x9bVar = new x9b(1, joa.o() == 2 ? 18 : 8);
                }
                this.Y = x9bVar;
            } else if (d.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sy6.d0(i).r.get(d.f);
                if (tL_availableReaction != null) {
                    this.B.d0(vt5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", ls3.f(tL_availableReaction.static_icon, gyb.U6, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            } else if (d.g != 0) {
                this.C = new qm(i(), i, d.g);
            }
        }
        this.E.d(bm.M(26.0f), bm.M(100.0f));
        this.E.e = be9.W;
        if (z) {
            this.u = oj7.s1(i).J1(reaction);
            this.t = !TextUtils.isEmpty(r1);
        }
        boolean z2 = this.t;
        io ioVar3 = this.F;
        if (z2) {
            ioVar3.t(ry3.m(this.u, ioVar3.a.getFontMetricsInt(), false, null, 0), !ki6.a0, true);
            boolean z3 = this instanceof m5a;
            u03 u03Var2 = this.E;
            if (z3) {
                u03Var2.c(this.v, false);
            } else {
                u03Var2.c(0, false);
            }
        } else {
            if (ioVar3 != null) {
                ioVar3.t("", false, true);
            }
            this.E.c(this.v, false);
        }
        u03 u03Var3 = this.E;
        u03Var3.G = (byte) 2;
        u03Var3.y = 3;
    }

    public final void a() {
        this.d0 = true;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.I();
        }
        rd0 rd0Var = this.S;
        if (rd0Var != null) {
            rd0Var.e();
        }
        qm qmVar = this.C;
        if (qmVar != null) {
            qmVar.b(this.V);
        }
    }

    public final void b() {
        this.d0 = false;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
        rd0 rd0Var = this.S;
        if (rd0Var != null) {
            rd0Var.f();
        }
        qm qmVar = this.C;
        if (qmVar != null) {
            qmVar.o(this.V);
        }
        c();
    }

    public final void c() {
        ImageReceiver imageReceiver = this.e0;
        if (imageReceiver == null && this.f0 == null) {
            return;
        }
        if (imageReceiver != null) {
            imageReceiver.K();
            this.e0 = null;
        } else if (this.f0 != null) {
            View view = this.V;
            if (view != null && (view.getParent() instanceof View)) {
                view = (View) view.getParent();
            }
            this.f0.o(view);
            this.f0 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0350  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, boolean z, boolean z2, float f5) {
        float f6;
        Rect rect;
        Paint paint;
        ImageReceiver imageReceiver;
        float f7;
        boolean z3;
        float f8;
        float f9;
        ImageReceiver imageReceiver2;
        boolean z4;
        float f10;
        float f11;
        rd0 rd0Var;
        float f12;
        float f13;
        int M;
        int M2;
        ImageReceiver imageReceiver3;
        xt5 xt5Var;
        float f14;
        xt5 xt5Var2;
        boolean z5;
        Paint paint2;
        ca7 N1;
        int u0;
        u03 u03Var = this.E;
        View view = this.V;
        boolean z6 = this.l;
        Rect rect2 = this.s;
        io ioVar = this.F;
        io ioVar2 = this.G;
        cyb cybVar = this.W;
        qm qmVar = this.C;
        ImageReceiver imageReceiver4 = qmVar != null ? qmVar.k : this.B;
        if (this.o) {
            if (z6) {
                this.I = -1529086;
                this.J = -1;
                this.L = -1;
                this.K = -1529086;
            } else {
                this.I = gyb.u0(m() ? gyb.Dc : gyb.lk, cybVar);
                this.J = gyb.u0(m() ? gyb.pk : gyb.ok, cybVar);
                if (view instanceof lm1) {
                    this.L = gyb.u0(gyb.rk, cybVar);
                    this.K = gyb.u0(gyb.qk, cybVar);
                } else {
                    this.L = gyb.u0(m() ? gyb.Dc : gyb.lk, cybVar);
                    this.K = gyb.u0(m() ? gyb.lb : gyb.la, cybVar);
                }
            }
        } else if (z6) {
            this.J = -1529086;
            this.I = 1088989954;
            this.L = -1;
            this.K = 0;
        } else {
            this.J = gyb.u0(m() ? gyb.mk : gyb.nk, cybVar);
            int u02 = gyb.u0(m() ? gyb.Dc : gyb.lk, cybVar);
            this.I = u02;
            this.I = hp2.o(u02, (int) (Color.alpha(u02) * 0.156f));
            this.L = gyb.u0(gyb.Tc, cybVar);
            this.K = 0;
        }
        if (!z6 && (view instanceof yd2) && ((yd2) view).w2()) {
            if (this.o) {
                this.I = gyb.u0(gyb.db, cybVar);
                u0 = gyb.u0(gyb.eb, cybVar);
                this.J = u0;
            } else {
                this.I = hp2.k(gyb.u0(gyb.bb, cybVar), m() ? hp2.k(gyb.u0(gyb.Fa, cybVar), gyb.u0(gyb.oa, cybVar)) : gyb.u0(gyb.oa, cybVar));
                u0 = gyb.u0(gyb.cb, cybVar);
                this.J = u0;
            }
            this.L = u0;
            this.K = this.I;
        }
        if (this.p) {
            this.I = 0;
            this.K = 0;
        }
        s(f3);
        TextPaint textPaint = be9.W;
        textPaint.setColor(this.M);
        if (ioVar != null) {
            ioVar.u(this.M);
        }
        Paint paint3 = be9.T;
        paint3.setColor(this.N);
        boolean z7 = this.R && h() && Color.alpha(this.O) == 0;
        if (f4 != 1.0f) {
            textPaint.setAlpha((int) (textPaint.getAlpha() * f4));
            paint3.setAlpha((int) (paint3.getAlpha() * f4));
        }
        if (imageReceiver4 != null) {
            imageReceiver4.setAlpha(f4);
        }
        if (f5 <= 0.0f || this.H == z2) {
            f6 = 0.0f;
            rect = rect2;
            paint = paint3;
            imageReceiver = imageReceiver4;
        } else {
            if (z2) {
                f6 = 0.0f;
                imageReceiver = imageReceiver4;
                paint = paint3;
                ioVar2.m(0.6f, 650L, 1.6f, f73.k);
                ioVar2.t(bm.p0(this.v, 0), false, true);
                rect = rect2;
                ioVar2.t(ki6.E(this.v, ','), true, true);
            } else {
                f6 = 0.0f;
                rect = rect2;
                paint = paint3;
                imageReceiver = imageReceiver4;
                ioVar2.m(0.6f, 320L, 1.6f, f73.h);
                ioVar2.t(bm.p0(this.v, 0), true, true);
            }
            this.H = z2;
        }
        float a = this.X.a(0.1f);
        int i = this.z;
        if (f5 > 0.0f && !this.R && ioVar2 != null && this.S == null) {
            i = (int) (ioVar2.c() + bm.M(qmVar != null ? 6.0f : 4.0f) + bm.M(20.0f) + bm.M(8.0f) + bm.M(8.0f));
            ioVar2.u(this.M);
        } else if (f3 != 1.0f) {
            f7 = 8.0f;
            if (this.b == 3) {
                i = (int) jo4.z(1.0f, f3, this.e, i * f3);
            }
            RectF rectF = bm.P;
            float f15 = i;
            rectF.set(f, f2, f + f15, this.A + f2);
            if (a == 1.0f) {
                canvas.save();
                canvas.scale(a, a, (f15 / 2.0f) + f, (this.A / 2.0f) + f2);
                z3 = true;
            } else {
                z3 = false;
            }
            float f16 = this.A / 2.0f;
            aia l = l();
            if (j() > f6 || l == null) {
                f8 = 2.0f;
            } else {
                f8 = 2.0f;
                if (!this.p) {
                    f9 = 20.0f;
                    g(canvas, rectF, f16, l.b(j() * f4, 1));
                    if (z && j() < 1.0f && (view instanceof yd2) && (N1 = ((yd2) view).N1(false)) != null && !this.R) {
                        canvas.drawRoundRect(rectF, f16, f16, N1.c);
                    }
                    if (z7) {
                        rectF.right += bm.M(4.0f);
                        canvas.saveLayerAlpha(rectF, uv7.d4, 31);
                        rectF.right -= bm.M(4.0f);
                    }
                    if (this.Y != null) {
                        bf6.e(8200);
                    }
                    g(canvas, rectF, f16, paint);
                    if (this.R && h()) {
                        if (z7) {
                            paint2 = be9.U;
                            paint2.setColor(this.O);
                            paint2.setAlpha((int) (paint2.getAlpha() * f4));
                        } else {
                            paint2 = be9.V;
                        }
                        canvas.drawCircle(rectF.right - bm.M(8.4f), rectF.centerY(), bm.M(2.66f), paint2);
                    }
                    if (z7) {
                        canvas.restore();
                    }
                    imageReceiver2 = imageReceiver;
                    if (imageReceiver2 != null) {
                        if (z6) {
                            M = bm.M(22.0f);
                            M2 = bm.M(4.0f);
                        } else if (qmVar != null) {
                            M = bm.M(24.0f);
                            M2 = bm.M(6.0f);
                            imageReceiver2.q0(bm.M(6.0f));
                        } else {
                            M = bm.M(f9);
                            M2 = bm.M(f7);
                            imageReceiver2.q0(0);
                        }
                        int i2 = (int) ((this.A - M) / f8);
                        if (this.R) {
                            M2 -= bm.M(f8);
                        }
                        int i3 = ((int) f) + M2;
                        int i4 = ((int) f2) + i2;
                        Rect rect3 = rect;
                        rect3.set(i3, i4, i3 + M, M + i4);
                        qm qmVar2 = this.C;
                        if (qmVar2 == null || (imageReceiver3 = qmVar2.k) == null) {
                            imageReceiver3 = this.B;
                        }
                        if (imageReceiver3 != null && rect3 != null) {
                            imageReceiver3.j0(rect3);
                        }
                        qm qmVar3 = this.C;
                        if (qmVar3 != null && this.D != this.M) {
                            int i5 = this.M;
                            this.D = i5;
                            qmVar3.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
                        }
                        if (!this.k) {
                            z4 = z3;
                            xt5Var = null;
                            f14 = f6;
                        } else if (this.l || this.i > 1 || !n() || !this.P) {
                            ImageReceiver k = k();
                            if (k != null) {
                                z5 = k.y() == null || !k.y().q();
                                if (f4 != 1.0f) {
                                    k.setAlpha(f4);
                                    if (f4 <= f6) {
                                        k.K();
                                        o();
                                    }
                                } else if (k.y() != null && !k.y().l0) {
                                    float alpha = k.getAlpha() - 0.08f;
                                    if (alpha <= f6) {
                                        k.K();
                                        o();
                                    } else {
                                        k.setAlpha(alpha);
                                    }
                                    this.V.invalidate();
                                    z5 = true;
                                }
                                float f17 = imageReceiver3.L0 - (imageReceiver3.N0 / f8);
                                float f18 = imageReceiver3.M0 - (imageReceiver3.O0 / f8);
                                z4 = z3;
                                float floor = (int) Math.floor(f17);
                                float floor2 = (int) Math.floor(f18);
                                k.i0(floor, floor2, imageReceiver3.N0 * f8, imageReceiver3.O0 * f8);
                                canvas.save();
                                canvas.translate(f17 - floor, f18 - floor2);
                                xt5Var2 = null;
                                k.h(canvas, null);
                                canvas.restore();
                            } else {
                                z4 = z3;
                                xt5Var2 = null;
                                z5 = true;
                            }
                            if (z5) {
                                imageReceiver3.h(canvas, xt5Var2);
                            }
                            this.m = true;
                        } else {
                            z4 = z3;
                            f14 = f6;
                            xt5Var = null;
                        }
                        imageReceiver3.setAlpha(f14);
                        imageReceiver3.h(canvas, xt5Var);
                        this.m = false;
                    } else {
                        z4 = z3;
                    }
                    if (ioVar != null || ioVar.i() <= 0.0f) {
                        f10 = 0.0f;
                    } else {
                        canvas.save();
                        if (!this.t || h()) {
                            f13 = this.t ? 9 : 8;
                        } else {
                            f13 = 10.0f;
                        }
                        canvas.translate(bm.M(f13) + f + bm.M(f9) + bm.M(f8), f2);
                        ioVar.setBounds(0, 0, this.z, this.A);
                        ioVar.draw(canvas);
                        ioVar.C = (int) (f4 * 255.0f);
                        canvas.restore();
                        f10 = ioVar.c() + (ioVar.i() * bm.M(4.0f));
                    }
                    if (f5 <= 0.0f && !this.R && ioVar2 != null && this.S == null) {
                        float max = Math.max(0.0f, (bm.M(12.0f) - ioVar2.c()) / f8);
                        canvas.save();
                        if (!this.t || h()) {
                            f12 = this.t ? 9 : 8;
                        } else {
                            f12 = 10.0f;
                        }
                        canvas.translate(bm.M(f12) + f + bm.M(f9) + bm.M(qmVar == null ? f8 : 5.0f) + max, f2 - bm.M(1.0f));
                        ioVar2.setBounds(0, 0, this.z, this.A);
                        ioVar2.draw(canvas);
                        ioVar2.C = (int) (255.0f * f4);
                        canvas.restore();
                    } else if (u03Var != null && e()) {
                        canvas.save();
                        if (this.t || h()) {
                            f11 = this.t ? 9 : 8;
                        } else {
                            f11 = 10.0f;
                        }
                        canvas.translate(bm.M(f11) + f + bm.M(f9) + bm.M(qmVar == null ? f8 : 5.0f) + f10 + (!z6 ? -bm.M(1.0f) : 0), f2);
                        u03Var.a(canvas);
                        canvas.restore();
                    }
                    if (!this.R && this.S != null) {
                        canvas.save();
                        canvas.translate(f + bm.M(10.0f) + bm.M(f9) + bm.M(f8), f2);
                        rd0Var = this.S;
                        rd0Var.u = f4;
                        if (rd0Var.w && rd0Var.e != f3) {
                            rd0Var.e = f3;
                            if (f3 == 1.0f) {
                                rd0Var.k();
                                rd0Var.w = false;
                            }
                        }
                        this.S.g(canvas);
                        canvas.restore();
                    }
                    if (z4) {
                        canvas.restore();
                        return;
                    }
                    return;
                }
            }
            f9 = 20.0f;
            if (z) {
                canvas.drawRoundRect(rectF, f16, f16, N1.c);
            }
            if (z7) {
            }
            if (this.Y != null) {
            }
            g(canvas, rectF, f16, paint);
            if (this.R) {
                if (z7) {
                }
                canvas.drawCircle(rectF.right - bm.M(8.4f), rectF.centerY(), bm.M(2.66f), paint2);
            }
            if (z7) {
            }
            imageReceiver2 = imageReceiver;
            if (imageReceiver2 != null) {
            }
            if (ioVar != null) {
            }
            f10 = 0.0f;
            if (f5 <= 0.0f) {
            }
            if (u03Var != null) {
                canvas.save();
                if (this.t) {
                }
                f11 = this.t ? 9 : 8;
                canvas.translate(bm.M(f11) + f + bm.M(f9) + bm.M(qmVar == null ? f8 : 5.0f) + f10 + (!z6 ? -bm.M(1.0f) : 0), f2);
                u03Var.a(canvas);
                canvas.restore();
            }
            if (!this.R) {
                canvas.save();
                canvas.translate(f + bm.M(10.0f) + bm.M(f9) + bm.M(f8), f2);
                rd0Var = this.S;
                rd0Var.u = f4;
                if (rd0Var.w) {
                    rd0Var.e = f3;
                    if (f3 == 1.0f) {
                    }
                }
                this.S.g(canvas);
                canvas.restore();
            }
            if (z4) {
            }
        }
        f7 = 8.0f;
        RectF rectF2 = bm.P;
        float f152 = i;
        rectF2.set(f, f2, f + f152, this.A + f2);
        if (a == 1.0f) {
        }
        float f162 = this.A / 2.0f;
        aia l2 = l();
        if (j() > f6) {
        }
        f8 = 2.0f;
        f9 = 20.0f;
        if (z) {
        }
        if (z7) {
        }
        if (this.Y != null) {
        }
        g(canvas, rectF2, f162, paint);
        if (this.R) {
        }
        if (z7) {
        }
        imageReceiver2 = imageReceiver;
        if (imageReceiver2 != null) {
        }
        if (ioVar != null) {
        }
        f10 = 0.0f;
        if (f5 <= 0.0f) {
        }
        if (u03Var != null) {
        }
        if (!this.R) {
        }
        if (z4) {
        }
    }

    public boolean e() {
        int i = this.v;
        return ((i == 0 || (this.R && !this.t && i == 1)) && this.E.k == 1.0f) ? false : true;
    }

    public final boolean f(Canvas canvas, float f, float f2) {
        x9b x9bVar = this.Y;
        if (x9bVar == null) {
            return false;
        }
        RectF rectF = x9bVar.c;
        if (!bf6.e(8200) || !bf6.e(131072)) {
            return false;
        }
        RectF rectF2 = bm.P;
        rectF2.set(f, f2, this.z + f, this.A + f2);
        float f3 = this.A / 2.0f;
        rectF.set(rectF2);
        rectF.inset(-bm.M(4.0f), -bm.M(4.0f));
        x9bVar.g(rectF);
        boolean d = x9bVar.d();
        x9bVar.a(canvas, hp2.f(j(), hp2.o(this.I, uv7.d4), hp2.f(0.4f, this.L, hp2.o(this.I, uv7.d4))));
        if (this.P) {
            this.c0.rewind();
            this.c0.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.c0);
            x9bVar.a(canvas, this.J);
            canvas.restore();
        }
        return d;
    }

    public final void g(Canvas canvas, RectF rectF, float f, Paint paint) {
        if (!this.R) {
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        RectF rectF2 = this.a0;
        if (rectF2.left != rectF.left || rectF2.top != rectF.top || rectF2.right != rectF.right || rectF2.bottom != rectF.bottom) {
            rectF2.set(rectF);
            be9.h(rectF2, this.b0, this.c0);
        }
        canvas.drawPath(this.c0, paint);
    }

    public boolean h() {
        return true;
    }

    public int i() {
        return this.R ? 18 : 3;
    }

    public float j() {
        return 0.0f;
    }

    public ImageReceiver k() {
        return null;
    }

    public aia l() {
        return null;
    }

    public boolean m() {
        return false;
    }

    public boolean n() {
        return false;
    }

    public final void p(ArrayList arrayList) {
        this.T = arrayList;
        if (arrayList != null) {
            Collections.sort(arrayList, be9.a0);
            if (this.S == null) {
                rd0 rd0Var = new rd0(this.V, false);
                this.S = rd0Var;
                rd0Var.v = (short) 250;
                f73 f73Var = cd2.V;
                rd0Var.s = bm.M(20.0f);
                this.S.p = bm.M(100.0f);
                rd0 rd0Var2 = this.S;
                rd0Var2.o = this.A;
                rd0Var2.h(bm.M(22.0f));
            }
            if (this.d0) {
                this.S.e();
            }
            for (int i = 0; i < arrayList.size() && i != 3; i++) {
                this.S.j(i, this.U, (TLObject) arrayList.get(i));
            }
            this.S.a(false, true);
        }
    }

    public final void q() {
        ImageReceiver imageReceiver;
        qm qmVar = this.C;
        if (qmVar == null || (imageReceiver = qmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            gb9 y = imageReceiver.y();
            if (y != null) {
                y.D(true);
                return;
            }
            fn m = imageReceiver.m();
            if (m != null) {
                m.start();
            }
        }
    }

    public final void r() {
        ImageReceiver imageReceiver;
        qm qmVar = this.C;
        if (qmVar == null || (imageReceiver = qmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            gb9 y = imageReceiver.y();
            if (y != null) {
                y.stop();
                return;
            }
            fn m = imageReceiver.m();
            if (m != null) {
                m.stop();
            }
        }
    }

    public void s(float f) {
        this.M = hp2.f(f, this.h, hp2.f(j(), this.J, this.L));
        int f2 = hp2.f(f, this.f, hp2.f(j(), this.I, this.K));
        this.N = f2;
        this.O = hp2.f(f, this.g, bm.B(f2) > 0.8f ? 0 : 1526726655);
    }

    public void o() {
    }
}
