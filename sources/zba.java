// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class zba extends wqc {
    public boolean x0;
    public final /* synthetic */ eca y0;
    public final /* synthetic */ eca z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zba(eca ecaVar, Context context) {
        super(context);
        this.z0 = ecaVar;
        this.y0 = ecaVar;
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

    @Override // wqc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        eca ecaVar = this.z0;
        currentTopOffset = ecaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = ecaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - ecaVar.d) > bm.M(1.0f)) {
            return false;
        }
        return A(motionEvent);
    }

    @Override // wqc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        eca ecaVar = this.z0;
        currentTopOffset = ecaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = ecaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - ecaVar.d) > bm.M(1.0f)) {
            return false;
        }
        return B(motionEvent);
    }
}
