// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.p;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xg7 extends JSONObject {
    public xg7(p pVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = pVar.N0;
                if (obj == null) {
                    xg7 xg7Var = new xg7();
                    xg7Var.put("gateway", "stripe");
                    xg7Var.put("stripe:publishableKey", pVar.k0);
                    xg7Var.put("stripe:version", "3.5.0");
                    put("parameters", xg7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                xg7 xg7Var2 = new xg7();
                xg7Var2.put("protocolVersion", "ECv2");
                xg7Var2.put("publicKey", pVar.L0);
                put("parameters", xg7Var2);
                break;
        }
    }
}
