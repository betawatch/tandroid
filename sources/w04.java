// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class w04 extends j14 {
    public final /* synthetic */ j14 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w04(j14 j14Var, e eVar, Context context, rxb rxbVar, ArrayList arrayList) {
        super(eVar, context, rxbVar, arrayList);
        this.M1 = j14Var;
    }

    @Override // j14
    public final void B0() {
        this.M1.dismiss();
    }
}
