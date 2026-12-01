// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class y3b extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new y3b());
    }

    public static fdc i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        fdc L = fdc.L(y3b.class);
        L.d = i;
        L.A = i2;
        long j = tL_starsTopupOption.stars;
        L.C = j;
        L.m = ve6.H(' ', "StarsCount", (int) j);
        L.n = tL_starsTopupOption.loadingStorePrice ? null : ni0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        L.H = tL_starsTopupOption;
        return L;
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        z3b z3bVar = (z3b) view;
        int i = fdcVar.A;
        CharSequence charSequence = fdcVar.m;
        CharSequence charSequence2 = fdcVar.n;
        hn hnVar = z3bVar.e;
        TextView textView = z3bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        z3bVar.n = i;
        if (!equals) {
            z3bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (z3bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                z3bVar.f = spannableString;
                spannableString.setSpan(new ee6(gl.M(55.0f), hnVar), 0, z3bVar.f.length(), 33);
            }
            charSequence2 = z3bVar.f;
        }
        hnVar.setText(charSequence2);
        float f = ve6.a0 ? -1.0f : 1.0f;
        if (equals) {
            textView.animate().translationX(f * (i - 1) * gl.M(2.66f)).setDuration(320L).setInterpolator(q53.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * gl.M(2.66f));
        }
        z3bVar.h = z;
        z3bVar.invalidate();
    }

    @Override // edc
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.A == fdcVar2.A && fdcVar.d == fdcVar2.d && TextUtils.equals(fdcVar.n, fdcVar2.n);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new z3b(context, ysbVar);
    }

    @Override // edc
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.d == fdcVar2.d;
    }
}
