// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wod extends xod {
    public Drawable H;
    public int I;
    public boolean J;
    public final krd x;
    public ColorDrawable y;

    public wod(Context context, krd krdVar) {
        super(context, krdVar);
        this.x = krdVar;
    }

    public void setBackground(boolean z) {
        Context context = getContext();
        int i = z ? R.drawable.greydivider_bottom : R.drawable.greydivider;
        int i2 = ord.V6;
        krd krdVar = this.x;
        Drawable X0 = ord.X0(context, i, ord.u0(i2, krdVar));
        ColorDrawable colorDrawable = new ColorDrawable(ord.u0(ord.U6, krdVar));
        this.y = colorDrawable;
        this.H = X0;
        kr2 kr2Var = new kr2(colorDrawable, X0, 0, 0);
        kr2Var.x = true;
        setBackground(kr2Var);
    }

    @Override // xod, hrd
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            krd krdVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(ord.u0(ord.U6, krdVar));
            }
            if (this.H != null) {
                int u0 = ord.u0(ord.V6, krdVar);
                if (u0 == this.I && this.J) {
                    return;
                }
                this.I = u0;
                this.J = true;
                this.H.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
