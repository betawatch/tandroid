// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ym3 extends LinearLayout {
    public float a;
    public Runnable b;
    public tv2 c;
    public boolean d;
    public ValueAnimator e;
    public final ca9 f;
    public final TextView h;
    public final gvb n;
    public int r;
    public int s;
    public final int w;

    public ym3(Context context) {
        super(context);
        this.r = -1;
        this.w = djc.t0;
        setGravity(17);
        setOrientation(1);
        setOnTouchListener(new y52((byte) 4));
        ca9 ca9Var = new ca9(context);
        this.f = ca9Var;
        ca9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(ca9Var, b1f.d(100, 100.0f, 17, 52.0f, 4.0f, 52.0f, 0.0f));
        ca9Var.setOnClickListener(new jh3(this, (byte) 3));
        TextView textView = new TextView(context);
        this.h = textView;
        ah4.w(textView, jwb.m9, null, 1, 20.0f);
        textView.setGravity(17);
        addView(textView, b1f.d(-1, -2.0f, 51, 52.0f, 10.0f, 52.0f, 0.0f));
        gvb gvbVar = new gvb(context);
        this.n = gvbVar;
        gvbVar.setFactory(new vm3(context, (byte) 0));
        gvbVar.setInAnimation(context, R.anim.alpha_in);
        gvbVar.setOutAnimation(context, R.anim.alpha_out);
        addView(gvbVar, b1f.d(-1, -2.0f, 51, 52.0f, 7.0f, 52.0f, 0.0f));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.d = true;
        if (z) {
            String M0 = jh6.M0(2131747891, null);
            if (am.R1() && !am.Q1()) {
                M0 = M0.replace('\n', ' ');
            }
            this.n.a(M0, true, false);
        }
        ValueAnimator duration = ValueAnimator.ofFloat(this.a, 1.0f).setDuration(250L);
        this.e = duration;
        duration.setInterpolator(nv3.d);
        this.e.addUpdateListener(new wm3(this, (byte) 0));
        this.e.addListener(new xm3(this, (byte) 1));
        this.e.start();
    }

    public final void b() {
        int i;
        int i2 = 0;
        if ((getParent() instanceof View) && (((i = this.r) == 2 || i == 3 || i == 4) && ((View) getParent()).getPaddingTop() != 0)) {
            i2 = 0 - (getTop() / 2);
        }
        int i3 = this.r;
        if (i3 == 0 || i3 == 1) {
            i2 -= (int) ((1.0f - this.a) * (a.getCurrentActionBarHeight() / 2.0f));
        }
        float f = i2;
        this.f.setTranslationY(f);
        this.h.setTranslationY(f);
        this.n.setTranslationY(f);
    }

    @Override // android.view.View
    public final void offsetTopAndBottom(int i) {
        super.offsetTopAndBottom(i);
        b();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        b();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size;
        int size2;
        int i3 = this.r;
        if (i3 == 0 || i3 == 1) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
            if (getParent() instanceof View) {
                View view = (View) getParent();
                size = (view.getMeasuredHeight() - view.getPaddingTop()) - view.getPaddingBottom();
            } else {
                size = View.MeasureSpec.getSize(i2);
            }
            if (size == 0) {
                size = (am.q.y - a.getCurrentActionBarHeight()) - am.m;
            }
            super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec((int) (((am.M(320.0f) - size) * this.a) + size), TLObject.FLAG_30));
            return;
        }
        if (i3 != 2 && i3 != 3 && i3 != 4) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(166.0f), TLObject.FLAG_30));
            return;
        }
        if (getParent() instanceof View) {
            View view2 = (View) getParent();
            size2 = view2.getMeasuredHeight();
            if (view2.getPaddingTop() != 0) {
                size2 -= am.m;
            }
        } else {
            size2 = View.MeasureSpec.getSize(i2);
        }
        if (size2 == 0) {
            size2 = (am.q.y - a.getCurrentActionBarHeight()) - am.m;
        }
        if (getParent() instanceof bn0) {
            size2 -= ((bn0) getParent()).g3;
        }
        ArrayList arrayList = li7.s1(this.w).s;
        if (!arrayList.isEmpty()) {
            size2 = zr8.D(50.0f, (arrayList.size() + (arrayList.size() * am.M(72.0f))) - 1, size2);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }

    public void setOnUtyanAnimationEndListener(Runnable runnable) {
        this.b = runnable;
    }

    public void setOnUtyanAnimationUpdateListener(tv2 tv2Var) {
        this.c = tv2Var;
    }
}
