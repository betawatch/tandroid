// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wg6 extends n09 {
    public final /* synthetic */ ih6 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg6(ih6 ih6Var, Context context, bqd bqdVar) {
        super(bqdVar, context, true);
        this.a0 = ih6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.a0.Z1) {
            return;
        }
        super.invalidate();
    }
}
