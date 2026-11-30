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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vf4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        TL_stars.StarsTransaction starsTransaction;
        TL_stars.StarsAmount starsAmount;
        TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 2;
        SurfaceTexture surfaceTexture = null;
        byte b4 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                qg4 qg4Var = (qg4) obj2;
                qg4Var.getClass();
                qg4Var.r0(((TL_chatlists.TL_chatlists_exportedChatlistInvite) obj).invite);
                break;
            case 1:
                ug4 ug4Var = (ug4) obj2;
                ybb ybbVar = (ybb) obj;
                ug4Var.a();
                ug4Var.e(ybbVar);
                xg4 xg4Var = ug4Var.K;
                xg4Var.h1 = ybbVar;
                xg4Var.j();
                break;
            case 2:
                ((ug4) obj2).K.f1 = (wg4) obj;
                break;
            case 3:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                if (((TLRPC.TL_messages_toggleDialogFilterTags) obj).enabled && !filtersSetupActivity.y) {
                    filtersSetupActivity.y = true;
                    filtersSetupActivity.e0(new fi4(filtersSetupActivity, (byte) 3));
                    break;
                }
                break;
            case 4:
                FiltersSetupActivity filtersSetupActivity2 = ((mi4) obj2).e;
                filtersSetupActivity2.getMessagesController().M0.remove((TLRPC.TL_dialogFilterSuggested) obj);
                filtersSetupActivity2.getNotificationCenter().k(lq7.N2, new Object[0]);
                break;
            case 5:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                try {
                    taskCompletionSource.setResult(((FirebaseMessaging) obj2).a());
                    break;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 6:
                ((sl4) obj2).e(0.0f, 240L, (Runnable) obj);
                break;
            case 7:
                zm4 zm4Var = (zm4) obj2;
                xh8 xh8Var = (xh8) obj;
                th8 th8Var = zm4Var.b;
                if (zm4Var.l == xh8Var) {
                    ImageView imageView = zm4Var.n;
                    if (imageView != null && imageView.getVisibility() == 0) {
                        xh8Var.setFirstFrameCallback(new om4(zm4Var, b2));
                    }
                    if (th8Var.X()) {
                        th8Var.j();
                        break;
                    } else if (!th8Var.i()) {
                        th8Var.g(th8Var.k());
                        break;
                    }
                }
                break;
            case 8:
                zm4 zm4Var2 = (zm4) obj2;
                ngc ngcVar = (ngc) obj;
                zm4Var2.m();
                xh8 xh8Var2 = zm4Var2.l;
                zm4Var2.l = null;
                if (xh8Var2 != null) {
                    hl.C2(xh8Var2);
                    SurfaceTexture surfaceTexture2 = xh8Var2.a;
                    xh8Var2.a = null;
                    surfaceTexture = surfaceTexture2;
                }
                ngcVar.a(surfaceTexture);
                break;
            case 9:
                ((so4) obj2).u2 = -1;
                ((Runnable) ((Pair) obj).first).run();
                break;
            case 10:
                ((ux1) obj2).a((e) obj);
                break;
            case 11:
                ((ez4) obj2).j().g0((TLRPC.TL_error) obj, false);
                break;
            case 12:
                kz4 kz4Var = (kz4) obj2;
                kz4Var.getClass();
                if (!((TL_stars.SavedStarGift) obj).unsaved) {
                    kz4Var.G.setVisibility(8);
                    break;
                }
                break;
            case 13:
                q35 q35Var = (q35) obj2;
                TLObject tLObject = (TLObject) obj;
                int i = q35Var.a;
                if (r35.b[i] == q35Var) {
                    if (tLObject instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject;
                        ef7.s1(i).j4(starsStatus.users, false);
                        ef7.s1(i).c4(starsStatus.chats, false);
                        ArrayList<TL_stars.StarsTransaction> arrayList = starsStatus.history;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TL_stars.StarsTransaction starsTransaction2 = arrayList.get(i2);
                                i2++;
                                starsTransaction = starsTransaction2;
                                String str = q35Var.g;
                                if (str != null) {
                                    if (str.equals(starsTransaction.id)) {
                                    }
                                } else if (starsTransaction != null && starsTransaction.id != null && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment) && (starsAmount = starsTransaction.amount) != null && starsAmount.amount < 0 && starsTransaction.date >= q35Var.d - 120 && !r35.e(i).contains(starsTransaction.id)) {
                                }
                            } else {
                                starsTransaction = null;
                            }
                        }
                        if (starsTransaction != null) {
                            if (q35Var.g == null) {
                                String str2 = starsTransaction.id;
                                q35Var.g = str2;
                                HashSet e2 = r35.e(i);
                                if (e2.add(str2)) {
                                    if (e2.size() > 100) {
                                        Iterator it = e2.iterator();
                                        while (e2.size() > 100 && it.hasNext()) {
                                            if (!((String) it.next()).equals(str2)) {
                                                it.remove();
                                            }
                                        }
                                    }
                                    ef7.s1(i).Y3.edit().putStringSet("gram_earnings_wallet_withdraws", new HashSet(e2)).apply();
                                }
                            }
                            e1b v = e1b.v(i, true);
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
                            lq7.f(i).k(lq7.A3, new Object[0]);
                            if (!starsTransaction.pending) {
                                q35Var.h = true;
                                e1b.v(i, true).L();
                                kt0.g(i).j(wec.h(i).e(), true);
                                c.D(i).M();
                                e eVar = (e) q35Var.f.get();
                                if (eVar != null && eVar.getParentActivity() != null && LaunchActivity.Q() == eVar) {
                                    long j = q35Var.c;
                                    e31 b0 = e31.b0(eVar);
                                    String a0 = xd6.a0(null, null, 2131749263, c.w(j, false));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131749262, null));
                                    r35.f(spannableStringBuilder, "⚙", R.drawable.msg_settings, -1);
                                    r35.f(spannableStringBuilder, "💎", R.drawable.mini_gram_16, xrb.v6);
                                    w21 L = b0.L(R.raw.contact_check, a0, spannableStringBuilder, xd6.M0(2131747536, null), new bw1(eVar, b3));
                                    L.j = 5000;
                                    L.j();
                                    break;
                                }
                            }
                        }
                    }
                    hl.e3(new m35(q35Var, b4), 4000L);
                    break;
                }
                break;
            case 14:
                c cVar = (c) obj2;
                c.S("enable backup: ready! getting secret phrase...");
                cVar.F(false, true, false, new af2((Object) cVar, obj, (byte) 17));
                break;
            case 15:
                ef7.s1(((c) obj2).a).Y3((TLRPC.Updates) obj, false);
                break;
            case 16:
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
                        walletEngine2.emulateRotateKey(new iv4(cVar2, pVar));
                        break;
                    }
                }
            case 17:
                boolean[] zArr = (boolean[]) obj2;
                v35 v35Var = (v35) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    v35Var.run();
                    break;
                }
                break;
            case 18:
                ((h55) obj2).h((TL_wallet.walletStakingInfo) obj);
                break;
            case 19:
                ef7.s1(((a75) obj2).a).Y3((TLRPC.Updates) obj, false);
                break;
            case 20:
                n75 n75Var = (n75) obj2;
                fn7 fn7Var = (fn7) obj;
                if (!n75Var.e) {
                    fn7Var.d0 = true;
                    Runnable runnable = n75Var.g;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 21:
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = ((lb5) obj2).R3;
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    if (((mc5) arrayList4.get(i5)).x != null) {
                        arrayList3.remove(((mc5) arrayList4.get(i5)).x);
                    }
                }
                for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                    fd2 fd2Var = (fd2) arrayList3.get(i6);
                    if (fd2Var.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, fd2Var.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().removeRemoteSink(fd2Var.a, fd2Var.b);
                    }
                }
                break;
            case 22:
                lb5 lb5Var = (lb5) obj2;
                lq7.f(lb5Var.n1.a).k(76, 6, ((TLRPC.TL_error) obj).text);
                lb5Var.dismiss();
                break;
            case 23:
                ((GroupCallMessagesController) obj2).lambda$sendCallMessage$5((String) obj);
                break;
            case 24:
                mc5 mc5Var = (mc5) obj2;
                Bitmap bitmap = (Bitmap) obj;
                HashMap hashMap = mc5Var.G.h;
                fd2 fd2Var2 = mc5Var.x;
                boolean z = fd2Var2.b;
                TLRPC.GroupCallParticipant groupCallParticipant = fd2Var2.a;
                hashMap.put(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint, bitmap);
                break;
            case 25:
                mc5 mc5Var2 = (mc5) obj;
                ((od5) obj2).getClass();
                mc5Var2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setListener(new kc5(mc5Var2, b2)).setDuration(150L).start();
                break;
            case 26:
                ((pf5) obj2).f0((TLRPC.TL_error) obj);
                break;
            case 27:
                TLObject tLObject2 = (TLObject) obj;
                pf5 pf5Var = ((lf5) obj2).a.h;
                if (tLObject2 != null) {
                    pf5Var.h0((TLRPC.TL_messages_stickerSet) tLObject2);
                    break;
                } else {
                    pf5Var.h0(null);
                    break;
                }
            case 28:
                lf5 lf5Var = (lf5) obj2;
                String str3 = (String) obj;
                mf5 mf5Var = lf5Var.a;
                mf5Var.e = str3;
                TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                tL_inputStickerSetShortName.short_name = str3;
                mf5Var.c = mf5Var.h.getConnectionsManager().sendRequest(tL_messages_getStickerSet, new yw3(lf5Var, str3, (byte) 10), 66);
                break;
            default:
                of5 of5Var = (of5) obj2;
                String str4 = (String) obj;
                of5Var.h = str4;
                pf5 pf5Var2 = of5Var.r;
                if (pf5Var2.O) {
                    TLRPC.TL_messages_searchEmojiStickerSets tL_messages_searchEmojiStickerSets = new TLRPC.TL_messages_searchEmojiStickerSets();
                    tL_messages_searchEmojiStickerSets.q = str4;
                    tL_messages_searchStickerSets = tL_messages_searchEmojiStickerSets;
                } else {
                    TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets2 = new TLRPC.TL_messages_searchStickerSets();
                    tL_messages_searchStickerSets2.q = str4;
                    tL_messages_searchStickerSets = tL_messages_searchStickerSets2;
                }
                of5Var.n = pf5Var2.getConnectionsManager().sendRequest(tL_messages_searchStickerSets, new n85(of5Var, str4, str4, b4), 66);
                break;
        }
    }
}
