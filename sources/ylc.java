// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ylc extends po2 {
    public final /* synthetic */ zlc E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ylc(zlc zlcVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = zlcVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        zlc zlcVar = this.E;
        boolean z = zlcVar.d;
        float f = zlcVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
