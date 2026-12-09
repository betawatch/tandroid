// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class y4a extends tm3 {
    public final /* synthetic */ il3 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4a(il3 il3Var, hf9 hf9Var, Activity activity, int i, int i2) {
        super(hf9Var, activity, i, i2, false, null);
        this.l0 = il3Var;
    }

    @Override // bic
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        x4a x4aVar = this.l0.o0;
        x4aVar.e(this.c0 || this.d0 || (arrayList = this.W) == null || !arrayList.isEmpty(), z);
        x4aVar.d.setText(kh6.M0(2131747837, null));
        x4aVar.e.setVisibility(8);
    }
}
