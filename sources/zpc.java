// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zpc extends lp2 {
    public final /* synthetic */ aqc E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zpc(aqc aqcVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = aqcVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        aqc aqcVar = this.E;
        boolean z = aqcVar.d;
        float f = aqcVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
