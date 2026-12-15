// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class y2d extends View {
    public final /* synthetic */ e3d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2d(e3d e3dVar, Context context) {
        super(context);
        this.a = e3dVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
