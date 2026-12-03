// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class zlc extends qo2 {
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
