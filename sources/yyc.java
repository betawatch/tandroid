// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
