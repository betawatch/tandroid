// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class y6b extends g7b {
    public final /* synthetic */ e7b Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6b(e7b e7bVar, Context context, ave aveVar, v6b v6bVar) {
        super(context, aveVar, v6bVar);
        this.Q = e7bVar;
    }

    @Override // g7b
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        e7b e7bVar = this.Q;
        u85 u85Var = e7bVar.H;
        float y = getY();
        FrameLayout frameLayout = e7bVar.e;
        u85Var.setTranslationY((Math.min(pm.M(150.0f), this.N) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        e7b e7bVar = this.Q;
        u85 u85Var = e7bVar.H;
        float y = getY();
        FrameLayout frameLayout = e7bVar.e;
        u85Var.setTranslationY((Math.min(pm.M(150.0f), this.N) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
