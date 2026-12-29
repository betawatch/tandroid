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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class wu9 implements ike, vge {
    public static Paint X;
    public final AtomicReference H;
    public jn I;
    public final ed6 J;
    public ed6 K;
    public uh6 L;
    public ld6 M;
    public um9 N;
    public boolean O;
    public kza P;
    public CharacterStyle Q;
    public int R;
    public int S;
    public nn T;
    public wt9 U;
    public final RectF V;
    public View W;
    public final xu9 a;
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

    public wu9(xu9 xu9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        boolean z;
        int i2;
        SpannableStringBuilder spannableStringBuilder;
        Class<nn> cls;
        int i3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.H = new AtomicReference();
        this.V = new RectF();
        this.a = xu9Var;
        TextPaint textPaint = xu9Var.w;
        Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
        boolean z2 = true;
        boolean z3 = false;
        if (charSequence instanceof Spanned) {
            for (uu9 uu9Var : (uu9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), uu9.class)) {
                int i4 = uu9Var.b & 15;
                if (i4 >= 1 && i4 <= 6) {
                    TextPaint textPaint2 = new TextPaint(textPaint);
                    uu9Var.a(textPaint2);
                    fontMetricsInt = textPaint2.getFontMetricsInt();
                    z = true;
                    break;
                }
            }
        }
        z = false;
        CharSequence n = oz3.n(charSequence, fontMetricsInt, false, null, 0, z ? 0.85f : 1.0f, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            Class<nn> cls2 = nn.class;
            if (((nn[]) spanned.getSpans(0, spanned.length(), cls2)).length != 0 || ((lz3[]) spanned.getSpans(0, spanned.length(), lz3.class)).length != 0 || ((wt9[]) spanned.getSpans(0, spanned.length(), wt9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                for (nn nnVar : (nn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), cls2)) {
                    nnVar.setPreserveFontMetrics(true);
                }
                for (lz3 lz3Var : (lz3[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), lz3.class)) {
                    lz3Var.e = true;
                }
                for (wt9 wt9Var : (wt9[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), wt9.class)) {
                    if (wt9Var.a.a.s > 0) {
                        wt9Var.e = true;
                    }
                }
                int i5 = 0;
                while (true) {
                    if (i5 >= spannableStringBuilder2.length()) {
                        spannableStringBuilder = spannableStringBuilder2;
                        break;
                    }
                    int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder2, '\n', i5);
                    boolean z4 = indexOf >= 0 ? z2 : z3;
                    indexOf = z4 ? indexOf : spannableStringBuilder2.length();
                    qe0 s = s(spannableStringBuilder2, i5, indexOf, textPaint);
                    int i6 = s.b;
                    if (i6 <= 0 || s.a * 100 < i6 * 70 || (i3 = s.c) <= 0) {
                        spannableStringBuilder = spannableStringBuilder2;
                        cls = cls2;
                    } else {
                        nn[] nnVarArr = (nn[]) spannableStringBuilder2.getSpans(i5, indexOf, cls2);
                        int length = nnVarArr.length;
                        int i7 = 0;
                        while (i7 < length) {
                            nn nnVar2 = nnVarArr[i7];
                            Class<nn> cls3 = cls2;
                            int spanStart = spannableStringBuilder2.getSpanStart(nnVar2);
                            if (spanStart >= i5 && spanStart < indexOf) {
                                nnVar2.setMinimumLineHeight(i3);
                            }
                            i7++;
                            cls2 = cls3;
                        }
                        cls = cls2;
                        for (lz3 lz3Var2 : (lz3[]) spannableStringBuilder2.getSpans(i5, indexOf, lz3.class)) {
                            int spanStart2 = spannableStringBuilder2.getSpanStart(lz3Var2);
                            if (spanStart2 >= i5 && spanStart2 < indexOf) {
                                lz3Var2.f = i3;
                            }
                        }
                        wt9[] wt9VarArr = (wt9[]) spannableStringBuilder2.getSpans(i5, indexOf, wt9.class);
                        int length2 = wt9VarArr.length;
                        int i8 = 0;
                        while (i8 < length2) {
                            wt9 wt9Var2 = wt9VarArr[i8];
                            int spanStart3 = spannableStringBuilder2.getSpanStart(wt9Var2);
                            SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder2;
                            if (wt9Var2.a.a.s > 0 && spanStart3 >= i5 && spanStart3 < indexOf) {
                                wt9Var2.f = i3;
                            }
                            i8++;
                            spannableStringBuilder2 = spannableStringBuilder3;
                        }
                        spannableStringBuilder = spannableStringBuilder2;
                    }
                    if (!z4) {
                        break;
                    }
                    i5 = indexOf + 1;
                    cls2 = cls;
                    spannableStringBuilder2 = spannableStringBuilder;
                    z2 = true;
                    z3 = false;
                }
                n = spannableStringBuilder;
            }
        }
        int d = dw9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            wt9[] wt9VarArr2 = (wt9[]) spanned2.getSpans(0, n.length(), wt9.class);
            if (wt9VarArr2.length > 0) {
                Arrays.sort(wt9VarArr2, new wn(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(n);
                int length3 = wt9VarArr2.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length3) {
                        this.s = dw9.d(spannableStringBuilder4);
                        break;
                    }
                    wt9 wt9Var3 = wt9VarArr2[i9];
                    int spanStart4 = spanned2.getSpanStart(wt9Var3);
                    int spanEnd = spanned2.getSpanEnd(wt9Var3);
                    if (spanStart4 < 0 || spanEnd <= spanStart4) {
                        break;
                    }
                    wu9 wu9Var = wt9Var3.a.a;
                    if (wu9Var.s == 0) {
                        break;
                    }
                    spannableStringBuilder4.replace(spanStart4, spanEnd, wu9Var.b.getText());
                    i9++;
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (uu9 uu9Var2 : (uu9[]) ((Spanned) n).getSpans(0, n.length(), uu9.class)) {
                if ((uu9Var2.b & 15) == 14) {
                    uu9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            uu9[] uu9VarArr = (uu9[]) ((Spanned) n).getSpans(0, n.length(), uu9.class);
            int length4 = uu9VarArr.length;
            for (int i10 = 0; i10 < length4 && (uu9VarArr[i10].b & 15) == 0; i10++) {
            }
        }
        this.b = dc7.v5(n, xu9Var.w, i, f, 0.0f, false, alignment, false);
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
        ed6 ed6Var = null;
        kza.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (uu9 uu9Var3 : (uu9[]) spanned3.getSpans(0, spanned3.length(), uu9.class)) {
                int i12 = uu9Var3.b;
                if (TLObject.hasFlag(i12, TLObject.FLAG_13)) {
                    int spanStart5 = spanned3.getSpanStart(uu9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(uu9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (ed6Var == null) {
                            ed6Var = new ed6(true);
                            i2 = 0;
                            ed6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        ed6Var.d(this.b, spanStart5, 0.0f);
                        int M = TLObject.hasFlag(i12, TLObject.FLAG_12) ? -nm.M(6.0f) : TLObject.hasFlag(i12, 2048) ? nm.M(2.0f) : i2;
                        ed6Var.o = M != 0 ? M + nm.M(M > 0 ? 5.0f : -2.0f) : i2;
                        this.b.getSelectionPath(spanStart5, spanEnd2, ed6Var);
                    }
                }
            }
            if (ed6Var != null) {
                ed6Var.n = true;
                this.J = ed6Var;
            }
        }
    }

    public static qe0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        wt9[] wt9VarArr;
        int i3;
        qe0 qe0Var = new qe0();
        int i4 = i2 - i;
        if (i4 > 0) {
            nn[] nnVarArr = (nn[]) spanned.getSpans(i, i2, nn.class);
            lz3[] lz3VarArr = (lz3[]) spanned.getSpans(i, i2, lz3.class);
            int[] iArr = (nnVarArr.length == 0 && lz3VarArr.length == 0) ? null : new int[i4];
            int length = nnVarArr.length;
            int i5 = 0;
            while (i5 < length) {
                int i6 = i5;
                nn nnVar = nnVarArr[i6];
                int spanStart = spanned.getSpanStart(nnVar);
                int min = Math.min(i2, spanned.getSpanEnd(nnVar));
                if (spanStart < i || spanStart >= i2 || min <= spanStart) {
                    i3 = i6;
                } else {
                    int i7 = spanStart - i;
                    iArr[i7] = Math.max(iArr[i7], min);
                    i3 = i6;
                    qe0Var.c = Math.max(qe0Var.c, nnVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                }
                i5 = i3 + 1;
            }
            for (lz3 lz3Var : lz3VarArr) {
                int spanStart2 = spanned.getSpanStart(lz3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(lz3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i8 = spanStart2 - i;
                    iArr[i8] = Math.max(iArr[i8], min2);
                    qe0Var.c = Math.max(qe0Var.c, lz3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            wt9[] wt9VarArr2 = (wt9[]) spanned.getSpans(i, i2, wt9.class);
            if (wt9VarArr2.length > 0) {
                wt9VarArr = null;
                for (wt9 wt9Var : wt9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(wt9Var);
                    if (wt9Var.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (wt9VarArr == null) {
                            wt9VarArr = new wt9[i4];
                        }
                        wt9VarArr[spanStart3 - i] = wt9Var;
                    }
                }
            } else {
                wt9VarArr = null;
            }
            if (iArr != null || wt9VarArr != null) {
                int i9 = i;
                while (i9 < i2) {
                    int i10 = i9 - i;
                    wt9 wt9Var2 = wt9VarArr == null ? null : wt9VarArr[i10];
                    if (wt9Var2 != null) {
                        ut9 ut9Var = wt9Var2.a;
                        wu9 wu9Var = ut9Var.a;
                        wu9 wu9Var2 = ut9Var.a;
                        if (wu9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) wu9Var2.b.getText();
                            qe0 s = s(spanned2, 0, spanned2.length(), wu9Var2.b.getPaint());
                            qe0Var.a += s.a;
                            qe0Var.b = Math.max(1, s.b) + qe0Var.b;
                            qe0Var.c = Math.max(qe0Var.c, s.c);
                            i9 = Math.min(i2, spanned.getSpanEnd(wt9Var2));
                        }
                    }
                    int i11 = iArr == null ? 0 : iArr[i10];
                    if (i11 > i9) {
                        qe0Var.a++;
                        qe0Var.b++;
                        i9 = i11;
                    } else {
                        int codePointAt = Character.codePointAt(spanned, i9);
                        if (!Character.isWhitespace(codePointAt)) {
                            qe0Var.b++;
                        }
                        i9 += Character.charCount(codePointAt);
                    }
                }
            }
        }
        return qe0Var;
    }

    @Override // ike
    public final Layout a() {
        return this.b;
    }

    @Override // vge
    public final int b() {
        return this.s;
    }

    @Override // ike
    public final Rect c() {
        return null;
    }

    @Override // vge
    public final void d(Canvas canvas, View view) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        xu9 xu9Var = this.a;
        boolean D = xu9Var.D();
        TextPaint textPaint = xu9Var.w;
        int u0 = yle.u0(D ? yle.Qc : yle.Pc, xu9Var.D);
        textPaint.setColor(u0);
        textPaint.linkColor = yle.u0(xu9Var.D() ? yle.Sc : yle.Rc, xu9Var.D);
        ed6 ed6Var = this.J;
        if (ed6Var != null) {
            if (X == null) {
                Paint paint = new Paint(1);
                X = paint;
                paint.setPathEffect(ed6.c());
            }
            X.setColor((xu9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(ed6Var, X);
        }
        View view2 = view != null ? view : this.W;
        ld6 ld6Var = this.M;
        if (ld6Var != null && ld6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.H;
        ArrayList arrayList = this.x;
        kza.g(view2, false, u0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        uza.a(canvas, staticLayout2);
        if (!xu9Var.E()) {
            nn.drawAnimatedEmojis(canvas, this.b, this.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = xu9Var.V;
        if (f > 0.0f) {
            dc7 dc7Var = xu9Var.b;
            boolean z = xu9Var.O || (dc7Var != null && mk7.w1(xu9Var.a).o4.E(dc7Var));
            if (this.L == null) {
                uh6 uh6Var = new uh6();
                this.L = uh6Var;
                uh6Var.D = true;
                ed6 ed6Var2 = new ed6(true);
                this.K = ed6Var2;
                ed6Var2.c = true;
                this.L.l(ed6Var2);
                this.L.j(5.0f);
                this.L.b = -1L;
                this.K.reset();
                this.K.d(staticLayout2, 0, 0.0f);
                this.K.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.K);
                ed6 ed6Var3 = this.K;
                ed6Var3.n = true;
                ed6Var3.a();
                this.L.k();
            }
            uh6 uh6Var2 = this.L;
            if (z) {
                if (uh6Var2.d() || this.L.c()) {
                    uh6 uh6Var3 = this.L;
                    uh6Var3.b = -1L;
                    uh6Var3.c = -1L;
                }
            } else if (!uh6Var2.d() && !this.L.c()) {
                this.L.a();
            }
            int u02 = yle.u0(xu9Var.D() ? yle.Sc : yle.Rc, xu9Var.D);
            this.L.g(yle.q1(0.05f, u02), yle.q1(0.15f, u02), yle.q1(0.1f, u02), yle.q1(0.3f, u02));
            this.L.setAlpha((int) (f * 255.0f));
            this.L.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(wt9 wt9Var, float f, float f2) {
        float M = nm.M(8.0f);
        RectF rectF = wt9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            wt9 wt9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                wt9[] wt9VarArr = (wt9[]) spanned.getSpans(0, spanned.length(), wt9.class);
                if (wt9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(wt9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(wt9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i >= spanned.length()) {
                            wt9Var2 = wt9VarArr[0];
                            break;
                        }
                        if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                            break;
                        }
                        i++;
                    }
                }
            }
            if (wt9Var != wt9Var2 || !this.V.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        um9 um9Var = this.N;
        if (um9Var != null) {
            nm.r(um9Var);
            this.N = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000f, code lost:
    
        r2 = ((android.text.style.URLSpan) r13).getURL();
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016f  */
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
            xu9 xu9Var = this.a;
            if (!z && (characterStyle instanceof URLSpan) && !(characterStyle instanceof z6f) && url != null && url.startsWith("#")) {
                xu9Var.getClass();
                if (url.startsWith("#")) {
                    try {
                        substring = URLDecoder.decode(url.substring(1), "UTF-8");
                    } catch (Exception unused) {
                        substring = url.substring(1);
                    }
                    if (!TextUtils.isEmpty(substring)) {
                        String lowerCase = substring.toLowerCase();
                        TL_iv.textAnchor textanchor = (TL_iv.textAnchor) xu9Var.k.get(lowerCase);
                        if (textanchor != null) {
                            View view3 = xu9Var.Q;
                            if (view3 != null && (context = view3.getContext()) != null && (richText = textanchor.text) != null && !(richText instanceof TL_iv.textEmpty)) {
                                String str = textanchor.name;
                                SpannableStringBuilder l = xu9Var.l(fzf.d(textanchor.text, "", str == null ? "" : str.toLowerCase()), 0);
                                dz0 h = y69.h(1, xu9Var.D, context, true);
                                h.w0 = false;
                                h.x0 = false;
                                LinearLayout j = y69.j(context, 1);
                                TextView k = y69.k(context, 1, 16.0f);
                                k.setTypeface(nm.o());
                                k.setText(fj6.M0(2131748834, null));
                                k.setGravity((fj6.a0 ? 5 : 3) | 16);
                                int i = yle.d5;
                                ane.X(k, i, xu9Var.D);
                                k.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
                                j.addView(k, new LinearLayout.LayoutParams(-1, nm.M(48.0f)));
                                od6 od6Var = new od6(context, xu9Var.D);
                                od6Var.setTextSize(1, apa.S0);
                                ane.X(od6Var, i, xu9Var.D);
                                ane.G(od6Var, yle.e5, xu9Var.D);
                                od6Var.setMovementMethod(LinkMovementMethod.getInstance());
                                od6Var.setPadding(nm.M(22.0f), 0, nm.M(22.0f), nm.M(16.0f));
                                od6Var.setText(l);
                                j.addView(od6Var, new LinearLayout.LayoutParams(-1, -2));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(j, euh.c(-2.0f, -1));
                                h.Q = frameLayout;
                                h.show();
                                view2 = this.W;
                                if (view2 == null) {
                                    view2.playSoundEffect(0);
                                    return;
                                }
                                return;
                            }
                        } else {
                            Integer num = (Integer) xu9Var.j.get(lowerCase);
                            if (num != null) {
                                int intValue = num.intValue();
                                if (xu9Var.E != null && intValue >= 0 && intValue < xu9Var.g.size()) {
                                    ViewParent parent = xu9Var.E.getParent();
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
                                        recyclerView.C0(0, (((xu9Var.E.getTop() + xu9Var.E.x0) + xu9Var.r(intValue, null)) - recyclerView.getPaddingTop()) - nm.M(8.0f), null);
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
            CharacterStyle y6fVar = ((characterStyle instanceof uu9) && TLObject.hasFlag(((uu9) characterStyle).b, 256)) ? new y6f(this.b.getText(), this.R, this.S, xu9Var.D() ? (byte) 1 : (byte) 0, null) : characterStyle;
            id2 id2Var = xu9Var.F;
            pd2 pd2Var = xu9Var.E;
            if (id2Var != null && pd2Var != null) {
                View view4 = this.W;
                if (view4 != null && !z) {
                    view4.playSoundEffect(0);
                }
                id2Var.K(pd2Var, y6fVar, z);
                return;
            }
            if (z || (view = this.W) == null || !(characterStyle instanceof ClickableSpan)) {
                return;
            }
            view.playSoundEffect(0);
            ((ClickableSpan) characterStyle).onClick(this.W);
        }
    }

    @Override // ike
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // ike
    public final int getRow() {
        return this.e;
    }

    @Override // ike
    public final CharSequence getText() {
        if (a() == null) {
            return null;
        }
        return a().getText();
    }

    @Override // ike
    public final int getX() {
        return this.c;
    }

    @Override // ike
    public final int getY() {
        return this.d;
    }

    @Override // vge
    public final void h(View view) {
        View view2 = this.W;
        if (view2 != view || view2 == null) {
            return;
        }
        this.W = null;
        nn.release((View) null, this.I);
        this.I = null;
        ld6 ld6Var = this.M;
        if (ld6Var != null) {
            ld6Var.c = null;
        }
        wt9[] p = p();
        if (p != null) {
            for (wt9 wt9Var : p) {
                View view3 = this.W;
                wt9Var.h = null;
                wt9Var.a.a.h(view3);
            }
        }
    }

    @Override // vge
    public final void i(int i) {
        this.e = i;
    }

    @Override // vge
    public final void j(int i) {
        this.d = i;
    }

    @Override // vge
    public final void k(View view) {
        View view2 = this.W;
        if (view != view2) {
            if (view2 != null) {
                h(view2);
            }
            this.W = view;
            this.I = nn.update(0, view, this.a.v && !this.w, this.I, this.b);
            ld6 ld6Var = this.M;
            if (ld6Var != null) {
                ld6Var.c = this.W;
            }
            wt9[] p = p();
            if (p != null) {
                for (wt9 wt9Var : p) {
                    wt9Var.a(this.W);
                }
            }
        }
    }

    @Override // vge
    public final void l(int i) {
        this.c = i;
    }

    public final void m(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        xu9 xu9Var = this.a;
        boolean D = xu9Var.D();
        TextPaint textPaint = xu9Var.w;
        int u0 = yle.u0(D ? yle.Qc : yle.Pc, xu9Var.D);
        textPaint.setColor(u0);
        textPaint.linkColor = yle.u0(xu9Var.D() ? yle.Sc : yle.Rc, xu9Var.D);
        mq7.b(canvas, this.b, i, f, new tg((Object) this, (Object) this.W, u0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, lt9 lt9Var) {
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
        lt9Var.a = staticLayout;
        lt9Var.b = spanStart;
        lt9Var.c = spanEnd;
        lt9Var.d = staticLayout.getWidth();
        return true;
    }

    public final wt9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (wt9[]) spanned.getSpans(0, spanned.length(), wt9.class);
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
        uu9 uu9Var;
        uu9 uu9Var2;
        int spanEnd;
        uu9 uu9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        xu9 xu9Var = this.a;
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
                kza kzaVar = (kza) obj;
                if (kzaVar.getBounds().contains(n, y)) {
                    this.P = kzaVar;
                    return true;
                }
            }
            wt9[] p = p();
            if (p != null) {
                for (wt9 wt9Var : p) {
                    if (e(wt9Var, n, y)) {
                        ut9 ut9Var = wt9Var.a;
                        if (ut9Var.b) {
                            return true;
                        }
                        this.U = wt9Var;
                        this.O = false;
                        ut9Var.m(true);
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
                        pd6 pd6Var = new pd6(this.Q, xu9Var.D, f, y, 0);
                        ed6 b = pd6Var.b();
                        b.d(staticLayout, this.R, 0.0f);
                        staticLayout.getSelectionPath(this.R, this.S, b);
                        ld6 ld6Var = this.M;
                        if (ld6Var == null) {
                            ld6Var = new ld6(this.W);
                            this.M = ld6Var;
                        }
                        ld6Var.a(pd6Var, null);
                        View view2 = this.W;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    uu9[] uu9VarArr = (uu9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, uu9.class);
                    if (uu9VarArr != null) {
                        int length = uu9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            uu9Var = uu9VarArr[i3];
                            if (TLObject.hasFlag(uu9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    uu9Var = null;
                    if (uu9Var != null) {
                        int spanStart2 = spannable.getSpanStart(uu9Var);
                        int spanEnd2 = spannable.getSpanEnd(uu9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            uu9[] uu9VarArr2 = (uu9[]) spannable.getSpans(i4, i4, uu9.class);
                            int length2 = uu9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 >= length2) {
                                    uu9Var3 = null;
                                    break;
                                }
                                uu9Var3 = uu9VarArr2[i5];
                                if (TLObject.hasFlag(uu9Var3.b, 256)) {
                                    break;
                                }
                                i5++;
                            }
                            if (uu9Var3 == null || (spanStart = spannable.getSpanStart(uu9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            uu9[] uu9VarArr3 = (uu9[]) spannable.getSpans(spanEnd2, spanEnd2, uu9.class);
                            int length3 = uu9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= length3) {
                                    uu9Var2 = null;
                                    break;
                                }
                                uu9Var2 = uu9VarArr3[i6];
                                if (TLObject.hasFlag(uu9Var2.b, 256)) {
                                    break;
                                }
                                i6++;
                            }
                            if (uu9Var2 == null || (spanEnd = spannable.getSpanEnd(uu9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.Q = uu9Var;
                        this.R = spanStart2;
                        this.S = spanEnd2;
                        this.O = false;
                        pd6 pd6Var2 = new pd6(uu9Var, xu9Var.D, f, y, 0);
                        ed6 b2 = pd6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        ld6 ld6Var2 = this.M;
                        if (ld6Var2 == null) {
                            ld6Var2 = new ld6(this.W);
                            this.M = ld6Var2;
                        }
                        ld6Var2.a(pd6Var2, null);
                        View view3 = this.W;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    nn[] nnVarArr = (nn[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, nn.class);
                    if (nnVarArr != null && nnVarArr.length > 0) {
                        this.T = nnVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        }
        if (actionMasked == 2) {
            wt9 wt9Var2 = this.U;
            if (wt9Var2 != null) {
                if (e(wt9Var2, n, y)) {
                    return true;
                }
                f();
                this.U.a.m(false);
                this.U = null;
                this.O = false;
                return true;
            }
        } else {
            if (actionMasked == 1) {
                if (this.U != null) {
                    f();
                    wt9 wt9Var3 = this.U;
                    this.U = null;
                    wt9Var3.a.m(false);
                    if (this.O) {
                        z = false;
                    } else {
                        View view4 = this.W;
                        if (view4 != null) {
                            view4.playSoundEffect(0);
                        }
                        pd2 pd2Var = xu9Var.E;
                        id2 id2Var = xu9Var.F;
                        if (pd2Var != null && id2Var != null) {
                            id2Var.P0(pd2Var, wt9Var3.b);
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
                    this.P.q = new vu9(this, view5, xu9Var);
                    int size2 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        ((kza) obj2).j(n, y, sqrt, false);
                    }
                    if (view5 != null) {
                        view5.playSoundEffect(0);
                    }
                    this.P = null;
                    return true;
                }
                if (this.Q != null) {
                    f();
                    if (!this.O) {
                        g(this.Q, false);
                    }
                    ld6 ld6Var3 = this.M;
                    if (ld6Var3 != null) {
                        ld6Var3.e(true);
                    }
                    this.Q = null;
                    this.O = false;
                    return true;
                }
                nn nnVar = this.T;
                if (nnVar == null) {
                    return false;
                }
                this.T = null;
                pd2 pd2Var2 = xu9Var.E;
                id2 id2Var2 = xu9Var.F;
                if (pd2Var2 == null || id2Var2 == null) {
                    return true;
                }
                View view6 = this.W;
                if (view6 != null) {
                    view6.playSoundEffect(0);
                }
                id2Var2.K1(nnVar);
                return true;
            }
            if (actionMasked == 3) {
                this.P = null;
                this.T = null;
                if (this.U != null) {
                    f();
                    this.U.a.m(false);
                    this.U = null;
                    this.O = false;
                }
                if (this.Q != null) {
                    f();
                    ld6 ld6Var4 = this.M;
                    if (ld6Var4 != null) {
                        ld6Var4.e(true);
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
        f();
        um9 um9Var = new um9(this, (byte) 11);
        this.N = um9Var;
        nm.i3(um9Var, ViewConfiguration.getLongPressTimeout());
    }

    public wu9(xu9 xu9Var, CharSequence charSequence, int i, Layout.Alignment alignment) {
        this(xu9Var, charSequence, i, alignment, 1.0f);
    }

    public wu9(xu9 xu9Var, CharSequence charSequence, int i) {
        this(xu9Var, charSequence, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
