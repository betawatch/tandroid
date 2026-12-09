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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class zc9 {
    public int A;
    public final ImageReceiver B;
    public final qm C;
    public int D;
    public final k03 E;
    public final ho F;
    public final ho G;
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
    public qd0 S;
    public ArrayList T;
    public final int U;
    public final View V;
    public final iwb W;
    public final e61 X;
    public final j8b Y;
    public final ia9 Z;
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
    public final bd9 r;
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

    public zc9(zc9 zc9Var, int i, View view, TLRPC.ReactionCount reactionCount, boolean z, iwb iwbVar) {
        j8b j8bVar;
        ia9 ia9Var;
        jo joVar = new jo(this, (byte) 8);
        this.U = i;
        this.V = view;
        this.X = new e61(view);
        this.W = iwbVar;
        this.R = z;
        if (zc9Var != null) {
            this.E = zc9Var.E;
        }
        if (this.B == null) {
            this.B = new ImageReceiver(null);
        }
        if (this.E == null) {
            this.E = new k03(view, false, null);
        }
        if (this.F == null) {
            ho hoVar = new ho(true, true, true);
            this.F = hoVar;
            hoVar.L = true;
            hoVar.n(0.4f, 320L, t63.h);
            hoVar.w(bm.M(13.0f));
            hoVar.setCallback(joVar);
            hoVar.x(bm.o());
            hoVar.N = bm.q.x;
        }
        if (this.G == null) {
            ho hoVar2 = new ho(false, false, false, true, false);
            this.G = hoVar2;
            hoVar2.w(bm.M(12.0f));
            hoVar2.setCallback(joVar);
            hoVar2.x(bm.o());
            hoVar2.N = bm.q.x;
            hoVar2.B = 0.35f;
        }
        this.a = reactionCount;
        TLRPC.Reaction reaction = reactionCount.reaction;
        this.q = reaction;
        bd9 d = bd9.d(reaction);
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
                ul4.j("unsupported");
                throw null;
            }
            this.n = Long.toString(((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
        }
        this.B.p0(view);
        this.P = reactionCount.chosen;
        k03 k03Var = this.E;
        k03Var.F = false;
        k03Var.a = true;
        if (reaction != null) {
            if (d.a) {
                this.l = true;
                if (be6.e(8200)) {
                    if (zc9Var == null || (ia9Var = zc9Var.Z) == null) {
                        ia9Var = new ia9(R.raw.star_reaction_click, bm.M(40.0f), bm.M(40.0f));
                        this.Z = ia9Var;
                    } else {
                        this.Z = ia9Var;
                    }
                    this.B.g0(ia9Var);
                } else {
                    this.B.g0(a.b.getResources().getDrawable(R.drawable.star_reaction).mutate());
                }
                if (zc9Var == null || (j8bVar = zc9Var.Y) == null) {
                    j8bVar = new j8b(1, bna.o() == 2 ? 18 : 8);
                }
                this.Y = j8bVar;
            } else if (d.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) dy6.d0(i).r.get(d.f);
                if (tL_availableReaction != null) {
                    this.B.d0(ws5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", vr3.f(tL_availableReaction.static_icon, nwb.a7, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            } else if (d.g != 0) {
                this.C = new qm(i(), i, d.g);
            }
        }
        this.E.d(bm.M(26.0f), bm.M(100.0f));
        this.E.e = cd9.V;
        if (z) {
            this.u = xi7.s1(i).J1(reaction);
            this.t = !TextUtils.isEmpty(r1);
        }
        boolean z2 = this.t;
        ho hoVar3 = this.F;
        if (z2) {
            hoVar3.t(dy3.m(this.u, hoVar3.a.getFontMetricsInt(), false, null, 0), !kh6.a0, true);
            boolean z3 = this instanceof k4a;
            k03 k03Var2 = this.E;
            if (z3) {
                k03Var2.c(this.v, false);
            } else {
                k03Var2.c(0, false);
            }
        } else {
            if (hoVar3 != null) {
                hoVar3.t("", false, true);
            }
            this.E.c(this.v, false);
        }
        k03 k03Var3 = this.E;
        k03Var3.H = (byte) 2;
        k03Var3.z = 3;
    }

    public final void a() {
        this.d0 = true;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.I();
        }
        qd0 qd0Var = this.S;
        if (qd0Var != null) {
            qd0Var.e();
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
        qd0 qd0Var = this.S;
        if (qd0Var != null) {
            qd0Var.f();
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

    /* JADX WARN: Removed duplicated region for block: B:197:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:203:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0398  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, boolean z, boolean z2, float f5) {
        k03 k03Var;
        float f6;
        ImageReceiver imageReceiver;
        ho hoVar;
        iwb iwbVar;
        View view;
        float f7;
        float f8;
        float f9;
        RectF rectF;
        float f10;
        boolean z3;
        float f11;
        boolean z4;
        float f12;
        float f13;
        ImageReceiver imageReceiver2;
        float f14;
        float f15;
        qd0 qd0Var;
        float f16;
        float f17;
        int M;
        int M2;
        ImageReceiver imageReceiver3;
        ys5 ys5Var;
        float f18;
        ys5 ys5Var2;
        boolean z5;
        Paint paint;
        View view2;
        n97 N1;
        int w0;
        k03 k03Var2 = this.E;
        View view3 = this.V;
        boolean z6 = this.l;
        Rect rect = this.s;
        ho hoVar2 = this.F;
        ho hoVar3 = this.G;
        iwb iwbVar2 = this.W;
        qm qmVar = this.C;
        ImageReceiver imageReceiver4 = qmVar != null ? qmVar.k : this.B;
        if (this.o) {
            if (z6) {
                this.I = -1529086;
                this.J = -1;
                this.L = -1;
                this.K = -1529086;
            } else {
                this.I = nwb.w0(l() ? nwb.Jc : nwb.rk, iwbVar2);
                this.J = nwb.w0(l() ? nwb.vk : nwb.uk, iwbVar2);
                if (view3 instanceof pm1) {
                    this.L = nwb.w0(nwb.xk, iwbVar2);
                    this.K = nwb.w0(nwb.wk, iwbVar2);
                } else {
                    this.L = nwb.w0(l() ? nwb.Jc : nwb.rk, iwbVar2);
                    this.K = nwb.w0(l() ? nwb.rb : nwb.ra, iwbVar2);
                }
            }
        } else if (z6) {
            this.J = -1529086;
            this.I = 1088989954;
            this.L = -1;
            this.K = 0;
        } else {
            this.J = nwb.w0(l() ? nwb.sk : nwb.tk, iwbVar2);
            int w02 = nwb.w0(l() ? nwb.Jc : nwb.rk, iwbVar2);
            this.I = w02;
            this.I = vo2.o(w02, (int) (Color.alpha(w02) * 0.156f));
            this.L = nwb.w0(nwb.Zc, iwbVar2);
            this.K = 0;
        }
        if (!z6 && (view3 instanceof vd2) && ((vd2) view3).u2()) {
            if (this.o) {
                this.I = nwb.w0(nwb.jb, iwbVar2);
                w0 = nwb.w0(nwb.kb, iwbVar2);
                this.J = w0;
            } else {
                this.I = vo2.k(nwb.w0(nwb.hb, iwbVar2), l() ? vo2.k(nwb.w0(nwb.La, iwbVar2), nwb.w0(nwb.ua, iwbVar2)) : nwb.w0(nwb.ua, iwbVar2));
                w0 = nwb.w0(nwb.ib, iwbVar2);
                this.J = w0;
            }
            this.L = w0;
            this.K = this.I;
        }
        if (this.p) {
            this.I = 0;
            this.K = 0;
        }
        r(f3);
        TextPaint textPaint = cd9.V;
        textPaint.setColor(this.M);
        if (hoVar2 != null) {
            hoVar2.u(this.M);
        }
        Paint paint2 = cd9.S;
        paint2.setColor(this.N);
        boolean z7 = this.R && h() && Color.alpha(this.O) == 0;
        if (f4 != 1.0f) {
            textPaint.setAlpha((int) (textPaint.getAlpha() * f4));
            paint2.setAlpha((int) (paint2.getAlpha() * f4));
        }
        if (imageReceiver4 != null) {
            imageReceiver4.setAlpha(f4);
        }
        if (f5 <= 0.0f || this.H == z2) {
            k03Var = k03Var2;
            f6 = 0.0f;
            imageReceiver = imageReceiver4;
            hoVar = hoVar3;
            iwbVar = iwbVar2;
            view = view3;
        } else {
            if (z2) {
                f6 = 0.0f;
                hoVar = hoVar3;
                k03Var = k03Var2;
                iwbVar = iwbVar2;
                imageReceiver = imageReceiver4;
                hoVar.m(0.6f, 650L, 1.6f, t63.k);
                hoVar.t(bm.p0(this.v, 0), false, true);
                view = view3;
                hoVar.t(kh6.E(this.v, ','), true, true);
            } else {
                k03Var = k03Var2;
                f6 = 0.0f;
                imageReceiver = imageReceiver4;
                hoVar = hoVar3;
                iwbVar = iwbVar2;
                view = view3;
                hoVar.m(0.6f, 320L, 1.6f, t63.h);
                hoVar.t(bm.p0(this.v, 0), true, true);
            }
            this.H = z2;
        }
        float a = this.X.a(0.1f);
        int i = this.z;
        if (f5 <= 0.0f || this.R || hoVar == null || this.S != null) {
            f7 = 1.0f;
            f8 = 8.0f;
            if (f3 != 1.0f) {
                f9 = 4.0f;
                if (this.b == 3) {
                    i = (int) bh4.A(1.0f, f3, this.e, i * f3);
                }
                rectF = bm.P;
                float f19 = i;
                f10 = f7;
                rectF.set(f, f2, f + f19, this.A + f2);
                if (a == f10) {
                    canvas.save();
                    canvas.scale(a, a, (f19 / 2.0f) + f, (this.A / 2.0f) + f2);
                    z3 = true;
                } else {
                    z3 = false;
                }
                f11 = this.A / 2.0f;
                if (j() > f6 || this.p) {
                    z4 = z3;
                    f12 = 2.0f;
                    f13 = 20.0f;
                } else {
                    f12 = 2.0f;
                    iwb iwbVar3 = iwbVar;
                    Paint V0 = nwb.V0("paintChatActionBackground", iwbVar3);
                    f13 = 20.0f;
                    Paint V02 = nwb.V0("paintChatActionBackgroundDarken", iwbVar3);
                    z4 = z3;
                    int alpha = V0.getAlpha();
                    int alpha2 = V02.getAlpha();
                    V0.setAlpha((int) (alpha * f4 * j()));
                    V02.setAlpha((int) (alpha2 * f4 * j()));
                    g(canvas, rectF, f11, V0);
                    if (iwbVar3 == null ? nwb.d1() : iwbVar3.h()) {
                        g(canvas, rectF, f11, V02);
                    }
                    V0.setAlpha(alpha);
                    V02.setAlpha(alpha2);
                }
                if (z && j() < f10) {
                    view2 = view;
                    if ((view2 instanceof vd2) && (N1 = ((vd2) view2).N1(false)) != null && !this.R) {
                        canvas.drawRoundRect(rectF, f11, f11, N1.c);
                    }
                }
                if (z7) {
                    rectF.right += bm.M(f9);
                    canvas.saveLayerAlpha(rectF, dv7.d4, 31);
                    rectF.right -= bm.M(f9);
                }
                if (this.Y != null) {
                    be6.e(8200);
                }
                g(canvas, rectF, f11, paint2);
                if (this.R && h()) {
                    if (z7) {
                        paint = cd9.T;
                        paint.setColor(this.O);
                        paint.setAlpha((int) (paint.getAlpha() * f4));
                    } else {
                        paint = cd9.U;
                    }
                    canvas.drawCircle(rectF.right - bm.M(8.4f), rectF.centerY(), bm.M(2.66f), paint);
                }
                if (z7) {
                    canvas.restore();
                }
                imageReceiver2 = imageReceiver;
                if (imageReceiver2 != null) {
                    if (z6) {
                        M = bm.M(22.0f);
                        M2 = bm.M(f9);
                    } else if (qmVar != null) {
                        M = bm.M(24.0f);
                        M2 = bm.M(6.0f);
                        imageReceiver2.q0(bm.M(6.0f));
                    } else {
                        M = bm.M(f13);
                        M2 = bm.M(f8);
                        imageReceiver2.q0(0);
                    }
                    int i2 = (int) ((this.A - M) / f12);
                    if (this.R) {
                        M2 -= bm.M(f12);
                    }
                    int i3 = ((int) f) + M2;
                    int i4 = ((int) f2) + i2;
                    rect.set(i3, i4, i3 + M, M + i4);
                    qm qmVar2 = this.C;
                    if (qmVar2 == null || (imageReceiver3 = qmVar2.k) == null) {
                        imageReceiver3 = this.B;
                    }
                    if (imageReceiver3 != null && rect != null) {
                        imageReceiver3.j0(rect);
                    }
                    qm qmVar3 = this.C;
                    if (qmVar3 != null && this.D != this.M) {
                        int i5 = this.M;
                        this.D = i5;
                        qmVar3.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
                    }
                    if (!this.k) {
                        ys5Var = null;
                        f18 = f6;
                    } else if (this.l || this.i > 1 || !m() || !this.P) {
                        ImageReceiver k = k();
                        if (k != null) {
                            boolean z8 = k.y() == null || !k.y().q();
                            if (f4 != f10) {
                                k.setAlpha(f4);
                                if (f4 <= f6) {
                                    k.K();
                                    n();
                                }
                            } else if (k.y() != null && !k.y().l0) {
                                float alpha3 = k.getAlpha() - 0.08f;
                                if (alpha3 <= f6) {
                                    k.K();
                                    n();
                                } else {
                                    k.setAlpha(alpha3);
                                }
                                this.V.invalidate();
                                z5 = true;
                                float f20 = imageReceiver3.L0 - (imageReceiver3.N0 / f12);
                                float f21 = imageReceiver3.M0 - (imageReceiver3.O0 / f12);
                                float floor = (int) Math.floor(f20);
                                float floor2 = (int) Math.floor(f21);
                                k.i0(floor, floor2, imageReceiver3.N0 * f12, imageReceiver3.O0 * f12);
                                canvas.save();
                                canvas.translate(f20 - floor, f21 - floor2);
                                ys5Var2 = null;
                                k.h(canvas, null);
                                canvas.restore();
                            }
                            z5 = z8;
                            float f202 = imageReceiver3.L0 - (imageReceiver3.N0 / f12);
                            float f212 = imageReceiver3.M0 - (imageReceiver3.O0 / f12);
                            float floor3 = (int) Math.floor(f202);
                            float floor22 = (int) Math.floor(f212);
                            k.i0(floor3, floor22, imageReceiver3.N0 * f12, imageReceiver3.O0 * f12);
                            canvas.save();
                            canvas.translate(f202 - floor3, f212 - floor22);
                            ys5Var2 = null;
                            k.h(canvas, null);
                            canvas.restore();
                        } else {
                            ys5Var2 = null;
                            z5 = true;
                        }
                        if (z5) {
                            imageReceiver3.h(canvas, ys5Var2);
                        }
                        this.m = true;
                    } else {
                        f18 = f6;
                        ys5Var = null;
                    }
                    imageReceiver3.setAlpha(f18);
                    imageReceiver3.h(canvas, ys5Var);
                    this.m = false;
                }
                if (hoVar2 != null || hoVar2.i() <= 0.0f) {
                    f14 = 0.0f;
                } else {
                    canvas.save();
                    if (!this.t || h()) {
                        f17 = this.t ? 9 : 8;
                    } else {
                        f17 = 10.0f;
                    }
                    canvas.translate(bm.M(f17) + f + bm.M(f13) + bm.M(f12), f2);
                    hoVar2.setBounds(0, 0, this.z, this.A);
                    hoVar2.draw(canvas);
                    hoVar2.C = (int) (f4 * 255.0f);
                    canvas.restore();
                    f14 = hoVar2.c() + (hoVar2.i() * bm.M(f9));
                }
                if (f5 <= 0.0f && !this.R && hoVar != null && this.S == null) {
                    float max = Math.max(0.0f, (bm.M(12.0f) - hoVar.c()) / f12);
                    canvas.save();
                    if (!this.t || h()) {
                        f16 = this.t ? 9 : 8;
                    } else {
                        f16 = 10.0f;
                    }
                    canvas.translate(bm.M(f16) + f + bm.M(f13) + bm.M(qmVar == null ? f12 : 5.0f) + max, f2 - bm.M(f10));
                    hoVar.setBounds(0, 0, this.z, this.A);
                    hoVar.draw(canvas);
                    hoVar.C = (int) (255.0f * f4);
                    canvas.restore();
                } else if (k03Var != null && e()) {
                    canvas.save();
                    if (this.t || h()) {
                        f15 = this.t ? 9 : 8;
                    } else {
                        f15 = 10.0f;
                    }
                    canvas.translate(bm.M(f15) + f + bm.M(f13) + bm.M(qmVar == null ? f12 : 5.0f) + f14 + (!z6 ? -bm.M(f10) : 0), f2);
                    k03Var.a(canvas);
                    canvas.restore();
                }
                if (!this.R && this.S != null) {
                    canvas.save();
                    canvas.translate(f + bm.M(10.0f) + bm.M(f13) + bm.M(f12), f2);
                    qd0Var = this.S;
                    qd0Var.u = f4;
                    if (qd0Var.w && qd0Var.e != f3) {
                        qd0Var.e = f3;
                        if (f3 == f10) {
                            qd0Var.k();
                            qd0Var.w = false;
                        }
                    }
                    this.S.g(canvas);
                    canvas.restore();
                }
                if (z4) {
                    return;
                }
                canvas.restore();
                return;
            }
        } else {
            i = (int) (hoVar.c() + bm.M(qmVar != null ? 6.0f : 4.0f) + bm.M(20.0f) + bm.M(8.0f) + bm.M(8.0f));
            hoVar.u(this.M);
            f8 = 8.0f;
            f7 = 1.0f;
        }
        f9 = 4.0f;
        rectF = bm.P;
        float f192 = i;
        f10 = f7;
        rectF.set(f, f2, f + f192, this.A + f2);
        if (a == f10) {
        }
        f11 = this.A / 2.0f;
        if (j() > f6) {
        }
        z4 = z3;
        f12 = 2.0f;
        f13 = 20.0f;
        if (z) {
            view2 = view;
            if (view2 instanceof vd2) {
                canvas.drawRoundRect(rectF, f11, f11, N1.c);
            }
        }
        if (z7) {
        }
        if (this.Y != null) {
        }
        g(canvas, rectF, f11, paint2);
        if (this.R) {
            if (z7) {
            }
            canvas.drawCircle(rectF.right - bm.M(8.4f), rectF.centerY(), bm.M(2.66f), paint);
        }
        if (z7) {
        }
        imageReceiver2 = imageReceiver;
        if (imageReceiver2 != null) {
        }
        if (hoVar2 != null) {
        }
        f14 = 0.0f;
        if (f5 <= 0.0f) {
        }
        if (k03Var != null) {
            canvas.save();
            if (this.t) {
            }
            f15 = this.t ? 9 : 8;
            canvas.translate(bm.M(f15) + f + bm.M(f13) + bm.M(qmVar == null ? f12 : 5.0f) + f14 + (!z6 ? -bm.M(f10) : 0), f2);
            k03Var.a(canvas);
            canvas.restore();
        }
        if (!this.R) {
            canvas.save();
            canvas.translate(f + bm.M(10.0f) + bm.M(f13) + bm.M(f12), f2);
            qd0Var = this.S;
            qd0Var.u = f4;
            if (qd0Var.w) {
                qd0Var.e = f3;
                if (f3 == f10) {
                }
            }
            this.S.g(canvas);
            canvas.restore();
        }
        if (z4) {
        }
    }

    public boolean e() {
        int i = this.v;
        return ((i == 0 || (this.R && !this.t && i == 1)) && this.E.l == 1.0f) ? false : true;
    }

    public final boolean f(Canvas canvas, float f, float f2) {
        j8b j8bVar = this.Y;
        if (j8bVar == null) {
            return false;
        }
        RectF rectF = j8bVar.c;
        if (!be6.e(8200) || !be6.e(131072)) {
            return false;
        }
        RectF rectF2 = bm.P;
        rectF2.set(f, f2, this.z + f, this.A + f2);
        float f3 = this.A / 2.0f;
        rectF.set(rectF2);
        rectF.inset(-bm.M(4.0f), -bm.M(4.0f));
        j8bVar.g(rectF);
        boolean d = j8bVar.d();
        j8bVar.a(canvas, vo2.f(j(), vo2.o(this.I, dv7.d4), vo2.f(0.4f, this.L, vo2.o(this.I, dv7.d4))));
        if (this.P) {
            this.c0.rewind();
            this.c0.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.c0);
            j8bVar.a(canvas, this.J);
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
            cd9.h(rectF2, this.b0, this.c0);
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

    public boolean l() {
        return false;
    }

    public boolean m() {
        return false;
    }

    public final void o(ArrayList arrayList) {
        this.T = arrayList;
        if (arrayList != null) {
            Collections.sort(arrayList, cd9.Z);
            if (this.S == null) {
                qd0 qd0Var = new qd0(this.V, false);
                this.S = qd0Var;
                qd0Var.v = (short) 250;
                t63 t63Var = zc2.V;
                qd0Var.s = bm.M(20.0f);
                this.S.p = bm.M(100.0f);
                qd0 qd0Var2 = this.S;
                qd0Var2.o = this.A;
                qd0Var2.h(bm.M(22.0f));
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

    public final void p() {
        ImageReceiver imageReceiver;
        qm qmVar = this.C;
        if (qmVar == null || (imageReceiver = qmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            ia9 y = imageReceiver.y();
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

    public final void q() {
        ImageReceiver imageReceiver;
        qm qmVar = this.C;
        if (qmVar == null || (imageReceiver = qmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            ia9 y = imageReceiver.y();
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

    public void r(float f) {
        this.M = vo2.f(f, this.h, vo2.f(j(), this.J, this.L));
        int f2 = vo2.f(f, this.f, vo2.f(j(), this.I, this.K));
        this.N = f2;
        this.O = vo2.f(f, this.g, bm.B(f2) > 0.8f ? 0 : 1526726655);
    }

    public void n() {
    }
}
