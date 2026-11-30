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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class z61 extends FrameLayout implements ap7 {
    public u61 a;
    public final kqb b;
    public final TextView c;
    public final hn d;
    public final de0 e;
    public boolean f;
    public boolean h;
    public xg2 n;

    public z61(Context context, kqb kqbVar) {
        super(context);
        this.b = kqbVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((sc6.a0 ? 5 : 3) | 16);
        nrb.X(textView, pqb.G6, kqbVar);
        boolean z = sc6.a0;
        addView(textView, que.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 72.0f, 0.0f, z ? 72.0f : 21.0f, 0.0f));
        hn hnVar = new hn(context, true, true, !sc6.a0);
        this.d = hnVar;
        hnVar.b(0.55f, 320L, t43.h);
        hnVar.setTextSize(gl.M(16.0f));
        hnVar.setGravity((sc6.a0 ? 3 : 5) | 16);
        nrb.U(hnVar, pqb.I6, kqbVar);
        boolean z2 = sc6.a0;
        addView(hnVar, que.d(-2, -1.0f, (z2 ? 3 : 5) | 48, z2 ? 21.0f : 72.0f, 0.0f, z2 ? 72.0f : 21.0f, 0.0f));
        de0 de0Var = new de0(context);
        this.e = de0Var;
        de0Var.getAvatarDrawable().p = 0.8f;
        addView(de0Var, que.d(38, 38.0f, (sc6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i != ep7.l4 || (textView = this.c) == null) {
            return;
        }
        textView.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(sc6.a0 ? 0.0f : gl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (sc6.a0 ? gl.M(72.0f) : 0), getMeasuredHeight() - 1, pqb.j0);
        }
    }

    public de0 getImageView() {
        return this.e;
    }

    public TextView getTextView() {
        return this.c;
    }

    public hn getValueTextView() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.e().b(this, ep7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.e().n(this, ep7.l4);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.c.getText());
        hn hnVar = this.d;
        if (hnVar == null || hnVar.getVisibility() != 0) {
            str = "";
        } else {
            str = "\n" + ((Object) hnVar.getText());
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(50.0f) + (this.f ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - gl.M(34.0f);
        int i3 = measuredWidth / 2;
        de0 de0Var = this.e;
        if (de0Var.getVisibility() == 0) {
            de0Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(38.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(38.0f), TLObject.FLAG_30));
        }
        hn hnVar = this.d;
        if (hnVar.getVisibility() == 0) {
            hnVar.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            measuredWidth = (measuredWidth - hnVar.getMeasuredWidth()) - gl.M(8.0f);
        }
        int M = gl.M(12.0f) + hnVar.getMeasuredWidth();
        boolean z = sc6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        xg2 xg2Var = this.n;
        if (xg2Var != null) {
            xg2Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(24.0f), TLObject.FLAG_30));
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
        hn hnVar = this.d;
        if (hnVar.getVisibility() == 0) {
            if (!z && this.h) {
                f = 0.5f;
            }
            hnVar.setAlpha(f);
        }
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        this.d.setTextColor(i);
    }
}
