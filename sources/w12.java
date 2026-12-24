// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class w12 extends b02 {
    public final /* synthetic */ u22 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w12(u22 u22Var, k0c k0cVar, Context context) {
        super(R.drawable.send_plane_24, k0cVar, context, false);
        this.z0 = u22Var;
    }

    @Override // b02
    public final boolean b() {
        return false;
    }

    @Override // b02
    public final boolean c() {
        return !this.z0.d2;
    }

    @Override // b02
    public final int getFillColor() {
        return p0c.u0(p0c.M5, this.z0.a);
    }
}
