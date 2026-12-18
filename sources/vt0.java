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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt0 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ vt0(iu0 iu0Var, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, o oVar, int i, long j, yv0 yv0Var) {
        this.d = iu0Var;
        this.e = tL_messages_preparedInlineMessage;
        this.f = oVar;
        this.c = i;
        this.b = j;
        this.h = yv0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        yv0 yv0Var;
        byte b = this.a;
        int i = 0;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                final iu0 iu0Var = (iu0) callback;
                final TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage = (TLRPC.TL_messages_preparedInlineMessage) obj3;
                final o oVar = (o) obj2;
                yv0 yv0Var2 = (yv0) obj;
                final e S = LaunchActivity.S();
                if (S != null) {
                    iu0Var.V1 = true;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 1);
                    if (!tL_messages_preparedInlineMessage.peer_types.isEmpty()) {
                        bundle.putBoolean("allowGroups", false);
                        bundle.putBoolean("allowMegagroups", false);
                        bundle.putBoolean("allowLegacyGroups", false);
                        bundle.putBoolean("allowUsers", false);
                        bundle.putBoolean("allowChannels", false);
                        bundle.putBoolean("allowBots", false);
                        ArrayList<TLRPC.InlineQueryPeerType> arrayList = tL_messages_preparedInlineMessage.peer_types;
                        int size = arrayList.size();
                        while (i < size) {
                            TLRPC.InlineQueryPeerType inlineQueryPeerType = arrayList.get(i);
                            int i2 = i + 1;
                            TLRPC.InlineQueryPeerType inlineQueryPeerType2 = inlineQueryPeerType;
                            if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypePM) {
                                bundle.putBoolean("allowUsers", true);
                                yv0Var = yv0Var2;
                            } else {
                                yv0Var = yv0Var2;
                                if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeBotPM) {
                                    bundle.putBoolean("allowBots", true);
                                } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeBroadcast) {
                                    bundle.putBoolean("allowChannels", true);
                                } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeChat) {
                                    bundle.putBoolean("allowLegacyGroups", true);
                                } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeMegagroup) {
                                    bundle.putBoolean("allowMegagroups", true);
                                }
                            }
                            yv0Var2 = yv0Var;
                            i = i2;
                        }
                    }
                    gu0 gu0Var = new gu0(iu0Var, bundle, oVar);
                    final int i3 = this.c;
                    final long j = this.b;
                    gu0Var.H2 = new vo3() { // from class: wt0
                        @Override // vo3
                        public final boolean I() {
                            return false;
                        }

                        @Override // vo3
                        public final boolean t(bp3 bp3Var, ArrayList arrayList2, CharSequence charSequence, boolean z, boolean z2, int i4, int i5, lic licVar) {
                            TLRPC.TL_forumTopic f;
                            TLRPC.Message message;
                            ArrayList arrayList3 = new ArrayList();
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (true) {
                                r5 = null;
                                r5 = null;
                                ug7 ug7Var = null;
                                if (i6 >= size2) {
                                    break;
                                }
                                Object obj4 = arrayList2.get(i6);
                                i6++;
                                rr7 rr7Var = (rr7) obj4;
                                long j2 = rr7Var.a;
                                long j3 = rr7Var.b;
                                if (!gl3.B(j2)) {
                                    int i7 = i3;
                                    if (j3 != 0 && (f = ep7.s1(i7).m4.f(-j2, j3)) != null && (message = f.topicStartMessage) != null) {
                                        ug7Var = new ug7(i7, message, false, false);
                                        ug7Var.p = true;
                                    }
                                    ug7 ug7Var2 = ug7Var;
                                    HashMap hashMap = new HashMap();
                                    TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage2 = tL_messages_preparedInlineMessage;
                                    hashMap.put("query_id", String.valueOf(tL_messages_preparedInlineMessage2.query_id));
                                    hashMap.put("id", String.valueOf(tL_messages_preparedInlineMessage2.result.id));
                                    hashMap.put("bot", String.valueOf(j));
                                    noa.R(i4, j2, 0L, 0L, k5.a(i7), null, ug7Var2, ug7Var2, null, hashMap, tL_messages_preparedInlineMessage2.result, null, S, z2);
                                    if (charSequence != null) {
                                        noa.B(i7).q0(loa.b(charSequence.toString(), j2, ug7Var2, ug7Var2, null, true, null, null, null, true, 0, 0, null, false));
                                    }
                                    arrayList3.add(Long.valueOf(j2));
                                }
                            }
                            iu0 iu0Var2 = iu0.this;
                            if (!iu0Var2.W1) {
                                iu0Var2.W1 = true;
                                oVar.a(arrayList3.size() <= 0 ? "USER_DECLINED" : null, arrayList3);
                            }
                            if (licVar == null) {
                                bp3Var.finishFragment();
                                return true;
                            }
                            licVar.finishFragment();
                            bp3Var.removeSelfFromStack();
                            return true;
                        }

                        @Override // vo3
                        public final boolean v(bp3 bp3Var) {
                            return false;
                        }
                    };
                    S.presentFragment(gu0Var);
                    iu0Var.dismiss();
                    yv0Var2.run();
                    break;
                }
                break;
            default:
                dt6 dt6Var = (dt6) callback;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                f71 f71Var = dt6Var.b;
                if (!f71Var.U) {
                    f71Var.setLoading(true);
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
                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                    tL_payments_getPaymentForm.invoice = tL_inputInvoicePremiumAuthCode;
                    JSONObject u = ty0.u(null, false);
                    if (u != null) {
                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                        tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                        tL_dataJSON.data = u.toString();
                        tL_payments_getPaymentForm.flags |= 1;
                    }
                    dt6Var.w.getConnectionsManager().sendRequest(tL_payments_getPaymentForm, new sh5(dt6Var, tL_inputInvoicePremiumAuthCode, tL_inputStorePaymentAuthCode, (byte) 10), 74);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vt0(dt6 dt6Var, String str, long j, String str2, String str3, int i) {
        this.d = dt6Var;
        this.e = str;
        this.b = j;
        this.f = str2;
        this.h = str3;
        this.c = i;
    }
}
