// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class y76 extends up8 {
    public final /* synthetic */ k86 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y76(k86 k86Var, Context context, stb stbVar) {
        super(stbVar, context, true);
        this.S = k86Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
