// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yj4 extends bm5 {
    public final /* synthetic */ ik4 H;
    public final TextView r;
    public final xj4 s;
    public int w;
    public final rm x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yj4(ik4 ik4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        ule uleVar;
        this.H = ik4Var;
        int i = yle.F6;
        uleVar = ((e) ik4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        ane.X(textView, yle.t6, ik4Var.getResourceProvider());
        textView.setText(fj6.M0(ik4Var.getUserConfig().p() ? 2131750538 : 2131750537, null));
        textView.setGravity(5);
        int i2 = (fj6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, euh.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        xj4 xj4Var = new xj4(this, getContext());
        this.s = xj4Var;
        this.x = new rm(xj4Var, 320L, i63.h, 0);
        xj4Var.setTextSize(nm.M(10.0f));
        xj4Var.setTypeface(nm.o());
        xj4Var.setGravity(5);
        xj4Var.setPadding(nm.M(4.66f), 0, nm.M(4.66f), 0);
        int i3 = fj6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(xj4Var, euh.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        ik4 ik4Var = this.H;
        String M0 = fj6.M0(ik4Var.getUserConfig().p() ? 2131750538 : 2131750537, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = yle.l8;
            i2 = ik4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        xj4 xj4Var = this.s;
        if (!z2) {
            xj4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            i63 i63Var = i63.h;
            duration.setInterpolator(i63Var).start();
            xj4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(i63Var).start();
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
        xj4 xj4Var = this.s;
        CharSequence m = oz3.m(charSequence, xj4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !fj6.a0) {
            z2 = true;
        }
        xj4Var.c(m, z2, true);
    }
}
