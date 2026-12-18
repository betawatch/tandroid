// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wf6 extends d09 {
    public final /* synthetic */ ig6 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf6(ig6 ig6Var, Context context, f6c f6cVar) {
        super(f6cVar, context, true);
        this.a0 = ig6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.a0.Z1) {
            return;
        }
        super.invalidate();
    }
}
