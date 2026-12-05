// default package

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class yn extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public yn(Drawable.ConstantState constantState) {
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
        zn znVar = new zn(null);
        Drawable newDrawable = this.a.newDrawable();
        znVar.b = newDrawable;
        newDrawable.setCallback(znVar.e);
        return znVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        zn znVar = new zn(null);
        Drawable newDrawable = this.a.newDrawable(resources);
        znVar.b = newDrawable;
        newDrawable.setCallback(znVar.e);
        return znVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        zn znVar = new zn(null);
        Drawable newDrawable = this.a.newDrawable(resources, theme);
        znVar.b = newDrawable;
        newDrawable.setCallback(znVar.e);
        return znVar;
    }
}
