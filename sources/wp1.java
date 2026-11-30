// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wp1 extends fa2 {
    public final /* synthetic */ cv1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wp1(cv1 cv1Var, Activity activity, int i, TLRPC.Document document, kqb kqbVar) {
        super(activity, i, document, kqbVar);
        this.N = cv1Var;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        cv1 cv1Var = this.N;
        float y2 = cv1Var.g1.getY() + y;
        this.K = cv1Var.m1.getBackgroundSizeY();
        this.J = y2;
    }
}
