// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class x4b extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o6b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x4b(o6b o6bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = o6bVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                if (o6bVar.Z2.c(0)) {
                    break;
                }
                break;
            case 1:
                if (o6bVar.Z2.c(1)) {
                    break;
                }
                break;
            case 2:
                if (o6bVar.Z2.c(2)) {
                    break;
                }
                break;
            default:
                if (o6bVar.Z2.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
