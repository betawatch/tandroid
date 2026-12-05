// default package

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import android.widget.ImageView;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vh4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TL_stars.StarsTransaction starsTransaction;
        TL_stars.StarsAmount starsAmount;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 2;
        SurfaceTexture surfaceTexture = null;
        byte b4 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ri4 ri4Var = (ri4) obj2;
                qd qdVar = (qd) obj;
                qg7 qg7Var = ri4Var.r;
                if (qdVar != null) {
                    try {
                        qdVar.dismiss();
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                }
                ri4Var.getMessagesController().t4(qg7Var);
                ak7 messagesStorage = ri4Var.getMessagesStorage();
                messagesStorage.a.b(new fd7(messagesStorage, qg7Var, (byte) 24));
                ri4Var.finishFragment();
                break;
            case 1:
                ri4 ri4Var2 = (ri4) obj2;
                ri4Var2.getClass();
                ri4Var2.s0(((TL_chatlists.TL_chatlists_exportedChatlistInvite) obj).invite);
                break;
            case 2:
                vi4 vi4Var = (vi4) obj2;
                kfb kfbVar = (kfb) obj;
                vi4Var.a();
                vi4Var.e(kfbVar);
                zi4 zi4Var = vi4Var.K;
                zi4Var.h1 = kfbVar;
                zi4Var.j();
                break;
            case 3:
                ((vi4) obj2).K.f1 = (xi4) obj;
                break;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                if (((TLRPC.TL_messages_toggleDialogFilterTags) obj).enabled && !filtersSetupActivity.y) {
                    filtersSetupActivity.y = true;
                    filtersSetupActivity.f0(new hk4(filtersSetupActivity, (byte) 3));
                    break;
                }
                break;
            case 5:
                FiltersSetupActivity filtersSetupActivity2 = ((nk4) obj2).e;
                filtersSetupActivity2.getMessagesController().O0.remove((TLRPC.TL_dialogFilterSuggested) obj);
                filtersSetupActivity2.getNotificationCenter().k(rt7.P2, new Object[0]);
                break;
            case 6:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                try {
                    taskCompletionSource.setResult(((FirebaseMessaging) obj2).a());
                    break;
                } catch (Exception e2) {
                    taskCompletionSource.setException(e2);
                    return;
                }
            case 7:
                ((tn4) obj2).e(0.0f, 240L, (Runnable) obj);
                break;
            case 8:
                zo4 zo4Var = (zo4) obj2;
                al8 al8Var = (al8) obj;
                wk8 wk8Var = zo4Var.b;
                if (zo4Var.l == al8Var) {
                    ImageView imageView = zo4Var.n;
                    if (imageView != null && imageView.getVisibility() == 0) {
                        al8Var.setFirstFrameCallback(new po4(zo4Var, b2));
                    }
                    if (wk8Var.U()) {
                        wk8Var.j();
                        break;
                    } else if (!wk8Var.g()) {
                        wk8Var.d(wk8Var.k());
                        break;
                    }
                }
                break;
            case 9:
                zo4 zo4Var2 = (zo4) obj2;
                fkc fkcVar = (fkc) obj;
                zo4Var2.m();
                al8 al8Var2 = zo4Var2.l;
                zo4Var2.l = null;
                if (al8Var2 != null) {
                    pl.D2(al8Var2);
                    SurfaceTexture surfaceTexture2 = al8Var2.a;
                    al8Var2.a = null;
                    surfaceTexture = surfaceTexture2;
                }
                fkcVar.a(surfaceTexture);
                break;
            case 10:
                ((rq4) obj2).q2 = -1;
                ((Runnable) ((Pair) obj).first).run();
                break;
            case 11:
                ((ty1) obj2).a((e) obj);
                break;
            case 12:
                ((e15) obj2).j().g0((TLRPC.TL_error) obj, false);
                break;
            case 13:
                k15 k15Var = (k15) obj2;
                k15Var.getClass();
                if (!((TL_stars.SavedStarGift) obj).unsaved) {
                    k15Var.G.setVisibility(8);
                    break;
                }
                break;
            case 14:
                r55 r55Var = (r55) obj2;
                TLObject tLObject = (TLObject) obj;
                int i = r55Var.a;
                if (s55.b[i] == r55Var) {
                    if (tLObject instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject;
                        kh7.s1(i).k4(starsStatus.users, false);
                        kh7.s1(i).d4(starsStatus.chats, false);
                        ArrayList<TL_stars.StarsTransaction> arrayList = starsStatus.history;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TL_stars.StarsTransaction starsTransaction2 = arrayList.get(i2);
                                i2++;
                                starsTransaction = starsTransaction2;
                                String str = r55Var.g;
                                if (str != null) {
                                    if (str.equals(starsTransaction.id)) {
                                    }
                                } else if (starsTransaction != null && starsTransaction.id != null && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment) && (starsAmount = starsTransaction.amount) != null && starsAmount.amount < 0 && starsTransaction.date >= r55Var.d - 120 && !s55.e(i).contains(starsTransaction.id)) {
                                }
                            } else {
                                starsTransaction = null;
                            }
                        }
                        if (starsTransaction != null) {
                            if (r55Var.g == null) {
                                String str2 = starsTransaction.id;
                                r55Var.g = str2;
                                HashSet e3 = s55.e(i);
                                if (e3.add(str2)) {
                                    if (e3.size() > 100) {
                                        Iterator it = e3.iterator();
                                        while (e3.size() > 100 && it.hasNext()) {
                                            if (!((String) it.next()).equals(str2)) {
                                                it.remove();
                                            }
                                        }
                                    }
                                    kh7.s1(i).a4.edit().putStringSet("gram_earnings_wallet_withdraws", new HashSet(e3)).apply();
                                }
                            }
                            o4b v = o4b.v(i, true);
                            int[] iArr = {0, 2};
                            for (int i3 = 0; i3 < 2; i3++) {
                                ArrayList arrayList2 = v.q[iArr[i3]];
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= arrayList2.size()) {
                                        arrayList2.add(0, starsTransaction);
                                    } else if (starsTransaction.id.equals(((TL_stars.StarsTransaction) arrayList2.get(i4)).id)) {
                                        arrayList2.set(i4, starsTransaction);
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            rt7.f(i).k(rt7.C3, new Object[0]);
                            if (!starsTransaction.pending) {
                                r55Var.h = true;
                                o4b.v(i, true).L();
                                ju0.g(i).j(nic.h(i).e(), true);
                                c.D(i).M();
                                e eVar = (e) r55Var.f.get();
                                if (eVar != null && eVar.getParentActivity() != null && LaunchActivity.Q() == eVar) {
                                    long j = r55Var.c;
                                    c41 b0 = c41.b0(eVar);
                                    String a0 = ag6.a0(null, null, 2131749263, c.w(j, false));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131749262, null));
                                    s55.f(spannableStringBuilder, "⚙", R.drawable.msg_settings, -1);
                                    s55.f(spannableStringBuilder, "💎", R.drawable.mini_gram_16, lvb.v6);
                                    u31 L = b0.L(R.raw.contact_check, a0, spannableStringBuilder, ag6.M0(2131747491, null), new ax1(eVar, b3));
                                    L.j = 5000;
                                    L.j();
                                    break;
                                }
                            }
                        }
                    }
                    pl.f3(new n55(r55Var, b4), 4000L);
                    break;
                }
                break;
            case 15:
                c cVar = (c) obj2;
                c.S("enable backup: ready! getting secret phrase...");
                cVar.F(false, true, false, new gg2((Object) cVar, obj, (byte) 17));
                break;
            case 16:
                kh7.s1(((c) obj2).a).Z3((TLRPC.Updates) obj, false);
                break;
            case 17:
                c cVar2 = (c) obj2;
                p pVar = (p) obj;
                c.S("emulate disable backup: ready");
                if (cVar2.A() <= 0) {
                    pVar.a(500000L, null);
                    break;
                } else {
                    WalletEngine2 walletEngine2 = cVar2.b;
                    if (walletEngine2 == null) {
                        c.m("emulate disable backup: no engine!");
                        pVar.a(null, "NULL_ENGINE");
                        break;
                    } else {
                        walletEngine2.emulateRotateKey(new ix4(cVar2, pVar));
                        break;
                    }
                }
            case 18:
                boolean[] zArr = (boolean[]) obj2;
                w55 w55Var = (w55) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    w55Var.run();
                    break;
                }
                break;
            case 19:
                ((i75) obj2).h((TL_wallet.walletStakingInfo) obj);
                break;
            case 20:
                kh7.s1(((b95) obj2).a).Z3((TLRPC.Updates) obj, false);
                break;
            case 21:
                o95 o95Var = (o95) obj2;
                gp7 gp7Var = (gp7) obj;
                if (!o95Var.e) {
                    gp7Var.c0 = true;
                    Runnable runnable = o95Var.g;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 22:
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = ((nd5) obj2).N3;
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    if (((ne5) arrayList4.get(i5)).x != null) {
                        arrayList3.remove(((ne5) arrayList4.get(i5)).x);
                    }
                }
                for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                    me2 me2Var = (me2) arrayList3.get(i6);
                    if (me2Var.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, me2Var.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().removeRemoteSink(me2Var.a, me2Var.b);
                    }
                }
                break;
            case 23:
                nd5 nd5Var = (nd5) obj2;
                rt7.f(nd5Var.j1.a).k(78, 6, ((TLRPC.TL_error) obj).text);
                nd5Var.dismiss();
                break;
            case 24:
                ((GroupCallMessagesController) obj2).lambda$sendCallMessage$5((String) obj);
                break;
            case 25:
                ne5 ne5Var = (ne5) obj2;
                Bitmap bitmap = (Bitmap) obj;
                HashMap hashMap = ne5Var.G.h;
                me2 me2Var2 = ne5Var.x;
                boolean z = me2Var2.b;
                TLRPC.GroupCallParticipant groupCallParticipant = me2Var2.a;
                hashMap.put(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint, bitmap);
                break;
            case 26:
                ne5 ne5Var2 = (ne5) obj;
                ((pf5) obj2).getClass();
                ne5Var2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setListener(new le5(ne5Var2, b2)).setDuration(150L).start();
                break;
            case 27:
                ((qh5) obj2).g0((TLRPC.TL_error) obj);
                break;
            case 28:
                TLObject tLObject2 = (TLObject) obj;
                qh5 qh5Var = ((lh5) obj2).a.h;
                if (tLObject2 != null) {
                    qh5Var.i0((TLRPC.TL_messages_stickerSet) tLObject2);
                    break;
                } else {
                    qh5Var.i0(null);
                    break;
                }
            default:
                lh5 lh5Var = (lh5) obj2;
                String str3 = (String) obj;
                mh5 mh5Var = lh5Var.a;
                mh5Var.e = str3;
                TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                tL_inputStickerSetShortName.short_name = str3;
                mh5Var.c = mh5Var.h.getConnectionsManager().sendRequest(tL_messages_getStickerSet, new ry3(lh5Var, str3, (byte) 10), 66);
                break;
        }
    }
}
