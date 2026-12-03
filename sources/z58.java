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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class z58 extends FrameLayout implements ks3 {
    public final TextView a;
    public final TextView b;
    public final af0 c;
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
        this.h = ms3.q(i).k();
        this.d = new q79(this);
        af0 af0Var = new af0(activity);
        this.c = af0Var;
        addView(af0Var, tye.d(48, 48.0f, (pf6.a0 ? 5 : 3) | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        vub.X(textView, xtb.G6, null);
        op8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((pf6.a0 ? 5 : 3) | 16);
        boolean z = pf6.a0;
        addView(textView, tye.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 81, 10.0f, z ? 81 : 21, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        vub.X(textView2, xtb.z6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(pf6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = pf6.a0;
        addView(textView2, tye.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 81, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override // ks3
    public final void B(boolean z) {
        a(false);
    }

    @Override // ks3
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
                ms3.q(i4).v(this);
                q79Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) b68Var).currentAccount;
            ms3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s2 = cr5.z().s(this.f.c);
            q79Var.d(getResources().getDrawable(R.drawable.circle), true, z);
            q79Var.e(false, s2 != null ? s2.floatValue() : 0.0f);
            invalidate();
            return;
        }
        if (exists) {
            i2 = ((e) b68Var).currentAccount;
            ms3.q(i2).v(this);
            this.e = -1;
            q79Var.d(null, false, z);
            invalidate();
            return;
        }
        i = ((e) b68Var).currentAccount;
        ms3.q(i).a(s, null, this);
        this.e = 1;
        Float s3 = cr5.z().s(s);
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

    @Override // ks3
    public int getObserverTag() {
        return this.h;
    }

    @Override // ks3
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

    @Override // ks3
    public final void m(long j, long j2) {
        this.d.e(true, Math.min(1.0f, j / j2));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(pf6.a0 ? 0.0f : ol.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (pf6.a0 ? ol.M(20.0f) : 0), getMeasuredHeight() - 1, xtb.j0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        af0 af0Var = this.c;
        int measuredWidth = ((af0Var.getMeasuredWidth() - ol.M(24.0f)) / 2) + af0Var.getLeft();
        int measuredHeight = ((af0Var.getMeasuredHeight() - ol.M(24.0f)) / 2) + af0Var.getTop();
        this.d.f(measuredWidth, measuredHeight, ol.M(24.0f) + measuredWidth, ol.M(24.0f) + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), op8.E(64.0f, 1, TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
