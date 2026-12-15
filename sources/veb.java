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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class veb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ veb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:191:0x036e A[Catch: all -> 0x0398, TryCatch #2 {all -> 0x0398, blocks: (B:175:0x02b5, B:178:0x02c5, B:180:0x02e5, B:182:0x02ef, B:184:0x02ff, B:186:0x0305, B:189:0x0356, B:191:0x036e, B:192:0x0372, B:197:0x0329, B:199:0x032d), top: B:174:0x02b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0151  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        boolean z;
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        long j;
        ha4 ha4Var;
        ne8 ne8Var;
        k40 k40Var;
        byte b = this.a;
        String str = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                uv7 f = uv7.f(ilc.t0);
                Boolean bool = Boolean.FALSE;
                f.m(uv7.v3, bool, (TLObject) obj2, (TLRPC.Document) obj, null, bool);
                break;
            case 1:
                ex1 ex1Var = (ex1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (ex1Var != null) {
                    ex1Var.a(Boolean.valueOf(tL_error == null));
                    break;
                }
                break;
            case 2:
                sfb sfbVar = (sfb) obj;
                TLObject tLObject = (TLObject) obj2;
                ufb ufbVar = sfbVar.q;
                int i2 = sfbVar.c;
                ArrayList arrayList = sfbVar.i;
                sfbVar.I = 0;
                if (tLObject instanceof TL_stories.TL_foundStories) {
                    TL_stories.TL_foundStories tL_foundStories = (TL_stories.TL_foundStories) tLObject;
                    oj7.s1(i2).k4(tL_foundStories.users, false);
                    oj7.s1(i2).d4(tL_foundStories.chats, false);
                    ArrayList<TL_stories.TL_foundStory> arrayList2 = tL_foundStories.stories;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        TL_stories.TL_foundStory tL_foundStory = arrayList2.get(i3);
                        i3++;
                        TL_stories.TL_foundStory tL_foundStory2 = tL_foundStory;
                        tL_foundStory2.storyItem.dialogId = si3.n(tL_foundStory2.peer);
                        tL_foundStory2.storyItem.messageId = arrayList.size();
                        db7 db7Var = new db7(i2, tL_foundStory2.storyItem);
                        db7Var.r0(false);
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(Integer.valueOf(arrayList.size()));
                        sfbVar.F.add(arrayList3);
                        arrayList.add(db7Var);
                    }
                    sfbVar.J = Math.max(arrayList.size(), tL_foundStories.count);
                    if (tL_foundStories.stories.isEmpty()) {
                        sfbVar.J = arrayList.size();
                    }
                    if (arrayList.size() < tL_foundStories.count && !tL_foundStories.stories.isEmpty()) {
                        str = tL_foundStories.next_offset;
                    }
                    sfbVar.H = str;
                    sfbVar.G = false;
                    bm.r(ufbVar);
                    bm.f3(ufbVar);
                    break;
                }
                break;
            case 3:
                tfb tfbVar = (tfb) obj2;
                ArrayList arrayList4 = tfbVar.h;
                arrayList4.clear();
                arrayList4.addAll((List) obj);
                tfbVar.d = true;
                tfbVar.e = false;
                tfbVar.d();
                uv7.f(tfbVar.a).k(uv7.m3, Long.valueOf(tfbVar.b), tfbVar);
                break;
            case 4:
                tfb tfbVar2 = (tfb) obj;
                TLObject tLObject2 = (TLObject) obj2;
                ArrayList arrayList5 = tfbVar2.g;
                ArrayList arrayList6 = tfbVar2.h;
                if (tLObject2 instanceof TL_stories.TL_albums) {
                    TL_stories.TL_albums tL_albums = (TL_stories.TL_albums) tLObject2;
                    ArrayList arrayList7 = new ArrayList(tL_albums.albums.size());
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = tL_albums.albums;
                    int size2 = arrayList8.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i4);
                        i4++;
                        arrayList7.add(yfb.a(tL_storyAlbum));
                    }
                    arrayList6.clear();
                    arrayList6.addAll(arrayList7);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList7);
                    tfbVar2.f = true;
                    tfbVar2.e = false;
                    tfbVar2.g(true);
                    break;
                } else if (tLObject2 instanceof TL_stories.TL_albumsNotModified) {
                    arrayList6.clear();
                    arrayList6.addAll(arrayList5);
                    tfbVar2.f = true;
                    tfbVar2.e = false;
                    uv7.f(tfbVar2.a).k(uv7.m3, Long.valueOf(tfbVar2.b), tfbVar2);
                    break;
                }
                break;
            case 5:
                ((cnc) obj).a((xfb) obj2);
                break;
            case 6:
                oj7.s1(((dgb) obj2).N.a).O1().b0((TL_stories.TL_updateStory) obj);
                break;
            case 7:
                dgb dgbVar = (dgb) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                iib iibVar = dgbVar.c;
                iibVar.w = true;
                egb egbVar = dgbVar.N;
                if (egbVar.m(tL_error2)) {
                    iibVar.x = null;
                } else {
                    iibVar.x = tL_error2;
                }
                dgbVar.d = true;
                dgbVar.J = true;
                dgbVar.I = true;
                egbVar.w.d(iibVar);
                break;
            case 8:
                dgb dgbVar2 = (dgb) obj2;
                dgbVar2.c.c((File) obj);
                bm.f3(new bgb(dgbVar2, r5));
                break;
            case 9:
                pgb pgbVar = (pgb) obj2;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj;
                cm7 cm7Var = pgbVar.b;
                SQLiteDatabase sQLiteDatabase = cm7Var.b;
                try {
                    long n = si3.n(tL_updateStory.peer);
                    TL_stories.StoryItem storyItem = tL_updateStory.story;
                    int i5 = storyItem.id;
                    if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + n + " AND story_id = " + i5, new Object[0]);
                        if (queryFinalized.next()) {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                            NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(1);
                            if (byteBufferValue != null) {
                                cib.a(TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true), byteBufferValue2);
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
                            pgbVar.l(n, storyItem);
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
                    cm7Var.p(th, true);
                    return;
                }
            case 10:
                ((pgb) obj2).j((ArrayList) obj);
                break;
            case 11:
                jfb jfbVar = (jfb) obj;
                cm7 cm7Var2 = ((pgb) obj2).b;
                SQLiteDatabase sQLiteDatabase2 = cm7Var2.b;
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                try {
                    SQLiteCursor queryFinalized4 = sQLiteDatabase2.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
                    while (queryFinalized4.next()) {
                        longSparseIntArray.put(queryFinalized4.longValue(0), queryFinalized4.intValue(1));
                    }
                } catch (Exception e) {
                    cm7Var2.p(e, true);
                }
                bm.f3(new veb((Object) jfbVar, (Object) longSparseIntArray, (byte) 12));
                break;
            case 12:
                ((jfb) obj2).a((LongSparseIntArray) obj);
                break;
            case 13:
                ((pgb) obj2).f((jfb) obj);
                break;
            case 14:
                ((jfb) obj2).a((TL_stories.TL_stories_allStories) obj);
                break;
            case 15:
                Runnable runnable = (Runnable) obj;
                if (!((ww0) obj2).b) {
                    runnable.run();
                    break;
                }
                break;
            case 16:
                ww0 ww0Var = (ww0) obj;
                ((Runnable[]) obj2)[0] = null;
                ((veb) ww0Var.d).run();
                qgb qgbVar = (qgb) ww0Var.e;
                if (qgbVar != null) {
                    qgbVar.K();
                    break;
                }
                break;
            case 17:
                rgb rgbVar = (rgb) obj2;
                View view = (View) obj;
                rgbVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                e61 e61Var = rgbVar.H;
                if (e61Var != null) {
                    e61Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                rgbVar.N = false;
                rgbVar.e();
                break;
            case 18:
                fhb fhbVar = (fhb) obj2;
                jd6 jd6Var = (jd6) obj;
                jd6 jd6Var2 = fhbVar.a;
                if (jd6Var == jd6Var2 && jd6Var2 != null) {
                    CharacterStyle characterStyle = jd6Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        ghb ghbVar = fhbVar.v;
                        fd6 fd6Var = fhbVar.c;
                        Objects.requireNonNull(fd6Var);
                        ghbVar.L.H((URLSpan) characterStyle, ghbVar, new g8b((Object) fd6Var, (byte) 15));
                        fhbVar.a = null;
                        break;
                    }
                }
                break;
            case 19:
                Runnable runnable2 = (Runnable) obj;
                if (!((xhb) obj2).h) {
                    runnable2.run();
                    break;
                }
                break;
            case 20:
                iib iibVar2 = (iib) obj;
                TLObject tLObject3 = (TLObject) obj2;
                iibVar2.e1 = 0;
                if (tLObject3 instanceof Vector) {
                    iibVar2.V0 = new ArrayList();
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
                            iibVar2.V0.add(tL_inputDocument);
                        }
                    }
                    break;
                }
                break;
            case 21:
                xib xibVar = (xib) obj;
                TLObject tLObject4 = (TLObject) obj2;
                if (tLObject4 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject4;
                    oj7.s1(xibVar.a).k4(webpagepreview.users, false);
                    oj7.s1(xibVar.a).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage == null) {
                            TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                            xibVar.X1 = webPage;
                            if (xib.W0(webPage)) {
                                TLRPC.WebPage webPage2 = xibVar.X1;
                                j = webPage2 == null ? 0L : webPage2.id;
                                xibVar.W1 = j;
                                xibVar.X1 = null;
                                xibVar.Y1 = j != 0;
                                ha4Var = xibVar.O1;
                                if (ha4Var != null) {
                                    ha4Var.O(true);
                                    break;
                                }
                            } else {
                                xibVar.W1 = 0L;
                            }
                        } else {
                            xibVar.X1 = null;
                            xibVar.W1 = 0L;
                        }
                        j = 0;
                        xibVar.Y1 = j != 0;
                        ha4Var = xibVar.O1;
                        if (ha4Var != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage == null) {
                }
                j = 0;
                xibVar.Y1 = j != 0;
                ha4Var = xibVar.O1;
                if (ha4Var != null) {
                }
                break;
            case 22:
                xib xibVar2 = (xib) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) xibVar2.getContext().getSystemService("clipboard");
                zw3 zw3Var = xibVar2.P1.d;
                boolean z2 = (TextUtils.isEmpty(zw3Var.getText()) || TextUtils.equals(zw3Var.getText(), "https://") || TextUtils.isEmpty(zw3Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip();
                ft8.u(textView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.7f).scaleY(z2 ? 1.0f : 0.7f), f73.h, 300L);
                break;
            case 23:
                ajb ajbVar = (ajb) obj2;
                xm5 xm5Var = (xm5) obj;
                ajbVar.d.removeView(xm5Var);
                if (xm5Var == ajbVar.c) {
                    ajbVar.b = null;
                    ajbVar.invalidate();
                    ajbVar.b(false);
                    break;
                }
                break;
            case 24:
                dkb dkbVar = (dkb) obj2;
                HashMap h0 = ((cm7) obj).h0();
                if (!h0.isEmpty()) {
                    bm.f3(new veb((Object) dkbVar, (Object) h0, (byte) 25));
                    break;
                }
                break;
            case 25:
                dkb dkbVar2 = (dkb) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = dkbVar2.F1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    dkbVar2.F1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                break;
            case 26:
                o61 o61Var = (o61) obj2;
                Runnable runnable3 = (Runnable) obj;
                if (o61Var != null) {
                    o61Var.setLoading(false);
                }
                runnable3.run();
                break;
            case 27:
                zlb zlbVar = (zlb) obj2;
                zlbVar.d(false);
                bm.r(zlbVar.h2);
                zlbVar.h2 = null;
                zlbVar.T1 = false;
                ((Runnable) obj).run();
                break;
            case 28:
                ((veb) obj).run();
                ((zlb) obj2).p0();
                break;
            default:
                rmb rmbVar = (rmb) obj;
                smb smbVar = ((jmb) obj2).d;
                hf8 currentPeerView = smbVar.o0.getCurrentPeerView();
                if (currentPeerView != null && (ne8Var = currentPeerView.D0) != null && (k40Var = smbVar.G0) != null && ((rmb) k40Var.c) == rmbVar) {
                    ne8Var.invalidate();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ veb(Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = obj;
        this.b = tLObject;
    }
}
