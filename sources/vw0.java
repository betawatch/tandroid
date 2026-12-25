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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_account_sendVerifyPhoneCode;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_getAttachedStickers;
import org.telegram.tlgen.TLMethod_messages_getStickers;
import org.telegram.tlgen.TLMethod_messages_requestEncryption;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class vw0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vw0(bv6 bv6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = bv6Var;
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
                cn.g3(new rn7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 6));
                break;
            case 1:
                ly0 ly0Var = (ly0) obj4;
                ly0Var.getClass();
                cn.g3(new ol7((Object) ly0Var, (Object) tLObject, obj3, (String) obj2, (TLObject) tL_error, obj, (byte) 3));
                break;
            case 2:
                ti1 ti1Var = (ti1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                ef efVar = (ef) obj;
                yi1 yi1Var = ti1Var.a.n;
                if (tL_error == null) {
                    tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) tLObject;
                    for (int i = 0; i < tL_messages_exportedChatInvite.users.size(); i++) {
                        TLRPC.User user = tL_messages_exportedChatInvite.users.get(i);
                        if (yi1Var.E0 == null) {
                            yi1Var.E0 = new HashMap();
                        }
                        yi1Var.E0.put(Long.valueOf(user.id), user);
                    }
                }
                cn.g3(new rn7((Object) ti1Var, (Object) tL_chatInviteExported, (Object) tL_messages_exportedChatInvite, (Object) zArr, (Object) efVar, (byte) 14));
                break;
            case 3:
                cn.g3(new br1((se2) obj4, (ef[]) obj3, (TLRPC.Chat) obj2, (fp5) obj, (byte) 8));
                break;
            case 4:
                cn.g3(new rn7((byte) 23, obj4, obj3, obj2, obj, tL_error));
                break;
            case 5:
                cn.g3(new rn7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 29));
                break;
            case 6:
                cn.g3(new ol7(obj4, obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 11));
                break;
            case 7:
                pq6 pq6Var = (pq6) obj4;
                oq6 oq6Var = (oq6) obj3;
                int[] iArr = (int[]) obj2;
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        pq6Var.b.remove(oq6Var);
                        pq6Var.a.l(oq6Var.a);
                        pq6Var.l(oq6Var, 1);
                        pq6Var.J.delete(iArr[0]);
                        cn.g3(new kq6(pq6Var, oq6Var, (byte) 1));
                        break;
                    }
                } else {
                    if ((tLMethod_messages_editMessage.flags & 8) != 0) {
                        oq6Var.g = tLMethod_messages_editMessage.media.proximity_notification_radius;
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 < updates.updates.size()) {
                        TLRPC.Update update = updates.updates.get(i2);
                        if (update instanceof TL_update.TL_updateEditMessage) {
                            oq6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                            oq6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                        } else {
                            i2++;
                            z = z;
                        }
                        z = true;
                        i2++;
                        z = z;
                    }
                    if (z) {
                        pq6Var.l(oq6Var, 0);
                    }
                    pq6Var.getMessagesController().e4(updates, false);
                    break;
                }
                break;
            case 8:
                bv6 bv6Var = (bv6) obj4;
                bv6Var.getClass();
                cn.g3(new m75((byte) 16, (Object) bv6Var, obj2, obj, obj3, tL_error));
                break;
            case 9:
                cn.g3(new ol7((ge7) obj4, (String) obj2, tL_error, tLObject, (cq7) obj3, (qs7) obj));
                break;
            case 10:
                cq7 cq7Var = (cq7) obj4;
                y6c y6cVar = (y6c) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = uhd.e(y6cVar.b);
                if (wallPaper != null) {
                    try {
                        mk4 fileLoader = cq7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        cn.E(e, mk4.M(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                cn.g3(new ol7((Object) cq7Var, (Object) wallPaper, (Object) tL_wallPaperSettings, (Object) y6cVar, (Object) e, (Object) str, (byte) 0));
                break;
            case 11:
                cq7 cq7Var2 = (cq7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        cq7Var2.j0(chat, user2, chat2, i3);
                    }
                    cq7Var2.b4(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    break;
                }
                break;
            case 12:
                cn.g3(new ol7(obj4, obj3, (Object) tLObject, (Object) tL_error, obj, obj2, (byte) 26));
                break;
            case 13:
                cn.g3(new ol7((wg8) obj4, tL_error, (String) obj2, (dg8) obj3, tLObject, (TLMethod_account_sendVerifyPhoneCode) obj));
                break;
            case 14:
                cn.g3(new fz7(obj4, tL_error, obj3, obj2, (TLObject) obj, (byte) 2));
                break;
            case 15:
                cn.g3(new fz7((byte) 5, obj4, obj3, obj2, obj, tL_error));
                break;
            case 16:
                cn.g3(new fz7(obj4, tL_error, obj3, obj2, (TLObject) obj, (byte) 9));
                break;
            case 17:
                cn.g3(new ol7(obj4, (Object) tLObject, obj3, (Object) tL_error, obj, obj2, (byte) 28));
                break;
            case 18:
                cn.g3(new fz7((Object) tLObject, obj4, obj3, obj2, obj, (byte) 19));
                break;
            case 19:
                bfa bfaVar = (bfa) obj4;
                Activity activity = (Activity) obj3;
                ef efVar2 = (ef) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                if (tL_error == null) {
                    TLRPC.messages_DhConfig messages_dhconfig = (TLRPC.messages_DhConfig) tLObject;
                    if (tLObject instanceof TLRPC.TL_messages_dhConfig) {
                        byte[] bArr = messages_dhconfig.p;
                        int i4 = messages_dhconfig.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i4)) {
                            cn.g3(new oo7(activity, efVar2, (byte) 1));
                            break;
                        } else {
                            qs7 messagesStorage = bfaVar.getMessagesStorage();
                            byte[] bArr2 = messages_dhconfig.p;
                            messagesStorage.I();
                            messagesStorage.y = bArr2;
                            qs7 messagesStorage2 = bfaVar.getMessagesStorage();
                            int i5 = messages_dhconfig.g;
                            messagesStorage2.I();
                            messagesStorage2.H = i5;
                            qs7 messagesStorage3 = bfaVar.getMessagesStorage();
                            int i6 = messages_dhconfig.version;
                            messagesStorage3.I();
                            messagesStorage3.x = i6;
                            qs7 messagesStorage4 = bfaVar.getMessagesStorage();
                            qs7 messagesStorage5 = bfaVar.getMessagesStorage();
                            messagesStorage5.I();
                            int i7 = messagesStorage5.x;
                            qs7 messagesStorage6 = bfaVar.getMessagesStorage();
                            messagesStorage6.I();
                            int i8 = messagesStorage6.H;
                            qs7 messagesStorage7 = bfaVar.getMessagesStorage();
                            messagesStorage7.I();
                            messagesStorage4.a.b(new ys1((Object) messagesStorage4, i7, i8, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    bfaVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(r0.H);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    qs7 messagesStorage8 = bfaVar.getMessagesStorage();
                    messagesStorage8.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage8.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLMethod_messages_requestEncryption tLMethod_messages_requestEncryption = new TLMethod_messages_requestEncryption();
                    tLMethod_messages_requestEncryption.g_a = byteArray;
                    tLMethod_messages_requestEncryption.user_id = bfaVar.getMessagesController().u1(user3);
                    tLMethod_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    bfaVar.getConnectionsManager().sendRequest(tLMethod_messages_requestEncryption, new gq0((Object) bfaVar, (Object) activity, (Object) efVar2, (Object) bArr3, (Object) user3, (byte) 13), 2);
                    break;
                } else {
                    bfaVar.f.clear();
                    cn.g3(new xea(bfaVar, activity, efVar2, false ? 1 : 0));
                    break;
                }
            case 20:
                epa epaVar = (epa) obj4;
                qh7 qh7Var = (qh7) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                jv6 jv6Var = epaVar.x;
                if (tL_error == null) {
                    jv6Var.k(qh7Var.H1(), 0L);
                    epaVar.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    jv6Var.k(qh7Var.H1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                cn.g3(new ig9((Object) epaVar, (Object) str2, (Object) runnable, (byte) 24));
                break;
            case 21:
                ndb ndbVar = (ndb) obj4;
                ndbVar.getClass();
                cn.g3(new naa(ndbVar, tLObject, (CharSequence) obj3, (TL_stars.TL_starGiftUnique) obj2, (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj, tL_error, (byte) 7));
                break;
            case 22:
                cn.g3(new naa((ndb) obj4, tLObject, (e85[]) obj3, (Long) obj2, (pxa) obj, tL_error, (byte) 8));
                break;
            case 23:
                cn.g3(new web((zfb) obj4, (ef) obj3, tLObject, (TL_stars.InputSavedStarGift) obj2, (cxc) obj, (byte) 4));
                break;
            case 24:
                cn.g3(new naa((zfb) obj4, tLObject, (qh7) obj3, (TLRPC.TL_inputInvoiceMessage) obj2, (xq1) obj, tL_error, (byte) 12));
                break;
            case 25:
                pfb pfbVar = (pfb) obj4;
                pfbVar.getClass();
                cn.g3(new naa(pfbVar, tLObject, (TL_stars.TL_starGiftCollection) obj3, (qfb) obj2, (cxc) obj, tL_error, (byte) 13));
                break;
            case 26:
                cr8 cr8Var = (cr8) obj4;
                TLMethod_messages_getAttachedStickers tLMethod_messages_getAttachedStickers = (TLMethod_messages_getAttachedStickers) obj2;
                g3b g3bVar = (g3b) obj;
                if (tL_error != null && ol4.r(tL_error.text) && obj3 != null) {
                    ol4.n(cr8Var.a).u(new Object[]{tLMethod_messages_getAttachedStickers, g3bVar}, obj3);
                    break;
                } else {
                    g3bVar.run(tLObject, tL_error);
                    break;
                }
            case 27:
                cn.g3(new web((pnb) obj4, (TLMethod_messages_getStickers) obj3, tLObject, (ArrayList) obj2, (LongSparseArray) obj, (byte) 6));
                break;
            default:
                crb crbVar = (crb) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLMethod_messages_getAttachedStickers tLMethod_messages_getAttachedStickers2 = (TLMethod_messages_getAttachedStickers) obj2;
                aja ajaVar = (aja) obj;
                if (tL_error != null && ol4.r(tL_error.text) && storyItem != null) {
                    ol4.n(crbVar.a).u(new Object[]{tLMethod_messages_getAttachedStickers2, ajaVar}, storyItem);
                    break;
                } else {
                    ajaVar.run(tLObject, tL_error);
                    break;
                }
        }
    }

    public /* synthetic */ vw0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ vw0(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = obj3;
        this.c = str;
    }

    public /* synthetic */ vw0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.e = obj2;
        this.d = obj3;
    }
}
