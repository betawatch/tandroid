// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
