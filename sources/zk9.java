// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zk9 implements ote, dqe {
    public static Paint X;
    public final AtomicReference H;
    public ln I;
    public final n76 J;
    public n76 K;
    public ec6 L;
    public u76 M;
    public vf9 N;
    public boolean O;
    public wna P;
    public CharacterStyle Q;
    public int R;
    public int S;
    public pn T;
    public zj9 U;
    public final RectF V;
    public View W;
    public final al9 a;
    public final StaticLayout b;
    public int c;
    public int d;
    public int e;
    public final int f;
    public final int h;
    public final int n;
    public boolean r;
    public final int s;
    public boolean w;
    public final ArrayList x;
    public final Stack y;

    public zk9(al9 al9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        int i2;
        TextPaint textPaint;
        int i3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.H = new AtomicReference();
        this.V = new RectF();
        this.a = al9Var;
        TextPaint textPaint2 = al9Var.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z2 = true;
        boolean z3 = false;
        if (qm8.B(charSequence)) {
            for (xk9 xk9Var : (xk9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), xk9.class)) {
                int i4 = xk9Var.b & 15;
                if (i4 >= 1 && i4 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    xk9Var.a(textPaint3);
                    fontMetricsInt = textPaint3.getFontMetricsInt();
                    z = true;
                    break;
                }
            }
        }
        fontMetricsInt = fontMetricsInt2;
        z = false;
        CharSequence n = lw3.n(charSequence, fontMetricsInt, false, null, 0, z ? 0.85f : 1.0f, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((pn[]) spanned.getSpans(0, spanned.length(), pn.class)).length != 0 || ((iw3[]) spanned.getSpans(0, spanned.length(), iw3.class)).length != 0 || ((zj9[]) spanned.getSpans(0, spanned.length(), zj9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (pn pnVar : (pn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pn.class)) {
                    pnVar.setPreserveFontMetrics(true);
                }
                for (iw3 iw3Var : (iw3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), iw3.class)) {
                    iw3Var.e = true;
                }
                for (zj9 zj9Var : (zj9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), zj9.class)) {
                    if (zj9Var.a.a.s > 0) {
                        zj9Var.e = true;
                    }
                }
                int i5 = 0;
                while (i5 < spannableStringBuilder.length()) {
                    int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '\n', i5);
                    boolean z4 = indexOf >= 0 ? z2 : z3;
                    indexOf = z4 ? indexOf : spannableStringBuilder.length();
                    ke0 s = s(spannableStringBuilder, i5, indexOf, textPaint2);
                    int i6 = s.b;
                    if (i6 <= 0 || s.a * 100 < i6 * 70 || (i3 = s.c) <= 0) {
                        textPaint = textPaint2;
                    } else {
                        pn[] pnVarArr = (pn[]) spannableStringBuilder.getSpans(i5, indexOf, pn.class);
                        int length = pnVarArr.length;
                        int i7 = 0;
                        while (i7 < length) {
                            pn pnVar2 = pnVarArr[i7];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(pnVar2);
                            if (spanStart >= i5 && spanStart < indexOf) {
                                pnVar2.setMinimumLineHeight(i3);
                            }
                            i7++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (iw3 iw3Var2 : (iw3[]) spannableStringBuilder.getSpans(i5, indexOf, iw3.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(iw3Var2);
                            if (spanStart2 >= i5 && spanStart2 < indexOf) {
                                iw3Var2.f = i3;
                            }
                        }
                        zj9[] zj9VarArr = (zj9[]) spannableStringBuilder.getSpans(i5, indexOf, zj9.class);
                        int length2 = zj9VarArr.length;
                        int i8 = 0;
                        while (i8 < length2) {
                            zj9 zj9Var2 = zj9VarArr[i8];
                            int spanStart3 = spannableStringBuilder.getSpanStart(zj9Var2);
                            zj9[] zj9VarArr2 = zj9VarArr;
                            if (zj9Var2.a.a.s > 0 && spanStart3 >= i5 && spanStart3 < indexOf) {
                                zj9Var2.f = i3;
                            }
                            i8++;
                            zj9VarArr = zj9VarArr2;
                        }
                    }
                    if (!z4) {
                        break;
                    }
                    i5 = indexOf + 1;
                    textPaint2 = textPaint;
                    z2 = true;
                    z3 = false;
                }
                n = spannableStringBuilder;
            }
        }
        int d = gqg.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            zj9[] zj9VarArr3 = (zj9[]) spanned2.getSpans(0, n.length(), zj9.class);
            if (zj9VarArr3.length > 0) {
                Arrays.sort(zj9VarArr3, new yn(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = zj9VarArr3.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length3) {
                        this.s = gqg.d(spannableStringBuilder2);
                        break;
                    }
                    zj9 zj9Var3 = zj9VarArr3[i9];
                    int spanStart4 = spanned2.getSpanStart(zj9Var3);
                    int spanEnd = spanned2.getSpanEnd(zj9Var3);
                    if (spanStart4 < 0 || spanEnd <= spanStart4) {
                        break;
                    }
                    zk9 zk9Var = zj9Var3.a.a;
                    if (zk9Var.s == 0) {
                        break;
                    }
                    spannableStringBuilder2.replace(spanStart4, spanEnd, zk9Var.b.getText());
                    i9++;
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (xk9 xk9Var2 : (xk9[]) ((Spanned) n).getSpans(0, n.length(), xk9.class)) {
                if ((xk9Var2.b & 15) == 14) {
                    xk9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            xk9[] xk9VarArr = (xk9[]) ((Spanned) n).getSpans(0, n.length(), xk9.class);
            int length4 = xk9VarArr.length;
            for (int i10 = 0; i10 < length4 && (xk9VarArr[i10].b & 15) == 0; i10++) {
            }
        }
        this.b = n57.v5(n, al9Var.w, i, f, 0.0f, false, alignment, false);
        this.f = i;
        this.h = 0;
        for (int i11 = 0; i11 < this.b.getLineCount(); i11++) {
            this.f = Math.min(this.f, (int) Math.floor(this.b.getLineLeft(i11)));
            this.h = Math.max(this.h, (int) Math.ceil(this.b.getLineRight(i11)));
        }
        this.n = 0;
        if (this.b.getLineCount() > 0) {
            StaticLayout staticLayout = this.b;
            this.n = (int) Math.ceil(staticLayout.getLineRight(staticLayout.getLineCount() - 1));
        }
        n76 n76Var = null;
        wna.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (xk9 xk9Var3 : (xk9[]) spanned3.getSpans(0, spanned3.length(), xk9.class)) {
                int i12 = xk9Var3.b;
                if (TLObject.hasFlag(i12, TLObject.FLAG_13)) {
                    int spanStart5 = spanned3.getSpanStart(xk9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(xk9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (n76Var == null) {
                            n76Var = new n76(true);
                            i2 = 0;
                            n76Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        n76Var.d(this.b, spanStart5, 0.0f);
                        int M = TLObject.hasFlag(i12, TLObject.FLAG_12) ? -pm.M(6.0f) : TLObject.hasFlag(i12, 2048) ? pm.M(2.0f) : i2;
                        n76Var.o = M != 0 ? M + pm.M(M > 0 ? 5.0f : -2.0f) : i2;
                        this.b.getSelectionPath(spanStart5, spanEnd2, n76Var);
                    }
                }
            }
            if (n76Var != null) {
                n76Var.n = true;
                this.J = n76Var;
            }
        }
    }

    public static ke0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        zj9[] zj9VarArr;
        int i3;
        ke0 ke0Var = new ke0();
        int i4 = i2 - i;
        if (i4 > 0) {
            pn[] pnVarArr = (pn[]) spanned.getSpans(i, i2, pn.class);
            iw3[] iw3VarArr = (iw3[]) spanned.getSpans(i, i2, iw3.class);
            int[] iArr = (pnVarArr.length == 0 && iw3VarArr.length == 0) ? null : new int[i4];
            int length = pnVarArr.length;
            int i5 = 0;
            while (i5 < length) {
                int i6 = i5;
                pn pnVar = pnVarArr[i6];
                int spanStart = spanned.getSpanStart(pnVar);
                int min = Math.min(i2, spanned.getSpanEnd(pnVar));
                if (spanStart < i || spanStart >= i2 || min <= spanStart) {
                    i3 = i6;
                } else {
                    int i7 = spanStart - i;
                    iArr[i7] = Math.max(iArr[i7], min);
                    i3 = i6;
                    ke0Var.c = Math.max(ke0Var.c, pnVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                }
                i5 = i3 + 1;
            }
            for (iw3 iw3Var : iw3VarArr) {
                int spanStart2 = spanned.getSpanStart(iw3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(iw3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i8 = spanStart2 - i;
                    iArr[i8] = Math.max(iArr[i8], min2);
                    ke0Var.c = Math.max(ke0Var.c, iw3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            zj9[] zj9VarArr2 = (zj9[]) spanned.getSpans(i, i2, zj9.class);
            if (zj9VarArr2.length > 0) {
                zj9VarArr = null;
                for (zj9 zj9Var : zj9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(zj9Var);
                    if (zj9Var.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (zj9VarArr == null) {
                            zj9VarArr = new zj9[i4];
                        }
                        zj9VarArr[spanStart3 - i] = zj9Var;
                    }
                }
            } else {
                zj9VarArr = null;
            }
            if (iArr != null || zj9VarArr != null) {
                int i9 = i;
                while (i9 < i2) {
                    int i10 = i9 - i;
                    zj9 zj9Var2 = zj9VarArr == null ? null : zj9VarArr[i10];
                    if (zj9Var2 != null) {
                        xj9 xj9Var = zj9Var2.a;
                        zk9 zk9Var = xj9Var.a;
                        zk9 zk9Var2 = xj9Var.a;
                        if (zk9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) zk9Var2.b.getText();
                            ke0 s = s(spanned2, 0, spanned2.length(), zk9Var2.b.getPaint());
                            ke0Var.a += s.a;
                            ke0Var.b = Math.max(1, s.b) + ke0Var.b;
                            ke0Var.c = Math.max(ke0Var.c, s.c);
                            i9 = Math.min(i2, spanned.getSpanEnd(zj9Var2));
                        }
                    }
                    int i11 = iArr == null ? 0 : iArr[i10];
                    if (i11 > i9) {
                        ke0Var.a++;
                        ke0Var.b++;
                        i9 = i11;
                    } else {
                        int codePointAt = Character.codePointAt(spanned, i9);
                        if (!Character.isWhitespace(codePointAt)) {
                            ke0Var.b++;
                        }
                        i9 += Character.charCount(codePointAt);
                    }
                }
            }
        }
        return ke0Var;
    }

    @Override // ote
    public final Layout a() {
        return this.b;
    }

    @Override // dqe
    public final int b() {
        return this.s;
    }

    @Override // ote
    public final Rect c() {
        return null;
    }

    @Override // dqe
    public final void d(Canvas canvas, View view) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        al9 al9Var = this.a;
        boolean D = al9Var.D();
        TextPaint textPaint = al9Var.w;
        int u0 = eve.u0(D ? eve.Qc : eve.Pc, al9Var.D);
        textPaint.setColor(u0);
        textPaint.linkColor = eve.u0(al9Var.D() ? eve.Sc : eve.Rc, al9Var.D);
        n76 n76Var = this.J;
        if (n76Var != null) {
            if (X == null) {
                Paint paint = new Paint(1);
                X = paint;
                paint.setPathEffect(n76.c());
            }
            X.setColor((al9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(n76Var, X);
        }
        View view2 = view != null ? view : this.W;
        u76 u76Var = this.M;
        if (u76Var != null && u76Var.h(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.H;
        ArrayList arrayList = this.x;
        wna.g(view2, false, u0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        goa.a(canvas, staticLayout2);
        if (!al9Var.E()) {
            pn.drawAnimatedEmojis(canvas, this.b, this.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = al9Var.V;
        if (f > 0.0f) {
            n57 n57Var = al9Var.b;
            boolean z = al9Var.O || (n57Var != null && rd7.w1(al9Var.a).o4.E(n57Var));
            if (this.L == null) {
                ec6 ec6Var = new ec6();
                this.L = ec6Var;
                ec6Var.D = true;
                n76 n76Var2 = new n76(true);
                this.K = n76Var2;
                n76Var2.c = true;
                this.L.l(n76Var2);
                this.L.j(5.0f);
                this.L.b = -1L;
                this.K.reset();
                this.K.d(staticLayout2, 0, 0.0f);
                this.K.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.K);
                n76 n76Var3 = this.K;
                n76Var3.n = true;
                n76Var3.a();
                this.L.k();
            }
            ec6 ec6Var2 = this.L;
            if (z) {
                if (ec6Var2.d() || this.L.c()) {
                    ec6 ec6Var3 = this.L;
                    ec6Var3.b = -1L;
                    ec6Var3.c = -1L;
                }
            } else if (!ec6Var2.d() && !this.L.c()) {
                this.L.a();
            }
            int u02 = eve.u0(al9Var.D() ? eve.Sc : eve.Rc, al9Var.D);
            this.L.g(eve.q1(0.05f, u02), eve.q1(0.15f, u02), eve.q1(0.1f, u02), eve.q1(0.3f, u02));
            this.L.setAlpha((int) (f * 255.0f));
            this.L.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(zj9 zj9Var, float f, float f2) {
        float M = pm.M(8.0f);
        RectF rectF = zj9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            zj9 zj9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                zj9[] zj9VarArr = (zj9[]) spanned.getSpans(0, spanned.length(), zj9.class);
                if (zj9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(zj9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(zj9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i >= spanned.length()) {
                            zj9Var2 = zj9VarArr[0];
                            break;
                        }
                        if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                            break;
                        }
                        i++;
                    }
                }
            }
            if (zj9Var != zj9Var2 || !this.V.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    @Override // dqe
    public final void f(View view) {
        View view2 = this.W;
        if (view2 != view || view2 == null) {
            return;
        }
        this.W = null;
        pn.release((View) null, this.I);
        this.I = null;
        u76 u76Var = this.M;
        if (u76Var != null) {
            u76Var.c = null;
        }
        zj9[] p = p();
        if (p != null) {
            for (zj9 zj9Var : p) {
                View view3 = this.W;
                zj9Var.h = null;
                zj9Var.a.a.f(view3);
            }
        }
    }

    public final void g() {
        vf9 vf9Var = this.N;
        if (vf9Var != null) {
            pm.r(vf9Var);
            this.N = null;
        }
    }

    @Override // ote
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // ote
    public final int getRow() {
        return this.e;
    }

    @Override // ote
    public final CharSequence getText() {
        if (a() == null) {
            return null;
        }
        return a().getText();
    }

    @Override // ote
    public final int getX() {
        return this.c;
    }

    @Override // ote
    public final int getY() {
        return this.d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000f, code lost:
    
        r2 = ((android.text.style.URLSpan) r13).getURL();
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(CharacterStyle characterStyle, boolean z) {
        View view;
        String url;
        String substring;
        RecyclerView recyclerView;
        View view2;
        Context context;
        qrc qrcVar;
        if (characterStyle != null) {
            al9 al9Var = this.a;
            if (!z && (characterStyle instanceof URLSpan) && !(characterStyle instanceof dff) && url != null && url.startsWith("#")) {
                al9Var.getClass();
                if (url.startsWith("#")) {
                    try {
                        substring = URLDecoder.decode(url.substring(1), "UTF-8");
                    } catch (Exception unused) {
                        substring = url.substring(1);
                    }
                    if (!TextUtils.isEmpty(substring)) {
                        String lowerCase = substring.toLowerCase();
                        rrc rrcVar = (rrc) al9Var.k.get(lowerCase);
                        if (rrcVar != null) {
                            View view3 = al9Var.Q;
                            if (view3 != null && (context = view3.getContext()) != null && (qrcVar = rrcVar.text) != null && !(qrcVar instanceof fsc)) {
                                String str = rrcVar.name;
                                SpannableStringBuilder l = al9Var.l(t6g.d(rrcVar.text, "", str == null ? "" : str.toLowerCase()), 0);
                                ny0 g = s98.g(1, al9Var.D, context, true);
                                g.w0 = false;
                                g.x0 = false;
                                LinearLayout j = s98.j(context, 1);
                                TextView k = s98.k(context, 1, 16.0f);
                                k.setTypeface(pm.o());
                                k.setText(md6.M0(2131748834, null));
                                k.setGravity((md6.a0 ? 5 : 3) | 16);
                                int i = eve.d5;
                                fwe.X(k, i, al9Var.D);
                                k.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
                                j.addView(k, new LinearLayout.LayoutParams(-1, pm.M(48.0f)));
                                x76 x76Var = new x76(context, al9Var.D);
                                x76Var.setTextSize(1, yda.S0);
                                fwe.X(x76Var, i, al9Var.D);
                                fwe.G(x76Var, eve.e5, al9Var.D);
                                x76Var.setMovementMethod(LinkMovementMethod.getInstance());
                                x76Var.setPadding(pm.M(22.0f), 0, pm.M(22.0f), pm.M(16.0f));
                                x76Var.setText(l);
                                j.addView(x76Var, new LinearLayout.LayoutParams(-1, -2));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(j, f2i.c(-2.0f, -1));
                                g.Q = frameLayout;
                                g.show();
                                view2 = this.W;
                                if (view2 == null) {
                                    view2.playSoundEffect(0);
                                    return;
                                }
                                return;
                            }
                        } else {
                            Integer num = (Integer) al9Var.j.get(lowerCase);
                            if (num != null) {
                                int intValue = num.intValue();
                                if (al9Var.E != null && intValue >= 0 && intValue < al9Var.g.size()) {
                                    ViewParent parent = al9Var.E.getParent();
                                    while (true) {
                                        if (parent == null) {
                                            recyclerView = null;
                                            break;
                                        } else {
                                            if (parent instanceof RecyclerView) {
                                                recyclerView = (RecyclerView) parent;
                                                break;
                                            }
                                            parent = parent.getParent();
                                        }
                                    }
                                    if (recyclerView != null) {
                                        recyclerView.C0(0, (((al9Var.E.getTop() + al9Var.E.x0) + al9Var.r(intValue, null)) - recyclerView.getPaddingTop()) - pm.M(8.0f), null);
                                    }
                                }
                            }
                            view2 = this.W;
                            if (view2 == null) {
                            }
                        }
                    }
                }
            }
            CharacterStyle cffVar = ((characterStyle instanceof xk9) && TLObject.hasFlag(((xk9) characterStyle).b, 256)) ? new cff(this.b.getText(), this.R, this.S, al9Var.D() ? (byte) 1 : (byte) 0, null) : characterStyle;
            gb2 gb2Var = al9Var.F;
            nb2 nb2Var = al9Var.E;
            if (gb2Var != null && nb2Var != null) {
                View view4 = this.W;
                if (view4 != null && !z) {
                    view4.playSoundEffect(0);
                }
                gb2Var.d0(nb2Var, cffVar, z);
                return;
            }
            if (z || (view = this.W) == null || !(characterStyle instanceof ClickableSpan)) {
                return;
            }
            view.playSoundEffect(0);
            ((ClickableSpan) characterStyle).onClick(this.W);
        }
    }

    @Override // dqe
    public final void i(int i) {
        this.e = i;
    }

    @Override // dqe
    public final void j(int i) {
        this.d = i;
    }

    @Override // dqe
    public final void k(View view) {
        View view2 = this.W;
        if (view != view2) {
            if (view2 != null) {
                f(view2);
            }
            this.W = view;
            this.I = pn.update(0, view, this.a.v && !this.w, this.I, this.b);
            u76 u76Var = this.M;
            if (u76Var != null) {
                u76Var.c = this.W;
            }
            zj9[] p = p();
            if (p != null) {
                for (zj9 zj9Var : p) {
                    zj9Var.a(this.W);
                }
            }
        }
    }

    @Override // dqe
    public final void l(int i) {
        this.c = i;
    }

    public final void m(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        al9 al9Var = this.a;
        boolean D = al9Var.D();
        TextPaint textPaint = al9Var.w;
        int u0 = eve.u0(D ? eve.Qc : eve.Pc, al9Var.D);
        textPaint.setColor(u0);
        textPaint.linkColor = eve.u0(al9Var.D() ? eve.Sc : eve.Rc, al9Var.D);
        rj7.b(canvas, this.b, i, f, new xg((Object) this, (Object) this.W, u0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, pj9 pj9Var) {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return false;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        int spanStart = spanned.getSpanStart(characterStyle);
        int spanEnd = spanned.getSpanEnd(characterStyle);
        if (spanStart < 0 || spanEnd <= spanStart) {
            return false;
        }
        pj9Var.a = staticLayout;
        pj9Var.b = spanStart;
        pj9Var.c = spanEnd;
        pj9Var.d = staticLayout.getWidth();
        return true;
    }

    public final zj9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (zj9[]) spanned.getSpans(0, spanned.length(), zj9.class);
    }

    public final int q() {
        return Math.max(0, this.n - this.f);
    }

    public final int r() {
        return Math.max(0, this.h - this.f);
    }

    public final boolean t(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        xk9 xk9Var;
        xk9 xk9Var2;
        int spanEnd;
        xk9 xk9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        al9 al9Var = this.a;
        StaticLayout staticLayout = this.b;
        boolean z3 = true;
        int i = 0;
        if (actionMasked == 0) {
            this.P = null;
            this.Q = null;
            this.T = null;
            this.U = null;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                wna wnaVar = (wna) obj;
                if (wnaVar.getBounds().contains(n, y)) {
                    this.P = wnaVar;
                    return true;
                }
            }
            zj9[] p = p();
            if (p != null) {
                for (zj9 zj9Var : p) {
                    if (e(zj9Var, n, y)) {
                        xj9 xj9Var = zj9Var.a;
                        if (xj9Var.b) {
                            return true;
                        }
                        this.U = zj9Var;
                        this.O = false;
                        xj9Var.m(true);
                        View view = this.W;
                        if (view != null) {
                            view.invalidate();
                        }
                        u();
                        return true;
                    }
                }
            }
            if ((staticLayout.getText() instanceof Spannable) && y >= 0 && y < staticLayout.getHeight()) {
                int lineForVertical = staticLayout.getLineForVertical(y);
                float lineLeft = staticLayout.getLineLeft(lineForVertical);
                float lineWidth = staticLayout.getLineWidth(lineForVertical) + lineLeft;
                float f = n;
                if (f >= lineLeft && f <= lineWidth) {
                    int offsetForHorizontal = staticLayout.getOffsetForHorizontal(lineForVertical, f);
                    Spannable spannable = (Spannable) staticLayout.getText();
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                    if (clickableSpanArr != null && clickableSpanArr.length > 0) {
                        ClickableSpan clickableSpan = clickableSpanArr[0];
                        this.Q = clickableSpan;
                        this.R = spannable.getSpanStart(clickableSpan);
                        this.S = spannable.getSpanEnd(this.Q);
                        this.O = false;
                        y76 y76Var = new y76(this.Q, al9Var.D, f, y, 0);
                        n76 b = y76Var.b();
                        b.d(staticLayout, this.R, 0.0f);
                        staticLayout.getSelectionPath(this.R, this.S, b);
                        u76 u76Var = this.M;
                        if (u76Var == null) {
                            u76Var = new u76(this.W);
                            this.M = u76Var;
                        }
                        u76Var.a(y76Var, null);
                        View view2 = this.W;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    xk9[] xk9VarArr = (xk9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, xk9.class);
                    if (xk9VarArr != null) {
                        int length = xk9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            xk9Var = xk9VarArr[i3];
                            if (TLObject.hasFlag(xk9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    xk9Var = null;
                    if (xk9Var != null) {
                        int spanStart2 = spannable.getSpanStart(xk9Var);
                        int spanEnd2 = spannable.getSpanEnd(xk9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            xk9[] xk9VarArr2 = (xk9[]) spannable.getSpans(i4, i4, xk9.class);
                            int length2 = xk9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 >= length2) {
                                    xk9Var3 = null;
                                    break;
                                }
                                xk9Var3 = xk9VarArr2[i5];
                                if (TLObject.hasFlag(xk9Var3.b, 256)) {
                                    break;
                                }
                                i5++;
                            }
                            if (xk9Var3 == null || (spanStart = spannable.getSpanStart(xk9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            xk9[] xk9VarArr3 = (xk9[]) spannable.getSpans(spanEnd2, spanEnd2, xk9.class);
                            int length3 = xk9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= length3) {
                                    xk9Var2 = null;
                                    break;
                                }
                                xk9Var2 = xk9VarArr3[i6];
                                if (TLObject.hasFlag(xk9Var2.b, 256)) {
                                    break;
                                }
                                i6++;
                            }
                            if (xk9Var2 == null || (spanEnd = spannable.getSpanEnd(xk9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.Q = xk9Var;
                        this.R = spanStart2;
                        this.S = spanEnd2;
                        this.O = false;
                        y76 y76Var2 = new y76(xk9Var, al9Var.D, f, y, 0);
                        n76 b2 = y76Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        u76 u76Var2 = this.M;
                        if (u76Var2 == null) {
                            u76Var2 = new u76(this.W);
                            this.M = u76Var2;
                        }
                        u76Var2.a(y76Var2, null);
                        View view3 = this.W;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    pn[] pnVarArr = (pn[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, pn.class);
                    if (pnVarArr != null && pnVarArr.length > 0) {
                        this.T = pnVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        }
        if (actionMasked == 2) {
            zj9 zj9Var2 = this.U;
            if (zj9Var2 != null) {
                if (e(zj9Var2, n, y)) {
                    return true;
                }
                g();
                this.U.a.m(false);
                this.U = null;
                this.O = false;
                return true;
            }
        } else {
            if (actionMasked == 1) {
                if (this.U != null) {
                    g();
                    zj9 zj9Var3 = this.U;
                    this.U = null;
                    zj9Var3.a.m(false);
                    if (this.O) {
                        z = false;
                    } else {
                        View view4 = this.W;
                        if (view4 != null) {
                            view4.playSoundEffect(0);
                        }
                        nb2 nb2Var = al9Var.E;
                        gb2 gb2Var = al9Var.F;
                        if (nb2Var != null && gb2Var != null) {
                            gb2Var.p1(nb2Var, zj9Var3.b);
                        }
                        z = false;
                    }
                    this.O = z;
                    return true;
                }
                if (this.P != null) {
                    float width = staticLayout.getWidth();
                    float height = staticLayout.getHeight();
                    float sqrt = (float) Math.sqrt((height * height) + (width * width));
                    View view5 = this.W;
                    this.P.q = new yk9(this, view5, al9Var);
                    int size2 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        ((wna) obj2).j(n, y, sqrt, false);
                    }
                    if (view5 != null) {
                        view5.playSoundEffect(0);
                    }
                    this.P = null;
                    return true;
                }
                if (this.Q != null) {
                    g();
                    if (!this.O) {
                        h(this.Q, false);
                    }
                    u76 u76Var3 = this.M;
                    if (u76Var3 != null) {
                        u76Var3.f(true);
                    }
                    this.Q = null;
                    this.O = false;
                    return true;
                }
                pn pnVar = this.T;
                if (pnVar == null) {
                    return false;
                }
                this.T = null;
                nb2 nb2Var2 = al9Var.E;
                gb2 gb2Var2 = al9Var.F;
                if (nb2Var2 == null || gb2Var2 == null) {
                    return true;
                }
                View view6 = this.W;
                if (view6 != null) {
                    view6.playSoundEffect(0);
                }
                gb2Var2.q2(pnVar);
                return true;
            }
            if (actionMasked == 3) {
                this.P = null;
                this.T = null;
                if (this.U != null) {
                    g();
                    this.U.a.m(false);
                    this.U = null;
                    this.O = false;
                }
                if (this.Q != null) {
                    g();
                    u76 u76Var4 = this.M;
                    if (u76Var4 != null) {
                        u76Var4.f(true);
                    }
                    this.Q = null;
                    this.O = false;
                    return false;
                }
            }
        }
        return false;
    }

    public final void u() {
        g();
        vf9 vf9Var = new vf9(this, (byte) 7);
        this.N = vf9Var;
        pm.i3(vf9Var, ViewConfiguration.getLongPressTimeout());
    }

    public zk9(al9 al9Var, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(al9Var, spannableStringBuilder, i, alignment, 1.0f);
    }

    public zk9(al9 al9Var, SpannableStringBuilder spannableStringBuilder, int i) {
        this(al9Var, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
