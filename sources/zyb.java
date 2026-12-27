// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zyb extends oo9 {
    public boolean i3;
    public boolean j3;
    public final /* synthetic */ czb k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zyb(czb czbVar, Context context) {
        super(context, null);
        this.k3 = czbVar;
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        f13 previewDelegate;
        h13 e = h13.e();
        czb czbVar = this.k3;
        zyb zybVar = czbVar.e;
        previewDelegate = czbVar.getPreviewDelegate();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, zybVar, previewDelegate, this.r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.i3 == canScrollHorizontally && this.j3 == canScrollHorizontally2) {
            return;
        }
        asb asbVar = this.k3.d;
        if (asbVar != null) {
            asbVar.invalidate();
        }
        this.i3 = canScrollHorizontally;
        this.j3 = canScrollHorizontally2;
    }
}
