// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ww5 extends r96 {
    public final /* synthetic */ bx5 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ww5(bx5 bx5Var, Context context, e eVar, ly0 ly0Var, boolean z) {
        super(context, eVar, ly0Var, false, z);
        this.N = bx5Var;
    }

    @Override // r96
    public final void e(SpannableStringBuilder spannableStringBuilder) {
        gx5 gx5Var = this.N.c;
        cy0 cy0Var = gx5Var.c;
        int i = gx5.d2;
        u31 Q = new c41(cy0Var, gx5Var.H0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
