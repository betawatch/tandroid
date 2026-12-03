// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class yl3 extends frb {
    public long E;
    public int F;
    public int G;
    public final /* synthetic */ cm3 H;
    public boolean x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yl3(cm3 cm3Var, Context context) {
        super(context);
        this.H = cm3Var;
    }

    @Override // frb
    public final void a() {
        cm3 cm3Var = this.H;
        Drawable drawable = cm3Var.P;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            Drawable drawable2 = cm3Var.P;
            int i = this.F;
            drawable2.setBounds(i, this.G, bounds.width() + i, bounds.height() + this.G);
        }
    }

    @Override // frb
    public final void b() {
        cm3 cm3Var = this.H;
        Drawable drawable = cm3Var.P;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int M = (int) (this.y * ol.M(3.0f));
            int i = bounds.left;
            this.F = i;
            int i2 = bounds.top;
            this.G = i2;
            cm3Var.P.setBounds(i + M, ol.M(1.0f) + i2, bounds.width() + this.F + M, bounds.height() + ol.M(1.0f) + this.G);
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
