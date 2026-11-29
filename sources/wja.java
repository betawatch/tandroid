// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wja extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ zla q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wja(zla zlaVar, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.q0 = zlaVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int e(int i) {
        return this.q0.c1(i);
    }
}
