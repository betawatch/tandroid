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
import com.google.android.gms.tasks.CancellationTokenSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xo6(i57 i57Var, g47 g47Var, Runnable runnable) {
        this.a = (byte) 17;
        this.b = i57Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vh7 vh7Var;
        long U;
        long S;
        float N;
        float f;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        mla mlaVar;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        byte b = 3;
        switch (this.a) {
            case 0:
                bp6 bp6Var = (bp6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (bp6Var.o()) {
                    de deVar = new de(3, null, bp6Var.getContext());
                    deVar.setOnCancelListener(new ht0(cancellationTokenSource, (byte) 12));
                    deVar.show();
                    bp6Var.e0 = deVar;
                    return;
                }
                return;
            case 1:
                ((fp6) this.b).a0((de) this.c);
                return;
            case 2:
                or6 or6Var = (or6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                or6Var.d0 = false;
                if (tL_error == null) {
                    gr6 l0 = or6Var.l0();
                    or6Var.k0.clear();
                    or6Var.n0(l0);
                    return;
                }
                return;
            case 3:
                fr6 fr6Var = (fr6) this.b;
                TLObject tLObject = (TLObject) this.c;
                or6 or6Var2 = fr6Var.a;
                gr6 l02 = or6Var2.l0();
                or6Var2.j0.add(0, (TLRPC.TL_chatInviteExported) tLObject);
                TLRPC.ChatFull chatFull = or6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    or6Var2.getMessagesStorage().A1(or6Var2.d.invitesCount, or6Var2.n);
                }
                or6Var2.n0(l02);
                return;
            case 4:
                File file = (File) this.b;
                byte[] bArr = (byte[]) this.c;
                File file2 = new File(file.getPath() + ".tmp");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        fileOutputStream.write(bArr);
                        fileOutputStream.close();
                        file2.renameTo(file);
                        return;
                    } finally {
                    }
                } catch (IOException e) {
                    zf4.g(e, true);
                    return;
                }
            case 5:
                bu6 bu6Var = (bu6) this.b;
                if (!((boolean[]) this.c)[0] && (vh7Var = bu6Var.R) != null) {
                    vh7Var.run();
                }
                bu6Var.R = null;
                return;
            case 6:
                MediaController mediaController = (MediaController) this.b;
                File file3 = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                try {
                    int i = mediaController.l0 + 1;
                    mediaController.l0 = i;
                    ctc ctcVar = mediaController.k0;
                    if (ctcVar != null) {
                        ctcVar.l0();
                    }
                    ctc ctcVar2 = new ctc(false, false);
                    mediaController.k0 = ctcVar2;
                    ctcVar2.K = new qd(mediaController, i, (byte) 9);
                    ctcVar2.i0(Uri.fromFile(file3), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    ctc ctcVar3 = mediaController.k0;
                    if (ctcVar3 != null) {
                        ctcVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
            case 7:
                k5 k5Var = (k5) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.K1;
                uf4.I(k5Var.a).a0(tL_document, null, 1, 1);
                return;
            case 8:
                MediaController mediaController2 = (MediaController) this.b;
                fc7 fc7Var = (fc7) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.K1;
                mediaController2.P(fc7Var, true);
                return;
            case 9:
                w03 w03Var = (w03) this.b;
                fc7 fc7Var2 = (fc7) this.c;
                MediaController mediaController3 = (MediaController) w03Var.c;
                ctc ctcVar4 = mediaController3.j0;
                if ((ctcVar4 == null && mediaController3.F0 == null) || mediaController3.h0) {
                    return;
                }
                try {
                    ctc ctcVar5 = mediaController3.F0;
                    if (ctcVar5 != null) {
                        U = ctcVar5.U();
                        S = ((MediaController) w03Var.c).F0.S();
                        if (S < 0 || U <= 0) {
                            return;
                        }
                        float f2 = U;
                        N = ((MediaController) w03Var.c).F0.N() / f2;
                        f = S / f2;
                        if (f >= 1.0f) {
                            return;
                        }
                    } else {
                        U = ctcVar4.U();
                        S = ((MediaController) w03Var.c).j0.S();
                        float f3 = U >= 0 ? S / U : 0.0f;
                        N = ((MediaController) w03Var.c).j0.N() / U;
                        if (U == -9223372036854775807L || S < 0 || ((MediaController) w03Var.c).u0 != 0.0f) {
                            return;
                        } else {
                            f = f3;
                        }
                    }
                    MediaController mediaController4 = (MediaController) w03Var.c;
                    fc7Var2.j0 = (int) (U / 1000);
                    fc7Var2.b0 = f;
                    fc7Var2.i0 = (int) (S / 1000);
                    fc7Var2.e0 = S;
                    fc7Var2.f0 = U;
                    fc7Var2.g0 = N;
                    if (f >= 0.0f && mediaController4.o0 != null) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        MediaController mediaController5 = (MediaController) w03Var.c;
                        if (elapsedRealtime - mediaController5.p0 >= 1000) {
                            String str = mediaController5.o0;
                            mediaController5.p0 = SystemClock.elapsedRealtime();
                            Utilities.e.b(new jv6(str, f, (byte) 0));
                        }
                    }
                    xw7.f(fc7Var2.K1).k(xw7.g2, Integer.valueOf(fc7Var2.i1()), Float.valueOf(f));
                    return;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
            case 10:
                sv6 sv6Var = (sv6) this.b;
                fc7 fc7Var3 = (fc7) this.c;
                TLRPC.Document I0 = fc7Var3.I0();
                TLRPC.Document document = fc7Var3.m3;
                if (document != null) {
                    I0 = document;
                }
                if (I0 != null) {
                    sv6Var.d.put(uf4.t(null, I0), fc7Var3);
                    uf4.I(sv6Var.a.a).a0(I0, fc7Var3, 3, fc7.d6(fc7Var3.k) ? 2 : 0);
                    return;
                }
                return;
            case 11:
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                Runnable runnable = (Runnable) this.c;
                if (atomicInteger.decrementAndGet() != 0 || runnable == null) {
                    return;
                }
                bm.g3(runnable);
                return;
            case 12:
                boolean[] zArr = (boolean[]) this.b;
                ly6 ly6Var = (ly6) this.c;
                if (zArr[0]) {
                    return;
                }
                ly6Var.run();
                zArr[0] = true;
                return;
            case 13:
                uz6 uz6Var = (uz6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = uz6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        uz6Var.P0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.set == null) {
                        return;
                    }
                    bm.g3(new pw6(uz6Var, tL_messages_stickerSet, (byte) 1));
                    return;
                } catch (Throwable th) {
                    zf4.g(th, true);
                    return;
                }
            case 14:
                uz6 uz6Var2 = (uz6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    uz6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    uz6Var2.getMessagesStorage().b.beginTransaction();
                    uz6Var2.getMessagesStorage().q1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = uz6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i2 = 0; i2 < tL_contacts_topPeers.categories.size(); i2++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i2);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        int i3 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline ? 1 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp ? 2 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat ? 3 : 0;
                        for (int i4 = 0; i4 < tL_topPeerCategoryPeers.peers.size(); i4++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i4);
                            executeFast.requery();
                            executeFast.bindLong(1, fc7.F1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i3);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    uz6Var2.getMessagesStorage().b.commitTransaction();
                    bm.g3(new tw6(uz6Var2, (byte) 6));
                    return;
                } catch (Exception e4) {
                    zf4.g(e4, true);
                    return;
                }
            case 15:
                dx4 dx4Var = (dx4) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = ((uz6) dx4Var.c).B0;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                return;
            case 16:
                jr jrVar = (jr) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = ((uz6) jrVar.d).B0;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                xw7.e().k(xw7.c5, new Object[0]);
                return;
            case 17:
                i57 i57Var = (i57) this.b;
                Runnable runnable2 = (Runnable) this.c;
                i57Var.getClass();
                runnable2.run();
                return;
            case 18:
                i57 i57Var2 = (i57) this.b;
                br8 br8Var = (br8) this.c;
                z57 z57Var = i57Var2.h;
                i57Var2.t = br8Var;
                tv6 tv6Var = new tv6(i57Var2, br8Var);
                br8Var.y(tv6Var);
                i57Var2.u = tv6Var;
                try {
                    z57Var.l.p(0, br8Var);
                } catch (RemoteException e5) {
                    rtd.d("MediaSessionImpl", "Exception in using media1 API", e5);
                }
                ((q47) z57Var.p.b).a.setActive(true);
                i57Var2.s = new xq8(br8Var.U(), 0, br8Var.R0(), br8Var.Q0(), br8Var.Q0(), 0, br8Var.f(), br8Var.x0(), br8Var.F0(), br8Var.B(), br8Var.T0(), 0, br8Var.m0(18) ? br8Var.g0() : x07.M, br8Var.m0(22) ? br8Var.D() : 1.0f, 1.0f, br8Var.m0(21) ? br8Var.F() : z00.i, 0, br8Var.m0(28) ? br8Var.h0() : d73.d, br8Var.H(), br8Var.m0(23) ? br8Var.l() : 0, br8Var.m0(23) && br8Var.z0(), br8Var.s(), 1, br8Var.v0(), br8Var.h(), br8Var.i(), br8Var.g(), br8Var.U0(), br8Var.O0(), br8Var.X(), br8Var.x(), br8Var.m0(30) ? br8Var.f0() : dfc.b, br8Var.G0());
                i57Var2.f(br8Var.q());
                return;
            case 19:
                zu5 zu5Var = (zu5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    mlaVar = (mla) zu5Var.a;
                    vaf.l(mlaVar, "SessionResult must not be null");
                } catch (InterruptedException e6) {
                    e = e6;
                    rtd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    mlaVar = new mla(-1);
                } catch (CancellationException e7) {
                    rtd.g("MediaSessionLegacyStub", "Custom command cancelled", e7);
                    mlaVar = new mla(1);
                } catch (ExecutionException e8) {
                    e = e8;
                    rtd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    mlaVar = new mla(-1);
                }
                resultReceiver.send(mlaVar.a, mlaVar.b);
                return;
            case 20:
                ((cw2) this.b).accept((j77) this.c);
                return;
            case 21:
                n02 n02Var = (n02) this.b;
                n7 n7Var = (n7) this.c;
                n02Var.s0(true);
                n7Var.requestFocus();
                bm.g3(new b06(n7Var, b));
                return;
            case 22:
                p87 p87Var = (p87) this.b;
                d87 d87Var = (d87) this.c;
                int i5 = p87Var.k;
                e eVar = p87Var.g;
                TLRPC.TL_chatInviteImporter importer = d87Var.getImporter();
                p87Var.r = importer;
                LongSparseArray longSparseArray = p87Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().l4(user, false, false);
                    Point point = bm.q;
                    boolean z = point.x > point.y;
                    if (user.photo == null || z) {
                        p87Var.b = true;
                        eVar.dismissCurrentDialog();
                        Bundle bundle = new Bundle();
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        bundle.putLong("user_id", user.id);
                        bundle.putBoolean("removeFragmentOnChatOpen", false);
                        eVar.presentFragment(profileActivity);
                        return;
                    }
                    if (p87Var.s == null) {
                        o87 o87Var = new o87(p87Var, eVar.getParentActivity(), (bi9) d87Var.getParent(), eVar.getResourceProvider(), p87Var.a);
                        p87Var.s = o87Var;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = p87Var.r;
                        mf0 avatarImageView = d87Var.getAvatarImageView();
                        TextView textView = o87Var.e;
                        y39 y39Var = o87Var.h;
                        o87Var.r = tL_chatInviteImporter;
                        o87Var.w = avatarImageView;
                        TLRPC.User Z1 = pk7.u1(i5).Z1(Long.valueOf(tL_chatInviteImporter.user_id));
                        gu5 m = gu5.m(i5, 0, Z1);
                        gu5 m2 = gu5.m(i5, 1, Z1);
                        if (pk7.u1(i5).a2(tL_chatInviteImporter.user_id) == null) {
                            pk7.u1(i5).q3(0, Z1, false);
                        }
                        y39Var.setParentAvatarImage(avatarImageView);
                        y39Var.M(tL_chatInviteImporter.user_id, true);
                        y39Var.H(null, m, m2, true);
                        o87Var.d.setText(moc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                        textView.setText(tL_chatInviteImporter.about);
                        textView.setVisibility(TextUtils.isEmpty(tL_chatInviteImporter.about) ? 8 : 0);
                        o87Var.E.requestLayout();
                        p87Var.s.setOnDismissListener(new o1(p87Var, (byte) 27));
                        p87Var.s.show();
                        return;
                    }
                    return;
                }
                return;
            case 23:
                fc7 fc7Var4 = (fc7) this.b;
                fc7Var4.n = (TLRPC.Document) this.c;
                xw7.f(fc7Var4.K1).k(xw7.D1, fc7Var4);
                return;
            case 24:
                pe7 pe7Var = (pe7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (pe7Var.getParentActivity() != null) {
                    Toast.makeText(pe7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    return;
                }
                return;
            case 25:
                pk7 pk7Var = (pk7) this.b;
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                pk7Var.getNotificationCenter().k(78, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                return;
            case 26:
                pk7 pk7Var2 = (pk7) this.b;
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                pk7Var2.getNotificationCenter().k(xw7.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                return;
            case 27:
                pk7 pk7Var3 = (pk7) this.b;
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                pk7Var3.getNotificationCenter().k(xw7.I2, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                return;
            case 28:
                pk7 pk7Var4 = (pk7) this.b;
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                pk7Var4.getNotificationCenter().k(xw7.b5, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                return;
            default:
                pk7 pk7Var5 = (pk7) this.b;
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                pk7Var5.getNotificationCenter().k(xw7.b5, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                return;
        }
    }

    public /* synthetic */ xo6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
