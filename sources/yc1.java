// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class yc1 extends Drawable {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final l79 h;
    public final ehb i;
    public final /* synthetic */ ehb j;

    public yc1(ehb ehbVar, ehb ehbVar2) {
        this.j = ehbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = ehbVar2;
        l79 l79Var = new l79(R.raw.chat_audio_record_delete_3, pl.M(28.0f), pl.M(28.0f), false, null);
        this.h = l79Var;
        l79Var.p0 = true;
        paint.setColor(-2406842);
        l79Var.a0 = true;
        l79Var.M(-2406842, "Cup Red");
        l79Var.M(-2406842, "Box");
        l79Var.j();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        l79 l79Var = this.h;
        if (z) {
            l79Var.setAlpha((int) (this.b * 255.0f * this.c));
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
        l79Var.setBounds(getBounds());
        if (this.g) {
            l79Var.draw(canvas);
        }
        if (!this.g || !l79Var.q()) {
            canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), pl.M(5.0f), paint);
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
