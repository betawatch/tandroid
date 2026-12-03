// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
