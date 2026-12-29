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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yn3 extends LinearLayout {
    public float a;
    public Runnable b;
    public pv2 c;
    public boolean d;
    public ValueAnimator e;
    public final lc9 f;
    public final TextView h;
    public final vke n;
    public int r;
    public int s;
    public final int w;

    public yn3(Context context) {
        super(context);
        this.r = -1;
        this.w = t9f.w0;
        setGravity(17);
        setOrientation(1);
        setOnTouchListener(new r52((byte) 4));
        lc9 lc9Var = new lc9(context);
        this.f = lc9Var;
        lc9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(lc9Var, euh.d(100, 100.0f, 17, 52.0f, 4.0f, 52.0f, 0.0f));
        lc9Var.setOnClickListener(new uh3(this, (byte) 4));
        TextView textView = new TextView(context);
        this.h = textView;
        sh4.w(textView, yle.g9, null, 1, 20.0f);
        textView.setGravity(17);
        addView(textView, euh.d(-1, -2.0f, 51, 52.0f, 10.0f, 52.0f, 0.0f));
        vke vkeVar = new vke(context);
        this.n = vkeVar;
        vkeVar.setFactory(new vn3(context, (byte) 0));
        vkeVar.setInAnimation(context, R.anim.alpha_in);
        vkeVar.setOutAnimation(context, R.anim.alpha_out);
        addView(vkeVar, euh.d(-1, -2.0f, 51, 52.0f, 7.0f, 52.0f, 0.0f));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.d = true;
        if (z) {
            String M0 = fj6.M0(2131747765, null);
            if (nm.S1() && !nm.R1()) {
                M0 = M0.replace('\n', ' ');
            }
            this.n.a(M0, true, false);
        }
        ValueAnimator duration = ValueAnimator.ofFloat(this.a, 1.0f).setDuration(250L);
        this.e = duration;
        duration.setInterpolator(tw3.d);
        this.e.addUpdateListener(new wn3(this, (byte) 0));
        this.e.addListener(new xn3(this, (byte) 1));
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
                size = (nm.q.y - a.getCurrentActionBarHeight()) - nm.m;
            }
            super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec((int) (((nm.M(320.0f) - size) * this.a) + size), TLObject.FLAG_30));
            return;
        }
        if (i3 != 2 && i3 != 3 && i3 != 4) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(166.0f), TLObject.FLAG_30));
            return;
        }
        if (getParent() instanceof View) {
            View view2 = (View) getParent();
            size2 = view2.getMeasuredHeight();
            if (view2.getPaddingTop() != 0) {
                size2 -= nm.m;
            }
        } else {
            size2 = View.MeasureSpec.getSize(i2);
        }
        if (size2 == 0) {
            size2 = (nm.q.y - a.getCurrentActionBarHeight()) - nm.m;
        }
        if (getParent() instanceof sn0) {
            size2 -= ((sn0) getParent()).i3;
        }
        ArrayList arrayList = mk7.w1(this.w).s;
        if (!arrayList.isEmpty()) {
            size2 = nu8.C(50.0f, (arrayList.size() + (arrayList.size() * nm.M(72.0f))) - 1, size2);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }

    public void setOnUtyanAnimationEndListener(Runnable runnable) {
        this.b = runnable;
    }

    public void setOnUtyanAnimationUpdateListener(pv2 pv2Var) {
        this.c = pv2Var;
    }
}
