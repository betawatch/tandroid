// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class z0a extends bm3 {
    public final /* synthetic */ sk3 o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0a(sk3 sk3Var, rb9 rb9Var, Activity activity, int i, int i2) {
        super(rb9Var, activity, i, i2, false, null);
        this.o0 = sk3Var;
    }

    @Override // kgf
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        y0a y0aVar = this.o0.r0;
        y0aVar.e(this.f0 || this.g0 || (arrayList = this.Z) == null || !arrayList.isEmpty(), z);
        y0aVar.d.setText(rf6.M0(2131747703, null));
        y0aVar.e.setVisibility(8);
    }
}
