// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yf4 extends bh5 {
    public final /* synthetic */ fg4 H;
    public final TextView r;
    public final xf4 s;
    public int w;
    public final tm x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yf4(fg4 fg4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        ave aveVar;
        this.H = fg4Var;
        int i = eve.F6;
        aveVar = ((e) fg4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        fwe.X(textView, eve.t6, fg4Var.getResourceProvider());
        textView.setText(md6.M0(fg4Var.getUserConfig().p() ? 2131750538 : 2131750537, null));
        textView.setGravity(5);
        int i2 = (md6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, f2i.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        xf4 xf4Var = new xf4(this, getContext());
        this.s = xf4Var;
        this.x = new tm(xf4Var, 320L, q33.h, 0);
        xf4Var.setTextSize(pm.M(10.0f));
        xf4Var.setTypeface(pm.o());
        xf4Var.setGravity(5);
        xf4Var.setPadding(pm.M(4.66f), 0, pm.M(4.66f), 0);
        int i3 = md6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(xf4Var, f2i.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        fg4 fg4Var = this.H;
        String M0 = md6.M0(fg4Var.getUserConfig().p() ? 2131750538 : 2131750537, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = eve.l8;
            i2 = fg4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        xf4 xf4Var = this.s;
        if (!z2) {
            xf4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            q33 q33Var = q33.h;
            duration.setInterpolator(q33Var).start();
            xf4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(q33Var).start();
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
        xf4 xf4Var = this.s;
        CharSequence m = lw3.m(charSequence, xf4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !md6.a0) {
            z2 = true;
        }
        xf4Var.c(m, z2, true);
    }
}
