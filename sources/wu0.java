// default package

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class wu0 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ow0 b;
    public final /* synthetic */ mw0 c;

    public /* synthetic */ wu0(ow0 ow0Var, mw0 mw0Var, byte b) {
        this.a = b;
        this.b = ow0Var;
        this.c = mw0Var;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        sv0 sv0Var;
        byte b = this.a;
        mw0 mw0Var = this.c;
        ow0 ow0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                ow0Var.u(mw0Var, "emoji_status_access_requested", ow0.x(str, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str) && (sv0Var = ow0Var.c) != null) {
                    sv0Var.a();
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (ow0Var.c != null && bool.booleanValue()) {
                    ow0Var.c.w(bool2.booleanValue());
                }
                ow0Var.l0.i(new xu0(ow0Var, mw0Var, (byte) 1));
                break;
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    rp0 rp0Var = ow0Var.k0;
                    rp0Var.e = true;
                    rp0Var.i();
                }
                ow0Var.s(mw0Var);
                break;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str2 = (String) obj2;
                if (bool3.booleanValue()) {
                    ow0Var.k0.e = true;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool3.booleanValue() ? "authorized" : "failed");
                    jSONObject.put("token", str2);
                    ow0Var.u(mw0Var, "biometry_auth_requested", jSONObject);
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            default:
                String str3 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str3 != null) {
                    ow0Var.u(mw0Var, "emoji_status_failed", ow0.x(str3, "error"));
                    break;
                } else {
                    ow0Var.u(mw0Var, "emoji_status_set", null);
                    sv0 sv0Var2 = ow0Var.c;
                    if (sv0Var2 != null) {
                        sv0Var2.d(document);
                        break;
                    }
                }
                break;
        }
    }
}
