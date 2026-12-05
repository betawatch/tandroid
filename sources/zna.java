// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zna extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ bqa q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zna(bqa bqaVar, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.q0 = bqaVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int e(int i) {
        return this.q0.g1(i);
    }
}
