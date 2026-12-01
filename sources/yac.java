// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class yac extends ub9 {
    public final /* synthetic */ fbc f3;
    public final /* synthetic */ ibc g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yac(ibc ibcVar, Context context, fbc fbcVar) {
        super(context, null);
        this.g3 = ibcVar;
        this.f3 = fbcVar;
    }

    @Override // ub9
    public final boolean I0(float f) {
        return f >= ((float) (gl.M(58.0f) + this.g3.F));
    }

    @Override // ub9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.g3.G = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent) || this.f3.d(this, motionEvent);
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.g3.M != null) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3.I) {
            return;
        }
        super.requestLayout();
    }
}
