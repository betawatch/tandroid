// default package

import android.os.AsyncTask;
import android.util.Pair;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class vc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vc4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [ad4] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7, types: [h1a] */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r17v5, types: [r0d] */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v2 */
    @Override // java.lang.Runnable
    public final void run() {
        int O;
        ro5 ro5Var;
        ep5 ep5Var;
        TLRPC.Document document;
        ?? r16;
        TLObject tLObject;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2;
        ?? r19;
        ?? r17;
        String str;
        TLRPC.PhotoSize photoSize;
        byte b = this.a;
        byte b2 = 6;
        int i = 5;
        byte b3 = 1;
        byte b4 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ad4 ad4Var = (ad4) obj2;
                String str2 = (String) obj;
                kc4 kc4Var = (kc4) ad4Var.w.get(str2);
                if (kc4Var != null && kc4Var.W0 != (O = ad4Var.O(b4))) {
                    kc4Var.W0 = O;
                    cd4 cd4Var = kc4Var.e1;
                    ((ArrayList) cd4Var.d).remove(kc4Var);
                    cd4Var.a(kc4Var);
                    cd4Var.b(false);
                    StringBuilder p = um8.p("update priority ", str2, " position in queue ");
                    p.append(((ArrayList) kc4Var.e1.d).indexOf(kc4Var));
                    p.append(" account=");
                    b10.q(ad4Var.currentAccount, p);
                    break;
                }
                break;
            case 1:
                ((cx8) ((gg3) obj2).c).f(b4, (Serializable) obj);
                break;
            case 2:
                us3 us3Var = (us3) obj2;
                ((vs3) obj).n(us3Var.a, us3Var.b, b4);
                break;
            case 3:
                dp5 dp5Var = (dp5) obj2;
                ImageReceiver imageReceiver = (ImageReceiver) obj;
                int i2 = 0;
                while (i2 < 3) {
                    int A = imageReceiver.A(i2 == 0 ? 1 : i2 == 1 ? 0 : 3);
                    if (A != 0 && (ro5Var = (ro5) dp5Var.k.get(A)) != null && (ep5Var = ro5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = ep5Var.f;
                        if (tL_fileLocationToBeDeprecated3 != null) {
                            r19 = ro5Var.g;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated3;
                            document = null;
                            r16 = null;
                            r17 = 0;
                        } else {
                            TLRPC.Document document2 = ep5Var.i;
                            if (document2 != null) {
                                document = document2;
                                r16 = null;
                            } else {
                                h1a h1aVar = ep5Var.h;
                                if (h1aVar != null) {
                                    r16 = h1aVar;
                                    document = null;
                                    tL_fileLocationToBeDeprecated2 = null;
                                    tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                                    tLObject = tL_fileLocationToBeDeprecated2;
                                    r19 = tL_fileLocationToBeDeprecated;
                                    r17 = tLObject;
                                } else {
                                    TLObject tLObject2 = ep5Var.v;
                                    if (tLObject2 != null) {
                                        tLObject = tLObject2;
                                        document = null;
                                        r16 = null;
                                        tL_fileLocationToBeDeprecated = null;
                                        r19 = tL_fileLocationToBeDeprecated;
                                        r17 = tLObject;
                                    } else {
                                        document = null;
                                        r16 = null;
                                    }
                                }
                            }
                            tL_fileLocationToBeDeprecated2 = r16;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                            tLObject = tL_fileLocationToBeDeprecated2;
                            r19 = tL_fileLocationToBeDeprecated;
                            r17 = tLObject;
                        }
                        ad4.G(ro5Var.o).h(this.b, document, r16, r17, tL_fileLocationToBeDeprecated, r19);
                    }
                    i2++;
                }
                break;
            case 4:
                dp5 dp5Var2 = (dp5) obj2;
                uo5 uo5Var = (uo5) obj;
                LinkedList linkedList = dp5Var2.B;
                HashMap hashMap = dp5Var2.C;
                if (uo5Var != null) {
                    File file = uo5Var.b;
                    dp5Var2.E--;
                    int i3 = uo5Var.h;
                    String str3 = uo5Var.a;
                    if (b4 == 1) {
                        if (uo5Var.f) {
                            uo5 uo5Var2 = new uo5(dp5Var2, uo5Var.a, file, uo5Var.c, uo5Var.h);
                            dp5Var2 = dp5Var2;
                            hi5 hi5Var = new hi5(dp5Var2, uo5Var2, b2);
                            dp5Var2.D.put(str3, hi5Var);
                            hm.d3(hi5Var, 1000L);
                        } else {
                            hashMap.remove(str3);
                            op7.f(i3).k(op7.S1, str3, 0);
                        }
                    } else if (b4 == 2) {
                        hashMap.remove(str3);
                        File file2 = new File(ad4.z(4), Utilities.a(str3) + "." + uo5Var.c);
                        op7.f(i3).k(op7.R1, str3, file.renameTo(file2) ? file2.toString() : file.toString());
                    }
                }
                while (dp5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((uo5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    dp5Var2.E++;
                }
            case 5:
                hf6 hf6Var = (hf6) obj2;
                gf6 gf6Var = (gf6) obj;
                try {
                    if (b4 == 2) {
                        hf6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b4 == 1) {
                        if (gf6Var != null) {
                            hf6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + gf6Var.a).stepThis().dispose();
                        }
                    } else if (gf6Var != null) {
                        SQLitePreparedStatement executeFast = hf6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(gf6Var.h.k.getObjectSize());
                        gf6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, gf6Var.a);
                        executeFast.bindInteger(2, gf6Var.b);
                        executeFast.bindInteger(3, gf6Var.c);
                        executeFast.bindInteger(4, gf6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, gf6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    }
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 6:
                iu6 iu6Var = (iu6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b4 == 0) {
                    i = 3;
                } else if (b4 == 1) {
                    i = 4;
                } else if (b4 == 5) {
                    i = 7;
                }
                try {
                    iu6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            case 7:
                iu6 iu6Var2 = (iu6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    iu6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b4)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = iu6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b4);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    fd4.g(e3, true);
                }
                iu6Var2.I0[b4] = false;
                break;
            case 8:
                iu6 iu6Var3 = (iu6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                iu6Var3.U.l(stickerSet.id);
                iu6Var3.d1(this.b, false, true, false, new gt6(iu6Var3, stickerSet, b3));
                break;
            case 9:
                Pair pair = (Pair) obj;
                ((c27) obj2).b.i.n(((Integer) pair.first).intValue(), (s17) pair.second, b4);
                break;
            case 10:
                ye7 ye7Var = (ye7) obj2;
                up2 up2Var = (up2) obj;
                if (up2Var != null) {
                    up2Var.a(Integer.valueOf(b4), null);
                }
                ye7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 11:
                nh7 nh7Var = (nh7) obj2;
                nh7Var.f1((TLRPC.messages_Dialogs) obj, b4);
                try {
                    nh7Var.a.c(new lf7(nh7Var, (byte) 24));
                    break;
                } catch (Exception e4) {
                    nh7Var.p(e4, true);
                    return;
                }
            case 12:
                ArrayList arrayList = (ArrayList) obj;
                sr3 downloadController = ((nh7) obj2).getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = b4 == 1 ? downloadController.b : b4 == 2 ? downloadController.c : b4 == 4 ? downloadController.e : downloadController.d;
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        tr3 tr3Var = (tr3) arrayList.get(i4);
                        TLObject tLObject3 = tr3Var.a;
                        if (tLObject3 instanceof TLRPC.Document) {
                            str = ad4.r(null, (TLRPC.Document) tLObject3);
                            photoSize = null;
                        } else if (tLObject3 instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize w = ad4.w(((TLRPC.Photo) tLObject3).sizes, hm.Y0(false), false, null, false);
                            photoSize = w;
                            str = ad4.r(null, w);
                        } else {
                            str = null;
                            photoSize = null;
                        }
                        if (str != null && !hashMap2.containsKey(str)) {
                            TLObject tLObject4 = tr3Var.a;
                            if (photoSize != null) {
                                downloadController.getFileLoader().V(ep5.i(photoSize, (TLRPC.Photo) tLObject4), tr3Var.f, null, 0, tr3Var.d ? 2 : tr3Var.e ? 1 : 0);
                            } else if (tLObject4 instanceof TLRPC.Document) {
                                downloadController.getFileLoader().X((TLRPC.Document) tLObject4, tr3Var.f, 0, tr3Var.d ? 2 : 0);
                            }
                            arrayList2.add(tr3Var);
                            hashMap2.put(str, tr3Var);
                            downloadController.h.put(new Pair(Long.valueOf(tr3Var.c), Integer.valueOf(tr3Var.b)), tr3Var);
                        }
                    }
                    break;
                }
                break;
            case 13:
                ((j38) obj2).x1((h1a) obj, b4);
                break;
            default:
                ml0 ml0Var = (ml0) obj;
                cp9 cp9Var = ((xo9) obj2).a;
                if (cp9Var.E != null) {
                    cp9.c(ml0Var.b, "");
                    ((rk9) cp9Var.E).c(ml0Var, b4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vc4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
