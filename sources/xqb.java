// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xqb extends c08 {
    public final /* synthetic */ yqb C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xqb(yqb yqbVar, Context context) {
        super(13, null, context);
        this.C0 = yqbVar;
    }

    @Override // c08, android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = yle.v0(null, yle.d5, false);
        yqb yqbVar = this.C0;
        Paint paint = yqbVar.e;
        if (v0 != yqbVar.a) {
            yqbVar.a = v0;
            setTextColor(v0);
        }
        super.onDraw(canvas);
        float M = nm.M(31.0f);
        paint.setColor(yle.v0(null, yle.b7, false));
        canvas.drawLine(nm.M(2.0f), M, getMeasuredWidth() - nm.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - nm.M(31.0f);
        canvas.drawLine(nm.M(2.0f), measuredHeight, getMeasuredWidth() - nm.M(2.0f), measuredHeight, paint);
    }
}
