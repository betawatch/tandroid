// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zi4 extends tl5 {
    public final /* synthetic */ kj4 E;
    public final TextView r;
    public final yi4 s;
    public int w;
    public final fm x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zi4(kj4 kj4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        rxb rxbVar;
        this.E = kj4Var;
        int i = vxb.F6;
        rxbVar = ((e) kj4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        xyb.X(textView, vxb.t6, kj4Var.getResourceProvider());
        textView.setText(fi6.M0(kj4Var.getUserConfig().p() ? 2131750574 : 2131750573, null));
        textView.setGravity(5);
        int i2 = (fi6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, x2f.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        yi4 yi4Var = new yi4(this, getContext());
        this.s = yi4Var;
        this.x = new fm(yi4Var, 320L, f73.h, 0);
        yi4Var.setTextSize(bm.M(10.0f));
        yi4Var.setTypeface(bm.o());
        yi4Var.setGravity(5);
        yi4Var.setPadding(bm.M(4.66f), 0, bm.M(4.66f), 0);
        int i3 = fi6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(yi4Var, x2f.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        kj4 kj4Var = this.E;
        String M0 = fi6.M0(kj4Var.getUserConfig().p() ? 2131750574 : 2131750573, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = vxb.l8;
            i2 = kj4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        yi4 yi4Var = this.s;
        if (!z2) {
            yi4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            f73 f73Var = f73.h;
            duration.setInterpolator(f73Var).start();
            yi4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(f73Var).start();
        }
    }

    public final void e(CharSequence charSequence, boolean z) {
        if (charSequence == null) {
            charSequence = "";
        }
        boolean z2 = false;
        if (charSequence.length() > 12) {
            charSequence = charSequence.subSequence(0, 12);
        }
        yi4 yi4Var = this.s;
        CharSequence m = oy3.m(charSequence, yi4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !fi6.a0) {
            z2 = true;
        }
        yi4Var.c(m, z2, true);
    }
}
