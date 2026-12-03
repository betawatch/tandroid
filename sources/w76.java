// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class w76 extends tp8 {
    public final /* synthetic */ i86 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w76(i86 i86Var, Context context, rtb rtbVar) {
        super(rtbVar, context, true);
        this.S = i86Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
