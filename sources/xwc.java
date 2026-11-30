// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class xwc extends View {
    public final /* synthetic */ dxc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xwc(dxc dxcVar, Context context) {
        super(context);
        this.a = dxcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
