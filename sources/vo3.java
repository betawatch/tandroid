// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vo3 extends en3 {
    public final /* synthetic */ gq3 S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vo3(gq3 gq3Var, Context context, gq3 gq3Var2, int i, int i2) {
        super(context, gq3Var2, i, i2);
        this.S0 = gq3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.S0).actionBar;
        return !aVar.D() && super.dispatchTouchEvent(motionEvent);
    }
}
