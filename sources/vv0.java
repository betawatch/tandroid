// default package

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vv0 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nx0 b;
    public final /* synthetic */ kx0 c;

    public /* synthetic */ vv0(nx0 nx0Var, kx0 kx0Var, byte b) {
        this.a = b;
        this.b = nx0Var;
        this.c = kx0Var;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        qw0 qw0Var;
        byte b = this.a;
        kx0 kx0Var = this.c;
        nx0 nx0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                nx0Var.u(kx0Var, "emoji_status_access_requested", nx0.x(str, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str) && (qw0Var = nx0Var.c) != null) {
                    qw0Var.a();
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (nx0Var.c != null && bool.booleanValue()) {
                    nx0Var.c.w(bool2.booleanValue());
                }
                nx0Var.o0.i(new wv0(nx0Var, kx0Var, (byte) 1));
                break;
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    tq0 tq0Var = nx0Var.n0;
                    tq0Var.e = true;
                    tq0Var.i();
                }
                nx0Var.s(kx0Var);
                break;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str2 = (String) obj2;
                if (bool3.booleanValue()) {
                    nx0Var.n0.e = true;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool3.booleanValue() ? "authorized" : "failed");
                    jSONObject.put("token", str2);
                    nx0Var.u(kx0Var, "biometry_auth_requested", jSONObject);
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            default:
                String str3 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str3 != null) {
                    nx0Var.u(kx0Var, "emoji_status_failed", nx0.x(str3, "error"));
                    break;
                } else {
                    nx0Var.u(kx0Var, "emoji_status_set", null);
                    qw0 qw0Var2 = nx0Var.c;
                    if (qw0Var2 != null) {
                        qw0Var2.d(document);
                        break;
                    }
                }
                break;
        }
    }
}
