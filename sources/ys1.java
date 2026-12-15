// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ys1 extends sw1 {
    public zv9 e;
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
            int themedColor = this.n.getThemedColor(gyb.gf);
            if (this.e != null) {
                Drawable background = getBackground();
                Drawable drawable = this.e;
                if (background == drawable) {
                    if (themedColor != this.f) {
                        gyb.F1(drawable, 436207615 & themedColor, true);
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
            zv9 T = gyb.T(bm.M(19.0f), themedColor & 436207615, this.h ? bm.M(4.0f) : 0, bm.M(3.0f), 0, bm.M(3.0f));
            this.e = T;
            setBackground(T);
            if (getImageView() != null) {
                getImageView().setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            this.f = themedColor;
            if (getTextView() != null) {
            }
        } catch (Exception e) {
            cg4.g(e, true);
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
