// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zqc extends uo9 {
    public final /* synthetic */ grc i3;
    public final /* synthetic */ jrc j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zqc(jrc jrcVar, Context context, grc grcVar) {
        super(context, null);
        this.j3 = jrcVar;
        this.i3 = grcVar;
    }

    @Override // uo9
    public final boolean L0(float f) {
        return f >= ((float) (cn.M(58.0f) + this.j3.I));
    }

    @Override // uo9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.j3.J = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent) || this.i3.d(this, motionEvent);
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.j3.P != null) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.j3.L) {
            return;
        }
        super.requestLayout();
    }
}
