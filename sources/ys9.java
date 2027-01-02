// default package

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ys9 extends xo {
    public boolean s;
    public final un w;
    public final /* synthetic */ SaveToGallerySettingsActivity x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ys9(SaveToGallerySettingsActivity saveToGallerySettingsActivity, Activity activity) {
        super(activity, true, true, false);
        this.x = saveToGallerySettingsActivity;
        this.w = new un(this);
        getDrawable().K = true;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f = this.s ? 1.0f : 0.0f;
        un unVar = this.w;
        unVar.f(false, f);
        int i = eve.s6;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.x;
        setTextColor(im2.f(unVar.c, saveToGallerySettingsActivity.getThemedColor(i), saveToGallerySettingsActivity.getThemedColor(eve.h6)));
        super.dispatchDraw(canvas);
    }

    public final void e(boolean z, boolean z2) {
        if (this.s != z) {
            this.s = z;
            this.w.f(z2, z ? 1.0f : 0.0f);
            invalidate();
        }
    }
}
