// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class vx8 implements ir5 {
    public final /* synthetic */ Runnable[] a;

    public vx8(Runnable[] runnableArr) {
        this.a = runnableArr;
    }

    @Override // ir5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (imageReceiver.B()) {
            Runnable[] runnableArr = this.a;
            if (runnableArr[0] != null) {
                l79 y = imageReceiver.y();
                if (y == null) {
                    runnableArr[0].run();
                    runnableArr[0] = null;
                } else if (y.t()) {
                    y.B0 = new rj8(runnableArr, (byte) 17);
                } else {
                    runnableArr[0].run();
                    runnableArr[0] = null;
                }
            }
        }
    }

    @Override // ir5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // ir5
    public final void H(int i, Drawable drawable) {
    }
}
