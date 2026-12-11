// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class yeb extends ImageReceiver {
    public final /* synthetic */ Runnable[] K1;
    public final /* synthetic */ ww0 L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yeb(Runnable[] runnableArr, ww0 ww0Var) {
        super(null);
        this.K1 = runnableArr;
        this.L1 = ww0Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean h0 = super.h0(drawable, str, i, z, i2);
        Runnable runnable = this.K1[0];
        if (runnable != null) {
            am.r(runnable);
            ((sdb) this.L1.d).run();
        }
        am.f3(new lab(this, (byte) 9));
        return h0;
    }
}
