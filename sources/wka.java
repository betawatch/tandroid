// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class wka extends z2d {
    public boolean A0;
    public final /* synthetic */ bla B0;
    public final /* synthetic */ bla C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wka(bla blaVar, Context context) {
        super(context);
        this.C0 = blaVar;
        this.B0 = blaVar;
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

    @Override // z2d, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        bla blaVar = this.C0;
        currentTopOffset = blaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = blaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - blaVar.d) > cm.M(1.0f)) {
            return false;
        }
        return A(motionEvent);
    }

    @Override // z2d, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        bla blaVar = this.C0;
        currentTopOffset = blaVar.getCurrentTopOffset();
        if (y < currentTopOffset) {
            return false;
        }
        currentTopOffset2 = blaVar.getCurrentTopOffset();
        if (Math.abs(currentTopOffset2 - blaVar.d) > cm.M(1.0f)) {
            return false;
        }
        return B(motionEvent);
    }
}
