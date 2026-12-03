// default package

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class xn extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public xn(Drawable.ConstantState constantState) {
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
        yn ynVar = new yn(null);
        Drawable newDrawable = this.a.newDrawable();
        ynVar.b = newDrawable;
        newDrawable.setCallback(ynVar.e);
        return ynVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        yn ynVar = new yn(null);
        Drawable newDrawable = this.a.newDrawable(resources);
        ynVar.b = newDrawable;
        newDrawable.setCallback(ynVar.e);
        return ynVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        yn ynVar = new yn(null);
        Drawable newDrawable = this.a.newDrawable(resources, theme);
        ynVar.b = newDrawable;
        newDrawable.setCallback(ynVar.e);
        return ynVar;
    }
}
