// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xb extends k61 {
    public final /* synthetic */ byte p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xb(Context context, boolean z, wue wueVar, byte b) {
        super(wueVar, context, z);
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

    @Override // k61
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
