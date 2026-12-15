// default package

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xp1 implements vd, pf9, x15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ kv7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xp1(gw1 gw1Var, TLRPC.TL_game tL_game, xa7 xa7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = gw1Var;
        this.d = tL_game;
        this.e = xa7Var;
        this.f = str;
        this.b = j;
    }

    @Override // x15
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        p4b p4bVar = (p4b) this.c;
        y15 y15Var = (y15) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        jk jkVar = (jk) this.f;
        if (y15Var.B1) {
            return;
        }
        p4bVar.b2.setLoading(true);
        y15Var.z0(true);
        a7b u = a7b.u(p4bVar.a, jkVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new e1b(p4bVar, y15Var, jkVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x036e  */
    @Override // pf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final nsa nsaVar = (nsa) this.c;
        npa npaVar = (npa) this.d;
        final Context context = (Context) this.e;
        rxb rxbVar = (rxb) this.f;
        xqa xqaVar = nsaVar.T;
        yra yraVar = nsaVar.U;
        zra zraVar = nsaVar.V;
        yqa yqaVar = nsaVar.d0;
        e eVar = nsaVar.y1;
        int i2 = npaVar.F;
        if (i2 == 7) {
            if (view instanceof tkc) {
                int intValue = !yqaVar.e.isEmpty() ? ((Integer) yqaVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = yqaVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= yqaVar.d.participants.participants.size()) {
                    return;
                }
                nsaVar.S0(chatParticipant, false, view);
                return;
            }
            fg9 adapter = npaVar.h.getAdapter();
            era eraVar = nsaVar.m0;
            if (adapter == eraVar) {
                TLObject E = eraVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = xa7.C1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(a37.k(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof zp6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{nsaVar.S.F()});
                ej5 ej5Var = new ej5(bundle);
                ej5Var.X = new vpa(nsaVar);
                eVar.presentFragment(ej5Var);
                return;
            }
            if (view instanceof d49) {
                TLRPC.Chat chat = ((d49) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new gw1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = s9c.s1;
                        eVar.presentFragment(s9c.G0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof foa)) {
            nsaVar.Q0(i, view, ((foa) view).getMessage(), npaVar.F);
            return;
        }
        if (i2 == 3 && (view instanceof ioa)) {
            nsaVar.Q0(i, view, ((ioa) view).getMessage(), npaVar.F);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof boa)) {
            nsaVar.Q0(i, view, ((boa) view).getMessage(), npaVar.F);
            return;
        }
        if (i2 == 5 && (view instanceof mz2)) {
            nsaVar.Q0(i, view, (xa7) ((mz2) view).getParentObject(), npaVar.F);
            return;
        }
        if (i2 == 0 && (view instanceof qsa)) {
            final qsa qsaVar = (qsa) view;
            xa7 messageObject = qsaVar.getMessageObject();
            if (messageObject != null && messageObject.q4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final ij7 s1 = ij7.s1(currentAccount);
                    final de deVar = new de(3, null, context);
                    deVar.r(200L);
                    s1.R0(new qmc() { // from class: zoa
                        @Override // qmc
                        public final void a(Object obj) {
                            nsa nsaVar2 = nsa.this;
                            de deVar2 = deVar;
                            final ij7 ij7Var = s1;
                            final Context context2 = context;
                            final qsa qsaVar2 = qsaVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                            deVar2.b(200L);
                            final boolean z2 = ij7Var.n4.l.f && !TextUtils.isEmpty(ij7Var.n4.Y2.f);
                            boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                                e eVar2 = nsaVar2.y1;
                                dj2 dj2Var = new dj2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                dj2Var.setBackground(vxb.K0(false));
                                dj2Var.e(fi6.M0(2131748200, null), "", zArr[0], false, false);
                                dj2Var.setPadding(fi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, fi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                                frameLayout.addView(dj2Var, x2f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                dj2Var.setOnClickListener(new xe(zArr, (byte) 14));
                            }
                            e eVar3 = nsaVar2.y1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.S = fi6.M0(2131748191, null);
                            alertDialog$Builder.a.U = fi6.M0(z3 ? 2131748193 : 2131748194, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.H = (byte) 9;
                            alertDialog$Builder.g(fi6.M0(z3 ? 2131748192 : 2131752564, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(fi6.M0(2131748199, null), new vd() { // from class: dpa
                                    @Override // vd
                                    public final void o(de deVar3, int i4) {
                                        TL_account.contentSettings contentsettings2;
                                        l06 l06Var = new l06(qsa.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            l06Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((contentsettings2 = contentsettings) == null || !contentsettings2.sensitive_can_change)) {
                                            l06Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e S = LaunchActivity.S();
                                        ThemeActivity.J0(i3, S == null ? null : S.getResourceProvider(), new qo9(ij7Var, l06Var, (byte) 10), context2);
                                    }
                                });
                            }
                            e eVar4 = nsaVar2.y1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                nsaVar2.y1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            xa7 xa7Var = qsaVar.n;
            if (xa7Var != null && xa7Var.u2() && qsaVar.j0 == 0.0f && !qsaVar.n.P0) {
                qsaVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    nsaVar.Q0(i, view, messageObject, npaVar.F);
                    return;
                }
                return;
            }
        }
        if (nsa.m0(i2) && (view instanceof qsa)) {
            xa7 messageObject2 = ((qsa) view).getMessageObject();
            if (messageObject2 != null) {
                nsaVar.Q0(i, view, messageObject2, npaVar.F);
                return;
            }
            return;
        }
        int i3 = npaVar.F;
        if (i3 == 10) {
            if (((view instanceof d49) || f2 < bm.M(60.0f)) && i >= 0 && i < xqaVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) xqaVar.d.get(i);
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
            if (npaVar.h.getAdapter() != zraVar) {
                if (nsaVar.F1) {
                    if (yraVar.w.E == 0) {
                        yraVar.E(view);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (i < 0 || i >= yraVar.f.size()) {
                    return;
                }
                g2a g2aVar = (g2a) yraVar.f.get(i);
                bundle4.putLong("user_id", eVar.getUserConfig().e());
                bundle4.putInt("chatMode", 3);
                gw1 gw1Var = new gw1(bundle4);
                gw1Var.s4 = g2aVar.a;
                eVar.presentFragment(gw1Var);
                return;
            }
            if (i >= 0) {
                ArrayList arrayList = zraVar.e;
                ArrayList arrayList2 = zraVar.f;
                int size = arrayList.size();
                ArrayList arrayList3 = zraVar.e;
                if (i < size) {
                    g2a g2aVar2 = (g2a) arrayList3.get(i);
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("user_id", eVar.getUserConfig().e());
                    bundle5.putInt("chatMode", 3);
                    gw1 gw1Var2 = new gw1(bundle5);
                    gw1Var2.s4 = g2aVar2.a;
                    eVar.presentFragment(gw1Var2);
                    return;
                }
                int size2 = i - arrayList3.size();
                if (size2 < arrayList2.size()) {
                    xa7 xa7Var2 = (xa7) arrayList2.get(size2);
                    Bundle bundle6 = new Bundle();
                    bundle6.putLong("user_id", eVar.getUserConfig().e());
                    bundle6.putInt("message_id", xa7Var2.f1());
                    wpa wpaVar = new wpa(nsaVar, bundle6, size2);
                    wpaVar.e8 = xa7Var2.f1();
                    eVar.presentFragment(wpaVar);
                    return;
                }
                return;
            }
            return;
        }
        if (i3 == 15 && (view instanceof yd2)) {
            yd2 yd2Var = (yd2) view;
            xa7 messageObject3 = yd2Var.getMessageObject();
            npaVar.h.H0();
            int currentAccount2 = eVar.getCurrentAccount();
            ij7 messagesController = eVar.getMessagesController();
            long j2 = this.b;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
            q06 I = q06.I(npaVar, rxbVar, yd2Var);
            if (eVar.getItemOptionsGlassColors() != null) {
                jm0 itemOptionsGlassColors = eVar.getItemOptionsGlassColors();
                I.x = itemOptionsGlassColors;
                I.v = itemOptionsGlassColors != null;
                if (itemOptionsGlassColors != null) {
                    I.s = (short) 26;
                }
            }
            I.u0 = true;
            I.Y(messageObject3.Q3() ? 5 : 3);
            I.b(R.drawable.msg_message, fi6.M0(2131754873, null), new ew6((Object) nsaVar, j2, (Object) messageObject3, (byte) 25), false);
            if (messageObject3.D == 17) {
                TLRPC.MessageMedia o1 = xa7.o1(messageObject3.k);
                if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                    z = ((TLRPC.TL_messageMediaPoll) o1).poll.closed;
                    if (!z) {
                        if (messageObject3.C()) {
                            I.b(R.drawable.msg_unvote, fi6.M0(2131743382, null), new apa(nsaVar, rxbVar, currentAccount2, messageObject3), false);
                        }
                        if (!xa7.n3(messageObject3.k) && ((messageObject3.P3() && (!bf2.T(M0) || M0.megagroup)) || (bf2.T(M0) && !M0.megagroup && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                            I.b(R.drawable.msg_pollstop, fi6.M0(messageObject3.d4() ? 2131744386 : 2131744391, null), new apa(nsaVar, rxbVar, messageObject3, currentAccount2), false);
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

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        kv7 kv7Var = this.c;
        switch (b) {
            case 0:
                ((gw1) kv7Var).C9((TLRPC.TL_game) obj3, (xa7) obj2, (String) obj, this.b);
                break;
            case 3:
                ((p4b) kv7Var).f1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], deVar.h(i, true, true), (r25) obj);
                break;
            default:
                kbc kbcVar = (kbc) kv7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                vc vcVar = (vc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        kbcVar.l0.addAll(hashSet);
                        kbcVar.n();
                        m41.b0(kbcVar.s).U(fi6.J0(hashSet.size(), "TopicsDeleted"), false, new y99((Object) kbcVar, (Object) hashSet, (Object) arrayList, j, (byte) 17), new zrb(kbcVar, arrayList, vcVar)).j();
                        deVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            kbcVar.k(0L, false);
                        }
                    }
                }
        }
    }

    @Override // pf9
    public final boolean z(View view) {
        return false;
    }

    public /* synthetic */ xp1(kv7 kv7Var, Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = kv7Var;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    public /* synthetic */ xp1(p4b p4bVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, r25 r25Var) {
        this.a = (byte) 3;
        this.c = p4bVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = r25Var;
    }

    public /* synthetic */ xp1(kbc kbcVar, ArrayList arrayList, long j, HashSet hashSet, vc vcVar) {
        this.a = (byte) 5;
        this.c = kbcVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = vcVar;
    }

    @Override // pf9
    public final void l(View view, float f, float f2) {
    }
}
