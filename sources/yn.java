// default package

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
