// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zt1 extends qhc {
    public final /* synthetic */ wx1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt1(wx1 wx1Var, Context context, int i, z6c z6cVar) {
        super(i, z6cVar, context);
        this.e = wx1Var;
    }

    @Override // qhc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        wx1 wx1Var = this.e;
        aVar = ((e) wx1Var).actionBar;
        if (aVar.E() || wx1Var.j8()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            invalidate();
        }
        super.setTranslationY(f);
    }
}
