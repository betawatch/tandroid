// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class z3b extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new z3b());
    }

    public static hdc i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        hdc L = hdc.L(z3b.class);
        L.d = i;
        L.A = i2;
        long j = tL_starsTopupOption.stars;
        L.C = j;
        L.m = ue6.H(' ', "StarsCount", (int) j);
        L.n = tL_starsTopupOption.loadingStorePrice ? null : ni0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        L.H = tL_starsTopupOption;
        return L;
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        a4b a4bVar = (a4b) view;
        int i = hdcVar.A;
        CharSequence charSequence = hdcVar.m;
        CharSequence charSequence2 = hdcVar.n;
        hn hnVar = a4bVar.e;
        TextView textView = a4bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        a4bVar.n = i;
        if (!equals) {
            a4bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (a4bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                a4bVar.f = spannableString;
                spannableString.setSpan(new de6(gl.M(55.0f), hnVar), 0, a4bVar.f.length(), 33);
            }
            charSequence2 = a4bVar.f;
        }
        hnVar.setText(charSequence2);
        float f = ue6.a0 ? -1.0f : 1.0f;
        if (equals) {
            textView.animate().translationX(f * (i - 1) * gl.M(2.66f)).setDuration(320L).setInterpolator(q53.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * gl.M(2.66f));
        }
        a4bVar.h = z;
        a4bVar.invalidate();
    }

    @Override // gdc
    public final boolean c(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.A == hdcVar2.A && hdcVar.d == hdcVar2.d && TextUtils.equals(hdcVar.n, hdcVar2.n);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new a4b(context, atbVar);
    }

    @Override // gdc
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.d == hdcVar2.d;
    }
}
