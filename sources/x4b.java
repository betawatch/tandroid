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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class x4b implements q8 {
    public float A;
    public float B;
    public xub C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final x9b G;
    public final e61 H;
    public final e61 I;
    public final e61 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public TLRPC.TL_messageActionStarGiftUnique Q;
    public db7 R;
    public boolean S;
    public final rb4 T;
    public w15 U;
    public w15 V;
    public final int a;
    public final View b;
    public final cyb c;
    public final ImageReceiver d;
    public final om e;
    public int g;
    public RadialGradient h;
    public final p35 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public xub r;
    public float s;
    public xub t;
    public float u;
    public float v;
    public float x;
    public final e25 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public x4b(int i, cyb cybVar, View view) {
        e25 e25Var = new e25();
        this.y = e25Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new x9b(1, 25);
        this.K = new RectF();
        this.T = new rb4(0, new ppa(this, (byte) 6), f73.h, 320L);
        this.a = i;
        this.b = view;
        this.c = cybVar;
        this.j = new p35(view, 1.0f);
        this.H = new e61(view);
        this.I = new e61(view);
        this.J = new e61(view);
        this.d = new ImageReceiver(view);
        this.e = new om(bm.M(28.0f), view);
        e25Var.r = view;
        e25Var.d.p0(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(db7 db7Var, boolean z) {
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique;
        boolean z2;
        om omVar;
        ImageReceiver imageReceiver;
        TLRPC.Message message;
        this.N = false;
        this.R = db7Var;
        if (db7Var != null && (message = db7Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                if (tL_messageActionStarGiftUnique != null || tL_messageActionStarGiftUnique.refunded || !(tL_messageActionStarGiftUnique.gift instanceof TL_stars.TL_starGiftUnique)) {
                    tL_messageActionStarGiftUnique = null;
                }
                z2 = this.S;
                omVar = this.e;
                imageReceiver = this.d;
                if (z2 && tL_messageActionStarGiftUnique != null && this.Q == null) {
                    imageReceiver.I();
                    omVar.a();
                    this.y.d.I();
                }
                this.Q = tL_messageActionStarGiftUnique;
                this.p = db7Var == null && db7Var.j2;
                if (tL_messageActionStarGiftUnique == null) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    this.k = (TL_stars.starGiftAttributeBackdrop) g7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    this.l = (TL_stars.starGiftAttributePattern) g7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeModel stargiftattributemodel = this.m;
                    this.m = (TL_stars.starGiftAttributeModel) g7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
                    this.h = null;
                    this.f.setShader(null);
                    TL_stars.starGiftAttributePattern stargiftattributepattern = this.l;
                    if (stargiftattributepattern != null) {
                        omVar.i(stargiftattributepattern.document, z);
                    } else {
                        omVar.g(null, z);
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
                        m9b.f1(imageReceiver, this.m.document, uv7.u1);
                    }
                    boolean z3 = tL_starGiftUnique.burned;
                    this.L = z3;
                    p35 p35Var = this.j;
                    if (z3) {
                        p35Var.f(gyb.u0(gyb.k7, this.c));
                        this.M = izb.b;
                        p35Var.h(11, ki6.M0(2131749830, null), true);
                    } else {
                        p35Var.e(this.k, true, false);
                        p35Var.h(11, ki6.M0(2131749831, null), true);
                    }
                    if (this.p) {
                        this.O = bm.M(200.0f);
                    } else {
                        this.O = o40.z(64.0f, (bm.q.y - a.getCurrentActionBarHeight()) - bm.m, (int) (bm.R1() ? bm.R0() * 0.6f : (bm.q.x * 0.62f) - bm.M(34.0f)));
                        if (!bm.R1()) {
                            this.O = (int) (this.O * 1.2f);
                        }
                        this.O -= bm.M(8.0f);
                    }
                    l(db7Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    rb4 rb4Var = this.T;
                    if (!z) {
                        rb4Var.c(this.O);
                        return;
                    }
                    int round = Math.round(rb4Var.h ? rb4Var.g : rb4Var.f);
                    int i = this.O;
                    if (round != i) {
                        rb4Var.a(i);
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
        omVar = this.e;
        imageReceiver = this.d;
        if (z2) {
            imageReceiver.I();
            omVar.a();
            this.y.d.I();
        }
        this.Q = tL_messageActionStarGiftUnique;
        this.p = db7Var == null && db7Var.j2;
        if (tL_messageActionStarGiftUnique == null) {
        }
    }

    @Override // q8
    public final void b(Canvas canvas) {
        boolean z = this.L;
        p35 p35Var = this.j;
        if (z && p35Var != null) {
            int i = this.M;
            int i2 = izb.b;
            if (i != i2) {
                this.M = i2;
                try {
                    p35Var.f(gyb.u0(gyb.k7, this.c));
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
        }
        rb4 rb4Var = this.T;
        float f = rb4Var.f;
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
        this.o.addRoundRect(rectF, bm.M(14.0f), bm.M(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, bm.M(65.0f));
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = this.k;
        om omVar = this.e;
        if (stargiftattributebackdrop2 != null) {
            omVar.k(Integer.valueOf(stargiftattributebackdrop2.pattern_color | (-16777216)));
        }
        r0b.a(canvas, 1, omVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        float M = bm.M(10.0f);
        float M2 = bm.M(110.0f);
        float M3 = bm.M(110.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.i0(f2 - (bm.M(110.0f) / 2.0f), M, M2, M3);
        imageReceiver.h(canvas, null);
        int p1 = gyb.p1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            p1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = p1;
        this.r.p = rb4Var.f - bm.M(12.0f);
        xub xubVar = this.r;
        xubVar.c(f2 - (xubVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = rb4Var.f - bm.M(12.0f);
        xub xubVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        xubVar2.c(f2 - (xubVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            e25 e25Var = this.y;
            int i5 = e25Var.t;
            int i6 = e25Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            e25Var.setBounds(i7, i8, i9, i8 + i6);
            float f4 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f4, i9, i6 + f4);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            e25Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f5 = 9.0f;
            float M4 = this.u + bm.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                w4b w4bVar = (w4b) arrayList.get(i10);
                xub xubVar3 = w4bVar.b;
                float f6 = f2 - (M4 / 2.0f);
                xubVar3.c((f6 + this.u) - xubVar3.c, w4bVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                w4bVar.c.c(f6 + this.u + bm.M(r19), w4bVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f5 = f5;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float A = zu2.A(this.C.c, bm.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float f8 = jo4.f(this.C.c, bm.M(30.0f), 2.0f, f2);
            float f9 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(A, f7, f8, f9);
            this.E.rewind();
            Path path = this.E;
            float f10 = this.B / 2.0f;
            path.addRoundRect(rectF3, f10, f10, Path.Direction.CW);
            int p12 = gyb.p1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(p12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            p35Var.setBounds(((int) rectF.right) - bm.M(46.67f), ((int) rectF.top) - bm.M(1.33f), bm.M(1.33f) + ((int) rectF.right), bm.M(46.67f) + ((int) rectF.top));
            p35Var.y = i12;
            p35Var.draw(canvas2);
        }
        canvas2.restore();
    }

    @Override // q8
    public final void c() {
        this.S = false;
        this.d.K();
        this.e.b();
        e25 e25Var = this.y;
        e25Var.d.K();
        bn.release((View) null, e25Var.q);
        e25Var.q = null;
    }

    @Override // q8
    public final void d(RectF rectF) {
        rectF.set(-bm.M(4.0f), -bm.M(4.0f), this.T.f + bm.M(4.0f), this.P + bm.M(4.0f));
    }

    @Override // q8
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
        x9b x9bVar = this.G;
        x9bVar.g(rectF2);
        x9bVar.d();
        x9bVar.a(canvas, gyb.p1(0.7f, -1));
        this.C.c(rectF2.left + bm.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof lm1) {
            ((lm1) view).Y();
        } else {
            view.invalidate();
        }
    }

    @Override // q8
    public final float f(int i) {
        return this.p ? bm.M(4.0f) : bm.M(16.0f) + i;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    @Override // q8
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
                e61 e61Var = this.J;
                e61 e61Var2 = this.H;
                e61 e61Var3 = this.I;
                if (action != 0) {
                    e61Var3.c((!contains2 || contains || z) ? false : true);
                    e61Var2.c(contains);
                    e61Var.c(z);
                } else if (motionEvent.getAction() == 2) {
                    if (e61Var2.i && !contains) {
                        e61Var2.c(false);
                    } else if (e61Var.i && !z) {
                        e61Var.c(false);
                    } else if (e61Var3.i && !contains2) {
                        e61Var3.c(false);
                    }
                } else {
                    if (motionEvent.getAction() == 1 && e61Var.i) {
                        e61Var.c(false);
                        this.U.run();
                        return true;
                    }
                    if (motionEvent.getAction() == 1 && ((z2 = e61Var2.i) || e61Var3.i)) {
                        w15 w15Var = this.V;
                        if (w15Var != null) {
                            if (z2) {
                                w15Var.run();
                            }
                        } else if (this.L) {
                            e S = LaunchActivity.S();
                            if (S != null) {
                                zu2.u(null, 2131743438, m41.b0(S), R.raw.fire_on, 36);
                            }
                        } else {
                            v4b v4bVar = new v4b(this.b.getContext(), this.a, db7.B0(this.R.k), this.c, null);
                            v4bVar.h2(this.R, null);
                            v4bVar.show();
                        }
                        e61Var2.c(false);
                        e61Var3.c(false);
                        return true;
                    }
                    if (motionEvent.getAction() == 3 && (e61Var2.i || e61Var3.i || e61Var.i)) {
                        e61Var2.c(false);
                        e61Var3.c(false);
                        e61Var.c(false);
                        return true;
                    }
                }
                return !e61Var2.i || e61Var3.i || e61Var.i;
            }
        }
        z = false;
        boolean contains22 = this.n.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        action = motionEvent.getAction();
        e61 e61Var4 = this.J;
        e61 e61Var22 = this.H;
        e61 e61Var32 = this.I;
        if (action != 0) {
        }
        if (e61Var22.i) {
        }
    }

    @Override // q8
    public final float getHeight() {
        return this.P;
    }

    @Override // q8
    public final float getWidth() {
        return this.T.f;
    }

    @Override // q8
    public final void h() {
        this.S = true;
        if (this.Q != null) {
            this.d.I();
            this.e.a();
            this.y.d.I();
        }
    }

    @Override // q8
    public final boolean i() {
        return false;
    }

    @Override // q8
    public final int j() {
        return bm.M(this.p ? 4.0f : 8.0f);
    }

    @Override // q8
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), paint);
    }

    public final void l(db7 db7Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        xub xubVar;
        float f;
        xub xubVar2;
        int i;
        int M;
        float f2 = this.O;
        boolean Q3 = db7Var.Q3();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i2 = this.a;
        long e = z == Q3 ? ilc.h(i2).e() : db7.B0(db7Var.k);
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            e = si3.n(peer);
        }
        String s = si3.s(e);
        float M2 = bm.M(10.0f) + 0.0f + bm.M(110.0f) + bm.M(9.33f);
        if (this.p) {
            xubVar = new xub(tL_starGiftUnique.title, 14.0f, bm.o());
            this.r = xubVar;
        } else if (tL_messageActionStarGiftUnique.peer != null || wlc.C(db7.B0(db7Var.k))) {
            xubVar = new xub(ki6.M0(2131749828, null), 14.0f, bm.o());
            this.r = xubVar;
        } else if (db7.B0(db7Var.k) != ilc.h(i2).e()) {
            xub xubVar3 = new xub(ki6.a0(null, null, 2131749829, s), 14.0f, bm.o());
            this.r = xubVar3;
            xubVar = xubVar3;
        } else if (tL_starGiftUnique.crafted) {
            xubVar = new xub(ki6.M0(2131750412, null), 14.0f, bm.o());
            this.r = xubVar;
        } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
            xubVar = new xub(ki6.M0(2131750399, null), 14.0f, bm.o());
            this.r = xubVar;
        } else {
            xubVar = new xub(ki6.M0(2131750377, null), 14.0f, bm.o());
            this.r = xubVar;
        }
        this.q = (xubVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + bm.M(3.0f);
        if (this.p) {
            f = 2.0f;
            xubVar2 = new xub(ki6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, bm.o());
            this.t = xubVar2;
            i = i2;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i2;
            xubVar2 = new xub(g37.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = xubVar2;
        }
        this.s = (xubVar2.h() / f) + h;
        float h2 = this.t.h() + h + bm.M(this.p ? 14.0f : 11.0f);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGiftUnique.message;
        e25 e25Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = e25Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            db7.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable E5 = db7.E5(ry3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            TLObject b2 = tL_messageActionStarGiftUnique.name_hidden ? null : tL_messageActionStarGiftUnique.from_id != null ? oj7.s1(i).b2(si3.n(tL_messageActionStarGiftUnique.from_id)) : oj7.s1(i).b2(db7Var.a1());
            this.z = true;
            e25Var.c(b2);
            e25Var.m = E5;
            e25Var.s = -1;
            e25Var.b(((int) f2) - bm.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = e25Var.n;
                if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                    this.N = true;
                    this.O = (int) ((Math.min(0.4f, ((e25Var.n != null ? r4.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                    l(db7Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float M3 = h2 + bm.M(4.0f);
            this.x = M3;
            h2 = M3 + e25Var.u + bm.M(3.0f);
        } else {
            this.z = false;
            e25Var.c(null);
            e25Var.m = null;
            e25Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    h2 += bm.M(6.0f);
                }
                w4b w4bVar = new w4b(h2, ki6.M0(2131750338, null), this.m.name);
                arrayList.add(w4bVar);
                float f3 = f2 * 0.5f;
                xub xubVar4 = w4bVar.b;
                xubVar4.p = f3;
                this.u = Math.max(this.u, xubVar4.c);
                xub xubVar5 = w4bVar.c;
                xubVar5.p = f3;
                this.v = Math.max(this.v, xubVar5.c);
                h2 += w4bVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    h2 += bm.M(6.0f);
                }
                w4b w4bVar2 = new w4b(h2, ki6.M0(2131750339, null), this.k.name);
                arrayList.add(w4bVar2);
                float f4 = f2 * 0.5f;
                xub xubVar6 = w4bVar2.b;
                xubVar6.p = f4;
                this.u = Math.max(this.u, xubVar6.c);
                xub xubVar7 = w4bVar2.c;
                xubVar7.p = f4;
                this.v = Math.max(this.v, xubVar7.c);
                h2 = w4bVar2.a() + h2;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    h2 += bm.M(6.0f);
                }
                w4b w4bVar3 = new w4b(h2, ki6.M0(2131750331, null), this.l.name);
                arrayList.add(w4bVar3);
                float f5 = f2 * 0.5f;
                xub xubVar8 = w4bVar3.b;
                xubVar8.p = f5;
                this.u = Math.max(this.u, xubVar8.c);
                xub xubVar9 = w4bVar3.c;
                xubVar9.p = f5;
                this.v = Math.max(this.v, xubVar9.c);
                h2 += w4bVar3.a();
            }
        }
        float M4 = h2 + bm.M(11.66f);
        if (this.p) {
            M = bm.M(10.0f);
        } else {
            this.A = M4;
            this.C = new xub(ki6.M0(2131749825, null), 14.0f, bm.o());
            float M5 = bm.M(30.0f);
            this.B = M5;
            M4 += M5;
            M = bm.M(11.0f);
        }
        this.P = (int) (M4 + M);
    }

    public final void m(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        float f = this.O;
        float M = bm.M(10.0f) + 0.0f + bm.M(110.0f) + bm.M(9.33f);
        xub xubVar = new xub(ki6.a0(null, null, 2131749829, si3.s(j)), 14.0f, bm.o());
        this.r = xubVar;
        this.q = (xubVar.h() / 2.0f) + M;
        float h = this.r.h() + M + bm.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        xub xubVar2 = new xub(g37.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = xubVar2;
        this.s = (xubVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + bm.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        e25 e25Var = this.y;
        TextPaint textPaint = e25Var.c;
        if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131749663, null));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder.length(), 33);
            spanned = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
            db7.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = db7.E5(ry3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        }
        TLObject b2 = j != 0 ? oj7.s1(this.a).b2(j) : null;
        this.z = true;
        e25Var.c(b2);
        e25Var.m = spanned;
        e25Var.s = -1;
        e25Var.b(((int) f) - bm.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = e25Var.n;
            if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                this.N = true;
                this.O = (int) ((Math.min(0.4f, ((e25Var.n != null ? r5.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                m(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + bm.M(4.0f);
        this.x = M2;
        float M3 = M2 + e25Var.u + bm.M(3.0f) + bm.M(11.66f);
        this.A = M3;
        this.C = new xub(str, 14.0f, bm.o());
        float M4 = bm.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + bm.M(11.0f));
    }
}
