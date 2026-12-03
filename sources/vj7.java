// default package

import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.p;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class vj7 extends JSONObject {
    public vj7(p pVar, byte b) {
        switch (b) {
            case 4:
                put(TeXSymbolParser.TYPE_ATTR, "PAYMENT_GATEWAY");
                Object obj = pVar.N0;
                if (obj == null) {
                    vj7 vj7Var = new vj7();
                    vj7Var.put("gateway", "stripe");
                    vj7Var.put("stripe:publishableKey", pVar.k0);
                    vj7Var.put("stripe:version", "3.5.0");
                    put("parameters", vj7Var);
                    break;
                } else {
                    put("parameters", obj);
                    break;
                }
            default:
                put(TeXSymbolParser.TYPE_ATTR, "DIRECT");
                vj7 vj7Var2 = new vj7();
                vj7Var2.put("protocolVersion", "ECv2");
                vj7Var2.put("publicKey", pVar.L0);
                put("parameters", vj7Var2);
                break;
        }
    }
}
