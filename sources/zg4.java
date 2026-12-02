// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class zg4 extends li5 {
    public final /* synthetic */ lh4 E;
    public final TextView r;
    public final yg4 s;
    public int w;
    public final kl x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zg4(lh4 lh4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        atb atbVar;
        this.E = lh4Var;
        int i = etb.L6;
        atbVar = ((e) lh4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        cub.X(textView, etb.z6, lh4Var.getResourceProvider());
        textView.setText(ue6.M0(lh4Var.getUserConfig().p() ? 2131750572 : 2131750571, null));
        textView.setGravity(5);
        int i2 = (ue6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, vxe.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        yg4 yg4Var = new yg4(this, getContext());
        this.s = yg4Var;
        this.x = new kl(yg4Var, 320L, q53.h, 0);
        yg4Var.setTextSize(gl.M(10.0f));
        yg4Var.setTypeface(gl.o());
        yg4Var.setGravity(5);
        yg4Var.setPadding(gl.M(4.66f), 0, gl.M(4.66f), 0);
        int i3 = ue6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(yg4Var, vxe.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        lh4 lh4Var = this.E;
        String M0 = ue6.M0(lh4Var.getUserConfig().p() ? 2131750572 : 2131750571, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = etb.r8;
            i2 = lh4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        yg4 yg4Var = this.s;
        if (!z2) {
            yg4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            q53 q53Var = q53.h;
            duration.setInterpolator(q53Var).start();
            yg4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(q53Var).start();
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
        yg4 yg4Var = this.s;
        CharSequence m = yw3.m(charSequence, yg4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !ue6.a0) {
            z2 = true;
        }
        yg4Var.c(m, z2, true);
    }
}
