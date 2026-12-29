// default package

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yo extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public yo(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        zo zoVar = new zo(null);
        Drawable newDrawable = this.a.newDrawable();
        zoVar.b = newDrawable;
        newDrawable.setCallback(zoVar.e);
        return zoVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        zo zoVar = new zo(null);
        Drawable newDrawable = this.a.newDrawable(resources);
        zoVar.b = newDrawable;
        newDrawable.setCallback(zoVar.e);
        return zoVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        zo zoVar = new zo(null);
        Drawable newDrawable = this.a.newDrawable(resources, theme);
        zoVar.b = newDrawable;
        newDrawable.setCallback(zoVar.e);
        return zoVar;
    }
}
