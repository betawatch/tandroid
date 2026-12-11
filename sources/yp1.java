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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yp1 implements ud, ne9, i15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ nu7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ yp1(hw1 hw1Var, TLRPC.TL_game tL_game, ca7 ca7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = hw1Var;
        this.d = tL_game;
        this.e = ca7Var;
        this.f = str;
        this.b = j;
    }

    @Override // i15
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        d3b d3bVar = (d3b) this.c;
        j15 j15Var = (j15) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        ik ikVar = (ik) this.f;
        if (j15Var.B1) {
            return;
        }
        d3bVar.b2.setLoading(true);
        j15Var.A0(true);
        o5b u = o5b.u(d3bVar.a, ikVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new tza(d3bVar, j15Var, ikVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x036e  */
    @Override // ne9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final era eraVar = (era) this.c;
        eoa eoaVar = (eoa) this.d;
        final Context context = (Context) this.e;
        ewb ewbVar = (ewb) this.f;
        ppa ppaVar = eraVar.T;
        pqa pqaVar = eraVar.U;
        qqa qqaVar = eraVar.V;
        qpa qpaVar = eraVar.d0;
        e eVar = eraVar.y1;
        int i2 = eoaVar.F;
        if (i2 == 7) {
            if (view instanceof ajc) {
                int intValue = !qpaVar.e.isEmpty() ? ((Integer) qpaVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = qpaVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= qpaVar.d.participants.participants.size()) {
                    return;
                }
                eraVar.S0(chatParticipant, false, view);
                return;
            }
            df9 adapter = eoaVar.h.getAdapter();
            wpa wpaVar = eraVar.m0;
            if (adapter == wpaVar) {
                TLObject E = wpaVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = ca7.C1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(xz6.k(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof fp6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{eraVar.S.F()});
                ji5 ji5Var = new ji5(bundle);
                ji5Var.X = new moa(eraVar);
                eVar.presentFragment(ji5Var);
                return;
            }
            if (view instanceof b39) {
                TLRPC.Chat chat = ((b39) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new hw1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = z7c.s1;
                        eVar.presentFragment(z7c.G0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof wma)) {
            eraVar.Q0(i, view, ((wma) view).getMessage(), eoaVar.F);
            return;
        }
        if (i2 == 3 && (view instanceof zma)) {
            eraVar.Q0(i, view, ((zma) view).getMessage(), eoaVar.F);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof rma)) {
            eraVar.Q0(i, view, ((rma) view).getMessage(), eoaVar.F);
            return;
        }
        if (i2 == 5 && (view instanceof zy2)) {
            eraVar.Q0(i, view, (ca7) ((zy2) view).getParentObject(), eoaVar.F);
            return;
        }
        if (i2 == 0 && (view instanceof hra)) {
            final hra hraVar = (hra) view;
            ca7 messageObject = hraVar.getMessageObject();
            if (messageObject != null && messageObject.p4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final li7 s1 = li7.s1(currentAccount);
                    final ce ceVar = new ce(3, null, context);
                    ceVar.r(200L);
                    s1.R0(new xkc() { // from class: qna
                        @Override // xkc
                        public final void a(Object obj) {
                            era eraVar2 = era.this;
                            ce ceVar2 = ceVar;
                            final li7 li7Var = s1;
                            final Context context2 = context;
                            final hra hraVar2 = hraVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                            ceVar2.b(200L);
                            final boolean z2 = li7Var.n4.l.f && !TextUtils.isEmpty(li7Var.n4.Z2.f);
                            boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                                e eVar2 = eraVar2.y1;
                                ri2 ri2Var = new ri2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                ri2Var.setBackground(jwb.M0(false));
                                ri2Var.e(jh6.M0(2131748209, null), "", zArr[0], false, false);
                                ri2Var.setPadding(jh6.a0 ? am.M(16.0f) : am.M(8.0f), 0, jh6.a0 ? am.M(8.0f) : am.M(16.0f), 0);
                                frameLayout.addView(ri2Var, b1f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                ri2Var.setOnClickListener(new we(zArr, (byte) 14));
                            }
                            e eVar3 = eraVar2.y1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.S = jh6.M0(2131748200, null);
                            alertDialog$Builder.a.U = jh6.M0(z3 ? 2131748202 : 2131748203, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.H = (byte) 9;
                            alertDialog$Builder.g(jh6.M0(z3 ? 2131748201 : 2131752564, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(jh6.M0(2131748208, null), new ud() { // from class: vna
                                    @Override // ud
                                    public final void p(ce ceVar3, int i4) {
                                        TL_account.contentSettings contentsettings2;
                                        pz5 pz5Var = new pz5(hra.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            pz5Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((contentsettings2 = contentsettings) == null || !contentsettings2.sensitive_can_change)) {
                                            pz5Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e S = LaunchActivity.S();
                                        ThemeActivity.I0(i3, S == null ? null : S.getResourceProvider(), new yn9(li7Var, pz5Var, (byte) 9), context2);
                                    }
                                });
                            }
                            e eVar4 = eraVar2.y1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                eraVar2.y1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            ca7 ca7Var = hraVar.n;
            if (ca7Var != null && ca7Var.u2() && hraVar.j0 == 0.0f && !hraVar.n.P0) {
                hraVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    eraVar.Q0(i, view, messageObject, eoaVar.F);
                    return;
                }
                return;
            }
        }
        if (era.m0(i2) && (view instanceof hra)) {
            ca7 messageObject2 = ((hra) view).getMessageObject();
            if (messageObject2 != null) {
                eraVar.Q0(i, view, messageObject2, eoaVar.F);
                return;
            }
            return;
        }
        int i3 = eoaVar.F;
        if (i3 == 10) {
            if (((view instanceof b39) || f2 < am.M(60.0f)) && i >= 0 && i < ppaVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) ppaVar.d.get(i);
                if (tLObject instanceof TLRPC.Chat) {
                    bundle3.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (!(tLObject instanceof TLRPC.User)) {
                    return;
                } else {
                    bundle3.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                eVar.presentFragment(new hw1(bundle3));
                return;
            }
            return;
        }
        if (i3 == 11) {
            if (eoaVar.h.getAdapter() != qqaVar) {
                if (eraVar.F1) {
                    if (pqaVar.w.E == 0) {
                        pqaVar.E(view);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (i < 0 || i >= pqaVar.f.size()) {
                    return;
                }
                a1a a1aVar = (a1a) pqaVar.f.get(i);
                bundle4.putLong("user_id", eVar.getUserConfig().e());
                bundle4.putInt("chatMode", 3);
                hw1 hw1Var = new hw1(bundle4);
                hw1Var.s4 = a1aVar.a;
                eVar.presentFragment(hw1Var);
                return;
            }
            if (i >= 0) {
                ArrayList arrayList = qqaVar.e;
                ArrayList arrayList2 = qqaVar.f;
                int size = arrayList.size();
                ArrayList arrayList3 = qqaVar.e;
                if (i < size) {
                    a1a a1aVar2 = (a1a) arrayList3.get(i);
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("user_id", eVar.getUserConfig().e());
                    bundle5.putInt("chatMode", 3);
                    hw1 hw1Var2 = new hw1(bundle5);
                    hw1Var2.s4 = a1aVar2.a;
                    eVar.presentFragment(hw1Var2);
                    return;
                }
                int size2 = i - arrayList3.size();
                if (size2 < arrayList2.size()) {
                    ca7 ca7Var2 = (ca7) arrayList2.get(size2);
                    Bundle bundle6 = new Bundle();
                    bundle6.putLong("user_id", eVar.getUserConfig().e());
                    bundle6.putInt("message_id", ca7Var2.f1());
                    noa noaVar = new noa(eraVar, bundle6, size2);
                    noaVar.e8 = ca7Var2.f1();
                    eVar.presentFragment(noaVar);
                    return;
                }
                return;
            }
            return;
        }
        if (i3 == 15 && (view instanceof td2)) {
            td2 td2Var = (td2) view;
            ca7 messageObject3 = td2Var.getMessageObject();
            eoaVar.h.G0();
            int currentAccount2 = eVar.getCurrentAccount();
            li7 messagesController = eVar.getMessagesController();
            long j2 = this.b;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
            uz5 I = uz5.I(eoaVar, ewbVar, td2Var);
            if (eVar.getItemOptionsGlassColors() != null) {
                jm0 itemOptionsGlassColors = eVar.getItemOptionsGlassColors();
                I.x = itemOptionsGlassColors;
                I.v = itemOptionsGlassColors != null;
                if (itemOptionsGlassColors != null) {
                    I.s = (short) 26;
                }
            }
            I.u0 = true;
            I.Y(messageObject3.P3() ? 5 : 3);
            I.b(R.drawable.msg_message, jh6.M0(2131754873, null), new jv6((Object) eraVar, j2, (Object) messageObject3, (byte) 25), false);
            if (messageObject3.D == 17) {
                TLRPC.MessageMedia o1 = ca7.o1(messageObject3.k);
                if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                    z = ((TLRPC.TL_messageMediaPoll) o1).poll.closed;
                    if (!z) {
                        if (messageObject3.C()) {
                            I.b(R.drawable.msg_unvote, jh6.M0(2131743398, null), new rna(eraVar, ewbVar, currentAccount2, messageObject3), false);
                        }
                        if (!ca7.m3(messageObject3.k) && ((messageObject3.O3() && (!ve2.T(M0) || M0.megagroup)) || (ve2.T(M0) && !M0.megagroup && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                            I.b(R.drawable.msg_pollstop, jh6.M0(messageObject3.c4() ? 2131744402 : 2131744407, null), new rna(eraVar, ewbVar, messageObject3, currentAccount2), false);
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

    @Override // ne9
    public final boolean o0(View view) {
        return false;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        nu7 nu7Var = this.c;
        switch (b) {
            case 0:
                ((hw1) nu7Var).G9((TLRPC.TL_game) obj3, (ca7) obj2, (String) obj, this.b);
                break;
            case 3:
                ((d3b) nu7Var).f1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], ceVar.h(i, true, true), (d25) obj);
                break;
            default:
                r9c r9cVar = (r9c) nu7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                uc ucVar = (uc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        r9cVar.l0.addAll(hashSet);
                        r9cVar.n();
                        m41.b0(r9cVar.s).U(jh6.J0(hashSet.size(), "TopicsDeleted"), false, new x89((Object) r9cVar, (Object) hashSet, (Object) arrayList, j, (byte) 17), new nqb(r9cVar, arrayList, ucVar)).j();
                        ceVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            r9cVar.k(0L, false);
                        }
                    }
                }
        }
    }

    public /* synthetic */ yp1(nu7 nu7Var, Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = nu7Var;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    public /* synthetic */ yp1(d3b d3bVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, d25 d25Var) {
        this.a = (byte) 3;
        this.c = d3bVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = d25Var;
    }

    public /* synthetic */ yp1(r9c r9cVar, ArrayList arrayList, long j, HashSet hashSet, uc ucVar) {
        this.a = (byte) 5;
        this.c = r9cVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = ucVar;
    }

    @Override // ne9
    public final void O(View view, float f, float f2) {
    }
}
