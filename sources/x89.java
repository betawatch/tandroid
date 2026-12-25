// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class x89 implements xz5 {
    public final /* synthetic */ Runnable[] a;

    public x89(Runnable[] runnableArr) {
        this.a = runnableArr;
    }

    @Override // xz5
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (imageReceiver.A()) {
            Runnable[] runnableArr = this.a;
            if (runnableArr[0] != null) {
                vi9 x = imageReceiver.x();
                if (x == null) {
                    runnableArr[0].run();
                    runnableArr[0] = null;
                } else if (x.u()) {
                    x.C0 = new s69(runnableArr, (byte) 5);
                } else {
                    runnableArr[0].run();
                    runnableArr[0] = null;
                }
            }
        }
    }

    @Override // xz5
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // xz5
    public final void A(int i, Drawable drawable) {
    }
}
