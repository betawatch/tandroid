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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class w71 extends FrameLayout implements as7 {
    public r71 a;
    public final stb b;
    public final TextView c;
    public final un d;
    public final af0 e;
    public boolean f;
    public boolean h;
    public di2 n;

    public w71(Context context, stb stbVar) {
        super(context);
        this.b = stbVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((pf6.a0 ? 5 : 3) | 16);
        vub.X(textView, xtb.G6, stbVar);
        boolean z = pf6.a0;
        addView(textView, tye.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 72.0f, 0.0f, z ? 72.0f : 21.0f, 0.0f));
        un unVar = new un(context, true, true, !pf6.a0);
        this.d = unVar;
        unVar.b(0.55f, 320L, j63.h);
        unVar.setTextSize(ol.M(16.0f));
        unVar.setGravity((pf6.a0 ? 3 : 5) | 16);
        vub.U(unVar, xtb.I6, stbVar);
        boolean z2 = pf6.a0;
        addView(unVar, tye.d(-2, -1.0f, (z2 ? 3 : 5) | 48, z2 ? 21.0f : 72.0f, 0.0f, z2 ? 72.0f : 21.0f, 0.0f));
        af0 af0Var = new af0(context);
        this.e = af0Var;
        af0Var.getAvatarDrawable().p = 0.8f;
        addView(af0Var, tye.d(38, 38.0f, (pf6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i != es7.l4 || (textView = this.c) == null) {
            return;
        }
        textView.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(pf6.a0 ? 0.0f : ol.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (pf6.a0 ? ol.M(72.0f) : 0), getMeasuredHeight() - 1, xtb.j0);
        }
    }

    public af0 getImageView() {
        return this.e;
    }

    public TextView getTextView() {
        return this.c;
    }

    public un getValueTextView() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.e().b(this, es7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.e().n(this, es7.l4);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.c.getText());
        un unVar = this.d;
        if (unVar == null || unVar.getVisibility() != 0) {
            str = "";
        } else {
            str = "\n" + ((Object) unVar.getText());
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ol.M(50.0f) + (this.f ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - ol.M(34.0f);
        int i3 = measuredWidth / 2;
        af0 af0Var = this.e;
        if (af0Var.getVisibility() == 0) {
            af0Var.measure(View.MeasureSpec.makeMeasureSpec(ol.M(38.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(38.0f), TLObject.FLAG_30));
        }
        un unVar = this.d;
        if (unVar.getVisibility() == 0) {
            unVar.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            measuredWidth = (measuredWidth - unVar.getMeasuredWidth()) - ol.M(8.0f);
        }
        int M = ol.M(12.0f) + unVar.getMeasuredWidth();
        boolean z = pf6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        di2 di2Var = this.n;
        if (di2Var != null) {
            di2Var.measure(View.MeasureSpec.makeMeasureSpec(ol.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(24.0f), TLObject.FLAG_30));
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
        un unVar = this.d;
        if (unVar.getVisibility() == 0) {
            if (!z && this.h) {
                f = 0.5f;
            }
            unVar.setAlpha(f);
        }
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        this.d.setTextColor(i);
    }
}
