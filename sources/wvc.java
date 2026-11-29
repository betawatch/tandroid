// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class wvc extends View {
    public final /* synthetic */ cwc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wvc(cwc cwcVar, Context context) {
        super(context);
        this.a = cwcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
