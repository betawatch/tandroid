// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class z1b extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new z1b());
    }

    public static aff i(int i, int i2, jyc jycVar) {
        aff M = aff.M(z1b.class);
        M.d = i;
        M.A = i2;
        long j = jycVar.stars;
        M.C = j;
        M.m = rf6.H(' ', "StarsCount", (int) j);
        M.n = jycVar.loadingStorePrice ? null : wj0.h().e(jycVar.amount, jycVar.currency);
        M.H = jycVar;
        return M;
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        a2b a2bVar = (a2b) view;
        int i = affVar.A;
        CharSequence charSequence = affVar.m;
        CharSequence charSequence2 = affVar.n;
        xo xoVar = a2bVar.e;
        TextView textView = a2bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        a2bVar.n = i;
        if (!equals) {
            a2bVar.r.f(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (a2bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                a2bVar.f = spannableString;
                spannableString.setSpan(new je6(pm.M(55.0f), xoVar), 0, a2bVar.f.length(), 33);
            }
            charSequence2 = a2bVar.f;
        }
        xoVar.setText(charSequence2);
        float f = rf6.a0 ? -1.0f : 1.0f;
        if (equals) {
            textView.animate().translationX(f * (i - 1) * pm.M(2.66f)).setDuration(320L).setInterpolator(t43.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * pm.M(2.66f));
        }
        a2bVar.h = z;
        a2bVar.invalidate();
    }

    @Override // zef
    public final boolean c(aff affVar, aff affVar2) {
        return affVar.A == affVar2.A && affVar.d == affVar2.d && TextUtils.equals(affVar.n, affVar2.n);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new a2b(context, wueVar);
    }

    @Override // zef
    public final boolean e(aff affVar, aff affVar2) {
        return affVar.d == affVar2.d;
    }
}
