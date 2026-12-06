// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class w0b extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m2b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w0b(m2b m2bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = m2bVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                if (m2bVar.S2.c(0)) {
                    break;
                }
                break;
            case 1:
                if (m2bVar.S2.c(1)) {
                    break;
                }
                break;
            case 2:
                if (m2bVar.S2.c(2)) {
                    break;
                }
                break;
            default:
                if (m2bVar.S2.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
