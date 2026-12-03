// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class xyc extends View {
    public final /* synthetic */ dzc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xyc(dzc dzcVar, Context context) {
        super(context);
        this.a = dzcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
