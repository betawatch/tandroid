// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.p;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zr7 extends JSONObject {
    public zr7(p pVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = pVar.Q0;
                if (obj == null) {
                    zr7 zr7Var = new zr7();
                    zr7Var.put("gateway", "stripe");
                    zr7Var.put("stripe:publishableKey", pVar.n0);
                    zr7Var.put("stripe:version", "3.5.0");
                    put("parameters", zr7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                zr7 zr7Var2 = new zr7();
                zr7Var2.put("protocolVersion", "ECv2");
                zr7Var2.put("publicKey", pVar.O0);
                put("parameters", zr7Var2);
                break;
        }
    }
}
