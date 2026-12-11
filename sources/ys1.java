// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ys1 extends sw1 {
    public pg0 e;
    public int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ hw1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ys1(hw1 hw1Var, Context context, boolean z) {
        super(context);
        this.n = hw1Var;
        this.h = z;
    }

    @Override // sw1
    public final void d() {
        try {
            int themedColor = this.n.getThemedColor(jwb.nf);
            if (this.e != null) {
                Drawable background = getBackground();
                Drawable drawable = this.e;
                if (background == drawable) {
                    if (themedColor != this.f) {
                        jwb.H1(drawable, 436207615 & themedColor, true);
                    }
                    if (getImageView() != null && (themedColor != this.f || getImageView().getColorFilter() == null)) {
                        getImageView().setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    }
                    this.f = themedColor;
                    if (getTextView() != null || getTextView().getCurrentTextColor() == themedColor) {
                    }
                    getTextView().setTextColor(themedColor);
                    return;
                }
            }
            pg0 W = jwb.W(am.M(19.0f), themedColor & 436207615, this.h ? am.M(4.0f) : 0, am.M(3.0f), 0, am.M(3.0f));
            this.e = W;
            setBackground(W);
            if (getImageView() != null) {
                getImageView().setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            this.f = themedColor;
            if (getTextView() != null) {
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // sw1
    public final void setEditButton(boolean z) {
        super.setEditButton(z);
        if (this.h) {
            getTextView().setMaxWidth(z ? am.M(116.0f) : ConnectionsManager.DEFAULT_DATACENTER_ID);
        }
    }
}
