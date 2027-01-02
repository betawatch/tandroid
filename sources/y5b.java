// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y5b extends FrameLayout {
    private final Path a;
    public final RectF b;
    public final /* synthetic */ b6b c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5b(b6b b6bVar, Context context) {
        super(context);
        this.c = b6bVar;
        this.a = new Path();
        this.b = new RectF();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.a);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.rewind();
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
        this.a.addRoundRect(rectF, pm.M(10.0f), pm.M(10.0f), Path.Direction.CW);
        z5b z5bVar = this.c.f;
        if (z5bVar != null) {
            z5bVar.setMaxWidth(getMeasuredWidth() - pm.M(32.0f));
        }
    }
}
