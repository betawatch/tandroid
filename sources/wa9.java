// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.util.DisplayMetrics;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class wa9 extends FrameLayout {
    public final Paint a;
    private final Path b;
    public final va9 c;
    public float d;
    public float e;
    public float f;
    public boolean h;
    public z18 n;

    public wa9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Path();
        paint.setColor(-16777216);
        if (Build.VERSION.SDK_INT < 31 || pwa.o() < 1) {
            this.c = new ta9(this);
        } else {
            this.c = new ua9(this, pwa.o() == 2 ? 1.0f : 1.5f);
        }
        setIntensity(15.0f);
        setBlurIntensity(0.0f);
        setWillNotDraw(false);
    }

    public final /* synthetic */ void b(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, an.M(32.0f));
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (!this.h) {
            super.draw(canvas);
        } else {
            this.c.b(new yb8(this, (byte) 23), canvas);
        }
    }

    public float getAvatarEndScale() {
        float min;
        int M;
        z18 z18Var = this.n;
        if (z18Var == null) {
            return 0.8f;
        }
        boolean z = z18Var.c;
        RectF rectF = z18Var.e;
        if (z) {
            min = rectF.width() - an.M(2.0f);
            M = an.M(100.0f);
        } else {
            min = Math.min(rectF.width(), this.n.e.height());
            M = an.M(100.0f);
        }
        return Math.min(0.8f, min / M);
    }

    public float getHiddenAvatarSizeDp() {
        z18 z18Var = this.n;
        if (z18Var == null || !z18Var.c) {
            return 24.0f;
        }
        return (z18Var.e.width() * 0.5f) / an.p;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        z18 z18Var;
        float f;
        byte b;
        super.onSizeChanged(i, i2, i3, i4);
        Context context = getContext();
        if (Build.VERSION.SDK_INT >= 28) {
            z18Var = new z18();
            int identifier = context.getResources().getIdentifier("config_mainBuiltInDisplayCutout", "string", "android");
            if (identifier != 0) {
                String string = context.getString(identifier);
                if (!string.isEmpty()) {
                    String trim = string.trim();
                    DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                    int i5 = displayMetrics.widthPixels;
                    float f2 = displayMetrics.density;
                    if (trim.endsWith("@right")) {
                        f = i5;
                        trim = trim.substring(0, trim.length() - 6).trim();
                        b = 5;
                    } else if (trim.endsWith("@left")) {
                        trim = trim.substring(0, trim.length() - 5).trim();
                        f = 0.0f;
                        b = 3;
                    } else {
                        f = i5 / 2.0f;
                        b = 17;
                    }
                    boolean endsWith = trim.endsWith("@dp");
                    if (endsWith) {
                        trim = rw2.n(3, 0, trim);
                    }
                    if (trim.contains("@bottom")) {
                        trim = trim.split("@bottom", 2)[0].trim();
                    }
                    try {
                        hh8[] c = y1h.c(trim);
                        Path path = new Path();
                        y1h.f(c, path);
                        Matrix matrix = new Matrix();
                        if (endsWith) {
                            matrix.postScale(f2, f2);
                        }
                        matrix.postTranslate(f, 0.0f);
                        path.transform(matrix);
                        z18Var.d = path;
                        RectF rectF = new RectF();
                        path.computeBounds(rectF, true);
                        z18Var.e = rectF;
                        DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
                        if (b != 17 && Math.abs(rectF.centerX() - (displayMetrics2.widthPixels / 2.0f)) <= an.M(2.0f)) {
                            b = 17;
                        }
                        byte b2 = (b != 17 || rectF.left >= ((float) displayMetrics2.widthPixels) / 4.0f) ? b : (byte) 3;
                        z18Var.a = (b2 != 17 || rectF.right <= (((float) displayMetrics2.widthPixels) / 4.0f) * 3.0f) ? b2 : (byte) 5;
                        z18Var.b = trim.contains("C") || trim.contains("S") || trim.contains("Q");
                        z18Var.c = rectF.width() <= ((float) an.M(32.0f)) || rectF.width() <= rectF.height();
                    } catch (Throwable th) {
                        lk4.e("Failed to parse notch info", th);
                    }
                    this.n = z18Var;
                    if ((z18Var != null && z18Var.a != 17) || getWidth() > getHeight()) {
                        this.n = null;
                    }
                    this.c.d(i, i2);
                }
            }
        }
        z18Var = null;
        this.n = z18Var;
        if (z18Var != null) {
            this.n = null;
            this.c.d(i, i2);
        }
        this.n = null;
        this.c.d(i, i2);
    }

    public void setBlurIntensity(float f) {
        this.f = f;
        this.c.c(f);
        invalidate();
    }

    public void setGooeyEnabled(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        invalidate();
    }

    public void setHideProgress(float f) {
        setPullProgress(f);
        setBlurIntensity(Math.min((lzg.a(f, 0.2f, 0.7f) - 0.2f) / 0.5f, 0.75f));
        setGooeyEnabled(f > 0.0f && f < 1.0f);
        setVisibility(f >= 1.0f ? 8 : 0);
    }

    public void setIntensity(float f) {
        this.d = f;
        this.c.a(f);
        invalidate();
    }

    public void setPullProgress(float f) {
        this.e = f;
        invalidate();
    }
}
