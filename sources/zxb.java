// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zxb extends un9 {
    public boolean i3;
    public boolean j3;
    public final /* synthetic */ cyb k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zxb(cyb cybVar, Context context) {
        super(context, null);
        this.k3 = cybVar;
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        l13 previewDelegate;
        n13 e = n13.e();
        cyb cybVar = this.k3;
        zxb zxbVar = cybVar.e;
        previewDelegate = cybVar.getPreviewDelegate();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, zxbVar, previewDelegate, this.r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.i3 == canScrollHorizontally && this.j3 == canScrollHorizontally2) {
            return;
        }
        irb irbVar = this.k3.d;
        if (irbVar != null) {
            irbVar.invalidate();
        }
        this.i3 = canScrollHorizontally;
        this.j3 = canScrollHorizontally2;
    }
}
