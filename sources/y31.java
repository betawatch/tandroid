// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class y31 extends w21 {
    public final fd9 a;
    public final ud6 b;
    public final ud6 c;
    public final LinearLayout d;
    public final int e;

    public y31(Context context, k0c k0cVar) {
        super(context, k0cVar);
        int i = p0c.qj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(p0c.oj));
        fd9 fd9Var = new fd9(context);
        this.a = fd9Var;
        fd9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(fd9Var, o6f.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = p0c.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, o6f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        ud6 ud6Var = new ud6(context, null);
        this.b = ud6Var;
        ud6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        r1c.X(ud6Var, i, k0cVar);
        ud6Var.setTextSize(1, 14.0f);
        ud6Var.setTypeface(bm.o());
        linearLayout.addView(ud6Var);
        ud6 ud6Var2 = new ud6(context, null);
        this.c = ud6Var2;
        ud6Var2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        r1c.X(ud6Var2, i, k0cVar);
        r1c.G(ud6Var2, i2, k0cVar);
        ud6Var2.setTypeface(Typeface.SANS_SERIF);
        ud6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(ud6Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        fd9 fd9Var = this.a;
        fd9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            fd9Var.h(this.e, str);
        }
    }

    @Override // f31
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }

    @Override // f31
    public final void onShow() {
        super.onShow();
        this.a.d();
    }
}
