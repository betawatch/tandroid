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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class x28 extends FrameLayout implements tq3 {
    public final TextView a;
    public final TextView b;
    public final de0 c;
    public final o49 d;
    public int e;
    public z0a f;
    public final int h;
    public final /* synthetic */ z28 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x28(z28 z28Var, Activity activity) {
        super(activity);
        int i;
        this.n = z28Var;
        i = ((e) z28Var).currentAccount;
        this.h = vq3.q(i).k();
        this.d = new o49(this);
        de0 de0Var = new de0(activity);
        this.c = de0Var;
        addView(de0Var, que.d(48, 48.0f, (sc6.a0 ? 5 : 3) | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        nrb.X(textView, pqb.G6, null);
        km8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((sc6.a0 ? 5 : 3) | 16);
        boolean z = sc6.a0;
        addView(textView, que.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 81, 10.0f, z ? 81 : 21, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        nrb.X(textView2, pqb.z6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(sc6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = sc6.a0;
        addView(textView2, que.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 81, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override // tq3
    public final void B(boolean z) {
        a(false);
    }

    @Override // tq3
    public final void M(String str) {
        this.d.e(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        String s = tc4.s(null, this.f);
        tc4.H(pdc.t0);
        boolean exists = tc4.J(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        o49 o49Var = this.d;
        if (isEmpty) {
            o49Var.d(null, false, false);
            return;
        }
        z0a z0aVar = this.f;
        String str = z0aVar.c;
        z28 z28Var = this.n;
        if (str != null) {
            if (z0aVar.d != null) {
                i4 = ((e) z28Var).currentAccount;
                vq3.q(i4).v(this);
                o49Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) z28Var).currentAccount;
            vq3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s2 = ho5.z().s(this.f.c);
            o49Var.d(getResources().getDrawable(R.drawable.circle), true, z);
            o49Var.e(false, s2 != null ? s2.floatValue() : 0.0f);
            invalidate();
            return;
        }
        if (exists) {
            i2 = ((e) z28Var).currentAccount;
            vq3.q(i2).v(this);
            this.e = -1;
            o49Var.d(null, false, z);
            invalidate();
            return;
        }
        i = ((e) z28Var).currentAccount;
        vq3.q(i).a(s, null, this);
        this.e = 1;
        Float s3 = ho5.z().s(s);
        o49Var.d(getResources().getDrawable(R.drawable.circle), true, z);
        o49Var.e(z, s3 != null ? s3.floatValue() : 0.0f);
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

    @Override // tq3
    public int getObserverTag() {
        return this.h;
    }

    @Override // tq3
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

    @Override // tq3
    public final void l(long j, long j2) {
        this.d.e(true, Math.min(1.0f, j / j2));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(sc6.a0 ? 0.0f : gl.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (sc6.a0 ? gl.M(20.0f) : 0), getMeasuredHeight() - 1, pqb.j0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        de0 de0Var = this.c;
        int measuredWidth = ((de0Var.getMeasuredWidth() - gl.M(24.0f)) / 2) + de0Var.getLeft();
        int measuredHeight = ((de0Var.getMeasuredHeight() - gl.M(24.0f)) / 2) + de0Var.getTop();
        this.d.f(measuredWidth, measuredHeight, gl.M(24.0f) + measuredWidth, gl.M(24.0f) + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), km8.E(64.0f, 1, TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
