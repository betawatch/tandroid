// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wnc extends uo2 {
    public final /* synthetic */ xnc E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wnc(xnc xncVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = xncVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        xnc xncVar = this.E;
        boolean z = xncVar.d;
        float f = xncVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
