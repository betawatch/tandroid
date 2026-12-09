// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class zhb extends hib {
    public final /* synthetic */ fib N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zhb(fib fibVar, Context context, iwb iwbVar, vhb vhbVar) {
        super(context, iwbVar, vhbVar);
        this.N = fibVar;
    }

    @Override // hib
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        fib fibVar = this.N;
        bb5 bb5Var = fibVar.E;
        float y = getY();
        FrameLayout frameLayout = fibVar.e;
        bb5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        fib fibVar = this.N;
        bb5 bb5Var = fibVar.E;
        float y = getY();
        FrameLayout frameLayout = fibVar.e;
        bb5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
