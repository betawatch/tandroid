// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zcd extends gr3 {
    public final /* synthetic */ add P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zcd(add addVar, Context context) {
        super(context);
        this.P = addVar;
    }

    @Override // gr3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.P.y && super.onTouchEvent(motionEvent);
    }
}
