// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class z02 extends ez1 {
    public final /* synthetic */ s12 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z02(s12 s12Var, trb trbVar, Context context) {
        super(R.drawable.send_plane_24, trbVar, context, false);
        this.z0 = s12Var;
    }

    @Override // ez1
    public final boolean b() {
        return false;
    }

    @Override // ez1
    public final boolean c() {
        return !this.z0.R2;
    }

    @Override // ez1
    public final int getFillColor() {
        return xrb.v0(xrb.S5, this.z0.J0);
    }
}
