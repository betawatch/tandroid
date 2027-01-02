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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class wse extends y34 {
    public iz7 A0;
    public int B0;
    public int C0;
    public Runnable D0;
    public boolean E0;
    public String F0;
    public final use v0;
    public ceb w0;
    public int x0;
    public int y0;
    public int z0;

    public wse(Context context, PointF pointF, int i, CharSequence charSequence, ceb cebVar, int i2) {
        super(context, pointF);
        this.A0 = iz7.e;
        this.y0 = i;
        use useVar = new use(this, context);
        this.v0 = useVar;
        jq7.i(useVar);
        useVar.setGravity(19);
        useVar.setBackgroundColor(0);
        useVar.setPadding(pm.M(7.0f), pm.M(7.0f), pm.M(7.0f), pm.M(7.0f));
        useVar.setClickable(false);
        useVar.setEnabled(false);
        useVar.setCursorColor(-1);
        useVar.setTextSize(0, this.y0);
        useVar.setCursorSize(pm.M(this.y0 * 0.4f));
        useVar.setText(charSequence);
        t();
        useVar.setTextColor(cebVar.a);
        useVar.setTypeface(null, 1);
        useVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            useVar.setImeOptions(285212672);
        } else {
            useVar.setImeOptions(TLObject.FLAG_28);
        }
        useVar.setFocusableInTouchMode(true);
        useVar.setInputType(TLObject.FLAG_14);
        useVar.setSingleLine(false);
        addView(useVar, f2i.e(-2, -2, 51));
        if (i3 >= 29) {
            useVar.setBreakStrategy(0);
        } else {
            useVar.setBreakStrategy(0);
        }
        setSwatch(cebVar);
        setType(i2);
        k();
        useVar.addTextChangedListener(new kx1(this));
    }

    @Override // y34
    public final x34 a() {
        return new vse(this, getContext());
    }

    public int getAlign() {
        return this.z0;
    }

    public int getBaseFontSize() {
        return this.y0;
    }

    public av3 getEditText() {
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

    @Override // y34
    public z69 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new z69();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (pm.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (pm.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = dja.e(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        use useVar = this.v0;
        return new z69(e, (positionY - (((M2 - useVar.getExtendedPaddingTop()) - pm.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + e) - e, (M2 - useVar.getExtendedPaddingBottom()) * scaleX);
    }

    public float getSelectionWidth() {
        return getMeasuredWidth();
    }

    @Override // y34
    public float getStickyPaddingBottom() {
        RectF rectF = this.v0.a2;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.bottom;
    }

    @Override // y34
    public float getStickyPaddingLeft() {
        RectF rectF = this.v0.a2;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.left;
    }

    @Override // y34
    public float getStickyPaddingRight() {
        RectF rectF = this.v0.a2;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.right;
    }

    @Override // y34
    public float getStickyPaddingTop() {
        RectF rectF = this.v0.a2;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.top;
    }

    public ceb getSwatch() {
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

    public iz7 getTypeface() {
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
        use useVar = this.v0;
        useVar.setEnabled(true);
        useVar.setClickable(true);
        useVar.requestFocus();
        useVar.setSelection(useVar.getText().length());
        pm.i3(new x7b(this, (byte) 12), 300L);
    }

    public void r() {
        use useVar = this.v0;
        useVar.clearFocus();
        useVar.setEnabled(false);
        useVar.setClickable(false);
        m();
    }

    public void s() {
        use useVar = this.v0;
        useVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i = this.w0.a;
        int i2 = this.x0;
        if (i2 == 0) {
            useVar.setFrameColor(i);
            i = pm.B(this.w0.a) >= 0.721f ? -16777216 : -1;
        } else if (i2 == 1) {
            useVar.setFrameColor(pm.B(i) >= 0.25f ? -1728053248 : -1711276033);
        } else if (i2 == 2) {
            useVar.setFrameColor(pm.B(i) >= 0.25f ? -16777216 : -1);
        } else {
            useVar.setFrameColor(0);
        }
        useVar.setTextColor(i);
        useVar.setCursorColor(i);
        useVar.setHandlesColor(i);
        useVar.setHighlightColor(eve.q1(0.4f, i));
    }

    public void setAlign(int i) {
        this.z0 = i;
    }

    public void setBaseFontSize(int i) {
        this.y0 = i;
        float f = i;
        use useVar = this.v0;
        useVar.setTextSize(0, f);
        useVar.setCursorSize(pm.M(f * 0.4f));
        if (useVar.getText() != null) {
            Editable text = useVar.getText();
            iw3[] iw3VarArr = (iw3[]) text.getSpans(0, text.length(), iw3.class);
            for (int i2 = 0; i2 < iw3VarArr.length; i2++) {
                iw3 iw3Var = iw3VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                iw3Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(iw3Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    iw3Var.c = abs;
                    if (abs == 0) {
                        iw3Var.c = pm.M(20.0f);
                    }
                }
                iw3VarArr[i2].b = 0.85f;
            }
            for (pn pnVar : (pn[]) text.getSpans(0, text.length(), pn.class)) {
                pnVar.replaceFontMetrics(getFontMetricsInt());
            }
            useVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.v0.setMaxWidth(i);
    }

    public void setSwatch(ceb cebVar) {
        this.w0 = new ceb(cebVar.b, cebVar.c, cebVar.a);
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
        Iterator it = iz7.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            iz7 iz7Var = (iz7) it.next();
            if (iz7Var.a.equals(str)) {
                setTypeface(iz7Var);
                str = null;
                break;
            }
        }
        this.F0 = str;
        m();
    }

    public void t() {
        use useVar = this.v0;
        if (useVar.getText().length() > 0) {
            useVar.setHint((CharSequence) null);
        } else {
            useVar.setHint(md6.M0(2131743544, null));
            useVar.setHintTextColor(1627389951);
        }
    }

    public void setTypeface(iz7 iz7Var) {
        this.A0 = iz7Var;
        if (iz7Var != null) {
            this.v0.setTypeface(iz7Var.b());
        }
        m();
    }

    public wse(Context context, wse wseVar, PointF pointF) {
        this(context, pointF, wseVar.y0, wseVar.getText(), wseVar.getSwatch(), wseVar.x0);
        setRotation(wseVar.getRotation());
        setScale(wseVar.getScale());
        setTypeface(wseVar.getTypeface());
        setAlign(wseVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.v0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = md6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.v0.setTextAlignment(i);
    }
}
