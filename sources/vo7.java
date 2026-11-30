// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vo7 extends View implements hw5 {
    public final Paint a;
    public int b;
    public int c;
    public final /* synthetic */ ep7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vo7(ep7 ep7Var, Context context) {
        super(context);
        this.d = ep7Var;
        this.a = new Paint();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int themedColor = this.d.getThemedColor(xrb.d6);
        Paint paint = this.a;
        if (paint.getShader() == null || this.b != themedColor || this.c != getHeight()) {
            this.b = themedColor;
            this.c = getHeight();
            int alpha = Color.alpha(themedColor);
            paint.setShader(new LinearGradient(0.0f, b00.d(60.0f, getHeight(), 0), 0.0f, getHeight(), new int[]{fn2.o(themedColor, (alpha * lq7.H3) / lq7.H4), fn2.o(themedColor, (alpha * lq7.F2) / lq7.H4), fn2.o(themedColor, (alpha * 96) / lq7.H4), fn2.o(themedColor, 0)}, (float[]) null, Shader.TileMode.CLAMP));
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
