// default package

import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vu0 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ vu0(dv0 dv0Var, pmc pmcVar, o oVar, int i, long j, sw0 sw0Var) {
        this.d = dv0Var;
        this.e = pmcVar;
        this.f = oVar;
        this.c = i;
        this.b = j;
        this.h = sw0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        sw0 sw0Var;
        byte b = this.a;
        int i = 0;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                final dv0 dv0Var = (dv0) callback;
                final pmc pmcVar = (pmc) obj3;
                final o oVar = (o) obj2;
                sw0 sw0Var2 = (sw0) obj;
                final e T = LaunchActivity.T();
                if (T != null) {
                    dv0Var.V1 = true;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 1);
                    if (!pmcVar.peer_types.isEmpty()) {
                        bundle.putBoolean("allowGroups", false);
                        bundle.putBoolean("allowMegagroups", false);
                        bundle.putBoolean("allowLegacyGroups", false);
                        bundle.putBoolean("allowUsers", false);
                        bundle.putBoolean("allowChannels", false);
                        bundle.putBoolean("allowBots", false);
                        ArrayList<p3c> arrayList = pmcVar.peer_types;
                        int size = arrayList.size();
                        while (i < size) {
                            p3c p3cVar = arrayList.get(i);
                            int i2 = i + 1;
                            p3c p3cVar2 = p3cVar;
                            if (p3cVar2 == p3c.e) {
                                bundle.putBoolean("allowUsers", true);
                                sw0Var = sw0Var2;
                            } else {
                                sw0Var = sw0Var2;
                                if (p3cVar2 == p3c.a) {
                                    bundle.putBoolean("allowBots", true);
                                } else if (p3cVar2 == p3c.b) {
                                    bundle.putBoolean("allowChannels", true);
                                } else if (p3cVar2 == p3c.c) {
                                    bundle.putBoolean("allowLegacyGroups", true);
                                } else if (p3cVar2 == p3c.d) {
                                    bundle.putBoolean("allowMegagroups", true);
                                }
                            }
                            sw0Var2 = sw0Var;
                            i = i2;
                        }
                    }
                    bv0 bv0Var = new bv0(dv0Var, bundle, oVar);
                    final int i3 = this.c;
                    final long j = this.b;
                    bv0Var.H2 = new tp3() { // from class: qu0
                        @Override // tp3
                        public final boolean I() {
                            return false;
                        }

                        @Override // tp3
                        public final boolean s(zp3 zp3Var, ArrayList arrayList2, CharSequence charSequence, boolean z, boolean z2, int i4, int i5, u3e u3eVar) {
                            TLRPC.TL_forumTopic g;
                            TLRPC.Message message;
                            ArrayList arrayList3 = new ArrayList();
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (true) {
                                r5 = null;
                                r5 = null;
                                vh7 vh7Var = null;
                                if (i6 >= size2) {
                                    break;
                                }
                                Object obj4 = arrayList2.get(i6);
                                i6++;
                                zs7 zs7Var = (zs7) obj4;
                                long j2 = zs7Var.a;
                                long j3 = zs7Var.b;
                                if (!dm3.B(j2)) {
                                    int i7 = i3;
                                    if (j3 != 0 && (g = kq7.w1(i7).m4.g(-j2, j3)) != null && (message = g.topicStartMessage) != null) {
                                        vh7Var = new vh7(i7, message, false, false);
                                        vh7Var.p = true;
                                    }
                                    vh7 vh7Var2 = vh7Var;
                                    HashMap hashMap = new HashMap();
                                    pmc pmcVar2 = pmcVar;
                                    hashMap.put("query_id", String.valueOf(pmcVar2.query_id));
                                    hashMap.put("id", String.valueOf(pmcVar2.result.id));
                                    hashMap.put("bot", String.valueOf(j));
                                    wpa.R(i4, j2, 0L, 0L, k5.a(i7), null, vh7Var2, vh7Var2, null, hashMap, pmcVar2.result, null, T, z2);
                                    if (charSequence != null) {
                                        wpa.B(i7).q0(upa.b(charSequence.toString(), j2, vh7Var2, vh7Var2, null, true, null, null, null, true, 0, 0, null, false));
                                    }
                                    arrayList3.add(Long.valueOf(j2));
                                }
                            }
                            dv0 dv0Var2 = dv0.this;
                            if (!dv0Var2.W1) {
                                dv0Var2.W1 = true;
                                oVar.a(arrayList3.size() <= 0 ? "USER_DECLINED" : null, arrayList3);
                            }
                            if (u3eVar == null) {
                                zp3Var.finishFragment();
                                return true;
                            }
                            u3eVar.finishFragment();
                            zp3Var.removeSelfFromStack();
                            return true;
                        }

                        @Override // tp3
                        public final boolean w(zp3 zp3Var) {
                            return false;
                        }
                    };
                    T.presentFragment(bv0Var);
                    dv0Var.dismiss();
                    sw0Var2.run();
                    break;
                }
                break;
            default:
                hu6 hu6Var = (hu6) callback;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                z71 z71Var = hu6Var.b;
                if (!z71Var.U) {
                    z71Var.setLoading(true);
                    TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = new TLRPC.TL_inputStorePaymentAuthCode();
                    tL_inputStorePaymentAuthCode.currency = str;
                    tL_inputStorePaymentAuthCode.amount = this.b;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "";
                    }
                    tL_inputStorePaymentAuthCode.phone_code_hash = str2;
                    tL_inputStorePaymentAuthCode.phone_number = str3;
                    tL_inputStorePaymentAuthCode.premium_days = this.c;
                    TLRPC.TL_inputInvoicePremiumAuthCode tL_inputInvoicePremiumAuthCode = new TLRPC.TL_inputInvoicePremiumAuthCode();
                    tL_inputInvoicePremiumAuthCode.purpose = tL_inputStorePaymentAuthCode;
                    sdd sddVar = new sdd();
                    sddVar.invoice = tL_inputInvoicePremiumAuthCode;
                    JSONObject u = nz0.u(null, false);
                    if (u != null) {
                        l2c l2cVar = new l2c();
                        sddVar.theme_params = l2cVar;
                        l2cVar.data = u.toString();
                    }
                    hu6Var.w.getConnectionsManager().sendRequest(sddVar, new qi5(hu6Var, tL_inputInvoicePremiumAuthCode, tL_inputStorePaymentAuthCode, (byte) 10), 74);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vu0(hu6 hu6Var, String str, long j, String str2, String str3, int i) {
        this.d = hu6Var;
        this.e = str;
        this.b = j;
        this.f = str2;
        this.h = str3;
        this.c = i;
    }
}
