// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yya extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ a1b u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yya(a1b a1bVar, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.u0 = a1bVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int f(int i) {
        return this.u0.i1(i);
    }
}
