// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class x3d extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new x3d());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        y3d y3dVar = (y3d) view;
        String charSequence = iicVar.m.toString();
        long j = iicVar.C;
        int i = iicVar.A;
        boolean z2 = iicVar.r;
        TextView textView = y3dVar.c;
        TextView textView2 = y3dVar.b;
        textView2.setText(t3d.b0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) ii6.M0(2131748497, null));
            spannableStringBuilder.setSpan(new rh6(bm.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.w(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(ii6.V(null, null, 2131742583, spannableStringBuilder, ii6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        y3dVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new y3d(context, aybVar);
    }
}
