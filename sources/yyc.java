// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class yyc extends View {
    public final /* synthetic */ ezc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yyc(ezc ezcVar, Context context) {
        super(context);
        this.a = ezcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
