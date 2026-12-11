// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zoa extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ era r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zoa(era eraVar, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.r0 = eraVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int f(int i) {
        return this.r0.g1(i);
    }
}
