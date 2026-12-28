// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class z12 extends e02 {
    public final /* synthetic */ v22 C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z12(v22 v22Var, wie wieVar, Context context) {
        super(R.drawable.send_plane_24, wieVar, context, false);
        this.C0 = v22Var;
    }

    @Override // e02
    public final boolean b() {
        return false;
    }

    @Override // e02
    public final boolean c() {
        return !this.C0.g2;
    }

    @Override // e02
    public final int getFillColor() {
        return aje.u0(aje.M5, this.C0.a);
    }
}
