// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ cx0 d;
    public final /* synthetic */ ex0 e;

    public /* synthetic */ xv0(String[] strArr, int i, cx0 cx0Var, ex0 ex0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = cx0Var;
        this.e = ex0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ex0 ex0Var = this.e;
        cx0 cx0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        hx0.t(i, cx0Var, ex0Var, "phone_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    hx0.t(i, cx0Var, ex0Var, "write_access_requested", jSONObject2);
                    break;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
        }
    }
}
