// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class z3d extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new z3d());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        a4d a4dVar = (a4d) view;
        String charSequence = kicVar.m.toString();
        long j = kicVar.C;
        int i = kicVar.A;
        boolean z2 = kicVar.r;
        TextView textView = a4dVar.c;
        TextView textView2 = a4dVar.b;
        textView2.setText(v3d.b0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) ki6.M0(2131748497, null));
            spannableStringBuilder.setSpan(new th6(bm.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.w(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(ki6.V(null, null, 2131742583, spannableStringBuilder, ki6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        a4dVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new a4d(context, cybVar);
    }
}
