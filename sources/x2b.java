// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class x2b extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x2b(p4b p4bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = p4bVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                if (p4bVar.W2.c(0)) {
                    break;
                }
                break;
            case 1:
                if (p4bVar.W2.c(1)) {
                    break;
                }
                break;
            case 2:
                if (p4bVar.W2.c(2)) {
                    break;
                }
                break;
            default:
                if (p4bVar.W2.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
