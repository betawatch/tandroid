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
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class yt9 implements iwb, nsb {
    public static Paint U;
    public final AtomicReference E;
    public xm F;
    public final tc6 G;
    public tc6 H;
    public lh6 I;
    public ad6 J;
    public f49 K;
    public boolean L;
    public zya M;
    public CharacterStyle N;
    public int O;
    public int P;
    public bn Q;
    public ys9 R;
    public final RectF S;
    public View T;
    public final zt9 a;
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

    public yt9(zt9 zt9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        int i2;
        TextPaint textPaint;
        int i3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.E = new AtomicReference();
        this.S = new RectF();
        this.a = zt9Var;
        TextPaint textPaint2 = zt9Var.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z2 = true;
        boolean z3 = false;
        if (zs8.B(charSequence)) {
            for (wt9 wt9Var : (wt9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), wt9.class)) {
                int i4 = wt9Var.b & 15;
                if (i4 >= 1 && i4 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    wt9Var.a(textPaint3);
                    fontMetricsInt = textPaint3.getFontMetricsInt();
                    z = true;
                    break;
                }
            }
        }
        fontMetricsInt = fontMetricsInt2;
        z = false;
        CharSequence n = oy3.n(charSequence, fontMetricsInt, false, null, 0, z ? 0.85f : 1.0f, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((bn[]) spanned.getSpans(0, spanned.length(), bn.class)).length != 0 || ((ly3[]) spanned.getSpans(0, spanned.length(), ly3.class)).length != 0 || ((ys9[]) spanned.getSpans(0, spanned.length(), ys9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (bn bnVar : (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class)) {
                    bnVar.setPreserveFontMetrics(true);
                }
                for (ly3 ly3Var : (ly3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ly3.class)) {
                    ly3Var.e = true;
                }
                for (ys9 ys9Var : (ys9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ys9.class)) {
                    if (ys9Var.a.a.s > 0) {
                        ys9Var.e = true;
                    }
                }
                int i5 = 0;
                while (i5 < spannableStringBuilder.length()) {
                    int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '\n', i5);
                    boolean z4 = indexOf >= 0 ? z2 : z3;
                    indexOf = z4 ? indexOf : spannableStringBuilder.length();
                    ae0 s = s(spannableStringBuilder, i5, indexOf, textPaint2);
                    int i6 = s.b;
                    if (i6 <= 0 || s.a * 100 < i6 * 70 || (i3 = s.c) <= 0) {
                        textPaint = textPaint2;
                    } else {
                        bn[] bnVarArr = (bn[]) spannableStringBuilder.getSpans(i5, indexOf, bn.class);
                        int length = bnVarArr.length;
                        int i7 = 0;
                        while (i7 < length) {
                            bn bnVar2 = bnVarArr[i7];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(bnVar2);
                            if (spanStart >= i5 && spanStart < indexOf) {
                                bnVar2.setMinimumLineHeight(i3);
                            }
                            i7++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (ly3 ly3Var2 : (ly3[]) spannableStringBuilder.getSpans(i5, indexOf, ly3.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(ly3Var2);
                            if (spanStart2 >= i5 && spanStart2 < indexOf) {
                                ly3Var2.f = i3;
                            }
                        }
                        ys9[] ys9VarArr = (ys9[]) spannableStringBuilder.getSpans(i5, indexOf, ys9.class);
                        int length2 = ys9VarArr.length;
                        int i8 = 0;
                        while (i8 < length2) {
                            ys9 ys9Var2 = ys9VarArr[i8];
                            int spanStart3 = spannableStringBuilder.getSpanStart(ys9Var2);
                            ys9[] ys9VarArr2 = ys9VarArr;
                            if (ys9Var2.a.a.s > 0 && spanStart3 >= i5 && spanStart3 < indexOf) {
                                ys9Var2.f = i3;
                            }
                            i8++;
                            ys9VarArr = ys9VarArr2;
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
        int d = ev9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            ys9[] ys9VarArr3 = (ys9[]) spanned2.getSpans(0, n.length(), ys9.class);
            if (ys9VarArr3.length > 0) {
                Arrays.sort(ys9VarArr3, new kn(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = ys9VarArr3.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length3) {
                        this.s = ev9.d(spannableStringBuilder2);
                        break;
                    }
                    ys9 ys9Var3 = ys9VarArr3[i9];
                    int spanStart4 = spanned2.getSpanStart(ys9Var3);
                    int spanEnd = spanned2.getSpanEnd(ys9Var3);
                    if (spanStart4 < 0 || spanEnd <= spanStart4) {
                        break;
                    }
                    yt9 yt9Var = ys9Var3.a.a;
                    if (yt9Var.s == 0) {
                        break;
                    }
                    spannableStringBuilder2.replace(spanStart4, spanEnd, yt9Var.b.getText());
                    i9++;
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (wt9 wt9Var2 : (wt9[]) ((Spanned) n).getSpans(0, n.length(), wt9.class)) {
                if ((wt9Var2.b & 15) == 14) {
                    wt9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            wt9[] wt9VarArr = (wt9[]) ((Spanned) n).getSpans(0, n.length(), wt9.class);
            int length4 = wt9VarArr.length;
            for (int i10 = 0; i10 < length4 && (wt9VarArr[i10].b & 15) == 0; i10++) {
            }
        }
        this.b = xa7.j5(n, zt9Var.w, i, f, 0.0f, false, alignment, false);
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
        tc6 tc6Var = null;
        zya.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (wt9 wt9Var3 : (wt9[]) spanned3.getSpans(0, spanned3.length(), wt9.class)) {
                int i12 = wt9Var3.b;
                if (TLObject.hasFlag(i12, TLObject.FLAG_13)) {
                    int spanStart5 = spanned3.getSpanStart(wt9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(wt9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (tc6Var == null) {
                            tc6Var = new tc6(true);
                            i2 = 0;
                            tc6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        tc6Var.d(this.b, spanStart5, 0.0f);
                        int M = TLObject.hasFlag(i12, TLObject.FLAG_12) ? -bm.M(6.0f) : TLObject.hasFlag(i12, 2048) ? bm.M(2.0f) : i2;
                        tc6Var.o = M != 0 ? M + bm.M(M > 0 ? 5.0f : -2.0f) : i2;
                        this.b.getSelectionPath(spanStart5, spanEnd2, tc6Var);
                    }
                }
            }
            if (tc6Var != null) {
                tc6Var.n = true;
                this.G = tc6Var;
            }
        }
    }

    public static ae0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        ys9[] ys9VarArr;
        int i3;
        ae0 ae0Var = new ae0();
        int i4 = i2 - i;
        if (i4 > 0) {
            bn[] bnVarArr = (bn[]) spanned.getSpans(i, i2, bn.class);
            ly3[] ly3VarArr = (ly3[]) spanned.getSpans(i, i2, ly3.class);
            int[] iArr = (bnVarArr.length == 0 && ly3VarArr.length == 0) ? null : new int[i4];
            int length = bnVarArr.length;
            int i5 = 0;
            while (i5 < length) {
                int i6 = i5;
                bn bnVar = bnVarArr[i6];
                int spanStart = spanned.getSpanStart(bnVar);
                int min = Math.min(i2, spanned.getSpanEnd(bnVar));
                if (spanStart < i || spanStart >= i2 || min <= spanStart) {
                    i3 = i6;
                } else {
                    int i7 = spanStart - i;
                    iArr[i7] = Math.max(iArr[i7], min);
                    i3 = i6;
                    ae0Var.c = Math.max(ae0Var.c, bnVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                }
                i5 = i3 + 1;
            }
            for (ly3 ly3Var : ly3VarArr) {
                int spanStart2 = spanned.getSpanStart(ly3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(ly3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i8 = spanStart2 - i;
                    iArr[i8] = Math.max(iArr[i8], min2);
                    ae0Var.c = Math.max(ae0Var.c, ly3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            ys9[] ys9VarArr2 = (ys9[]) spanned.getSpans(i, i2, ys9.class);
            if (ys9VarArr2.length > 0) {
                ys9VarArr = null;
                for (ys9 ys9Var : ys9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(ys9Var);
                    if (ys9Var.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (ys9VarArr == null) {
                            ys9VarArr = new ys9[i4];
                        }
                        ys9VarArr[spanStart3 - i] = ys9Var;
                    }
                }
            } else {
                ys9VarArr = null;
            }
            if (iArr != null || ys9VarArr != null) {
                int i9 = i;
                while (i9 < i2) {
                    int i10 = i9 - i;
                    ys9 ys9Var2 = ys9VarArr == null ? null : ys9VarArr[i10];
                    if (ys9Var2 != null) {
                        ws9 ws9Var = ys9Var2.a;
                        yt9 yt9Var = ws9Var.a;
                        yt9 yt9Var2 = ws9Var.a;
                        if (yt9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) yt9Var2.b.getText();
                            ae0 s = s(spanned2, 0, spanned2.length(), yt9Var2.b.getPaint());
                            ae0Var.a += s.a;
                            ae0Var.b = Math.max(1, s.b) + ae0Var.b;
                            ae0Var.c = Math.max(ae0Var.c, s.c);
                            i9 = Math.min(i2, spanned.getSpanEnd(ys9Var2));
                        }
                    }
                    int i11 = iArr == null ? 0 : iArr[i10];
                    if (i11 > i9) {
                        ae0Var.a++;
                        ae0Var.b++;
                        i9 = i11;
                    } else {
                        int codePointAt = Character.codePointAt(spanned, i9);
                        if (!Character.isWhitespace(codePointAt)) {
                            ae0Var.b++;
                        }
                        i9 += Character.charCount(codePointAt);
                    }
                }
            }
        }
        return ae0Var;
    }

    @Override // iwb
    public final Layout a() {
        return this.b;
    }

    @Override // nsb
    public final int b() {
        return this.s;
    }

    @Override // iwb
    public final Rect c() {
        return null;
    }

    @Override // nsb
    public final void d(Canvas canvas, View view) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        zt9 zt9Var = this.a;
        boolean D = zt9Var.D();
        TextPaint textPaint = zt9Var.w;
        int u0 = vxb.u0(D ? vxb.Qc : vxb.Pc, zt9Var.D);
        textPaint.setColor(u0);
        textPaint.linkColor = vxb.u0(zt9Var.D() ? vxb.Sc : vxb.Rc, zt9Var.D);
        tc6 tc6Var = this.G;
        if (tc6Var != null) {
            if (U == null) {
                Paint paint = new Paint(1);
                U = paint;
                paint.setPathEffect(tc6.c());
            }
            U.setColor((zt9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(tc6Var, U);
        }
        View view2 = view != null ? view : this.T;
        ad6 ad6Var = this.J;
        if (ad6Var != null && ad6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.E;
        ArrayList arrayList = this.x;
        zya.g(view2, false, u0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        lza.a(canvas, staticLayout2);
        if (!zt9Var.E()) {
            bn.drawAnimatedEmojis(canvas, this.b, this.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = zt9Var.V;
        if (f > 0.0f) {
            xa7 xa7Var = zt9Var.b;
            boolean z = zt9Var.O || (xa7Var != null && ij7.s1(zt9Var.a).l4.A(xa7Var));
            if (this.I == null) {
                lh6 lh6Var = new lh6();
                this.I = lh6Var;
                lh6Var.D = true;
                tc6 tc6Var2 = new tc6(true);
                this.H = tc6Var2;
                tc6Var2.c = true;
                this.I.m(tc6Var2);
                this.I.k(5.0f);
                this.I.b = -1L;
                this.H.reset();
                this.H.d(staticLayout2, 0, 0.0f);
                this.H.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.H);
                tc6 tc6Var3 = this.H;
                tc6Var3.n = true;
                tc6Var3.a();
                this.I.l();
            }
            lh6 lh6Var2 = this.I;
            if (z) {
                if (lh6Var2.d() || this.I.c()) {
                    lh6 lh6Var3 = this.I;
                    lh6Var3.b = -1L;
                    lh6Var3.c = -1L;
                }
            } else if (!lh6Var2.d() && !this.I.c()) {
                this.I.a();
            }
            int u02 = vxb.u0(zt9Var.D() ? vxb.Sc : vxb.Rc, zt9Var.D);
            this.I.h(vxb.p1(0.05f, u02), vxb.p1(0.15f, u02), vxb.p1(0.1f, u02), vxb.p1(0.3f, u02));
            this.I.setAlpha((int) (f * 255.0f));
            this.I.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(ys9 ys9Var, float f, float f2) {
        float M = bm.M(8.0f);
        RectF rectF = ys9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            ys9 ys9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                ys9[] ys9VarArr = (ys9[]) spanned.getSpans(0, spanned.length(), ys9.class);
                if (ys9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(ys9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(ys9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i >= spanned.length()) {
                            ys9Var2 = ys9VarArr[0];
                            break;
                        }
                        if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                            break;
                        }
                        i++;
                    }
                }
            }
            if (ys9Var != ys9Var2 || !this.S.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        f49 f49Var = this.K;
        if (f49Var != null) {
            bm.r(f49Var);
            this.K = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000f, code lost:
    
        r2 = ((android.text.style.URLSpan) r13).getURL();
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(CharacterStyle characterStyle, boolean z) {
        View view;
        String url;
        String substring;
        RecyclerView recyclerView;
        View view2;
        Context context;
        TL_iv.RichText richText;
        if (characterStyle != null) {
            zt9 zt9Var = this.a;
            if (!z && (characterStyle instanceof URLSpan) && !(characterStyle instanceof dic) && url != null && url.startsWith("#")) {
                zt9Var.getClass();
                if (url.startsWith("#")) {
                    try {
                        substring = URLDecoder.decode(url.substring(1), "UTF-8");
                    } catch (Exception unused) {
                        substring = url.substring(1);
                    }
                    if (!TextUtils.isEmpty(substring)) {
                        String lowerCase = substring.toLowerCase();
                        TL_iv.textAnchor textanchor = (TL_iv.textAnchor) zt9Var.k.get(lowerCase);
                        if (textanchor != null) {
                            View view3 = zt9Var.Q;
                            if (view3 != null && (context = view3.getContext()) != null && (richText = textanchor.text) != null && !(richText instanceof TL_iv.textEmpty)) {
                                String str = textanchor.name;
                                SpannableStringBuilder l = zt9Var.l(l8d.d(textanchor.text, "", str == null ? "" : str.toLowerCase()), 0);
                                vy0 g = ms9.g(1, zt9Var.D, context, true);
                                g.t0 = false;
                                g.u0 = false;
                                LinearLayout i = ms9.i(context, 1);
                                TextView textView = new TextView(context);
                                textView.setTextSize(1, 16.0f);
                                textView.setTypeface(bm.o());
                                textView.setText(fi6.M0(2131748913, null));
                                textView.setGravity((fi6.a0 ? 5 : 3) | 16);
                                int i2 = vxb.d5;
                                xyb.X(textView, i2, zt9Var.D);
                                textView.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                                i.addView(textView, new LinearLayout.LayoutParams(-1, bm.M(48.0f)));
                                dd6 dd6Var = new dd6(context, zt9Var.D);
                                dd6Var.setTextSize(1, doa.S0);
                                xyb.X(dd6Var, i2, zt9Var.D);
                                xyb.G(dd6Var, vxb.e5, zt9Var.D);
                                dd6Var.setMovementMethod(LinkMovementMethod.getInstance());
                                dd6Var.setPadding(bm.M(22.0f), 0, bm.M(22.0f), bm.M(16.0f));
                                dd6Var.setText(l);
                                i.addView(dd6Var, new LinearLayout.LayoutParams(-1, -2));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(i, x2f.c(-2.0f, -1));
                                g.N = frameLayout;
                                g.show();
                                view2 = this.T;
                                if (view2 == null) {
                                    view2.playSoundEffect(0);
                                    return;
                                }
                                return;
                            }
                        } else {
                            Integer num = (Integer) zt9Var.j.get(lowerCase);
                            if (num != null) {
                                int intValue = num.intValue();
                                if (zt9Var.E != null && intValue >= 0 && intValue < zt9Var.g.size()) {
                                    ViewParent parent = zt9Var.E.getParent();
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
                                        recyclerView.B0(0, (((zt9Var.E.getTop() + zt9Var.E.u0) + zt9Var.r(intValue, null)) - recyclerView.getPaddingTop()) - bm.M(8.0f), null);
                                    }
                                }
                            }
                            view2 = this.T;
                            if (view2 == null) {
                            }
                        }
                    }
                }
            }
            CharacterStyle cicVar = ((characterStyle instanceof wt9) && TLObject.hasFlag(((wt9) characterStyle).b, 256)) ? new cic(this.b.getText(), this.O, this.P, zt9Var.D() ? (byte) 1 : (byte) 0, null) : characterStyle;
            sd2 sd2Var = zt9Var.F;
            yd2 yd2Var = zt9Var.E;
            if (sd2Var != null && yd2Var != null) {
                View view4 = this.T;
                if (view4 != null && !z) {
                    view4.playSoundEffect(0);
                }
                sd2Var.Q(yd2Var, cicVar, z);
                return;
            }
            if (z || (view = this.T) == null || !(characterStyle instanceof ClickableSpan)) {
                return;
            }
            view.playSoundEffect(0);
            ((ClickableSpan) characterStyle).onClick(this.T);
        }
    }

    @Override // iwb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // iwb
    public final int getRow() {
        return this.e;
    }

    @Override // iwb
    public final CharSequence getText() {
        if (a() == null) {
            return null;
        }
        return a().getText();
    }

    @Override // iwb
    public final int getX() {
        return this.c;
    }

    @Override // iwb
    public final int getY() {
        return this.d;
    }

    @Override // nsb
    public final void h(View view) {
        View view2 = this.T;
        if (view2 != view || view2 == null) {
            return;
        }
        this.T = null;
        bn.release((View) null, this.F);
        this.F = null;
        ad6 ad6Var = this.J;
        if (ad6Var != null) {
            ad6Var.c = null;
        }
        ys9[] p = p();
        if (p != null) {
            for (ys9 ys9Var : p) {
                View view3 = this.T;
                ys9Var.h = null;
                ys9Var.a.a.h(view3);
            }
        }
    }

    @Override // nsb
    public final void i(int i) {
        this.e = i;
    }

    @Override // nsb
    public final void j(int i) {
        this.d = i;
    }

    @Override // nsb
    public final void k(View view) {
        View view2 = this.T;
        if (view != view2) {
            if (view2 != null) {
                h(view2);
            }
            this.T = view;
            this.F = bn.update(0, view, this.a.v && !this.w, this.F, this.b);
            ad6 ad6Var = this.J;
            if (ad6Var != null) {
                ad6Var.c = this.T;
            }
            ys9[] p = p();
            if (p != null) {
                for (ys9 ys9Var : p) {
                    View view3 = this.T;
                    ys9Var.h = view3;
                    ys9Var.a.a(view3);
                }
            }
        }
    }

    @Override // nsb
    public final void l(int i) {
        this.c = i;
    }

    public final void m(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        zt9 zt9Var = this.a;
        boolean D = zt9Var.D();
        TextPaint textPaint = zt9Var.w;
        int u0 = vxb.u0(D ? vxb.Qc : vxb.Pc, zt9Var.D);
        textPaint.setColor(u0);
        textPaint.linkColor = vxb.u0(zt9Var.D() ? vxb.Sc : vxb.Rc, zt9Var.D);
        dp7.b(canvas, this.b, i, f, new wf((Object) this, (Object) this.T, u0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, ns9 ns9Var) {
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
        ns9Var.a = staticLayout;
        ns9Var.b = spanStart;
        ns9Var.c = spanEnd;
        ns9Var.d = staticLayout.getWidth();
        return true;
    }

    public final ys9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (ys9[]) spanned.getSpans(0, spanned.length(), ys9.class);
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
        wt9 wt9Var;
        wt9 wt9Var2;
        int spanEnd;
        wt9 wt9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        zt9 zt9Var = this.a;
        StaticLayout staticLayout = this.b;
        boolean z3 = true;
        int i = 0;
        if (actionMasked == 0) {
            this.M = null;
            this.N = null;
            this.Q = null;
            this.R = null;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                zya zyaVar = (zya) obj;
                if (zyaVar.getBounds().contains(n, y)) {
                    this.M = zyaVar;
                    return true;
                }
            }
            ys9[] p = p();
            if (p != null) {
                for (ys9 ys9Var : p) {
                    if (e(ys9Var, n, y)) {
                        ws9 ws9Var = ys9Var.a;
                        if (ws9Var.b) {
                            return true;
                        }
                        this.R = ys9Var;
                        this.L = false;
                        ws9Var.n(true);
                        View view = this.T;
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
                        this.N = clickableSpan;
                        this.O = spannable.getSpanStart(clickableSpan);
                        this.P = spannable.getSpanEnd(this.N);
                        this.L = false;
                        ed6 ed6Var = new ed6(this.N, zt9Var.D, f, y, 0);
                        tc6 b = ed6Var.b();
                        b.d(staticLayout, this.O, 0.0f);
                        staticLayout.getSelectionPath(this.O, this.P, b);
                        ad6 ad6Var = this.J;
                        if (ad6Var == null) {
                            ad6Var = new ad6(this.T);
                            this.J = ad6Var;
                        }
                        ad6Var.a(ed6Var, null);
                        View view2 = this.T;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    wt9[] wt9VarArr = (wt9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, wt9.class);
                    if (wt9VarArr != null) {
                        int length = wt9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            wt9Var = wt9VarArr[i3];
                            if (TLObject.hasFlag(wt9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    wt9Var = null;
                    if (wt9Var != null) {
                        int spanStart2 = spannable.getSpanStart(wt9Var);
                        int spanEnd2 = spannable.getSpanEnd(wt9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            wt9[] wt9VarArr2 = (wt9[]) spannable.getSpans(i4, i4, wt9.class);
                            int length2 = wt9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 >= length2) {
                                    wt9Var3 = null;
                                    break;
                                }
                                wt9Var3 = wt9VarArr2[i5];
                                if (TLObject.hasFlag(wt9Var3.b, 256)) {
                                    break;
                                }
                                i5++;
                            }
                            if (wt9Var3 == null || (spanStart = spannable.getSpanStart(wt9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            wt9[] wt9VarArr3 = (wt9[]) spannable.getSpans(spanEnd2, spanEnd2, wt9.class);
                            int length3 = wt9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= length3) {
                                    wt9Var2 = null;
                                    break;
                                }
                                wt9Var2 = wt9VarArr3[i6];
                                if (TLObject.hasFlag(wt9Var2.b, 256)) {
                                    break;
                                }
                                i6++;
                            }
                            if (wt9Var2 == null || (spanEnd = spannable.getSpanEnd(wt9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.N = wt9Var;
                        this.O = spanStart2;
                        this.P = spanEnd2;
                        this.L = false;
                        ed6 ed6Var2 = new ed6(wt9Var, zt9Var.D, f, y, 0);
                        tc6 b2 = ed6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        ad6 ad6Var2 = this.J;
                        if (ad6Var2 == null) {
                            ad6Var2 = new ad6(this.T);
                            this.J = ad6Var2;
                        }
                        ad6Var2.a(ed6Var2, null);
                        View view3 = this.T;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    bn[] bnVarArr = (bn[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, bn.class);
                    if (bnVarArr != null && bnVarArr.length > 0) {
                        this.Q = bnVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        }
        if (actionMasked == 2) {
            ys9 ys9Var2 = this.R;
            if (ys9Var2 != null) {
                if (e(ys9Var2, n, y)) {
                    return true;
                }
                f();
                this.R.a.n(false);
                this.R = null;
                this.L = false;
                return true;
            }
        } else {
            if (actionMasked == 1) {
                if (this.R != null) {
                    f();
                    ys9 ys9Var3 = this.R;
                    this.R = null;
                    ys9Var3.a.n(false);
                    if (this.L) {
                        z = false;
                    } else {
                        View view4 = this.T;
                        if (view4 != null) {
                            view4.playSoundEffect(0);
                        }
                        yd2 yd2Var = zt9Var.E;
                        sd2 sd2Var = zt9Var.F;
                        if (yd2Var != null && sd2Var != null) {
                            sd2Var.Z0(yd2Var, ys9Var3.b);
                        }
                        z = false;
                    }
                    this.L = z;
                    return true;
                }
                if (this.M != null) {
                    float width = staticLayout.getWidth();
                    float height = staticLayout.getHeight();
                    float sqrt = (float) Math.sqrt((height * height) + (width * width));
                    View view5 = this.T;
                    this.M.q = new xt9(this, view5, zt9Var);
                    int size2 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        ((zya) obj2).j(n, y, sqrt, false);
                    }
                    if (view5 != null) {
                        view5.playSoundEffect(0);
                    }
                    this.M = null;
                    return true;
                }
                if (this.N != null) {
                    f();
                    if (!this.L) {
                        g(this.N, false);
                    }
                    ad6 ad6Var3 = this.J;
                    if (ad6Var3 != null) {
                        ad6Var3.e(true);
                    }
                    this.N = null;
                    this.L = false;
                    return true;
                }
                bn bnVar = this.Q;
                if (bnVar == null) {
                    return false;
                }
                this.Q = null;
                yd2 yd2Var2 = zt9Var.E;
                sd2 sd2Var2 = zt9Var.F;
                if (yd2Var2 == null || sd2Var2 == null) {
                    return true;
                }
                View view6 = this.T;
                if (view6 != null) {
                    view6.playSoundEffect(0);
                }
                sd2Var2.S1(bnVar);
                return true;
            }
            if (actionMasked == 3) {
                this.M = null;
                this.Q = null;
                if (this.R != null) {
                    f();
                    this.R.a.n(false);
                    this.R = null;
                    this.L = false;
                }
                if (this.N != null) {
                    f();
                    ad6 ad6Var4 = this.J;
                    if (ad6Var4 != null) {
                        ad6Var4.e(true);
                    }
                    this.N = null;
                    this.L = false;
                    return false;
                }
            }
        }
        return false;
    }

    public final void u() {
        f();
        f49 f49Var = new f49(this, (byte) 29);
        this.K = f49Var;
        bm.g3(f49Var, ViewConfiguration.getLongPressTimeout());
    }

    public yt9(zt9 zt9Var, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(zt9Var, spannableStringBuilder, i, alignment, 1.0f);
    }

    public yt9(zt9 zt9Var, SpannableStringBuilder spannableStringBuilder, int i) {
        this(zt9Var, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
