// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class w26 extends eh9 {
    public final /* synthetic */ Bitmap F;
    public final /* synthetic */ ri8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w26(ri8 ri8Var, Context context, u38 u38Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, u38Var, bitmap, null, null);
        this.G = ri8Var;
        this.F = bitmap2;
    }

    @Override // eh9
    public final void g(u11 u11Var) {
        int indexOf = u11.a.indexOf(u11Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        ri8 ri8Var = this.G;
        ri8Var.n1.b(indexOf);
        ri8Var.s(u11Var);
    }
}
