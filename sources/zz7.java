// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zz7 extends fi4 {
    public final /* synthetic */ int I;
    public final /* synthetic */ wp0 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz7(wp0 wp0Var, Context context, f08 f08Var, bqd bqdVar, jr7 jr7Var, int i) {
        super(context, f08Var, bqdVar, jr7Var);
        this.J = wp0Var;
        this.I = i;
    }

    @Override // fi4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((k08) this.J.c).b1(this.I) && super.onInterceptTouchEvent(motionEvent);
    }
}
