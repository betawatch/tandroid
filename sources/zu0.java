// default package

import android.app.Activity;
import android.os.SystemClock;
import android.util.LongSparseArray;
import java.io.File;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zu0(tl6 tl6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = tl6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = null;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                pl.e3(new pe7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 6));
                break;
            case 1:
                pw0 pw0Var = (pw0) obj4;
                pw0Var.getClass();
                pl.e3(new yc7((Object) pw0Var, (Object) tLObject, obj3, (String) obj2, (TLObject) tL_error, obj, (byte) 3));
                break;
            case 2:
                tg1 tg1Var = (tg1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                qd qdVar = (qd) obj;
                yg1 yg1Var = tg1Var.a.n;
                if (tL_error == null) {
                    tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) tLObject;
                    for (int i = 0; i < tL_messages_exportedChatInvite.users.size(); i++) {
                        TLRPC.User user = tL_messages_exportedChatInvite.users.get(i);
                        if (yg1Var.B0 == null) {
                            yg1Var.B0 = new HashMap();
                        }
                        yg1Var.B0.put(Long.valueOf(user.id), user);
                    }
                }
                pl.e3(new pe7((Object) tg1Var, (Object) tL_chatInviteExported, (Object) tL_messages_exportedChatInvite, (Object) zArr, (Object) qdVar, (byte) 14));
                break;
            case 3:
                pl.e3(new ep1((dc2) obj4, (qd[]) obj3, (TLRPC.Chat) obj2, (tg5) obj, (byte) 8));
                break;
            case 4:
                pl.e3(new pe7(obj4, (Object) tL_error, obj3, obj2, obj, (byte) 23));
                break;
            case 5:
                pl.e3(new pe7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 28));
                break;
            case 6:
                pl.e3(new yc7(obj4, obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 10));
                break;
            case 7:
                kh6 kh6Var = (kh6) obj4;
                jh6 jh6Var = (jh6) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        kh6Var.b.remove(jh6Var);
                        kh6Var.a.l(jh6Var.a);
                        kh6Var.l(jh6Var, 1);
                        kh6Var.G.delete(iArr[0]);
                        pl.e3(new fh6(kh6Var, jh6Var, (byte) 1));
                        break;
                    }
                } else {
                    if ((tL_messages_editMessage.flags & 8) != 0) {
                        jh6Var.g = tL_messages_editMessage.media.proximity_notification_radius;
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 < updates.updates.size()) {
                        TLRPC.Update update = updates.updates.get(i2);
                        if (update instanceof TL_update.TL_updateEditMessage) {
                            jh6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                            jh6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                        } else {
                            i2++;
                            z = z;
                        }
                        z = true;
                        i2++;
                        z = z;
                    }
                    if (z) {
                        kh6Var.l(jh6Var, 0);
                    }
                    kh6Var.getMessagesController().Z3(updates, false);
                    break;
                }
                break;
            case 8:
                tl6 tl6Var = (tl6) obj4;
                tl6Var.getClass();
                pl.e3(new d05((byte) 15, (Object) tl6Var, obj2, obj, obj3, tL_error));
                break;
            case 9:
                pl.e3(new yc7((j57) obj4, (String) obj2, tL_error, tLObject, (ah7) obj3, (pj7) obj));
                break;
            case 10:
                ah7 ah7Var = (ah7) obj4;
                rtb rtbVar = (rtb) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = s1d.e(rtbVar.b);
                if (wallPaper != null) {
                    try {
                        qe4 fileLoader = ah7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        pl.E(e, qe4.L(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                pl.e3(new yc7((Object) ah7Var, (Object) wallPaper, (Object) tL_wallPaperSettings, (Object) rtbVar, (Object) e, (Object) str, (byte) 0));
                break;
            case 11:
                ah7 ah7Var2 = (ah7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        ah7Var2.i0(chat, user2, chat2, i3);
                    }
                    ah7Var2.W3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    break;
                }
                break;
            case 12:
                pl.e3(new yc7((b68) obj4, tL_error, (String) obj2, (i58) obj3, tLObject, (TL_account.sendVerifyPhoneCode) obj));
                break;
            case 13:
                pl.e3(new zt7((l58) obj4, tL_error, (pf7) obj3, (up4) obj2, (TL_account.verifyEmail) obj, (byte) 1));
                break;
            case 14:
                pl.e3(new zt7((ob8) obj4, (ieb) obj3, tL_error, (TL_stories.StoryItem) obj2, (qfb) obj, (byte) 4));
                break;
            case 15:
                pl.e3(new zt7((PrivacyControlActivity) obj4, tL_error, (boolean[]) obj3, (TLRPC.GlobalPrivacySettings) obj2, (TL_account.setGlobalPrivacySettings) obj, (byte) 8));
                break;
            case 16:
                pl.e3(new yc7(obj4, (Object) tLObject, obj3, (Object) tL_error, obj, obj2, (byte) 25));
                break;
            case 17:
                h3a h3aVar = (h3a) obj4;
                Activity activity = (Activity) obj3;
                qd qdVar2 = (qd) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                if (tL_error == null) {
                    TLRPC.messages_DhConfig messages_dhconfig = (TLRPC.messages_DhConfig) tLObject;
                    if (tLObject instanceof TLRPC.TL_messages_dhConfig) {
                        byte[] bArr = messages_dhconfig.p;
                        int i4 = messages_dhconfig.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i4)) {
                            pl.e3(new lf7(activity, qdVar2, (byte) 1));
                            break;
                        } else {
                            pj7 messagesStorage = h3aVar.getMessagesStorage();
                            byte[] bArr2 = messages_dhconfig.p;
                            messagesStorage.I();
                            messagesStorage.y = bArr2;
                            pj7 messagesStorage2 = h3aVar.getMessagesStorage();
                            int i5 = messages_dhconfig.g;
                            messagesStorage2.I();
                            messagesStorage2.E = i5;
                            pj7 messagesStorage3 = h3aVar.getMessagesStorage();
                            int i6 = messages_dhconfig.version;
                            messagesStorage3.I();
                            messagesStorage3.x = i6;
                            pj7 messagesStorage4 = h3aVar.getMessagesStorage();
                            pj7 messagesStorage5 = h3aVar.getMessagesStorage();
                            messagesStorage5.I();
                            int i7 = messagesStorage5.x;
                            pj7 messagesStorage6 = h3aVar.getMessagesStorage();
                            messagesStorage6.I();
                            int i8 = messagesStorage6.E;
                            pj7 messagesStorage7 = h3aVar.getMessagesStorage();
                            messagesStorage7.I();
                            messagesStorage4.a.b(new cr1((Object) messagesStorage4, i7, i8, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    h3aVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(r0.E);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    pj7 messagesStorage8 = h3aVar.getMessagesStorage();
                    messagesStorage8.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage8.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLRPC.TL_messages_requestEncryption tL_messages_requestEncryption = new TLRPC.TL_messages_requestEncryption();
                    tL_messages_requestEncryption.g_a = byteArray;
                    tL_messages_requestEncryption.user_id = h3aVar.getMessagesController().q1(user3);
                    tL_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    h3aVar.getConnectionsManager().sendRequest(tL_messages_requestEncryption, new go0((Object) h3aVar, (Object) activity, (Object) qdVar2, (Object) bArr3, (Object) user3, (byte) 14), 2);
                    break;
                } else {
                    h3aVar.f.clear();
                    pl.e3(new e3a(h3aVar, activity, qdVar2, false ? 1 : 0));
                    break;
                }
            case 18:
                dda ddaVar = (dda) obj4;
                u87 u87Var = (u87) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                bm6 bm6Var = ddaVar.x;
                if (tL_error == null) {
                    bm6Var.k(u87Var.E1(), 0L);
                    ddaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm6Var.k(u87Var.E1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                pl.e3(new is9((Object) ddaVar, (Object) str2, (Object) runnable, (byte) 13));
                break;
            case 19:
                pl.e3(new d7a(obj4, tLObject, obj3, obj2, obj, tL_error, (byte) 5));
                break;
            case 20:
                q0b q0bVar = (q0b) obj4;
                q0bVar.getClass();
                pl.e3(new d7a((Object) q0bVar, tLObject, obj3, obj2, obj, tL_error, (byte) 4));
                break;
            case 21:
                pl.e3(new m2b((c3b) obj4, (qd) obj3, tLObject, (TL_stars.InputSavedStarGift) obj2, (qic) obj, (byte) 1));
                break;
            case 22:
                pl.e3(new d7a(obj4, tLObject, obj3, obj2, obj, tL_error, (byte) 9));
                break;
            case 23:
                s2b s2bVar = (s2b) obj4;
                s2bVar.getClass();
                pl.e3(new d7a((Object) s2bVar, tLObject, obj3, obj2, obj, tL_error, (byte) 10));
                break;
            case 24:
                hg8 hg8Var = (hg8) obj4;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                zxa zxaVar = (zxa) obj;
                if (tL_error != null && rf4.r(tL_error.text) && obj3 != null) {
                    rf4.n(hg8Var.a).u(new Object[]{tL_messages_getAttachedStickers, zxaVar}, obj3);
                    break;
                } else {
                    zxaVar.run(tLObject, tL_error);
                    break;
                }
            case 25:
                pl.e3(new m2b((tab) obj4, (TLRPC.TL_messages_getStickers) obj3, tLObject, (ArrayList) obj2, (LongSparseArray) obj, (byte) 3));
                break;
            default:
                wdb wdbVar = (wdb) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers2 = (TLRPC.TL_messages_getAttachedStickers) obj2;
                iv9 iv9Var = (iv9) obj;
                if (tL_error != null && rf4.r(tL_error.text) && storyItem != null) {
                    rf4.n(wdbVar.a).u(new Object[]{tL_messages_getAttachedStickers2, iv9Var}, storyItem);
                    break;
                } else {
                    iv9Var.run(tLObject, tL_error);
                    break;
                }
        }
    }

    public /* synthetic */ zu0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ zu0(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = obj3;
        this.c = str;
    }

    public /* synthetic */ zu0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.e = obj2;
        this.d = obj3;
    }
}
