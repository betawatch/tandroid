// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wb9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final tm E;
    public final tm F;
    public final tm G;
    public final tm H;
    public final tm I;
    public final un J;
    public final un K;
    public final un L;
    public final un M;
    public final un N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public ave T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public vb9[] a0;
    public float b0;
    public boolean c0;
    public ec6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public cn t;
    public cn u;
    public long v;
    public long w;
    public int x;
    public int y;
    public int z;
    public final RectF a = new RectF();
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(3);
    public final Matrix d = new Matrix();
    public final float[] e = new float[8];
    private final Path f = new Path();
    public final Paint g = new Paint();
    public int q = 0;
    public float r = 1.0f;

    public wb9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new ie(this, (byte) 15));
        }
        q33 q33Var = q33.h;
        this.E = new tm(view, 400L, q33Var, 0);
        this.F = new tm(view, 400L, q33Var, 0);
        this.G = new tm(view, 400L, q33Var, 0);
        this.H = new tm(view, 400L, q33Var, 0);
        this.I = new tm(view, 400L, q33Var, 0);
        this.J = new un(view, 0L, 400L, q33Var);
        this.K = new un(view, 0L, 400L, q33Var);
        this.L = new un(view, 0L, 440L, q33Var);
        this.M = new un(view, 0L, 320L, q33Var);
        this.N = new un(view, 0L, 320L, q33Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int a(n57 n57Var, w8d w8dVar, jlb jlbVar, ave aveVar, int i) {
        tm tmVar;
        a9c a9cVar;
        agc agcVar;
        cec cecVar;
        n57 n57Var2;
        a9c a9cVar2;
        int F;
        cec cecVar2;
        ylc ylcVar;
        int f;
        amc amcVar;
        a9c a9cVar3;
        amc amcVar2;
        cec cecVar3;
        int u0;
        a9c a9cVar4;
        int i2;
        dmc dmcVar;
        w8d w8dVar2 = w8dVar;
        this.R = false;
        boolean a = aveVar != null ? aveVar.a() : eve.I.o();
        if (n57Var != null && !n57Var.c4() && i != 2 && (dmcVar = n57Var.g1) != null) {
            return l(n57Var, dmcVar, aveVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        this.s = n57Var != null && n57Var.E4();
        tm tmVar2 = this.I;
        if (n57Var == null) {
            this.R = true;
            this.S = i;
            this.T = aveVar;
            this.U = fwe.b;
            this.j = false;
            this.i = false;
            int u02 = eve.u0(eve.Fd, aveVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            this.x = eve.q1(a ? 0.12f : 0.1f, u02);
            this.C = h();
            int u03 = eve.u0(eve.Hd, aveVar);
            this.y = u03;
            return tmVar2.a(u03, false);
        }
        int i3 = n57Var.K1;
        dmc dmcVar2 = null;
        dmcVar2 = null;
        dmcVar2 = null;
        dmcVar2 = null;
        dmcVar2 = null;
        dmcVar2 = null;
        dmcVar2 = null;
        dmcVar2 = null;
        if (i != 4 || (a9cVar4 = n57Var.k) == null || n57.s1(a9cVar4) == null || !(n57.s1(n57Var.k) instanceof gec)) {
            tmVar = tmVar2;
            if (i != 0 && (n57Var.e1 >= 0 || (n57Var.k != null && (((n57Var.D3() || pth.B(n57.E0(n57Var.k))) && w8dVar2 != null) || ((n57Var.B3() && jlbVar != null) || (((a9cVar3 = n57Var.k) != null && (cecVar3 = a9cVar3.fwd_from) != null && cecVar3.from_id != null) || (n57Var.E4() && (amcVar2 = n57Var.Z0) != null && amcVar2.color != -1))))))) {
                int i4 = n57Var.e1;
                if (i4 < 0) {
                    if (!n57Var.E4() || (amcVar = n57Var.Z0) == null || (f = amcVar.color) == -1) {
                        a9c a9cVar5 = n57Var.k;
                        if (a9cVar5 != null && (cecVar2 = a9cVar5.fwd_from) != null && (ylcVar = cecVar2.from_id) != null) {
                            long n = pth.n(ylcVar);
                            if (n < 0) {
                                jlb O0 = rd7.w1(i3).O0(Long.valueOf(-n));
                                if (!n57Var.c4() && i != 2 && O0 != null) {
                                    amc amcVar3 = O0.color;
                                    if (amcVar3 instanceof dmc) {
                                        return l(n57Var, (dmc) amcVar3, aveVar);
                                    }
                                }
                                f = O0 != null ? lc2.F(O0) : 5;
                                if (i == 3) {
                                    this.v = lc2.G(O0);
                                }
                            } else {
                                w8d b2 = rd7.w1(i3).b2(Long.valueOf(n));
                                if (!n57Var.c4() && i != 2 && b2 != null) {
                                    amc amcVar4 = b2.color;
                                    if (amcVar4 instanceof dmc) {
                                        return l(n57Var, (dmc) amcVar4, aveVar);
                                    }
                                }
                                f = b2 != null ? hif.f(b2) : 5;
                                if (i == 3) {
                                    this.v = hif.g(b2);
                                }
                            }
                        } else if (pth.B(n57.E0(a9cVar5)) && w8dVar2 != null) {
                            w8d f2 = n57Var.c4() ? yhf.h(i3).f() : w8dVar2;
                            if (f2 != null) {
                                w8dVar2 = f2;
                            }
                            if (!n57Var.c4() && i != 2) {
                                amc amcVar5 = w8dVar2.color;
                                if (amcVar5 instanceof dmc) {
                                    return l(n57Var, (dmc) amcVar5, aveVar);
                                }
                            }
                            i4 = hif.f(w8dVar2);
                            if (i == 3) {
                                this.v = hif.g(w8dVar2);
                            }
                        } else if (n57Var.D3() && w8dVar2 != null) {
                            if (!n57Var.c4() && i != 2) {
                                amc amcVar6 = w8dVar2.color;
                                if (amcVar6 instanceof dmc) {
                                    return l(n57Var, (dmc) amcVar6, aveVar);
                                }
                            }
                            i4 = hif.f(w8dVar2);
                            if (i == 3) {
                                this.v = hif.g(w8dVar2);
                            }
                        } else if (!n57Var.B3() || jlbVar == null) {
                            i4 = 0;
                        } else {
                            if (!n57Var.c4() && i != 2) {
                                amc amcVar7 = jlbVar.color;
                                if (amcVar7 instanceof dmc) {
                                    return l(n57Var, (dmc) amcVar7, aveVar);
                                }
                            }
                            if (jlbVar.signature_profiles) {
                                long d1 = n57Var.d1();
                                if (d1 >= 0) {
                                    w8d b22 = rd7.w1(i3).b2(Long.valueOf(d1));
                                    F = hif.f(b22);
                                    if (i == 3) {
                                        this.v = hif.g(b22);
                                    }
                                } else {
                                    jlb O02 = rd7.w1(i3).O0(Long.valueOf(-d1));
                                    F = lc2.F(O02);
                                    if (i == 3) {
                                        this.v = lc2.G(O02);
                                    }
                                }
                                i4 = F;
                            } else {
                                i4 = lc2.F(jlbVar);
                                if (i == 3) {
                                    this.v = lc2.G(jlbVar);
                                }
                            }
                        }
                    } else if (i == 3) {
                        this.v = amcVar.background_emoji_id;
                    }
                    i4 = f;
                }
                m(n57Var, i4, aveVar);
                this.x = eve.q1(0.1f, this.z);
                this.y = this.z;
            } else if (i != 0 || (n57Var.e1 < 0 && ((a9cVar = n57Var.k) == null || n57Var.C == null || (agcVar = a9cVar.reply_to) == null || (!((cecVar = agcVar.reply_from) == null || TextUtils.isEmpty(cecVar.from_name)) || (a9cVar2 = (n57Var2 = n57Var.C).k) == null || a9cVar2.from_id == null || !(n57Var2.D3() || pth.B(n57.E0(n57Var.k)) || n57Var.C.B3()))))) {
                this.i = false;
                this.j = false;
                int u04 = eve.u0(eve.Fd, aveVar);
                this.B = u04;
                this.A = u04;
                this.z = u04;
                this.x = eve.q1(0.1f, u04);
                this.y = eve.u0(eve.Hd, aveVar);
            } else {
                int i5 = n57Var.e1;
                if (i5 < 0) {
                    boolean B = pth.B(n57.E0(n57Var.C.k));
                    n57 n57Var3 = n57Var.C;
                    if (B) {
                        if (n57Var3.c4()) {
                            w8dVar2 = yhf.h(n57Var.C.K1).f();
                        }
                        if (w8dVar2 != null) {
                            i5 = hif.f(w8dVar2);
                            this.v = hif.g(w8dVar2);
                        }
                        i5 = 0;
                    } else if (n57Var3.D3()) {
                        w8d b23 = rd7.w1(i3).b2(Long.valueOf(n57Var.C.k.from_id.user_id));
                        if (!n57Var.c4() && i != 2 && b23 != null) {
                            amc amcVar8 = b23.color;
                            if (amcVar8 instanceof dmc) {
                                return l(n57Var, (dmc) amcVar8, aveVar);
                            }
                        }
                        if (b23 != null) {
                            amc amcVar9 = b23.color;
                            if (amcVar9 instanceof dmc) {
                                dmcVar2 = (dmc) amcVar9;
                            }
                        }
                        if (b23 != null) {
                            i5 = hif.f(b23);
                            this.v = hif.g(b23);
                        }
                        i5 = 0;
                    } else {
                        if (n57Var.C.B3()) {
                            jlb O03 = rd7.w1(i3).O0(Long.valueOf(n57Var.C.k.from_id.channel_id));
                            if (!n57Var.c4() && i != 2 && O03 != null) {
                                amc amcVar10 = O03.color;
                                if (amcVar10 instanceof dmc) {
                                    return l(n57Var, (dmc) amcVar10, aveVar);
                                }
                            }
                            if (O03 != null) {
                                amc amcVar11 = O03.color;
                                if (amcVar11 instanceof dmc) {
                                    dmcVar2 = (dmc) amcVar11;
                                }
                            }
                            if (O03 != null) {
                                i5 = lc2.F(O03);
                                this.v = lc2.G(O03);
                            }
                        }
                        i5 = 0;
                    }
                }
                dmc dmcVar3 = dmcVar2;
                m(n57Var.C, i5, aveVar);
                if (dmcVar3 != null) {
                    ArrayList<Integer> arrayList = (!a || (dmcVar3.flags & 2) == 0) ? dmcVar3.colors : dmcVar3.dark_colors;
                    this.i = arrayList != null && arrayList.size() >= 2;
                    this.j = arrayList != null && arrayList.size() >= 3;
                    this.v = dmcVar3.background_emoji_id;
                    this.w = dmcVar3.gift_emoji_id;
                }
                this.x = eve.q1(0.1f, this.z);
                this.y = this.z;
            }
        } else {
            long j = n57.s1(n57Var.k).user_id;
            w8d b24 = j != 0 ? rd7.w1(i3).b2(Long.valueOf(j)) : null;
            if (!n57Var.c4() && i != 2 && b24 != null) {
                amc amcVar12 = b24.color;
                if (amcVar12 instanceof dmc) {
                    return l(n57Var, (dmc) amcVar12, aveVar);
                }
            }
            if (b24 != null) {
                i2 = hif.f(b24);
                tmVar = tmVar2;
                this.v = hif.g(b24);
            } else {
                tmVar = tmVar2;
                i2 = 0;
            }
            m(n57Var, i2, aveVar);
            this.x = eve.q1(0.1f, this.z);
            this.y = this.z;
        }
        if (n57Var.f6()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = eve.u0(eve.Id, aveVar);
        } else if (n57Var.c4() || i == 2) {
            if (i != 2 || n57Var.c4()) {
                int i6 = eve.Lb;
                Integer x0 = eve.x0(i6, aveVar);
                if (x0 != null) {
                    u0 = x0.intValue();
                } else {
                    if (this.i || this.j) {
                        i6 = eve.Mb;
                    }
                    u0 = eve.u0(i6, aveVar);
                }
                this.B = u0;
                this.A = u0;
                this.z = u0;
            } else {
                u0 = eve.u0(eve.Yk, aveVar);
                this.B = u0;
                this.A = u0;
                this.z = u0;
            }
            if (this.j) {
                this.V = true;
                this.z = eve.q1(0.2f, u0);
                this.A = eve.q1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = eve.q1(0.35f, u0);
            }
            this.x = eve.q1(a ? 0.12f : 0.1f, this.B);
            int i7 = eve.Nb;
            this.y = eve.u0(i7, aveVar);
            if (yda.B0 && n57Var.c4()) {
                this.x = im2.l(eve.u0(eve.Ia, aveVar), eve.y0(aveVar));
                this.y = eve.x0(i7, aveVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = n57Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        long j3 = this.v;
        View view = this.D;
        if (j3 != 0 && this.t == null && view != null) {
            this.t = new cn(pm.M(20.0f), 13, view, false);
            if (!(view instanceof nb2) ? view.isAttachedToWindow() : ((nb2) view).R0) {
                this.t.a();
            }
        }
        cn cnVar = this.t;
        if (cnVar != null && cnVar.j(this.v, true)) {
            this.c0 = false;
        }
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new cn(pm.M(20.0f), 13, view, false);
            if (!(view instanceof nb2) ? view.isAttachedToWindow() : ((nb2) view).R0) {
                this.u.a();
            }
        }
        cn cnVar2 = this.u;
        if (cnVar2 != null) {
            cnVar2.j(this.w, true);
        }
        this.C = h();
        return tmVar.a(this.y, false);
    }

    public final void b() {
        wb9 wb9Var;
        if (!this.R || this.U == fwe.b) {
            return;
        }
        try {
            wb9Var = this;
        } catch (Exception e) {
            e = e;
            wb9Var = this;
        }
        try {
            wb9Var.a(null, null, null, this.T, this.S);
        } catch (Exception e2) {
            e = e2;
            Exception exc = e;
            wb9Var.R = false;
            xc4.g(exc, true);
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(pm.M((int) Math.floor(yda.U0 / 3.0f)), pm.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = pm.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = pm.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(pm.M((int) Math.floor(yda.U0 / 3.0f)), pm.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        vm vmVar;
        float e;
        int i;
        cn cnVar;
        b();
        if (!z2) {
            int q1 = eve.q1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(q1);
            float[] fArr = this.e;
            if (t7i.a(fArr)) {
                float f2 = fArr[0];
                canvas.drawRoundRect(rectF, f2, f2, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        cn cnVar2 = this.t;
        if (cnVar2 != null) {
            if (!this.c0) {
                Drawable drawable = cnVar2.f[0];
                if ((drawable instanceof en) && (vmVar = ((en) drawable).k) != null && vmVar.B()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    e = this.L.e(z3);
                    if (e > 0.0f || this.r <= 0.0f) {
                    }
                    if (this.a0 == null) {
                        i = 0;
                        this.a0 = new vb9[]{new vb9(4.0f, -6.33f, 1.0f, 1.0f), new vb9(30.0f, 3.0f, 0.78f, 0.9f), new vb9(46.0f, -17.0f, 0.6f, 0.6f), new vb9(69.66f, -0.666f, 0.87f, 0.7f), new vb9(98.0f, -12.6f, 1.03f, 0.3f), new vb9(51.0f, 24.0f, 1.0f, 0.5f), new vb9(6.33f, 20.0f, 0.77f, 0.7f), new vb9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new vb9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                    } else {
                        i = 0;
                    }
                    canvas.save();
                    canvas.clipRect(rectF);
                    canvas.translate(0.0f, this.b0);
                    float max = Math.max(rectF.right - pm.M(15.0f), rectF.centerX());
                    if (z) {
                        max -= pm.M(12.0f);
                    }
                    float min = Math.min(rectF.centerY(), rectF.top + pm.M(21.0f));
                    cn cnVar3 = this.u;
                    if (cnVar3 != null) {
                        cnVar3.w = (int) (f * 255.0f);
                    }
                    this.t.k(Integer.valueOf(this.C));
                    int i2 = i;
                    while (true) {
                        vb9[] vb9VarArr = this.a0;
                        if (i2 >= vb9VarArr.length) {
                            canvas.restore();
                            return;
                        }
                        if (i2 != 0 || (cnVar = this.u) == null || this.w == 0) {
                            cnVar = this.t;
                        }
                        vb9 vb9Var = vb9VarArr[i2];
                        if (!vb9Var.e || z) {
                            cnVar.w = (int) ((cnVar == this.u ? 1.0f : 0.3f) * 255.0f * vb9Var.d * this.r);
                            float M = max - pm.M(vb9Var.a);
                            float M2 = pm.M(vb9Var.b) + min;
                            float M3 = pm.M(10.0f) * vb9Var.c * e;
                            cnVar.setBounds((int) (M - M3), (int) (M2 - M3), (int) (M + M3), (int) (M2 + M3));
                            cnVar.draw(canvas);
                        }
                        i2++;
                    }
                }
            }
            z3 = true;
            e = this.L.e(z3);
            if (e > 0.0f) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0182, code lost:
    
        if ((((r10 ^ r18) >> 31) | 1) > 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x01a5, code lost:
    
        r19 = r19 + r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x01a2, code lost:
    
        r10 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0244, code lost:
    
        if (r26.k.getHeight() == r10) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01a0, code lost:
    
        if ((((r10 ^ r18) >> 31) | 1) > 0) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Canvas canvas, RectF rectF, float f) {
        float f2;
        float height;
        int M;
        int i;
        int i2;
        float f3;
        b();
        int floor = (int) Math.floor(yda.U0 / (this.s ? 2.0f : 3.0f));
        float max = rectF.left + Math.max(pm.M(3.0f), pm.M(floor << 1));
        int a = this.F.a(this.z, false);
        int q1 = eve.q1(f, a);
        Paint paint = this.b;
        paint.setColor(q1);
        float e = this.M.e(this.W);
        float e2 = this.J.e(this.i);
        float e3 = this.K.e(this.j);
        RectF rectF2 = this.a;
        if (e > 0.0f && !this.i) {
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * 0.3f));
            rectF2.set(rectF.left, rectF.top, max, rectF.bottom);
            canvas.save();
            float f4 = rectF2.left;
            canvas.clipRect(f4, rectF2.top, pm.M(3.0f) + f4, rectF2.bottom);
            float f5 = floor;
            canvas.drawRoundRect(rectF2, pm.M(f5), pm.M(f5), paint);
            paint.setAlpha(alpha);
            i();
            float pow = ((float) Math.pow((this.X / 240.0f) / 4.0f, 0.8500000238418579d)) * 4.0f;
            rectF2.set(rectF.left, (pm.V1(0.0f, 1.0f - q33.i.getInterpolation(s3i.a(((Math.max(pow, 0.5f) + 1.5f) % 3.5f) * 0.5f, 0.0f, 1.0f)), e) * rectF.height()) + rectF.top, rectF.left + pm.M(6.0f), (pm.V1(1.0f, 1.0f - q33.g.getInterpolation(s3i.a((((pow + 1.5f) % 3.5f) - 1.5f) * 0.5f, 0.0f, 1.0f)), e) * rectF.height()) + rectF.top);
            canvas.drawRoundRect(rectF2, pm.M(4.0f), pm.M(4.0f), paint);
            canvas.restore();
            View view = this.D;
            if (view != null) {
                view.invalidate();
                return;
            }
            return;
        }
        if (e2 <= 0.0f) {
            rectF2.set(rectF.left, rectF.top, max, rectF.bottom);
            canvas.save();
            float f6 = rectF2.left;
            canvas.clipRect(f6, rectF2.top, pm.M(3.0f) + f6, rectF2.bottom);
            float f7 = floor;
            canvas.drawRoundRect(rectF2, pm.M(f7), pm.M(f7), paint);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.translate(rectF.left, rectF.top);
        i();
        if (this.j) {
            height = rectF.height();
            f2 = 12.66f;
            int height2 = (int) rectF.height();
            M = pm.M(18.99f);
            i = height2 % M;
            if (i != 0) {
            }
            i2 = 0;
        } else {
            f2 = 12.66f;
            height = rectF.height();
            int height3 = (int) rectF.height();
            M = pm.M(12.66f);
            i = height3 % M;
            if (i != 0) {
            }
            i2 = 0;
        }
        float f8 = ((((this.N.f(false, this.q * 425) + this.Y) + (this.V ? 100 : 0)) / 1000.0f) * pm.M(30.0f)) % (height - i2);
        int a2 = this.G.a(this.A, false);
        int a3 = this.H.a(this.B, false);
        int q12 = eve.q1(f, a);
        int l = im2.l(eve.q1(e2 * f, a2), q12);
        int l2 = this.j ? im2.l(eve.q1(f * e3, a3), q12) : 0;
        int round = Math.round(pm.O(6.33f));
        int max2 = Math.max(1, pm.M(3.0f));
        int M2 = this.j ? pm.M(18.99f) : pm.M(f2);
        Bitmap bitmap = this.k;
        Paint paint2 = this.c;
        if (bitmap != null && this.l == q12 && this.m == l && this.n == l2) {
            f3 = max;
            if (this.p == this.j) {
                if (this.o == round) {
                    if (bitmap.getWidth() == max2) {
                    }
                }
            }
        } else {
            f3 = max;
        }
        this.l = q12;
        this.m = l;
        this.n = l2;
        this.p = this.j;
        this.o = round;
        Bitmap bitmap2 = this.k;
        if (bitmap2 == null || bitmap2.getWidth() != max2 || this.k.getHeight() != M2) {
            Bitmap bitmap3 = this.k;
            if (bitmap3 != null) {
                bitmap3.recycle();
            }
            this.k = Bitmap.createBitmap(max2, M2, Bitmap.Config.ARGB_8888);
            paint2.setShader(new BitmapShader(this.k, Shader.TileMode.CLAMP, Shader.TileMode.REPEAT));
        }
        Utilities.drawReplyLinePattern(this.k, q12, l, l2, round, this.j);
        Matrix matrix = this.d;
        matrix.setTranslate(0.0f, -f8);
        paint2.getShader().setLocalMatrix(matrix);
        paint2.setAlpha(jq7.d4);
        rectF2.set(0.0f, 0.0f, f3 - rectF.left, rectF.bottom - rectF.top);
        float f9 = rectF2.left;
        canvas.clipRect(f9, rectF2.top, pm.M(3.0f) + f9, rectF2.bottom);
        float f10 = floor;
        canvas.drawRoundRect(rectF2, pm.M(f10), pm.M(f10), paint2);
        canvas.restore();
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        ec6 ec6Var;
        float max = Math.max(pm.M((int) Math.floor(yda.U0 / 3.0f)), pm.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = pm.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = pm.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(pm.M((int) Math.floor(yda.U0 / 3.0f)), pm.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((ec6Var = this.h) == null || !ec6Var.d())) {
            ec6 ec6Var2 = this.h;
            if (ec6Var2 != null) {
                ec6Var2.b = -1L;
                return;
            }
            return;
        }
        ec6 ec6Var3 = this.h;
        if (ec6Var3 == null) {
            ec6Var3 = new ec6();
            this.h = ec6Var3;
            ec6Var3.D = true;
            ec6Var3.t = 3.5f;
            ec6Var3.u = 0.5f;
        }
        ec6Var3.g(eve.q1(0.1f, this.z), eve.q1(0.3f, this.z), eve.q1(0.3f, this.z), eve.q1(1.25f, this.z));
        this.h.e(rectF);
        this.h.i(fArr);
        this.h.x.setStrokeWidth(pm.M(1.0f));
        this.h.setAlpha((int) (f4 * 255.0f));
        this.h.draw(canvas);
        View view = this.D;
        if (view != null) {
            view.invalidate();
        }
    }

    public final int h() {
        return this.V ? this.A : this.z;
    }

    public final void i() {
        long currentTimeMillis = System.currentTimeMillis();
        float e = this.M.e(this.W);
        this.X = (Math.min(30L, currentTimeMillis - this.Z) * e) + this.X;
        this.Y = (Math.min(30L, currentTimeMillis - this.Z) * e) + this.Y;
        this.Z = currentTimeMillis;
    }

    public final void j(float f) {
        this.b0 = f;
    }

    public final void k() {
        this.F.a(this.z, true);
        this.G.a(this.A, true);
        this.J.g(this.i, true);
        this.I.a(this.y, true);
        this.E.a(this.x, true);
        cn cnVar = this.t;
        if (cnVar != null) {
            cnVar.d.f(true, 1.0f);
        }
    }

    public final int l(n57 n57Var, dmc dmcVar, ave aveVar) {
        boolean a = aveVar != null ? aveVar.a() : eve.I.o();
        int i = (!a || (dmcVar.flags & 1) == 0) ? dmcVar.accent_color : dmcVar.dark_accent_color;
        ArrayList<Integer> arrayList = (!a || (dmcVar.flags & 2) == 0) ? dmcVar.colors : dmcVar.dark_colors;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        if (this.Q != dmcVar.collectible_id) {
            int j1 = n57Var != null ? n57Var.j1() : 0;
            if (j1 == this.O) {
                this.q++;
            }
            this.P = 0;
            this.Q = dmcVar.collectible_id;
            this.O = j1;
        }
        this.V = false;
        this.z = dmcVar.colors.get(0).intValue() | (-16777216);
        boolean z = arrayList.size() >= 2;
        this.i = z;
        if (z) {
            this.A = dmcVar.colors.get(1).intValue() | (-16777216);
        }
        boolean z2 = arrayList.size() >= 3;
        this.j = z2;
        if (z2) {
            this.B = dmcVar.colors.get(2).intValue() | (-16777216);
        }
        int i2 = i | (-16777216);
        this.y = i2;
        this.x = eve.q1(0.1f, i2);
        long j = dmcVar.background_emoji_id;
        this.v = j;
        this.w = dmcVar.gift_emoji_id;
        View view = this.D;
        if (j != 0 && this.t == null && view != null) {
            this.t = new cn(pm.M(20.0f), 13, view, false);
            if (!(view instanceof nb2) ? view.isAttachedToWindow() : ((nb2) view).R0) {
                this.t.a();
            }
        }
        cn cnVar = this.t;
        if (cnVar != null && cnVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new cn(pm.M(20.0f), 13, view, false);
            if (!(view instanceof nb2) ? view.isAttachedToWindow() : ((nb2) view).R0) {
                this.u.a();
            }
        }
        cn cnVar2 = this.u;
        if (cnVar2 != null) {
            cnVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(n57 n57Var, int i, ave aveVar) {
        if (aveVar != null) {
            aveVar.a();
        } else {
            eve.i1();
        }
        if (this.P != i) {
            int j1 = n57Var != null ? n57Var.j1() : 0;
            if (j1 == this.O) {
                this.q++;
            }
            this.Q = 0L;
            this.P = i;
            this.O = j1;
        }
        if (i < 7) {
            int u0 = eve.u0(eve.l8[i], aveVar);
            this.B = u0;
            this.A = u0;
            this.z = u0;
            this.j = false;
            this.i = false;
            return;
        }
        vz0 vz0Var = rd7.w1(n57Var != null ? n57Var.K1 : yhf.w0).K3;
        hd7 g = vz0Var != null ? vz0Var.g(i) : null;
        if (g == null) {
            int u02 = eve.u0((n57Var == null || !n57Var.c4()) ? eve.Fd : eve.Lb, aveVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = g.e(0, aveVar);
        this.A = g.e(1, aveVar);
        int e = g.e(2, aveVar);
        this.B = e;
        int i2 = this.A;
        int i3 = this.z;
        this.i = i2 != i3;
        boolean z = e != i3;
        this.j = z;
        if (z) {
            this.B = i2;
            this.A = e;
        }
    }

    public final int n(ave aveVar) {
        View view;
        this.R = false;
        int i = eve.k7;
        this.y = eve.u0(i, aveVar);
        this.z = eve.u0(i, aveVar);
        this.i = false;
        this.j = false;
        this.x = eve.q1(0.1f, eve.u0(i, aveVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new cn(pm.M(20.0f), 13, view, false);
            if (!(view instanceof nb2) ? view.isAttachedToWindow() : ((nb2) view).R0) {
                this.t.a();
            }
        }
        cn cnVar = this.t;
        if (cnVar != null && cnVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        ec6 ec6Var;
        boolean z2 = this.W;
        if (z) {
            if (!z2 && (ec6Var = this.h) != null) {
                ec6Var.c = -1L;
                ec6Var.b = -1L;
            }
        } else if (z2) {
            this.X = 0.0f;
            ec6 ec6Var2 = this.h;
            if (ec6Var2 != null) {
                ec6Var2.a();
            }
        }
        this.W = z;
    }

    public final void p(int i, boolean z) {
        this.R = false;
        this.V = false;
        this.j = false;
        this.i = false;
        this.B = i;
        this.A = i;
        this.z = i;
        this.x = eve.q1(z ? 0.12f : 0.1f, i);
        this.C = i;
    }
}
