// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class zl3 extends grb {
    public long E;
    public int F;
    public int G;
    public final /* synthetic */ dm3 H;
    public boolean x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zl3(dm3 dm3Var, Context context) {
        super(context);
        this.H = dm3Var;
    }

    @Override // grb
    public final void a() {
        dm3 dm3Var = this.H;
        Drawable drawable = dm3Var.P;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            Drawable drawable2 = dm3Var.P;
            int i = this.F;
            drawable2.setBounds(i, this.G, bounds.width() + i, bounds.height() + this.G);
        }
    }

    @Override // grb
    public final void b() {
        dm3 dm3Var = this.H;
        Drawable drawable = dm3Var.P;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int M = (int) (this.y * pl.M(3.0f));
            int i = bounds.left;
            this.F = i;
            int i2 = bounds.top;
            this.G = i2;
            dm3Var.P.setBounds(i + M, pl.M(1.0f) + i2, bounds.width() + this.F + M, bounds.height() + pl.M(1.0f) + this.G);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.E;
            if (j > 17) {
                j = 17;
            }
            this.E = elapsedRealtime;
            boolean z = this.x;
            float f = this.y;
            if (z) {
                float f2 = f - (j / 664.0f);
                this.y = f2;
                if (f2 <= 0.0f) {
                    this.x = false;
                    this.y = 0.0f;
                }
            } else {
                float f3 = (j / 664.0f) + f;
                this.y = f3;
                if (f3 >= 1.0f) {
                    this.x = true;
                    this.y = 1.0f;
                }
            }
            getTextView().invalidate();
        }
    }
}
