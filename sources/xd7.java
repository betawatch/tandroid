// default package

import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xd7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006b, code lost:
    
        if (r5 == null) goto L30;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        SQLiteCursor sQLiteCursor = null;
        byte b2 = 3;
        byte b3 = 2;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                n7 n7Var = (n7) obj;
                ((m22) obj2).s0(true);
                n7Var.requestFocus();
                an.h3(new t56(n7Var, b2));
                return;
            case 1:
                ie7 ie7Var = (ie7) obj2;
                vd7 vd7Var = (vd7) obj;
                int i = ie7Var.k;
                e eVar = ie7Var.g;
                TLRPC.TL_chatInviteImporter importer = vd7Var.getImporter();
                ie7Var.r = importer;
                LongSparseArray longSparseArray = ie7Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().p4(user, false, false);
                    Point point = an.q;
                    boolean z = point.x > point.y;
                    if (user.photo == null || z) {
                        ie7Var.b = true;
                        eVar.dismissCurrentDialog();
                        Bundle bundle = new Bundle();
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        bundle.putLong("user_id", user.id);
                        bundle.putBoolean("removeFragmentOnChatOpen", false);
                        eVar.presentFragment(profileActivity);
                        return;
                    }
                    if (ie7Var.s == null) {
                        he7 he7Var = new he7(ie7Var, eVar.getParentActivity(), (oo9) vd7Var.getParent(), eVar.getResourceProvider(), ie7Var.a);
                        ie7Var.s = he7Var;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = ie7Var.r;
                        vg0 avatarImageView = vd7Var.getAvatarImageView();
                        he7Var.r = tL_chatInviteImporter;
                        he7Var.w = avatarImageView;
                        TLRPC.User b22 = kq7.w1(i).b2(Long.valueOf(tL_chatInviteImporter.user_id));
                        oz5 m = oz5.m(i, 0, b22);
                        oz5 m2 = oz5.m(i, 1, b22);
                        if (kq7.w1(i).c2(tL_chatInviteImporter.user_id) == null) {
                            kq7.w1(i).t3(0, b22, false);
                        }
                        la9 la9Var = he7Var.h;
                        la9Var.setParentAvatarImage(avatarImageView);
                        la9Var.M(tL_chatInviteImporter.user_id, true);
                        la9Var.H(null, m, m2, true);
                        he7Var.d.setText(zfe.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                        String str = tL_chatInviteImporter.about;
                        TextView textView = he7Var.e;
                        textView.setText(str);
                        textView.setVisibility(TextUtils.isEmpty(tL_chatInviteImporter.about) ? 8 : 0);
                        he7Var.H.requestLayout();
                        ie7Var.s.setOnDismissListener(new n1(ie7Var, (byte) 27));
                        ie7Var.s.show();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                vh7 vh7Var = (vh7) obj2;
                vh7Var.n = (TLRPC.Document) obj;
                e38.f(vh7Var.K1).k(e38.D1, vh7Var);
                return;
            case 3:
                gk7 gk7Var = (gk7) obj2;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) obj;
                if (gk7Var.getParentActivity() != null) {
                    Toast.makeText(gk7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    return;
                }
                return;
            case 4:
                kq7 kq7Var = (kq7) obj2;
                eqc eqcVar = (eqc) obj;
                kq7Var.n1.clear();
                kq7Var.u1.clear();
                kq7Var.q4(eqcVar.users, false);
                kq7Var.j4(eqcVar.chats, false);
                return;
            case 5:
                kq7 kq7Var2 = (kq7) obj2;
                scc sccVar = (scc) obj;
                long[] g2 = kq7Var2.getMessagesStorage().g2(sccVar.random_id, 0L, null, sccVar.id, 0, -1, 0);
                if (g2 != null) {
                    an.h3(new rt6((Object) kq7Var2, (Object) g2, (Object) sccVar, (byte) 23));
                    return;
                }
                return;
            case 6:
                zec zecVar = (zec) obj;
                ((kq7) obj2).getNotificationCenter().k(78, 2, zecVar.message, zecVar.type);
                return;
            case 7:
                jcc jccVar = (jcc) obj;
                ((kq7) obj2).getNotificationCenter().k(e38.I2, Long.valueOf(jccVar.call.id), jccVar, Boolean.FALSE);
                return;
            case 8:
                gbc gbcVar = (gbc) obj;
                ((kq7) obj2).getNotificationCenter().k(e38.I2, Long.valueOf(gbcVar.call.id), gbcVar, Boolean.FALSE);
                return;
            case 9:
                tfc tfcVar = (tfc) obj;
                ((kq7) obj2).getNotificationCenter().k(e38.c5, Long.valueOf(tfcVar.user_id), tfcVar.action);
                return;
            case 10:
                abc abcVar = (abc) obj;
                ((kq7) obj2).getNotificationCenter().k(e38.c5, Long.valueOf(-abcVar.chat_id), abcVar.action);
                return;
            case 11:
                ((kq7) obj2).getNotificationCenter().k(78, 4, ((rkc) obj).terms_of_service);
                return;
            case 12:
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                ((kq7) obj2).q(tL_help_promoData.pending_suggestions, tL_help_promoData.dismissed_suggestions, tL_help_promoData.custom_pending_suggestion);
                return;
            case 13:
                kq7 kq7Var3 = (kq7) obj2;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj;
                kq7Var3.q4(updates_channeldifference.users, false);
                kq7Var3.j4(updates_channeldifference.chats, false);
                return;
            case 14:
                kq7 kq7Var4 = (kq7) obj2;
                lb5 lb5Var = (lb5) obj;
                if (lb5Var != null) {
                    lb5Var.run();
                }
                kq7Var4.getNotificationCenter().k(2, 2);
                kq7Var4.getNotificationCenter().k(42, new Object[0]);
                return;
            case 15:
                kq7 kq7Var5 = (kq7) obj2;
                kq7Var5.getClass();
                kq7Var5.L0(((jac) obj).channel_id, 1, 0L, null);
                return;
            case 16:
                ((kq7) obj2).a3((TLRPC.TL_help_appConfig) obj);
                return;
            case 17:
                kq7 kq7Var6 = (kq7) obj2;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                kq7Var6.q4(tL_channels_channelParticipant.users, false);
                kq7Var6.j4(tL_channels_channelParticipant.chats, false);
                return;
            case 18:
                kq7 kq7Var7 = (kq7) obj2;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                kq7Var7.q4(updates.users, false);
                kq7Var7.j4(updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList = updates.chats;
                if (arrayList == null || arrayList.isEmpty()) {
                    kq7Var7.getNotificationCenter().k(32, new Object[0]);
                    return;
                } else {
                    kq7Var7.getNotificationCenter().k(31, Long.valueOf(updates.chats.get(0).id));
                    return;
                }
            case 19:
                kq7 kq7Var8 = (kq7) obj2;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) obj;
                kq7Var8.q4(tL_channels_sendAsPeers.users, false);
                kq7Var8.j4(tL_channels_sendAsPeers.chats, false);
                return;
            case 20:
                kq7 kq7Var9 = (kq7) obj2;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) obj;
                kq7Var9.getClass();
                kq7Var9.q4(messages_sponsoredmessages.users, false);
                kq7Var9.j4(messages_sponsoredmessages.chats, false);
                return;
            case 21:
                qhe qheVar = (qhe) obj2;
                Runnable runnable = (Runnable) obj;
                if (qheVar != null) {
                    qheVar.a(null);
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 22:
                kq7 kq7Var10 = (kq7) obj2;
                ((gi7) obj).a(kq7Var10.V4);
                kq7Var10.U4 = false;
                return;
            case 23:
                gc2 gc2Var = (gc2) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (gc2Var != null) {
                    gc2Var.a(tL_error);
                    return;
                }
                return;
            case 24:
                ((at2) obj2).a(0, (TLRPC.TL_error) obj);
                return;
            case 25:
                gy2 gy2Var = (gy2) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                if (gy2Var != null) {
                    gy2Var.accept(user2);
                    return;
                }
                return;
            case 26:
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                connectionsManager.sendRequest((pwc) obj, new lk5(connectionsManager, (byte) 9));
                return;
            case 27:
                vh7 vh7Var2 = (vh7) obj;
                long E0 = vh7.E0(vh7Var2.k);
                int i1 = vh7Var2.i1();
                fv6 fv6Var = ((kq7) obj2).F0;
                ArrayList arrayList2 = (ArrayList) fv6Var.f(E0);
                if (arrayList2 == null) {
                    arrayList2 = qz6.r(fv6Var, E0);
                }
                if (arrayList2.contains(Integer.valueOf(i1))) {
                    return;
                }
                arrayList2.add(Integer.valueOf(i1));
                return;
            case 28:
                eq7 eq7Var = (eq7) obj2;
                TLObject tLObject = (TLObject) obj;
                eq7Var.c = false;
                eq7Var.d = true;
                if (tLObject instanceof TL_account.TL_savedMusicIds) {
                    eq7Var.b.addAll(((TL_account.TL_savedMusicIds) tLObject).ids);
                }
                e38.f(eq7Var.a).k(e38.b4, new Object[0]);
                return;
            default:
                at7 at7Var = (at7) obj2;
                yi2 yi2Var = (yi2) obj;
                try {
                    try {
                        ArrayList arrayList3 = new ArrayList();
                        SQLiteCursor queryFinalized = at7Var.b.queryFinalized("SELECT data FROM gift_themes", new Object[0]);
                        while (queryFinalized.next()) {
                            try {
                                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue != null) {
                                    TLRPC.ChatTheme TLdeserialize = TLRPC.ChatTheme.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                    byteBufferValue.reuse();
                                    if (TLdeserialize instanceof TLRPC.TL_chatThemeUniqueGift) {
                                        arrayList3.add((TLRPC.TL_chatThemeUniqueGift) TLdeserialize);
                                    }
                                }
                            } catch (SQLiteException e) {
                                e = e;
                                sQLiteCursor = queryFinalized;
                                at7Var.p(e, true);
                                break;
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor = queryFinalized;
                                mk4.g(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                an.h3(new c57(yi2Var, (byte) 12));
                                return;
                            } catch (Throwable th) {
                                th = th;
                                sQLiteCursor = queryFinalized;
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                throw th;
                            }
                        }
                        queryFinalized.dispose();
                        an.h3(new vq7(yi2Var, arrayList3, b3));
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                } catch (Exception e4) {
                    e = e4;
                }
        }
    }
}
