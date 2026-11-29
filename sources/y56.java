// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class y56 extends an8 {
    public final /* synthetic */ j66 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y56(j66 j66Var, Context context, wqb wqbVar) {
        super(wqbVar, context, true);
        this.S = j66Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S.a2) {
            return;
        }
        super.invalidate();
    }
}
