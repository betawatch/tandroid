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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xt0 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ xt0(du0 du0Var, xcd xcdVar, p pVar, int i, long j, sv0 sv0Var) {
        this.d = du0Var;
        this.e = xcdVar;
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
                final xcd xcdVar = (xcd) obj3;
                final p pVar = (p) obj2;
                sv0 sv0Var2 = (sv0) obj;
                final e T = LaunchActivity.T();
                if (T != null) {
                    du0Var.V1 = true;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 1);
                    if (!xcdVar.peer_types.isEmpty()) {
                        bundle.putBoolean("allowGroups", false);
                        bundle.putBoolean("allowMegagroups", false);
                        bundle.putBoolean("allowLegacyGroups", false);
                        bundle.putBoolean("allowUsers", false);
                        bundle.putBoolean("allowChannels", false);
                        bundle.putBoolean("allowBots", false);
                        ArrayList<p1c> arrayList = xcdVar.peer_types;
                        int size = arrayList.size();
                        while (i < size) {
                            p1c p1cVar = arrayList.get(i);
                            int i2 = i + 1;
                            p1c p1cVar2 = p1cVar;
                            if (p1cVar2 == p1c.e) {
                                bundle.putBoolean("allowUsers", true);
                                sv0Var = sv0Var2;
                            } else {
                                sv0Var = sv0Var2;
                                if (p1cVar2 == p1c.a) {
                                    bundle.putBoolean("allowBots", true);
                                } else if (p1cVar2 == p1c.b) {
                                    bundle.putBoolean("allowChannels", true);
                                } else if (p1cVar2 == p1c.c) {
                                    bundle.putBoolean("allowLegacyGroups", true);
                                } else if (p1cVar2 == p1c.d) {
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
                    bu0Var.H2 = new tm3() { // from class: st0
                        @Override // tm3
                        public final boolean K() {
                            return false;
                        }

                        @Override // tm3
                        public final boolean t(zm3 zm3Var, ArrayList arrayList2, CharSequence charSequence, boolean z, boolean z2, int i4, int i5, uue uueVar) {
                            TLRPC.TL_forumTopic g;
                            TLRPC.Message message;
                            ArrayList arrayList3 = new ArrayList();
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (true) {
                                r5 = null;
                                r5 = null;
                                xa7 xa7Var = null;
                                if (i6 >= size2) {
                                    break;
                                }
                                Object obj4 = arrayList2.get(i6);
                                i6++;
                                wl7 wl7Var = (wl7) obj4;
                                long j2 = wl7Var.a;
                                long j3 = wl7Var.b;
                                if (!fj3.B(j2)) {
                                    int i7 = i3;
                                    if (j3 != 0 && (g = gj7.w1(i7).m4.g(-j2, j3)) != null && (message = g.topicStartMessage) != null) {
                                        xa7Var = new xa7(i7, message, false, false);
                                        xa7Var.p = true;
                                    }
                                    xa7 xa7Var2 = xa7Var;
                                    HashMap hashMap = new HashMap();
                                    xcd xcdVar2 = xcdVar;
                                    hashMap.put("query_id", String.valueOf(xcdVar2.query_id));
                                    hashMap.put("id", String.valueOf(xcdVar2.result.id));
                                    hashMap.put("bot", String.valueOf(j));
                                    vfa.R(i4, j2, 0L, 0L, j5.a(i7), null, xa7Var2, xa7Var2, null, xcdVar2.result, hashMap, null, T, z2);
                                    if (charSequence != null) {
                                        vfa.B(i7).q0(tfa.c(charSequence.toString(), j2, xa7Var2, xa7Var2, null, true, null, null, null, true, 0, 0, null, false));
                                    }
                                    arrayList3.add(Long.valueOf(j2));
                                }
                            }
                            du0 du0Var2 = du0.this;
                            if (!du0Var2.W1) {
                                du0Var2.W1 = true;
                                pVar.a(arrayList3.size() <= 0 ? "USER_DECLINED" : null, arrayList3);
                            }
                            if (uueVar == null) {
                                zm3Var.finishFragment();
                                return true;
                            }
                            uueVar.finishFragment();
                            zm3Var.removeSelfFromStack();
                            return true;
                        }

                        @Override // tm3
                        public final boolean w(zm3 zm3Var) {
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
                zn6 zn6Var = (zn6) callback;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                v61 v61Var = zn6Var.b;
                if (!v61Var.U) {
                    v61Var.setLoading(true);
                    n8c n8cVar = new n8c();
                    n8cVar.currency = str;
                    n8cVar.amount = this.b;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "";
                    }
                    n8cVar.phone_code_hash = str2;
                    n8cVar.phone_number = str3;
                    n8cVar.premium_days = this.c;
                    o4c o4cVar = new o4c();
                    o4cVar.purpose = n8cVar;
                    q5e q5eVar = new q5e();
                    q5eVar.invoice = o4cVar;
                    JSONObject u = ny0.u(null, false);
                    if (u != null) {
                        vxb vxbVar = new vxb();
                        q5eVar.theme_params = vxbVar;
                        vxbVar.data = u.toString();
                    }
                    zn6Var.w.getConnectionsManager().sendRequest(q5eVar, new me5(zn6Var, o4cVar, n8cVar, (byte) 10), 74);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xt0(zn6 zn6Var, String str, long j, String str2, String str3, int i) {
        this.d = zn6Var;
        this.e = str;
        this.b = j;
        this.f = str2;
        this.h = str3;
        this.c = i;
    }
}
