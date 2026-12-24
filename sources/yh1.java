// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_messages_exportChatInvite;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh1 implements ph9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ yh1(ci1 ci1Var, Context context, long j, k0c k0cVar, pdb pdbVar) {
        this.d = ci1Var;
        this.c = context;
        this.b = j;
        this.e = k0cVar;
        this.f = pdbVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x01cf, code lost:
    
        if (r14.user_id < 0) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    @Override // ph9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(int i, View view) {
        long j;
        String str;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        TLObject tLObject = null;
        switch (this.a) {
            case 0:
                ci1 ci1Var = (ci1) this.d;
                Context context = this.c;
                long j2 = this.b;
                k0c k0cVar = (k0c) this.e;
                pdb pdbVar = (pdb) this.f;
                if (view instanceof b45) {
                    b45 b45Var = (b45) view;
                    TL_stories.Boost boost = b45Var.getBoost();
                    boolean z = boost.giveaway;
                    if (!z || boost.stars <= 0) {
                        boolean z2 = boost.gift;
                        if (z2 || z) {
                            j = -1;
                            break;
                        } else {
                            j = -1;
                        }
                        if (!boost.unclaimed) {
                            if (z && boost.user_id == j) {
                                i31 i31Var = new i31(pdbVar.getParentActivity(), pdbVar.getResourceProvider());
                                i31Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                i31Var.b.setText(wi6.M0(2131753290, null));
                                i31Var.b.setSingleLine(false);
                                i31Var.b.setMaxLines(2);
                                b41.g(pdbVar, i31Var, 2750).j();
                            } else if (!z2 && !z) {
                                pdbVar.presentFragment(ProfileActivity.d3(b45Var.getDialogId()));
                            }
                        }
                        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                        tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                        tL_payments_checkedGiftCode.to_id = boost.user_id;
                        tL_payments_checkedGiftCode.from_id = pk7.u1(znc.t0).A1(-ci1Var.J.id);
                        int i2 = boost.date;
                        tL_payments_checkedGiftCode.date = i2;
                        tL_payments_checkedGiftCode.via_giveaway = boost.giveaway;
                        int i3 = boost.expires - i2;
                        tL_payments_checkedGiftCode.days = i3 / 86400;
                        tL_payments_checkedGiftCode.months = (i3 / 30) / 86400;
                        if (boost.unclaimed) {
                            tL_payments_checkedGiftCode.to_id = j;
                            tL_payments_checkedGiftCode.flags = -1;
                        } else {
                            tL_payments_checkedGiftCode.boost = boost;
                        }
                        new u05(pdbVar, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                    } else {
                        fbb.j1(context, ci1Var.b, j2, boost, k0cVar);
                    }
                }
                if (view instanceof gxb) {
                    ko0.z0(pdbVar, k0cVar, j2, null);
                }
                if (view instanceof f45) {
                    ko0.z0(pdbVar, k0cVar, j2, ((f45) view).getPrepaidGiveaway());
                }
                if (((bi1) ci1Var.y.get(i)).a == 9) {
                    ci1Var.c(Boolean.valueOf(ci1Var.E == 1));
                    break;
                }
                break;
            default:
                k06 k06Var = (k06) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                kp6 kp6Var = (kp6) this.f;
                Context context2 = this.c;
                gi9 adapter = k06Var.j1.getAdapter();
                g06 g06Var = k06Var.M1;
                if (adapter == g06Var) {
                    int size = g06Var.c.size();
                    int size2 = k06Var.M1.e.e.size();
                    int size3 = k06Var.M1.e.d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) k06Var.M1.c.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) k06Var.M1.e.d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) k06Var.M1.e.e.get(((i4 - size) - size3) - 1);
                    }
                    if (k06Var.c2 != null) {
                        bm.x1(k06Var.r1.L);
                    }
                } else if (i == k06Var.N1) {
                    TLRPC.Chat M0 = pk7.u1(k06Var.a).M0(Long.valueOf(j3));
                    TLRPC.ChatFull N0 = pk7.u1(k06Var.a).N0(j3);
                    if (M0 != null) {
                        String K = bf2.K(M0, false);
                        if (!TextUtils.isEmpty(K)) {
                            str = j47.o(pk7.u1(k06Var.a).P2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                k06Var.dismiss();
                                j41.j(eVar).j();
                            }
                        }
                    }
                    if (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) {
                        if (!k06Var.o2) {
                            k06Var.o2 = true;
                            TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
                            tLMethod_messages_exportChatInvite.legacy_revoke_permanent = true;
                            tLMethod_messages_exportChatInvite.peer = pk7.u1(k06Var.a).l1(-k06Var.l2);
                            ConnectionsManager.getInstance(k06Var.a).sendRequest(tLMethod_messages_exportChatInvite, new ef5(k06Var, (byte) 3));
                        }
                        str = null;
                    } else {
                        str = tL_chatInviteExported.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= k06Var.O1 && i < k06Var.P1) {
                    tLObject = ((e06) k06Var.l1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
                    if (kp6Var == null || kp6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (k06Var.V1.h(j4) >= 0) {
                                wj5 wj5Var = (wj5) k06Var.V1.f(j4);
                                k06Var.V1.l(j4);
                                k06Var.K1.b(wj5Var);
                            } else {
                                wj5 wj5Var2 = new wj5(context2, tLObject);
                                wj5Var2.setOnClickListener(k06Var.h2);
                                k06Var.V1.k(j4, wj5Var2);
                                k06Var.K1.a(wj5Var2, true);
                            }
                        }
                        k06Var.J0(true);
                        bm.Z3(k06Var.j1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ yh1(k06 k06Var, long j, e eVar, kp6 kp6Var, Context context) {
        this.d = k06Var;
        this.b = j;
        this.e = eVar;
        this.f = kp6Var;
        this.c = context;
    }
}
