// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zr1 extends hv1 {
    public rq9 e;
    public int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ wu1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zr1(wu1 wu1Var, Context context, boolean z) {
        super(context);
        this.n = wu1Var;
        this.h = z;
    }

    @Override // hv1
    public final void d() {
        try {
            int themedColor = this.n.getThemedColor(ave.gf);
            if (this.e != null) {
                Drawable background = getBackground();
                Drawable drawable = this.e;
                if (background == drawable) {
                    if (themedColor != this.f) {
                        ave.G1(drawable, 436207615 & themedColor, true);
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
            rq9 U = ave.U(pm.M(19.0f), themedColor & 436207615, this.h ? pm.M(4.0f) : 0, pm.M(3.0f), 0, pm.M(3.0f));
            this.e = U;
            setBackground(U);
            if (getImageView() != null) {
                getImageView().setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            this.f = themedColor;
            if (getTextView() != null) {
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // hv1
    public final void setEditButton(boolean z) {
        super.setEditButton(z);
        if (this.h) {
            getTextView().setMaxWidth(z ? pm.M(116.0f) : ConnectionsManager.DEFAULT_DATACENTER_ID);
        }
    }
}
