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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class z58 extends FrameLayout implements ls3 {
    public final TextView a;
    public final TextView b;
    public final bf0 c;
    public final q79 d;
    public int e;
    public z3a f;
    public final int h;
    public final /* synthetic */ b68 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z58(b68 b68Var, Activity activity) {
        super(activity);
        int i;
        this.n = b68Var;
        i = ((e) b68Var).currentAccount;
        this.h = ns3.q(i).k();
        this.d = new q79(this);
        bf0 bf0Var = new bf0(activity);
        this.c = bf0Var;
        addView(bf0Var, sye.d(48, 48.0f, (qf6.a0 ? 5 : 3) | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        uub.X(textView, wtb.G6, null);
        op8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((qf6.a0 ? 5 : 3) | 16);
        boolean z = qf6.a0;
        addView(textView, sye.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 81, 10.0f, z ? 81 : 21, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        uub.X(textView2, wtb.z6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(qf6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = qf6.a0;
        addView(textView2, sye.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 81, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override // ls3
    public final void B(boolean z) {
        a(false);
    }

    @Override // ls3
    public final void O(String str) {
        this.d.e(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        String s = qe4.s(null, this.f);
        qe4.H(ygc.t0);
        boolean exists = qe4.J(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        q79 q79Var = this.d;
        if (isEmpty) {
            q79Var.d(null, false, false);
            return;
        }
        z3a z3aVar = this.f;
        String str = z3aVar.c;
        b68 b68Var = this.n;
        if (str != null) {
            if (z3aVar.d != null) {
                i4 = ((e) b68Var).currentAccount;
                ns3.q(i4).v(this);
                q79Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) b68Var).currentAccount;
            ns3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s2 = dr5.z().s(this.f.c);
            q79Var.d(getResources().getDrawable(R.drawable.circle), true, z);
            q79Var.e(false, s2 != null ? s2.floatValue() : 0.0f);
            invalidate();
            return;
        }
        if (exists) {
            i2 = ((e) b68Var).currentAccount;
            ns3.q(i2).v(this);
            this.e = -1;
            q79Var.d(null, false, z);
            invalidate();
            return;
        }
        i = ((e) b68Var).currentAccount;
        ns3.q(i).a(s, null, this);
        this.e = 1;
        Float s3 = dr5.z().s(s);
        q79Var.d(getResources().getDrawable(R.drawable.circle), true, z);
        q79Var.e(z, s3 != null ? s3.floatValue() : 0.0f);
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

    @Override // ls3
    public int getObserverTag() {
        return this.h;
    }

    @Override // ls3
    public final void h(long j, long j2) {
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

    @Override // ls3
    public final void m(long j, long j2) {
        this.d.e(true, Math.min(1.0f, j / j2));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(qf6.a0 ? 0.0f : pl.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qf6.a0 ? pl.M(20.0f) : 0), getMeasuredHeight() - 1, wtb.j0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        bf0 bf0Var = this.c;
        int measuredWidth = ((bf0Var.getMeasuredWidth() - pl.M(24.0f)) / 2) + bf0Var.getLeft();
        int measuredHeight = ((bf0Var.getMeasuredHeight() - pl.M(24.0f)) / 2) + bf0Var.getTop();
        this.d.f(measuredWidth, measuredHeight, pl.M(24.0f) + measuredWidth, pl.M(24.0f) + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), op8.E(64.0f, 1, TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
