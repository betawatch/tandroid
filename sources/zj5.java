// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zj5 extends View {
    public final /* synthetic */ yl5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj5(yl5 yl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = yl5Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.E0();
        }
    }
}
