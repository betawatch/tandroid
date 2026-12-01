// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class vac extends tb9 {
    public final /* synthetic */ cbc f3;
    public final /* synthetic */ fbc g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vac(fbc fbcVar, Context context, cbc cbcVar) {
        super(context, null);
        this.g3 = fbcVar;
        this.f3 = cbcVar;
    }

    @Override // tb9
    public final boolean I0(float f) {
        return f >= ((float) (gl.M(58.0f) + this.g3.F));
    }

    @Override // tb9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.g3.G = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent) || this.f3.d(this, motionEvent);
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.g3.M != null) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3.I) {
            return;
        }
        super.requestLayout();
    }
}
