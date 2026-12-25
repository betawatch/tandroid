// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class wed extends View {
    public final /* synthetic */ dfd a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wed(dfd dfdVar, Context context) {
        super(context);
        this.a = dfdVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
