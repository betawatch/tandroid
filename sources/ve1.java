// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ve1 extends Drawable {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final qi9 h;
    public final dub i;
    public final /* synthetic */ dub j;

    public ve1(dub dubVar, dub dubVar2) {
        this.j = dubVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = dubVar2;
        qi9 qi9Var = new qi9(R.raw.chat_audio_record_delete_3, an.M(28.0f), an.M(28.0f), false, null);
        this.h = qi9Var;
        qi9Var.q0 = true;
        paint.setColor(-2406842);
        qi9Var.d0 = true;
        qi9Var.M(-2406842, "Cup Red");
        qi9Var.M(-2406842, "Box");
        qi9Var.j();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        qi9 qi9Var = this.h;
        if (z) {
            qi9Var.setAlpha((int) (this.b * 255.0f * this.c));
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
        qi9Var.setBounds(getBounds());
        if (this.g) {
            qi9Var.draw(canvas);
        }
        if (!this.g || !qi9Var.q()) {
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
