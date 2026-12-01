// default package

import android.content.ContentUris;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import java.io.File;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class xm7 extends View implements vsb {
    public float E;
    public final lm F;
    public final lm G;
    public final ysb a;
    public final ImageReceiver b;
    public final Paint c;
    public final Paint d;
    public final gn e;
    public boolean f;
    public boolean h;
    public View.OnClickListener n;
    public final h51 r;
    public int s;
    public String w;
    public float x;
    public float y;

    public xm7(Context context, ysb ysbVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        gn gnVar = new gn(false, false, false);
        this.e = gnVar;
        this.r = new h51(this);
        this.s = -1;
        q53 q53Var = q53.h;
        this.F = new lm(this, 0L, 320L, q53Var);
        this.G = new lm(this, 0L, 320L, q53Var);
        gnVar.setCallback(this);
        gnVar.u(-1);
        gnVar.b = 17;
        gnVar.w(gl.M(16.0f));
        gnVar.x(gl.o1("fonts/num.otf"));
        gnVar.N = gl.q.x;
        gnVar.n(0.65f, 480L, q53Var);
        gnVar.B = 0.35f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        this.a = ysbVar;
        paint2.setColor(ctb.v0(ctb.Fi, ysbVar));
        imageReceiver.q0(gl.M(6.0f));
        f4f.a(this);
    }

    public final void a(int i, int i2, final cdb cdbVar) {
        String str;
        if (this.s != i) {
            this.w = null;
            this.b.f();
            this.s = i;
        }
        final byte b = 1;
        final byte b2 = 0;
        this.e.t(Integer.toString(i2 + 1), false, true);
        File file = cdbVar.O0;
        if (file != null) {
            if (TextUtils.equals(this.w, file.getPath())) {
                return;
            }
            this.w = cdbVar.O0.getPath();
            Utilities.g.c(new Runnable(this) { // from class: um7
                public final /* synthetic */ xm7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    cdb cdbVar2 = cdbVar;
                    final xm7 xm7Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(cdbVar2.O0.getPath(), options);
                            cdb.B(options, gl.M(94.0f));
                            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options.inDither = true;
                            options.inJustDecodeBounds = false;
                            final Bitmap decodeFile = BitmapFactory.decodeFile(cdbVar2.O0.getPath(), options);
                            gl.d3(new Runnable() { // from class: vm7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    Bitmap bitmap = decodeFile;
                                    xm7 xm7Var2 = xm7Var;
                                    switch (b6) {
                                        case 0:
                                            xm7Var2.b.f0(bitmap);
                                            break;
                                        default:
                                            xm7Var2.b.f0(bitmap);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            options2.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(cdbVar2.L.getPath(), options2);
                            cdb.B(options2, gl.M(94.0f));
                            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options2.inDither = true;
                            options2.inJustDecodeBounds = false;
                            final Bitmap decodeFile2 = BitmapFactory.decodeFile(cdbVar2.L.getPath(), options2);
                            gl.d3(new Runnable() { // from class: vm7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    Bitmap bitmap = decodeFile2;
                                    xm7 xm7Var2 = xm7Var;
                                    switch (b6) {
                                        case 0:
                                            xm7Var2.b.f0(bitmap);
                                            break;
                                        default:
                                            xm7Var2.b.f0(bitmap);
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
            return;
        }
        if (!cdbVar.K) {
            File file2 = cdbVar.L;
            if (file2 == null || TextUtils.equals(this.w, file2.getPath())) {
                return;
            }
            this.w = cdbVar.L.getPath();
            Utilities.g.c(new Runnable(this) { // from class: um7
                public final /* synthetic */ xm7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    cdb cdbVar2 = cdbVar;
                    final xm7 xm7Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(cdbVar2.O0.getPath(), options);
                            cdb.B(options, gl.M(94.0f));
                            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options.inDither = true;
                            options.inJustDecodeBounds = false;
                            final Bitmap decodeFile = BitmapFactory.decodeFile(cdbVar2.O0.getPath(), options);
                            gl.d3(new Runnable() { // from class: vm7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    Bitmap bitmap = decodeFile;
                                    xm7 xm7Var2 = xm7Var;
                                    switch (b6) {
                                        case 0:
                                            xm7Var2.b.f0(bitmap);
                                            break;
                                        default:
                                            xm7Var2.b.f0(bitmap);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            options2.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(cdbVar2.L.getPath(), options2);
                            cdb.B(options2, gl.M(94.0f));
                            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options2.inDither = true;
                            options2.inJustDecodeBounds = false;
                            final Bitmap decodeFile2 = BitmapFactory.decodeFile(cdbVar2.L.getPath(), options2);
                            gl.d3(new Runnable() { // from class: vm7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    Bitmap bitmap = decodeFile2;
                                    xm7 xm7Var2 = xm7Var;
                                    switch (b6) {
                                        case 0:
                                            xm7Var2.b.f0(bitmap);
                                            break;
                                        default:
                                            xm7Var2.b.f0(bitmap);
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
            return;
        }
        Bitmap bitmap = cdbVar.M0;
        if (bitmap == null) {
            bitmap = null;
        }
        if (bitmap == null && (str = cdbVar.N) != null && str.startsWith("vthumb://")) {
            if (TextUtils.equals(this.w, cdbVar.N)) {
                return;
            }
            String str2 = cdbVar.N;
            this.w = str2;
            long parseLong = Long.parseLong(str2.substring(9));
            if (bitmap == null && Build.VERSION.SDK_INT >= 29) {
                try {
                    bitmap = getContext().getContentResolver().loadThumbnail(cdbVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, parseLong) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, parseLong), new Size(gl.M(94.0f), gl.M(112.0f)), null);
                } catch (Exception unused) {
                }
            }
        }
        this.b.f0(bitmap);
    }

    public final void b(boolean z, boolean z2) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        if (!z2) {
            this.F.a(z);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float M = gl.M(2.0f);
        float M2 = gl.M(4.0f);
        float M3 = gl.M(94.0f);
        float M4 = gl.M(112.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(M, M2, M3, M4);
        imageReceiver.h(canvas, null);
        float M5 = gl.M(1.5f);
        Paint paint = this.c;
        paint.setStrokeWidth(M5);
        float d = this.F.d(this.f);
        if (d > 0.0f) {
            RectF rectF = gl.P;
            rectF.set(gl.M(2.0f), gl.M(4.0f), gl.M(96.0f), gl.M(116.0f));
            paint.setAlpha((int) (d * 255.0f));
            canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), paint);
        }
        this.x = (getWidth() - gl.M(17.163f)) - gl.M(3.0f);
        this.y = gl.M(3.0f) + gl.M(17.833f);
        this.E = gl.M(12.833f);
        float d2 = this.G.d(this.h);
        float a = this.r.a(0.075f);
        canvas.save();
        canvas.scale(a, a, this.x, this.y);
        if (d2 > 0.0f) {
            Paint paint2 = this.d;
            paint2.setAlpha((int) (d2 * 255.0f));
            canvas.drawCircle(this.x, this.y, this.E, paint2);
        }
        paint.setAlpha(nr7.d4);
        canvas.drawCircle(this.x, this.y, this.E - gl.M(1.0f), paint);
        if (d2 > 0.0f) {
            float f = this.x;
            float f2 = this.E;
            float f3 = this.y;
            gn gnVar = this.e;
            gnVar.o(f - f2, f3, f + f2, f3);
            gnVar.C = (int) (d2 * 255.0f);
            gnVar.draw(canvas);
        }
        canvas.restore();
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
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(98.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(120.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        boolean z = motionEvent.getX() >= this.x - ((float) gl.M(14.0f)) && motionEvent.getX() <= this.x + ((float) gl.M(14.0f)) && motionEvent.getY() >= this.y - ((float) gl.M(14.0f)) && motionEvent.getY() <= this.y + ((float) gl.M(14.0f));
        int action = motionEvent.getAction();
        h51 h51Var = this.r;
        if (action == 0) {
            h51Var.c(z);
        } else if (motionEvent.getAction() == 1) {
            if (h51Var.i && z && (onClickListener = this.n) != null) {
                onClickListener.onClick(this);
            }
            h51Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            h51Var.c(false);
        }
        return h51Var.i || super.onTouchEvent(motionEvent);
    }

    public void setOnCheckboxClick(View.OnClickListener onClickListener) {
        this.n = onClickListener;
    }

    public void setPosition(int i) {
        this.e.t(i < 0 ? "" : Integer.toString(i + 1), true, true);
    }

    @Override // vsb
    public final void updateColors() {
        try {
            this.d.setColor(ctb.v0(ctb.Fi, this.a));
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.e || super.verifyDrawable(drawable);
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
