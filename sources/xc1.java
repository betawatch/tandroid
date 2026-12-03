// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class xc1 extends Drawable {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final k79 h;
    public final dhb i;
    public final /* synthetic */ dhb j;

    public xc1(dhb dhbVar, dhb dhbVar2) {
        this.j = dhbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = dhbVar2;
        k79 k79Var = new k79(R.raw.chat_audio_record_delete_3, ol.M(28.0f), ol.M(28.0f), false, null);
        this.h = k79Var;
        k79Var.p0 = true;
        paint.setColor(-2406842);
        k79Var.a0 = true;
        k79Var.M(-2406842, "Cup Red");
        k79Var.M(-2406842, "Box");
        k79Var.j();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        k79 k79Var = this.h;
        if (z) {
            k79Var.setAlpha((int) (this.b * 255.0f * this.c));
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
        k79Var.setBounds(getBounds());
        if (this.g) {
            k79Var.draw(canvas);
        }
        if (!this.g || !k79Var.q()) {
            canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), ol.M(5.0f), paint);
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
