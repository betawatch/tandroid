// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yv extends FrameLayout implements stb, vw {
    public final gn5 a;
    public final vx b;
    public tw c;
    public final wv d;
    public final xv e;
    public TL_iv.pageBlockPreformatted f;
    public CharSequence h;
    public boolean n;
    public int r;
    public final Paint s;

    public yv(Activity activity, gn5 gn5Var, vx vxVar) {
        super(activity);
        this.s = new Paint();
        this.a = gn5Var;
        this.b = vxVar;
        wv wvVar = new wv(this, activity, gn5Var);
        this.d = wvVar;
        wvVar.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
        addView(wvVar, n0f.c(-2.0f, -1));
        xv xvVar = new xv(this, activity, gn5Var, vxVar);
        this.e = xvVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        int M = ul.M(16.0f);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        int M2 = ul.M(12.0f);
        layoutParams.bottomMargin = M2;
        layoutParams.topMargin = M2;
        yt7.i(xvVar);
        wvVar.addView(xvVar, layoutParams);
        wvVar.setOnScrollChangeListener(new vv(gn5Var, (byte) 0));
        setWillNotDraw(false);
    }

    private static void setDiffMarkerSpans(SpannableString spannableString) {
        int i = 0;
        while (i <= spannableString.length()) {
            int indexOf = TextUtils.indexOf((CharSequence) spannableString, '\n', i);
            if (indexOf < 0) {
                indexOf = spannableString.length();
            }
            int e = sp6.e(i, spannableString);
            if (e == 1) {
                spannableString.setSpan(new am2(19), i, i + 1, 33);
            } else if (e == 2) {
                spannableString.setSpan(new am2(20), i, i + 1, 33);
            } else if (e == 3 && indexOf > i) {
                spannableString.setSpan(new am2(6), i, indexOf, 33);
            }
            i = indexOf + 1;
        }
    }

    public final SpannableString a(CharSequence charSequence, String str) {
        SpannableString spannableString = new SpannableString(charSequence);
        setDiffMarkerSpans(spannableString);
        Pattern pattern = sp6.a;
        char[] cArr = new char[spannableString.length()];
        int i = 0;
        for (int i2 = 0; i2 <= spannableString.length(); i2++) {
            if (i2 >= spannableString.length() || spannableString.charAt(i2) == '\n') {
                int e = sp6.e(i, spannableString);
                int i3 = i;
                while (i3 < i2) {
                    cArr[i3] = (e == 3 || i3 == i) ? ' ' : spannableString.charAt(i3);
                    i3++;
                }
                if (i2 < spannableString.length()) {
                    cArr[i2] = '\n';
                }
                i = i2 + 1;
            }
        }
        String str2 = new String(cArr);
        qg2 qg2Var = new qg2(this, spannableString, (byte) 27);
        tt8 tt8Var = hm2.a;
        if (str2.length() == spannableString.length()) {
            String b = tt8.b(str);
            if (!b.isEmpty() && !str2.isEmpty()) {
                hm2.a.d(str2, b, new j92((Object) spannableString, (Object) qg2Var, (byte) 7));
            }
        }
        return spannableString;
    }

    public final /* synthetic */ void b(SpannableString spannableString) {
        setDiffMarkerSpans(spannableString);
        if (this.h == spannableString) {
            this.e.requestLayout();
            invalidate();
        }
    }

    @Override // vw
    public int getBoundLeft() {
        if (this.c == null) {
            return -1;
        }
        return er8.h(this.a, 18.0f, this.c.m() + ul.M(16.0f));
    }

    @Override // vw
    public int getBoundRight() {
        if (this.c == null) {
            return -1;
        }
        return er8.C(this.a, 18.0f, this.c.n() + ul.M(16.0f));
    }

    @Override // vw
    public int getLastLineBoundRight() {
        if (this.c == null) {
            return -1;
        }
        return er8.C(this.a, 18.0f, this.c.o() + ul.M(16.0f));
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return er8.a(this);
    }

    @Override // android.view.View, aub
    public final void invalidate() {
        this.e.invalidate();
        super.invalidate();
    }

    @Override // stb
    public final void j(ArrayList arrayList) {
        tw twVar = this.c;
        if (twVar != null) {
            arrayList.add(twVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        StaticLayout staticLayout;
        TL_iv.pageBlockPreformatted pageblockpreformatted = this.f;
        if (pageblockpreformatted != null) {
            if (!pageblockpreformatted.diff) {
                canvas.drawRect(0.0f, pageblockpreformatted.continuesPrev ? 0.0f : ul.M(8.0f), getMeasuredWidth(), getMeasuredHeight() - (this.f.continuesNext ? 0 : ul.M(8.0f)), o.r1);
                return;
            }
            tw twVar = this.c;
            if (twVar == null || (staticLayout = twVar.d) == null) {
                return;
            }
            CharSequence text = staticLayout.getText();
            int top = this.e.getTop() + this.d.getTop();
            int lineCount = staticLayout.getLineCount();
            int i = 0;
            while (i < lineCount) {
                int e = sp6.e(staticLayout.getLineStart(i), text);
                Paint paint = this.s;
                if (e == 1) {
                    paint.setColor(640993113);
                } else if (e == 2) {
                    paint.setColor(654261040);
                } else {
                    i++;
                }
                canvas.drawRect(0.0f, staticLayout.getLineTop(i) + top, getMeasuredWidth(), staticLayout.getLineBottom(i) + top + (i == lineCount + (-1) ? this.r : 0), paint);
                i++;
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        tw twVar = this.c;
        if (twVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754866, o.g(this.a, this.b, twVar)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        wv wvVar = this.d;
        wvVar.measure(makeMeasureSpec, 0);
        setMeasuredDimension(size, wvVar.getMeasuredHeight());
    }

    public void setBlock(TL_iv.pageBlockPreformatted pageblockpreformatted) {
        vx vxVar;
        this.h = null;
        this.f = pageblockpreformatted;
        this.n = true;
        int i = (!pageblockpreformatted.diff || (vxVar = this.b) == null) ? 0 : vxVar.I;
        wv wvVar = this.d;
        wvVar.setScrollX(i);
        this.n = false;
        wvVar.setHorizontalScrollBarEnabled(!pageblockpreformatted.diff);
        wvVar.setPadding(0, pageblockpreformatted.continuesPrev ? 0 : ul.M(8.0f), 0, pageblockpreformatted.continuesNext ? 0 : ul.M(8.0f));
        xv xvVar = this.e;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xvVar.getLayoutParams();
        marginLayoutParams.topMargin = pageblockpreformatted.continuesPrev ? 0 : ul.M(12.0f);
        marginLayoutParams.bottomMargin = pageblockpreformatted.continuesNext ? 0 : ul.M(12.0f);
        xvVar.requestLayout();
    }
}
