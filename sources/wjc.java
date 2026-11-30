// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wjc extends jn2 {
    public final /* synthetic */ xjc E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wjc(xjc xjcVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = xjcVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        xjc xjcVar = this.E;
        boolean z = xjcVar.d;
        float f = xjcVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
