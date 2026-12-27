// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ynd extends cb4 {
    public jb8 A0;
    public int B0;
    public int C0;
    public Runnable D0;
    public boolean E0;
    public String F0;
    public final wnd v0;
    public ezb w0;
    public int x0;
    public int y0;
    public int z0;

    public ynd(Context context, PointF pointF, int i, CharSequence charSequence, ezb ezbVar, int i2) {
        super(context, pointF);
        this.A0 = jb8.e;
        this.y0 = i;
        wnd wndVar = new wnd(this, context);
        this.v0 = wndVar;
        q28.i(wndVar);
        wndVar.setGravity(19);
        wndVar.setBackgroundColor(0);
        wndVar.setPadding(an.M(7.0f), an.M(7.0f), an.M(7.0f), an.M(7.0f));
        wndVar.setClickable(false);
        wndVar.setEnabled(false);
        wndVar.setCursorColor(-1);
        wndVar.setTextSize(0, this.y0);
        wndVar.setCursorSize(an.M(this.y0 * 0.4f));
        wndVar.setText(charSequence);
        t();
        wndVar.setTextColor(ezbVar.a);
        wndVar.setTypeface(null, 1);
        wndVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            wndVar.setImeOptions(285212672);
        } else {
            wndVar.setImeOptions(TLObject.FLAG_28);
        }
        wndVar.setFocusableInTouchMode(true);
        wndVar.setInputType(TLObject.FLAG_14);
        wndVar.setSingleLine(false);
        addView(wndVar, hyg.e(-2, -2, 51));
        if (i3 >= 29) {
            wndVar.setBreakStrategy(0);
        } else {
            wndVar.setBreakStrategy(0);
        }
        setSwatch(ezbVar);
        setType(i2);
        k();
        wndVar.addTextChangedListener(new r02(this));
    }

    @Override // cb4
    public final bb4 a() {
        return new xnd(this, getContext());
    }

    public int getAlign() {
        return this.z0;
    }

    public int getBaseFontSize() {
        return this.y0;
    }

    public b14 getEditText() {
        return this.v0;
    }

    public View getFocusedView() {
        return this.v0;
    }

    public Paint.FontMetricsInt getFontMetricsInt() {
        return this.v0.getPaint().getFontMetricsInt();
    }

    public float getFontSize() {
        return this.v0.getTextSize();
    }

    @Override // cb4
    public nm9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new nm9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (an.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (an.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float u = dd9.u(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        wnd wndVar = this.v0;
        return new nm9(u, (positionY - (((M2 - wndVar.getExtendedPaddingTop()) - an.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + u) - u, (M2 - wndVar.getExtendedPaddingBottom()) * scaleX);
    }

    public float getSelectionWidth() {
        return getMeasuredWidth();
    }

    @Override // cb4
    public float getStickyPaddingBottom() {
        RectF rectF = this.v0.a2;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.bottom;
    }

    @Override // cb4
    public float getStickyPaddingLeft() {
        RectF rectF = this.v0.a2;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.left;
    }

    @Override // cb4
    public float getStickyPaddingRight() {
        RectF rectF = this.v0.a2;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.right;
    }

    @Override // cb4
    public float getStickyPaddingTop() {
        RectF rectF = this.v0.a2;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.top;
    }

    public ezb getSwatch() {
        return this.w0;
    }

    public CharSequence getText() {
        return this.v0.getText();
    }

    public int getTextSize() {
        return (int) this.v0.getTextSize();
    }

    public int getType() {
        return this.x0;
    }

    public jb8 getTypeface() {
        return this.A0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        k();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        k();
    }

    public void q() {
        wnd wndVar = this.v0;
        wndVar.setEnabled(true);
        wndVar.setClickable(true);
        wndVar.requestFocus();
        wndVar.setSelection(wndVar.getText().length());
        an.i3(new ptb(this, (byte) 11), 300L);
    }

    public void r() {
        wnd wndVar = this.v0;
        wndVar.clearFocus();
        wndVar.setEnabled(false);
        wndVar.setClickable(false);
        m();
    }

    public void s() {
        wnd wndVar = this.v0;
        wndVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i = this.w0.a;
        int i2 = this.x0;
        if (i2 == 0) {
            wndVar.setFrameColor(i);
            i = an.B(this.w0.a) >= 0.721f ? -16777216 : -1;
        } else if (i2 == 1) {
            wndVar.setFrameColor(an.B(i) >= 0.25f ? -1728053248 : -1711276033);
        } else if (i2 == 2) {
            wndVar.setFrameColor(an.B(i) >= 0.25f ? -16777216 : -1);
        } else {
            wndVar.setFrameColor(0);
        }
        wndVar.setTextColor(i);
        wndVar.setCursorColor(i);
        wndVar.setHandlesColor(i);
        wndVar.setHighlightColor(fqd.q1(0.4f, i));
    }

    public void setAlign(int i) {
        this.z0 = i;
    }

    public void setBaseFontSize(int i) {
        this.y0 = i;
        float f = i;
        wnd wndVar = this.v0;
        wndVar.setTextSize(0, f);
        wndVar.setCursorSize(an.M(f * 0.4f));
        if (wndVar.getText() != null) {
            Editable text = wndVar.getText();
            l24[] l24VarArr = (l24[]) text.getSpans(0, text.length(), l24.class);
            for (int i2 = 0; i2 < l24VarArr.length; i2++) {
                l24 l24Var = l24VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                l24Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(l24Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    l24Var.c = abs;
                    if (abs == 0) {
                        l24Var.c = an.M(20.0f);
                    }
                }
                l24VarArr[i2].b = 0.85f;
            }
            for (ao aoVar : (ao[]) text.getSpans(0, text.length(), ao.class)) {
                aoVar.replaceFontMetrics(getFontMetricsInt());
            }
            wndVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.v0.setMaxWidth(i);
    }

    public void setSwatch(ezb ezbVar) {
        this.w0 = new ezb(ezbVar.b, ezbVar.c, ezbVar.a);
        s();
    }

    public void setText(CharSequence charSequence) {
        this.v0.setText(charSequence);
        t();
    }

    public void setType(int i) {
        this.x0 = i;
        s();
    }

    public void setTypeface(String str) {
        Iterator it = jb8.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            jb8 jb8Var = (jb8) it.next();
            if (jb8Var.a.equals(str)) {
                setTypeface(jb8Var);
                str = null;
                break;
            }
        }
        this.F0 = str;
        m();
    }

    public void t() {
        wnd wndVar = this.v0;
        if (wndVar.getText().length() > 0) {
            wndVar.setHint((CharSequence) null);
        } else {
            wndVar.setHint(oo6.M0(2131743642, null));
            wndVar.setHintTextColor(1627389951);
        }
    }

    public void setTypeface(jb8 jb8Var) {
        this.A0 = jb8Var;
        if (jb8Var != null) {
            this.v0.setTypeface(jb8Var.b());
        }
        m();
    }

    public ynd(Context context, ynd yndVar, PointF pointF) {
        this(context, pointF, yndVar.y0, yndVar.getText(), yndVar.getSwatch(), yndVar.x0);
        setRotation(yndVar.getRotation());
        setScale(yndVar.getScale());
        setTypeface(yndVar.getTypeface());
        setAlign(yndVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.v0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = oo6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.v0.setTextAlignment(i);
    }
}
