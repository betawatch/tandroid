// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class voe extends epe {
    public final /* synthetic */ fpe y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public voe(fpe fpeVar, Context context, boolean z, int i, krd krdVar) {
        super(i, krdVar, context, z);
        this.y0 = fpeVar;
    }

    @Override // epe
    public final void g(float f, int i, int i2) {
        super.g(f, i, i2);
        this.y0.y(f <= 0.5f ? i : i2, i < i2);
    }
}
