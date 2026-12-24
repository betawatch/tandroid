// default package

import android.os.Bundle;
import org.json.JSONObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class xv0 extends om3 {
    public final /* synthetic */ boolean[] J4;
    public final /* synthetic */ sw0 K4;
    public final /* synthetic */ vw0 L4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xv0(vw0 vw0Var, Bundle bundle, boolean[] zArr, sw0 sw0Var) {
        super(bundle);
        this.L4 = vw0Var;
        this.J4 = zArr;
        this.K4 = sw0Var;
    }

    @Override // om3, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        JSONObject jSONObject;
        super.onFragmentDestroy();
        boolean[] zArr = this.J4;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        try {
            jSONObject = new JSONObject();
        } catch (Exception unused) {
            jSONObject = null;
        }
        this.L4.u(this.K4, "requested_chat_failed", jSONObject);
    }
}
