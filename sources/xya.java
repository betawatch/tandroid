// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xya extends View implements vsb {
    public final kza a;
    public final ImageReceiver b;
    private final Path c;
    public final Paint d;

    public xya(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        ztb ztbVar = aub.a;
        kza kzaVar = new kza(this, starGift, 60, 0.27f);
        this.a = kzaVar;
        kzaVar.L = (byte) 3;
        bc0 bc0Var = new bc0((ysb) null);
        bc0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(gl.M(30.0f));
        imageReceiver.U(tLObject, bc0Var, null);
        paint.setColor(ctb.w0(null, ctb.E6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(gl.M(2.0f));
        path.rewind();
        path.moveTo(0.0f, -gl.M(8.0f));
        path.lineTo(gl.M(6.166f), 0.0f);
        path.lineTo(0.0f, gl.M(8.0f));
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.I();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = (getWidth() / 2) - (gl.M(156.0f) / 2);
        int height = (getHeight() / 2) - gl.M(30.0f);
        int M = gl.M(60.0f) + width;
        int M2 = gl.M(60.0f) + height;
        kza kzaVar = this.a;
        kzaVar.setBounds(width, height, M, M2);
        kzaVar.draw(canvas);
        canvas.save();
        canvas.translate((getWidth() / 2.0f) - (gl.M(6.166f) / 2.0f), getHeight() / 2.0f);
        canvas.drawPath(this.c, this.d);
        canvas.restore();
        float M3 = gl.M(60.0f);
        float M4 = gl.M(60.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(gl.M(96.0f) + width, height, M3, M4);
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(100.0f), TLObject.FLAG_30));
    }

    @Override // vsb
    public final void updateColors() {
        Paint paint = this.d;
        try {
            int i = ctb.E6;
            paint.setColor(ctb.w0(null, i, false));
            paint.setColor(ctb.w0(null, i, false));
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }

    public xya(Context context, TL_stars.StarGift starGift) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        ztb ztbVar = aub.a;
        kza kzaVar = new kza(this, starGift, 60, 0.27f);
        this.a = kzaVar;
        kzaVar.L = (byte) 3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(gl.M(30.0f));
        imageReceiver.g0(dea.a(60, "fragment"));
        paint.setColor(ctb.w0(null, ctb.E6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(gl.M(2.33f));
        path.rewind();
        path.moveTo(0.0f, -gl.M(8.0f));
        path.lineTo(gl.M(6.166f), 0.0f);
        path.lineTo(0.0f, gl.M(8.0f));
    }
}
