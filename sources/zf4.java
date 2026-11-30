// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zf4 extends kg5 {
    public final /* synthetic */ kg4 E;
    public final TextView r;
    public final yf4 s;
    public int w;
    public final kl x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zf4(kg4 kg4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        kqb kqbVar;
        this.E = kg4Var;
        int i = pqb.L6;
        kqbVar = ((e) kg4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        nrb.X(textView, pqb.z6, kg4Var.getResourceProvider());
        textView.setText(sc6.M0(kg4Var.getUserConfig().p() ? 2131750572 : 2131750571, null));
        textView.setGravity(5);
        int i2 = (sc6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, que.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        yf4 yf4Var = new yf4(this, getContext());
        this.s = yf4Var;
        this.x = new kl(yf4Var, 320L, t43.h, 0);
        yf4Var.setTextSize(gl.M(10.0f));
        yf4Var.setTypeface(gl.o());
        yf4Var.setGravity(5);
        yf4Var.setPadding(gl.M(4.66f), 0, gl.M(4.66f), 0);
        int i3 = sc6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(yf4Var, que.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        kg4 kg4Var = this.E;
        String M0 = sc6.M0(kg4Var.getUserConfig().p() ? 2131750572 : 2131750571, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = pqb.r8;
            i2 = kg4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        yf4 yf4Var = this.s;
        if (!z2) {
            yf4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).start();
            yf4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(t43Var).start();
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
        yf4 yf4Var = this.s;
        CharSequence m = yv3.m(charSequence, yf4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !sc6.a0) {
            z2 = true;
        }
        yf4Var.c(m, z2, true);
    }
}
