// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xw0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ cy0 d;
    public final /* synthetic */ ey0 e;

    public /* synthetic */ xw0(String[] strArr, int i, cy0 cy0Var, ey0 ey0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = cy0Var;
        this.e = ey0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ey0 ey0Var = this.e;
        cy0 cy0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        hy0.t(i, cy0Var, ey0Var, "phone_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        lk4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    hy0.t(i, cy0Var, ey0Var, "write_access_requested", jSONObject2);
                    break;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return;
                }
        }
    }
}
