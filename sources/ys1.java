// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ys1 extends sw1 {
    public wv9 e;
    public int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ gw1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ys1(gw1 gw1Var, Context context, boolean z) {
        super(context);
        this.n = gw1Var;
        this.h = z;
    }

    @Override // sw1
    public final void d() {
        try {
            int themedColor = this.n.getThemedColor(cyb.gf);
            if (this.e != null) {
                Drawable background = getBackground();
                Drawable drawable = this.e;
                if (background == drawable) {
                    if (themedColor != this.f) {
                        cyb.F1(drawable, 436207615 & themedColor, true);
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
            wv9 T = cyb.T(bm.M(19.0f), themedColor & 436207615, this.h ? bm.M(4.0f) : 0, bm.M(3.0f), 0, bm.M(3.0f));
            this.e = T;
            setBackground(T);
            if (getImageView() != null) {
                getImageView().setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            this.f = themedColor;
            if (getTextView() != null) {
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // sw1
    public final void setEditButton(boolean z) {
        super.setEditButton(z);
        if (this.h) {
            getTextView().setMaxWidth(z ? bm.M(116.0f) : ConnectionsManager.DEFAULT_DATACENTER_ID);
        }
    }
}
