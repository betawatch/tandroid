// default package

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wcb extends ImageReceiver {
    public final /* synthetic */ cyb K1;
    public final /* synthetic */ xcb L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wcb(xcb xcbVar, cyb cybVar) {
        super(null);
        this.L1 = xcbVar;
        this.K1 = cybVar;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        xcb xcbVar = this.L1;
        ImageView imageView = xcbVar.K;
        if ((drawable instanceof BitmapDrawable) && xcbVar.L == 0) {
            int J0 = bm.J0(((BitmapDrawable) drawable).getBitmap());
            xcbVar.L = J0;
            if (J0 == -1 || J0 == 0) {
                int i3 = gyb.k5;
                cyb cybVar = this.K1;
                xcbVar.L = gyb.u0(i3, cybVar);
                izb.B(imageView, gyb.Y(bm.M(12.0f), xcbVar.L), izb.M(i3), cybVar);
            } else {
                imageView.setBackground(gyb.Y(bm.M(12.0f), xcbVar.L));
            }
            invalidate();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
