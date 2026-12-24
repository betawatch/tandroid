// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vka extends i51 {
    public int c;

    @Override // a51, e8c
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(l8c.qj);
            yg0 yg0Var = this.a;
            if (yg0Var != null && themedColor != this.c) {
                this.c = themedColor;
                yg0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
