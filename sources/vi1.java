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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vi1 implements pm9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vi1(zi1 zi1Var, Context context, long j, f6c f6cVar, njb njbVar) {
        this.d = zi1Var;
        this.c = context;
        this.b = j;
        this.e = f6cVar;
        this.f = njbVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x01cf, code lost:
    
        if (r14.user_id < 0) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    @Override // pm9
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
                zi1 zi1Var = (zi1) this.d;
                Context context = this.c;
                long j2 = this.b;
                f6c f6cVar = (f6c) this.e;
                njb njbVar = (njb) this.f;
                if (view instanceof v75) {
                    v75 v75Var = (v75) view;
                    TL_stories.Boost boost = v75Var.getBoost();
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
                                d41 d41Var = new d41(njbVar.getParentActivity(), njbVar.getResourceProvider());
                                d41Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                d41Var.b.setText(on6.M0(2131753290, null));
                                d41Var.b.setSingleLine(false);
                                d41Var.b.setMaxLines(2);
                                w41.g(njbVar, d41Var, 2750).j();
                            } else if (!z2 && !z) {
                                njbVar.presentFragment(ProfileActivity.i3(v75Var.getDialogId()));
                            }
                        }
                        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                        tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                        tL_payments_checkedGiftCode.to_id = boost.user_id;
                        tL_payments_checkedGiftCode.from_id = ep7.s1(ztc.w0).y1(-zi1Var.M.id);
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
                        new p45(njbVar, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                    } else {
                        fhb.q1(context, zi1Var.b, j2, boost, f6cVar);
                    }
                }
                if (view instanceof b3c) {
                    cp0.x0(njbVar, f6cVar, j2, null);
                }
                if (view instanceof y75) {
                    cp0.x0(njbVar, f6cVar, j2, ((y75) view).getPrepaidGiveaway());
                }
                if (((yi1) zi1Var.y.get(i)).a == 9) {
                    zi1Var.c(Boolean.valueOf(zi1Var.H == 1));
                    break;
                }
                break;
            default:
                c56 c56Var = (c56) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                cu6 cu6Var = (cu6) this.f;
                Context context2 = this.c;
                gn9 adapter = c56Var.m1.getAdapter();
                y46 y46Var = c56Var.P1;
                if (adapter == y46Var) {
                    int size = y46Var.c.size();
                    int size2 = c56Var.P1.e.e.size();
                    int size3 = c56Var.P1.e.d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) c56Var.P1.c.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) c56Var.P1.e.d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) c56Var.P1.e.e.get(((i4 - size) - size3) - 1);
                    }
                    if (c56Var.f2 != null) {
                        cm.w1(c56Var.u1.O);
                    }
                } else if (i == c56Var.Q1) {
                    TLRPC.Chat M0 = ep7.s1(c56Var.a).M0(Long.valueOf(j3));
                    TLRPC.ChatFull N0 = ep7.s1(c56Var.a).N0(j3);
                    if (M0 != null) {
                        String K = dg2.K(M0, false);
                        if (!TextUtils.isEmpty(K)) {
                            str = ny6.o(ep7.s1(c56Var.a).S2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                c56Var.dismiss();
                                d51.j(eVar).j();
                            }
                        }
                    }
                    if (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) {
                        if (!c56Var.r2) {
                            c56Var.r2 = true;
                            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                            tL_messages_exportChatInvite.legacy_revoke_permanent = true;
                            tL_messages_exportChatInvite.peer = ep7.s1(c56Var.a).j1(-c56Var.o2);
                            ConnectionsManager.getInstance(c56Var.a).sendRequest(tL_messages_exportChatInvite, new ic5(c56Var, (byte) 5));
                        }
                        str = null;
                    } else {
                        str = tL_chatInviteExported.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= c56Var.R1 && i < c56Var.S1) {
                    tLObject = ((w46) c56Var.o1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
                    if (cu6Var == null || cu6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (c56Var.Y1.h(j4) >= 0) {
                                eo5 eo5Var = (eo5) c56Var.Y1.f(j4);
                                c56Var.Y1.l(j4);
                                c56Var.N1.b(eo5Var);
                            } else {
                                eo5 eo5Var2 = new eo5(context2, tLObject);
                                eo5Var2.setOnClickListener(c56Var.k2);
                                c56Var.Y1.k(j4, eo5Var2);
                                c56Var.N1.a(eo5Var2, true);
                            }
                        }
                        c56Var.I0(true);
                        cm.Y3(c56Var.m1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ vi1(c56 c56Var, long j, e eVar, cu6 cu6Var, Context context) {
        this.d = c56Var;
        this.b = j;
        this.e = eVar;
        this.f = cu6Var;
        this.c = context;
    }
}
