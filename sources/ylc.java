// default package

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ylc extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public ylc(Drawable.ConstantState constantState) {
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
        zlc zlcVar = new zlc();
        zlcVar.b = (VectorDrawable) this.a.newDrawable();
        return zlcVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        zlc zlcVar = new zlc();
        zlcVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return zlcVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        zlc zlcVar = new zlc();
        zlcVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return zlcVar;
    }
}
