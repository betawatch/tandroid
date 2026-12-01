// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class x8a extends lnc {
    public boolean x0;
    public final /* synthetic */ c9a y0;
    public final /* synthetic */ c9a z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8a(c9a c9aVar, Context context) {
        super(context);
        this.z0 = c9aVar;
        this.y0 = c9aVar;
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

    @Override // lnc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        c9a c9aVar = this.z0;
        currentTopOffset = c9aVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = c9aVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - c9aVar.d) > gl.M(1.0f)) {
            return false;
        }
        return A(motionEvent);
    }

    @Override // lnc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        c9a c9aVar = this.z0;
        currentTopOffset = c9aVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = c9aVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - c9aVar.d) > gl.M(1.0f)) {
            return false;
        }
        return B(motionEvent);
    }
}
