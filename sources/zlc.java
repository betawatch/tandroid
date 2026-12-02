// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class zlc extends po2 {
    public final /* synthetic */ amc E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zlc(amc amcVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = amcVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        amc amcVar = this.E;
        boolean z = amcVar.d;
        float f = amcVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
