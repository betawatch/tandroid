// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yia extends b29 {
    public final /* synthetic */ zia Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yia(zia ziaVar, Context context) {
        super(2, null, context);
        this.Q = ziaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        zia ziaVar = this.Q;
        if (ziaVar.getParent() instanceof View) {
            ((View) ziaVar.getParent()).invalidate();
        }
    }
}
