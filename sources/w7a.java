// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class w7a extends erf {
    public boolean A0;
    public final /* synthetic */ b8a B0;
    public final /* synthetic */ b8a C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7a(b8a b8aVar, Context context) {
        super(context);
        this.C0 = b8aVar;
        this.B0 = b8aVar;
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

    @Override // erf, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        b8a b8aVar = this.C0;
        currentTopOffset = b8aVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = b8aVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - b8aVar.d) > pm.M(1.0f)) {
            return false;
        }
        return A(motionEvent);
    }

    @Override // erf, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        b8a b8aVar = this.C0;
        currentTopOffset = b8aVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = b8aVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - b8aVar.d) > pm.M(1.0f)) {
            return false;
        }
        return B(motionEvent);
    }
}
