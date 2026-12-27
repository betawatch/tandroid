// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class yub extends uu5 {
    public final /* synthetic */ gvb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yub(gvb gvbVar, Context context) {
        super(context);
        this.a = gvbVar;
    }

    @Override // uu5, android.view.View
    public final void invalidate() {
        super.invalidate();
        s50 s50Var = this.a.J0;
        if (s50Var != null) {
            s50Var.m();
        }
    }
}
