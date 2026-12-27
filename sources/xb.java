// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xb extends y71 {
    public final /* synthetic */ byte p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xb(Context context, boolean z, bqd bqdVar, byte b) {
        super(bqdVar, context, z);
        this.p0 = b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.p0) {
            case 1:
                if (this.h0) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // y71
    public final boolean j() {
        switch (this.p0) {
            case 0:
            case 3:
                return false;
            default:
                return super.j();
        }
    }
}
