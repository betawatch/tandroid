// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zn5 extends ActionBarLayout {
    public final /* synthetic */ uf0 C1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn5(Activity activity, uf0 uf0Var) {
        super(activity, false);
        this.C1 = uf0Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarLayout, fo5
    public final sy0 getBottomSheet() {
        return ((sy0[]) this.C1.b)[0];
    }
}
