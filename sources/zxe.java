// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class zxe extends View {
    public final /* synthetic */ gye a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zxe(gye gyeVar, Context context) {
        super(context);
        this.a = gyeVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
