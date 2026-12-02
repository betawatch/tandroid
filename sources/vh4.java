// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class vh4 extends gj5 {
    public final /* synthetic */ hi4 E;
    public final TextView r;
    public final uh4 s;
    public int w;
    public final sl x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vh4(hi4 hi4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        stb stbVar;
        this.E = hi4Var;
        int i = xtb.L6;
        stbVar = ((e) hi4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        vub.X(textView, xtb.z6, hi4Var.getResourceProvider());
        textView.setText(pf6.M0(hi4Var.getUserConfig().p() ? 2131750572 : 2131750571, null));
        textView.setGravity(5);
        int i2 = (pf6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, tye.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        uh4 uh4Var = new uh4(this, getContext());
        this.s = uh4Var;
        this.x = new sl(uh4Var, 320L, j63.h, 0);
        uh4Var.setTextSize(ol.M(10.0f));
        uh4Var.setTypeface(ol.o());
        uh4Var.setGravity(5);
        uh4Var.setPadding(ol.M(4.66f), 0, ol.M(4.66f), 0);
        int i3 = pf6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(uh4Var, tye.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        hi4 hi4Var = this.E;
        String M0 = pf6.M0(hi4Var.getUserConfig().p() ? 2131750572 : 2131750571, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = xtb.r8;
            i2 = hi4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        uh4 uh4Var = this.s;
        if (!z2) {
            uh4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            j63 j63Var = j63.h;
            duration.setInterpolator(j63Var).start();
            uh4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(j63Var).start();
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
        uh4 uh4Var = this.s;
        CharSequence m = sx3.m(charSequence, uh4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !pf6.a0) {
            z2 = true;
        }
        uh4Var.c(m, z2, true);
    }
}
