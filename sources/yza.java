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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yza {
    public float A;
    public float B;
    public spb C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final w4b G;
    public final h51 H;
    public final h51 I;
    public final h51 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public TLRPC.TL_messageActionStarGiftUnique Q;
    public a87 R;
    public boolean S;
    public final aa4 T;
    public py4 U;
    public py4 V;
    public final int a;
    public final View b;
    public final ysb c;
    public final ImageReceiver d;
    public final tl e;
    public int g;
    public RadialGradient h;
    public final k05 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public spb r;
    public float s;
    public spb t;
    public float u;
    public float v;
    public float x;
    public final xy4 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public yza(int i, ysb ysbVar, View view) {
        xy4 xy4Var = new xy4();
        this.y = xy4Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new w4b(1, 25);
        this.K = new RectF();
        this.T = new aa4(0, new cla(this, (byte) 6), q53.h, 320L);
        this.a = i;
        this.b = view;
        this.c = ysbVar;
        this.j = new k05(view, 1.0f);
        this.H = new h51(view);
        this.I = new h51(view);
        this.J = new h51(view);
        this.d = new ImageReceiver(view);
        this.e = new tl(gl.M(28.0f), view);
        xy4Var.r = view;
        xy4Var.d.p0(view);
    }

    public final void a() {
        this.S = true;
        if (this.Q != null) {
            this.d.I();
            this.e.a();
            this.y.d.I();
        }
    }

    public final void b(Canvas canvas) {
        boolean z = this.L;
        k05 k05Var = this.j;
        if (z && k05Var != null) {
            int i = this.M;
            int i2 = aub.b;
            if (i != i2) {
                this.M = i2;
                try {
                    k05Var.f(ctb.v0(ctb.q7, this.c));
                } catch (Exception e) {
                    ae4.g(e, true);
                }
            }
        }
        aa4 aa4Var = this.T;
        float f = aa4Var.f;
        float f2 = f / 2.0f;
        float f3 = this.P;
        RectF rectF = this.n;
        rectF.set(0.0f, 0.0f, f, f3);
        int height = ((int) (rectF.height() + rectF.width())) / 2;
        if (this.k != null && (this.h == null || this.g != height)) {
            this.g = height;
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.k;
            this.h = new RadialGradient(0.0f, 0.0f, height, new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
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
        this.o.addRoundRect(rectF, gl.M(14.0f), gl.M(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, gl.M(65.0f));
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = this.k;
        tl tlVar = this.e;
        if (stargiftattributebackdrop2 != null) {
            tlVar.k(Integer.valueOf(stargiftattributebackdrop2.pattern_color | (-16777216)));
        }
        vva.a(canvas, 1, tlVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        float M = gl.M(10.0f);
        float M2 = gl.M(110.0f);
        float M3 = gl.M(110.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.i0(f2 - (gl.M(110.0f) / 2.0f), M, M2, M3);
        imageReceiver.h(canvas, null);
        int p1 = ctb.p1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            p1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = p1;
        this.r.p = aa4Var.f - gl.M(12.0f);
        spb spbVar = this.r;
        spbVar.c(f2 - (spbVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = aa4Var.f - gl.M(12.0f);
        spb spbVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        spbVar2.c(f2 - (spbVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            xy4 xy4Var = this.y;
            int i5 = xy4Var.t;
            int i6 = xy4Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            xy4Var.setBounds(i7, i8, i9, i8 + i6);
            float f4 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f4, i9, i6 + f4);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            xy4Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f5 = 9.0f;
            float M4 = this.u + gl.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                xza xzaVar = (xza) arrayList.get(i10);
                spb spbVar3 = xzaVar.b;
                float f6 = f2 - (M4 / 2.0f);
                spbVar3.c((f6 + this.u) - spbVar3.c, xzaVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                xzaVar.c.c(f6 + this.u + gl.M(r19), xzaVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f5 = f5;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float B = et2.B(this.C.c, gl.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float e2 = of4.e(this.C.c, gl.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(B, f7, e2, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int p12 = ctb.p1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(p12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            k05Var.setBounds(((int) rectF.right) - gl.M(46.67f), ((int) rectF.top) - gl.M(1.33f), gl.M(1.33f) + ((int) rectF.right), gl.M(46.67f) + ((int) rectF.top));
            k05Var.y = i12;
            k05Var.draw(canvas2);
        }
        canvas2.restore();
    }

    public final void c(Canvas canvas) {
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
        w4b w4bVar = this.G;
        w4bVar.g(rectF2);
        w4bVar.d();
        w4bVar.a(canvas, ctb.p1(0.7f, -1));
        this.C.c(rectF2.left + gl.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof rl1) {
            ((rl1) view).U();
        } else {
            view.invalidate();
        }
    }

    public final float d() {
        return this.T.f;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        int action;
        boolean z2;
        boolean contains = this.D.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        if (this.U != null && this.z && !contains) {
            if (this.K.contains(motionEvent.getX() - f, motionEvent.getY() - f2)) {
                z = true;
                boolean contains2 = this.n.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
                action = motionEvent.getAction();
                h51 h51Var = this.J;
                h51 h51Var2 = this.H;
                h51 h51Var3 = this.I;
                if (action != 0) {
                    h51Var3.c((!contains2 || contains || z) ? false : true);
                    h51Var2.c(contains);
                    h51Var.c(z);
                } else if (motionEvent.getAction() == 2) {
                    if (h51Var2.i && !contains) {
                        h51Var2.c(false);
                    } else if (h51Var.i && !z) {
                        h51Var.c(false);
                    } else if (h51Var3.i && !contains2) {
                        h51Var3.c(false);
                    }
                } else {
                    if (motionEvent.getAction() == 1 && h51Var.i) {
                        h51Var.c(false);
                        this.U.run();
                        return true;
                    }
                    if (motionEvent.getAction() == 1 && ((z2 = h51Var2.i) || h51Var3.i)) {
                        py4 py4Var = this.V;
                        if (py4Var != null) {
                            if (z2) {
                                py4Var.run();
                            }
                        } else if (this.L) {
                            e S = LaunchActivity.S();
                            if (S != null) {
                                et2.u(null, 2131743527, p31.b0(S), R.raw.fire_on, 36);
                            }
                        } else {
                            wza wzaVar = new wza(this.b.getContext(), this.a, a87.B0(this.R.k), this.c, null);
                            wzaVar.g2(this.R, null);
                            wzaVar.show();
                        }
                        h51Var2.c(false);
                        h51Var3.c(false);
                        return true;
                    }
                    if (motionEvent.getAction() == 3 && (h51Var2.i || h51Var3.i || h51Var.i)) {
                        h51Var2.c(false);
                        h51Var3.c(false);
                        h51Var.c(false);
                        return true;
                    }
                }
                return !h51Var2.i || h51Var3.i || h51Var.i;
            }
        }
        z = false;
        boolean contains22 = this.n.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        action = motionEvent.getAction();
        h51 h51Var4 = this.J;
        h51 h51Var22 = this.H;
        h51 h51Var32 = this.I;
        if (action != 0) {
        }
        if (h51Var22.i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(a87 a87Var, boolean z) {
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique;
        boolean z2;
        tl tlVar;
        ImageReceiver imageReceiver;
        TLRPC.Message message;
        this.N = false;
        this.R = a87Var;
        if (a87Var != null && (message = a87Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                if (tL_messageActionStarGiftUnique != null || tL_messageActionStarGiftUnique.refunded || !(tL_messageActionStarGiftUnique.gift instanceof TL_stars.TL_starGiftUnique)) {
                    tL_messageActionStarGiftUnique = null;
                }
                z2 = this.S;
                tlVar = this.e;
                imageReceiver = this.d;
                if (z2 && tL_messageActionStarGiftUnique != null && this.Q == null) {
                    imageReceiver.I();
                    tlVar.a();
                    this.y.d.I();
                }
                this.Q = tL_messageActionStarGiftUnique;
                this.p = a87Var == null && a87Var.j2;
                if (tL_messageActionStarGiftUnique == null) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    this.k = (TL_stars.starGiftAttributeBackdrop) i2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    this.l = (TL_stars.starGiftAttributePattern) i2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeModel stargiftattributemodel = this.m;
                    this.m = (TL_stars.starGiftAttributeModel) i2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
                    this.h = null;
                    this.f.setShader(null);
                    TL_stars.starGiftAttributePattern stargiftattributepattern = this.l;
                    if (stargiftattributepattern != null) {
                        tlVar.i(stargiftattributepattern.document, z);
                    } else {
                        tlVar.g(null, z);
                    }
                    TL_stars.starGiftAttributeModel stargiftattributemodel2 = this.m;
                    if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
                        if (this.p) {
                            imageReceiver.v0 = true;
                            imageReceiver.u0 = true;
                            imageReceiver.M(1);
                        } else {
                            imageReceiver.N(0);
                            imageReceiver.e();
                            imageReceiver.M(0);
                        }
                        l4b.d1(imageReceiver, this.m.document, nr7.u1);
                    }
                    boolean z3 = tL_starGiftUnique.burned;
                    this.L = z3;
                    k05 k05Var = this.j;
                    if (z3) {
                        k05Var.f(ctb.v0(ctb.q7, this.c));
                        this.M = aub.b;
                        k05Var.h(11, ve6.M0(2131749831, null), true);
                    } else {
                        k05Var.e(this.k, true, false);
                        k05Var.h(11, ve6.M0(2131749832, null), true);
                    }
                    if (this.p) {
                        this.O = gl.M(200.0f);
                    } else {
                        this.O = m00.y(64.0f, (gl.q.y - a.getCurrentActionBarHeight()) - gl.m, (int) (gl.P1() ? gl.Q0() * 0.6f : (gl.q.x * 0.62f) - gl.M(34.0f)));
                        if (!gl.P1()) {
                            this.O = (int) (this.O * 1.2f);
                        }
                        this.O -= gl.M(8.0f);
                    }
                    g(a87Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    aa4 aa4Var = this.T;
                    if (!z) {
                        aa4Var.c(this.O);
                        return;
                    }
                    int round = Math.round(aa4Var.h ? aa4Var.g : aa4Var.f);
                    int i = this.O;
                    if (round != i) {
                        aa4Var.a(i);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        tL_messageActionStarGiftUnique = null;
        if (tL_messageActionStarGiftUnique != null) {
        }
        tL_messageActionStarGiftUnique = null;
        z2 = this.S;
        tlVar = this.e;
        imageReceiver = this.d;
        if (z2) {
            imageReceiver.I();
            tlVar.a();
            this.y.d.I();
        }
        this.Q = tL_messageActionStarGiftUnique;
        this.p = a87Var == null && a87Var.j2;
        if (tL_messageActionStarGiftUnique == null) {
        }
    }

    public final void g(a87 a87Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        spb spbVar;
        float f;
        spb spbVar2;
        int i;
        int M;
        float f2 = this.O;
        boolean O3 = a87Var.O3();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i2 = this.a;
        long e = z == O3 ? bgc.h(i2).e() : a87.B0(a87Var.k);
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            e = bh3.n(peer);
        }
        String s = bh3.s(e);
        float M2 = gl.M(10.0f) + 0.0f + gl.M(110.0f) + gl.M(9.33f);
        if (this.p) {
            spbVar = new spb(tL_starGiftUnique.title, 14.0f, gl.o());
            this.r = spbVar;
        } else if (tL_messageActionStarGiftUnique.peer != null || ogc.C(a87.B0(a87Var.k))) {
            spbVar = new spb(ve6.M0(2131749829, null), 14.0f, gl.o());
            this.r = spbVar;
        } else if (a87.B0(a87Var.k) != bgc.h(i2).e()) {
            spb spbVar3 = new spb(ve6.a0(null, null, 2131749830, s), 14.0f, gl.o());
            this.r = spbVar3;
            spbVar = spbVar3;
        } else if (tL_starGiftUnique.crafted) {
            spbVar = new spb(ve6.M0(2131750414, null), 14.0f, gl.o());
            this.r = spbVar;
        } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
            spbVar = new spb(ve6.M0(2131750401, null), 14.0f, gl.o());
            this.r = spbVar;
        } else {
            spbVar = new spb(ve6.M0(2131750379, null), 14.0f, gl.o());
            this.r = spbVar;
        }
        this.q = (spbVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + gl.M(3.0f);
        if (this.p) {
            f = 2.0f;
            spbVar2 = new spb(ve6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, gl.o());
            this.t = spbVar2;
            i = i2;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i2;
            spbVar2 = new spb(sw6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = spbVar2;
        }
        this.s = (spbVar2.h() / f) + h;
        float h2 = this.t.h() + h + gl.M(this.p ? 14.0f : 11.0f);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGiftUnique.message;
        xy4 xy4Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = xy4Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            a87.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable A5 = a87.A5(zw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            TLObject b2 = tL_messageActionStarGiftUnique.name_hidden ? null : tL_messageActionStarGiftUnique.from_id != null ? fg7.s1(i).b2(bh3.n(tL_messageActionStarGiftUnique.from_id)) : fg7.s1(i).b2(a87Var.Z0());
            this.z = true;
            xy4Var.c(b2);
            xy4Var.m = A5;
            xy4Var.s = -1;
            xy4Var.b(((int) f2) - gl.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = xy4Var.n;
                if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                    this.N = true;
                    this.O = (int) ((Math.min(0.4f, ((xy4Var.n != null ? r4.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                    g(a87Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float M3 = h2 + gl.M(4.0f);
            this.x = M3;
            h2 = M3 + xy4Var.u + gl.M(3.0f);
        } else {
            this.z = false;
            xy4Var.c(null);
            xy4Var.m = null;
            xy4Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    h2 += gl.M(6.0f);
                }
                xza xzaVar = new xza(h2, ve6.M0(2131750340, null), this.m.name);
                arrayList.add(xzaVar);
                float f3 = f2 * 0.5f;
                spb spbVar4 = xzaVar.b;
                spbVar4.p = f3;
                this.u = Math.max(this.u, spbVar4.c);
                spb spbVar5 = xzaVar.c;
                spbVar5.p = f3;
                this.v = Math.max(this.v, spbVar5.c);
                h2 += xzaVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    h2 += gl.M(6.0f);
                }
                xza xzaVar2 = new xza(h2, ve6.M0(2131750341, null), this.k.name);
                arrayList.add(xzaVar2);
                float f4 = f2 * 0.5f;
                spb spbVar6 = xzaVar2.b;
                spbVar6.p = f4;
                this.u = Math.max(this.u, spbVar6.c);
                spb spbVar7 = xzaVar2.c;
                spbVar7.p = f4;
                this.v = Math.max(this.v, spbVar7.c);
                h2 = xzaVar2.a() + h2;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    h2 += gl.M(6.0f);
                }
                xza xzaVar3 = new xza(h2, ve6.M0(2131750333, null), this.l.name);
                arrayList.add(xzaVar3);
                float f5 = f2 * 0.5f;
                spb spbVar8 = xzaVar3.b;
                spbVar8.p = f5;
                this.u = Math.max(this.u, spbVar8.c);
                spb spbVar9 = xzaVar3.c;
                spbVar9.p = f5;
                this.v = Math.max(this.v, spbVar9.c);
                h2 += xzaVar3.a();
            }
        }
        float M4 = h2 + gl.M(11.66f);
        if (this.p) {
            M = gl.M(10.0f);
        } else {
            this.A = M4;
            this.C = new spb(ve6.M0(2131749826, null), 14.0f, gl.o());
            float M5 = gl.M(30.0f);
            this.B = M5;
            M4 += M5;
            M = gl.M(11.0f);
        }
        this.P = (int) (M4 + M);
    }

    public final void h(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        float f = this.O;
        float M = gl.M(10.0f) + 0.0f + gl.M(110.0f) + gl.M(9.33f);
        spb spbVar = new spb(ve6.a0(null, null, 2131749830, bh3.s(j)), 14.0f, gl.o());
        this.r = spbVar;
        this.q = (spbVar.h() / 2.0f) + M;
        float h = this.r.h() + M + gl.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        spb spbVar2 = new spb(sw6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = spbVar2;
        this.s = (spbVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + gl.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        xy4 xy4Var = this.y;
        TextPaint textPaint = xy4Var.c;
        if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ve6.M0(2131749685, null));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder.length(), 33);
            spanned = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
            a87.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = a87.A5(zw3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        }
        TLObject b2 = j != 0 ? fg7.s1(this.a).b2(j) : null;
        this.z = true;
        xy4Var.c(b2);
        xy4Var.m = spanned;
        xy4Var.s = -1;
        xy4Var.b(((int) f) - gl.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = xy4Var.n;
            if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                this.N = true;
                this.O = (int) ((Math.min(0.4f, ((xy4Var.n != null ? r5.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                h(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + gl.M(4.0f);
        this.x = M2;
        float M3 = M2 + xy4Var.u + gl.M(3.0f) + gl.M(11.66f);
        this.A = M3;
        this.C = new spb(str, 14.0f, gl.o());
        float M4 = gl.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + gl.M(11.0f));
    }
}
