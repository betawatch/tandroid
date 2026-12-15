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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xp1 implements vd, sf9, z15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ nv7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xp1(gw1 gw1Var, TLRPC.TL_game tL_game, ab7 ab7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = gw1Var;
        this.d = tL_game;
        this.e = ab7Var;
        this.f = str;
        this.b = j;
    }

    @Override // z15
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        s4b s4bVar = (s4b) this.c;
        a25 a25Var = (a25) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        jk jkVar = (jk) this.f;
        if (a25Var.B1) {
            return;
        }
        s4bVar.b2.setLoading(true);
        a25Var.z0(true);
        d7b u = d7b.u(s4bVar.a, jkVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new h1b(s4bVar, a25Var, jkVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x036e  */
    @Override // sf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final qsa qsaVar = (qsa) this.c;
        qpa qpaVar = (qpa) this.d;
        final Context context = (Context) this.e;
        yxb yxbVar = (yxb) this.f;
        bra braVar = qsaVar.T;
        bsa bsaVar = qsaVar.U;
        csa csaVar = qsaVar.V;
        cra craVar = qsaVar.d0;
        e eVar = qsaVar.y1;
        int i2 = qpaVar.F;
        if (i2 == 7) {
            if (view instanceof alc) {
                int intValue = !craVar.e.isEmpty() ? ((Integer) craVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = craVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= craVar.d.participants.participants.size()) {
                    return;
                }
                qsaVar.S0(chatParticipant, false, view);
                return;
            }
            ig9 adapter = qpaVar.h.getAdapter();
            ira iraVar = qsaVar.m0;
            if (adapter == iraVar) {
                TLObject E = iraVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = ab7.C1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(d37.k(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof bq6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{qsaVar.S.F()});
                gj5 gj5Var = new gj5(bundle);
                gj5Var.X = new ypa(qsaVar);
                eVar.presentFragment(gj5Var);
                return;
            }
            if (view instanceof g49) {
                TLRPC.Chat chat = ((g49) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new gw1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = z9c.s1;
                        eVar.presentFragment(z9c.G0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof ioa)) {
            qsaVar.Q0(i, view, ((ioa) view).getMessage(), qpaVar.F);
            return;
        }
        if (i2 == 3 && (view instanceof loa)) {
            qsaVar.Q0(i, view, ((loa) view).getMessage(), qpaVar.F);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof eoa)) {
            qsaVar.Q0(i, view, ((eoa) view).getMessage(), qpaVar.F);
            return;
        }
        if (i2 == 5 && (view instanceof mz2)) {
            qsaVar.Q0(i, view, (ab7) ((mz2) view).getParentObject(), qpaVar.F);
            return;
        }
        if (i2 == 0 && (view instanceof tsa)) {
            final tsa tsaVar = (tsa) view;
            ab7 messageObject = tsaVar.getMessageObject();
            if (messageObject != null && messageObject.q4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final lj7 s1 = lj7.s1(currentAccount);
                    final de deVar = new de(3, null, context);
                    deVar.r(200L);
                    s1.R0(new xmc() { // from class: cpa
                        @Override // xmc
                        public final void a(Object obj) {
                            qsa qsaVar2 = qsa.this;
                            de deVar2 = deVar;
                            final lj7 lj7Var = s1;
                            final Context context2 = context;
                            final tsa tsaVar2 = tsaVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                            deVar2.b(200L);
                            final boolean z2 = lj7Var.n4.l.f && !TextUtils.isEmpty(lj7Var.n4.Y2.f);
                            boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                                e eVar2 = qsaVar2.y1;
                                dj2 dj2Var = new dj2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                dj2Var.setBackground(cyb.K0(false));
                                dj2Var.e(hi6.M0(2131748200, null), "", zArr[0], false, false);
                                dj2Var.setPadding(hi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, hi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                                frameLayout.addView(dj2Var, h3f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                dj2Var.setOnClickListener(new xe(zArr, (byte) 14));
                            }
                            e eVar3 = qsaVar2.y1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.S = hi6.M0(2131748191, null);
                            alertDialog$Builder.a.U = hi6.M0(z3 ? 2131748193 : 2131748194, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.H = (byte) 9;
                            alertDialog$Builder.g(hi6.M0(z3 ? 2131748192 : 2131752564, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(hi6.M0(2131748199, null), new vd() { // from class: gpa
                                    @Override // vd
                                    public final void o(de deVar3, int i4) {
                                        TL_account.contentSettings contentsettings2;
                                        n06 n06Var = new n06(tsa.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            n06Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((contentsettings2 = contentsettings) == null || !contentsettings2.sensitive_can_change)) {
                                            n06Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e S = LaunchActivity.S();
                                        ThemeActivity.J0(i3, S == null ? null : S.getResourceProvider(), new to9(lj7Var, n06Var, (byte) 10), context2);
                                    }
                                });
                            }
                            e eVar4 = qsaVar2.y1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                qsaVar2.y1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            ab7 ab7Var = tsaVar.n;
            if (ab7Var != null && ab7Var.u2() && tsaVar.j0 == 0.0f && !tsaVar.n.P0) {
                tsaVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    qsaVar.Q0(i, view, messageObject, qpaVar.F);
                    return;
                }
                return;
            }
        }
        if (qsa.m0(i2) && (view instanceof tsa)) {
            ab7 messageObject2 = ((tsa) view).getMessageObject();
            if (messageObject2 != null) {
                qsaVar.Q0(i, view, messageObject2, qpaVar.F);
                return;
            }
            return;
        }
        int i3 = qpaVar.F;
        if (i3 == 10) {
            if (((view instanceof g49) || f2 < bm.M(60.0f)) && i >= 0 && i < braVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) braVar.d.get(i);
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
            if (qpaVar.h.getAdapter() != csaVar) {
                if (qsaVar.F1) {
                    if (bsaVar.w.E == 0) {
                        bsaVar.E(view);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (i < 0 || i >= bsaVar.f.size()) {
                    return;
                }
                j2a j2aVar = (j2a) bsaVar.f.get(i);
                bundle4.putLong("user_id", eVar.getUserConfig().e());
                bundle4.putInt("chatMode", 3);
                gw1 gw1Var = new gw1(bundle4);
                gw1Var.s4 = j2aVar.a;
                eVar.presentFragment(gw1Var);
                return;
            }
            if (i >= 0) {
                ArrayList arrayList = csaVar.e;
                ArrayList arrayList2 = csaVar.f;
                int size = arrayList.size();
                ArrayList arrayList3 = csaVar.e;
                if (i < size) {
                    j2a j2aVar2 = (j2a) arrayList3.get(i);
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("user_id", eVar.getUserConfig().e());
                    bundle5.putInt("chatMode", 3);
                    gw1 gw1Var2 = new gw1(bundle5);
                    gw1Var2.s4 = j2aVar2.a;
                    eVar.presentFragment(gw1Var2);
                    return;
                }
                int size2 = i - arrayList3.size();
                if (size2 < arrayList2.size()) {
                    ab7 ab7Var2 = (ab7) arrayList2.get(size2);
                    Bundle bundle6 = new Bundle();
                    bundle6.putLong("user_id", eVar.getUserConfig().e());
                    bundle6.putInt("message_id", ab7Var2.f1());
                    zpa zpaVar = new zpa(qsaVar, bundle6, size2);
                    zpaVar.e8 = ab7Var2.f1();
                    eVar.presentFragment(zpaVar);
                    return;
                }
                return;
            }
            return;
        }
        if (i3 == 15 && (view instanceof yd2)) {
            yd2 yd2Var = (yd2) view;
            ab7 messageObject3 = yd2Var.getMessageObject();
            qpaVar.h.H0();
            int currentAccount2 = eVar.getCurrentAccount();
            lj7 messagesController = eVar.getMessagesController();
            long j2 = this.b;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
            s06 I = s06.I(qpaVar, yxbVar, yd2Var);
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
            I.b(R.drawable.msg_message, hi6.M0(2131754873, null), new hw6((Object) qsaVar, j2, (Object) messageObject3, (byte) 25), false);
            if (messageObject3.D == 17) {
                TLRPC.MessageMedia o1 = ab7.o1(messageObject3.k);
                if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                    z = ((TLRPC.TL_messageMediaPoll) o1).poll.closed;
                    if (!z) {
                        if (messageObject3.C()) {
                            I.b(R.drawable.msg_unvote, hi6.M0(2131743382, null), new dpa(qsaVar, yxbVar, currentAccount2, messageObject3), false);
                        }
                        if (!ab7.n3(messageObject3.k) && ((messageObject3.P3() && (!bf2.T(M0) || M0.megagroup)) || (bf2.T(M0) && !M0.megagroup && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                            I.b(R.drawable.msg_pollstop, hi6.M0(messageObject3.d4() ? 2131744386 : 2131744391, null), new dpa(qsaVar, yxbVar, messageObject3, currentAccount2), false);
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
        nv7 nv7Var = this.c;
        switch (b) {
            case 0:
                ((gw1) nv7Var).C9((TLRPC.TL_game) obj3, (ab7) obj2, (String) obj, this.b);
                break;
            case 3:
                ((s4b) nv7Var).f1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], deVar.h(i, true, true), (t25) obj);
                break;
            default:
                rbc rbcVar = (rbc) nv7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                vc vcVar = (vc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        rbcVar.l0.addAll(hashSet);
                        rbcVar.n();
                        m41.b0(rbcVar.s).U(hi6.J0(hashSet.size(), "TopicsDeleted"), false, new ba9((Object) rbcVar, (Object) hashSet, (Object) arrayList, j, (byte) 17), new gsb(rbcVar, arrayList, vcVar)).j();
                        deVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            rbcVar.k(0L, false);
                        }
                    }
                }
        }
    }

    @Override // sf9
    public final boolean z(View view) {
        return false;
    }

    public /* synthetic */ xp1(nv7 nv7Var, Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = nv7Var;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    public /* synthetic */ xp1(s4b s4bVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, t25 t25Var) {
        this.a = (byte) 3;
        this.c = s4bVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = t25Var;
    }

    public /* synthetic */ xp1(rbc rbcVar, ArrayList arrayList, long j, HashSet hashSet, vc vcVar) {
        this.a = (byte) 5;
        this.c = rbcVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = vcVar;
    }

    @Override // sf9
    public final void l(View view, float f, float f2) {
    }
}
