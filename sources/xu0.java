// default package

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xu0 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw0 b;
    public final /* synthetic */ nw0 c;

    public /* synthetic */ xu0(pw0 pw0Var, nw0 nw0Var, byte b) {
        this.a = b;
        this.b = pw0Var;
        this.c = nw0Var;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        tv0 tv0Var;
        byte b = this.a;
        nw0 nw0Var = this.c;
        pw0 pw0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                pw0Var.u(nw0Var, "emoji_status_access_requested", pw0.x(str, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str) && (tv0Var = pw0Var.c) != null) {
                    tv0Var.a();
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (pw0Var.c != null && bool.booleanValue()) {
                    pw0Var.c.w(bool2.booleanValue());
                }
                pw0Var.l0.i(new yu0(pw0Var, nw0Var, (byte) 1));
                break;
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    sp0 sp0Var = pw0Var.k0;
                    sp0Var.e = true;
                    sp0Var.i();
                }
                pw0Var.s(nw0Var);
                break;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str2 = (String) obj2;
                if (bool3.booleanValue()) {
                    pw0Var.k0.e = true;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool3.booleanValue() ? "authorized" : "failed");
                    jSONObject.put("token", str2);
                    pw0Var.u(nw0Var, "biometry_auth_requested", jSONObject);
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            default:
                String str3 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str3 != null) {
                    pw0Var.u(nw0Var, "emoji_status_failed", pw0.x(str3, "error"));
                    break;
                } else {
                    pw0Var.u(nw0Var, "emoji_status_set", null);
                    tv0 tv0Var2 = pw0Var.c;
                    if (tv0Var2 != null) {
                        tv0Var2.d(document);
                        break;
                    }
                }
                break;
        }
    }
}
