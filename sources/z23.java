// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.os.Build;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z23 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final ImageView c;
    public final ImageView d;
    public final ImageView e;
    public String f;
    public final TextPaint h;
    public float n;
    public final RectF r;
    public float s;
    public y23 w;

    public z23(Context context) {
        super(context);
        this.r = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        Paint paint = new Paint();
        this.a = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setAlpha(jq7.d4);
        final byte b = 1;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(style);
        paint2.setColor(-11420173);
        paint2.setAlpha(jq7.d4);
        paint2.setAntiAlias(true);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.msg_photo_flip);
        imageView.setBackgroundDrawable(eve.d0(1090519039, 1, -1));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: x23
            public final /* synthetic */ z23 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                z23 z23Var = this.b;
                switch (b3) {
                    case 0:
                        y23 y23Var = z23Var.w;
                        if (y23Var != null) {
                            z23Var.setMirrored(y23Var.a());
                            break;
                        }
                        break;
                    case 1:
                        y23 y23Var2 = z23Var.w;
                        if (y23Var2 != null) {
                            y23Var2.b();
                            break;
                        }
                        break;
                    default:
                        y23 y23Var3 = z23Var.w;
                        if (y23Var3 != null) {
                            z23Var.setRotated(y23Var3.d());
                            break;
                        }
                        break;
                }
            }
        });
        imageView.setOnLongClickListener(new lu(this, (byte) 3));
        imageView.setContentDescription(md6.M0(2131754835, null));
        addView(imageView, f2i.e(70, 64, 19));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(R.drawable.msg_photo_cropfix);
        imageView2.setBackgroundDrawable(eve.d0(1090519039, 1, -1));
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: x23
            public final /* synthetic */ z23 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                z23 z23Var = this.b;
                switch (b3) {
                    case 0:
                        y23 y23Var = z23Var.w;
                        if (y23Var != null) {
                            z23Var.setMirrored(y23Var.a());
                            break;
                        }
                        break;
                    case 1:
                        y23 y23Var2 = z23Var.w;
                        if (y23Var2 != null) {
                            y23Var2.b();
                            break;
                        }
                        break;
                    default:
                        y23 y23Var3 = z23Var.w;
                        if (y23Var3 != null) {
                            z23Var.setRotated(y23Var3.d());
                            break;
                        }
                        break;
                }
            }
        });
        imageView2.setVisibility(8);
        imageView2.setContentDescription(md6.M0(2131754918, null));
        addView(imageView2, f2i.e(70, 64, 19));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setImageResource(R.drawable.msg_photo_rotate);
        imageView3.setBackgroundDrawable(eve.d0(1090519039, 1, -1));
        imageView3.setScaleType(scaleType);
        final byte b3 = 2;
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: x23
            public final /* synthetic */ z23 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                z23 z23Var = this.b;
                switch (b32) {
                    case 0:
                        y23 y23Var = z23Var.w;
                        if (y23Var != null) {
                            z23Var.setMirrored(y23Var.a());
                            break;
                        }
                        break;
                    case 1:
                        y23 y23Var2 = z23Var.w;
                        if (y23Var2 != null) {
                            y23Var2.b();
                            break;
                        }
                        break;
                    default:
                        y23 y23Var3 = z23Var.w;
                        if (y23Var3 != null) {
                            z23Var.setRotated(y23Var3.d());
                            break;
                        }
                        break;
                }
            }
        });
        imageView3.setContentDescription(md6.M0(2131754778, null));
        addView(imageView3, f2i.e(70, 64, 21));
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        textPaint.setColor(-1);
        textPaint.setTextSize(pm.M(14.0f));
        setWillNotDraw(false);
        b(0.0f);
    }

    public final void a(Canvas canvas, int i, float f, int i2, int i3, boolean z, Paint paint) {
        int M;
        int i4;
        int M2 = (int) ((i2 / 2.0f) - pm.M(70.0f));
        int cos = (i2 / 2) + ((int) (Math.cos(Math.toRadians(90.0f - ((i * 5) + f))) * M2));
        float abs = Math.abs(r8) / M2;
        int min = Math.min(jq7.d4, Math.max(0, (int) ((1.0f - (abs * abs)) * 255.0f)));
        if (z) {
            paint = this.b;
        }
        Paint paint2 = paint;
        paint2.setAlpha(min);
        if (z) {
            M = pm.M(16.0f);
            i4 = 4;
        } else {
            M = pm.M(12.0f);
            i4 = 2;
        }
        int i5 = i4 / 2;
        canvas.drawRect(cos - i5, (i3 - M) / 2, cos + i5, (i3 + M) / 2, paint2);
    }

    public final void b(float f) {
        this.n = f;
        if (Math.abs(f) < 0.099d) {
            f = Math.abs(f);
        }
        this.f = String.format("%.1fº", Float.valueOf(f));
        invalidate();
    }

    @Override // android.view.View
    public float getRotation() {
        return this.n;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        float f = ((-this.n) * 2.0f) % 5.0f;
        int floor = (int) Math.floor(r0 / 5.0f);
        int i = 0;
        while (true) {
            Paint paint = this.b;
            if (i >= 16) {
                z23 z23Var = this;
                Canvas canvas2 = canvas;
                paint.setAlpha(jq7.d4);
                float M = (width - pm.M(2.5f)) / 2;
                RectF rectF = z23Var.r;
                rectF.left = M;
                rectF.top = qm8.E(22.0f, height, 2);
                rectF.right = (pm.M(2.5f) + width) / 2;
                rectF.bottom = (pm.M(22.0f) + height) / 2;
                canvas2.drawRoundRect(rectF, pm.M(2.0f), pm.M(2.0f), paint);
                String str = z23Var.f;
                TextPaint textPaint = z23Var.h;
                canvas2.drawText(z23Var.f, (width - textPaint.measureText(str)) / 2.0f, pm.M(14.0f), textPaint);
                return;
            }
            Paint paint2 = this.a;
            z23 z23Var2 = this;
            Canvas canvas3 = canvas;
            z23Var2.a(canvas3, i, f, width, height, i == floor || (i == 0 && floor == -1), (i < floor || (i == 0 && f < 0.0f)) ? paint : paint2);
            int i2 = i;
            if (i2 != 0) {
                int i3 = -i2;
                z23Var2.a(canvas3, i3, f, width, height, i3 == floor + 1, i3 > floor ? paint : paint2);
            }
            i = i2 + 1;
            this = z23Var2;
            canvas = canvas3;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), pm.M(400.0f)), TLObject.FLAG_30), i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        if (actionMasked == 0) {
            this.s = x;
            y23 y23Var = this.w;
            if (y23Var != null) {
                y23Var.e();
                return true;
            }
        } else {
            if (actionMasked == 1 || actionMasked == 3) {
                y23 y23Var2 = this.w;
                if (y23Var2 != null) {
                    y23Var2.c();
                }
                pm.k2(String.format("%.1f°", Float.valueOf(this.n)));
                return true;
            }
            if (actionMasked == 2) {
                float x2 = dja.x(this.n, (float) ((((this.s - x) / pm.p) / 3.141592653589793d) / 1.649999976158142d), 45.0f, -45.0f);
                if (Build.VERSION.SDK_INT >= 27) {
                    try {
                        if ((Math.abs(x2 - 45.0f) < 0.001f && Math.abs(this.n - 45.0f) >= 0.001f) || (Math.abs(x2 - (-45.0f)) < 0.001f && Math.abs(this.n - (-45.0f)) >= 0.001f)) {
                            performHapticFeedback(3, 1);
                        } else if (Math.floor(this.n / 2.5f) != Math.floor(x2 / 2.5f)) {
                            pm.c4(this);
                        }
                    } catch (Exception unused) {
                    }
                }
                if (Math.abs(x2 - this.n) > 0.001d) {
                    if (Math.abs(x2) < 0.05d) {
                        x2 = 0.0f;
                    }
                    b(x2);
                    y23 y23Var3 = this.w;
                    if (y23Var3 != null) {
                        y23Var3.f(this.n);
                    }
                    this.s = x;
                }
            }
        }
        return true;
    }

    public void setAspectLock(boolean z) {
        this.c.setColorFilter(z ? new PorterDuffColorFilter(-11420173, PorterDuff.Mode.MULTIPLY) : null);
    }

    public void setListener(y23 y23Var) {
        this.w = y23Var;
    }

    public void setMirrored(boolean z) {
        this.e.setColorFilter(z ? new PorterDuffColorFilter(eve.v0(null, eve.ig, false), PorterDuff.Mode.MULTIPLY) : null);
    }

    public void setRotated(boolean z) {
        this.d.setColorFilter(z ? new PorterDuffColorFilter(eve.v0(null, eve.ig, false), PorterDuff.Mode.MULTIPLY) : null);
    }

    public void setFreeform(boolean z) {
    }
}
