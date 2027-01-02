// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zze extends Drawable {
    public final TextPaint a;
    public final Paint b;
    public StaticLayout c;
    public float d;
    public int e;
    public int f;
    public Drawable g;
    public int h;
    public final Context i;
    public final ave j;
    public boolean k;
    public boolean l;
    public boolean m;
    public ColorFilter n;

    public zze(Context context, ave aveVar) {
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        this.b = new Paint(1);
        Paint paint = new Paint(1);
        this.d = 0.0f;
        this.e = 0;
        this.f = -1;
        this.i = context;
        this.j = aveVar;
        textPaint.setTypeface(pm.r1("fonts/rcondensedbold.ttf"));
        paint.setStrokeWidth(pm.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
    }

    public static zze a(int i) {
        zze zzeVar = new zze(a.b, null);
        zzeVar.b(i);
        zzeVar.l = true;
        return zzeVar;
    }

    public final void b(int i) {
        String valueOf;
        if (this.f != i) {
            this.f = i;
            boolean z = this.m;
            Context context = this.i;
            if (z) {
                this.g = context.getDrawable(R.drawable.msg_autodelete_badge2).mutate();
            } else {
                Drawable mutate = context.getDrawable(i == 0 ? R.drawable.msg_mini_autodelete : R.drawable.msg_mini_autodelete_empty).mutate();
                this.g = mutate;
                mutate.setColorFilter(this.n);
            }
            invalidateSelf();
            int i2 = this.f;
            if (i2 >= 1 && i2 < 60) {
                valueOf = String.valueOf(i);
                if (valueOf.length() < 2) {
                    valueOf = valueOf.concat(md6.M0(2131745217, null));
                }
            } else if (i2 >= 60 && i2 < 3600) {
                valueOf = String.valueOf(i / 60);
                if (valueOf.length() < 2) {
                    valueOf = valueOf.concat(md6.M0(2131745219, null));
                }
            } else if (i2 >= 3600 && i2 < 86400) {
                valueOf = String.valueOf((i / 60) / 60);
                if (valueOf.length() < 2) {
                    valueOf = valueOf.concat(md6.M0(2131745220, null));
                }
            } else if (i2 >= 86400 && i2 < 604800) {
                valueOf = String.valueOf(((i / 60) / 60) / 24);
                if (valueOf.length() < 2) {
                    valueOf = valueOf.concat(md6.M0(2131745221, null));
                }
            } else if (i2 < 2678400) {
                valueOf = String.valueOf((((i / 60) / 60) / 24) / 7);
                if (valueOf.length() < 2) {
                    valueOf = valueOf.concat(md6.M0(2131745216, null));
                } else if (valueOf.length() > 2) {
                    valueOf = "c";
                }
            } else if (i2 < 31449600) {
                valueOf = String.valueOf((((i / 60) / 60) / 24) / 30);
                if (valueOf.length() < 2) {
                    valueOf = valueOf.concat(md6.M0(2131745218, null));
                }
            } else {
                valueOf = String.valueOf((((i / 60) / 60) / 24) / 364);
                if (valueOf.length() < 2) {
                    valueOf = valueOf.concat(md6.M0(2131745215, null));
                }
            }
            String str = valueOf;
            float M = pm.M(11.0f);
            TextPaint textPaint = this.a;
            textPaint.setTextSize(M);
            float measureText = textPaint.measureText(str);
            this.d = measureText;
            if (measureText > pm.M(13.0f)) {
                textPaint.setTextSize(pm.M(9.0f));
                this.d = textPaint.measureText(str);
            }
            if (this.d > pm.M(13.0f)) {
                textPaint.setTextSize(pm.M(6.0f));
                this.d = textPaint.measureText(str);
            }
            try {
                StaticLayout staticLayout = new StaticLayout(str, textPaint, (int) Math.ceil(this.d), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.c = staticLayout;
                this.e = staticLayout.getHeight();
            } catch (Exception e) {
                this.c = null;
                xc4.g(e, true);
            }
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int M = pm.M(23.0f);
        int M2 = pm.M(23.0f);
        boolean z = this.m;
        Paint paint = this.b;
        TextPaint textPaint = this.a;
        ave aveVar = this.j;
        if (z) {
            textPaint.setColor(-1);
        } else if (this.l) {
            textPaint.setColor(eve.u0(eve.z8, aveVar));
        } else {
            if (!this.k) {
                paint.setColor(eve.u0(eve.m8, aveVar));
            }
            textPaint.setColor(eve.u0(eve.u8, aveVar));
        }
        if (this.g != null) {
            if (!this.l && !this.m) {
                canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), getBounds().width() / 2.0f, paint);
                int u0 = eve.u0(eve.u8, aveVar);
                if (this.h != u0) {
                    this.h = u0;
                    this.g.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
                }
            }
            if (this.m) {
                this.g.setBounds(getBounds().left, getBounds().top, this.g.getIntrinsicWidth() + getBounds().left, this.g.getIntrinsicHeight() + getBounds().top);
                this.g.draw(canvas);
            } else {
                Rect rect = pm.Q;
                rect.set(getBounds().centerX() - pm.M(10.5f), getBounds().centerY() - pm.M(10.5f), this.g.getIntrinsicWidth() + (getBounds().centerX() - pm.M(10.5f)), this.g.getIntrinsicHeight() + (getBounds().centerY() - pm.M(10.5f)));
                this.g.setBounds(rect);
                this.g.draw(canvas);
            }
        }
        if (this.f == 0 || this.c == null) {
            return;
        }
        int i = pm.p != 3.0f ? 0 : -1;
        canvas.save();
        if (this.m) {
            canvas.translate((float) (((getBounds().width() / 2) - Math.ceil(this.d / 2.0f)) + i), (getBounds().height() - this.e) / 2.0f);
            this.c.draw(canvas);
        } else {
            canvas.translate(((int) ((M / 2) - Math.ceil(this.d / 2.0f))) + i, (M2 - this.e) / 2.0f);
            this.c.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return pm.M(23.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return pm.M(23.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.n = colorFilter;
        if (this.l) {
            this.g.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }
}
