// default package

import android.app.Activity;
import android.os.SystemClock;
import java.io.File;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zu0(dm6 dm6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = dm6Var;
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
                pl.e3(new ze7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 6));
                break;
            case 1:
                pw0 pw0Var = (pw0) obj4;
                pw0Var.getClass();
                pl.e3(new nd7((Object) pw0Var, (Object) tLObject, obj3, (String) obj2, (TLObject) tL_error, obj, (byte) 3));
                break;
            case 2:
                sg1 sg1Var = (sg1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                qd qdVar = (qd) obj;
                xg1 xg1Var = sg1Var.a.n;
                if (tL_error == null) {
                    tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) tLObject;
                    for (int i = 0; i < tL_messages_exportedChatInvite.users.size(); i++) {
                        TLRPC.User user = tL_messages_exportedChatInvite.users.get(i);
                        if (xg1Var.B0 == null) {
                            xg1Var.B0 = new HashMap();
                        }
                        xg1Var.B0.put(Long.valueOf(user.id), user);
                    }
                }
                pl.e3(new ze7((Object) sg1Var, (Object) tL_chatInviteExported, (Object) tL_messages_exportedChatInvite, (Object) zArr, (Object) qdVar, (byte) 14));
                break;
            case 3:
                pl.e3(new dp1((cc2) obj4, (qd[]) obj3, (TLRPC.Chat) obj2, (ah5) obj, (byte) 8));
                break;
            case 4:
                pl.e3(new ze7(obj4, (Object) tL_error, obj3, obj2, obj, (byte) 23));
                break;
            case 5:
                pl.e3(new ze7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 28));
                break;
            case 6:
                pl.e3(new nd7(obj4, obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 10));
                break;
            case 7:
                uh6 uh6Var = (uh6) obj4;
                th6 th6Var = (th6) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        uh6Var.b.remove(th6Var);
                        uh6Var.a.l(th6Var.a);
                        uh6Var.l(th6Var, 1);
                        uh6Var.G.delete(iArr[0]);
                        pl.e3(new ph6(uh6Var, th6Var, (byte) 1));
                        break;
                    }
                } else {
                    if ((tL_messages_editMessage.flags & 8) != 0) {
                        th6Var.g = tL_messages_editMessage.media.proximity_notification_radius;
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 < updates.updates.size()) {
                        TLRPC.Update update = updates.updates.get(i2);
                        if (update instanceof TL_update.TL_updateEditMessage) {
                            th6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                            th6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                        } else {
                            i2++;
                            z = z;
                        }
                        z = true;
                        i2++;
                        z = z;
                    }
                    if (z) {
                        uh6Var.l(th6Var, 0);
                    }
                    uh6Var.getMessagesController().Z3(updates, false);
                    break;
                }
                break;
            case 8:
                dm6 dm6Var = (dm6) obj4;
                dm6Var.getClass();
                pl.e3(new l05((byte) 15, (Object) dm6Var, obj2, obj, obj3, tL_error));
                break;
            case 9:
                pl.e3(new nd7((t57) obj4, (String) obj2, tL_error, tLObject, (kh7) obj3, (ak7) obj));
                break;
            case 10:
                kh7 kh7Var = (kh7) obj4;
                gvb gvbVar = (gvb) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = i3d.e(gvbVar.b);
                if (wallPaper != null) {
                    try {
                        ze4 fileLoader = kh7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        pl.E(e, ze4.L(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                pl.e3(new nd7((Object) kh7Var, (Object) wallPaper, (Object) tL_wallPaperSettings, (Object) gvbVar, (Object) e, (Object) str, (byte) 0));
                break;
            case 11:
                kh7 kh7Var2 = (kh7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        kh7Var2.i0(chat, user2, chat2, i3);
                    }
                    kh7Var2.W3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    break;
                }
                break;
            case 12:
                pl.e3(new nd7(obj4, obj3, (Object) tLObject, (Object) tL_error, obj, obj2, (byte) 24));
                break;
            case 13:
                pl.e3(new nd7((k78) obj4, tL_error, (String) obj2, (s68) obj3, tLObject, (TL_account.sendVerifyPhoneCode) obj));
                break;
            case 14:
                pl.e3(new kv7((v68) obj4, tL_error, (s58) obj3, (cq4) obj2, (TL_account.verifyEmail) obj, (byte) 1));
                break;
            case 15:
                pl.e3(new kv7((wc8) obj4, (xdb) obj3, tL_error, (TL_stories.StoryItem) obj2, (dhb) obj, (byte) 4));
                break;
            case 16:
                pl.e3(new kv7((PrivacyControlActivity) obj4, tL_error, (boolean[]) obj3, (TLRPC.GlobalPrivacySettings) obj2, (TL_account.setGlobalPrivacySettings) obj, (byte) 8));
                break;
            case 17:
                pl.e3(new nd7(obj4, (Object) tLObject, obj3, (Object) tL_error, obj, obj2, (byte) 26));
                break;
            case 18:
                p4a p4aVar = (p4a) obj4;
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
                            pl.e3(new wf7(activity, qdVar2, (byte) 1));
                            break;
                        } else {
                            ak7 messagesStorage = p4aVar.getMessagesStorage();
                            byte[] bArr2 = messages_dhconfig.p;
                            messagesStorage.I();
                            messagesStorage.y = bArr2;
                            ak7 messagesStorage2 = p4aVar.getMessagesStorage();
                            int i5 = messages_dhconfig.g;
                            messagesStorage2.I();
                            messagesStorage2.E = i5;
                            ak7 messagesStorage3 = p4aVar.getMessagesStorage();
                            int i6 = messages_dhconfig.version;
                            messagesStorage3.I();
                            messagesStorage3.x = i6;
                            ak7 messagesStorage4 = p4aVar.getMessagesStorage();
                            ak7 messagesStorage5 = p4aVar.getMessagesStorage();
                            messagesStorage5.I();
                            int i7 = messagesStorage5.x;
                            ak7 messagesStorage6 = p4aVar.getMessagesStorage();
                            messagesStorage6.I();
                            int i8 = messagesStorage6.E;
                            ak7 messagesStorage7 = p4aVar.getMessagesStorage();
                            messagesStorage7.I();
                            messagesStorage4.a.b(new br1((Object) messagesStorage4, i7, i8, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    p4aVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(r0.E);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    ak7 messagesStorage8 = p4aVar.getMessagesStorage();
                    messagesStorage8.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage8.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLRPC.TL_messages_requestEncryption tL_messages_requestEncryption = new TLRPC.TL_messages_requestEncryption();
                    tL_messages_requestEncryption.g_a = byteArray;
                    tL_messages_requestEncryption.user_id = p4aVar.getMessagesController().q1(user3);
                    tL_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    p4aVar.getConnectionsManager().sendRequest(tL_messages_requestEncryption, new go0((Object) p4aVar, (Object) activity, (Object) qdVar2, (Object) bArr3, (Object) user3, (byte) 14), 2);
                    break;
                } else {
                    p4aVar.f.clear();
                    pl.e3(new l4a(p4aVar, activity, qdVar2, false ? 1 : 0));
                    break;
                }
            case 19:
                kea keaVar = (kea) obj4;
                e97 e97Var = (e97) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                lm6 lm6Var = keaVar.x;
                if (tL_error == null) {
                    lm6Var.k(e97Var.E1(), 0L);
                    keaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    lm6Var.k(e97Var.E1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                pl.e3(new ts9(keaVar, str2, runnable, (byte) 14));
                break;
            case 20:
                pl.e3(new m4a(obj4, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 6));
                break;
            case 21:
                d2b d2bVar = (d2b) obj4;
                d2bVar.getClass();
                pl.e3(new m4a((Object) d2bVar, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 5));
                break;
            case 22:
                pl.e3(new y3b(obj4, obj3, tLObject, obj2, obj, (byte) 2));
                break;
            case 23:
                pl.e3(new m4a(obj4, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 10));
                break;
            case 24:
                e4b e4bVar = (e4b) obj4;
                e4bVar.getClass();
                pl.e3(new m4a((Object) e4bVar, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 11));
                break;
            case 25:
                oh8 oh8Var = (oh8) obj4;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                oza ozaVar = (oza) obj;
                if (tL_error != null && ag4.r(tL_error.text) && obj3 != null) {
                    ag4.n(oh8Var.a).u(new Object[]{tL_messages_getAttachedStickers, ozaVar}, obj3);
                    break;
                } else {
                    ozaVar.run(tLObject, tL_error);
                    break;
                }
            case 26:
                pl.e3(new y3b(obj4, obj3, tLObject, obj2, obj, (byte) 4));
                break;
            default:
                lfb lfbVar = (lfb) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers2 = (TLRPC.TL_messages_getAttachedStickers) obj2;
                lt9 lt9Var = (lt9) obj;
                if (tL_error != null && ag4.r(tL_error.text) && storyItem != null) {
                    ag4.n(lfbVar.a).u(new Object[]{tL_messages_getAttachedStickers2, lt9Var}, storyItem);
                    break;
                } else {
                    lt9Var.run(tLObject, tL_error);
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
