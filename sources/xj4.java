// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xj4 extends zl5 {
    public final /* synthetic */ hk4 H;
    public final TextView r;
    public final wj4 s;
    public int w;
    public final rm x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xj4(hk4 hk4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        wie wieVar;
        this.H = hk4Var;
        int i = aje.F6;
        wieVar = ((e) hk4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        cke.X(textView, aje.t6, hk4Var.getResourceProvider());
        textView.setText(ki6.M0(hk4Var.getUserConfig().p() ? 2131750538 : 2131750537, null));
        textView.setGravity(5);
        int i2 = (ki6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, nqh.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        wj4 wj4Var = new wj4(this, getContext());
        this.s = wj4Var;
        this.x = new rm(wj4Var, 320L, h63.h, 0);
        wj4Var.setTextSize(nm.M(10.0f));
        wj4Var.setTypeface(nm.o());
        wj4Var.setGravity(5);
        wj4Var.setPadding(nm.M(4.66f), 0, nm.M(4.66f), 0);
        int i3 = ki6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(wj4Var, nqh.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        hk4 hk4Var = this.H;
        String M0 = ki6.M0(hk4Var.getUserConfig().p() ? 2131750538 : 2131750537, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = aje.l8;
            i2 = hk4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        wj4 wj4Var = this.s;
        if (!z2) {
            wj4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            h63 h63Var = h63.h;
            duration.setInterpolator(h63Var).start();
            wj4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(h63Var).start();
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
        wj4 wj4Var = this.s;
        CharSequence m = nz3.m(charSequence, wj4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !ki6.a0) {
            z2 = true;
        }
        wj4Var.c(m, z2, true);
    }
}
