// default package

import java.io.InputStream;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y53 b;
    public final /* synthetic */ TL_wallet.currencyRates c;

    public /* synthetic */ x53(y53 y53Var, TL_wallet.currencyRates currencyrates, byte b) {
        this.a = b;
        this.b = y53Var;
        this.c = currencyrates;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        switch (this.a) {
            case 0:
                y53 y53Var = this.b;
                TL_wallet.currencyRates currencyrates = this.c;
                boolean z = true;
                if (currencyrates == null || currencyrates.rates == null) {
                    b = 1;
                } else {
                    try {
                        InputStream open = a.b.getAssets().open("currencies.json");
                        try {
                            String str = jhc.a;
                            JSONObject jSONObject = new JSONObject(new String(v51.b(open), zk1.a));
                            ArrayList<TL_wallet.currencyRate> arrayList = currencyrates.rates;
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                TL_wallet.currencyRate currencyrate = arrayList.get(i);
                                i++;
                                TL_wallet.currencyRate currencyrate2 = currencyrate;
                                if (currencyrate2 != null) {
                                    JSONObject optJSONObject = jSONObject.optJSONObject(currencyrate2.currency);
                                    if (optJSONObject == null) {
                                        String str2 = currencyrate2.currency;
                                        currencyrate2.title = str2;
                                        currencyrate2.symbol = str2;
                                        currencyrate2.thousandsSeparator = ",";
                                        currencyrate2.decimalSeparator = ".";
                                        currencyrate2.spaceBetween = z;
                                        currencyrate2.exp = 2;
                                    } else {
                                        currencyrate2.title = optJSONObject.optString("title", currencyrate2.currency);
                                        String optString = optJSONObject.optString("native", currencyrate2.currency);
                                        currencyrate2.symbol = "AED".equals(currencyrate2.currency) ? "\u20c3" : "GEL".equals(currencyrate2.currency) ? "₾" : ("$".equals(optString) && !"USD".equals(currencyrate2.currency)) || "kr".equals(optString) ? optJSONObject.optString("symbol", currencyrate2.currency) : optString;
                                        currencyrate2.thousandsSeparator = optJSONObject.optString("thousands_sep", ",");
                                        currencyrate2.decimalSeparator = optJSONObject.optString("decimal_sep", ".");
                                        currencyrate2.symbolLeft = optJSONObject.optBoolean("symbol_left");
                                        currencyrate2.spaceBetween = optJSONObject.optBoolean("space_between");
                                        currencyrate2.dropZeros = optJSONObject.optBoolean("drop_zeros");
                                        currencyrate2.exp = optJSONObject.optInt("exp", 2);
                                        if ("AED".equals(currencyrate2.currency)) {
                                            currencyrate2.title = currencyrate2.title.replace("United Arab Emirates", "UAE");
                                        } else if ("USD".equalsIgnoreCase(currencyrate2.currency)) {
                                            currencyrate2.title = currencyrate2.title.replace("United States", "US");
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
                        ae4.g(e, true);
                    }
                }
                gl.d3(new x53(y53Var, currencyrates, b));
                return;
            default:
                y53 y53Var2 = this.b;
                y53Var2.d = this.c;
                y53Var2.c = false;
                y53Var2.b.W();
                return;
        }
    }
}
