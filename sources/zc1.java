// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class zc1 extends Drawable {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final a79 h;
    public final eeb i;
    public final /* synthetic */ eeb j;

    public zc1(eeb eebVar, eeb eebVar2) {
        this.j = eebVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = eebVar2;
        a79 a79Var = new a79(R.raw.chat_audio_record_delete_3, pm.M(28.0f), pm.M(28.0f), false, null);
        this.h = a79Var;
        a79Var.q0 = true;
        paint.setColor(-2406842);
        a79Var.d0 = true;
        a79Var.M(-2406842, "Cup Red");
        a79Var.M(-2406842, "Box");
        a79Var.j();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        a79 a79Var = this.h;
        if (z) {
            a79Var.setAlpha((int) (this.b * 255.0f * this.c));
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
        a79Var.setBounds(getBounds());
        if (this.g) {
            a79Var.draw(canvas);
        }
        if (!this.g || !a79Var.q()) {
            canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), pm.M(5.0f), paint);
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
