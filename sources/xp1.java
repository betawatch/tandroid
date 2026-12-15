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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xp1 implements vd, tf9, a25 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ ov7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xp1(gw1 gw1Var, TLRPC.TL_game tL_game, bb7 bb7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = gw1Var;
        this.d = tL_game;
        this.e = bb7Var;
        this.f = str;
        this.b = j;
    }

    @Override // a25
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        t4b t4bVar = (t4b) this.c;
        b25 b25Var = (b25) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        jk jkVar = (jk) this.f;
        if (b25Var.B1) {
            return;
        }
        t4bVar.b2.setLoading(true);
        b25Var.z0(true);
        e7b u = e7b.u(t4bVar.a, jkVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new i1b(t4bVar, b25Var, jkVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x036e  */
    @Override // tf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final rsa rsaVar = (rsa) this.c;
        rpa rpaVar = (rpa) this.d;
        final Context context = (Context) this.e;
        ayb aybVar = (ayb) this.f;
        cra craVar = rsaVar.T;
        csa csaVar = rsaVar.U;
        dsa dsaVar = rsaVar.V;
        dra draVar = rsaVar.d0;
        e eVar = rsaVar.y1;
        int i2 = rpaVar.F;
        if (i2 == 7) {
            if (view instanceof clc) {
                int intValue = !draVar.e.isEmpty() ? ((Integer) draVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = draVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= draVar.d.participants.participants.size()) {
                    return;
                }
                rsaVar.S0(chatParticipant, false, view);
                return;
            }
            jg9 adapter = rpaVar.h.getAdapter();
            jra jraVar = rsaVar.m0;
            if (adapter == jraVar) {
                TLObject E = jraVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = bb7.C1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(e37.k(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof cq6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{rsaVar.S.F()});
                hj5 hj5Var = new hj5(bundle);
                hj5Var.X = new zpa(rsaVar);
                eVar.presentFragment(hj5Var);
                return;
            }
            if (view instanceof h49) {
                TLRPC.Chat chat = ((h49) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new gw1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = bac.s1;
                        eVar.presentFragment(bac.G0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof joa)) {
            rsaVar.Q0(i, view, ((joa) view).getMessage(), rpaVar.F);
            return;
        }
        if (i2 == 3 && (view instanceof moa)) {
            rsaVar.Q0(i, view, ((moa) view).getMessage(), rpaVar.F);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof foa)) {
            rsaVar.Q0(i, view, ((foa) view).getMessage(), rpaVar.F);
            return;
        }
        if (i2 == 5 && (view instanceof mz2)) {
            rsaVar.Q0(i, view, (bb7) ((mz2) view).getParentObject(), rpaVar.F);
            return;
        }
        if (i2 == 0 && (view instanceof usa)) {
            final usa usaVar = (usa) view;
            bb7 messageObject = usaVar.getMessageObject();
            if (messageObject != null && messageObject.q4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final mj7 s1 = mj7.s1(currentAccount);
                    final de deVar = new de(3, null, context);
                    deVar.r(200L);
                    s1.R0(new zmc() { // from class: dpa
                        @Override // zmc
                        public final void a(Object obj) {
                            rsa rsaVar2 = rsa.this;
                            de deVar2 = deVar;
                            final mj7 mj7Var = s1;
                            final Context context2 = context;
                            final usa usaVar2 = usaVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                            deVar2.b(200L);
                            final boolean z2 = mj7Var.n4.l.f && !TextUtils.isEmpty(mj7Var.n4.Y2.f);
                            boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                                e eVar2 = rsaVar2.y1;
                                dj2 dj2Var = new dj2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                dj2Var.setBackground(eyb.K0(false));
                                dj2Var.e(ii6.M0(2131748200, null), "", zArr[0], false, false);
                                dj2Var.setPadding(ii6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, ii6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                                frameLayout.addView(dj2Var, j3f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                dj2Var.setOnClickListener(new xe(zArr, (byte) 14));
                            }
                            e eVar3 = rsaVar2.y1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.S = ii6.M0(2131748191, null);
                            alertDialog$Builder.a.U = ii6.M0(z3 ? 2131748193 : 2131748194, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.H = (byte) 9;
                            alertDialog$Builder.g(ii6.M0(z3 ? 2131748192 : 2131752564, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(ii6.M0(2131748199, null), new vd() { // from class: hpa
                                    @Override // vd
                                    public final void o(de deVar3, int i4) {
                                        TL_account.contentSettings contentsettings2;
                                        o06 o06Var = new o06(usa.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            o06Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((contentsettings2 = contentsettings) == null || !contentsettings2.sensitive_can_change)) {
                                            o06Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e S = LaunchActivity.S();
                                        ThemeActivity.J0(i3, S == null ? null : S.getResourceProvider(), new uo9(mj7Var, o06Var, (byte) 10), context2);
                                    }
                                });
                            }
                            e eVar4 = rsaVar2.y1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                rsaVar2.y1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            bb7 bb7Var = usaVar.n;
            if (bb7Var != null && bb7Var.u2() && usaVar.j0 == 0.0f && !usaVar.n.P0) {
                usaVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    rsaVar.Q0(i, view, messageObject, rpaVar.F);
                    return;
                }
                return;
            }
        }
        if (rsa.m0(i2) && (view instanceof usa)) {
            bb7 messageObject2 = ((usa) view).getMessageObject();
            if (messageObject2 != null) {
                rsaVar.Q0(i, view, messageObject2, rpaVar.F);
                return;
            }
            return;
        }
        int i3 = rpaVar.F;
        if (i3 == 10) {
            if (((view instanceof h49) || f2 < bm.M(60.0f)) && i >= 0 && i < craVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) craVar.d.get(i);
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
            if (rpaVar.h.getAdapter() != dsaVar) {
                if (rsaVar.F1) {
                    if (csaVar.w.E == 0) {
                        csaVar.E(view);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (i < 0 || i >= csaVar.f.size()) {
                    return;
                }
                k2a k2aVar = (k2a) csaVar.f.get(i);
                bundle4.putLong("user_id", eVar.getUserConfig().e());
                bundle4.putInt("chatMode", 3);
                gw1 gw1Var = new gw1(bundle4);
                gw1Var.s4 = k2aVar.a;
                eVar.presentFragment(gw1Var);
                return;
            }
            if (i >= 0) {
                ArrayList arrayList = dsaVar.e;
                ArrayList arrayList2 = dsaVar.f;
                int size = arrayList.size();
                ArrayList arrayList3 = dsaVar.e;
                if (i < size) {
                    k2a k2aVar2 = (k2a) arrayList3.get(i);
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("user_id", eVar.getUserConfig().e());
                    bundle5.putInt("chatMode", 3);
                    gw1 gw1Var2 = new gw1(bundle5);
                    gw1Var2.s4 = k2aVar2.a;
                    eVar.presentFragment(gw1Var2);
                    return;
                }
                int size2 = i - arrayList3.size();
                if (size2 < arrayList2.size()) {
                    bb7 bb7Var2 = (bb7) arrayList2.get(size2);
                    Bundle bundle6 = new Bundle();
                    bundle6.putLong("user_id", eVar.getUserConfig().e());
                    bundle6.putInt("message_id", bb7Var2.f1());
                    aqa aqaVar = new aqa(rsaVar, bundle6, size2);
                    aqaVar.e8 = bb7Var2.f1();
                    eVar.presentFragment(aqaVar);
                    return;
                }
                return;
            }
            return;
        }
        if (i3 == 15 && (view instanceof yd2)) {
            yd2 yd2Var = (yd2) view;
            bb7 messageObject3 = yd2Var.getMessageObject();
            rpaVar.h.H0();
            int currentAccount2 = eVar.getCurrentAccount();
            mj7 messagesController = eVar.getMessagesController();
            long j2 = this.b;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
            t06 I = t06.I(rpaVar, aybVar, yd2Var);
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
            I.b(R.drawable.msg_message, ii6.M0(2131754873, null), new iw6((Object) rsaVar, j2, (Object) messageObject3, (byte) 25), false);
            if (messageObject3.D == 17) {
                TLRPC.MessageMedia o1 = bb7.o1(messageObject3.k);
                if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                    z = ((TLRPC.TL_messageMediaPoll) o1).poll.closed;
                    if (!z) {
                        if (messageObject3.C()) {
                            I.b(R.drawable.msg_unvote, ii6.M0(2131743382, null), new epa(rsaVar, aybVar, currentAccount2, messageObject3), false);
                        }
                        if (!bb7.n3(messageObject3.k) && ((messageObject3.P3() && (!bf2.T(M0) || M0.megagroup)) || (bf2.T(M0) && !M0.megagroup && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                            I.b(R.drawable.msg_pollstop, ii6.M0(messageObject3.d4() ? 2131744386 : 2131744391, null), new epa(rsaVar, aybVar, messageObject3, currentAccount2), false);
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
        ov7 ov7Var = this.c;
        switch (b) {
            case 0:
                ((gw1) ov7Var).C9((TLRPC.TL_game) obj3, (bb7) obj2, (String) obj, this.b);
                break;
            case 3:
                ((t4b) ov7Var).f1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], deVar.h(i, true, true), (u25) obj);
                break;
            default:
                tbc tbcVar = (tbc) ov7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                vc vcVar = (vc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        tbcVar.l0.addAll(hashSet);
                        tbcVar.n();
                        m41.b0(tbcVar.s).U(ii6.J0(hashSet.size(), "TopicsDeleted"), false, new ca9((Object) tbcVar, (Object) hashSet, (Object) arrayList, j, (byte) 18), new apb(tbcVar, arrayList, vcVar)).j();
                        deVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            tbcVar.k(0L, false);
                        }
                    }
                }
        }
    }

    @Override // tf9
    public final boolean z(View view) {
        return false;
    }

    public /* synthetic */ xp1(ov7 ov7Var, Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = ov7Var;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    public /* synthetic */ xp1(t4b t4bVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, u25 u25Var) {
        this.a = (byte) 3;
        this.c = t4bVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = u25Var;
    }

    public /* synthetic */ xp1(tbc tbcVar, ArrayList arrayList, long j, HashSet hashSet, vc vcVar) {
        this.a = (byte) 5;
        this.c = tbcVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = vcVar;
    }

    @Override // tf9
    public final void l(View view, float f, float f2) {
    }
}
