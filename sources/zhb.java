// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class zhb extends qm5 {
    public final /* synthetic */ hib a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zhb(hib hibVar, Context context) {
        super(context);
        this.a = hibVar;
    }

    @Override // qm5, android.view.View
    public final void invalidate() {
        super.invalidate();
        a40 a40Var = this.a.G0;
        if (a40Var != null) {
            a40Var.m();
        }
    }
}
