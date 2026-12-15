// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class wca extends fsc {
    public boolean x0;
    public final /* synthetic */ bda y0;
    public final /* synthetic */ bda z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wca(bda bdaVar, Context context) {
        super(context);
        this.z0 = bdaVar;
        this.y0 = bdaVar;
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

    @Override // fsc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        bda bdaVar = this.z0;
        currentTopOffset = bdaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = bdaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - bdaVar.d) > bm.M(1.0f)) {
            return false;
        }
        return A(motionEvent);
    }

    @Override // fsc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        bda bdaVar = this.z0;
        currentTopOffset = bdaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = bdaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - bdaVar.d) > bm.M(1.0f)) {
            return false;
        }
        return B(motionEvent);
    }
}
