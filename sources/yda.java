// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class yda extends ajf {
    public boolean A0;
    public final /* synthetic */ dea B0;
    public final /* synthetic */ dea C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yda(dea deaVar, Context context) {
        super(context);
        this.C0 = deaVar;
        this.B0 = deaVar;
    }

    public final boolean A(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.A0 = true;
        }
        if (this.A0 && this.B0.y <= 0) {
            try {
                return super.onInterceptTouchEvent(motionEvent);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final boolean B(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.A0 = true;
        }
        if (!this.A0 || this.B0.y > 0) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float y = motionEvent.getY();
        currentTopOffset = this.C0.getCurrentTopOffset();
        if (y >= currentTopOffset || motionEvent.getAction() != 0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // ajf, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        dea deaVar = this.C0;
        currentTopOffset = deaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = deaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - deaVar.d) > nm.M(1.0f)) {
            return false;
        }
        return A(motionEvent);
    }

    @Override // ajf, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        dea deaVar = this.C0;
        currentTopOffset = deaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = deaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - deaVar.d) > nm.M(1.0f)) {
            return false;
        }
        return B(motionEvent);
    }
}
