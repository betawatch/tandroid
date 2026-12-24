// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class x5d extends so3 {
    public final /* synthetic */ y5d M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5d(y5d y5dVar, Context context) {
        super(context);
        this.M = y5dVar;
    }

    @Override // so3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.M.y && super.onTouchEvent(motionEvent);
    }
}
