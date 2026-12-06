// default package

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wp1 implements td, rd9, e05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ ut7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ wp1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (ut7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override // e05
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        m2b m2bVar = (m2b) this.c;
        f05 f05Var = (f05) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        dk dkVar = (dk) this.f;
        m2bVar.getClass();
        if (f05Var.B1) {
            return;
        }
        m2bVar.b2.setLoading(true);
        f05Var.A0(true);
        x4b u = x4b.u(m2bVar.a, dkVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new eza(m2bVar, f05Var, dkVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x036e  */
    @Override // rd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final oqa oqaVar = (oqa) this.c;
        qna qnaVar = (qna) this.d;
        final Context context = (Context) this.e;
        nvb nvbVar = (nvb) this.f;
        apa apaVar = oqaVar.T;
        zpa zpaVar = oqaVar.U;
        aqa aqaVar = oqaVar.V;
        bpa bpaVar = oqaVar.d0;
        e eVar = oqaVar.y1;
        int i2 = qnaVar.F;
        if (i2 == 7) {
            if (view instanceof ric) {
                int intValue = !bpaVar.e.isEmpty() ? ((Integer) bpaVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = bpaVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= bpaVar.d.participants.participants.size()) {
                    return;
                }
                oqaVar.S0(chatParticipant, false, view);
                return;
            }
            ie9 adapter = qnaVar.h.getAdapter();
            hpa hpaVar = oqaVar.m0;
            if (adapter == hpaVar) {
                TLObject E = hpaVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = k97.C1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(ez6.k(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof zn6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{oqaVar.S.F()});
                gh5 gh5Var = new gh5(bundle);
                gh5Var.Z = new yna(oqaVar);
                eVar.presentFragment(gh5Var);
                return;
            }
            if (view instanceof c29) {
                TLRPC.Chat chat = ((c29) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new gw1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = l7c.s1;
                        eVar.presentFragment(l7c.F0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof hma)) {
            oqaVar.Q0(i, view, ((hma) view).getMessage(), qnaVar.F);
            return;
        }
        if (i2 == 3 && (view instanceof kma)) {
            oqaVar.Q0(i, view, ((kma) view).getMessage(), qnaVar.F);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof cma)) {
            oqaVar.Q0(i, view, ((cma) view).getMessage(), qnaVar.F);
            return;
        }
        if (i2 == 5 && (view instanceof xy2)) {
            oqaVar.Q0(i, view, (k97) ((xy2) view).getParentObject(), qnaVar.F);
            return;
        }
        if (i2 == 0 && (view instanceof sqa)) {
            final sqa sqaVar = (sqa) view;
            k97 messageObject = sqaVar.getMessageObject();
            if (messageObject != null && messageObject.p4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final qh7 s1 = qh7.s1(currentAccount);
                    final wd wdVar = new wd(3, null, context);
                    wdVar.t(200L);
                    s1.R0(new mkc() { // from class: bna
                        @Override // mkc
                        public final void a(Object obj) {
                            oqa oqaVar2 = oqa.this;
                            wd wdVar2 = wdVar;
                            final qh7 qh7Var = s1;
                            final Context context2 = context;
                            final sqa sqaVar2 = sqaVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                            wdVar2.d(200L);
                            final boolean z2 = qh7Var.n4.l.f && !TextUtils.isEmpty(qh7Var.n4.a3.f);
                            boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                                e eVar2 = oqaVar2.y1;
                                ni2 ni2Var = new ni2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                ni2Var.setBackground(svb.M0(false));
                                ni2Var.e(fg6.M0(2131748226, null), "", zArr[0], false, false);
                                ni2Var.setPadding(fg6.a0 ? ul.M(16.0f) : ul.M(8.0f), 0, fg6.a0 ? ul.M(8.0f) : ul.M(16.0f), 0);
                                frameLayout.addView(ni2Var, n0f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                ni2Var.setOnClickListener(new re(zArr, (byte) 14));
                            }
                            e eVar3 = oqaVar2.y1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.S = fg6.M0(2131748217, null);
                            alertDialog$Builder.a.U = fg6.M0(z3 ? 2131748219 : 2131748220, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.H = (byte) 9;
                            alertDialog$Builder.g(fg6.M0(z3 ? 2131748218 : 2131752563, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(fg6.M0(2131748225, null), new td() { // from class: gna
                                    @Override // td
                                    public final void r(wd wdVar3, int i4) {
                                        TL_account.contentSettings contentsettings2;
                                        ny5 ny5Var = new ny5(sqa.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            ny5Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((contentsettings2 = contentsettings) == null || !contentsettings2.sensitive_can_change)) {
                                            ny5Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e S = LaunchActivity.S();
                                        ThemeActivity.H0(i3, S == null ? null : S.getResourceProvider(), new iy9(qh7Var, ny5Var, (byte) 7), context2);
                                    }
                                });
                            }
                            e eVar4 = oqaVar2.y1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                oqaVar2.y1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            k97 k97Var = sqaVar.n;
            if (k97Var != null && k97Var.u2() && sqaVar.j0 == 0.0f && !sqaVar.n.P0) {
                sqaVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    oqaVar.Q0(i, view, messageObject, qnaVar.F);
                    return;
                }
                return;
            }
        }
        if (oqa.m0(i2) && (view instanceof sqa)) {
            k97 messageObject2 = ((sqa) view).getMessageObject();
            if (messageObject2 != null) {
                oqaVar.Q0(i, view, messageObject2, qnaVar.F);
                return;
            }
            return;
        }
        int i3 = qnaVar.F;
        if (i3 == 10) {
            if (((view instanceof c29) || f2 < ul.M(60.0f)) && i >= 0 && i < apaVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) apaVar.d.get(i);
                if (tLObject instanceof TLRPC.Chat) {
                    bundle3.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (!(tLObject instanceof TLRPC.User)) {
                    return;
                } else {
                    bundle3.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                eVar.presentFragment(new gw1(bundle3));
                return;
            }
            return;
        }
        if (i3 == 11) {
            if (qnaVar.h.getAdapter() != aqaVar) {
                if (oqaVar.F1) {
                    if (zpaVar.w.E == 0) {
                        zpaVar.E(view);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (i < 0 || i >= zpaVar.f.size()) {
                    return;
                }
                o0a o0aVar = (o0a) zpaVar.f.get(i);
                bundle4.putLong("user_id", eVar.getUserConfig().e());
                bundle4.putInt("chatMode", 3);
                gw1 gw1Var = new gw1(bundle4);
                gw1Var.s4 = o0aVar.a;
                eVar.presentFragment(gw1Var);
                return;
            }
            if (i >= 0) {
                ArrayList arrayList = aqaVar.e;
                ArrayList arrayList2 = aqaVar.f;
                int size = arrayList.size();
                ArrayList arrayList3 = aqaVar.e;
                if (i < size) {
                    o0a o0aVar2 = (o0a) arrayList3.get(i);
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("user_id", eVar.getUserConfig().e());
                    bundle5.putInt("chatMode", 3);
                    gw1 gw1Var2 = new gw1(bundle5);
                    gw1Var2.s4 = o0aVar2.a;
                    eVar.presentFragment(gw1Var2);
                    return;
                }
                int size2 = i - arrayList3.size();
                if (size2 < arrayList2.size()) {
                    k97 k97Var2 = (k97) arrayList2.get(size2);
                    Bundle bundle6 = new Bundle();
                    bundle6.putLong("user_id", eVar.getUserConfig().e());
                    bundle6.putInt("message_id", k97Var2.f1());
                    zna znaVar = new zna(oqaVar, bundle6, size2);
                    znaVar.e8 = k97Var2.f1();
                    eVar.presentFragment(znaVar);
                    return;
                }
                return;
            }
            return;
        }
        if (i3 == 15 && (view instanceof qd2)) {
            qd2 qd2Var = (qd2) view;
            k97 messageObject3 = qd2Var.getMessageObject();
            qnaVar.h.G0();
            int currentAccount2 = eVar.getCurrentAccount();
            qh7 messagesController = eVar.getMessagesController();
            long j2 = this.b;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
            sy5 I = sy5.I(qnaVar, nvbVar, qd2Var);
            if (eVar.getItemOptionsGlassColors() != null) {
                dm0 itemOptionsGlassColors = eVar.getItemOptionsGlassColors();
                I.x = itemOptionsGlassColors;
                I.v = itemOptionsGlassColors != null;
                if (itemOptionsGlassColors != null) {
                    I.s = (short) 26;
                }
            }
            I.u0 = true;
            I.Y(messageObject3.P3() ? 5 : 3);
            I.b(R.drawable.msg_message, fg6.M0(2131754873, null), new qu6((Object) oqaVar, j2, (Object) messageObject3, (byte) 25), false);
            if (messageObject3.D == 17) {
                TLRPC.MessageMedia o1 = k97.o1(messageObject3.k);
                if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                    z = ((TLRPC.TL_messageMediaPoll) o1).poll.closed;
                    if (!z) {
                        if (messageObject3.C()) {
                            I.b(R.drawable.msg_unvote, fg6.M0(2131743421, null), new cna(oqaVar, nvbVar, currentAccount2, messageObject3), false);
                        }
                        if (!k97.m3(messageObject3.k) && ((messageObject3.O3() && (!se2.T(M0) || M0.megagroup)) || (se2.T(M0) && !M0.megagroup && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                            I.b(R.drawable.msg_pollstop, fg6.M0(messageObject3.c4() ? 2131744425 : 2131744430, null), new cna(oqaVar, nvbVar, messageObject3, currentAccount2), false);
                        }
                    }
                    I.c0();
                }
            }
            z = false;
            if (!z) {
            }
            I.c0();
        }
    }

    @Override // rd9
    public final boolean o0(View view) {
        return false;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        ut7 ut7Var = this.c;
        switch (b) {
            case 0:
                ((gw1) ut7Var).F9((TLRPC.TL_game) obj3, (k97) obj2, (String) obj, this.b);
                break;
            case 1:
            default:
                d9c d9cVar = (d9c) ut7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                uc ucVar = (uc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        d9cVar.l0.addAll(hashSet);
                        d9cVar.n();
                        h41.b0(d9cVar.s).U(fg6.J0(hashSet.size(), "TopicsDeleted"), false, new b89((Object) d9cVar, (Object) hashSet, (Object) arrayList, j, (byte) 17), new x0c(d9cVar, arrayList, ucVar)).j();
                        wdVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            d9cVar.k(0L, false);
                        }
                    }
                }
            case 2:
                ((m2b) ut7Var).e1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], wdVar.j(i, true, true), (z05) obj);
                break;
        }
    }

    public /* synthetic */ wp1(m2b m2bVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, z05 z05Var) {
        this.a = (byte) 2;
        this.c = m2bVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = z05Var;
    }

    public /* synthetic */ wp1(d9c d9cVar, ArrayList arrayList, long j, HashSet hashSet, uc ucVar) {
        this.a = (byte) 4;
        this.c = d9cVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = ucVar;
    }

    public /* synthetic */ wp1(gw1 gw1Var, TLRPC.TL_game tL_game, k97 k97Var, String str, long j) {
        this.a = (byte) 0;
        this.c = gw1Var;
        this.d = tL_game;
        this.e = k97Var;
        this.f = str;
        this.b = j;
    }

    @Override // rd9
    public final void Q(View view, float f, float f2) {
    }
}
