// default package

import java.io.InputStream;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class x33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y33 b;
    public final /* synthetic */ iqd c;

    public /* synthetic */ x33(y33 y33Var, iqd iqdVar, byte b) {
        this.a = b;
        this.b = y33Var;
        this.c = iqdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        switch (this.a) {
            case 0:
                y33 y33Var = this.b;
                iqd iqdVar = this.c;
                boolean z = true;
                if (iqdVar == null || iqdVar.rates == null) {
                    b = 1;
                } else {
                    try {
                        InputStream open = a.b.getAssets().open("currencies.json");
                        try {
                            String str = ojf.a;
                            JSONObject jSONObject = new JSONObject(new String(l61.b(open), bl1.a));
                            ArrayList<upb> arrayList = iqdVar.rates;
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                upb upbVar = arrayList.get(i);
                                i++;
                                upb upbVar2 = upbVar;
                                if (upbVar2 != null) {
                                    JSONObject optJSONObject = jSONObject.optJSONObject(upbVar2.currency);
                                    if (optJSONObject == null) {
                                        String str2 = upbVar2.currency;
                                        upbVar2.title = str2;
                                        upbVar2.symbol = str2;
                                        upbVar2.thousandsSeparator = ",";
                                        upbVar2.decimalSeparator = ".";
                                        upbVar2.spaceBetween = z;
                                        upbVar2.exp = 2;
                                    } else {
                                        upbVar2.title = optJSONObject.optString("title", upbVar2.currency);
                                        String optString = optJSONObject.optString("native", upbVar2.currency);
                                        upbVar2.symbol = "AED".equals(upbVar2.currency) ? "\u20c3" : "GEL".equals(upbVar2.currency) ? "₾" : ("$".equals(optString) && !"USD".equals(upbVar2.currency)) || "kr".equals(optString) ? optJSONObject.optString("symbol", upbVar2.currency) : optString;
                                        upbVar2.thousandsSeparator = optJSONObject.optString("thousands_sep", ",");
                                        upbVar2.decimalSeparator = optJSONObject.optString("decimal_sep", ".");
                                        upbVar2.symbolLeft = optJSONObject.optBoolean("symbol_left");
                                        upbVar2.spaceBetween = optJSONObject.optBoolean("space_between");
                                        upbVar2.dropZeros = optJSONObject.optBoolean("drop_zeros");
                                        upbVar2.exp = optJSONObject.optInt("exp", 2);
                                        if ("AED".equals(upbVar2.currency)) {
                                            upbVar2.title = upbVar2.title.replace("United Arab Emirates", "UAE");
                                        } else if ("USD".equalsIgnoreCase(upbVar2.currency)) {
                                            upbVar2.title = upbVar2.title.replace("United States", "US");
                                        }
                                        z = true;
                                    }
                                }
                            }
                            open.close();
                            b = 1;
                        } finally {
                        }
                    } catch (Exception e) {
                        b = 1;
                        xc4.g(e, true);
                    }
                }
                pm.h3(new x33(y33Var, iqdVar, b));
                return;
            default:
                y33 y33Var2 = this.b;
                y33Var2.d = this.c;
                y33Var2.c = false;
                y33Var2.b.Z();
                return;
        }
    }
}
