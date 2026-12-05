// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class xjb extends xh6 {
    public final /* synthetic */ yjb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xjb(yjb yjbVar, Context context, float f) {
        super(context, f);
        this.S = yjbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
