// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class x98 extends de0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final /* synthetic */ ba8 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x98(ba8 ba8Var, Context context) {
        super(context);
        this.L = ba8Var;
        this.H = new Paint(1);
    }

    @Override // de0, android.view.View
    public final void onDraw(Canvas canvas) {
        rp6 rp6Var;
        Drawable drawable;
        vl vlVar = this.e;
        ImageReceiver imageReceiver = vlVar != null ? vlVar.k : this.a;
        if (imageReceiver != null) {
            if (this.c == -1 || this.d == -1) {
                imageReceiver.i0(0.0f, 0.0f, getWidth(), getHeight());
                this.b.i0(0.0f, 0.0f, getWidth(), getHeight());
            } else {
                float width = (getWidth() - this.c) / 2;
                int height = getHeight();
                imageReceiver.i0(width, (height - r5) / 2, this.c, this.d);
                ImageReceiver imageReceiver2 = this.b;
                float width2 = (getWidth() - this.c) / 2;
                int height2 = getHeight();
                imageReceiver2.i0(width2, (height2 - r6) / 2, this.c, this.d);
            }
            imageReceiver.h(canvas, null);
            ba8 ba8Var = this.L;
            if (ba8Var.P) {
                this.b.h(canvas, null);
                if (ba8Var.O == null) {
                    if (ba8Var.N == null) {
                        zra zraVar = new zra();
                        ba8Var.N = zraVar;
                        zraVar.i(en2.o(-1, 82));
                    }
                    ba8Var.N.setBounds(0, 0, getWidth(), getHeight());
                    ba8Var.N.draw(canvas);
                }
                invalidate();
            }
            float f = ba8Var.W;
            Bitmap bitmap = ba8Var.U;
            if (f != 1.0f) {
                if (bitmap != null) {
                    int interpolation = (int) (t43.f.getInterpolation(1.0f - f) * 255.0f);
                    Paint paint = this.H;
                    paint.setAlpha(interpolation);
                    canvas.drawBitmap(ba8Var.U, 0.0f, 0.0f, paint);
                    long min = Math.min(16L, System.currentTimeMillis() - this.I);
                    Float f2 = ba8Var.V;
                    ba8Var.W = uv6.z(min, f2 == null ? 250.0f : f2.floatValue(), ba8Var.W, 1.0f);
                    this.I = System.currentTimeMillis();
                    invalidate();
                    if (ba8Var.O != null) {
                        ba8Var.b.invalidate();
                    }
                }
            } else if (bitmap != null) {
                bitmap.recycle();
                ba8Var.U = null;
                ba8Var.V = null;
                invalidate();
            }
            if (ba8Var.s) {
                z98 z98Var = ba8Var.a0;
                if ((z98Var == null || !((a62) ((td1) z98Var).b).s) && (rp6Var = ba8Var.I) != null && rp6Var.i() && ba8Var.I.d()) {
                    if (ba8Var.I.j()) {
                        drawable = this.K;
                        if (drawable == null) {
                            drawable = getContext().getResources().getDrawable(R.drawable.media_live_off).mutate();
                            this.K = drawable;
                        }
                    } else {
                        drawable = this.J;
                        if (drawable == null) {
                            drawable = getContext().getResources().getDrawable(R.drawable.media_live_on).mutate();
                            this.J = drawable;
                        }
                    }
                    drawable.setBounds((int) (imageReceiver.L0 + gl.M(8.0f)), (int) (imageReceiver.M0 + gl.M(8.0f)), (int) (imageReceiver.L0 + gl.M(30.0f)), (int) (imageReceiver.M0 + gl.M(26.0f)));
                    drawable.draw(canvas);
                }
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ba8 ba8Var = this.L;
        rp6 rp6Var = ba8Var.I;
        ba8Var.h(rp6Var != null && rp6Var.M);
    }
}
