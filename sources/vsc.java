// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vsc extends etc {
    public final /* synthetic */ ftc v0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vsc(ftc ftcVar, Context context, boolean z, int i, ayb aybVar) {
        super(i, aybVar, context, z);
        this.v0 = ftcVar;
    }

    @Override // etc
    public final void g(float f, int i, int i2) {
        super.g(f, i, i2);
        this.v0.z(f <= 0.5f ? i : i2, i < i2);
    }
}
