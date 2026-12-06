// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vs1 extends rw1 {
    public kg0 e;
    public int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ gw1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vs1(gw1 gw1Var, Context context, boolean z) {
        super(context);
        this.n = gw1Var;
        this.h = z;
    }

    @Override // rw1
    public final void d() {
        try {
            int themedColor = this.n.getThemedColor(svb.nf);
            if (this.e != null) {
                Drawable background = getBackground();
                Drawable drawable = this.e;
                if (background == drawable) {
                    if (themedColor != this.f) {
                        svb.H1(drawable, 436207615 & themedColor, true);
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
            kg0 W = svb.W(ul.M(19.0f), themedColor & 436207615, this.h ? ul.M(4.0f) : 0, ul.M(3.0f), 0, ul.M(3.0f));
            this.e = W;
            setBackground(W);
            if (getImageView() != null) {
                getImageView().setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            this.f = themedColor;
            if (getTextView() != null) {
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // rw1
    public final void setEditButton(boolean z) {
        super.setEditButton(z);
        if (this.h) {
            getTextView().setMaxWidth(z ? ul.M(116.0f) : ConnectionsManager.DEFAULT_DATACENTER_ID);
        }
    }
}
