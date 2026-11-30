// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vu5 extends p76 {
    public final /* synthetic */ zu5 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu5(zu5 zu5Var, Context context, e eVar, nx0 nx0Var, boolean z) {
        super(context, eVar, nx0Var, false, z);
        this.N = zu5Var;
    }

    @Override // p76
    public final void e(SpannableStringBuilder spannableStringBuilder) {
        ev5 ev5Var = this.N.c;
        ex0 ex0Var = ev5Var.c;
        int i = ev5.h2;
        w21 Q = new e31(ex0Var, ev5Var.J0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
