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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class y59 {
    public int A;
    public final ImageReceiver B;
    public final en C;
    public int D;
    public final lx2 E;
    public final wo F;
    public final wo G;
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
    public be0 S;
    public ArrayList T;
    public final int U;
    public final View V;
    public final ave W;
    public final u51 X;
    public final zxa Y;
    public final n39 Z;
    public final aqc a;
    public byte b;
    public int c;
    public int d;
    public boolean d0;
    public int e;
    public ImageReceiver e0;
    public int f;
    public en f0;
    public int g;
    public int h;
    public final int i;
    public final int j;
    public final boolean l;
    public boolean m;
    public final String n;
    public boolean o;
    public boolean p;
    public final zpc q;
    public final a69 r;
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

    public y59(y59 y59Var, int i, View view, aqc aqcVar, boolean z, ave aveVar) {
        zxa zxaVar;
        n39 n39Var;
        yo yoVar = new yo(this, (byte) 8);
        this.U = i;
        this.V = view;
        this.X = new u51(view);
        this.W = aveVar;
        this.R = z;
        if (y59Var != null) {
            this.E = y59Var.E;
        }
        if (this.B == null) {
            this.B = new ImageReceiver(null);
        }
        if (this.E == null) {
            this.E = new lx2(null, view, false);
        }
        if (this.F == null) {
            wo woVar = new wo(true, true, true);
            this.F = woVar;
            woVar.L = true;
            woVar.n(0.4f, 320L, q33.h);
            woVar.w(pm.M(13.0f));
            woVar.setCallback(yoVar);
            woVar.x(pm.o());
            woVar.N = pm.q.x;
        }
        if (this.G == null) {
            wo woVar2 = new wo(false, false, false, true, false);
            this.G = woVar2;
            woVar2.w(pm.M(12.0f));
            woVar2.setCallback(yoVar);
            woVar2.x(pm.o());
            woVar2.N = pm.q.x;
            woVar2.B = 0.35f;
        }
        this.a = aqcVar;
        zpc zpcVar = aqcVar.reaction;
        this.q = zpcVar;
        a69 e = a69.e(zpcVar);
        this.r = e;
        int i2 = aqcVar.count;
        this.v = i2;
        this.o = aqcVar.chosen;
        this.i = i2;
        this.j = aqcVar.chosen_order;
        if (zpcVar instanceof gqc) {
            this.n = "stars";
        } else if (zpcVar instanceof eqc) {
            this.n = ((eqc) zpcVar).emoticon;
        } else {
            if (!(zpcVar instanceof dqc)) {
                zi4.h("unsupported");
                throw null;
            }
            this.n = Long.toString(((dqc) zpcVar).document_id);
        }
        this.B.n0(view);
        this.P = aqcVar.chosen;
        lx2 lx2Var = this.E;
        lx2Var.E = false;
        lx2Var.a = true;
        if (zpcVar != null) {
            if (e.a) {
                this.l = true;
                if (a3i.e(8200)) {
                    if (y59Var == null || (n39Var = y59Var.Z) == null) {
                        n39Var = new n39(R.raw.star_reaction_click, pm.M(40.0f), pm.M(40.0f));
                        this.Z = n39Var;
                    } else {
                        this.Z = n39Var;
                    }
                    this.B.e0(n39Var);
                } else {
                    this.B.e0(a.b.getResources().getDrawable(R.drawable.star_reaction).mutate());
                }
                if (y59Var == null || (zxaVar = y59Var.Y) == null) {
                    zxaVar = new zxa(1, yda.o() == 2 ? 18 : 8);
                }
                this.Y = zxaVar;
            } else if (e.f != null) {
                tfb tfbVar = (tfb) ut6.e0(i).r.get(e.f);
                if (tfbVar != null) {
                    this.B.b0(vo5.b(tfbVar.center_icon), "40_40_lastreactframe", iuh.e(tfbVar.static_icon, eve.U6, 1.0f, null), "webp", tfbVar, 1);
                }
            } else if (e.g != 0) {
                this.C = new en(i(), i, e.g);
            }
        }
        this.E.d(pm.M(26.0f), pm.M(100.0f));
        this.E.e = b69.W;
        if (z) {
            this.u = rd7.w1(i).N1(zpcVar);
            this.t = !TextUtils.isEmpty(r1);
        }
        boolean z2 = this.t;
        wo woVar3 = this.F;
        if (z2) {
            woVar3.t(lw3.m(this.u, woVar3.a.getFontMetricsInt(), false, null, 0), !md6.a0, true);
            boolean z3 = this instanceof bw9;
            lx2 lx2Var2 = this.E;
            if (z3) {
                lx2Var2.c(this.v, false);
            } else {
                lx2Var2.c(0, false);
            }
        } else {
            if (woVar3 != null) {
                woVar3.t("", false, true);
            }
            this.E.c(this.v, false);
        }
        lx2 lx2Var3 = this.E;
        lx2Var3.G = (byte) 2;
        lx2Var3.y = 3;
    }

    public final void a() {
        this.d0 = true;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
        be0 be0Var = this.S;
        if (be0Var != null) {
            be0Var.e();
        }
        en enVar = this.C;
        if (enVar != null) {
            enVar.b(this.V);
        }
    }

    public final void b() {
        this.d0 = false;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
        be0 be0Var = this.S;
        if (be0Var != null) {
            be0Var.f();
        }
        en enVar = this.C;
        if (enVar != null) {
            enVar.o(this.V);
        }
        c();
    }

    public final void c() {
        ImageReceiver imageReceiver = this.e0;
        if (imageReceiver == null && this.f0 == null) {
            return;
        }
        if (imageReceiver != null) {
            imageReceiver.J();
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

    /* JADX WARN: Removed duplicated region for block: B:101:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0614  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:212:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0331  */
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
        float f10;
        float f11;
        be0 be0Var;
        float f12;
        float f13;
        int M;
        int M2;
        ImageReceiver imageReceiver3;
        boolean z4;
        Paint paint2;
        q47 U1;
        int u0;
        lx2 lx2Var = this.E;
        View view = this.V;
        boolean z5 = this.l;
        Rect rect2 = this.s;
        wo woVar = this.F;
        wo woVar2 = this.G;
        ave aveVar = this.W;
        en enVar = this.C;
        ImageReceiver imageReceiver4 = enVar != null ? enVar.k : this.B;
        if (this.o) {
            if (z5) {
                this.I = -1529086;
                this.J = -1;
                this.L = -1;
                this.K = -1529086;
            } else {
                this.I = eve.u0(m() ? eve.Dc : eve.lk, aveVar);
                this.J = eve.u0(m() ? eve.pk : eve.ok, aveVar);
                if (view instanceof pl1) {
                    this.L = eve.u0(eve.rk, aveVar);
                    this.K = eve.u0(eve.qk, aveVar);
                } else {
                    this.L = eve.u0(m() ? eve.Dc : eve.lk, aveVar);
                    this.K = eve.u0(m() ? eve.lb : eve.la, aveVar);
                }
            }
        } else if (z5) {
            this.J = -1529086;
            this.I = 1088989954;
            this.L = -1;
            this.K = 0;
        } else {
            this.J = eve.u0(m() ? eve.mk : eve.nk, aveVar);
            int u02 = eve.u0(m() ? eve.Dc : eve.lk, aveVar);
            this.I = u02;
            this.I = im2.p(u02, (int) (Color.alpha(u02) * 0.156f));
            this.L = eve.u0(eve.Tc, aveVar);
            this.K = 0;
        }
        if (!z5) {
            Paint paint3 = b69.T;
            if ((view instanceof nb2) && ((nb2) view).F2()) {
                if (this.o) {
                    this.I = eve.u0(eve.Je, aveVar) | (-16777216);
                    u0 = eve.u0(eve.Bi, aveVar);
                    this.J = u0;
                } else {
                    this.I = im2.l(eve.u0(eve.bb, aveVar), m() ? eve.y0(aveVar) : eve.u0(eve.oa, aveVar));
                    u0 = aveVar != null ? aveVar.a() : eve.I.o() ? eve.u0(eve.cb, aveVar) : eve.u0(eve.Ba, aveVar) | (-16777216);
                    this.J = u0;
                }
                this.L = u0;
                this.K = this.I;
            }
        }
        if (this.p) {
            this.I = 0;
            this.K = 0;
        }
        s(f3);
        TextPaint textPaint = b69.W;
        textPaint.setColor(this.M);
        if (woVar != null) {
            woVar.u(this.M);
        }
        Paint paint4 = b69.T;
        paint4.setColor(this.N);
        boolean z6 = this.R && h() && Color.alpha(this.O) == 0;
        if (f4 != 1.0f) {
            textPaint.setAlpha((int) (textPaint.getAlpha() * f4));
            paint4.setAlpha((int) (paint4.getAlpha() * f4));
        }
        if (imageReceiver4 != null) {
            imageReceiver4.setAlpha(f4);
        }
        if (f5 <= 0.0f || this.H == z2) {
            f6 = 0.0f;
            rect = rect2;
            paint = paint4;
            imageReceiver = imageReceiver4;
        } else {
            if (z2) {
                f6 = 0.0f;
                imageReceiver = imageReceiver4;
                paint = paint4;
                woVar2.m(0.6f, 650L, 1.6f, q33.k);
                woVar2.t(pm.p0(this.v, 0), false, true);
                rect = rect2;
                woVar2.t(md6.E(this.v, ','), true, true);
            } else {
                f6 = 0.0f;
                rect = rect2;
                paint = paint4;
                imageReceiver = imageReceiver4;
                woVar2.m(0.6f, 320L, 1.6f, q33.h);
                woVar2.t(pm.p0(this.v, 0), true, true);
            }
            this.H = z2;
        }
        float a = this.X.a(0.1f);
        int i = this.z;
        if (f5 > 0.0f && !this.R && woVar2 != null && this.S == null) {
            i = (int) (woVar2.c() + pm.M(enVar != null ? 6.0f : 4.0f) + pm.M(20.0f) + pm.M(8.0f) + pm.M(8.0f));
            woVar2.u(this.M);
        } else if (f3 != 1.0f) {
            f7 = 8.0f;
            if (this.b == 3) {
                i = (int) vd4.A(1.0f, f3, this.e, i * f3);
            }
            RectF rectF = pm.P;
            float f14 = i;
            rectF.set(f, f2, f + f14, this.A + f2);
            if (a == 1.0f) {
                canvas.save();
                canvas.scale(a, a, (f14 / 2.0f) + f, (this.A / 2.0f) + f2);
                z3 = true;
            } else {
                z3 = false;
            }
            float f15 = this.A / 2.0f;
            d8a l = l();
            if (j() > f6 || l == null) {
                f8 = 2.0f;
            } else {
                f8 = 2.0f;
                if (!this.p) {
                    f9 = 20.0f;
                    g(canvas, rectF, f15, l.b(j() * f4, 1));
                    if (z && j() < 1.0f && (view instanceof nb2) && (U1 = ((nb2) view).U1(false)) != null && !this.R) {
                        canvas.drawRoundRect(rectF, f15, f15, U1.c);
                    }
                    if (z6) {
                        rectF.right += pm.M(4.0f);
                        canvas.saveLayerAlpha(rectF, jq7.d4, 31);
                        rectF.right -= pm.M(4.0f);
                    }
                    if (this.Y != null) {
                        a3i.e(8200);
                    }
                    g(canvas, rectF, f15, paint);
                    if (this.R && h()) {
                        if (z6) {
                            paint2 = b69.U;
                            paint2.setColor(this.O);
                            paint2.setAlpha((int) (paint2.getAlpha() * f4));
                        } else {
                            paint2 = b69.V;
                        }
                        canvas.drawCircle(rectF.right - pm.M(8.4f), rectF.centerY(), pm.M(2.66f), paint2);
                    }
                    if (z6) {
                        canvas.restore();
                    }
                    imageReceiver2 = imageReceiver;
                    if (imageReceiver2 != null) {
                        int i2 = ((view instanceof nb2) && ((nb2) view).F2()) ? 2 : 0;
                        if (z5) {
                            M = pm.M(22 - i2);
                            M2 = (pm.M(i2) / 2) + pm.M(4.0f);
                        } else if (enVar != null) {
                            M = pm.M(24 - i2);
                            M2 = (pm.M(i2) / 2) + pm.M(6.0f);
                            imageReceiver2.o0(pm.M(6.0f));
                        } else {
                            M = pm.M(20 - i2);
                            M2 = (pm.M(i2) / 2) + pm.M(f7);
                            imageReceiver2.o0(0);
                        }
                        int i3 = (int) ((this.A - M) / f8);
                        if (this.R) {
                            M2 -= pm.M(f8);
                        }
                        int i4 = ((int) f) + M2;
                        int i5 = ((int) f2) + i3;
                        Rect rect3 = rect;
                        rect3.set(i4, i5, i4 + M, M + i5);
                        en enVar2 = this.C;
                        if (enVar2 == null || (imageReceiver3 = enVar2.k) == null) {
                            imageReceiver3 = this.B;
                        }
                        if (imageReceiver3 != null && rect3 != null) {
                            imageReceiver3.h0(rect3);
                        }
                        en enVar3 = this.C;
                        if (enVar3 != null && this.D != this.M) {
                            int i6 = this.M;
                            this.D = i6;
                            enVar3.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
                        }
                        if (!this.k || (!this.l && this.i <= 1 && n() && this.P)) {
                            imageReceiver3.setAlpha(f6);
                            imageReceiver3.g(canvas);
                            this.m = false;
                        } else {
                            ImageReceiver k = k();
                            if (k != null) {
                                boolean z7 = k.x() == null || !k.x().q();
                                if (f4 != 1.0f) {
                                    k.setAlpha(f4);
                                    if (f4 <= f6) {
                                        k.J();
                                        o();
                                    }
                                } else if (k.x() != null && !k.x().m0) {
                                    float alpha = k.getAlpha() - 0.08f;
                                    if (alpha <= f6) {
                                        k.J();
                                        o();
                                    } else {
                                        k.setAlpha(alpha);
                                    }
                                    this.V.invalidate();
                                    z7 = true;
                                }
                                float f16 = imageReceiver3.O0 - (imageReceiver3.Q0 / f8);
                                float f17 = imageReceiver3.P0 - (imageReceiver3.R0 / f8);
                                float floor = (int) Math.floor(f16);
                                float floor2 = (int) Math.floor(f17);
                                k.g0(floor, floor2, imageReceiver3.Q0 * f8, imageReceiver3.R0 * f8);
                                canvas.save();
                                canvas.translate(f16 - floor, f17 - floor2);
                                k.g(canvas);
                                canvas.restore();
                                z4 = z7;
                            } else {
                                z4 = true;
                            }
                            if (z4) {
                                imageReceiver3.g(canvas);
                            }
                            this.m = true;
                        }
                    }
                    if (woVar != null || woVar.i() <= 0.0f) {
                        f10 = 0.0f;
                    } else {
                        canvas.save();
                        if (!this.t || h()) {
                            f13 = this.t ? 9 : 8;
                        } else {
                            f13 = 10.0f;
                        }
                        canvas.translate(pm.M(f13) + f + pm.M(f9) + pm.M(f8), f2);
                        woVar.setBounds(0, 0, this.z, this.A);
                        woVar.draw(canvas);
                        woVar.C = (int) (f4 * 255.0f);
                        canvas.restore();
                        f10 = woVar.c() + (woVar.i() * pm.M(4.0f));
                    }
                    if (f5 <= 0.0f && !this.R && woVar2 != null && this.S == null) {
                        float max = Math.max(0.0f, (pm.M(12.0f) - woVar2.c()) / f8);
                        canvas.save();
                        if (!this.t || h()) {
                            f12 = this.t ? 9 : 8;
                        } else {
                            f12 = 10.0f;
                        }
                        canvas.translate(pm.M(f12) + f + pm.M(f9) + pm.M(enVar == null ? f8 : 5.0f) + max, f2 - pm.M(1.0f));
                        woVar2.setBounds(0, 0, this.z, this.A);
                        woVar2.draw(canvas);
                        woVar2.C = (int) (255.0f * f4);
                        canvas.restore();
                    } else if (lx2Var != null && e()) {
                        canvas.save();
                        if (this.t || h()) {
                            f11 = this.t ? 9 : 8;
                        } else {
                            f11 = 10.0f;
                        }
                        canvas.translate(pm.M(f11) + f + pm.M(f9) + pm.M(enVar == null ? f8 : 5.0f) + f10 + (!z5 ? -pm.M(1.0f) : 0), f2);
                        lx2Var.a(canvas);
                        canvas.restore();
                    }
                    if (!this.R && this.S != null) {
                        canvas.save();
                        canvas.translate(f + pm.M(10.0f) + pm.M(f9) + pm.M(f8), f2);
                        be0Var = this.S;
                        be0Var.u = f4;
                        if (be0Var.w && be0Var.e != f3) {
                            be0Var.e = f3;
                            if (f3 == 1.0f) {
                                be0Var.k();
                                be0Var.w = false;
                            }
                        }
                        this.S.g(canvas);
                        canvas.restore();
                    }
                    if (z3) {
                        canvas.restore();
                        return;
                    }
                    return;
                }
            }
            f9 = 20.0f;
            if (z) {
                canvas.drawRoundRect(rectF, f15, f15, U1.c);
            }
            if (z6) {
            }
            if (this.Y != null) {
            }
            g(canvas, rectF, f15, paint);
            if (this.R) {
                if (z6) {
                }
                canvas.drawCircle(rectF.right - pm.M(8.4f), rectF.centerY(), pm.M(2.66f), paint2);
            }
            if (z6) {
            }
            imageReceiver2 = imageReceiver;
            if (imageReceiver2 != null) {
            }
            if (woVar != null) {
            }
            f10 = 0.0f;
            if (f5 <= 0.0f) {
            }
            if (lx2Var != null) {
                canvas.save();
                if (this.t) {
                }
                f11 = this.t ? 9 : 8;
                canvas.translate(pm.M(f11) + f + pm.M(f9) + pm.M(enVar == null ? f8 : 5.0f) + f10 + (!z5 ? -pm.M(1.0f) : 0), f2);
                lx2Var.a(canvas);
                canvas.restore();
            }
            if (!this.R) {
                canvas.save();
                canvas.translate(f + pm.M(10.0f) + pm.M(f9) + pm.M(f8), f2);
                be0Var = this.S;
                be0Var.u = f4;
                if (be0Var.w) {
                    be0Var.e = f3;
                    if (f3 == 1.0f) {
                    }
                }
                this.S.g(canvas);
                canvas.restore();
            }
            if (z3) {
            }
        }
        f7 = 8.0f;
        RectF rectF2 = pm.P;
        float f142 = i;
        rectF2.set(f, f2, f + f142, this.A + f2);
        if (a == 1.0f) {
        }
        float f152 = this.A / 2.0f;
        d8a l2 = l();
        if (j() > f6) {
        }
        f8 = 2.0f;
        f9 = 20.0f;
        if (z) {
        }
        if (z6) {
        }
        if (this.Y != null) {
        }
        g(canvas, rectF2, f152, paint);
        if (this.R) {
        }
        if (z6) {
        }
        imageReceiver2 = imageReceiver;
        if (imageReceiver2 != null) {
        }
        if (woVar != null) {
        }
        f10 = 0.0f;
        if (f5 <= 0.0f) {
        }
        if (lx2Var != null) {
        }
        if (!this.R) {
        }
        if (z3) {
        }
    }

    public boolean e() {
        int i = this.v;
        return ((i == 0 || (this.R && !this.t && i == 1)) && this.E.k == 1.0f) ? false : true;
    }

    public final boolean f(Canvas canvas, float f, float f2) {
        zxa zxaVar = this.Y;
        if (zxaVar == null) {
            return false;
        }
        RectF rectF = zxaVar.c;
        if (!a3i.e(8200) || !a3i.e(131072)) {
            return false;
        }
        RectF rectF2 = pm.P;
        rectF2.set(f, f2, this.z + f, this.A + f2);
        float f3 = this.A / 2.0f;
        rectF.set(rectF2);
        rectF.inset(-pm.M(4.0f), -pm.M(4.0f));
        zxaVar.g(rectF);
        boolean d = zxaVar.d();
        zxaVar.a(canvas, im2.f(j(), im2.p(this.I, jq7.d4), im2.f(0.4f, this.L, im2.p(this.I, jq7.d4))));
        if (this.P) {
            this.c0.rewind();
            this.c0.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.c0);
            zxaVar.a(canvas, this.J);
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
            b69.h(rectF2, this.b0, this.c0);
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

    public d8a l() {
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
            Collections.sort(arrayList, b69.a0);
            if (this.S == null) {
                be0 be0Var = new be0(this.V, false);
                this.S = be0Var;
                be0Var.v = (short) 250;
                q33 q33Var = oa2.V;
                be0Var.s = pm.M(20.0f);
                this.S.p = pm.M(100.0f);
                be0 be0Var2 = this.S;
                be0Var2.o = this.A;
                be0Var2.h(pm.M(22.0f));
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
        en enVar = this.C;
        if (enVar == null || (imageReceiver = enVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            n39 x = imageReceiver.x();
            if (x != null) {
                x.D(true);
                return;
            }
            tn l = imageReceiver.l();
            if (l != null) {
                l.start();
            }
        }
    }

    public final void r() {
        ImageReceiver imageReceiver;
        en enVar = this.C;
        if (enVar == null || (imageReceiver = enVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            n39 x = imageReceiver.x();
            if (x != null) {
                x.stop();
                return;
            }
            tn l = imageReceiver.l();
            if (l != null) {
                l.stop();
            }
        }
    }

    public void s(float f) {
        this.M = im2.f(f, this.h, im2.f(j(), this.J, this.L));
        int f2 = im2.f(f, this.f, im2.f(j(), this.I, this.K));
        this.N = f2;
        this.O = im2.f(f, this.g, pm.B(f2) > 0.8f ? 0 : 1526726655);
    }

    public void o() {
    }
}
