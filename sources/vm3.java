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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vm3 extends LinearLayout {
    public float a;
    public Runnable b;
    public pv2 c;
    public boolean d;
    public ValueAnimator e;
    public final g99 f;
    public final TextView h;
    public final oub n;
    public int r;
    public int s;
    public final int w;

    public vm3(Context context) {
        super(context);
        this.r = -1;
        this.w = uic.t0;
        setGravity(17);
        setOrientation(1);
        setOnTouchListener(new i12((byte) 6));
        g99 g99Var = new g99(context);
        this.f = g99Var;
        g99Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(g99Var, n0f.d(100, 100.0f, 17, 52.0f, 4.0f, 52.0f, 0.0f));
        g99Var.setOnClickListener(new qj3(this, (byte) 2));
        TextView textView = new TextView(context);
        this.h = textView;
        xg4.w(textView, svb.m9, null, 1, 20.0f);
        textView.setGravity(17);
        addView(textView, n0f.d(-1, -2.0f, 51, 52.0f, 10.0f, 52.0f, 0.0f));
        oub oubVar = new oub(context);
        this.n = oubVar;
        oubVar.setFactory(new sm3(context, (byte) 0));
        oubVar.setInAnimation(context, R.anim.alpha_in);
        oubVar.setOutAnimation(context, R.anim.alpha_out);
        addView(oubVar, n0f.d(-1, -2.0f, 51, 52.0f, 7.0f, 52.0f, 0.0f));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.d = true;
        if (z) {
            String M0 = fg6.M0(2131747908, null);
            if (ul.Q1() && !ul.P1()) {
                M0 = M0.replace('\n', ' ');
            }
            this.n.a(M0, true, false);
        }
        ValueAnimator duration = ValueAnimator.ofFloat(this.a, 1.0f).setDuration(250L);
        this.e = duration;
        duration.setInterpolator(lv3.d);
        this.e.addUpdateListener(new tm3(this, (byte) 0));
        this.e.addListener(new um3(this, (byte) 1));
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
                size = (ul.q.y - a.getCurrentActionBarHeight()) - ul.m;
            }
            super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec((int) (((ul.M(320.0f) - size) * this.a) + size), TLObject.FLAG_30));
            return;
        }
        if (i3 != 2 && i3 != 3 && i3 != 4) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(166.0f), TLObject.FLAG_30));
            return;
        }
        if (getParent() instanceof View) {
            View view2 = (View) getParent();
            size2 = view2.getMeasuredHeight();
            if (view2.getPaddingTop() != 0) {
                size2 -= ul.m;
            }
        } else {
            size2 = View.MeasureSpec.getSize(i2);
        }
        if (size2 == 0) {
            size2 = (ul.q.y - a.getCurrentActionBarHeight()) - ul.m;
        }
        if (getParent() instanceof vm0) {
            size2 -= ((vm0) getParent()).g3;
        }
        ArrayList arrayList = qh7.s1(this.w).s;
        if (!arrayList.isEmpty()) {
            size2 = er8.D(50.0f, (arrayList.size() + (arrayList.size() * ul.M(72.0f))) - 1, size2);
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
