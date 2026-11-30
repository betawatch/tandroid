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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ywc extends FrameLayout implements hqb {
    public static final t43 T = t43.h;
    public int E;
    public final kqb F;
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
    public final twc c;
    public final uuc d;
    public final FrameLayout e;
    public final TextView f;
    public final ri h;
    public ValueAnimator n;
    public hsa r;
    public hsa s;
    public boolean w;
    public boolean x;
    public boolean y;

    public ywc(Context context, kqb kqbVar) {
        super(context);
        int i = pqb.Fi;
        this.a = i;
        this.H = new ArrayList();
        this.J = 1.0f;
        this.L = "";
        this.M = new ArrayList();
        this.P = 0.5f;
        this.Q = ",";
        this.R = ".";
        this.F = kqbVar;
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
        addView(linearLayout, que.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(gl.M(1.0f));
        linearLayout.addView(frameLayout, que.r(59, 60, 16));
        this.E = gl.M(59.0f);
        uuc uucVar = new uuc(60, context, true);
        this.d = uucVar;
        uucVar.g();
        frameLayout.addView(uucVar, que.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i2 = pqb.z6;
        nrb.X(textView, i2, kqbVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(gl.o1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, que.e(-2, 60, 19));
        twc twcVar = new twc(this, context);
        this.c = twcVar;
        nrb.X(twcVar, pqb.G6, kqbVar);
        nrb.D(twcVar, i2, kqbVar);
        twcVar.setHint("0");
        twcVar.setTextSize(1, 44.0f);
        twcVar.setTypeface(gl.o1("fonts/gram.ttf"));
        twcVar.setIncludeFontPadding(false);
        twcVar.setSingleLine(true);
        twcVar.setGravity(21);
        twcVar.setBackground(null);
        twcVar.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
        twcVar.setMinWidth(gl.M(24.0f));
        twcVar.setHorizontallyScrolling(true);
        twcVar.setCursorWidth(3.0f);
        twcVar.setCursorSize(gl.M(48.0f));
        pqb.v0(i, kqbVar);
        nrb.l(twcVar, 30, i, kqbVar);
        nrb.l(twcVar, 36, i, kqbVar);
        jrb K = nrb.K(0.3f, i);
        nrb.n(twcVar, 3, K.a, -1, 2, K.d, kqbVar);
        twcVar.setAllowDrawCursor(true);
        twcVar.setInputType(8194);
        twcVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        twcVar.setImeOptions(33554438);
        linearLayout.addView(twcVar, que.r(-2, 60, 16));
        ri riVar = new ri(context, false, true, false, true, true);
        this.h = riVar;
        riVar.c.m(0.35f, 420L, 3.5f, t43.h);
        riVar.setScaleProperty(0.2f);
        riVar.setAllowCancel(true);
        riVar.getDrawable().c0 = new snc(riVar, (byte) 15);
        riVar.setTextColor(pqb.v0(this.a, kqbVar));
        riVar.setTextSize(gl.M(28.0f));
        riVar.setTypeface(gl.o1("fonts/gram.ttf"));
        riVar.setGravity(3);
        riVar.getDrawable().T = false;
        riVar.c(sc6.M0(2131749279, null), false, true);
        linearLayout.addView(riVar, que.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new ava(this, (byte) 28));
        twcVar.addTextChangedListener(new v02(this, (byte) 1));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.n.cancel();
            this.n = null;
        }
        hsa hsaVar = this.r;
        if (hsaVar != null) {
            hsaVar.d();
        }
        hsa hsaVar2 = this.s;
        if (hsaVar2 != null) {
            hsaVar2.d();
        }
        TextView textView = this.f;
        uuc uucVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            uucVar.setAlpha(this.x ? 0.0f : 1.0f);
            textView.setAlpha(this.y ? 1.0f : 0.0f);
            uucVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            uucVar.setEnabled(!this.x);
            uucVar.setVisibility(this.x ? 4 : 0);
            textView.setVisibility(this.y ? (byte) 0 : (byte) 4);
            frameLayout.getLayoutParams().width = this.E;
            frameLayout.requestLayout();
            return;
        }
        int i = frameLayout.getLayoutParams().width;
        float alpha = uucVar.getAlpha();
        float alpha2 = textView.getAlpha();
        float f = this.x ? 0.0f : 1.0f;
        float f2 = this.y ? 1.0f : 0.0f;
        if (alpha > 0.0f || f > 0.0f) {
            uucVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        uucVar.setEnabled(!this.x);
        float f3 = this.x ? 24.0f : -24.0f;
        if (uucVar.getAlpha() < 0.01f) {
            uucVar.setConversionWobble(f3);
        }
        hsa hsaVar3 = new hsa(new tl4(uucVar.getConversionWobble()));
        isa isaVar = new isa(0.0f);
        isaVar.a(0.3f);
        isaVar.b(180.0f);
        hsaVar3.m = isaVar;
        hsaVar3.f(0.1f);
        hsaVar3.a = (-f3) * 10.0f;
        hsaVar3.b(new h10(this, (byte) 22));
        hsaVar3.h();
        this.s = hsaVar3;
        float f4 = this.x ? 18.0f : -18.0f;
        textView.setPivotX(textView.getLayoutParams().width / 2.0f);
        textView.setPivotY(0.0f);
        if (textView.getAlpha() < 0.01f) {
            textView.setRotation(f4);
        }
        hsa hsaVar4 = new hsa(textView, hsa.s);
        isa isaVar2 = new isa(0.0f);
        isaVar2.a(0.3f);
        isaVar2.b(180.0f);
        hsaVar4.m = isaVar2;
        hsaVar4.a = (-f4) * 10.0f;
        hsaVar4.h();
        this.r = hsaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new c27(this, alpha, f, alpha2, f2, i, (byte) 1));
        this.n.addListener(new uwc(this, r0));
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
        twc twcVar = this.c;
        Editable text = twcVar.getText();
        boolean z = this.G;
        if (z) {
            CharSequence charSequence = text.length() == 0 ? "0" : null;
            if (!TextUtils.equals(twcVar.getHint(), charSequence)) {
                twcVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            vwc vwcVar = (vwc) arrayList.get(i);
            vwcVar.d = f;
            f += vwcVar.a();
            if (text.getSpanStart(vwcVar) >= 0) {
                text.setSpan(vwcVar, text.getSpanStart(vwcVar), text.getSpanEnd(vwcVar), 33);
            }
            i++;
        }
        if (text.length() != 0 || this.J >= 1.0f) {
            twcVar.setMinWidth((!z || text.length() <= 0) ? gl.M(24.0f) : gl.M(3.0f) + twcVar.getPaddingRight() + twcVar.getPaddingLeft());
        } else {
            float measureText = twcVar.getPaint().measureText("0");
            int M = gl.M(24.0f);
            float f2 = this.N;
            twcVar.setMinWidth(Math.max(M, twcVar.getPaddingRight() + twcVar.getPaddingLeft() + Math.round((T.getInterpolation(this.J) * (measureText - f2)) + f2)));
        }
        twcVar.requestLayout();
        twcVar.invalidate();
    }

    public final void d(c cVar, boolean z) {
        TL_wallet.currencyRate currencyrate;
        int i;
        TL_wallet.currencyRate currencyrate2;
        String str;
        b53 b53Var = cVar.h;
        boolean z2 = this.w && isAttachedToWindow() && isShown();
        boolean z3 = this.G;
        twc twcVar = this.c;
        ri riVar = this.h;
        TextView textView = this.f;
        if (z3) {
            int i2 = z ? pqb.cm : pqb.Fi;
            this.a = i2;
            kqb kqbVar = this.F;
            int v0 = pqb.v0(i2, kqbVar);
            nrb.X(textView, z ? pqb.cm : pqb.Fi, kqbVar);
            riVar.c.v(v0, z2);
            riVar.invalidate();
            nrb.v(twcVar, this.a, kqbVar);
            nrb.l(twcVar, 36, this.a, kqbVar);
            jrb K = nrb.K(0.3f, z ? pqb.cm : pqb.Fi);
            nrb.n(twcVar, 3, K.a, -1, 2, K.d, kqbVar);
        }
        TL_wallet.currencyRate j = b53Var.j();
        String g = b53Var.g();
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
            i = gl.M(59.0f);
        } else if (z4) {
            i = ((int) Math.ceil(textView.getPaint().measureText(str2))) + (z5 ? gl.M(8.0f) : 0);
        } else {
            i = 0;
        }
        this.E = i;
        if (z6 || !this.w) {
            a(z2 && z6);
        }
        this.w = true;
        if (!z) {
            g = sc6.M0(2131749279, null);
        } else if (!z4) {
            g = str2;
        }
        riVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) riVar.getLayoutParams();
        layoutParams.leftMargin = (!z || z4 || z5) ? gl.M(4.0f) : 0;
        riVar.setLayoutParams(layoutParams);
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
        f(twcVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        uuc uucVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - uucVar.getLeft()) - (uucVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(ck9.e(uucVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - uucVar.getTop(), f3) - (gl.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        ri riVar = this.h;
        int visibility = riVar.getVisibility();
        twc twcVar = this.c;
        float left = (1.0f - f2) * (width - ((twcVar.getLeft() + (visibility == 8 ? twcVar.getRight() : riVar.getRight())) / 2.0f));
        twcVar.setTranslationX(left);
        riVar.setTranslationX(left);
        twcVar.setAlpha(f2);
        riVar.setAlpha(f2);
        uucVar.setEnabled(z && !this.x);
        uucVar.setIntroProgress(f);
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
        float f;
        int max;
        twc twcVar;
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
        while (i5 < Math.min(obj.length(), this.L.length()) - i4) {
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
        xwc xwcVar = (arrayList4.isEmpty() && this.L.isEmpty() && obj.startsWith("0")) ? new xwc(this, 0.0f) : null;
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
            vwc vwcVar = (vwc) obj2;
            int i8 = length2;
            arrayList5.add(vwcVar.h.c());
            arrayList8.add(Integer.valueOf(vwcVar.a()));
            f2 += vwcVar.a();
            xwc xwcVar2 = vwcVar.n;
            if (xwcVar2 != null) {
                arrayList6.add(xwcVar2.c());
                arrayList7.add(vwcVar.b);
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
        Object[] objArr = (vwc[]) editable.getSpans(0, editable.length(), vwc.class);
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
        xwc xwcVar3 = xwcVar;
        if (this.Q.isEmpty()) {
            f = f2;
            max = 0;
        } else {
            f = f2;
            max = Math.max(0, (length4 - 1) / 3);
        }
        this.K = 0.0f;
        boolean isAttachedToWindow = isAttachedToWindow();
        twc twcVar2 = this.c;
        if (isAttachedToWindow) {
            twcVar = twcVar2;
            i = max;
            if (twcVar.getSelectionStart() == twcVar.getSelectionEnd()) {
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
                    vwc vwcVar2 = new vwc(this, valueOf, z6, z3);
                    float measureText = z6 ? twcVar.getPaint().measureText(this.Q) : 0.0f;
                    TextPaint paint = twcVar.getPaint();
                    float f3 = measureText;
                    float textSize = paint.getTextSize();
                    boolean z7 = z6;
                    if (vwcVar2.c) {
                        paint.setTextSize((28.0f * textSize) / 44.0f);
                    }
                    float measureText2 = paint.measureText(vwcVar2.b) + paint.measureText(vwcVar2.a);
                    paint.setTextSize(textSize);
                    vwcVar2.f = (int) Math.ceil(measureText2);
                    vwcVar2.e = z5 ? ((Integer) arrayList8.get(i13)).intValue() : 0;
                    if (i2 == 0 && xwcVar3 != null) {
                        vwcVar2.e = vwcVar2.f;
                    }
                    if (this.G && i2 == 0 && this.L.isEmpty() && arrayList4.isEmpty()) {
                        vwcVar2.e = (int) Math.ceil(twcVar.getPaint().measureText("0"));
                    }
                    i11 += vwcVar2.e;
                    vwcVar2.h = new xwc(this, z5 ? (xwc) arrayList5.get(i13) : i2 == 0 ? xwcVar3 : null, this.K + f3, false);
                    if (z7) {
                        int i15 = i12 + 1;
                        int size2 = (arrayList6.size() - i) + i12;
                        if (size2 >= 0) {
                            zArr2[size2] = true;
                        }
                        vwcVar2.n = new xwc(this, size2 >= 0 ? (xwc) arrayList6.get(size2) : null, this.K, false);
                        i12 = i15;
                    }
                    arrayList3.add(vwcVar2);
                    this.K += vwcVar2.f;
                    int i16 = i2 + 1;
                    editable.setSpan(vwcVar2, i2, i16, 33);
                    i2 = i16;
                    arrayList7 = arrayList10;
                    length4 = i14;
                    arrayList9 = arrayList11;
                    max2 = i3;
                }
                ArrayList arrayList12 = arrayList9;
                ArrayList arrayList13 = arrayList7;
                if (!arrayList3.isEmpty()) {
                    vwc vwcVar3 = (vwc) arrayList3.get(Math.min(i4, arrayList3.size() - 1));
                    vwcVar3.e = Math.max(0, Math.round(f) - i11) + vwcVar3.e;
                }
                if (z2) {
                    int i17 = 0;
                    while (i17 < arrayList4.size()) {
                        if (zArr[i17] || (obj.isEmpty() && i17 == 0 && ((vwc) arrayList4.get(i17)).a.equals("0"))) {
                            arrayList2 = arrayList12;
                        } else {
                            vwc vwcVar4 = (vwc) arrayList4.get(i17);
                            wwc wwcVar = new wwc(this, vwcVar4.a, vwcVar4.c, (xwc) arrayList5.get(i17));
                            arrayList2 = arrayList12;
                            arrayList2.add(wwcVar);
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
                            arrayList14.add(new wwc(this, (String) arrayList.get(i18), false, (xwc) arrayList6.get(i18)));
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
                    this.I.addUpdateListener(new h2c(this, (byte) 18));
                    this.I.start();
                }
                c();
            }
        } else {
            twcVar = twcVar2;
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

    public hn getCurrencyView() {
        return this.h;
    }

    public uuc getDiamondView() {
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
        twc twcVar = this.c;
        int baseline = twcVar.getBaseline() + twcVar.getTop();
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

    @Override // hqb
    public final void updateColors() {
        ri riVar;
        twc twcVar = this.c;
        if (twcVar != null) {
            try {
                int v0 = pqb.v0(this.a, this.F);
                twcVar.setCursorColor(v0);
                twcVar.setHandlesColor(v0);
                if (!this.G || (riVar = this.h) == null) {
                    return;
                }
                riVar.c.v(v0, false);
                riVar.invalidate();
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
