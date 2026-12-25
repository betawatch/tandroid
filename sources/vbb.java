// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class vbb extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ndb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vbb(ndb ndbVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ndbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                if (ndbVar.c3.c(0)) {
                    break;
                }
                break;
            case 1:
                if (ndbVar.c3.c(1)) {
                    break;
                }
                break;
            case 2:
                if (ndbVar.c3.c(2)) {
                    break;
                }
                break;
            default:
                if (ndbVar.c3.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
