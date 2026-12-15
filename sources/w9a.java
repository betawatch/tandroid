// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class w9a extends zt8 {
    public final /* synthetic */ x9a N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w9a(x9a x9aVar, Context context) {
        super(2, null, context);
        this.N = x9aVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        x9a x9aVar = this.N;
        if (x9aVar.getParent() instanceof View) {
            ((View) x9aVar.getParent()).invalidate();
        }
    }
}
