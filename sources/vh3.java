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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vh3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        xj3 xj3Var;
        TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite;
        ul3 ul3Var;
        byte b = this.a;
        byte b2 = 5;
        UndoView undoView = null;
        final byte b3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                final yh3 yh3Var = (yh3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yh3Var.getContext());
                String M0 = fi6.M0(2131752057, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = fi6.M0(2131752055, null);
                final byte b4 = 0;
                alertDialog$Builder.g(fi6.M0(2131752564, null), new vd() { // from class: wh3
                    @Override // vd
                    public final void o(de deVar2, int i) {
                        byte b5 = b4;
                        yh3 yh3Var2 = yh3Var;
                        switch (b5) {
                            case 0:
                                yh3Var2.dismiss();
                                break;
                            default:
                                yh3Var2.dismiss();
                                r37 r37Var = yh3Var2.Q1;
                                ((l81) r37Var.c).g0(yh3Var2.P1, yh3Var2.S1, yh3Var2.X1);
                                break;
                        }
                    }
                });
                alertDialog$Builder.j(fi6.M0(2131752060, null), new vd() { // from class: wh3
                    @Override // vd
                    public final void o(de deVar2, int i) {
                        byte b5 = b3;
                        yh3 yh3Var2 = yh3Var;
                        switch (b5) {
                            case 0:
                                yh3Var2.dismiss();
                                break;
                            default:
                                yh3Var2.dismiss();
                                r37 r37Var = yh3Var2.Q1;
                                ((l81) r37Var.c).g0(yh3Var2.P1, yh3Var2.S1, yh3Var2.X1);
                                break;
                        }
                    }
                });
                deVar.show();
                deVar.i();
                break;
            case 1:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj)[0];
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                    break;
                }
                break;
            case 2:
                ym3 ym3Var = (ym3) obj;
                ij7.s1(ym3Var.G).s.clear();
                ij7.e1().edit().remove("installReferer").commit();
                ym3Var.f();
                break;
            case 3:
                db9 db9Var = ((ln3) obj).f;
                if (!db9Var.b()) {
                    db9Var.setProgress(0.0f);
                    db9Var.d();
                    break;
                }
                break;
            case 4:
                ((xf3) obj).run();
                break;
            case 5:
                ((ct3) obj).a();
                break;
            case 6:
                ((j14) obj).C0();
                break;
            case 7:
                Runnable runnable = ((v14) obj).R;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 8:
                w34 w34Var = (w34) obj;
                m54 m54Var = w34Var.G;
                ArrayList arrayList = m54Var.o1;
                if (arrayList != null && !arrayList.isEmpty() && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null) {
                    ij7.s1(m54Var.d1).b4.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                    w34 w34Var2 = m54Var.S;
                    if (w34Var2 != null) {
                        w34Var2.q(1, 3);
                    }
                    r34 r34Var = m54Var.J;
                    if (r34Var != null) {
                        r34Var.p(m54Var.getEmojipacks());
                    }
                    w34Var.H();
                    break;
                }
                break;
            case 9:
                cc4 cc4Var = (cc4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = cc4Var.getStickerSet();
                m54 m54Var2 = ((h54) obj).R;
                LongSparseArray longSparseArray = m54Var2.z1;
                LongSparseArray longSparseArray2 = m54Var2.A1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (cc4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        m54Var2.u1.i(cc4Var.getStickerSet());
                        break;
                    } else {
                        cc4Var.b(true, true);
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        m54Var2.u1.q(cc4Var.getStickerSet());
                        break;
                    }
                }
                break;
            case 10:
                ((ek5) obj).dismiss();
                break;
            case 11:
                ((kc0) obj).y0();
                break;
            case 12:
                ((xi4) obj).T0();
                break;
            case 13:
                ((xi4) ((kd) obj).b).dismiss();
                break;
            case 14:
                db9 db9Var2 = (db9) ((kd) obj).b;
                if (!db9Var2.b()) {
                    db9Var2.setProgress(0.0f);
                    db9Var2.d();
                    break;
                }
                break;
            case 15:
                ((ej4) obj).c();
                break;
            case 16:
                dk4 dk4Var = (dk4) ((sp0) obj).e;
                if (dk4Var.B0 && (xj3Var = dk4Var.E0) != null) {
                    xj3Var.run();
                    break;
                }
                break;
            case 17:
                bl4 bl4Var = (bl4) obj;
                lh6 lh6Var = bl4Var.s;
                if ((!bl4Var.r || lh6Var.c()) && bl4Var.y != null) {
                    bl4Var.r = true;
                    lh6Var.b = -1L;
                    lh6Var.c = -1L;
                    bl4Var.n.invalidate();
                    xi4.V0(bl4Var.I, bl4Var.y, new ty3((Object) bl4Var, (byte) 29));
                    break;
                }
                break;
            case 18:
                db9 db9Var3 = ((cl4) obj).a;
                if (!db9Var3.b()) {
                    db9Var3.setProgress(0.0f);
                    db9Var3.d();
                    break;
                }
                break;
            case 19:
                final fl4 fl4Var = (fl4) obj;
                bl4 bl4Var2 = (bl4) view.getParent();
                final ni7 currentFilter = bl4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = fl4Var.e;
                q06 K = q06.K(filtersSetupActivity, bl4Var2);
                final byte b5 = 0;
                K.b(R.drawable.msg_edit, fi6.M0(2131750738, null), new Runnable() { // from class: el4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b6 = b5;
                        ni7 ni7Var = currentFilter;
                        fl4 fl4Var2 = fl4Var;
                        switch (b6) {
                            case 0:
                                boolean z = ni7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = fl4Var2.e;
                                if (!z) {
                                    filtersSetupActivity2.presentFragment(new kj4(ni7Var, null));
                                    break;
                                } else {
                                    Context context = fl4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new za6(3, i, null, context, filtersSetupActivity2));
                                    break;
                                }
                            default:
                                boolean c = ni7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = fl4Var2.e;
                                if (!c) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                    String M02 = fi6.M0(2131750749, null);
                                    de deVar2 = alertDialog$Builder2.a;
                                    deVar2.S = M02;
                                    deVar2.U = fi6.M0(2131750748, null);
                                    alertDialog$Builder2.g(fi6.M0(2131752564, null), null);
                                    alertDialog$Builder2.j(fi6.M0(2131751557, null), new s64(fl4Var2, ni7Var, (byte) 3));
                                    filtersSetupActivity3.showDialog(deVar2);
                                    TextView textView = (TextView) deVar2.d(-1);
                                    if (textView != null) {
                                        xyb.X(textView, vxb.k7, null);
                                        break;
                                    }
                                } else {
                                    kr4.W0(filtersSetupActivity3, ni7Var.a, new sm3(fl4Var2, (byte) 8));
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_delete, fi6.M0(2131750746, null), new Runnable() { // from class: el4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b6 = b3;
                        ni7 ni7Var = currentFilter;
                        fl4 fl4Var2 = fl4Var;
                        switch (b6) {
                            case 0:
                                boolean z = ni7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = fl4Var2.e;
                                if (!z) {
                                    filtersSetupActivity2.presentFragment(new kj4(ni7Var, null));
                                    break;
                                } else {
                                    Context context = fl4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new za6(3, i, null, context, filtersSetupActivity2));
                                    break;
                                }
                            default:
                                boolean c = ni7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = fl4Var2.e;
                                if (!c) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                    String M02 = fi6.M0(2131750749, null);
                                    de deVar2 = alertDialog$Builder2.a;
                                    deVar2.S = M02;
                                    deVar2.U = fi6.M0(2131750748, null);
                                    alertDialog$Builder2.g(fi6.M0(2131752564, null), null);
                                    alertDialog$Builder2.j(fi6.M0(2131751557, null), new s64(fl4Var2, ni7Var, (byte) 3));
                                    filtersSetupActivity3.showDialog(deVar2);
                                    TextView textView = (TextView) deVar2.d(-1);
                                    if (textView != null) {
                                        xyb.X(textView, vxb.k7, null);
                                        break;
                                    }
                                } else {
                                    kr4.W0(filtersSetupActivity3, ni7Var.a, new sm3(fl4Var2, (byte) 8));
                                    break;
                                }
                                break;
                        }
                    }
                }, true);
                if (fi6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.b1(bl4Var2, false));
                K.c0();
                break;
            case 20:
                kr4 kr4Var = (kr4) obj;
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = kr4Var.R1;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = kr4Var.Q1;
                ArrayList arrayList2 = kr4Var.Z1;
                boolean z = kr4Var.S1;
                ArrayList arrayList3 = kr4Var.X1;
                int i = kr4Var.P1;
                e eVar = kr4Var.n1;
                gr4 gr4Var = kr4Var.c2;
                if (gr4Var == null || !gr4Var.r) {
                    if (arrayList3 == null) {
                        kr4Var.dismiss();
                        break;
                    } else if (!arrayList3.isEmpty() || z) {
                        if (!arrayList2.isEmpty() || !(chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite)) {
                            ArrayList arrayList4 = new ArrayList();
                            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                long n = ri3.n((TLRPC.Peer) arrayList3.get(i2));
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
                                    kr4Var.dismiss();
                                    break;
                                } else {
                                    TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite2 = new TL_chatlists.TL_chatlists_joinChatlistInvite();
                                    tL_chatlists_joinChatlistInvite2.slug = kr4Var.O1;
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
                                kr4Var.dismiss();
                                break;
                            } else {
                                TL_chatlists.TL_chatlists_joinChatlistUpdates tL_chatlists_joinChatlistUpdates = new TL_chatlists.TL_chatlists_joinChatlistUpdates();
                                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter3 = new TL_chatlists.TL_inputChatlistDialogFilter();
                                tL_chatlists_joinChatlistUpdates.chatlist = tL_inputChatlistDialogFilter3;
                                tL_inputChatlistDialogFilter3.filter_id = i;
                                tL_chatlists_joinChatlistUpdates.peers.addAll(arrayList4);
                                tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistUpdates;
                            }
                            dr5 parentLayout = eVar.getParentLayout();
                            if (z) {
                                if (parentLayout != null) {
                                    e lastFragment = parentLayout.getLastFragment();
                                    byte b6 = 2;
                                    if (lastFragment instanceof gw1) {
                                        gw1 gw1Var = (gw1) lastFragment;
                                        gw1Var.h6();
                                        undoView = gw1Var.N3;
                                    } else if (lastFragment instanceof nm3) {
                                        undoView = ((nm3) lastFragment).w3();
                                    } else if (lastFragment instanceof FiltersSetupActivity) {
                                        undoView = ((FiltersSetupActivity) lastFragment).e0();
                                    } else if (lastFragment instanceof kj4) {
                                        List fragmentStack = parentLayout.getFragmentStack();
                                        if (fragmentStack.size() >= 2 && (ds1.p(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                            FiltersSetupActivity filtersSetupActivity2 = (FiltersSetupActivity) ds1.p(2, fragmentStack);
                                            lastFragment.finishFragment();
                                            undoView = filtersSetupActivity2.e0();
                                        }
                                    }
                                    UndoView undoView2 = undoView;
                                    if (undoView2 == null) {
                                        kr4Var.c2.a(true);
                                        kr4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new oo0((Object) kr4Var, (Object) lastFragment, (Object) arrayList4, (byte) 26));
                                        break;
                                    } else {
                                        ArrayList arrayList5 = new ArrayList();
                                        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                                            arrayList5.add(Long.valueOf(ri3.m((TLRPC.InputPeer) arrayList4.get(i3))));
                                        }
                                        ij7 messagesController = eVar.getMessagesController();
                                        ArrayList arrayList6 = messagesController.K0;
                                        messagesController.J0 = new ArrayList(messagesController.I0);
                                        int i4 = 0;
                                        while (i4 < messagesController.J0.size()) {
                                            if (((ni7) messagesController.J0.get(i4)).a == i) {
                                                messagesController.J0.remove(i4);
                                                i4--;
                                            }
                                            i4++;
                                        }
                                        arrayList6.clear();
                                        arrayList6.addAll(arrayList5);
                                        boolean isEmpty = arrayList6.isEmpty();
                                        boolean z2 = !isEmpty;
                                        messagesController.getNotificationCenter().k(ov7.P2, new Object[0]);
                                        if (!isEmpty) {
                                            messagesController.getNotificationCenter().k(3, new Object[0]);
                                        }
                                        Pair pair = new Pair(new p94(messagesController, i, z2, b6), new vkc((byte) 28, messagesController, z2));
                                        undoView2.k(0L, 88, kr4Var.T1, Integer.valueOf(arrayList4.size()), new mj4((Object) kr4Var, (Object) tL_chatlists_joinChatlistInvite, (Object) pair, (byte) 3), (Runnable) pair.second);
                                        kr4Var.r2 = true;
                                        kr4Var.dismiss();
                                        eVar.getMessagesController().i2(i);
                                        break;
                                    }
                                }
                            } else if (parentLayout != null) {
                                tx1 tx1Var = new tx1((Object) kr4Var, (Object) arrayList4, (byte) 23);
                                cr4 cr4Var = tL_chatlists_chatlistUpdates != null ? new cr4(tx1Var, parentLayout) : new cr4(parentLayout, tx1Var);
                                int i5 = 0;
                                while (true) {
                                    if (i5 < arrayList4.size()) {
                                        if (kr4Var.Y1.contains(Long.valueOf(ri3.m((TLRPC.InputPeer) arrayList4.get(i5))))) {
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
                                kr4Var.c2.a(true);
                                kr4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new lz3(kr4Var, cr4Var, b2));
                                break;
                            }
                        } else {
                            gr4 gr4Var2 = kr4Var.c2;
                            int i6 = -kr4Var.t2;
                            kr4Var.t2 = i6;
                            bm.D3(i6, gr4Var2, null);
                            gy0.E.a();
                            break;
                        }
                    } else {
                        kr4Var.dismiss();
                        break;
                    }
                }
                break;
            case 21:
                mu4 mu4Var = (mu4) obj;
                ArrayList arrayList7 = mu4Var.H;
                if (mu4Var.e()) {
                    lu4 lu4Var = mu4Var.J;
                    if (lu4Var != null && (ul3Var = ((rl3) lu4Var).a.D0) != null) {
                        ul3Var.R(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (mu4Var.J != null && ((nl4) arrayList7.get(i7)).h) {
                            ((rl3) mu4Var.J).a((nl4) arrayList7.get(i7));
                        }
                    }
                    mu4Var.d();
                    break;
                } else {
                    Runnable runnable2 = mu4Var.E;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    } else {
                        mu4Var.r.getText().clear();
                        break;
                    }
                }
                break;
            case 22:
                ((l62) obj).run();
                break;
            case 23:
                ((l62) obj).run();
                break;
            case 24:
                ((i05) ((h05) obj)).r.dismiss();
                break;
            case 25:
                u05 u05Var = (u05) obj;
                w05 w05Var = u05Var.c;
                int i8 = (w05Var.w1 + 1) % 3;
                w05Var.w1 = i8;
                q05 q05Var = u05Var.b;
                if (q05Var != null) {
                    q05Var.b(i8, true);
                }
                w05Var.z0();
                break;
            case 26:
                e25 e25Var = (e25) obj;
                TextView textView = e25Var.p1;
                q06 I = q06.I(e25Var.c, e25Var.H0, textView);
                int[] iArr = e25.C1;
                for (int i9 = 0; i9 < 6; i9++) {
                    int i10 = iArr[i9];
                    I.h(new f33((Object) e25Var, i10, (byte) 12), fi6.G(i10 / 3600, "GiftOfferHours", new Object[0]), i10 == e25Var.x1);
                }
                I.Y(5);
                e25Var.w0(textView, I, true);
                break;
            case 27:
                r25 r25Var = (r25) obj;
                LinkedHashMap linkedHashMap = r25Var.V1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(linkedHashMap.values());
                    r25Var.dismiss();
                    r25Var.Q1.c.a(arrayList8);
                    break;
                }
                break;
            case 28:
                q35 q35Var = (q35) obj;
                q35Var.y0();
                q35Var.dismiss();
                break;
            default:
                ((ff5) obj).dismiss();
                break;
        }
    }
}
