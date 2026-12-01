// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zjb extends tb9 {
    public boolean f3;
    public boolean g3;
    public final /* synthetic */ ckb h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zjb(ckb ckbVar, Context context) {
        super(context, null);
        this.h3 = ckbVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.f3 == canScrollHorizontally && this.g3 == canScrollHorizontally2) {
            return;
        }
        hdb hdbVar = this.h3.d;
        if (hdbVar != null) {
            hdbVar.invalidate();
        }
        this.f3 = canScrollHorizontally;
        this.g3 = canScrollHorizontally2;
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        tx2 previewDelegate;
        vx2 e = vx2.e();
        ckb ckbVar = this.h3;
        zjb zjbVar = ckbVar.e;
        previewDelegate = ckbVar.getPreviewDelegate();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, zjbVar, previewDelegate, this.o2);
    }
}
