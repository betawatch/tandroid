// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class zca extends nsc {
    public boolean x0;
    public final /* synthetic */ eda y0;
    public final /* synthetic */ eda z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zca(eda edaVar, Context context) {
        super(context);
        this.z0 = edaVar;
        this.y0 = edaVar;
    }

    public final boolean A(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.x0 = true;
        }
        if (this.x0 && this.y0.y <= 0) {
            try {
                return super.onInterceptTouchEvent(motionEvent);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final boolean B(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.x0 = true;
        }
        if (!this.x0 || this.y0.y > 0) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float y = motionEvent.getY();
        currentTopOffset = this.z0.getCurrentTopOffset();
        if (y >= currentTopOffset || motionEvent.getAction() != 0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // nsc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        eda edaVar = this.z0;
        currentTopOffset = edaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = edaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - edaVar.d) > bm.M(1.0f)) {
            return false;
        }
        return A(motionEvent);
    }

    @Override // nsc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        eda edaVar = this.z0;
        currentTopOffset = edaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = edaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - edaVar.d) > bm.M(1.0f)) {
            return false;
        }
        return B(motionEvent);
    }
}
