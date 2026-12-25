// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.p;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ vh8(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 1;
        p pVar = this.b;
        switch (b) {
            case 0:
                pVar.z0 = false;
                pVar.p0();
                break;
            case 1:
                pVar.f[0].requestFocus();
                cn.I3(pVar.f[0]);
                break;
            case 2:
                if (pVar.getParentActivity() != null) {
                    pVar.U0(null);
                    break;
                }
                break;
            case 3:
                p pVar2 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 0, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                pVar2.g1 = pVar.g1;
                pVar2.h1 = pVar.h1;
                pVar2.X = new di8(pVar);
                pVar.presentFragment(pVar2);
                break;
            case 4:
                p pVar3 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 0, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                pVar3.g1 = pVar.g1;
                pVar3.h1 = pVar.h1;
                pVar3.X = new ei8(pVar);
                pVar.presentFragment(pVar3);
                break;
            case 5:
                p pVar4 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 0, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                pVar4.g1 = pVar.g1;
                pVar4.h1 = pVar.h1;
                pVar4.X = new fi8(pVar);
                pVar.presentFragment(pVar4);
                break;
            case 6:
                p pVar5 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 0, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                pVar5.g1 = pVar.g1;
                pVar5.h1 = pVar.h1;
                pVar5.X = new gi8(pVar);
                pVar.presentFragment(pVar5);
                break;
            case 7:
                if (!pVar.T0) {
                    boolean z = !pVar.J;
                    pVar.J = z;
                    pVar.Z.setChecked(z);
                    pVar.a0.a(pVar.J, true);
                    break;
                }
                break;
            case 8:
                pVar.x0();
                break;
            case 9:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pVar.getParentActivity());
                String M0 = uo6.M0(2131743389, null);
                if (pVar.e0.has_secure_values) {
                    StringBuilder l = y50.l(M0, "\n\n");
                    l.append(uo6.M0(2131743390, null));
                    M0 = l.toString();
                }
                ef efVar = alertDialog$Builder.a;
                efVar.X = M0;
                efVar.V = uo6.M0(2131743388, null);
                alertDialog$Builder.j(uo6.M0(2131751358, null), new xh8(pVar, (byte) 3));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                pVar.showDialog(efVar);
                TextView textView = (TextView) efVar.d(-1);
                if (textView != null) {
                    f8c.X(textView, d7c.k7, pVar.c1);
                    break;
                }
                break;
            case 10:
                boolean z2 = !pVar.X0;
                pVar.X0 = z2;
                pVar.P.setChecked(z2);
                break;
            case 11:
                boolean z3 = !pVar.Y0;
                pVar.Y0 = z3;
                pVar.P.setChecked(z3);
                break;
            case 12:
                boolean z4 = !pVar.Y0;
                pVar.Y0 = z4;
                pVar.P.setChecked(z4);
                break;
            case 13:
                int intValue = ((Integer) view.getTag()).intValue();
                int i = 0;
                while (true) {
                    cj9[] cj9VarArr = pVar.h;
                    if (i >= cj9VarArr.length) {
                        break;
                    } else {
                        cj9VarArr[i].a(intValue == i, true);
                        i++;
                    }
                }
            default:
                pVar.T.setClickable(false);
                try {
                    JSONObject put = new JSONObject().put("apiVersion", 2).put("apiVersionMinor", 0);
                    JSONObject k0 = p.k0();
                    if (pVar.O0 == null || pVar.Q0 != null) {
                        k0.put("tokenizationSpecification", new xs7(pVar, (byte) 4));
                    } else {
                        k0.put("tokenizationSpecification", new xs7(pVar, (byte) 2));
                    }
                    put.put("allowedPaymentMethods", new JSONArray().put(k0));
                    JSONObject jSONObject = new JSONObject();
                    ArrayList arrayList = new ArrayList(pVar.G0.invoice.prices);
                    TLRPC.TL_shippingOption tL_shippingOption = pVar.K0;
                    if (tL_shippingOption != null) {
                        arrayList.addAll(tL_shippingOption.prices);
                    }
                    jSONObject.put("totalPrice", pVar.n0(arrayList));
                    jSONObject.put("totalPriceStatus", "FINAL");
                    if (!TextUtils.isEmpty(pVar.P0)) {
                        jSONObject.put("countryCode", pVar.P0);
                    }
                    jSONObject.put("currencyCode", pVar.G0.invoice.currency);
                    jSONObject.put("checkoutOption", "COMPLETE_IMMEDIATE_PURCHASE");
                    put.put("transactionInfo", jSONObject);
                    put.put("merchantInfo", new JSONObject().put("merchantName", pVar.t0));
                    String jSONObject2 = put.toString();
                    rh8 rh8Var = new rh8();
                    rh8Var.r = true;
                    rjf.i(jSONObject2, "paymentDataRequestJson cannot be null!");
                    rh8Var.s = jSONObject2;
                    fj4 fj4Var = pVar.e;
                    fj4Var.getClass();
                    z2c b3 = a3c.b();
                    b3.a = new awd(rh8Var, b2);
                    b3.c = new ng4[]{dce.a};
                    b3.b = true;
                    b3.d = (char) 23707;
                    ha0.a(fj4Var.e(1, b3.a()), pVar.getParentActivity());
                    break;
                } catch (JSONException e) {
                    rk4.g(e, true);
                }
        }
    }
}
