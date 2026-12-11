// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class xkb extends gj6 {
    public final /* synthetic */ ykb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xkb(ykb ykbVar, Context context, float f) {
        super(context, f);
        this.S = ykbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
