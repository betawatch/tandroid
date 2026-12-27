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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w91 extends FrameLayout implements a38 {
    public q91 a;
    public final krd b;
    public final TextView c;
    public final ip d;
    public final vg0 e;
    public boolean f;
    public boolean h;
    public wk2 n;

    public w91(Context context, krd krdVar) {
        super(context);
        this.b = krdVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((qo6.a0 ? 5 : 3) | 16);
        qsd.X(textView, ord.A6, krdVar);
        boolean z = qo6.a0;
        addView(textView, tzg.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 72.0f, 0.0f, z ? 72.0f : 21.0f, 0.0f));
        ip ipVar = new ip(context, true, true, !qo6.a0);
        this.d = ipVar;
        ipVar.b(0.55f, 320L, d93.h);
        ipVar.setTextSize(an.M(16.0f));
        ipVar.setGravity((qo6.a0 ? 3 : 5) | 16);
        qsd.U(ipVar, ord.C6, krdVar);
        boolean z2 = qo6.a0;
        addView(ipVar, tzg.d(-2, -1.0f, (z2 ? 3 : 5) | 48, z2 ? 21.0f : 72.0f, 0.0f, z2 ? 72.0f : 21.0f, 0.0f));
        vg0 vg0Var = new vg0(context);
        this.e = vg0Var;
        vg0Var.getAvatarDrawable().p = 0.8f;
        addView(vg0Var, tzg.d(38, 38.0f, (qo6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i != e38.r4 || (textView = this.c) == null) {
            return;
        }
        textView.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(qo6.a0 ? 0.0f : an.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qo6.a0 ? an.M(72.0f) : 0), getMeasuredHeight() - 1, ord.h0);
        }
    }

    public vg0 getImageView() {
        return this.e;
    }

    public TextView getTextView() {
        return this.c;
    }

    public ip getValueTextView() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.e().b(this, e38.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.e().n(this, e38.r4);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.c.getText());
        ip ipVar = this.d;
        if (ipVar == null || ipVar.getVisibility() != 0) {
            str = "";
        } else {
            str = "\n" + ((Object) ipVar.getText());
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(50.0f) + (this.f ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - an.M(34.0f);
        int i3 = measuredWidth / 2;
        vg0 vg0Var = this.e;
        if (vg0Var.getVisibility() == 0) {
            vg0Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(38.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(38.0f), TLObject.FLAG_30));
        }
        ip ipVar = this.d;
        if (ipVar.getVisibility() == 0) {
            ipVar.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            measuredWidth = (measuredWidth - ipVar.getMeasuredWidth()) - an.M(8.0f);
        }
        int M = an.M(12.0f) + ipVar.getMeasuredWidth();
        boolean z = qo6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        wk2 wk2Var = this.n;
        if (wk2Var != null) {
            wk2Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(24.0f), TLObject.FLAG_30));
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
        ip ipVar = this.d;
        if (ipVar.getVisibility() == 0) {
            if (!z && this.h) {
                f = 0.5f;
            }
            ipVar.setAlpha(f);
        }
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        this.d.setTextColor(i);
    }
}
