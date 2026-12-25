// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.p;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xs7 extends JSONObject {
    public xs7(p pVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = pVar.Q0;
                if (obj == null) {
                    xs7 xs7Var = new xs7();
                    xs7Var.put("gateway", "stripe");
                    xs7Var.put("stripe:publishableKey", pVar.n0);
                    xs7Var.put("stripe:version", "3.5.0");
                    put("parameters", xs7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                xs7 xs7Var2 = new xs7();
                xs7Var2.put("protocolVersion", "ECv2");
                xs7Var2.put("publicKey", pVar.O0);
                put("parameters", xs7Var2);
                break;
        }
    }
}
