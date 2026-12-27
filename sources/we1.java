// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class we1 extends Drawable {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final qj9 h;
    public final cvb i;
    public final /* synthetic */ cvb j;

    public we1(cvb cvbVar, cvb cvbVar2) {
        this.j = cvbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = cvbVar2;
        qj9 qj9Var = new qj9(R.raw.chat_audio_record_delete_3, an.M(28.0f), an.M(28.0f), false, null);
        this.h = qj9Var;
        qj9Var.q0 = true;
        paint.setColor(-2406842);
        qj9Var.d0 = true;
        qj9Var.M(-2406842, "Cup Red");
        qj9Var.M(-2406842, "Box");
        qj9Var.j();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        qj9 qj9Var = this.h;
        if (z) {
            qj9Var.setAlpha((int) (this.b * 255.0f * this.c));
        }
        int i = (int) (this.b * 255.0f * this.c);
        Paint paint = this.a;
        paint.setAlpha(i);
        long currentTimeMillis = System.currentTimeMillis() - this.d;
        if (this.e || this.g) {
            float f = (currentTimeMillis / 600.0f) + this.b;
            this.b = f;
            if (f >= 1.0f) {
                this.b = 1.0f;
                this.e = false;
            }
        } else {
            float f2 = this.b - (currentTimeMillis / 600.0f);
            this.b = f2;
            if (f2 <= 0.0f) {
                this.b = 0.0f;
                this.e = true;
            }
        }
        this.d = System.currentTimeMillis();
        qj9Var.setBounds(getBounds());
        if (this.g) {
            qj9Var.draw(canvas);
        }
        if (!this.g || !qj9Var.q()) {
            canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), an.M(5.0f), paint);
        }
        this.j.invalidate();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.c = i / 255.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
