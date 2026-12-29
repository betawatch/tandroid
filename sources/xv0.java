// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ dx0 d;
    public final /* synthetic */ fx0 e;

    public /* synthetic */ xv0(String[] strArr, int i, dx0 dx0Var, fx0 fx0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = dx0Var;
        this.e = fx0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fx0 fx0Var = this.e;
        dx0 dx0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        hx0.t(i, dx0Var, fx0Var, "phone_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    hx0.t(i, dx0Var, fx0Var, "write_access_requested", jSONObject2);
                    break;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
        }
    }
}
