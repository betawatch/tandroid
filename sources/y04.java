// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class y04 extends l14 {
    public final /* synthetic */ l14 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y04(l14 l14Var, e eVar, Context context, yxb yxbVar, ArrayList arrayList) {
        super(eVar, context, yxbVar, arrayList);
        this.M1 = l14Var;
    }

    @Override // l14
    public final void B0() {
        this.M1.dismiss();
    }
}
