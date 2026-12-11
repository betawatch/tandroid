// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yw extends FrameLayout {
    public final LinearLayout a;
    public boolean b;
    public final lf0 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final l61 h;
    public ValueAnimator n;
    public boolean r;

    public yw(Context context) {
        super(context);
        this.r = true;
        setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.a = linearLayout;
        linearLayout.setPadding(am.M(32.0f), am.M(24.0f), am.M(32.0f), am.M(24.0f));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(3);
        addView(linearLayout, b1f.e(-2, -2, 17));
        lf0 lf0Var = new lf0(context);
        this.c = lf0Var;
        linearLayout.addView(lf0Var, b1f.o(100, 100));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 19.0f);
        textView.setTypeface(am.o());
        textView.setTextColor(-1);
        TextView m = zr8.m(linearLayout, textView, b1f.t(-2, -2, 3, 0, 4, 0, 2), context);
        this.e = m;
        m.setTextSize(1, 15.0f);
        m.setTextColor(-1);
        m.setSingleLine(false);
        m.setMaxLines(3);
        TextView m2 = zr8.m(linearLayout, m, b1f.t(-2, -2, 3, 0, 0, 0, 1), context);
        this.f = m2;
        m2.setTextSize(1, 12.0f);
        m2.setTextColor(-1);
        m2.setAlpha(0.4f);
        linearLayout.addView(m2, b1f.r(-2, -2, 3));
        l61 l61Var = new l61(null, context, true);
        this.h = l61Var;
        l61Var.setMinWidth(am.M(140.0f));
        l61Var.i(jh6.M0(2131745998, null), false, true);
        linearLayout.addView(l61Var, b1f.t(-2, 40, 3, 0, 12, 0, 0));
    }

    public final void a(String str, String str2) {
        this.d.setText(jh6.M0(2131742399, null));
        gp9.r(null, null, 2131742401, new Object[]{str}, this.e);
        this.f.setText(str2);
    }

    public final void b(boolean z, boolean z2) {
        if (this.r == z) {
            return;
        }
        this.r = z;
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z2) {
            this.d.setTextColor(!z ? -16777216 : -1);
            this.e.setTextColor(!z ? -16777216 : -1);
            this.f.setTextColor(z ? -1 : -16777216);
            return;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.n = ofFloat;
        ofFloat.addUpdateListener(new g0(this, (byte) 8));
        this.n.start();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0 || this.b) {
            return;
        }
        this.b = true;
        rx6.d0(djc.t0).f2(this.c, "tg_placeholders_android", "🧐", "100_100");
    }
}
