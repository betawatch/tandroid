// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
