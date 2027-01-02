// default package

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xkf extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public xkf(Drawable.ConstantState constantState) {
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
        ykf ykfVar = new ykf();
        ykfVar.b = (VectorDrawable) this.a.newDrawable();
        return ykfVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        ykf ykfVar = new ykf();
        ykfVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return ykfVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        ykf ykfVar = new ykf();
        ykfVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return ykfVar;
    }
}
