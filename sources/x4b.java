// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class x4b implements o8 {
    public float A;
    public float B;
    public mie C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final w9b G;
    public final m61 H;
    public final m61 I;
    public final m61 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public ygc Q;
    public dc7 R;
    public boolean S;
    public final mc4 T;
    public y25 U;
    public y25 V;
    public final int a;
    public final View b;
    public final ule c;
    public final ImageReceiver d;
    public final an e;
    public int g;
    public RadialGradient h;
    public final u45 j;
    public jsc k;
    public psc l;
    public lsc m;
    public boolean p;
    public float q;
    public mie r;
    public float s;
    public mie t;
    public float u;
    public float v;
    public float x;
    public final h35 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public x4b(int i, ule uleVar, View view) {
        h35 h35Var = new h35();
        this.y = h35Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new w9b(1, 25);
        this.K = new RectF();
        this.T = new mc4(0, new w6a(this, (byte) 15), i63.h, 320L);
        this.a = i;
        this.b = view;
        this.c = uleVar;
        this.j = new u45(view, 1.0f);
        this.H = new m61(view);
        this.I = new m61(view);
        this.J = new m61(view);
        this.d = new ImageReceiver(view);
        this.e = new an(nm.M(28.0f), view);
        h35Var.r = view;
        h35Var.d.n0(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(dc7 dc7Var, boolean z) {
        ygc ygcVar;
        boolean z2;
        an anVar;
        ImageReceiver imageReceiver;
        TLRPC.Message message;
        this.N = false;
        this.R = dc7Var;
        if (dc7Var != null && (message = dc7Var.k) != null) {
            aec aecVar = message.action;
            if (aecVar instanceof ygc) {
                ygcVar = (ygc) aecVar;
                if (ygcVar != null || ygcVar.refunded || !(ygcVar.gift instanceof TL_stars.TL_starGiftUnique)) {
                    ygcVar = null;
                }
                z2 = this.S;
                anVar = this.e;
                imageReceiver = this.d;
                if (z2 && ygcVar != null && this.Q == null) {
                    imageReceiver.H();
                    anVar.a();
                    this.y.d.H();
                }
                this.Q = ygcVar;
                this.p = dc7Var == null && dc7Var.k2;
                if (ygcVar == null) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) ygcVar.gift;
                    this.k = (jsc) h7b.i(tL_starGiftUnique.attributes, jsc.class);
                    this.l = (psc) h7b.i(tL_starGiftUnique.attributes, psc.class);
                    lsc lscVar = this.m;
                    this.m = (lsc) h7b.i(tL_starGiftUnique.attributes, lsc.class);
                    this.h = null;
                    this.f.setShader(null);
                    psc pscVar = this.l;
                    if (pscVar != null) {
                        anVar.i(pscVar.document, z);
                    } else {
                        anVar.g(null, z);
                    }
                    lsc lscVar2 = this.m;
                    if (lscVar2 != null && (lscVar == null || lscVar.document.id != lscVar2.document.id)) {
                        if (this.p) {
                            imageReceiver.y0 = true;
                            imageReceiver.x0 = true;
                            imageReceiver.L(1);
                        } else {
                            imageReceiver.M(0);
                            imageReceiver.e();
                            imageReceiver.L(0);
                        }
                        l9b.m1(imageReceiver, this.m.document, ex7.u1);
                    }
                    boolean z3 = tL_starGiftUnique.burned;
                    this.L = z3;
                    u45 u45Var = this.j;
                    if (z3) {
                        u45Var.f(yle.u0(yle.k7, this.c));
                        this.M = ane.b;
                        u45Var.h(11, fj6.M0(2131749759, null), true);
                    } else {
                        u45Var.e(this.k, true, false);
                        u45Var.h(11, fj6.M0(2131749760, null), true);
                    }
                    if (this.p) {
                        this.O = nm.M(200.0f);
                    } else {
                        this.O = h50.z(64.0f, (nm.q.y - a.getCurrentActionBarHeight()) - nm.m, (int) (nm.S1() ? nm.S0() * 0.6f : (nm.q.x * 0.62f) - nm.M(34.0f)));
                        if (!nm.S1()) {
                            this.O = (int) (this.O * 1.2f);
                        }
                        this.O -= nm.M(8.0f);
                    }
                    l(dc7Var, ygcVar, tL_starGiftUnique);
                    mc4 mc4Var = this.T;
                    if (!z) {
                        mc4Var.c(this.O);
                        return;
                    }
                    int round = Math.round(mc4Var.h ? mc4Var.g : mc4Var.f);
                    int i = this.O;
                    if (round != i) {
                        mc4Var.a(i);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        ygcVar = null;
        if (ygcVar != null) {
        }
        ygcVar = null;
        z2 = this.S;
        anVar = this.e;
        imageReceiver = this.d;
        if (z2) {
            imageReceiver.H();
            anVar.a();
            this.y.d.H();
        }
        this.Q = ygcVar;
        this.p = dc7Var == null && dc7Var.k2;
        if (ygcVar == null) {
        }
    }

    @Override // o8
    public final void b(Canvas canvas) {
        boolean z = this.L;
        u45 u45Var = this.j;
        if (z && u45Var != null) {
            int i = this.M;
            int i2 = ane.b;
            if (i != i2) {
                this.M = i2;
                try {
                    u45Var.f(yle.u0(yle.k7, this.c));
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        }
        mc4 mc4Var = this.T;
        float f = mc4Var.f;
        float f2 = f / 2.0f;
        float f3 = this.P;
        RectF rectF = this.n;
        rectF.set(0.0f, 0.0f, f, f3);
        int height = ((int) (rectF.height() + rectF.width())) / 2;
        if (this.k != null && (this.h == null || this.g != height)) {
            this.g = height;
            jsc jscVar = this.k;
            this.h = new RadialGradient(0.0f, 0.0f, height, new int[]{jscVar.center_color | (-16777216), jscVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        }
        RadialGradient radialGradient = this.h;
        Paint paint = this.f;
        if (radialGradient != null) {
            Matrix matrix = this.i;
            matrix.reset();
            matrix.postTranslate(f2, f2);
            this.h.setLocalMatrix(matrix);
            paint.setShader(this.h);
        }
        this.o.rewind();
        this.o.addRoundRect(rectF, nm.M(14.0f), nm.M(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, nm.M(65.0f));
        jsc jscVar2 = this.k;
        an anVar = this.e;
        if (jscVar2 != null) {
            anVar.k(Integer.valueOf(jscVar2.pattern_color | (-16777216)));
        }
        s0b.a(canvas, 1, anVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        float M = nm.M(10.0f);
        float M2 = nm.M(110.0f);
        float M3 = nm.M(110.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.g0(f2 - (nm.M(110.0f) / 2.0f), M, M2, M3);
        imageReceiver.g(canvas);
        int q1 = yle.q1(0.6f, -1);
        jsc jscVar3 = this.k;
        if (jscVar3 != null) {
            q1 = jscVar3.text_color | (-16777216);
        }
        int i3 = q1;
        this.r.p = mc4Var.f - nm.M(12.0f);
        mie mieVar = this.r;
        mieVar.c(f2 - (mieVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = mc4Var.f - nm.M(12.0f);
        mie mieVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        mieVar2.c(f2 - (mieVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            h35 h35Var = this.y;
            int i5 = h35Var.t;
            int i6 = h35Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            h35Var.setBounds(i7, i8, i9, i8 + i6);
            float f4 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f4, i9, i6 + f4);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            h35Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f5 = 9.0f;
            float M4 = this.u + nm.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                w4b w4bVar = (w4b) arrayList.get(i10);
                mie mieVar3 = w4bVar.b;
                float f6 = f2 - (M4 / 2.0f);
                mieVar3.c((f6 + this.u) - mieVar3.c, w4bVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                w4bVar.c.c(f6 + this.u + nm.M(r19), w4bVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f5 = f5;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float B = eu2.B(this.C.c, nm.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float x = sh4.x(this.C.c, nm.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(B, f7, x, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int q12 = yle.q1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(q12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            u45Var.setBounds(((int) rectF.right) - nm.M(46.67f), ((int) rectF.top) - nm.M(1.33f), nm.M(1.33f) + ((int) rectF.right), nm.M(46.67f) + ((int) rectF.top));
            u45Var.y = i12;
            u45Var.draw(canvas2);
        }
        canvas2.restore();
    }

    @Override // o8
    public final void c() {
        this.S = false;
        this.d.J();
        this.e.b();
        h35 h35Var = this.y;
        h35Var.d.J();
        nn.release((View) null, h35Var.q);
        h35Var.q = null;
    }

    @Override // o8
    public final void d(RectF rectF) {
        rectF.set(-nm.M(4.0f), -nm.M(4.0f), this.T.f + nm.M(4.0f), this.P + nm.M(4.0f));
    }

    @Override // o8
    public final void e(Canvas canvas) {
        if (this.p) {
            return;
        }
        canvas.save();
        float a = this.I.a(0.0125f);
        RectF rectF = this.n;
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        float a2 = this.H.a(0.075f);
        RectF rectF2 = this.D;
        canvas.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
        canvas.clipPath(this.E);
        w9b w9bVar = this.G;
        w9bVar.g(rectF2);
        w9bVar.d();
        w9bVar.a(canvas, yle.q1(0.7f, -1));
        this.C.c(rectF2.left + nm.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof pm1) {
            ((pm1) view).Y();
        } else {
            view.invalidate();
        }
    }

    @Override // o8
    public final float f(int i) {
        return this.p ? nm.M(4.0f) : nm.M(16.0f) + i;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    @Override // o8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        int action;
        boolean z2;
        boolean contains = this.D.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        if (this.U != null && this.z && !contains) {
            if (this.K.contains(motionEvent.getX() - f, motionEvent.getY() - f2)) {
                z = true;
                boolean contains2 = this.n.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
                action = motionEvent.getAction();
                m61 m61Var = this.J;
                m61 m61Var2 = this.H;
                m61 m61Var3 = this.I;
                if (action != 0) {
                    m61Var3.c((!contains2 || contains || z) ? false : true);
                    m61Var2.c(contains);
                    m61Var.c(z);
                } else if (motionEvent.getAction() == 2) {
                    if (m61Var2.i && !contains) {
                        m61Var2.c(false);
                    } else if (m61Var.i && !z) {
                        m61Var.c(false);
                    } else if (m61Var3.i && !contains2) {
                        m61Var3.c(false);
                    }
                } else {
                    if (motionEvent.getAction() == 1 && m61Var.i) {
                        m61Var.c(false);
                        this.U.run();
                        return true;
                    }
                    if (motionEvent.getAction() == 1 && ((z2 = m61Var2.i) || m61Var3.i)) {
                        y25 y25Var = this.V;
                        if (y25Var != null) {
                            if (z2) {
                                y25Var.run();
                            }
                        } else if (this.L) {
                            e T = LaunchActivity.T();
                            if (T != null) {
                                eu2.v(null, 2131743295, v41.b0(T), R.raw.fire_on, 36);
                            }
                        } else {
                            v4b v4bVar = new v4b(this.b.getContext(), this.a, dc7.E0(this.R.k), this.c, null);
                            v4bVar.l2(this.R, null);
                            v4bVar.show();
                        }
                        m61Var2.c(false);
                        m61Var3.c(false);
                        return true;
                    }
                    if (motionEvent.getAction() == 3 && (m61Var2.i || m61Var3.i || m61Var.i)) {
                        m61Var2.c(false);
                        m61Var3.c(false);
                        m61Var.c(false);
                        return true;
                    }
                }
                return !m61Var2.i || m61Var3.i || m61Var.i;
            }
        }
        z = false;
        boolean contains22 = this.n.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        action = motionEvent.getAction();
        m61 m61Var4 = this.J;
        m61 m61Var22 = this.H;
        m61 m61Var32 = this.I;
        if (action != 0) {
        }
        if (m61Var22.i) {
        }
    }

    @Override // o8
    public final float getHeight() {
        return this.P;
    }

    @Override // o8
    public final float getWidth() {
        return this.T.f;
    }

    @Override // o8
    public final void h() {
        this.S = true;
        if (this.Q != null) {
            this.d.H();
            this.e.a();
            this.y.d.H();
        }
    }

    @Override // o8
    public final boolean i() {
        return false;
    }

    @Override // o8
    public final int j() {
        return nm.M(this.p ? 4.0f : 8.0f);
    }

    @Override // o8
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, nm.M(16.0f), nm.M(16.0f), paint);
    }

    public final void l(dc7 dc7Var, ygc ygcVar, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        mie mieVar;
        float f;
        mie mieVar2;
        int i;
        int M;
        float f2 = this.O;
        boolean c4 = dc7Var.c4();
        boolean z = !ygcVar.upgrade;
        int i2 = this.a;
        long e = z == c4 ? t9f.h(i2).e() : dc7.E0(dc7Var.k);
        ukc ukcVar = ygcVar.from_id;
        if (ukcVar != null) {
            e = gj3.n(ukcVar);
        }
        String s = gj3.s(e);
        float M2 = nm.M(10.0f) + 0.0f + nm.M(110.0f) + nm.M(9.33f);
        if (this.p) {
            mieVar = new mie(tL_starGiftUnique.title, 14.0f, nm.o());
            this.r = mieVar;
        } else if (ygcVar.peer != null || faf.C(dc7.E0(dc7Var.k))) {
            mieVar = new mie(fj6.M0(2131749757, null), 14.0f, nm.o());
            this.r = mieVar;
        } else if (dc7.E0(dc7Var.k) != t9f.h(i2).e()) {
            mie mieVar3 = new mie(fj6.a0(null, null, 2131749758, s), 14.0f, nm.o());
            this.r = mieVar3;
            mieVar = mieVar3;
        } else if (tL_starGiftUnique.crafted) {
            mieVar = new mie(fj6.M0(2131750341, null), 14.0f, nm.o());
            this.r = mieVar;
        } else if (ygcVar.resale_amount != null) {
            mieVar = new mie(fj6.M0(2131750328, null), 14.0f, nm.o());
            this.r = mieVar;
        } else {
            mieVar = new mie(fj6.M0(2131750306, null), 14.0f, nm.o());
            this.r = mieVar;
        }
        this.q = (mieVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + nm.M(3.0f);
        if (this.p) {
            f = 2.0f;
            mieVar2 = new mie(fj6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, nm.o());
            this.t = mieVar2;
            i = i2;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i2;
            mieVar2 = new mie(zt6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = mieVar2;
        }
        this.s = (mieVar2.h() / f) + h;
        float h2 = this.t.h() + h + nm.M(this.p ? 14.0f : 11.0f);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = ygcVar.message;
        h35 h35Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = h35Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            dc7.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable Q5 = dc7.Q5(oz3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            TLObject f22 = ygcVar.name_hidden ? null : ygcVar.from_id != null ? mk7.w1(i).f2(gj3.n(ygcVar.from_id)) : mk7.w1(i).f2(dc7Var.d1());
            this.z = true;
            h35Var.c(f22);
            h35Var.m = Q5;
            h35Var.s = -1;
            h35Var.b(((int) f2) - nm.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = h35Var.n;
                if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                    this.N = true;
                    this.O = (int) ((Math.min(0.4f, ((h35Var.n != null ? r4.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                    l(dc7Var, ygcVar, tL_starGiftUnique);
                    return;
                }
            }
            float M3 = h2 + nm.M(4.0f);
            this.x = M3;
            h2 = M3 + h35Var.u + nm.M(3.0f);
        } else {
            this.z = false;
            h35Var.c(null);
            h35Var.m = null;
            h35Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    h2 += nm.M(6.0f);
                }
                w4b w4bVar = new w4b(h2, fj6.M0(2131750267, null), this.m.name);
                arrayList.add(w4bVar);
                float f3 = f2 * 0.5f;
                mie mieVar4 = w4bVar.b;
                mieVar4.p = f3;
                this.u = Math.max(this.u, mieVar4.c);
                mie mieVar5 = w4bVar.c;
                mieVar5.p = f3;
                this.v = Math.max(this.v, mieVar5.c);
                h2 += w4bVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    h2 += nm.M(6.0f);
                }
                w4b w4bVar2 = new w4b(h2, fj6.M0(2131750268, null), this.k.name);
                arrayList.add(w4bVar2);
                float f4 = f2 * 0.5f;
                mie mieVar6 = w4bVar2.b;
                mieVar6.p = f4;
                this.u = Math.max(this.u, mieVar6.c);
                mie mieVar7 = w4bVar2.c;
                mieVar7.p = f4;
                this.v = Math.max(this.v, mieVar7.c);
                h2 = w4bVar2.a() + h2;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    h2 += nm.M(6.0f);
                }
                w4b w4bVar3 = new w4b(h2, fj6.M0(2131750260, null), this.l.name);
                arrayList.add(w4bVar3);
                float f5 = f2 * 0.5f;
                mie mieVar8 = w4bVar3.b;
                mieVar8.p = f5;
                this.u = Math.max(this.u, mieVar8.c);
                mie mieVar9 = w4bVar3.c;
                mieVar9.p = f5;
                this.v = Math.max(this.v, mieVar9.c);
                h2 += w4bVar3.a();
            }
        }
        float M4 = h2 + nm.M(11.66f);
        if (this.p) {
            M = nm.M(10.0f);
        } else {
            this.A = M4;
            this.C = new mie(fj6.M0(2131749754, null), 14.0f, nm.o());
            float M5 = nm.M(30.0f);
            this.B = M5;
            M4 += M5;
            M = nm.M(11.0f);
        }
        this.P = (int) (M4 + M);
    }

    public final void m(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        float f = this.O;
        float M = nm.M(10.0f) + 0.0f + nm.M(110.0f) + nm.M(9.33f);
        mie mieVar = new mie(fj6.a0(null, null, 2131749758, gj3.s(j)), 14.0f, nm.o());
        this.r = mieVar;
        this.q = (mieVar.h() / 2.0f) + M;
        float h = this.r.h() + M + nm.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        mie mieVar2 = new mie(zt6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = mieVar2;
        this.s = (mieVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + nm.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        h35 h35Var = this.y;
        TextPaint textPaint = h35Var.c;
        if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131749596, null));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder.length(), 33);
            spanned = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
            dc7.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = dc7.Q5(oz3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        }
        TLObject f2 = j != 0 ? mk7.w1(this.a).f2(j) : null;
        this.z = true;
        h35Var.c(f2);
        h35Var.m = spanned;
        h35Var.s = -1;
        h35Var.b(((int) f) - nm.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = h35Var.n;
            if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                this.N = true;
                this.O = (int) ((Math.min(0.4f, ((h35Var.n != null ? r5.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                m(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + nm.M(4.0f);
        this.x = M2;
        float M3 = M2 + h35Var.u + nm.M(3.0f) + nm.M(11.66f);
        this.A = M3;
        this.C = new mie(str, 14.0f, nm.o());
        float M4 = nm.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + nm.M(11.0f));
    }
}
