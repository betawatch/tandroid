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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh1 implements me9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ yh1(ci1 ci1Var, Context context, long j, ewb ewbVar, cab cabVar) {
        this.d = ci1Var;
        this.c = context;
        this.b = j;
        this.e = ewbVar;
        this.f = cabVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x01cf, code lost:
    
        if (r14.user_id < 0) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    @Override // me9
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
                ci1 ci1Var = (ci1) this.d;
                Context context = this.c;
                long j2 = this.b;
                ewb ewbVar = (ewb) this.e;
                cab cabVar = (cab) this.f;
                if (view instanceof b35) {
                    b35 b35Var = (b35) view;
                    TL_stories.Boost boost = b35Var.getBoost();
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
                                l31 l31Var = new l31(cabVar.getParentActivity(), cabVar.getResourceProvider());
                                l31Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                l31Var.b.setText(jh6.M0(2131753290, null));
                                l31Var.b.setSingleLine(false);
                                l31Var.b.setMaxLines(2);
                                e41.g(cabVar, l31Var, 2750).j();
                            } else if (!z2 && !z) {
                                cabVar.presentFragment(ProfileActivity.b3(b35Var.getDialogId()));
                            }
                        }
                        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                        tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                        tL_payments_checkedGiftCode.to_id = boost.user_id;
                        tL_payments_checkedGiftCode.from_id = li7.s1(djc.t0).y1(-ci1Var.J.id);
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
                        new tz4(cabVar, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                    } else {
                        t7b.j1(context, ci1Var.b, j2, boost, ewbVar);
                    }
                }
                if (view instanceof btb) {
                    mo0.y0(cabVar, ewbVar, j2, null);
                }
                if (view instanceof f35) {
                    mo0.y0(cabVar, ewbVar, j2, ((f35) view).getPrepaidGiveaway());
                }
                if (((bi1) ci1Var.y.get(i)).a == 9) {
                    ci1Var.c(Boolean.valueOf(ci1Var.E == 1));
                    break;
                }
                break;
            default:
                yy5 yy5Var = (yy5) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                vn6 vn6Var = (vn6) this.f;
                Context context2 = this.c;
                df9 adapter = yy5Var.j1.getAdapter();
                uy5 uy5Var = yy5Var.M1;
                if (adapter == uy5Var) {
                    int size = uy5Var.c.size();
                    int size2 = yy5Var.M1.e.e.size();
                    int size3 = yy5Var.M1.e.d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) yy5Var.M1.c.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) yy5Var.M1.e.d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) yy5Var.M1.e.e.get(((i4 - size) - size3) - 1);
                    }
                    if (yy5Var.c2 != null) {
                        am.w1(yy5Var.r1.L);
                    }
                } else if (i == yy5Var.N1) {
                    TLRPC.Chat M0 = li7.s1(yy5Var.a).M0(Long.valueOf(j3));
                    TLRPC.ChatFull N0 = li7.s1(yy5Var.a).N0(j3);
                    if (M0 != null) {
                        String K = ve2.K(M0, false);
                        if (!TextUtils.isEmpty(K)) {
                            str = xz6.o(li7.s1(yy5Var.a).P2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                yy5Var.dismiss();
                                m41.j(eVar).j();
                            }
                        }
                    }
                    if (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) {
                        if (!yy5Var.o2) {
                            yy5Var.o2 = true;
                            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                            tL_messages_exportChatInvite.legacy_revoke_permanent = true;
                            tL_messages_exportChatInvite.peer = li7.s1(yy5Var.a).j1(-yy5Var.l2);
                            ConnectionsManager.getInstance(yy5Var.a).sendRequest(tL_messages_exportChatInvite, new z65(yy5Var, (byte) 5));
                        }
                        str = null;
                    } else {
                        str = tL_chatInviteExported.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= yy5Var.O1 && i < yy5Var.P1) {
                    tLObject = ((ry5) yy5Var.l1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
                    if (vn6Var == null || vn6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (yy5Var.V1.h(j4) >= 0) {
                                li5 li5Var = (li5) yy5Var.V1.f(j4);
                                yy5Var.V1.l(j4);
                                yy5Var.K1.b(li5Var);
                            } else {
                                li5 li5Var2 = new li5(context2, tLObject);
                                li5Var2.setOnClickListener(yy5Var.h2);
                                yy5Var.V1.k(j4, li5Var2);
                                yy5Var.K1.a(li5Var2, true);
                            }
                        }
                        yy5Var.I0(true);
                        am.Y3(yy5Var.j1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ yh1(yy5 yy5Var, long j, e eVar, vn6 vn6Var, Context context) {
        this.d = yy5Var;
        this.b = j;
        this.e = eVar;
        this.f = vn6Var;
        this.c = context;
    }
}
