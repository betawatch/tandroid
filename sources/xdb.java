// default package

import android.content.ClipboardManager;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xdb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:202:0x038e A[Catch: all -> 0x03b8, TryCatch #2 {all -> 0x03b8, blocks: (B:186:0x02d5, B:189:0x02e5, B:191:0x0305, B:193:0x030f, B:195:0x031f, B:197:0x0325, B:200:0x0376, B:202:0x038e, B:203:0x0392, B:208:0x0349, B:210:0x034d), top: B:185:0x02d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0161  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        boolean z;
        Runnable runnable;
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        long j;
        r94 r94Var;
        od8 od8Var;
        k40 k40Var;
        byte b = this.a;
        String str = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                hx1 hx1Var = (hx1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (hx1Var != null) {
                    hx1Var.a(Boolean.valueOf(tL_error == null));
                    break;
                }
                break;
            case 1:
                feb febVar = (feb) obj2;
                TLObject tLObject = (TLObject) obj;
                heb hebVar = febVar.q;
                int i2 = febVar.c;
                ArrayList arrayList = febVar.i;
                febVar.I = 0;
                if (tLObject instanceof TL_stories.TL_foundStories) {
                    TL_stories.TL_foundStories tL_foundStories = (TL_stories.TL_foundStories) tLObject;
                    xi7.s1(i2).k4(tL_foundStories.users, false);
                    xi7.s1(i2).d4(tL_foundStories.chats, false);
                    ArrayList<TL_stories.TL_foundStory> arrayList2 = tL_foundStories.stories;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        TL_stories.TL_foundStory tL_foundStory = arrayList2.get(i3);
                        i3++;
                        TL_stories.TL_foundStory tL_foundStory2 = tL_foundStory;
                        tL_foundStory2.storyItem.dialogId = gi3.n(tL_foundStory2.peer);
                        tL_foundStory2.storyItem.messageId = arrayList.size();
                        pa7 pa7Var = new pa7(i2, tL_foundStory2.storyItem);
                        pa7Var.r0(false);
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(Integer.valueOf(arrayList.size()));
                        febVar.F.add(arrayList3);
                        arrayList.add(pa7Var);
                    }
                    febVar.J = Math.max(arrayList.size(), tL_foundStories.count);
                    if (tL_foundStories.stories.isEmpty()) {
                        febVar.J = arrayList.size();
                    }
                    if (arrayList.size() < tL_foundStories.count && !tL_foundStories.stories.isEmpty()) {
                        str = tL_foundStories.next_offset;
                    }
                    febVar.H = str;
                    febVar.G = false;
                    bm.r(hebVar);
                    bm.f3(hebVar);
                    break;
                }
                break;
            case 2:
                geb gebVar = (geb) obj2;
                ArrayList arrayList4 = gebVar.h;
                arrayList4.clear();
                arrayList4.addAll((List) obj);
                gebVar.d = true;
                gebVar.e = false;
                gebVar.d();
                dv7.f(gebVar.a).k(dv7.m3, Long.valueOf(gebVar.b), gebVar);
                break;
            case 3:
                geb gebVar2 = (geb) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList5 = gebVar2.g;
                ArrayList arrayList6 = gebVar2.h;
                if (tLObject2 instanceof TL_stories.TL_albums) {
                    TL_stories.TL_albums tL_albums = (TL_stories.TL_albums) tLObject2;
                    ArrayList arrayList7 = new ArrayList(tL_albums.albums.size());
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = tL_albums.albums;
                    int size2 = arrayList8.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i4);
                        i4++;
                        arrayList7.add(leb.a(tL_storyAlbum));
                    }
                    arrayList6.clear();
                    arrayList6.addAll(arrayList7);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList7);
                    gebVar2.f = true;
                    gebVar2.e = false;
                    gebVar2.g(true);
                    break;
                } else if (tLObject2 instanceof TL_stories.TL_albumsNotModified) {
                    arrayList6.clear();
                    arrayList6.addAll(arrayList5);
                    gebVar2.f = true;
                    gebVar2.e = false;
                    dv7.f(gebVar2.a).k(dv7.m3, Long.valueOf(gebVar2.b), gebVar2);
                    break;
                }
                break;
            case 4:
                ((glc) obj).a((keb) obj2);
                break;
            case 5:
                xi7.s1(((qeb) obj2).N.a).O1().b0((TL_stories.TL_updateStory) obj);
                break;
            case 6:
                qeb qebVar = (qeb) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                pgb pgbVar = qebVar.c;
                pgbVar.w = true;
                reb rebVar = qebVar.N;
                if (rebVar.m(tL_error2)) {
                    pgbVar.x = null;
                } else {
                    pgbVar.x = tL_error2;
                }
                qebVar.d = true;
                qebVar.J = true;
                qebVar.I = true;
                rebVar.w.d(pgbVar);
                break;
            case 7:
                qeb qebVar2 = (qeb) obj2;
                qebVar2.c.c((File) obj);
                bm.f3(new oeb(qebVar2, r5));
                break;
            case 8:
                cfb cfbVar = (cfb) obj2;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj;
                ml7 ml7Var = cfbVar.b;
                SQLiteDatabase sQLiteDatabase = ml7Var.b;
                try {
                    long n = gi3.n(tL_updateStory.peer);
                    TL_stories.StoryItem storyItem = tL_updateStory.story;
                    int i5 = storyItem.id;
                    if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + n + " AND story_id = " + i5, new Object[0]);
                        if (queryFinalized.next()) {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                            NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(1);
                            if (byteBufferValue != null) {
                                jgb.a(TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true), byteBufferValue2);
                                byteBufferValue.reuse();
                            }
                            if (byteBufferValue2 != null) {
                                byteBufferValue2.reuse();
                            }
                            z = true;
                        } else {
                            z = false;
                        }
                        queryFinalized.dispose();
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + n + " AND story_id = " + i5).stepThis().dispose();
                        if (z) {
                            i = -1;
                            SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                            r5 = queryFinalized2.next() ? queryFinalized2.intValue(1) : (byte) 0;
                            queryFinalized2.dispose();
                            Locale locale2 = Locale.US;
                            sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (r5 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                            break;
                        }
                        i = 0;
                        SQLiteCursor queryFinalized22 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                        if (queryFinalized22.next()) {
                        }
                        queryFinalized22.dispose();
                        Locale locale22 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (r5 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                    } else {
                        if (storyItem instanceof TL_stories.TL_storyItem) {
                            cfbVar.l(n, storyItem);
                            Locale locale3 = Locale.US;
                            SQLiteCursor queryFinalized3 = sQLiteDatabase.queryFinalized("SELECT story_id FROM stories WHERE dialog_id = " + n + " AND story_id = " + i5, new Object[0]);
                            boolean next = queryFinalized3.next();
                            queryFinalized3.dispose();
                            if (!next) {
                                i = 1;
                                SQLiteCursor queryFinalized222 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                                if (queryFinalized222.next()) {
                                }
                                queryFinalized222.dispose();
                                Locale locale222 = Locale.US;
                                sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (r5 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                            }
                        }
                        i = 0;
                        SQLiteCursor queryFinalized2222 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                        if (queryFinalized2222.next()) {
                        }
                        queryFinalized2222.dispose();
                        Locale locale2222 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (r5 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                    }
                } catch (Throwable th) {
                    ml7Var.p(th, true);
                    return;
                }
            case 9:
                ((cfb) obj2).j((ArrayList) obj);
                break;
            case 10:
                vdb vdbVar = (vdb) obj;
                ml7 ml7Var2 = ((cfb) obj2).b;
                SQLiteDatabase sQLiteDatabase2 = ml7Var2.b;
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                try {
                    SQLiteCursor queryFinalized4 = sQLiteDatabase2.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
                    while (queryFinalized4.next()) {
                        longSparseIntArray.put(queryFinalized4.longValue(0), queryFinalized4.intValue(1));
                    }
                } catch (Exception e) {
                    ml7Var2.p(e, true);
                }
                bm.f3(new xdb(vdbVar, longSparseIntArray, (byte) 11));
                break;
            case 11:
                ((vdb) obj2).a((LongSparseIntArray) obj);
                break;
            case 12:
                ((cfb) obj2).f((vdb) obj);
                break;
            case 13:
                ((vdb) obj2).a((TL_stories.TL_stories_allStories) obj);
                break;
            case 14:
                Runnable runnable2 = (Runnable) obj;
                if (!((xw0) obj2).b) {
                    runnable2.run();
                    break;
                }
                break;
            case 15:
                xw0 xw0Var = (xw0) obj;
                ((Runnable[]) obj2)[0] = null;
                ((xdb) xw0Var.d).run();
                dfb dfbVar = (dfb) xw0Var.e;
                if (dfbVar != null) {
                    dfbVar.K();
                    break;
                }
                break;
            case 16:
                efb efbVar = (efb) obj2;
                View view = (View) obj;
                efbVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                e61 e61Var = efbVar.H;
                if (e61Var != null) {
                    e61Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                efbVar.N = false;
                efbVar.e();
                break;
            case 17:
                sfb sfbVar = (sfb) obj2;
                jc6 jc6Var = (jc6) obj;
                jc6 jc6Var2 = sfbVar.a;
                if (jc6Var == jc6Var2 && jc6Var2 != null) {
                    CharacterStyle characterStyle = jc6Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        tfb tfbVar = sfbVar.v;
                        fc6 fc6Var = sfbVar.c;
                        Objects.requireNonNull(fc6Var);
                        tfbVar.L.H((URLSpan) characterStyle, tfbVar, new n7b((Object) fc6Var, (byte) 13));
                        sfbVar.a = null;
                        break;
                    }
                }
                break;
            case 18:
                egb egbVar = (egb) obj2;
                xo3 xo3Var = (xo3) obj;
                if (xo3Var != null) {
                    egb.z = egbVar.b;
                    egb.A = xo3Var;
                }
                if (!egbVar.h) {
                    egbVar.f = xo3Var;
                    if (xo3Var != null && (runnable = egbVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 19:
                pgb pgbVar2 = (pgb) obj2;
                TLObject tLObject3 = (TLObject) obj;
                pgbVar2.e1 = 0;
                if (tLObject3 instanceof Vector) {
                    pgbVar2.V0 = new ArrayList();
                    Vector vector = (Vector) tLObject3;
                    for (int i6 = 0; i6 < vector.objects.size(); i6++) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(i6);
                        TLRPC.Document document = stickerSetCovered.cover;
                        if (document == null && !stickerSetCovered.covers.isEmpty()) {
                            document = stickerSetCovered.covers.get(0);
                        }
                        if (document == null && (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered)) {
                            TLRPC.TL_stickerSetFullCovered tL_stickerSetFullCovered = (TLRPC.TL_stickerSetFullCovered) stickerSetCovered;
                            if (!tL_stickerSetFullCovered.documents.isEmpty()) {
                                document = tL_stickerSetFullCovered.documents.get(0);
                            }
                        }
                        if (document != null) {
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_inputDocument.id = document.id;
                            tL_inputDocument.access_hash = document.access_hash;
                            tL_inputDocument.file_reference = document.file_reference;
                            pgbVar2.V0.add(tL_inputDocument);
                        }
                    }
                    break;
                }
                break;
            case 20:
                ehb ehbVar = (ehb) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (tLObject4 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject4;
                    xi7.s1(ehbVar.a).k4(webpagepreview.users, false);
                    xi7.s1(ehbVar.a).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage == null) {
                            TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                            ehbVar.X1 = webPage;
                            if (ehb.W0(webPage)) {
                                TLRPC.WebPage webPage2 = ehbVar.X1;
                                j = webPage2 == null ? 0L : webPage2.id;
                                ehbVar.W1 = j;
                                ehbVar.X1 = null;
                                ehbVar.Y1 = j != 0;
                                r94Var = ehbVar.O1;
                                if (r94Var != null) {
                                    r94Var.O(true);
                                    break;
                                }
                            } else {
                                ehbVar.W1 = 0L;
                            }
                        } else {
                            ehbVar.X1 = null;
                            ehbVar.W1 = 0L;
                        }
                        j = 0;
                        ehbVar.Y1 = j != 0;
                        r94Var = ehbVar.O1;
                        if (r94Var != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage == null) {
                }
                j = 0;
                ehbVar.Y1 = j != 0;
                r94Var = ehbVar.O1;
                if (r94Var != null) {
                }
                break;
            case 21:
                ehb ehbVar2 = (ehb) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) ehbVar2.getContext().getSystemService("clipboard");
                kw3 kw3Var = ehbVar2.P1.d;
                boolean z2 = (TextUtils.isEmpty(kw3Var.getText()) || TextUtils.equals(kw3Var.getText(), "https://") || TextUtils.isEmpty(kw3Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip();
                js8.t(textView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.7f).scaleY(z2 ? 1.0f : 0.7f), t63.h, 300L);
                break;
            case 22:
                hhb hhbVar = (hhb) obj2;
                yl5 yl5Var = (yl5) obj;
                hhbVar.d.removeView(yl5Var);
                if (yl5Var == hhbVar.c) {
                    hhbVar.b = null;
                    hhbVar.invalidate();
                    hhbVar.b(false);
                    break;
                }
                break;
            case 23:
                kib kibVar = (kib) obj2;
                HashMap h0 = ((ml7) obj).h0();
                if (!h0.isEmpty()) {
                    bm.f3(new xdb(kibVar, h0, (byte) 24));
                    break;
                }
                break;
            case 24:
                kib kibVar2 = (kib) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = kibVar2.F1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    kibVar2.F1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                break;
            case 25:
                l61 l61Var = (l61) obj2;
                Runnable runnable3 = (Runnable) obj;
                if (l61Var != null) {
                    l61Var.setLoading(false);
                }
                runnable3.run();
                break;
            case 26:
                gkb gkbVar = (gkb) obj2;
                gkbVar.d(false);
                bm.r(gkbVar.h2);
                gkbVar.h2 = null;
                gkbVar.T1 = false;
                ((Runnable) obj).run();
                break;
            case 27:
                ((xdb) obj).run();
                ((gkb) obj2).p0();
                break;
            case 28:
                ykb ykbVar = (ykb) obj;
                zkb zkbVar = ((qkb) obj2).d;
                ie8 currentPeerView = zkbVar.o0.getCurrentPeerView();
                if (currentPeerView != null && (od8Var = currentPeerView.C0) != null && (k40Var = zkbVar.G0) != null && ((ykb) k40Var.c) == ykbVar) {
                    od8Var.invalidate();
                    break;
                }
                break;
            default:
                xi7.s1(((jnb) obj2).a.a).w5((TLRPC.EmojiStatus) obj, null);
                break;
        }
    }
}
