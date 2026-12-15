// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.DigitsKeyListener;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class w4d extends FrameLayout implements zxb {
    public static final f73 T = f73.h;
    public int E;
    public final cyb F;
    public final boolean G;
    public final ArrayList H;
    public ValueAnimator I;
    public float J;
    public float K;
    public String L;
    public final ArrayList M;
    public float N;
    public float O;
    public float P;
    public String Q;
    public String R;
    public boolean S;
    public int a;
    public final LinearLayout b;
    public final s4d c;
    public final t2d d;
    public final FrameLayout e;
    public final TextView f;
    public final mj h;
    public ValueAnimator n;
    public pza r;
    public pza s;
    public boolean w;
    public boolean x;
    public boolean y;

    public w4d(int i, cyb cybVar, Context context) {
        super(context);
        int i2 = gyb.xi;
        this.a = i2;
        this.H = new ArrayList();
        this.J = 1.0f;
        this.L = "";
        this.M = new ArrayList();
        this.P = 0.5f;
        this.Q = ",";
        this.R = ".";
        this.F = cybVar;
        this.G = true;
        setClipChildren(false);
        setClipToPadding(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setLayoutDirection(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        addView(linearLayout, l3f.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(bm.M(1.0f));
        linearLayout.addView(frameLayout, l3f.r(59, 60, 16));
        this.E = bm.M(59.0f);
        t2d t2dVar = new t2d(60, context, true);
        this.d = t2dVar;
        t2dVar.g();
        frameLayout.addView(t2dVar, l3f.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = gyb.t6;
        izb.X(textView, i3, cybVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(bm.q1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, l3f.e(-2, 60, 19));
        s4d s4dVar = new s4d(this, context);
        this.c = s4dVar;
        izb.X(s4dVar, gyb.A6, cybVar);
        izb.D(s4dVar, i3, cybVar);
        s4dVar.setHint("0");
        s4dVar.setTextSize(1, 44.0f);
        s4dVar.setTypeface(bm.q1("fonts/gram.ttf"));
        s4dVar.setIncludeFontPadding(false);
        s4dVar.setSingleLine(true);
        s4dVar.setGravity(21);
        s4dVar.setBackground(null);
        s4dVar.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        s4dVar.setMinWidth(bm.M(24.0f));
        s4dVar.setHorizontallyScrolling(true);
        s4dVar.setCursorWidth(3.0f);
        s4dVar.setCursorSize(bm.M(48.0f));
        gyb.u0(i2, cybVar);
        izb.l(s4dVar, 30, i2, cybVar);
        izb.l(s4dVar, 36, i2, cybVar);
        ezb K = izb.K(0.3f, i2);
        izb.n(s4dVar, 3, K.a, -1, 2, K.d, cybVar);
        s4dVar.setAllowDrawCursor(true);
        s4dVar.setInputType(8194);
        s4dVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        s4dVar.setImeOptions(33554438);
        linearLayout.addView(s4dVar, l3f.r(-2, 60, 16));
        mj mjVar = new mj(context, false, true, false, true, true);
        this.h = mjVar;
        mjVar.c.m(0.35f, 420L, 3.5f, f73.h);
        mjVar.setScaleProperty(0.2f);
        mjVar.setAllowCancel(true);
        mjVar.getDrawable().c0 = new i2d(mjVar, (byte) 4);
        mjVar.setTextColor(gyb.u0(this.a, cybVar));
        mjVar.setTextSize(bm.M(28.0f));
        mjVar.setTypeface(bm.q1("fonts/gram.ttf"));
        mjVar.setGravity(3);
        mjVar.getDrawable().T = false;
        mjVar.c(ki6.M0(2131749254, null), false, true);
        linearLayout.addView(mjVar, l3f.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new q2d(this, (byte) 2));
        s4dVar.addTextChangedListener(new z12(this, (byte) 1));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.n.cancel();
            this.n = null;
        }
        pza pzaVar = this.r;
        if (pzaVar != null) {
            pzaVar.d();
        }
        pza pzaVar2 = this.s;
        if (pzaVar2 != null) {
            pzaVar2.d();
        }
        TextView textView = this.f;
        t2d t2dVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            t2dVar.setAlpha(this.x ? 0.0f : 1.0f);
            textView.setAlpha(this.y ? 1.0f : 0.0f);
            t2dVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            t2dVar.setEnabled(!this.x);
            t2dVar.setVisibility(this.x ? 4 : 0);
            textView.setVisibility(this.y ? 0 : 4);
            frameLayout.getLayoutParams().width = this.E;
            frameLayout.requestLayout();
            return;
        }
        int i = frameLayout.getLayoutParams().width;
        float alpha = t2dVar.getAlpha();
        float alpha2 = textView.getAlpha();
        float f = this.x ? 0.0f : 1.0f;
        float f2 = this.y ? 1.0f : 0.0f;
        if (alpha > 0.0f || f > 0.0f) {
            t2dVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        t2dVar.setEnabled(!this.x);
        float f3 = this.x ? 24.0f : -24.0f;
        if (t2dVar.getAlpha() < 0.01f) {
            t2dVar.setConversionWobble(f3);
        }
        pza pzaVar3 = new pza(new vo4(t2dVar.getConversionWobble()));
        qza qzaVar = new qza(0.0f);
        qzaVar.a(0.3f);
        qzaVar.b(180.0f);
        pzaVar3.m = qzaVar;
        pzaVar3.f(0.1f);
        pzaVar3.a = (-f3) * 10.0f;
        pzaVar3.b(new p20(this, (byte) 21));
        pzaVar3.h();
        this.s = pzaVar3;
        float f4 = this.x ? 18.0f : -18.0f;
        textView.setPivotX(textView.getLayoutParams().width / 2.0f);
        textView.setPivotY(0.0f);
        if (textView.getAlpha() < 0.01f) {
            textView.setRotation(f4);
        }
        pza pzaVar4 = new pza(textView, pza.s);
        qza qzaVar2 = new qza(0.0f);
        qzaVar2.a(0.3f);
        qzaVar2.b(180.0f);
        pzaVar4.m = qzaVar2;
        pzaVar4.a = (-f4) * 10.0f;
        pzaVar4.h();
        this.r = pzaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new g77(this, alpha, f, alpha2, f2, i, (byte) 1));
        this.n.addListener(new exc(this, (byte) 9));
        this.n.start();
    }

    public final void b() {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.I = null;
            this.J = 1.0f;
            c();
        }
    }

    public final void c() {
        s4d s4dVar = this.c;
        Editable text = s4dVar.getText();
        boolean z = this.G;
        if (z) {
            CharSequence charSequence = text.length() == 0 ? "0" : null;
            if (!TextUtils.equals(s4dVar.getHint(), charSequence)) {
                s4dVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            t4d t4dVar = (t4d) arrayList.get(i);
            t4dVar.d = f;
            f += t4dVar.a();
            if (text.getSpanStart(t4dVar) >= 0) {
                text.setSpan(t4dVar, text.getSpanStart(t4dVar), text.getSpanEnd(t4dVar), 33);
            }
            i++;
        }
        if (text.length() != 0 || this.J >= 1.0f) {
            s4dVar.setMinWidth((!z || text.length() <= 0) ? bm.M(24.0f) : bm.M(3.0f) + s4dVar.getPaddingRight() + s4dVar.getPaddingLeft());
        } else {
            float measureText = s4dVar.getPaint().measureText("0");
            int M = bm.M(24.0f);
            float f2 = this.N;
            s4dVar.setMinWidth(Math.max(M, s4dVar.getPaddingRight() + s4dVar.getPaddingLeft() + Math.round((T.getInterpolation(this.J) * (measureText - f2)) + f2)));
        }
        s4dVar.requestLayout();
        s4dVar.invalidate();
    }

    public final void d(c cVar, boolean z) {
        TL_wallet.currencyRate currencyrate;
        int i;
        TL_wallet.currencyRate currencyrate2;
        String str;
        n73 n73Var = cVar.h;
        boolean z2 = this.w && isAttachedToWindow() && isShown();
        boolean z3 = this.G;
        s4d s4dVar = this.c;
        mj mjVar = this.h;
        TextView textView = this.f;
        if (z3) {
            int i2 = z ? gyb.Ul : gyb.xi;
            this.a = i2;
            cyb cybVar = this.F;
            int u0 = gyb.u0(i2, cybVar);
            izb.X(textView, z ? gyb.Ul : gyb.xi, cybVar);
            mjVar.c.v(u0, z2);
            mjVar.invalidate();
            izb.v(s4dVar, this.a, cybVar);
            izb.l(s4dVar, 36, this.a, cybVar);
            ezb K = izb.K(0.3f, z ? gyb.Ul : gyb.xi);
            izb.n(s4dVar, 3, K.a, -1, 2, K.d, cybVar);
        }
        TL_wallet.currencyRate j = n73Var.j();
        String g = n73Var.g();
        boolean equals = TextUtils.equals(g, "USD");
        String str2 = (j == null || TextUtils.isEmpty(j.symbol)) ? equals ? "$" : g : j.symbol;
        boolean z4 = z && (j == null ? equals : j.symbolLeft);
        boolean z5 = j != null && j.spaceBetween;
        boolean z6 = (this.x == z && this.y == z4 && (!z4 || TextUtils.equals(textView.getText(), str2))) ? false : true;
        if (z4) {
            textView.setText(str2);
            currencyrate = j;
            textView.getLayoutParams().width = (int) Math.ceil(textView.getPaint().measureText(str2));
            textView.requestLayout();
        } else {
            currencyrate = j;
        }
        this.x = z;
        this.y = z4;
        if (!z) {
            i = bm.M(59.0f);
        } else if (z4) {
            i = ((int) Math.ceil(textView.getPaint().measureText(str2))) + (z5 ? bm.M(8.0f) : 0);
        } else {
            i = 0;
        }
        this.E = i;
        if (z6 || !this.w) {
            a(z2 && z6);
        }
        this.w = true;
        if (!z) {
            g = ki6.M0(2131749254, null);
        } else if (!z4) {
            g = str2;
        }
        mjVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) mjVar.getLayoutParams();
        layoutParams.leftMargin = (!z || z4 || z5) ? bm.M(4.0f) : 0;
        mjVar.setLayoutParams(layoutParams);
        if (!z || currencyrate == null) {
            currencyrate2 = currencyrate;
            str = ",";
        } else {
            currencyrate2 = currencyrate;
            str = currencyrate2.thousandsSeparator;
            if (str == null) {
                str = "";
            }
        }
        String str3 = (!z || currencyrate2 == null || TextUtils.isEmpty(currencyrate2.decimalSeparator)) ? "." : currencyrate2.decimalSeparator;
        if (TextUtils.equals(this.Q, str) && TextUtils.equals(this.R, str3)) {
            return;
        }
        b();
        this.Q = str;
        this.R = str3;
        f(s4dVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        t2d t2dVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - t2dVar.getLeft()) - (t2dVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(ss9.e(t2dVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - t2dVar.getTop(), f3) - (bm.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        mj mjVar = this.h;
        int visibility = mjVar.getVisibility();
        s4d s4dVar = this.c;
        float A = (1.0f - f2) * zu2.A(s4dVar.getLeft(), visibility == 8 ? s4dVar.getRight() : mjVar.getRight(), 2.0f, width);
        s4dVar.setTranslationX(A);
        mjVar.setTranslationX(A);
        s4dVar.setAlpha(f2);
        mjVar.setAlpha(f2);
        t2dVar.setEnabled(z && !this.x);
        t2dVar.setIntroProgress(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0188  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Editable editable) {
        byte b;
        float f;
        int max;
        s4d s4dVar;
        int i;
        boolean z;
        boolean z2;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3;
        boolean z3;
        String obj = editable.toString();
        int i4 = 0;
        while (i4 < Math.min(obj.length(), this.L.length()) && obj.charAt(i4) == this.L.charAt(i4)) {
            i4++;
        }
        int i5 = 0;
        while (true) {
            b = 1;
            if (i5 >= Math.min(obj.length(), this.L.length()) - i4) {
                break;
            }
            char charAt = obj.charAt((obj.length() - i5) - 1);
            String str = this.L;
            if (charAt != str.charAt((str.length() - i5) - 1)) {
                break;
            } else {
                i5++;
            }
        }
        int length = (this.L.length() - i4) - i5;
        int length2 = (obj.length() - i4) - i5;
        ArrayList arrayList3 = this.H;
        ArrayList arrayList4 = new ArrayList(arrayList3);
        v4d v4dVar = (arrayList4.isEmpty() && this.L.isEmpty() && obj.startsWith("0")) ? new v4d(this, 0.0f) : null;
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        int size = arrayList4.size();
        float f2 = 0.0f;
        int i6 = 0;
        while (i6 < size) {
            Object obj2 = arrayList4.get(i6);
            i6++;
            int i7 = size;
            t4d t4dVar = (t4d) obj2;
            int i8 = length2;
            arrayList5.add(t4dVar.h.c());
            arrayList8.add(Integer.valueOf(t4dVar.a()));
            f2 += t4dVar.a();
            v4d v4dVar2 = t4dVar.n;
            if (v4dVar2 != null) {
                arrayList6.add(v4dVar2.c());
                arrayList7.add(t4dVar.b);
            }
            length2 = i8;
            size = i7;
        }
        int i9 = length2;
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.I = null;
        }
        Object[] objArr = (t4d[]) editable.getSpans(0, editable.length(), t4d.class);
        int i10 = 0;
        for (int length3 = objArr.length; i10 < length3; length3 = length3) {
            editable.removeSpan(objArr[i10]);
            i10++;
        }
        arrayList3.clear();
        ArrayList arrayList9 = this.M;
        arrayList9.clear();
        int max2 = Math.max(obj.indexOf(46), obj.indexOf(44));
        int length4 = max2 < 0 ? obj.length() : max2;
        v4d v4dVar3 = v4dVar;
        if (this.Q.isEmpty()) {
            f = f2;
            max = 0;
        } else {
            f = f2;
            max = Math.max(0, (length4 - 1) / 3);
        }
        this.K = 0.0f;
        boolean isAttachedToWindow = isAttachedToWindow();
        s4d s4dVar2 = this.c;
        if (isAttachedToWindow) {
            s4dVar = s4dVar2;
            i = max;
            if (s4dVar.getSelectionStart() == s4dVar.getSelectionEnd()) {
                z = true;
                boolean[] zArr = new boolean[arrayList4.size()];
                z2 = z;
                boolean[] zArr2 = new boolean[arrayList6.size()];
                i2 = 0;
                int i11 = 0;
                int i12 = 0;
                while (i2 < obj.length()) {
                    int i13 = i2 < i4 ? i2 : i2 >= i4 + i9 ? (i2 - i9) + length : -1;
                    ArrayList arrayList10 = arrayList7;
                    boolean z4 = i13 >= 0 && i13 < arrayList4.size();
                    if (z4) {
                        zArr[i13] = true;
                    }
                    boolean z5 = z4;
                    boolean z6 = !this.Q.isEmpty() && i2 > 0 && i2 < length4 && (length4 - i2) % 3 == 0;
                    int i14 = length4;
                    ArrayList arrayList11 = arrayList9;
                    String valueOf = i2 == max2 ? this.R : String.valueOf(obj.charAt(i2));
                    if (max2 < 0 || i2 < max2) {
                        i3 = max2;
                        z3 = false;
                    } else {
                        i3 = max2;
                        z3 = true;
                    }
                    t4d t4dVar2 = new t4d(this, valueOf, z6, z3);
                    float measureText = z6 ? s4dVar.getPaint().measureText(this.Q) : 0.0f;
                    TextPaint paint = s4dVar.getPaint();
                    float f3 = measureText;
                    float textSize = paint.getTextSize();
                    boolean z7 = z6;
                    if (t4dVar2.c) {
                        paint.setTextSize((28.0f * textSize) / 44.0f);
                    }
                    float measureText2 = paint.measureText(t4dVar2.b) + paint.measureText(t4dVar2.a);
                    paint.setTextSize(textSize);
                    t4dVar2.f = (int) Math.ceil(measureText2);
                    t4dVar2.e = z5 ? ((Integer) arrayList8.get(i13)).intValue() : 0;
                    if (i2 == 0 && v4dVar3 != null) {
                        t4dVar2.e = t4dVar2.f;
                    }
                    if (this.G && i2 == 0 && this.L.isEmpty() && arrayList4.isEmpty()) {
                        t4dVar2.e = (int) Math.ceil(s4dVar.getPaint().measureText("0"));
                    }
                    i11 += t4dVar2.e;
                    t4dVar2.h = new v4d(this, z5 ? (v4d) arrayList5.get(i13) : i2 == 0 ? v4dVar3 : null, this.K + f3, false);
                    if (z7) {
                        int i15 = i12 + 1;
                        int size2 = (arrayList6.size() - i) + i12;
                        if (size2 >= 0) {
                            zArr2[size2] = true;
                        }
                        t4dVar2.n = new v4d(this, size2 >= 0 ? (v4d) arrayList6.get(size2) : null, this.K, false);
                        i12 = i15;
                    }
                    arrayList3.add(t4dVar2);
                    this.K += t4dVar2.f;
                    int i16 = i2 + 1;
                    editable.setSpan(t4dVar2, i2, i16, 33);
                    i2 = i16;
                    arrayList7 = arrayList10;
                    length4 = i14;
                    arrayList9 = arrayList11;
                    max2 = i3;
                }
                ArrayList arrayList12 = arrayList9;
                ArrayList arrayList13 = arrayList7;
                if (!arrayList3.isEmpty()) {
                    t4d t4dVar3 = (t4d) arrayList3.get(Math.min(i4, arrayList3.size() - 1));
                    t4dVar3.e = Math.max(0, Math.round(f) - i11) + t4dVar3.e;
                }
                if (z2) {
                    int i17 = 0;
                    while (i17 < arrayList4.size()) {
                        if (zArr[i17] || (obj.isEmpty() && i17 == 0 && ((t4d) arrayList4.get(i17)).a.equals("0"))) {
                            arrayList2 = arrayList12;
                        } else {
                            t4d t4dVar4 = (t4d) arrayList4.get(i17);
                            u4d u4dVar = new u4d(this, t4dVar4.a, t4dVar4.c, (v4d) arrayList5.get(i17));
                            arrayList2 = arrayList12;
                            arrayList2.add(u4dVar);
                        }
                        i17++;
                        arrayList12 = arrayList2;
                    }
                    ArrayList arrayList14 = arrayList12;
                    int i18 = 0;
                    while (i18 < arrayList6.size()) {
                        if (zArr2[i18]) {
                            arrayList = arrayList13;
                        } else {
                            arrayList = arrayList13;
                            arrayList14.add(new u4d(this, (String) arrayList.get(i18), false, (v4d) arrayList6.get(i18)));
                        }
                        i18++;
                        arrayList13 = arrayList;
                    }
                    if (obj.isEmpty() && !arrayList4.isEmpty()) {
                        this.N = f;
                    }
                }
                this.L = obj;
                this.J = !z2 ? 0.0f : 1.0f;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.I = ofFloat;
                    ofFloat.setDuration(320L);
                    this.I.setInterpolator(new LinearInterpolator());
                    this.I.addUpdateListener(new j4d(this, b));
                    this.I.start();
                }
                c();
            }
        } else {
            s4dVar = s4dVar2;
            i = max;
        }
        z = false;
        boolean[] zArr3 = new boolean[arrayList4.size()];
        z2 = z;
        boolean[] zArr22 = new boolean[arrayList6.size()];
        i2 = 0;
        int i112 = 0;
        int i122 = 0;
        while (i2 < obj.length()) {
        }
        ArrayList arrayList122 = arrayList9;
        ArrayList arrayList132 = arrayList7;
        if (!arrayList3.isEmpty()) {
        }
        if (z2) {
        }
        this.L = obj;
        this.J = !z2 ? 0.0f : 1.0f;
        if (z2) {
        }
        c();
    }

    public jo getCurrencyView() {
        return this.h;
    }

    public t2d getDiamondView() {
        return this.d;
    }

    public EditTextBoldCursor getEditText() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        b();
        a(false);
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        s4d s4dVar = this.c;
        int baseline = s4dVar.getBaseline() + s4dVar.getTop();
        TextView textView = this.f;
        if (textView.getVisibility() == 0) {
            textView.setTranslationY(((baseline - this.e.getTop()) - textView.getTop()) - textView.getBaseline());
        }
        this.h.setTranslationY((baseline - r0.getTop()) - r0.getBaseline());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(0, makeMeasureSpec);
        float min = Math.min(1.0f, getMeasuredWidth() / Math.max(1, linearLayout.getMeasuredWidth()));
        linearLayout.setPivotX(linearLayout.getMeasuredWidth() / 2.0f);
        linearLayout.setPivotY(linearLayout.getMeasuredHeight() / 2.0f);
        linearLayout.setScaleX(min);
        linearLayout.setScaleY(min);
    }

    public void setAmountText(String str) {
        this.S = true;
        try {
            this.c.setText(str);
        } finally {
            this.S = false;
        }
    }

    public void setScaleProperty(float f) {
        this.P = 1.0f - Math.max(0.0f, Math.min(1.0f, f));
    }

    @Override // zxb
    public final void updateColors() {
        mj mjVar;
        s4d s4dVar = this.c;
        if (s4dVar != null) {
            try {
                int u0 = gyb.u0(this.a, this.F);
                s4dVar.setCursorColor(u0);
                s4dVar.setHandlesColor(u0);
                if (!this.G || (mjVar = this.h) == null) {
                    return;
                }
                mjVar.c.v(u0, false);
                mjVar.invalidate();
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
