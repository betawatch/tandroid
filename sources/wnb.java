// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wnb extends xnb {
    public Drawable E;
    public int F;
    public boolean G;
    public final kqb x;
    public ColorDrawable y;

    public wnb(Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.x = kqbVar;
    }

    public void setBackground(boolean z) {
        Context context = getContext();
        int i = z ? R.drawable.greydivider_bottom : R.drawable.greydivider;
        int i2 = pqb.b7;
        kqb kqbVar = this.x;
        Drawable V0 = pqb.V0(context, i, pqb.v0(i2, kqbVar));
        ColorDrawable colorDrawable = new ColorDrawable(pqb.v0(pqb.a7, kqbVar));
        this.y = colorDrawable;
        this.E = V0;
        in2 in2Var = new in2(colorDrawable, V0, 0, 0);
        in2Var.x = true;
        setBackground(in2Var);
    }

    @Override // xnb, hqb
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            kqb kqbVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(pqb.v0(pqb.a7, kqbVar));
            }
            if (this.E != null) {
                int v0 = pqb.v0(pqb.b7, kqbVar);
                if (v0 == this.F && this.G) {
                    return;
                }
                this.F = v0;
                this.G = true;
                this.E.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
