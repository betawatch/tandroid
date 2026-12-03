// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class y12 extends c02 {
    public final /* synthetic */ w22 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y12(w22 w22Var, rtb rtbVar, Context context) {
        super(R.drawable.send_plane_24, rtbVar, context, false);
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
        return wtb.v0(wtb.S5, this.z0.a);
    }
}
