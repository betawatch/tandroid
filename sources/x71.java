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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class x71 extends FrameLayout implements nt7 {
    public s71 a;
    public final hvb b;
    public final TextView c;
    public final vn d;
    public final bf0 e;
    public boolean f;
    public boolean h;
    public di2 n;

    public x71(Context context, hvb hvbVar) {
        super(context);
        this.b = hvbVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((ag6.a0 ? 5 : 3) | 16);
        jwb.X(textView, lvb.G6, hvbVar);
        boolean z = ag6.a0;
        addView(textView, j0f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 72.0f, 0.0f, z ? 72.0f : 21.0f, 0.0f));
        vn vnVar = new vn(context, true, true, !ag6.a0);
        this.d = vnVar;
        vnVar.b(0.55f, 320L, j63.h);
        vnVar.setTextSize(pl.M(16.0f));
        vnVar.setGravity((ag6.a0 ? 3 : 5) | 16);
        jwb.U(vnVar, lvb.I6, hvbVar);
        boolean z2 = ag6.a0;
        addView(vnVar, j0f.d(-2, -1.0f, (z2 ? 3 : 5) | 48, z2 ? 21.0f : 72.0f, 0.0f, z2 ? 72.0f : 21.0f, 0.0f));
        bf0 bf0Var = new bf0(context);
        this.e = bf0Var;
        bf0Var.getAvatarDrawable().p = 0.8f;
        addView(bf0Var, j0f.d(38, 38.0f, (ag6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i != rt7.n4 || (textView = this.c) == null) {
            return;
        }
        textView.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(ag6.a0 ? 0.0f : pl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ag6.a0 ? pl.M(72.0f) : 0), getMeasuredHeight() - 1, lvb.j0);
        }
    }

    public bf0 getImageView() {
        return this.e;
    }

    public TextView getTextView() {
        return this.c;
    }

    public vn getValueTextView() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.e().b(this, rt7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.e().n(this, rt7.n4);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.c.getText());
        vn vnVar = this.d;
        if (vnVar == null || vnVar.getVisibility() != 0) {
            str = "";
        } else {
            str = "\n" + ((Object) vnVar.getText());
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(50.0f) + (this.f ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - pl.M(34.0f);
        int i3 = measuredWidth / 2;
        bf0 bf0Var = this.e;
        if (bf0Var.getVisibility() == 0) {
            bf0Var.measure(View.MeasureSpec.makeMeasureSpec(pl.M(38.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(38.0f), TLObject.FLAG_30));
        }
        vn vnVar = this.d;
        if (vnVar.getVisibility() == 0) {
            vnVar.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            measuredWidth = (measuredWidth - vnVar.getMeasuredWidth()) - pl.M(8.0f);
        }
        int M = pl.M(12.0f) + vnVar.getMeasuredWidth();
        boolean z = ag6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        di2 di2Var = this.n;
        if (di2Var != null) {
            di2Var.measure(View.MeasureSpec.makeMeasureSpec(pl.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(24.0f), TLObject.FLAG_30));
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
        vn vnVar = this.d;
        if (vnVar.getVisibility() == 0) {
            if (!z && this.h) {
                f = 0.5f;
            }
            vnVar.setAlpha(f);
        }
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        this.d.setTextColor(i);
    }
}
