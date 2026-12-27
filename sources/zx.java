// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zx extends FrameLayout {
    public final LinearLayout a;
    public boolean b;
    public final vg0 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final y71 h;
    public ValueAnimator n;
    public boolean r;

    public zx(Context context) {
        super(context);
        this.r = true;
        setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.a = linearLayout;
        linearLayout.setPadding(an.M(32.0f), an.M(24.0f), an.M(32.0f), an.M(24.0f));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(3);
        addView(linearLayout, hyg.e(-2, -2, 17));
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        linearLayout.addView(vg0Var, hyg.o(100, 100));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 19.0f);
        textView.setTypeface(an.o());
        textView.setTextColor(-1);
        TextView l = dd9.l(linearLayout, textView, hyg.t(-2, -2, 3, 0, 4, 0, 2), context);
        this.e = l;
        l.setTextSize(1, 15.0f);
        l.setTextColor(-1);
        l.setSingleLine(false);
        l.setMaxLines(3);
        TextView l2 = dd9.l(linearLayout, l, hyg.t(-2, -2, 3, 0, 0, 0, 1), context);
        this.f = l2;
        l2.setTextSize(1, 12.0f);
        l2.setTextColor(-1);
        l2.setAlpha(0.4f);
        linearLayout.addView(l2, hyg.r(-2, -2, 3));
        y71 y71Var = new y71(null, context, true);
        this.h = y71Var;
        y71Var.setMinWidth(an.M(140.0f));
        y71Var.i(oo6.M0(2131745904, null), false, true);
        linearLayout.addView(y71Var, hyg.t(-2, 40, 3, 0, 12, 0, 0));
    }

    public final void a(String str, String str2) {
        this.d.setText(oo6.M0(2131742268, null));
        dd9.q(null, null, 2131742270, new Object[]{str}, this.e);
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
        ofFloat.addUpdateListener(new f0(this, (byte) 9));
        this.n.start();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0 || this.b) {
            return;
        }
        this.b = true;
        c57.e0(aee.w0).g2(this.c, "tg_placeholders_android", "🧐", "100_100");
    }
}
