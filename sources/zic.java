// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zic extends go2 {
    public final /* synthetic */ ajc E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zic(ajc ajcVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = ajcVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        ajc ajcVar = this.E;
        boolean z = ajcVar.d;
        float f = ajcVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
