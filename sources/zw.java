// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zw extends FrameLayout {
    public final LinearLayout a;
    public boolean b;
    public final lf0 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final l61 h;
    public ValueAnimator n;
    public boolean r;

    public zw(Context context) {
        super(context);
        this.r = true;
        setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.a = linearLayout;
        linearLayout.setPadding(bm.M(32.0f), bm.M(24.0f), bm.M(32.0f), bm.M(24.0f));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(3);
        addView(linearLayout, k1f.e(-2, -2, 17));
        lf0 lf0Var = new lf0(context);
        this.c = lf0Var;
        linearLayout.addView(lf0Var, k1f.o(100, 100));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 19.0f);
        textView.setTypeface(bm.o());
        textView.setTextColor(-1);
        TextView m = js8.m(linearLayout, textView, k1f.t(-2, -2, 3, 0, 4, 0, 2), context);
        this.e = m;
        m.setTextSize(1, 15.0f);
        m.setTextColor(-1);
        m.setSingleLine(false);
        m.setMaxLines(3);
        TextView m2 = js8.m(linearLayout, m, k1f.t(-2, -2, 3, 0, 0, 0, 1), context);
        this.f = m2;
        m2.setTextSize(1, 12.0f);
        m2.setTextColor(-1);
        m2.setAlpha(0.4f);
        linearLayout.addView(m2, k1f.r(-2, -2, 3));
        l61 l61Var = new l61(null, context, true);
        this.h = l61Var;
        l61Var.setMinWidth(bm.M(140.0f));
        l61Var.i(kh6.M0(2131746006, null), false, true);
        linearLayout.addView(l61Var, k1f.t(-2, 40, 3, 0, 12, 0, 0));
    }

    public final void a(String str, String str2) {
        this.d.setText(kh6.M0(2131742413, null));
        op9.r(null, null, 2131742415, new Object[]{str}, this.e);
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
        dy6.d0(njc.t0).f2(this.c, "tg_placeholders_android", "🧐", "100_100");
    }
}
