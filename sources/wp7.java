// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class wp7 extends tb4 {
    public final /* synthetic */ int F;
    public final /* synthetic */ mn0 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wp7(mn0 mn0Var, Context context, dq7 dq7Var, atb atbVar, xh7 xh7Var, int i) {
        super(context, dq7Var, atbVar, xh7Var);
        this.G = mn0Var;
        this.F = i;
    }

    @Override // tb4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((hq7) this.G.c).D0(this.F) && super.onInterceptTouchEvent(motionEvent);
    }
}
