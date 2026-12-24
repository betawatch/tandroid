// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class w99 implements b06 {
    public final /* synthetic */ Runnable[] a;

    public w99(Runnable[] runnableArr) {
        this.a = runnableArr;
    }

    @Override // b06
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (imageReceiver.A()) {
            Runnable[] runnableArr = this.a;
            if (runnableArr[0] != null) {
                vj9 x = imageReceiver.x();
                if (x == null) {
                    runnableArr[0].run();
                    runnableArr[0] = null;
                } else if (x.u()) {
                    x.C0 = new h99(runnableArr, (byte) 3);
                } else {
                    runnableArr[0].run();
                    runnableArr[0] = null;
                }
            }
        }
    }

    @Override // b06
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // b06
    public final void A(int i, Drawable drawable) {
    }
}
