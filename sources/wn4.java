// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wn4 extends xr5 {
    public final /* synthetic */ go4 H;
    public final TextView r;
    public final vn4 s;
    public int w;
    public final gn x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wn4(go4 go4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        h8c h8cVar;
        this.H = go4Var;
        int i = l8c.F6;
        h8cVar = ((e) go4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        n9c.X(textView, l8c.t6, go4Var.getResourceProvider());
        textView.setText(xo6.M0(go4Var.getUserConfig().p() ? 2131750538 : 2131750537, null));
        textView.setGravity(5);
        int i2 = (xo6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, mgf.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        vn4 vn4Var = new vn4(this, getContext());
        this.s = vn4Var;
        this.x = new gn(vn4Var, 320L, m93.h, 0);
        vn4Var.setTextSize(cn.M(10.0f));
        vn4Var.setTypeface(cn.o());
        vn4Var.setGravity(5);
        vn4Var.setPadding(cn.M(4.66f), 0, cn.M(4.66f), 0);
        int i3 = xo6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(vn4Var, mgf.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        go4 go4Var = this.H;
        String M0 = xo6.M0(go4Var.getUserConfig().p() ? 2131750538 : 2131750537, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = l8c.l8;
            i2 = go4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        vn4 vn4Var = this.s;
        if (!z2) {
            vn4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            m93 m93Var = m93.h;
            duration.setInterpolator(m93Var).start();
            vn4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(m93Var).start();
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
        vn4 vn4Var = this.s;
        CharSequence m = u24.m(charSequence, vn4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !xo6.a0) {
            z2 = true;
        }
        vn4Var.c(m, z2, true);
    }
}
