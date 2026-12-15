// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xsc extends gtc {
    public final /* synthetic */ htc v0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xsc(htc htcVar, Context context, boolean z, int i, cyb cybVar) {
        super(i, cybVar, context, z);
        this.v0 = htcVar;
    }

    @Override // gtc
    public final void g(float f, int i, int i2) {
        super.g(f, i, i2);
        this.v0.z(f <= 0.5f ? i : i2, i < i2);
    }
}
