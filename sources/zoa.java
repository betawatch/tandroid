// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zoa extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ uqa u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zoa(uqa uqaVar, Context context, wie wieVar) {
        super(context, wieVar);
        this.u0 = uqaVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int f(int i) {
        return this.u0.j1(i);
    }
}
