// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class xp7 extends View implements fx5 {
    public final Paint a;
    public int b;
    public int c;
    public final /* synthetic */ hq7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp7(hq7 hq7Var, Context context) {
        super(context);
        this.d = hq7Var;
        this.a = new Paint();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int themedColor = this.d.getThemedColor(etb.d6);
        Paint paint = this.a;
        if (paint.getShader() == null || this.b != themedColor || this.c != getHeight()) {
            this.b = themedColor;
            this.c = getHeight();
            int alpha = Color.alpha(themedColor);
            paint.setShader(new LinearGradient(0.0f, m00.d(60.0f, getHeight(), 0), 0.0f, getHeight(), new int[]{yn2.o(themedColor, (alpha * or7.H3) / or7.H4), yn2.o(themedColor, (alpha * or7.F2) / or7.H4), yn2.o(themedColor, (alpha * 96) / or7.H4), yn2.o(themedColor, 0)}, (float[]) null, Shader.TileMode.CLAMP));
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
