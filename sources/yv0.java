// default package

import android.os.Bundle;
import org.json.JSONObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yv0 extends jl3 {
    public final /* synthetic */ boolean[] M4;
    public final /* synthetic */ uw0 N4;
    public final /* synthetic */ ww0 O4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv0(ww0 ww0Var, Bundle bundle, boolean[] zArr, uw0 uw0Var) {
        super(bundle);
        this.O4 = ww0Var;
        this.M4 = zArr;
        this.N4 = uw0Var;
    }

    @Override // jl3, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        JSONObject jSONObject;
        super.onFragmentDestroy();
        boolean[] zArr = this.M4;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        try {
            jSONObject = new JSONObject();
        } catch (Exception unused) {
            jSONObject = null;
        }
        this.O4.u(this.N4, "requested_chat_failed", jSONObject);
    }
}
