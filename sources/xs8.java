// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xs8 extends g3d {
    public final /* synthetic */ PhotoViewer l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xs8(PhotoViewer photoViewer, Context context, cr8 cr8Var) {
        super(context, cr8Var);
        this.l0 = photoViewer;
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Drawable[] drawableArr = PhotoViewer.i9;
        this.l0.S2();
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            Drawable[] drawableArr = PhotoViewer.i9;
            this.l0.S2();
        }
    }
}
