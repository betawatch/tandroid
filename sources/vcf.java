// default package

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vcf extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public vcf(Drawable.ConstantState constantState) {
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
        wcf wcfVar = new wcf();
        wcfVar.b = (VectorDrawable) this.a.newDrawable();
        return wcfVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        wcf wcfVar = new wcf();
        wcfVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return wcfVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        wcf wcfVar = new wcf();
        wcfVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return wcfVar;
    }
}
