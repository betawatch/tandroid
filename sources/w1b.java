// default package

import android.net.Uri;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w1b(j2b j2bVar, boolean[] zArr, ohc ohcVar) {
        this.a = (byte) 0;
        this.b = zArr;
        this.c = ohcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0287 A[Catch: all -> 0x02b1, TryCatch #0 {all -> 0x02b1, blocks: (B:122:0x01ce, B:125:0x01de, B:127:0x01fe, B:129:0x0208, B:131:0x0218, B:133:0x021e, B:136:0x026f, B:138:0x0287, B:139:0x028b, B:144:0x0242, B:146:0x0246), top: B:121:0x01ce }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0041  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Uri build;
        int i;
        Object[] objArr;
        Runnable runnable;
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        long j;
        o84 o84Var;
        byte b = this.a;
        int i2 = 4;
        byte b2 = 3;
        byte b3 = 2;
        String str = null;
        byte b4 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj2;
                ohc ohcVar = (ohc) obj;
                if (!zArr[0]) {
                    ohcVar.a("cancelled", 0L);
                    zArr[0] = true;
                    break;
                }
                break;
            case 1:
                a2b a2bVar = (a2b) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList = a2bVar.l;
                int i3 = a2bVar.a;
                if (tLObject instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject;
                    fg7.s1(i3).j4(tL_payments_savedStarGifts.users, false);
                    fg7.s1(i3).c4(tL_payments_savedStarGifts.chats, false);
                    if (tL_payments_savedStarGifts.gifts.size() > 0) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(0);
                        int i4 = 0;
                        while (i4 < arrayList.size() && ((TL_stars.SavedStarGift) arrayList.get(i4)).pinned_to_top) {
                            i4++;
                        }
                        arrayList.add(i4, savedStarGift);
                        or7.f(i3).k(or7.H3, Long.valueOf(a2bVar.b), a2bVar);
                        break;
                    }
                }
                break;
            case 2:
                new p31(((yx0[]) obj2)[0].E, (atb) obj).Q(R.raw.copy, 36, ue6.M0(2131744591, null)).k(false);
                break;
            case 3:
                d5b d5bVar = (d5b) obj2;
                d5bVar.J1 = true;
                d5bVar.z0(new f2b((h2b) obj, b3));
                gl.e3(new n4b(d5bVar, (byte) 1), 240L);
                break;
            case 4:
                j7b j7bVar = (j7b) obj;
                sq3 sq3Var = ((l7b) ((ru8) obj2).b).e;
                sq3Var.getClass();
                uj5 uj5Var = (uj5) sq3Var.a;
                y1f.p(uj5Var.k);
                or5 or5Var = j7bVar.e;
                HashSet hashSet = uj5Var.h;
                mr5 listIterator = or5Var.listIterator(0);
                while (listIterator.hasNext()) {
                    h7b h7bVar = (h7b) listIterator.next();
                    Object obj3 = h7bVar.a;
                    i7b i7bVar = h7bVar.c;
                    String str2 = h7bVar.b;
                    if (hashSet.contains(obj3) && !hashSet.contains(str2)) {
                        lr5 lr5Var = new lr5(i2);
                        lr5 lr5Var2 = new lr5(i2);
                        or5 or5Var2 = uj5Var.d;
                        sr5 sr5Var = i7bVar.c;
                        int size = or5Var2.size();
                        int i5 = b4;
                        while (i5 < size) {
                            Object obj4 = or5Var2.get(i5);
                            i5++;
                            byte b5 = b4;
                            qk5 qk5Var = (qk5) obj4;
                            Uri uri = (Uri) qk5Var.b.get(obj3);
                            String str3 = qk5Var.a.b;
                            uri.getClass();
                            if (sr5Var.containsKey(str3)) {
                                build = (Uri) sr5Var.get(str3);
                                build.getClass();
                            } else {
                                build = uj5.b(uri, i7bVar).build();
                            }
                            if (build != null) {
                                lr5Var.c(build);
                                lr5Var2.c(uri);
                            }
                            b4 = b5;
                        }
                        byte b6 = b4;
                        uj5.d(h7bVar, uj5Var.e, lr5Var, lr5Var2);
                        uj5.d(h7bVar, uj5Var.f, lr5Var, lr5Var2);
                        uj5.d(h7bVar, uj5Var.g, lr5Var, lr5Var2);
                        hashSet.add(str2);
                        xl6 xl6Var = uj5Var.b;
                        de9 f = lr5Var.f();
                        de9 f2 = lr5Var2.f();
                        HashMap hashMap = ((sc3) xl6Var.b).d;
                        y1f.p(f.d == f2.d ? 1 : b6);
                        for (int i6 = b6; i6 < f.d; i6++) {
                            rc3 rc3Var = (rc3) hashMap.get(f2.get(i6));
                            rc3Var.getClass();
                            Uri uri2 = (Uri) f.get(i6);
                            rc3Var.a.b.put(str2, uri2);
                            HashMap hashMap2 = rc3Var.b;
                            qc3 qc3Var = (qc3) hashMap2.get(uri2);
                            if (qc3Var == null) {
                                hashMap2.put(uri2, new qc3(rc3Var.d, uri2, str2));
                            } else {
                                qc3Var.b.add(str2);
                            }
                            hashMap.put(uri2, rc3Var);
                        }
                        b4 = b6;
                        i2 = 4;
                    }
                }
                uj5Var.m = j7bVar.d;
                uj5Var.e(-9223372036854775807L);
                break;
            case 5:
                m8b m8bVar = (m8b) obj2;
                m8bVar.H = false;
                j8b[] j8bVarArr = (j8b[]) ((ArrayList) obj).toArray(new j8b[0]);
                m8bVar.I = j8bVarArr;
                if (j8bVarArr.length > 0) {
                    m8bVar.c0.setScaleX(0.3f);
                    m8bVar.c0.setScaleY(0.3f);
                    m8bVar.c0.setAlpha(0.0f);
                    m8bVar.c0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(q53.f).start();
                    break;
                }
                break;
            case 6:
                r8b r8bVar = (r8b) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (r8bVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r8bVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document.id) {
                        tL_messages_stickerSet.documents.add(document);
                        r8bVar.d(r8bVar.r, r8bVar.f, r8bVar.s);
                        break;
                    }
                }
                break;
            case 7:
                ((StickersActivity) obj2).r0((r8b) obj);
                break;
            case 8:
                or7 f3 = or7.f(dgc.t0);
                Boolean bool = Boolean.FALSE;
                f3.m(or7.t3, bool, (TLObject) obj2, (TLRPC.Document) obj, null, bool);
                break;
            case 9:
                lw1 lw1Var = (lw1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (lw1Var != null) {
                    lw1Var.a(Boolean.valueOf(tL_error == null));
                    break;
                }
                break;
            case 10:
                sab sabVar = (sab) obj2;
                TLObject tLObject2 = (TLObject) obj;
                uab uabVar = sabVar.q;
                int i7 = sabVar.c;
                ArrayList arrayList2 = sabVar.i;
                sabVar.I = 0;
                if (tLObject2 instanceof TL_stories.TL_foundStories) {
                    TL_stories.TL_foundStories tL_foundStories = (TL_stories.TL_foundStories) tLObject2;
                    fg7.s1(i7).j4(tL_foundStories.users, false);
                    fg7.s1(i7).c4(tL_foundStories.chats, false);
                    ArrayList<TL_stories.TL_foundStory> arrayList3 = tL_foundStories.stories;
                    int size2 = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        TL_stories.TL_foundStory tL_foundStory = arrayList3.get(i8);
                        i8++;
                        TL_stories.TL_foundStory tL_foundStory2 = tL_foundStory;
                        tL_foundStory2.storyItem.dialogId = bh3.n(tL_foundStory2.peer);
                        tL_foundStory2.storyItem.messageId = arrayList2.size();
                        z77 z77Var = new z77(i7, tL_foundStory2.storyItem);
                        z77Var.r0(false);
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(Integer.valueOf(arrayList2.size()));
                        sabVar.F.add(arrayList4);
                        arrayList2.add(z77Var);
                    }
                    sabVar.J = Math.max(arrayList2.size(), tL_foundStories.count);
                    if (tL_foundStories.stories.isEmpty()) {
                        sabVar.J = arrayList2.size();
                    }
                    if (arrayList2.size() < tL_foundStories.count && !tL_foundStories.stories.isEmpty()) {
                        str = tL_foundStories.next_offset;
                    }
                    sabVar.H = str;
                    sabVar.G = false;
                    gl.r(uabVar);
                    gl.d3(uabVar);
                    break;
                }
                break;
            case 11:
                tab tabVar = (tab) obj2;
                ArrayList arrayList5 = tabVar.h;
                arrayList5.clear();
                arrayList5.addAll((List) obj);
                tabVar.d = true;
                tabVar.e = false;
                tabVar.d();
                or7.f(tabVar.a).k(or7.k3, Long.valueOf(tabVar.b), tabVar);
                break;
            case 12:
                tab tabVar2 = (tab) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ArrayList arrayList6 = tabVar2.g;
                ArrayList arrayList7 = tabVar2.h;
                if (tLObject3 instanceof TL_stories.TL_albums) {
                    TL_stories.TL_albums tL_albums = (TL_stories.TL_albums) tLObject3;
                    ArrayList arrayList8 = new ArrayList(tL_albums.albums.size());
                    ArrayList<TL_stories.TL_storyAlbum> arrayList9 = tL_albums.albums;
                    int size3 = arrayList9.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList9.get(i9);
                        i9++;
                        arrayList8.add(yab.a(tL_storyAlbum));
                    }
                    arrayList7.clear();
                    arrayList7.addAll(arrayList8);
                    arrayList6.clear();
                    arrayList6.addAll(arrayList8);
                    tabVar2.f = true;
                    tabVar2.e = false;
                    tabVar2.f(true);
                    break;
                } else if (tLObject3 instanceof TL_stories.TL_albumsNotModified) {
                    arrayList7.clear();
                    arrayList7.addAll(arrayList6);
                    tabVar2.f = true;
                    tabVar2.e = false;
                    or7.f(tabVar2.a).k(or7.k3, Long.valueOf(tabVar2.b), tabVar2);
                    break;
                }
                break;
            case 13:
                ((vhc) obj).a((xab) obj2);
                break;
            case 14:
                fg7.s1(((dbb) obj2).N.a).O1().b0((TL_stories.TL_updateStory) obj);
                break;
            case 15:
                dbb dbbVar = (dbb) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                ddb ddbVar = dbbVar.c;
                ddbVar.w = true;
                ebb ebbVar = dbbVar.N;
                if (ebbVar.m(tL_error2)) {
                    ddbVar.x = null;
                } else {
                    ddbVar.x = tL_error2;
                }
                dbbVar.d = true;
                dbbVar.J = true;
                dbbVar.I = true;
                ebbVar.w.d(ddbVar);
                break;
            case 16:
                dbb dbbVar2 = (dbb) obj2;
                dbbVar2.c.c((File) obj);
                gl.d3(new bbb(dbbVar2, b4));
                break;
            case 17:
                qbb qbbVar = (qbb) obj2;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj;
                vi7 vi7Var = qbbVar.b;
                SQLiteDatabase sQLiteDatabase = vi7Var.b;
                try {
                    long n = bh3.n(tL_updateStory.peer);
                    TL_stories.StoryItem storyItem = tL_updateStory.story;
                    int i10 = storyItem.id;
                    if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + n + " AND story_id = " + i10, new Object[0]);
                        if (queryFinalized.next()) {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                            NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(1);
                            if (byteBufferValue != null) {
                                xcb.a(TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true), byteBufferValue2);
                                byteBufferValue.reuse();
                            }
                            if (byteBufferValue2 != null) {
                                byteBufferValue2.reuse();
                            }
                            objArr = true;
                        } else {
                            objArr = false;
                        }
                        queryFinalized.dispose();
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + n + " AND story_id = " + i10).stepThis().dispose();
                        if (objArr != false) {
                            i = -1;
                            SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                            int intValue = queryFinalized2.next() ? queryFinalized2.intValue(1) : 0;
                            queryFinalized2.dispose();
                            Locale locale2 = Locale.US;
                            sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (intValue + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                            break;
                        }
                        i = 0;
                        SQLiteCursor queryFinalized22 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                        if (queryFinalized22.next()) {
                        }
                        queryFinalized22.dispose();
                        Locale locale22 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (intValue + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                    } else {
                        if (storyItem instanceof TL_stories.TL_storyItem) {
                            qbbVar.l(n, storyItem);
                            Locale locale3 = Locale.US;
                            SQLiteCursor queryFinalized3 = sQLiteDatabase.queryFinalized("SELECT story_id FROM stories WHERE dialog_id = " + n + " AND story_id = " + i10, new Object[0]);
                            boolean next = queryFinalized3.next();
                            queryFinalized3.dispose();
                            if (!next) {
                                i = 1;
                                SQLiteCursor queryFinalized222 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                                if (queryFinalized222.next()) {
                                }
                                queryFinalized222.dispose();
                                Locale locale222 = Locale.US;
                                sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (intValue + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                            }
                        }
                        i = 0;
                        SQLiteCursor queryFinalized2222 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                        if (queryFinalized2222.next()) {
                        }
                        queryFinalized2222.dispose();
                        Locale locale2222 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (intValue + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                    }
                } catch (Throwable th) {
                    vi7Var.p(th, true);
                    return;
                }
            case 18:
                ((qbb) obj2).j((ArrayList) obj);
                break;
            case 19:
                jab jabVar = (jab) obj;
                vi7 vi7Var2 = ((qbb) obj2).b;
                SQLiteDatabase sQLiteDatabase2 = vi7Var2.b;
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                try {
                    SQLiteCursor queryFinalized4 = sQLiteDatabase2.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
                    while (queryFinalized4.next()) {
                        longSparseIntArray.put(queryFinalized4.longValue(0), queryFinalized4.intValue(1));
                    }
                } catch (Exception e) {
                    vi7Var2.p(e, true);
                }
                gl.d3(new w1b((Object) jabVar, (Object) longSparseIntArray, (byte) 20));
                break;
            case 20:
                ((jab) obj2).a((LongSparseIntArray) obj);
                break;
            case 21:
                ((qbb) obj2).f((jab) obj);
                break;
            case 22:
                ((jab) obj2).a((TL_stories.TL_stories_allStories) obj);
                break;
            case 23:
                Runnable runnable2 = (Runnable) obj;
                if (!((aw0) obj2).b) {
                    runnable2.run();
                    break;
                }
                break;
            case 24:
                aw0 aw0Var = (aw0) obj;
                ((Runnable[]) obj2)[0] = null;
                ((w1b) aw0Var.d).run();
                rbb rbbVar = (rbb) aw0Var.e;
                if (rbbVar != null) {
                    rbbVar.K();
                    break;
                }
                break;
            case 25:
                sbb sbbVar = (sbb) obj2;
                View view = (View) obj;
                sbbVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                h51 h51Var = sbbVar.H;
                if (h51Var != null) {
                    h51Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                sbbVar.N = false;
                sbbVar.e();
                break;
            case 26:
                gcb gcbVar = (gcb) obj2;
                u96 u96Var = (u96) obj;
                u96 u96Var2 = gcbVar.a;
                if (u96Var == u96Var2 && u96Var2 != null) {
                    CharacterStyle characterStyle = u96Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        hcb hcbVar = gcbVar.v;
                        q96 q96Var = gcbVar.c;
                        Objects.requireNonNull(q96Var);
                        hcbVar.L.H((URLSpan) characterStyle, hcbVar, new pbb(q96Var, b2));
                        gcbVar.a = null;
                        break;
                    }
                }
                break;
            case 27:
                scb scbVar = (scb) obj2;
                un3 un3Var = (un3) obj;
                if (un3Var != null) {
                    scb.z = scbVar.b;
                    scb.A = un3Var;
                }
                if (!scbVar.h) {
                    scbVar.f = un3Var;
                    if (un3Var != null && (runnable = scbVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 28:
                ddb ddbVar2 = (ddb) obj2;
                TLObject tLObject4 = (TLObject) obj;
                ddbVar2.e1 = 0;
                if (tLObject4 instanceof Vector) {
                    ddbVar2.V0 = new ArrayList();
                    Vector vector = (Vector) tLObject4;
                    for (int i11 = 0; i11 < vector.objects.size(); i11++) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(i11);
                        TLRPC.Document document2 = stickerSetCovered.cover;
                        if (document2 == null && !stickerSetCovered.covers.isEmpty()) {
                            document2 = stickerSetCovered.covers.get(0);
                        }
                        if (document2 == null && (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered)) {
                            TLRPC.TL_stickerSetFullCovered tL_stickerSetFullCovered = (TLRPC.TL_stickerSetFullCovered) stickerSetCovered;
                            if (!tL_stickerSetFullCovered.documents.isEmpty()) {
                                document2 = tL_stickerSetFullCovered.documents.get(0);
                            }
                        }
                        if (document2 != null) {
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            ddbVar2.V0.add(tL_inputDocument);
                        }
                    }
                    break;
                }
                break;
            default:
                tdb tdbVar = (tdb) obj2;
                TLObject tLObject5 = (TLObject) obj;
                if (tLObject5 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject5;
                    fg7.s1(tdbVar.a).j4(webpagepreview.users, false);
                    fg7.s1(tdbVar.a).c4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage == null) {
                            TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                            tdbVar.X1 = webPage;
                            if (tdb.W0(webPage)) {
                                TLRPC.WebPage webPage2 = tdbVar.X1;
                                j = webPage2 == null ? 0L : webPage2.id;
                                tdbVar.W1 = j;
                                tdbVar.X1 = null;
                                tdbVar.Y1 = j != 0;
                                o84Var = tdbVar.O1;
                                if (o84Var != null) {
                                    o84Var.O(true);
                                    break;
                                }
                            } else {
                                tdbVar.W1 = 0L;
                            }
                        } else {
                            tdbVar.X1 = null;
                            tdbVar.W1 = 0L;
                        }
                        j = 0;
                        tdbVar.Y1 = j != 0;
                        o84Var = tdbVar.O1;
                        if (o84Var != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage == null) {
                }
                j = 0;
                tdbVar.Y1 = j != 0;
                o84Var = tdbVar.O1;
                if (o84Var != null) {
                }
                break;
        }
    }

    public /* synthetic */ w1b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
