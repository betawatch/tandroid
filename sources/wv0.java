// default package

import android.os.Bundle;
import org.json.JSONObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wv0 extends xl3 {
    public final /* synthetic */ boolean[] J4;
    public final /* synthetic */ sw0 K4;
    public final /* synthetic */ uw0 L4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv0(uw0 uw0Var, Bundle bundle, boolean[] zArr, sw0 sw0Var) {
        super(bundle);
        this.L4 = uw0Var;
        this.J4 = zArr;
        this.K4 = sw0Var;
    }

    @Override // xl3, org.telegram.ui.ActionBar.e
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
