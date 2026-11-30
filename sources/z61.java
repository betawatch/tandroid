// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class z61 extends FrameLayout implements hq7 {
    public u61 a;
    public final trb b;
    public final TextView c;
    public final in d;
    public final de0 e;
    public boolean f;
    public boolean h;
    public yg2 n;

    public z61(Context context, trb trbVar) {
        super(context);
        this.b = trbVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((xd6.a0 ? 5 : 3) | 16);
        vsb.X(textView, xrb.G6, trbVar);
        boolean z = xd6.a0;
        addView(textView, rwe.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 72.0f, 0.0f, z ? 72.0f : 21.0f, 0.0f));
        in inVar = new in(context, true, true, !xd6.a0);
        this.d = inVar;
        inVar.b(0.55f, 320L, v43.h);
        inVar.setTextSize(hl.M(16.0f));
        inVar.setGravity((xd6.a0 ? 3 : 5) | 16);
        vsb.U(inVar, xrb.I6, trbVar);
        boolean z2 = xd6.a0;
        addView(inVar, rwe.d(-2, -1.0f, (z2 ? 3 : 5) | 48, z2 ? 21.0f : 72.0f, 0.0f, z2 ? 72.0f : 21.0f, 0.0f));
        de0 de0Var = new de0(context);
        this.e = de0Var;
        de0Var.getAvatarDrawable().p = 0.8f;
        addView(de0Var, rwe.d(38, 38.0f, (xd6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i != lq7.l4 || (textView = this.c) == null) {
            return;
        }
        textView.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(xd6.a0 ? 0.0f : hl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xd6.a0 ? hl.M(72.0f) : 0), getMeasuredHeight() - 1, xrb.j0);
        }
    }

    public de0 getImageView() {
        return this.e;
    }

    public TextView getTextView() {
        return this.c;
    }

    public in getValueTextView() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.e().b(this, lq7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.e().n(this, lq7.l4);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.c.getText());
        in inVar = this.d;
        if (inVar == null || inVar.getVisibility() != 0) {
            str = "";
        } else {
            str = "\n" + ((Object) inVar.getText());
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), hl.M(50.0f) + (this.f ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - hl.M(34.0f);
        int i3 = measuredWidth / 2;
        de0 de0Var = this.e;
        if (de0Var.getVisibility() == 0) {
            de0Var.measure(View.MeasureSpec.makeMeasureSpec(hl.M(38.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(38.0f), TLObject.FLAG_30));
        }
        in inVar = this.d;
        if (inVar.getVisibility() == 0) {
            inVar.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            measuredWidth = (measuredWidth - inVar.getMeasuredWidth()) - hl.M(8.0f);
        }
        int M = hl.M(12.0f) + inVar.getMeasuredWidth();
        boolean z = xd6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        yg2 yg2Var = this.n;
        if (yg2Var != null) {
            yg2Var.measure(View.MeasureSpec.makeMeasureSpec(hl.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(24.0f), TLObject.FLAG_30));
        }
    }

    public void setCanDisable(boolean z) {
        this.h = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        float f = 1.0f;
        this.c.setAlpha((z || !this.h) ? 1.0f : 0.5f);
        in inVar = this.d;
        if (inVar.getVisibility() == 0) {
            if (!z && this.h) {
                f = 0.5f;
            }
            inVar.setAlpha(f);
        }
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        this.d.setTextColor(i);
    }
}
