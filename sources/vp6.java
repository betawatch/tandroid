// default package

import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.TextView;
import android.widget.Toast;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class vp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vp6(d07 d07Var, cz6 cz6Var, Runnable runnable) {
        this.a = (byte) 12;
        this.b = d07Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long U;
        long S;
        float f;
        float f2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        zda zdaVar;
        byte b = 18;
        byte b2 = 3;
        switch (this.a) {
            case 0:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    int i = mediaController.l0 + 1;
                    mediaController.l0 = i;
                    jjc jjcVar = mediaController.k0;
                    if (jjcVar != null) {
                        jjcVar.l0();
                    }
                    jjc jjcVar2 = new jjc(false, false);
                    mediaController.k0 = jjcVar2;
                    jjcVar2.K = new ed(mediaController, i, (byte) 10);
                    jjcVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    break;
                } catch (Exception e) {
                    ed4.g(e, true);
                    jjc jjcVar3 = mediaController.k0;
                    if (jjcVar3 != null) {
                        jjcVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
            case 1:
                k5 k5Var = (k5) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                zc4.H(k5Var.a).Y(tL_document, null, 1, 1);
                break;
            case 2:
                MediaController mediaController2 = (MediaController) this.b;
                a77 a77Var = (a77) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                mediaController2.U(a77Var, true);
                break;
            case 3:
                ((MediaController) ((l04) this.b).b).y1.add((ByteBuffer) this.c);
                break;
            case 4:
                ty2 ty2Var = (ty2) this.b;
                a77 a77Var2 = (a77) this.c;
                MediaController mediaController3 = (MediaController) ty2Var.c;
                jjc jjcVar4 = mediaController3.j0;
                if ((jjcVar4 != null || mediaController3.F0 != null) && !mediaController3.h0) {
                    try {
                        jjc jjcVar5 = mediaController3.F0;
                        if (jjcVar5 != null) {
                            U = jjcVar5.U();
                            S = ((MediaController) ty2Var.c).F0.S();
                            if (S >= 0 && U > 0) {
                                float f3 = U;
                                f2 = ((MediaController) ty2Var.c).F0.N() / f3;
                                f = S / f3;
                                if (f >= 1.0f) {
                                    break;
                                }
                            }
                        } else {
                            U = jjcVar4.U();
                            S = ((MediaController) ty2Var.c).j0.S();
                            f = U >= 0 ? S / U : 0.0f;
                            float N = ((MediaController) ty2Var.c).j0.N() / U;
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) ty2Var.c).u0 == 0.0f) {
                                f2 = N;
                            }
                        }
                        MediaController mediaController4 = (MediaController) ty2Var.c;
                        a77Var2.j0 = (int) (U / 1000);
                        a77Var2.b0 = f;
                        a77Var2.i0 = (int) (S / 1000);
                        a77Var2.e0 = S;
                        a77Var2.f0 = U;
                        a77Var2.g0 = f2;
                        if (f >= 0.0f && mediaController4.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController5 = (MediaController) ty2Var.c;
                            if (elapsedRealtime - mediaController5.p0 >= 1000) {
                                String str = mediaController5.o0;
                                mediaController5.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.c(new iq6(str, f, (byte) 0));
                            }
                        }
                        lq7.f(a77Var2.K1).k(lq7.e2, Integer.valueOf(a77Var2.e1()), Float.valueOf(f));
                        break;
                    } catch (Exception e2) {
                        ed4.g(e2, true);
                        return;
                    }
                }
                break;
            case 5:
                qq6 qq6Var = (qq6) this.b;
                a77 a77Var3 = (a77) this.c;
                TLRPC.Document F0 = a77Var3.F0();
                TLRPC.Document document = a77Var3.f3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    qq6Var.d.put(zc4.s(null, F0), a77Var3);
                    zc4.H(qq6Var.a.a).Y(F0, a77Var3, 3, a77.Q5(a77Var3.k) ? 2 : 0);
                    break;
                }
                break;
            case 6:
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                Runnable runnable = (Runnable) this.c;
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    hl.d3(runnable);
                    break;
                }
                break;
            case 7:
                boolean[] zArr = (boolean[]) this.b;
                kt6 kt6Var = (kt6) this.c;
                if (!zArr[0]) {
                    kt6Var.run();
                    zArr[0] = true;
                    break;
                }
                break;
            case 8:
                qu6 qu6Var = (qu6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = qu6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        tL_messages_stickerSet = null;
                    } else {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        qu6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        hl.d3(new tr6(qu6Var, tL_messages_stickerSet, r12));
                        break;
                    }
                } catch (Throwable th) {
                    ed4.g(th, true);
                    return;
                }
                break;
            case 9:
                qu6 qu6Var2 = (qu6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    qu6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    qu6Var2.getMessagesStorage().b.beginTransaction();
                    qu6Var2.getMessagesStorage().n1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = qu6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i2 = 0; i2 < tL_contacts_topPeers.categories.size(); i2++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i2);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        int i3 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline ? 1 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp ? 2 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat ? 3 : 0;
                        for (int i4 = 0; i4 < tL_topPeerCategoryPeers.peers.size(); i4++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i4);
                            executeFast.requery();
                            executeFast.bindLong(1, a77.B1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i3);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    qu6Var2.getMessagesStorage().b.commitTransaction();
                    hl.d3(new pr6(qu6Var2, (byte) 6));
                    break;
                } catch (Exception e3) {
                    ed4.g(e3, true);
                    return;
                }
            case 10:
                zt4 zt4Var = (zt4) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = ((qu6) zt4Var.c).B0;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                break;
            case 11:
                jq jqVar = (jq) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = ((qu6) jqVar.d).B0;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                lq7.e().k(lq7.X4, new Object[0]);
                break;
            case 12:
                d07 d07Var = (d07) this.b;
                Runnable runnable2 = (Runnable) this.c;
                d07Var.getClass();
                runnable2.run();
                break;
            case 13:
                d07 d07Var2 = (d07) this.b;
                yj8 yj8Var = (yj8) this.c;
                v07 v07Var = d07Var2.h;
                d07Var2.t = yj8Var;
                rq6 rq6Var = new rq6(d07Var2, yj8Var);
                yj8Var.y(rq6Var);
                d07Var2.u = rq6Var;
                try {
                    v07Var.l.p(0, yj8Var);
                } catch (RemoteException e4) {
                    xjd.d("MediaSessionImpl", "Exception in using media1 API", e4);
                }
                ((lz6) v07Var.p.b).a.setActive(true);
                d07Var2.s = new uj8(yj8Var.U(), 0, yj8Var.R0(), yj8Var.Q0(), yj8Var.Q0(), 0, yj8Var.f(), yj8Var.x0(), yj8Var.F0(), yj8Var.B(), yj8Var.T0(), 0, yj8Var.m0(18) ? yj8Var.g0() : tv6.M, yj8Var.m0(22) ? yj8Var.D() : 1.0f, 1.0f, yj8Var.m0(21) ? yj8Var.F() : nz.i, 0, yj8Var.m0(28) ? yj8Var.h0() : y43.d, yj8Var.H(), yj8Var.m0(23) ? yj8Var.l() : 0, yj8Var.m0(23) && yj8Var.z0(), yj8Var.s(), 1, yj8Var.v0(), yj8Var.h(), yj8Var.i(), yj8Var.e(), yj8Var.U0(), yj8Var.O0(), yj8Var.X(), yj8Var.x(), yj8Var.m0(30) ? yj8Var.f0() : d6c.b, yj8Var.G0());
                d07Var2.f(yj8Var.q());
                break;
            case 14:
                gq5 gq5Var = (gq5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    zdaVar = (zda) gq5Var.a;
                    u0f.l(zdaVar, "SessionResult must not be null");
                } catch (InterruptedException e5) {
                    e = e5;
                    xjd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    zdaVar = new zda(-1);
                } catch (CancellationException e6) {
                    xjd.g("MediaSessionLegacyStub", "Custom command cancelled", e6);
                    zdaVar = new zda(1);
                } catch (ExecutionException e7) {
                    e = e7;
                    xjd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    zdaVar = new zda(-1);
                }
                resultReceiver.send(zdaVar.a, zdaVar.b);
                break;
            case 15:
                ((xt2) this.b).accept((e27) this.c);
                break;
            case 16:
                qz1 qz1Var = (qz1) this.b;
                l7 l7Var = (l7) this.c;
                qz1Var.w0(true);
                l7Var.requestFocus();
                hl.d3(new fv5(l7Var, b2));
                break;
            case 17:
                k37 k37Var = (k37) this.b;
                y27 y27Var = (y27) this.c;
                int i5 = k37Var.k;
                e eVar = k37Var.g;
                TLRPC.TL_chatInviteImporter importer = y27Var.getImporter();
                k37Var.r = importer;
                LongSparseArray longSparseArray = k37Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().i4(user, false, false);
                    Point point = hl.q;
                    boolean z = point.x > point.y;
                    if (user.photo != null && !z) {
                        if (k37Var.s == null) {
                            j37 j37Var = new j37(k37Var, eVar.getParentActivity(), (ra9) y27Var.getParent(), eVar.getResourceProvider(), k37Var.a);
                            k37Var.s = j37Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = k37Var.r;
                            de0 avatarImageView = y27Var.getAvatarImageView();
                            TextView textView = j37Var.e;
                            tw8 tw8Var = j37Var.h;
                            j37Var.r = tL_chatInviteImporter;
                            j37Var.w = avatarImageView;
                            TLRPC.User X1 = ef7.s1(i5).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            mp5 m = mp5.m(i5, 0, X1);
                            mp5 m2 = mp5.m(i5, 1, X1);
                            if (ef7.s1(i5).Y1(tL_chatInviteImporter.user_id) == null) {
                                ef7.s1(i5).o3(0, X1, false);
                            }
                            tw8Var.setParentAvatarImage(avatarImageView);
                            tw8Var.M(tL_chatInviteImporter.user_id, true);
                            tw8Var.H(null, m, m2, true);
                            j37Var.d.setText(jfc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            textView.setVisibility(TextUtils.isEmpty(tL_chatInviteImporter.about) ? (byte) 8 : (byte) 0);
                            j37Var.E.requestLayout();
                            k37Var.s.setOnDismissListener(new o1(k37Var, (byte) 26));
                            k37Var.s.show();
                            break;
                        }
                    } else {
                        k37Var.b = true;
                        eVar.dismissCurrentDialog();
                        Bundle bundle = new Bundle();
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        bundle.putLong("user_id", user.id);
                        bundle.putBoolean("removeFragmentOnChatOpen", false);
                        eVar.presentFragment(profileActivity);
                        break;
                    }
                }
                break;
            case 18:
                a77 a77Var4 = (a77) this.b;
                a77Var4.n = (TLRPC.Document) this.c;
                lq7.f(a77Var4.K1).k(lq7.B1, a77Var4);
                break;
            case 19:
                i97 i97Var = (i97) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (i97Var.getParentActivity() != null) {
                    Toast.makeText(i97Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    break;
                }
                break;
            case 20:
                ef7 ef7Var = (ef7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] c2 = ef7Var.getMessagesStorage().c2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (c2 != null) {
                    hl.d3(new ij6(ef7Var, c2, tL_updateMessageID, b));
                    break;
                }
                break;
            case 21:
                ef7 ef7Var2 = (ef7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                ef7Var2.i1.clear();
                ef7Var2.p1.clear();
                ef7Var2.j4(updates_difference.users, false);
                ef7Var2.c4(updates_difference.chats, false);
                break;
            case 22:
                ef7 ef7Var3 = (ef7) this.b;
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                ef7Var3.getNotificationCenter().k(76, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                break;
            case 23:
                ef7 ef7Var4 = (ef7) this.b;
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                ef7Var4.getNotificationCenter().k(lq7.G2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                break;
            case 24:
                ef7 ef7Var5 = (ef7) this.b;
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                ef7Var5.getNotificationCenter().k(lq7.G2, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                break;
            case 25:
                ef7 ef7Var6 = (ef7) this.b;
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                ef7Var6.getNotificationCenter().k(lq7.W4, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                break;
            case 26:
                ef7 ef7Var7 = (ef7) this.b;
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                ef7Var7.getNotificationCenter().k(lq7.W4, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                break;
            case 27:
                ef7 ef7Var8 = (ef7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                ef7Var8.j4(tL_channels_channelParticipant.users, false);
                ef7Var8.c4(tL_channels_channelParticipant.chats, false);
                break;
            case 28:
                ((ef7) this.b).getNotificationCenter().k(76, 4, ((TLRPC.TL_help_termsOfServiceUpdate) this.c).terms_of_service);
                break;
            default:
                ef7 ef7Var9 = (ef7) this.b;
                qm4 qm4Var = (qm4) this.c;
                if (qm4Var != null) {
                    qm4Var.run();
                }
                ef7Var9.getNotificationCenter().k(2, 2);
                ef7Var9.getNotificationCenter().k(40, new Object[0]);
                break;
        }
    }

    public /* synthetic */ vp6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
