// default package

import android.content.Context;
import android.util.LongSparseArray;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yh3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        oh3 oh3Var;
        TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite;
        mj3 mj3Var;
        byte b = this.a;
        byte b2 = 26;
        UndoView undoView = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj)[0];
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                    break;
                }
                break;
            case 1:
                rk3 rk3Var = (rk3) obj;
                ef7.s1(rk3Var.G).s.clear();
                ef7.e1().edit().remove("installReferer").commit();
                rk3Var.f();
                break;
            case 2:
                s59 s59Var = ((el3) obj).f;
                if (!s59Var.b()) {
                    s59Var.setProgress(0.0f);
                    s59Var.d();
                    break;
                }
                break;
            case 3:
                ((lh3) obj).run();
                break;
            case 4:
                ((sq3) obj).a();
                break;
            case 5:
                ((xy3) obj).I0();
                break;
            case 6:
                Runnable runnable = ((jz3) obj).R;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 7:
                k14 k14Var = (k14) obj;
                a34 a34Var = k14Var.G;
                ArrayList arrayList = a34Var.o1;
                if (arrayList != null && !arrayList.isEmpty() && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null) {
                    ef7.s1(a34Var.d1).Z3.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                    k14 k14Var2 = a34Var.S;
                    if (k14Var2 != null) {
                        k14Var2.q(1, 3);
                    }
                    f14 f14Var = a34Var.J;
                    if (f14Var != null) {
                        f14Var.p(a34Var.getEmojipacks());
                    }
                    k14Var.H();
                    break;
                }
                break;
            case 8:
                s94 s94Var = (s94) view.getParent();
                TLRPC.StickerSetCovered stickerSet = s94Var.getStickerSet();
                a34 a34Var2 = ((v24) obj).R;
                LongSparseArray longSparseArray = a34Var2.z1;
                LongSparseArray longSparseArray2 = a34Var2.A1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (s94Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        a34Var2.u1.i(s94Var.getStickerSet());
                        break;
                    } else {
                        s94Var.b(true, true);
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        a34Var2.u1.q(s94Var.getStickerSet());
                        break;
                    }
                }
                break;
            case 9:
                ((zf5) obj).dismiss();
                break;
            case 10:
                ((ab0) obj).E0();
                break;
            case 11:
                ((dg4) obj).Z0();
                break;
            case 12:
                ((dg4) ((zc) obj).b).dismiss();
                break;
            case 13:
                s59 s59Var2 = (s59) ((zc) obj).b;
                if (!s59Var2.b()) {
                    s59Var2.setProgress(0.0f);
                    s59Var2.d();
                    break;
                }
                break;
            case 14:
                ((kg4) obj).c();
                break;
            case 15:
                ih4 ih4Var = (ih4) ((jo0) obj).e;
                if (ih4Var.B0 && (oh3Var = ih4Var.E0) != null) {
                    oh3Var.run();
                    break;
                }
                break;
            case 16:
                ii4 ii4Var = (ii4) obj;
                dd6 dd6Var = ii4Var.s;
                if ((!ii4Var.r || dd6Var.c()) && ii4Var.y != null) {
                    ii4Var.r = true;
                    dd6Var.b = -1L;
                    dd6Var.c = -1L;
                    ii4Var.n.invalidate();
                    dg4.b1(ii4Var.I, ii4Var.y, new xw3(ii4Var, b2));
                    break;
                }
                break;
            case 17:
                s59 s59Var3 = ((ji4) obj).a;
                if (!s59Var3.b()) {
                    s59Var3.setProgress(0.0f);
                    s59Var3.d();
                    break;
                }
                break;
            case 18:
                final mi4 mi4Var = (mi4) obj;
                ii4 ii4Var2 = (ii4) view.getParent();
                final ke7 currentFilter = ii4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = mi4Var.e;
                jw5 K = jw5.K(filtersSetupActivity, ii4Var2);
                final byte b3 = 0;
                K.b(R.drawable.msg_edit, xd6.M0(2131750736, null), new Runnable() { // from class: li4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b4 = b3;
                        ke7 ke7Var = currentFilter;
                        mi4 mi4Var2 = mi4Var;
                        switch (b4) {
                            case 0:
                                boolean z = ke7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = mi4Var2.e;
                                if (!z) {
                                    filtersSetupActivity2.presentFragment(new qg4(ke7Var, null));
                                    break;
                                } else {
                                    Context context = mi4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new s66(3, i, null, context, filtersSetupActivity2));
                                    break;
                                }
                            default:
                                boolean c = ke7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = mi4Var2.e;
                                if (!c) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                    String M0 = xd6.M0(2131750747, null);
                                    id idVar = alertDialog$Builder.a;
                                    idVar.S = M0;
                                    idVar.U = xd6.M0(2131750746, null);
                                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(xd6.M0(2131751555, null), new g44(mi4Var2, ke7Var, (byte) 3));
                                    filtersSetupActivity3.showDialog(idVar);
                                    TextView textView = (TextView) idVar.c(-1);
                                    if (textView != null) {
                                        vsb.X(textView, xrb.q7, null);
                                        break;
                                    }
                                } else {
                                    so4.c1(filtersSetupActivity3, ke7Var.a, new lk3(mi4Var2, (byte) 8));
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
                final byte b4 = 1;
                K.b(R.drawable.msg_delete, xd6.M0(2131750744, null), new Runnable() { // from class: li4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b42 = b4;
                        ke7 ke7Var = currentFilter;
                        mi4 mi4Var2 = mi4Var;
                        switch (b42) {
                            case 0:
                                boolean z = ke7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = mi4Var2.e;
                                if (!z) {
                                    filtersSetupActivity2.presentFragment(new qg4(ke7Var, null));
                                    break;
                                } else {
                                    Context context = mi4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new s66(3, i, null, context, filtersSetupActivity2));
                                    break;
                                }
                            default:
                                boolean c = ke7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = mi4Var2.e;
                                if (!c) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                    String M0 = xd6.M0(2131750747, null);
                                    id idVar = alertDialog$Builder.a;
                                    idVar.S = M0;
                                    idVar.U = xd6.M0(2131750746, null);
                                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(xd6.M0(2131751555, null), new g44(mi4Var2, ke7Var, (byte) 3));
                                    filtersSetupActivity3.showDialog(idVar);
                                    TextView textView = (TextView) idVar.c(-1);
                                    if (textView != null) {
                                        vsb.X(textView, xrb.q7, null);
                                        break;
                                    }
                                } else {
                                    so4.c1(filtersSetupActivity3, ke7Var.a, new lk3(mi4Var2, (byte) 8));
                                    break;
                                }
                                break;
                        }
                    }
                }, true);
                if (xd6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.Y0(ii4Var2, false));
                K.c0();
                break;
            case 19:
                so4 so4Var = (so4) obj;
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = so4Var.V1;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = so4Var.U1;
                ArrayList arrayList2 = so4Var.d2;
                boolean z = so4Var.W1;
                ArrayList arrayList3 = so4Var.b2;
                int i = so4Var.T1;
                e eVar = so4Var.r1;
                oo4 oo4Var = so4Var.g2;
                if (oo4Var == null || !oo4Var.r) {
                    if (arrayList3 == null) {
                        so4Var.dismiss();
                        break;
                    } else if (!arrayList3.isEmpty() || z) {
                        if (!arrayList2.isEmpty() || !(chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite)) {
                            ArrayList arrayList4 = new ArrayList();
                            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                long n = ig3.n((TLRPC.Peer) arrayList3.get(i2));
                                if (arrayList2.contains(Long.valueOf(n))) {
                                    arrayList4.add(eVar.getMessagesController().j1(n));
                                }
                            }
                            if (z) {
                                TL_chatlists.TL_chatlists_leaveChatlist tL_chatlists_leaveChatlist = new TL_chatlists.TL_chatlists_leaveChatlist();
                                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                                tL_chatlists_leaveChatlist.chatlist = tL_inputChatlistDialogFilter;
                                tL_inputChatlistDialogFilter.filter_id = i;
                                tL_chatlists_leaveChatlist.peers.addAll(arrayList4);
                                tL_chatlists_joinChatlistInvite = tL_chatlists_leaveChatlist;
                            } else if (tL_chatlists_chatlistUpdates == null) {
                                if ((chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && arrayList4.isEmpty()) {
                                    so4Var.dismiss();
                                    break;
                                } else {
                                    TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite2 = new TL_chatlists.TL_chatlists_joinChatlistInvite();
                                    tL_chatlists_joinChatlistInvite2.slug = so4Var.S1;
                                    tL_chatlists_joinChatlistInvite2.peers.addAll(arrayList4);
                                    tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistInvite2;
                                }
                            } else if (arrayList4.isEmpty()) {
                                TL_chatlists.TL_chatlists_hideChatlistUpdates tL_chatlists_hideChatlistUpdates = new TL_chatlists.TL_chatlists_hideChatlistUpdates();
                                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter2 = new TL_chatlists.TL_inputChatlistDialogFilter();
                                tL_chatlists_hideChatlistUpdates.chatlist = tL_inputChatlistDialogFilter2;
                                tL_inputChatlistDialogFilter2.filter_id = i;
                                eVar.getConnectionsManager().sendRequest(tL_chatlists_hideChatlistUpdates, null);
                                eVar.getMessagesController().i2(i);
                                so4Var.dismiss();
                                break;
                            } else {
                                TL_chatlists.TL_chatlists_joinChatlistUpdates tL_chatlists_joinChatlistUpdates = new TL_chatlists.TL_chatlists_joinChatlistUpdates();
                                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter3 = new TL_chatlists.TL_inputChatlistDialogFilter();
                                tL_chatlists_joinChatlistUpdates.chatlist = tL_inputChatlistDialogFilter3;
                                tL_inputChatlistDialogFilter3.filter_id = i;
                                tL_chatlists_joinChatlistUpdates.peers.addAll(arrayList4);
                                tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistUpdates;
                            }
                            zm5 parentLayout = eVar.getParentLayout();
                            if (z) {
                                if (parentLayout != null) {
                                    e lastFragment = parentLayout.getLastFragment();
                                    byte b5 = 2;
                                    if (lastFragment instanceof cv1) {
                                        cv1 cv1Var = (cv1) lastFragment;
                                        cv1Var.h6();
                                        undoView = cv1Var.N3;
                                    } else if (lastFragment instanceof gk3) {
                                        undoView = ((gk3) lastFragment).v3();
                                    } else if (lastFragment instanceof FiltersSetupActivity) {
                                        undoView = ((FiltersSetupActivity) lastFragment).c0();
                                    } else if (lastFragment instanceof qg4) {
                                        List fragmentStack = parentLayout.getFragmentStack();
                                        if (fragmentStack.size() >= 2 && (dp1.m(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                            FiltersSetupActivity filtersSetupActivity2 = (FiltersSetupActivity) dp1.m(2, fragmentStack);
                                            lastFragment.finishFragment();
                                            undoView = filtersSetupActivity2.c0();
                                        }
                                    }
                                    UndoView undoView2 = undoView;
                                    if (undoView2 == null) {
                                        so4Var.g2.a(true);
                                        so4Var.u2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new fn0(so4Var, lastFragment, arrayList4, b2));
                                        break;
                                    } else {
                                        ArrayList arrayList5 = new ArrayList();
                                        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                                            arrayList5.add(Long.valueOf(ig3.m((TLRPC.InputPeer) arrayList4.get(i3))));
                                        }
                                        ef7 messagesController = eVar.getMessagesController();
                                        ArrayList arrayList6 = messagesController.I0;
                                        messagesController.H0 = new ArrayList(messagesController.G0);
                                        int i4 = 0;
                                        while (i4 < messagesController.H0.size()) {
                                            if (((ke7) messagesController.H0.get(i4)).a == i) {
                                                messagesController.H0.remove(i4);
                                                i4--;
                                            }
                                            i4++;
                                        }
                                        arrayList6.clear();
                                        arrayList6.addAll(arrayList5);
                                        boolean isEmpty = arrayList6.isEmpty();
                                        boolean z2 = !isEmpty;
                                        messagesController.getNotificationCenter().k(lq7.N2, new Object[0]);
                                        if (!isEmpty) {
                                            messagesController.getNotificationCenter().k(3, new Object[0]);
                                        }
                                        Pair pair = new Pair(new e74(messagesController, i, z2, b5), new vec((byte) 28, messagesController, z2));
                                        undoView2.k(0L, 88, so4Var.X1, Integer.valueOf(arrayList4.size()), new uf4((byte) 6, (Object) so4Var, (Object) pair, (TLObject) tL_chatlists_joinChatlistInvite), (Runnable) pair.second);
                                        so4Var.v2 = true;
                                        so4Var.dismiss();
                                        eVar.getMessagesController().i2(i);
                                        break;
                                    }
                                }
                            } else if (parentLayout != null) {
                                ux1 ux1Var = new ux1((Object) so4Var, (Object) arrayList4, (byte) 22);
                                ko4 ko4Var = tL_chatlists_chatlistUpdates != null ? new ko4(ux1Var, parentLayout) : new ko4(parentLayout, ux1Var);
                                int i5 = 0;
                                while (true) {
                                    if (i5 < arrayList4.size()) {
                                        if (so4Var.c2.contains(Long.valueOf(ig3.m((TLRPC.InputPeer) arrayList4.get(i5))))) {
                                            i5++;
                                        } else {
                                            boolean[] zArr = new boolean[1];
                                            eVar.getMessagesController().q0(1, zArr);
                                            if (zArr[0]) {
                                                eVar.getNotificationCenter().k(3, new Object[0]);
                                            }
                                        }
                                    }
                                }
                                so4Var.g2.a(true);
                                so4Var.u2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new yw3(so4Var, ko4Var, (byte) 5));
                                break;
                            }
                        } else {
                            oo4 oo4Var2 = so4Var.g2;
                            int i6 = -so4Var.x2;
                            so4Var.x2 = i6;
                            hl.B3(i6, oo4Var2, null);
                            yw0.E.a();
                            break;
                        }
                    } else {
                        so4Var.dismiss();
                        break;
                    }
                }
                break;
            case 20:
                tr4 tr4Var = (tr4) obj;
                ArrayList arrayList7 = tr4Var.H;
                if (tr4Var.e()) {
                    sr4 sr4Var = tr4Var.J;
                    if (sr4Var != null && (mj3Var = ((jj3) sr4Var).a.D0) != null) {
                        mj3Var.S(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (tr4Var.J != null && ((ti4) arrayList7.get(i7)).h) {
                            ((jj3) tr4Var.J).a((ti4) arrayList7.get(i7));
                        }
                    }
                    tr4Var.d();
                    break;
                } else {
                    Runnable runnable2 = tr4Var.E;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    } else {
                        tr4Var.r.getText().clear();
                        break;
                    }
                }
                break;
            case 21:
                ((e52) obj).run();
                break;
            case 22:
                ((e52) obj).run();
                break;
            case 23:
                ((kx4) ((jx4) obj)).r.dismiss();
                break;
            case 24:
                gy4 gy4Var = (gy4) obj;
                TextView textView = gy4Var.t1;
                jw5 I = jw5.I(gy4Var.c, gy4Var.J0, textView);
                int[] iArr = gy4.G1;
                for (int i8 = 0; i8 < 6; i8++) {
                    int i9 = iArr[i8];
                    I.h(new tl3((Object) gy4Var, i9, (byte) 10), xd6.G(i9 / 3600, "GiftOfferHours", new Object[0]), i9 == gy4Var.B1);
                }
                I.Y(5);
                gy4Var.C0(textView, I, true);
                break;
            case 25:
                ty4 ty4Var = (ty4) obj;
                LinkedHashMap linkedHashMap = ty4Var.Z1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(linkedHashMap.values());
                    ty4Var.dismiss();
                    ty4Var.U1.c.a(arrayList8);
                    break;
                }
                break;
            case 26:
                tz4 tz4Var = (tz4) obj;
                tz4Var.E0();
                tz4Var.dismiss();
                break;
            case 27:
                ((ya5) obj).dismiss();
                break;
            case 28:
                mc5 mc5Var = (mc5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                mc5Var.O.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                break;
            default:
                ((tc5) obj).f(false);
                break;
        }
    }
}
