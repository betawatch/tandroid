// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class v8b extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new v8b());
    }

    public static iic i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        iic M = iic.M(v8b.class);
        M.d = i;
        M.A = i2;
        long j = tL_starsTopupOption.stars;
        M.C = j;
        M.m = ii6.H(' ', "StarsCount", (int) j);
        M.n = tL_starsTopupOption.loadingStorePrice ? null : mj0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        M.H = tL_starsTopupOption;
        return M;
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        w8b w8bVar = (w8b) view;
        int i = iicVar.A;
        CharSequence charSequence = iicVar.m;
        CharSequence charSequence2 = iicVar.n;
        jo joVar = w8bVar.e;
        TextView textView = w8bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        w8bVar.n = i;
        if (!equals) {
            w8bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (w8bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                w8bVar.f = spannableString;
                spannableString.setSpan(new rh6(bm.M(55.0f), joVar), 0, w8bVar.f.length(), 33);
            }
            charSequence2 = w8bVar.f;
        }
        joVar.setText(charSequence2);
        float f = ii6.a0 ? -1.0f : 1.0f;
        if (equals) {
            textView.animate().translationX(f * (i - 1) * bm.M(2.66f)).setDuration(320L).setInterpolator(f73.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * bm.M(2.66f));
        }
        w8bVar.h = z;
        w8bVar.invalidate();
    }

    @Override // hic
    public final boolean c(iic iicVar, iic iicVar2) {
        return iicVar.A == iicVar2.A && iicVar.d == iicVar2.d && TextUtils.equals(iicVar.n, iicVar2.n);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new w8b(context, aybVar);
    }

    @Override // hic
    public final boolean e(iic iicVar, iic iicVar2) {
        return iicVar.d == iicVar2.d;
    }
}
