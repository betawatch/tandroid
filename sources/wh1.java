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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh1 implements qd9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ wh1(ai1 ai1Var, Context context, long j, nvb nvbVar, l9b l9bVar) {
        this.d = ai1Var;
        this.c = context;
        this.b = j;
        this.e = nvbVar;
        this.f = l9bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x01cf, code lost:
    
        if (r14.user_id < 0) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    @Override // qd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, View view) {
        long j;
        String str;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        TLObject tLObject = null;
        switch (this.a) {
            case 0:
                ai1 ai1Var = (ai1) this.d;
                Context context = this.c;
                long j2 = this.b;
                nvb nvbVar = (nvb) this.e;
                l9b l9bVar = (l9b) this.f;
                if (view instanceof x15) {
                    x15 x15Var = (x15) view;
                    TL_stories.Boost boost = x15Var.getBoost();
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
                                g31 g31Var = new g31(l9bVar.getParentActivity(), l9bVar.getResourceProvider());
                                g31Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                g31Var.b.setText(fg6.M0(2131753289, null));
                                g31Var.b.setSingleLine(false);
                                g31Var.b.setMaxLines(2);
                                z31.g(l9bVar, g31Var, 2750).j();
                            } else if (!z2 && !z) {
                                l9bVar.presentFragment(ProfileActivity.a3(x15Var.getDialogId()));
                            }
                        }
                        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                        tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                        tL_payments_checkedGiftCode.to_id = boost.user_id;
                        tL_payments_checkedGiftCode.from_id = qh7.s1(uic.t0).y1(-ai1Var.J.id);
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
                        new rz4(l9bVar, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                    } else {
                        c7b.i1(context, ai1Var.b, j2, boost, nvbVar);
                    }
                }
                if (view instanceof ksb) {
                    go0.y0(l9bVar, nvbVar, j2, null);
                }
                if (view instanceof a25) {
                    go0.y0(l9bVar, nvbVar, j2, ((a25) view).getPrepaidGiveaway());
                }
                if (((zh1) ai1Var.y.get(i)).a == 9) {
                    ai1Var.c(Boolean.valueOf(ai1Var.E == 1));
                    break;
                }
                break;
            default:
                vx5 vx5Var = (vx5) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                qm6 qm6Var = (qm6) this.f;
                Context context2 = this.c;
                ie9 adapter = vx5Var.j1.getAdapter();
                rx5 rx5Var = vx5Var.M1;
                if (adapter == rx5Var) {
                    int size = rx5Var.c.size();
                    int size2 = vx5Var.M1.e.e.size();
                    int size3 = vx5Var.M1.e.d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) vx5Var.M1.c.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) vx5Var.M1.e.d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) vx5Var.M1.e.e.get(((i4 - size) - size3) - 1);
                    }
                    if (vx5Var.c2 != null) {
                        ul.v1(vx5Var.r1.L);
                    }
                } else if (i == vx5Var.N1) {
                    TLRPC.Chat M0 = qh7.s1(vx5Var.a).M0(Long.valueOf(j3));
                    TLRPC.ChatFull N0 = qh7.s1(vx5Var.a).N0(j3);
                    if (M0 != null) {
                        String K = se2.K(M0, false);
                        if (!TextUtils.isEmpty(K)) {
                            str = ez6.o(qh7.s1(vx5Var.a).P2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                vx5Var.dismiss();
                                h41.j(eVar).j();
                            }
                        }
                    }
                    if (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) {
                        if (!vx5Var.o2) {
                            vx5Var.o2 = true;
                            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                            tL_messages_exportChatInvite.legacy_revoke_permanent = true;
                            tL_messages_exportChatInvite.peer = qh7.s1(vx5Var.a).j1(-vx5Var.l2);
                            ConnectionsManager.getInstance(vx5Var.a).sendRequest(tL_messages_exportChatInvite, new v55(vx5Var, (byte) 5));
                        }
                        str = null;
                    } else {
                        str = tL_chatInviteExported.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= vx5Var.O1 && i < vx5Var.P1) {
                    tLObject = ((px5) vx5Var.l1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
                    if (qm6Var == null || qm6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (vx5Var.V1.h(j4) >= 0) {
                                ih5 ih5Var = (ih5) vx5Var.V1.f(j4);
                                vx5Var.V1.l(j4);
                                vx5Var.K1.b(ih5Var);
                            } else {
                                ih5 ih5Var2 = new ih5(context2, tLObject);
                                ih5Var2.setOnClickListener(vx5Var.h2);
                                vx5Var.V1.k(j4, ih5Var2);
                                vx5Var.K1.a(ih5Var2, true);
                            }
                        }
                        vx5Var.I0(true);
                        ul.X3(vx5Var.j1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ wh1(vx5 vx5Var, long j, e eVar, qm6 qm6Var, Context context) {
        this.d = vx5Var;
        this.b = j;
        this.e = eVar;
        this.f = qm6Var;
        this.c = context;
    }
}
