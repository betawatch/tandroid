// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class z9a extends q31 {
    public int c;

    @Override // i31, bwb
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(jwb.wj);
            lf0 lf0Var = this.a;
            if (lf0Var != null && themedColor != this.c) {
                this.c = themedColor;
                lf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
