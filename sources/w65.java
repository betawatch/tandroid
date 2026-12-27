// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w65 extends LinearLayout {
    public final yo4 a;
    public final eo0 b;
    public final int c;
    public final bqd d;
    public int e;
    public int f;
    public final TextView h;
    public final v65 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public ap4 x;

    public w65(Context context, bqd bqdVar, yo4 yo4Var, go0 go0Var, int i) {
        super(context);
        this.s = -1.0f;
        this.a = yo4Var;
        this.c = i;
        eo0 c = go0Var.c(this, d0g.m(bqdVar), false);
        c.s(an.M(18.0f));
        c.r(i);
        this.b = c;
        setOrientation(1);
        setWillNotDraw(false);
        setPadding(an.M(7.0f) + i, an.M(2.0f) + i, an.M(7.0f) + i, an.M(7.0f) + i);
        setClickable(true);
        this.d = bqdVar;
        this.e = fqd.u0(fqd.A6, bqdVar);
        this.f = fqd.u0(fqd.s6, bqdVar);
        FrameLayout frameLayout = new FrameLayout(context);
        TextView textView = new TextView(context);
        this.h = textView;
        rw2.t(textView, 1, 13.0f);
        textView.setTextColor(this.f);
        textView.setText(oo6.M0(2131745934, null));
        frameLayout.addView(textView, hyg.d(-2, -2.0f, 19, 5.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, hyg.o(-1, 30));
        v65 v65Var = new v65(context, (byte) 0);
        this.n = v65Var;
        addView(v65Var, hyg.o(-1, -2));
    }

    public final LinearLayout a() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        linearLayout.setBackground(b());
        y4h.b(linearLayout, 0.04f, 1.5f);
        return linearLayout;
    }

    public final LayerDrawable b() {
        return new LayerDrawable(new Drawable[]{fqd.Z(an.M(14.0f), fqd.q1(0.06f, this.e)), fqd.W(fqd.q1(0.1f, this.e), an.M(14.0f), an.M(14.0f))});
    }

    public final u65 c(String str) {
        u65 u65Var = new u65(getContext());
        u65Var.setTextSize(1, 14.0f);
        u65Var.setTypeface(an.o());
        u65Var.setTextColor(this.e);
        u65Var.setText(str);
        return u65Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float width = getWidth();
        float f = this.s;
        if (f < 0.0f) {
            f = getHeight();
        }
        canvas.clipRect(0.0f, 0.0f, width, f);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 || fug.a(this, motionEvent, this.c)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth();
        float f = this.s;
        int height = f < 0.0f ? getHeight() : Math.round(f);
        eo0 eo0Var = this.b;
        eo0Var.setBounds(0, 0, width, height);
        eo0Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.r && i4 > 0) {
            float f = this.s;
            if (f >= 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, i2);
                this.w = ofFloat;
                ofFloat.addUpdateListener(new fh4((Object) this, (byte) 16));
                this.w.setDuration(240L);
                this.w.setInterpolator(c93.h);
                this.w.start();
                return;
            }
        }
        this.s = i2;
        ap4 ap4Var = this.x;
        if (ap4Var != null) {
            ap4Var.run();
        }
    }
}
