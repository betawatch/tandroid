// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v68 extends FrameLayout implements js3 {
    public final TextView a;
    public final TextView b;
    public final wf0 c;
    public final f79 d;
    public int e;
    public m2a f;
    public final int h;
    public final /* synthetic */ x68 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v68(x68 x68Var, Activity activity) {
        super(activity);
        int i;
        this.n = x68Var;
        i = ((e) x68Var).currentAccount;
        this.h = ls3.q(i).k();
        this.d = new f79(this);
        wf0 wf0Var = new wf0(activity);
        this.c = wf0Var;
        addView(wf0Var, g2i.d(48, 48.0f, (rf6.a0 ? 5 : 3) | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        bwe.X(textView, ave.A6, null);
        qp8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((rf6.a0 ? 5 : 3) | 16);
        boolean z = rf6.a0;
        addView(textView, g2i.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 81, 10.0f, z ? 81 : 21, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        bwe.X(textView2, ave.t6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(rf6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = rf6.a0;
        addView(textView2, g2i.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 81, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override // js3
    public final void G(boolean z) {
        a(false);
    }

    @Override // js3
    public final void S(String str) {
        this.d.e(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        String t = le4.t(null, this.f);
        le4.I(zhf.w0);
        boolean exists = le4.L(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(t);
        f79 f79Var = this.d;
        if (isEmpty) {
            f79Var.d(null, false, false);
            return;
        }
        m2a m2aVar = this.f;
        String str = m2aVar.c;
        x68 x68Var = this.n;
        if (str != null) {
            if (m2aVar.d != null) {
                i4 = ((e) x68Var).currentAccount;
                ls3.q(i4).v(this);
                f79Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) x68Var).currentAccount;
            ls3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s = sq5.z().s(this.f.c);
            f79Var.d(getResources().getDrawable(R.drawable.circle), true, z);
            f79Var.e(false, s != null ? s.floatValue() : 0.0f);
            invalidate();
            return;
        }
        if (exists) {
            i2 = ((e) x68Var).currentAccount;
            ls3.q(i2).v(this);
            this.e = -1;
            f79Var.d(null, false, z);
            invalidate();
            return;
        }
        i = ((e) x68Var).currentAccount;
        ls3.q(i).a(t, null, this);
        this.e = 1;
        Float s2 = sq5.z().s(t);
        f79Var.d(getResources().getDrawable(R.drawable.circle), true, z);
        f79Var.e(z, s2 != null ? s2.floatValue() : 0.0f);
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view == this.c) {
            this.d.a(canvas);
        }
        return drawChild;
    }

    @Override // js3
    public int getObserverTag() {
        return this.h;
    }

    @Override // js3
    public final void i(long j, long j2) {
        this.d.e(true, Math.min(1.0f, j / j2));
        if (this.e != 1) {
            a(false);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // js3
    public final void m(long j, long j2) {
        this.d.e(true, Math.min(1.0f, j / j2));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(rf6.a0 ? 0.0f : pm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(20.0f) : 0), getMeasuredHeight() - 1, ave.h0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        wf0 wf0Var = this.c;
        int measuredWidth = ((wf0Var.getMeasuredWidth() - pm.M(24.0f)) / 2) + wf0Var.getLeft();
        int measuredHeight = ((wf0Var.getMeasuredHeight() - pm.M(24.0f)) / 2) + wf0Var.getTop();
        this.d.f(measuredWidth, measuredHeight, pm.M(24.0f) + measuredWidth, pm.M(24.0f) + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(64.0f) + 1, TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
