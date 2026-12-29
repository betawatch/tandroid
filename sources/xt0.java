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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xt0 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ xt0(du0 du0Var, qfd qfdVar, p pVar, int i, long j, sv0 sv0Var) {
        this.d = du0Var;
        this.e = qfdVar;
        this.f = pVar;
        this.c = i;
        this.b = j;
        this.h = sv0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        sv0 sv0Var;
        byte b = this.a;
        int i = 0;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                final du0 du0Var = (du0) callback;
                final qfd qfdVar = (qfd) obj3;
                final p pVar = (p) obj2;
                sv0 sv0Var2 = (sv0) obj;
                final e T = LaunchActivity.T();
                if (T != null) {
                    du0Var.V1 = true;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 1);
                    if (!qfdVar.peer_types.isEmpty()) {
                        bundle.putBoolean("allowGroups", false);
                        bundle.putBoolean("allowMegagroups", false);
                        bundle.putBoolean("allowLegacyGroups", false);
                        bundle.putBoolean("allowUsers", false);
                        bundle.putBoolean("allowChannels", false);
                        bundle.putBoolean("allowBots", false);
                        ArrayList<g4c> arrayList = qfdVar.peer_types;
                        int size = arrayList.size();
                        while (i < size) {
                            g4c g4cVar = arrayList.get(i);
                            int i2 = i + 1;
                            g4c g4cVar2 = g4cVar;
                            if (g4cVar2 == g4c.e) {
                                bundle.putBoolean("allowUsers", true);
                                sv0Var = sv0Var2;
                            } else {
                                sv0Var = sv0Var2;
                                if (g4cVar2 == g4c.a) {
                                    bundle.putBoolean("allowBots", true);
                                } else if (g4cVar2 == g4c.b) {
                                    bundle.putBoolean("allowChannels", true);
                                } else if (g4cVar2 == g4c.c) {
                                    bundle.putBoolean("allowLegacyGroups", true);
                                } else if (g4cVar2 == g4c.d) {
                                    bundle.putBoolean("allowMegagroups", true);
                                }
                            }
                            sv0Var2 = sv0Var;
                            i = i2;
                        }
                    }
                    bu0 bu0Var = new bu0(du0Var, bundle, pVar);
                    final int i3 = this.c;
                    final long j = this.b;
                    bu0Var.H2 = new um3() { // from class: st0
                        @Override // um3
                        public final boolean K() {
                            return false;
                        }

                        @Override // um3
                        public final boolean t(an3 an3Var, ArrayList arrayList2, CharSequence charSequence, boolean z, boolean z2, int i4, int i5, xxe xxeVar) {
                            TLRPC.TL_forumTopic g;
                            TLRPC.Message message;
                            ArrayList arrayList3 = new ArrayList();
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (true) {
                                r5 = null;
                                r5 = null;
                                dc7 dc7Var = null;
                                if (i6 >= size2) {
                                    break;
                                }
                                Object obj4 = arrayList2.get(i6);
                                i6++;
                                bn7 bn7Var = (bn7) obj4;
                                long j2 = bn7Var.a;
                                long j3 = bn7Var.b;
                                if (!gj3.B(j2)) {
                                    int i7 = i3;
                                    if (j3 != 0 && (g = mk7.w1(i7).m4.g(-j2, j3)) != null && (message = g.topicStartMessage) != null) {
                                        dc7Var = new dc7(i7, message, false, false);
                                        dc7Var.p = true;
                                    }
                                    dc7 dc7Var2 = dc7Var;
                                    HashMap hashMap = new HashMap();
                                    qfd qfdVar2 = qfdVar;
                                    hashMap.put("query_id", String.valueOf(qfdVar2.query_id));
                                    hashMap.put("id", String.valueOf(qfdVar2.result.id));
                                    hashMap.put("bot", String.valueOf(j));
                                    oha.R(i4, j2, 0L, 0L, j5.a(i7), null, dc7Var2, dc7Var2, null, qfdVar2.result, hashMap, null, T, z2);
                                    if (charSequence != null) {
                                        oha.B(i7).q0(mha.c(charSequence.toString(), j2, dc7Var2, dc7Var2, null, true, null, null, null, true, 0, 0, null, false));
                                    }
                                    arrayList3.add(Long.valueOf(j2));
                                }
                            }
                            du0 du0Var2 = du0.this;
                            if (!du0Var2.W1) {
                                du0Var2.W1 = true;
                                pVar.a(arrayList3.size() <= 0 ? "USER_DECLINED" : null, arrayList3);
                            }
                            if (xxeVar == null) {
                                an3Var.finishFragment();
                                return true;
                            }
                            xxeVar.finishFragment();
                            an3Var.removeSelfFromStack();
                            return true;
                        }

                        @Override // um3
                        public final boolean w(an3 an3Var) {
                            return false;
                        }
                    };
                    T.presentFragment(bu0Var);
                    du0Var.dismiss();
                    sv0Var2.run();
                    break;
                }
                break;
            default:
                uo6 uo6Var = (uo6) callback;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                w61 w61Var = uo6Var.b;
                if (!w61Var.U) {
                    w61Var.setLoading(true);
                    ebc ebcVar = new ebc();
                    ebcVar.currency = str;
                    ebcVar.amount = this.b;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "";
                    }
                    ebcVar.phone_code_hash = str2;
                    ebcVar.phone_number = str3;
                    ebcVar.premium_days = this.c;
                    f7c f7cVar = new f7c();
                    f7cVar.purpose = ebcVar;
                    n8e n8eVar = new n8e();
                    n8eVar.invoice = f7cVar;
                    JSONObject u = ny0.u(null, false);
                    if (u != null) {
                        d0c d0cVar = new d0c();
                        n8eVar.theme_params = d0cVar;
                        d0cVar.data = u.toString();
                    }
                    uo6Var.w.getConnectionsManager().sendRequest(n8eVar, new oe5(uo6Var, f7cVar, ebcVar, (byte) 10), 74);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xt0(uo6 uo6Var, String str, long j, String str2, String str3, int i) {
        this.d = uo6Var;
        this.e = str;
        this.b = j;
        this.f = str2;
        this.h = str3;
        this.c = i;
    }
}
