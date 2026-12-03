// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class z12 extends d02 {
    public final /* synthetic */ x22 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z12(x22 x22Var, stb stbVar, Context context) {
        super(R.drawable.send_plane_24, stbVar, context, false);
        this.z0 = x22Var;
    }

    @Override // d02
    public final boolean b() {
        return false;
    }

    @Override // d02
    public final boolean c() {
        return !this.z0.d2;
    }

    @Override // d02
    public final int getFillColor() {
        return wtb.v0(wtb.S5, this.z0.a);
    }
}
