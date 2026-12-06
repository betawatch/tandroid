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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ye4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ye4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [df4] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7, types: [r5a] */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r17v5, types: [x5d] */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v2 */
    @Override // java.lang.Runnable
    public final void run() {
        int Q;
        fr5 fr5Var;
        sr5 sr5Var;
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
        byte b2 = 7;
        byte b3 = 1;
        byte b4 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                df4 df4Var = (df4) obj2;
                String str2 = (String) obj;
                ne4 ne4Var = (ne4) df4Var.w.get(str2);
                if (ne4Var != null && ne4Var.W0 != (Q = df4Var.Q(b4))) {
                    ne4Var.W0 = Q;
                    ff4 ff4Var = ne4Var.e1;
                    ((ArrayList) ff4Var.d).remove(ne4Var);
                    ff4Var.a(ne4Var);
                    ff4Var.b(false);
                    StringBuilder p = er8.p("update priority ", str2, " position in queue ");
                    p.append(((ArrayList) ne4Var.e1.d).indexOf(ne4Var));
                    p.append(" account=");
                    f10.q(df4Var.currentAccount, p);
                    break;
                }
                break;
            case 1:
                ((n19) ((ch3) obj2).c).h(b4, (Serializable) obj);
                break;
            case 2:
                tt3 tt3Var = (tt3) obj2;
                ((ut3) obj).n(tt3Var.a, tt3Var.b, b4);
                break;
            case 3:
                rr5 rr5Var = (rr5) obj2;
                ImageReceiver imageReceiver = (ImageReceiver) obj;
                int i = 0;
                while (i < 3) {
                    int A = imageReceiver.A(i == 0 ? 1 : i == 1 ? 0 : 3);
                    if (A != 0 && (fr5Var = (fr5) rr5Var.k.get(A)) != null && (sr5Var = fr5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = sr5Var.f;
                        if (tL_fileLocationToBeDeprecated3 != null) {
                            r19 = fr5Var.g;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated3;
                            document = null;
                            r16 = null;
                            r17 = 0;
                        } else {
                            TLRPC.Document document2 = sr5Var.i;
                            if (document2 != null) {
                                document = document2;
                                r16 = null;
                            } else {
                                r5a r5aVar = sr5Var.h;
                                if (r5aVar != null) {
                                    r16 = r5aVar;
                                    document = null;
                                    tL_fileLocationToBeDeprecated2 = null;
                                    tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                                    tLObject = tL_fileLocationToBeDeprecated2;
                                    r19 = tL_fileLocationToBeDeprecated;
                                    r17 = tLObject;
                                } else {
                                    TLObject tLObject2 = sr5Var.v;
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
                        df4.H(fr5Var.o).i(this.b, document, r16, r17, tL_fileLocationToBeDeprecated, r19);
                    }
                    i++;
                }
                break;
            case 4:
                rr5 rr5Var2 = (rr5) obj2;
                ir5 ir5Var = (ir5) obj;
                LinkedList linkedList = rr5Var2.B;
                HashMap hashMap = rr5Var2.C;
                if (ir5Var != null) {
                    File file = ir5Var.b;
                    rr5Var2.E--;
                    int i2 = ir5Var.h;
                    String str3 = ir5Var.a;
                    if (b4 == 1) {
                        if (ir5Var.f) {
                            ir5 ir5Var2 = new ir5(rr5Var2, ir5Var.a, file, ir5Var.c, ir5Var.h);
                            rr5Var2 = rr5Var2;
                            uh5 uh5Var = new uh5(rr5Var2, ir5Var2, b2);
                            rr5Var2.D.put(str3, uh5Var);
                            ul.f3(uh5Var, 1000L);
                        } else {
                            hashMap.remove(str3);
                            yt7.f(i2).k(yt7.U1, str3, 0);
                        }
                    } else if (b4 == 2) {
                        hashMap.remove(str3);
                        File file2 = new File(df4.A(4), Utilities.a(str3) + "." + ir5Var.c);
                        yt7.f(i2).k(yt7.T1, str3, file.renameTo(file2) ? file2.toString() : file.toString());
                    }
                }
                while (rr5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((ir5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    rr5Var2.E++;
                }
            case 5:
                zh6 zh6Var = (zh6) obj2;
                yh6 yh6Var = (yh6) obj;
                try {
                    if (b4 == 2) {
                        zh6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b4 == 1) {
                        if (yh6Var != null) {
                            zh6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + yh6Var.a).stepThis().dispose();
                        }
                    } else if (yh6Var != null) {
                        SQLitePreparedStatement executeFast = zh6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(yh6Var.h.k.getObjectSize());
                        yh6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, yh6Var.a);
                        executeFast.bindInteger(2, yh6Var.b);
                        executeFast.bindInteger(3, yh6Var.c);
                        executeFast.bindInteger(4, yh6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, yh6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    }
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 6:
                yw6 yw6Var = (yw6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b4 == 0) {
                    b2 = 3;
                } else if (b4 == 1) {
                    b2 = 4;
                } else if (b4 != 5) {
                    b2 = 5;
                }
                try {
                    yw6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + ((int) b2)).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            case 7:
                yw6 yw6Var2 = (yw6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    yw6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b4)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = yw6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b4);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    if4.g(e3, true);
                }
                yw6Var2.I0[b4] = false;
                break;
            case 8:
                yw6 yw6Var3 = (yw6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                yw6Var3.U.l(stickerSet.id);
                yw6Var3.d1(this.b, false, true, false, new wv6(yw6Var3, stickerSet, b3));
                break;
            case 9:
                Pair pair = (Pair) obj;
                ((t47) obj2).b.i.n(((Integer) pair.first).intValue(), (j47) pair.second, b4);
                break;
            case 10:
                qh7 qh7Var = (qh7) obj2;
                jq2 jq2Var = (jq2) obj;
                if (jq2Var != null) {
                    jq2Var.a(Integer.valueOf(b4), null);
                }
                qh7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 11:
                gk7 gk7Var = (gk7) obj2;
                gk7Var.g1((TLRPC.messages_Dialogs) obj, b4);
                try {
                    gk7Var.a.b(new di7(gk7Var, (byte) 25));
                    break;
                } catch (Exception e4) {
                    gk7Var.p(e4, true);
                    return;
                }
            case 12:
                ArrayList arrayList = (ArrayList) obj;
                ss3 downloadController = ((gk7) obj2).getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = b4 == 1 ? downloadController.b : b4 == 2 ? downloadController.c : b4 == 4 ? downloadController.e : downloadController.d;
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        ts3 ts3Var = (ts3) arrayList.get(i3);
                        TLObject tLObject3 = ts3Var.a;
                        if (tLObject3 instanceof TLRPC.Document) {
                            str = df4.s(null, (TLRPC.Document) tLObject3);
                            photoSize = null;
                        } else if (tLObject3 instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = df4.x(((TLRPC.Photo) tLObject3).sizes, ul.Z0(false), false, null, false);
                            photoSize = x;
                            str = df4.s(null, x);
                        } else {
                            str = null;
                            photoSize = null;
                        }
                        if (str != null && !hashMap2.containsKey(str)) {
                            TLObject tLObject4 = ts3Var.a;
                            if (photoSize != null) {
                                downloadController.getFileLoader().X(sr5.i(photoSize, (TLRPC.Photo) tLObject4), ts3Var.f, null, 0, ts3Var.d ? 2 : ts3Var.e ? 1 : 0);
                            } else if (tLObject4 instanceof TLRPC.Document) {
                                downloadController.getFileLoader().Z((TLRPC.Document) tLObject4, ts3Var.f, 0, ts3Var.d ? 2 : 0);
                            }
                            arrayList2.add(ts3Var);
                            hashMap2.put(str, ts3Var);
                            downloadController.h.put(new Pair(Long.valueOf(ts3Var.c), Integer.valueOf(ts3Var.b)), ts3Var);
                        }
                    }
                    break;
                }
                break;
            case 13:
                ((r78) obj2).x1((r5a) obj, b4);
                break;
            default:
                ql0 ql0Var = (ql0) obj;
                kt9 kt9Var = ((ft9) obj2).a;
                if (kt9Var.E != null) {
                    kt9.c(ql0Var.b, "");
                    ((yo9) kt9Var.E).c(ql0Var, b4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ye4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
