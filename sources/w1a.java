// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class w1a extends ql3 {
    public final /* synthetic */ fk3 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1a(fk3 fk3Var, tb9 tb9Var, Activity activity, int i, int i2) {
        super(tb9Var, activity, i, i2, false, null);
        this.l0 = fk3Var;
    }

    @Override // oec
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        v1a v1aVar = this.l0.o0;
        v1aVar.e(this.c0 || this.d0 || (arrayList = this.W) == null || !arrayList.isEmpty(), z);
        v1aVar.d.setText(ve6.M0(2131747890, null));
        v1aVar.e.setVisibility(8);
    }
}
