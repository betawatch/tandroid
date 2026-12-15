// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class y8b extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new y8b());
    }

    public static kic i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        kic M = kic.M(y8b.class);
        M.d = i;
        M.A = i2;
        long j = tL_starsTopupOption.stars;
        M.C = j;
        M.m = ki6.H(' ', "StarsCount", (int) j);
        M.n = tL_starsTopupOption.loadingStorePrice ? null : mj0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        M.H = tL_starsTopupOption;
        return M;
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        z8b z8bVar = (z8b) view;
        int i = kicVar.A;
        CharSequence charSequence = kicVar.m;
        CharSequence charSequence2 = kicVar.n;
        jo joVar = z8bVar.e;
        TextView textView = z8bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        z8bVar.n = i;
        if (!equals) {
            z8bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (z8bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                z8bVar.f = spannableString;
                spannableString.setSpan(new th6(bm.M(55.0f), joVar), 0, z8bVar.f.length(), 33);
            }
            charSequence2 = z8bVar.f;
        }
        joVar.setText(charSequence2);
        float f = ki6.a0 ? -1.0f : 1.0f;
        if (equals) {
            textView.animate().translationX(f * (i - 1) * bm.M(2.66f)).setDuration(320L).setInterpolator(f73.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * bm.M(2.66f));
        }
        z8bVar.h = z;
        z8bVar.invalidate();
    }

    @Override // jic
    public final boolean c(kic kicVar, kic kicVar2) {
        return kicVar.A == kicVar2.A && kicVar.d == kicVar2.d && TextUtils.equals(kicVar.n, kicVar2.n);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new z8b(context, cybVar);
    }

    @Override // jic
    public final boolean e(kic kicVar, kic kicVar2) {
        return kicVar.d == kicVar2.d;
    }
}
