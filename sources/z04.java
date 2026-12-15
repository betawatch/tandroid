// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class z04 extends m14 {
    public final /* synthetic */ m14 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z04(m14 m14Var, e eVar, Context context, cyb cybVar, ArrayList arrayList) {
        super(eVar, context, cybVar, arrayList);
        this.M1 = m14Var;
    }

    @Override // m14
    public final void B0() {
        this.M1.dismiss();
    }
}
