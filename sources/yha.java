// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yha extends b19 {
    public final /* synthetic */ zha Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yha(zha zhaVar, Context context) {
        super(2, null, context);
        this.Q = zhaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        zha zhaVar = this.Q;
        if (zhaVar.getParent() instanceof View) {
            ((View) zhaVar.getParent()).invalidate();
        }
    }
}
