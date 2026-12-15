// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class z04 extends m14 {
    public final /* synthetic */ m14 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z04(m14 m14Var, e eVar, Context context, ayb aybVar, ArrayList arrayList) {
        super(eVar, context, aybVar, arrayList);
        this.M1 = m14Var;
    }

    @Override // m14
    public final void B0() {
        this.M1.dismiss();
    }
}
