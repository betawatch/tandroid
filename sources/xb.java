// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xb extends e61 {
    public final /* synthetic */ byte p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xb(Context context, boolean z, ave aveVar, byte b) {
        super(aveVar, context, z);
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

    @Override // e61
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
