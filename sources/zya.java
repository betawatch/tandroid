// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zya extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zya(p0b p0bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = p0bVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        p0b p0bVar = this.b;
        switch (b) {
            case 0:
                if (p0bVar.S2.c(0)) {
                    break;
                }
                break;
            case 1:
                if (p0bVar.S2.c(1)) {
                    break;
                }
                break;
            case 2:
                if (p0bVar.S2.c(2)) {
                    break;
                }
                break;
            default:
                if (p0bVar.S2.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
