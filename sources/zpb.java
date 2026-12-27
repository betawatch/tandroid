// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class zpb extends ImageReceiver {
    public final /* synthetic */ Runnable[] Q1;
    public final /* synthetic */ ey0 R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zpb(Runnable[] runnableArr, ey0 ey0Var) {
        super(null);
        this.Q1 = runnableArr;
        this.R1 = ey0Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean g0 = super.g0(drawable, str, i, z, i2);
        Runnable runnable = this.Q1[0];
        if (runnable != null) {
            an.r(runnable);
            ((lpb) this.R1.d).run();
        }
        an.h3(new tcb((Object) this, (byte) 21));
        return g0;
    }
}
