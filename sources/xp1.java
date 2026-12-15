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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xp1 implements vd, vf9, c25 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ qv7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xp1(gw1 gw1Var, TLRPC.TL_game tL_game, db7 db7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = gw1Var;
        this.d = tL_game;
        this.e = db7Var;
        this.f = str;
        this.b = j;
    }

    @Override // c25
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        v4b v4bVar = (v4b) this.c;
        d25 d25Var = (d25) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        jk jkVar = (jk) this.f;
        if (d25Var.B1) {
            return;
        }
        v4bVar.b2.setLoading(true);
        d25Var.z0(true);
        g7b u = g7b.u(v4bVar.a, jkVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new k1b(v4bVar, d25Var, jkVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x036e  */
    @Override // vf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final tsa tsaVar = (tsa) this.c;
        tpa tpaVar = (tpa) this.d;
        final Context context = (Context) this.e;
        cyb cybVar = (cyb) this.f;
        era eraVar = tsaVar.T;
        esa esaVar = tsaVar.U;
        fsa fsaVar = tsaVar.V;
        fra fraVar = tsaVar.d0;
        e eVar = tsaVar.y1;
        int i2 = tpaVar.F;
        if (i2 == 7) {
            if (view instanceof elc) {
                int intValue = !fraVar.e.isEmpty() ? ((Integer) fraVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = fraVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= fraVar.d.participants.participants.size()) {
                    return;
                }
                tsaVar.S0(chatParticipant, false, view);
                return;
            }
            lg9 adapter = tpaVar.h.getAdapter();
            lra lraVar = tsaVar.m0;
            if (adapter == lraVar) {
                TLObject E = lraVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = db7.C1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(g37.k(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof eq6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{tsaVar.S.F()});
                jj5 jj5Var = new jj5(bundle);
                jj5Var.X = new bqa(tsaVar);
                eVar.presentFragment(jj5Var);
                return;
            }
            if (view instanceof k49) {
                TLRPC.Chat chat = ((k49) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new gw1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = dac.s1;
                        eVar.presentFragment(dac.G0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof loa)) {
            tsaVar.Q0(i, view, ((loa) view).getMessage(), tpaVar.F);
            return;
        }
        if (i2 == 3 && (view instanceof ooa)) {
            tsaVar.Q0(i, view, ((ooa) view).getMessage(), tpaVar.F);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof hoa)) {
            tsaVar.Q0(i, view, ((hoa) view).getMessage(), tpaVar.F);
            return;
        }
        if (i2 == 5 && (view instanceof mz2)) {
            tsaVar.Q0(i, view, (db7) ((mz2) view).getParentObject(), tpaVar.F);
            return;
        }
        if (i2 == 0 && (view instanceof wsa)) {
            final wsa wsaVar = (wsa) view;
            db7 messageObject = wsaVar.getMessageObject();
            if (messageObject != null && messageObject.q4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final oj7 s1 = oj7.s1(currentAccount);
                    final de deVar = new de(3, null, context);
                    deVar.r(200L);
                    s1.R0(new cnc() { // from class: fpa
                        @Override // cnc
                        public final void a(Object obj) {
                            tsa tsaVar2 = tsa.this;
                            de deVar2 = deVar;
                            final oj7 oj7Var = s1;
                            final Context context2 = context;
                            final wsa wsaVar2 = wsaVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                            deVar2.b(200L);
                            final boolean z2 = oj7Var.n4.l.f && !TextUtils.isEmpty(oj7Var.n4.Y2.f);
                            boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                                e eVar2 = tsaVar2.y1;
                                dj2 dj2Var = new dj2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                dj2Var.setBackground(gyb.K0(false));
                                dj2Var.e(ki6.M0(2131748200, null), "", zArr[0], false, false);
                                dj2Var.setPadding(ki6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, ki6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                                frameLayout.addView(dj2Var, l3f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                dj2Var.setOnClickListener(new xe(zArr, (byte) 14));
                            }
                            e eVar3 = tsaVar2.y1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.S = ki6.M0(2131748191, null);
                            alertDialog$Builder.a.U = ki6.M0(z3 ? 2131748193 : 2131748194, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.H = (byte) 9;
                            alertDialog$Builder.g(ki6.M0(z3 ? 2131748192 : 2131752564, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(ki6.M0(2131748199, null), new vd() { // from class: jpa
                                    @Override // vd
                                    public final void o(de deVar3, int i4) {
                                        TL_account.contentSettings contentsettings2;
                                        q06 q06Var = new q06(wsa.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            q06Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((contentsettings2 = contentsettings) == null || !contentsettings2.sensitive_can_change)) {
                                            q06Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e S = LaunchActivity.S();
                                        ThemeActivity.J0(i3, S == null ? null : S.getResourceProvider(), new wo9(oj7Var, q06Var, (byte) 10), context2);
                                    }
                                });
                            }
                            e eVar4 = tsaVar2.y1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                tsaVar2.y1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            db7 db7Var = wsaVar.n;
            if (db7Var != null && db7Var.u2() && wsaVar.j0 == 0.0f && !wsaVar.n.P0) {
                wsaVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    tsaVar.Q0(i, view, messageObject, tpaVar.F);
                    return;
                }
                return;
            }
        }
        if (tsa.m0(i2) && (view instanceof wsa)) {
            db7 messageObject2 = ((wsa) view).getMessageObject();
            if (messageObject2 != null) {
                tsaVar.Q0(i, view, messageObject2, tpaVar.F);
                return;
            }
            return;
        }
        int i3 = tpaVar.F;
        if (i3 == 10) {
            if (((view instanceof k49) || f2 < bm.M(60.0f)) && i >= 0 && i < eraVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) eraVar.d.get(i);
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
            if (tpaVar.h.getAdapter() != fsaVar) {
                if (tsaVar.F1) {
                    if (esaVar.w.E == 0) {
                        esaVar.E(view);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (i < 0 || i >= esaVar.f.size()) {
                    return;
                }
                m2a m2aVar = (m2a) esaVar.f.get(i);
                bundle4.putLong("user_id", eVar.getUserConfig().e());
                bundle4.putInt("chatMode", 3);
                gw1 gw1Var = new gw1(bundle4);
                gw1Var.s4 = m2aVar.a;
                eVar.presentFragment(gw1Var);
                return;
            }
            if (i >= 0) {
                ArrayList arrayList = fsaVar.e;
                ArrayList arrayList2 = fsaVar.f;
                int size = arrayList.size();
                ArrayList arrayList3 = fsaVar.e;
                if (i < size) {
                    m2a m2aVar2 = (m2a) arrayList3.get(i);
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("user_id", eVar.getUserConfig().e());
                    bundle5.putInt("chatMode", 3);
                    gw1 gw1Var2 = new gw1(bundle5);
                    gw1Var2.s4 = m2aVar2.a;
                    eVar.presentFragment(gw1Var2);
                    return;
                }
                int size2 = i - arrayList3.size();
                if (size2 < arrayList2.size()) {
                    db7 db7Var2 = (db7) arrayList2.get(size2);
                    Bundle bundle6 = new Bundle();
                    bundle6.putLong("user_id", eVar.getUserConfig().e());
                    bundle6.putInt("message_id", db7Var2.f1());
                    cqa cqaVar = new cqa(tsaVar, bundle6, size2);
                    cqaVar.e8 = db7Var2.f1();
                    eVar.presentFragment(cqaVar);
                    return;
                }
                return;
            }
            return;
        }
        if (i3 == 15 && (view instanceof yd2)) {
            yd2 yd2Var = (yd2) view;
            db7 messageObject3 = yd2Var.getMessageObject();
            tpaVar.h.H0();
            int currentAccount2 = eVar.getCurrentAccount();
            oj7 messagesController = eVar.getMessagesController();
            long j2 = this.b;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
            v06 I = v06.I(tpaVar, cybVar, yd2Var);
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
            I.b(R.drawable.msg_message, ki6.M0(2131754873, null), new kw6((Object) tsaVar, j2, (Object) messageObject3, (byte) 25), false);
            if (messageObject3.D == 17) {
                TLRPC.MessageMedia o1 = db7.o1(messageObject3.k);
                if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                    z = ((TLRPC.TL_messageMediaPoll) o1).poll.closed;
                    if (!z) {
                        if (messageObject3.C()) {
                            I.b(R.drawable.msg_unvote, ki6.M0(2131743382, null), new gpa(tsaVar, cybVar, currentAccount2, messageObject3), false);
                        }
                        if (!db7.n3(messageObject3.k) && ((messageObject3.P3() && (!bf2.T(M0) || M0.megagroup)) || (bf2.T(M0) && !M0.megagroup && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                            I.b(R.drawable.msg_pollstop, ki6.M0(messageObject3.d4() ? 2131744386 : 2131744391, null), new gpa(tsaVar, cybVar, messageObject3, currentAccount2), false);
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
        qv7 qv7Var = this.c;
        switch (b) {
            case 0:
                ((gw1) qv7Var).C9((TLRPC.TL_game) obj3, (db7) obj2, (String) obj, this.b);
                break;
            case 3:
                ((v4b) qv7Var).f1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], deVar.h(i, true, true), (w25) obj);
                break;
            default:
                vbc vbcVar = (vbc) qv7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                vc vcVar = (vc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        vbcVar.l0.addAll(hashSet);
                        vbcVar.n();
                        m41.b0(vbcVar.s).U(ki6.J0(hashSet.size(), "TopicsDeleted"), false, new ea9((Object) vbcVar, (Object) hashSet, (Object) arrayList, j, (byte) 18), new cpb(vbcVar, arrayList, vcVar)).j();
                        deVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            vbcVar.k(0L, false);
                        }
                    }
                }
        }
    }

    @Override // vf9
    public final boolean z(View view) {
        return false;
    }

    public /* synthetic */ xp1(qv7 qv7Var, Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = qv7Var;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    public /* synthetic */ xp1(v4b v4bVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, w25 w25Var) {
        this.a = (byte) 3;
        this.c = v4bVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = w25Var;
    }

    public /* synthetic */ xp1(vbc vbcVar, ArrayList arrayList, long j, HashSet hashSet, vc vcVar) {
        this.a = (byte) 5;
        this.c = vbcVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = vcVar;
    }

    @Override // vf9
    public final void l(View view, float f, float f2) {
    }
}
