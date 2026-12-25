// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class y11 extends dga {
    public final /* synthetic */ byte q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y11(Context context, z8c z8cVar) {
        super(z8cVar, context, false);
        this.q0 = (byte) 3;
    }

    @Override // dga, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.q0) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                break;
            case 1:
                if (motionEvent.getAction() == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                break;
            case 2:
                if (motionEvent.getAction() == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                if (motionEvent.getAction() == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                break;
        }
        return d(motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y11(Context context, boolean z, z6c z6cVar, byte b) {
        super(z6cVar, context, z);
        this.q0 = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y11(Context context) {
        super(context);
        this.q0 = (byte) 1;
    }
}
