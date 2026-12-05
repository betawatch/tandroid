// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class y12 extends c02 {
    public final /* synthetic */ w22 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y12(w22 w22Var, hvb hvbVar, Context context) {
        super(R.drawable.send_plane_24, hvbVar, context, false);
        this.z0 = w22Var;
    }

    @Override // c02
    public final boolean b() {
        return false;
    }

    @Override // c02
    public final boolean c() {
        return !this.z0.d2;
    }

    @Override // c02
    public final int getFillColor() {
        return lvb.v0(lvb.S5, this.z0.a);
    }
}
