// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xz4 extends cn {
    public final /* synthetic */ yz4 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xz4(yz4 yz4Var, View view, int i) {
        super(i, view);
        this.Q = yz4Var;
    }

    @Override // cn, mn
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = this.Q;
        if (drawable.getCallback() != null) {
            drawable.getCallback().invalidateDrawable(drawable);
        }
    }
}
