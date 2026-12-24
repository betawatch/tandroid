// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class z04 extends l14 {
    public final /* synthetic */ l14 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z04(l14 l14Var, e eVar, Context context, k0c k0cVar, ArrayList arrayList) {
        super(eVar, context, k0cVar, arrayList);
        this.M1 = l14Var;
    }

    @Override // l14
    public final void C0() {
        this.M1.dismiss();
    }
}
