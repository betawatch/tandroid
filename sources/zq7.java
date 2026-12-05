// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zq7 extends yc4 {
    public final /* synthetic */ int F;
    public final /* synthetic */ zn0 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zq7(zn0 zn0Var, Context context, gr7 gr7Var, hvb hvbVar, yi7 yi7Var, int i) {
        super(context, gr7Var, hvbVar, yi7Var);
        this.G = zn0Var;
        this.F = i;
    }

    @Override // yc4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((lr7) this.G.c).T0(this.F) && super.onInterceptTouchEvent(motionEvent);
    }
}
