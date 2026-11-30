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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x38 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ x38(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 0:
                pVar.w0 = false;
                pVar.g0();
                break;
            case 1:
                pVar.f[0].requestFocus();
                gl.F3(pVar.f[0]);
                break;
            case 2:
                if (pVar.getParentActivity() != null) {
                    pVar.L0(null);
                    break;
                }
                break;
            case 3:
                p pVar2 = new p(pVar.c1, pVar.D0, pVar.O0, pVar.P0, 0, pVar.F0, pVar.H0, pVar.I0, null, pVar.y0, pVar.J0, pVar.V0, null, pVar.s0, pVar.X0);
                pVar2.d1 = pVar.d1;
                pVar2.e1 = pVar.e1;
                pVar2.U = new g48(pVar);
                pVar.presentFragment(pVar2);
                break;
            case 4:
                p pVar3 = new p(pVar.c1, pVar.D0, pVar.O0, pVar.P0, 0, pVar.F0, pVar.H0, pVar.I0, null, pVar.y0, pVar.J0, pVar.V0, null, pVar.s0, pVar.X0);
                pVar3.d1 = pVar.d1;
                pVar3.e1 = pVar.e1;
                pVar3.U = new h48(pVar);
                pVar.presentFragment(pVar3);
                break;
            case 5:
                p pVar4 = new p(pVar.c1, pVar.D0, pVar.O0, pVar.P0, 0, pVar.F0, pVar.H0, pVar.I0, null, pVar.y0, pVar.J0, pVar.V0, null, pVar.s0, pVar.X0);
                pVar4.d1 = pVar.d1;
                pVar4.e1 = pVar.e1;
                pVar4.U = new i48(pVar);
                pVar.presentFragment(pVar4);
                break;
            case 6:
                p pVar5 = new p(pVar.c1, pVar.D0, pVar.O0, pVar.P0, 0, pVar.F0, pVar.H0, pVar.I0, null, pVar.y0, pVar.J0, pVar.V0, null, pVar.s0, pVar.X0);
                pVar5.d1 = pVar.d1;
                pVar5.e1 = pVar.e1;
                pVar5.U = new j48(pVar);
                pVar.presentFragment(pVar5);
                break;
            case 7:
                if (!pVar.Q0) {
                    boolean z = !pVar.G;
                    pVar.G = z;
                    pVar.W.setChecked(z);
                    pVar.X.a(pVar.G, true);
                    break;
                }
                break;
            case 8:
                pVar.n0();
                break;
            case 9:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pVar.getParentActivity());
                String M0 = sc6.M0(2131743587, null);
                if (pVar.b0.has_secure_values) {
                    StringBuilder l = b00.l(M0, "\n\n");
                    l.append(sc6.M0(2131743588, null));
                    M0 = l.toString();
                }
                hd hdVar = alertDialog$Builder.a;
                hdVar.U = M0;
                hdVar.S = sc6.M0(2131743586, null);
                alertDialog$Builder.j(sc6.M0(2131751392, null), new z38(pVar, (byte) 3));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                pVar.showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    nrb.X(textView, pqb.q7, pVar.Z0);
                    break;
                }
                break;
            case 10:
                boolean z2 = !pVar.U0;
                pVar.U0 = z2;
                pVar.M.setChecked(z2);
                break;
            case 11:
                boolean z3 = !pVar.V0;
                pVar.V0 = z3;
                pVar.M.setChecked(z3);
                break;
            case 12:
                boolean z4 = !pVar.V0;
                pVar.V0 = z4;
                pVar.M.setChecked(z4);
                break;
            case 13:
                int intValue = ((Integer) view.getTag()).intValue();
                int i = 0;
                while (true) {
                    q49[] q49VarArr = pVar.h;
                    if (i >= q49VarArr.length) {
                        break;
                    } else {
                        q49VarArr[i].a(intValue == i, true);
                        i++;
                    }
                }
            default:
                pVar.Q.setClickable(false);
                try {
                    JSONObject put = new JSONObject().put("apiVersion", 2).put("apiVersionMinor", 0);
                    JSONObject b0 = p.b0();
                    if (pVar.L0 == null || pVar.N0 != null) {
                        b0.put("tokenizationSpecification", new xg7(pVar, (byte) 4));
                    } else {
                        b0.put("tokenizationSpecification", new xg7(pVar, (byte) 2));
                    }
                    put.put("allowedPaymentMethods", new JSONArray().put(b0));
                    JSONObject jSONObject = new JSONObject();
                    ArrayList arrayList = new ArrayList(pVar.D0.invoice.prices);
                    TLRPC.TL_shippingOption tL_shippingOption = pVar.H0;
                    if (tL_shippingOption != null) {
                        arrayList.addAll(tL_shippingOption.prices);
                    }
                    jSONObject.put("totalPrice", pVar.e0(arrayList));
                    jSONObject.put("totalPriceStatus", "FINAL");
                    if (!TextUtils.isEmpty(pVar.M0)) {
                        jSONObject.put("countryCode", pVar.M0);
                    }
                    jSONObject.put("currencyCode", pVar.D0.invoice.currency);
                    jSONObject.put("checkoutOption", "COMPLETE_IMMEDIATE_PURCHASE");
                    put.put("transactionInfo", jSONObject);
                    put.put("merchantInfo", new JSONObject().put("merchantName", pVar.q0));
                    String jSONObject2 = put.toString();
                    t38 t38Var = new t38();
                    t38Var.r = true;
                    vye.i(jSONObject2, "paymentDataRequestJson cannot be null!");
                    t38Var.s = jSONObject2;
                    mb4 mb4Var = pVar.e;
                    mb4Var.getClass();
                    lmb b2 = mmb.b();
                    b2.a = new t29(t38Var, (byte) 25);
                    b2.c = new j94[]{nrd.a};
                    b2.b = true;
                    b2.d = (char) 23707;
                    n70.a(mb4Var.e(1, b2.a()), pVar.getParentActivity());
                    break;
                } catch (JSONException e) {
                    yc4.g(e, true);
                }
        }
    }
}
