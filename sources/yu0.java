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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yu0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yu0(rl6 rl6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = rl6Var;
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
                ol.d3(new oe7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 6));
                break;
            case 1:
                ow0 ow0Var = (ow0) obj4;
                ow0Var.getClass();
                ol.d3(new bd7((Object) ow0Var, (Object) tLObject, obj3, (String) obj2, (TLObject) tL_error, obj, (byte) 3));
                break;
            case 2:
                sg1 sg1Var = (sg1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                pd pdVar = (pd) obj;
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
                ol.d3(new oe7((Object) sg1Var, (Object) tL_chatInviteExported, (Object) tL_messages_exportedChatInvite, (Object) zArr, (Object) pdVar, (byte) 14));
                break;
            case 3:
                ol.d3(new cp1((cc2) obj4, (pd[]) obj3, (TLRPC.Chat) obj2, (rg5) obj, (byte) 8));
                break;
            case 4:
                ol.d3(new oe7(obj4, tL_error, obj3, obj2, obj, (byte) 23));
                break;
            case 5:
                ol.d3(new oe7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 28));
                break;
            case 6:
                ol.d3(new bd7(obj4, obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 10));
                break;
            case 7:
                ih6 ih6Var = (ih6) obj4;
                hh6 hh6Var = (hh6) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        ih6Var.b.remove(hh6Var);
                        ih6Var.a.l(hh6Var.a);
                        ih6Var.l(hh6Var, 1);
                        ih6Var.G.delete(iArr[0]);
                        ol.d3(new dh6(ih6Var, hh6Var, (byte) 1));
                        break;
                    }
                } else {
                    if ((tL_messages_editMessage.flags & 8) != 0) {
                        hh6Var.g = tL_messages_editMessage.media.proximity_notification_radius;
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 < updates.updates.size()) {
                        TLRPC.Update update = updates.updates.get(i2);
                        if (update instanceof TL_update.TL_updateEditMessage) {
                            hh6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                            hh6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                        } else {
                            i2++;
                            z = z;
                        }
                        z = true;
                        i2++;
                        z = z;
                    }
                    if (z) {
                        ih6Var.l(hh6Var, 0);
                    }
                    ih6Var.getMessagesController().X3(updates, false);
                    break;
                }
                break;
            case 8:
                rl6 rl6Var = (rl6) obj4;
                rl6Var.getClass();
                ol.d3(new b05((Object) rl6Var, tL_error, obj2, obj, obj3, (byte) 15));
                break;
            case 9:
                ol.d3(new bd7((h57) obj4, (String) obj2, tL_error, tLObject, (yg7) obj3, (oj7) obj));
                break;
            case 10:
                yg7 yg7Var = (yg7) obj4;
                qtb qtbVar = (qtb) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = r1d.e(qtbVar.b);
                if (wallPaper != null) {
                    try {
                        pe4 fileLoader = yg7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        ol.E(e, pe4.L(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                ol.d3(new bd7((Object) yg7Var, (Object) wallPaper, (Object) tL_wallPaperSettings, (Object) qtbVar, (Object) e, (Object) str, (byte) 0));
                break;
            case 11:
                yg7 yg7Var2 = (yg7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        yg7Var2.i0(chat, user2, chat2, i3);
                    }
                    yg7Var2.U3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    break;
                }
                break;
            case 12:
                ol.d3(new bd7((a68) obj4, tL_error, (String) obj2, (h58) obj3, tLObject, (TL_account.sendVerifyPhoneCode) obj));
                break;
            case 13:
                ol.d3(new yt7((k58) obj4, tL_error, (nf7) obj3, (sp4) obj2, (TL_account.verifyEmail) obj, (byte) 1));
                break;
            case 14:
                ol.d3(new yt7((nb8) obj4, (heb) obj3, tL_error, (TL_stories.StoryItem) obj2, (pfb) obj, (byte) 4));
                break;
            case 15:
                ol.d3(new yt7((PrivacyControlActivity) obj4, tL_error, (boolean[]) obj3, (TLRPC.GlobalPrivacySettings) obj2, (TL_account.setGlobalPrivacySettings) obj, (byte) 8));
                break;
            case 16:
                ol.d3(new bd7(obj4, (Object) tLObject, obj3, (Object) tL_error, obj, obj2, (byte) 25));
                break;
            case 17:
                g3a g3aVar = (g3a) obj4;
                Activity activity = (Activity) obj3;
                pd pdVar2 = (pd) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                if (tL_error == null) {
                    TLRPC.messages_DhConfig messages_dhconfig = (TLRPC.messages_DhConfig) tLObject;
                    if (tLObject instanceof TLRPC.TL_messages_dhConfig) {
                        byte[] bArr = messages_dhconfig.p;
                        int i4 = messages_dhconfig.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i4)) {
                            ol.d3(new jf7(activity, pdVar2, (byte) 1));
                            break;
                        } else {
                            oj7 messagesStorage = g3aVar.getMessagesStorage();
                            byte[] bArr2 = messages_dhconfig.p;
                            messagesStorage.I();
                            messagesStorage.y = bArr2;
                            oj7 messagesStorage2 = g3aVar.getMessagesStorage();
                            int i5 = messages_dhconfig.g;
                            messagesStorage2.I();
                            messagesStorage2.E = i5;
                            oj7 messagesStorage3 = g3aVar.getMessagesStorage();
                            int i6 = messages_dhconfig.version;
                            messagesStorage3.I();
                            messagesStorage3.x = i6;
                            oj7 messagesStorage4 = g3aVar.getMessagesStorage();
                            oj7 messagesStorage5 = g3aVar.getMessagesStorage();
                            messagesStorage5.I();
                            int i7 = messagesStorage5.x;
                            oj7 messagesStorage6 = g3aVar.getMessagesStorage();
                            messagesStorage6.I();
                            int i8 = messagesStorage6.E;
                            oj7 messagesStorage7 = g3aVar.getMessagesStorage();
                            messagesStorage7.I();
                            messagesStorage4.a.c(new br1((Object) messagesStorage4, i7, i8, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    g3aVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(r0.E);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    oj7 messagesStorage8 = g3aVar.getMessagesStorage();
                    messagesStorage8.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage8.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLRPC.TL_messages_requestEncryption tL_messages_requestEncryption = new TLRPC.TL_messages_requestEncryption();
                    tL_messages_requestEncryption.g_a = byteArray;
                    tL_messages_requestEncryption.user_id = g3aVar.getMessagesController().q1(user3);
                    tL_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    g3aVar.getConnectionsManager().sendRequest(tL_messages_requestEncryption, new fo0((Object) g3aVar, (Object) activity, (Object) pdVar2, (Object) bArr3, (Object) user3, (byte) 14), 2);
                    break;
                } else {
                    g3aVar.f.clear();
                    ol.d3(new d3a(g3aVar, activity, pdVar2, false ? 1 : 0));
                    break;
                }
            case 18:
                cda cdaVar = (cda) obj4;
                s87 s87Var = (s87) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                zl6 zl6Var = cdaVar.x;
                if (tL_error == null) {
                    zl6Var.k(s87Var.D1(), 0L);
                    cdaVar.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    zl6Var.k(s87Var.D1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                ol.d3(new hs9((Object) cdaVar, (Object) str2, (Object) runnable, (byte) 13));
                break;
            case 19:
                ol.d3(new c7a(obj4, tLObject, obj3, obj2, obj, tL_error, (byte) 5));
                break;
            case 20:
                p0b p0bVar = (p0b) obj4;
                p0bVar.getClass();
                ol.d3(new c7a((Object) p0bVar, tLObject, obj3, obj2, obj, tL_error, (byte) 4));
                break;
            case 21:
                ol.d3(new l2b((b3b) obj4, (pd) obj3, tLObject, (TL_stars.InputSavedStarGift) obj2, (pic) obj, (byte) 1));
                break;
            case 22:
                ol.d3(new c7a(obj4, tLObject, obj3, obj2, obj, tL_error, (byte) 9));
                break;
            case 23:
                r2b r2bVar = (r2b) obj4;
                r2bVar.getClass();
                ol.d3(new c7a((Object) r2bVar, tLObject, obj3, obj2, obj, tL_error, (byte) 10));
                break;
            case 24:
                gg8 gg8Var = (gg8) obj4;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                yxa yxaVar = (yxa) obj;
                if (tL_error != null && pf4.r(tL_error.text) && obj3 != null) {
                    pf4.n(gg8Var.a).u(new Object[]{tL_messages_getAttachedStickers, yxaVar}, obj3);
                    break;
                } else {
                    yxaVar.run(tLObject, tL_error);
                    break;
                }
            case 25:
                ol.d3(new l2b((sab) obj4, (TLRPC.TL_messages_getStickers) obj3, tLObject, (ArrayList) obj2, (LongSparseArray) obj, (byte) 3));
                break;
            default:
                vdb vdbVar = (vdb) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers2 = (TLRPC.TL_messages_getAttachedStickers) obj2;
                hv9 hv9Var = (hv9) obj;
                if (tL_error != null && pf4.r(tL_error.text) && storyItem != null) {
                    pf4.n(vdbVar.a).u(new Object[]{tL_messages_getAttachedStickers2, hv9Var}, storyItem);
                    break;
                } else {
                    hv9Var.run(tLObject, tL_error);
                    break;
                }
        }
    }

    public /* synthetic */ yu0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ yu0(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = obj3;
        this.c = str;
    }

    public /* synthetic */ yu0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.e = obj2;
        this.d = obj3;
    }
}
