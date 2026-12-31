// default package

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ykf extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public ykf(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        zkf zkfVar = new zkf();
        zkfVar.b = (VectorDrawable) this.a.newDrawable();
        return zkfVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        zkf zkfVar = new zkf();
        zkfVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return zkfVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        zkf zkfVar = new zkf();
        zkfVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return zkfVar;
    }
}
