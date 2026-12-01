// default package

import android.content.ClipboardManager;
import android.net.Uri;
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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y1b(TLObject tLObject, TLRPC.Document document) {
        this.a = (byte) 7;
        this.c = tLObject;
        this.b = document;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02f0 A[Catch: all -> 0x031a, TryCatch #1 {all -> 0x031a, blocks: (B:145:0x0237, B:148:0x0247, B:150:0x0267, B:152:0x0271, B:154:0x0281, B:156:0x0287, B:159:0x02d8, B:161:0x02f0, B:162:0x02f4, B:167:0x02ab, B:169:0x02af), top: B:144:0x0237 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c5  */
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
        p84 p84Var;
        byte b = this.a;
        int i2 = 4;
        byte b2 = 2;
        String str = null;
        byte b3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                z1b z1bVar = (z1b) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList = z1bVar.l;
                int i3 = z1bVar.a;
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
                        nr7.f(i3).k(nr7.H3, Long.valueOf(z1bVar.b), z1bVar);
                        break;
                    }
                }
                break;
            case 1:
                new p31(((yx0[]) obj2)[0].E, (ysb) obj).Q(R.raw.copy, 36, ve6.M0(2131744596, null)).k(false);
                break;
            case 2:
                c5b c5bVar = (c5b) obj2;
                c5bVar.J1 = true;
                c5bVar.z0(new e2b((g2b) obj, b2));
                gl.e3(new m4b(c5bVar, (byte) 1), 240L);
                break;
            case 3:
                i7b i7bVar = (i7b) obj;
                tq3 tq3Var = ((k7b) ((qu8) obj2).b).e;
                tq3Var.getClass();
                vj5 vj5Var = (vj5) tq3Var.a;
                x1f.p(vj5Var.k);
                pr5 pr5Var = i7bVar.e;
                HashSet hashSet = vj5Var.h;
                nr5 listIterator = pr5Var.listIterator(0);
                while (listIterator.hasNext()) {
                    g7b g7bVar = (g7b) listIterator.next();
                    Object obj3 = g7bVar.a;
                    h7b h7bVar = g7bVar.c;
                    String str2 = g7bVar.b;
                    if (hashSet.contains(obj3) && !hashSet.contains(str2)) {
                        mr5 mr5Var = new mr5(i2);
                        mr5 mr5Var2 = new mr5(i2);
                        pr5 pr5Var2 = vj5Var.d;
                        tr5 tr5Var = h7bVar.c;
                        int size = pr5Var2.size();
                        int i5 = b3;
                        while (i5 < size) {
                            Object obj4 = pr5Var2.get(i5);
                            i5++;
                            byte b4 = b3;
                            rk5 rk5Var = (rk5) obj4;
                            Uri uri = (Uri) rk5Var.b.get(obj3);
                            String str3 = rk5Var.a.b;
                            uri.getClass();
                            if (tr5Var.containsKey(str3)) {
                                build = (Uri) tr5Var.get(str3);
                                build.getClass();
                            } else {
                                build = vj5.b(uri, h7bVar).build();
                            }
                            if (build != null) {
                                mr5Var.c(build);
                                mr5Var2.c(uri);
                            }
                            b3 = b4;
                        }
                        byte b5 = b3;
                        vj5.d(g7bVar, vj5Var.e, mr5Var, mr5Var2);
                        vj5.d(g7bVar, vj5Var.f, mr5Var, mr5Var2);
                        vj5.d(g7bVar, vj5Var.g, mr5Var, mr5Var2);
                        hashSet.add(str2);
                        yl6 yl6Var = vj5Var.b;
                        ce9 f = mr5Var.f();
                        ce9 f2 = mr5Var2.f();
                        HashMap hashMap = ((sc3) yl6Var.b).d;
                        x1f.p(f.d == f2.d ? 1 : b5);
                        for (int i6 = b5; i6 < f.d; i6++) {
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
                        b3 = b5;
                        i2 = 4;
                    }
                }
                vj5Var.m = i7bVar.d;
                vj5Var.e(-9223372036854775807L);
                break;
            case 4:
                l8b l8bVar = (l8b) obj2;
                l8bVar.H = false;
                i8b[] i8bVarArr = (i8b[]) ((ArrayList) obj).toArray(new i8b[0]);
                l8bVar.I = i8bVarArr;
                if (i8bVarArr.length > 0) {
                    l8bVar.c0.setScaleX(0.3f);
                    l8bVar.c0.setScaleY(0.3f);
                    l8bVar.c0.setAlpha(0.0f);
                    l8bVar.c0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(q53.f).start();
                    break;
                }
                break;
            case 5:
                q8b q8bVar = (q8b) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (q8bVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q8bVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document.id) {
                        tL_messages_stickerSet.documents.add(document);
                        q8bVar.d(q8bVar.r, q8bVar.f, q8bVar.s);
                        break;
                    }
                }
                break;
            case 6:
                ((StickersActivity) obj2).q0((q8b) obj);
                break;
            case 7:
                nr7 f3 = nr7.f(bgc.t0);
                Boolean bool = Boolean.FALSE;
                f3.m(nr7.t3, bool, (TLObject) obj, (TLRPC.Document) obj2, null, bool);
                break;
            case 8:
                lw1 lw1Var = (lw1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (lw1Var != null) {
                    lw1Var.a(Boolean.valueOf(tL_error == null));
                    break;
                }
                break;
            case 9:
                rab rabVar = (rab) obj2;
                TLObject tLObject2 = (TLObject) obj;
                tab tabVar = rabVar.q;
                int i7 = rabVar.c;
                ArrayList arrayList2 = rabVar.i;
                rabVar.I = 0;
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
                        a87 a87Var = new a87(i7, tL_foundStory2.storyItem);
                        a87Var.r0(false);
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(Integer.valueOf(arrayList2.size()));
                        rabVar.F.add(arrayList4);
                        arrayList2.add(a87Var);
                    }
                    rabVar.J = Math.max(arrayList2.size(), tL_foundStories.count);
                    if (tL_foundStories.stories.isEmpty()) {
                        rabVar.J = arrayList2.size();
                    }
                    if (arrayList2.size() < tL_foundStories.count && !tL_foundStories.stories.isEmpty()) {
                        str = tL_foundStories.next_offset;
                    }
                    rabVar.H = str;
                    rabVar.G = false;
                    gl.r(tabVar);
                    gl.d3(tabVar);
                    break;
                }
                break;
            case 10:
                sab sabVar = (sab) obj2;
                ArrayList arrayList5 = sabVar.h;
                arrayList5.clear();
                arrayList5.addAll((List) obj);
                sabVar.d = true;
                sabVar.e = false;
                sabVar.d();
                nr7.f(sabVar.a).k(nr7.k3, Long.valueOf(sabVar.b), sabVar);
                break;
            case 11:
                sab sabVar2 = (sab) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ArrayList arrayList6 = sabVar2.g;
                ArrayList arrayList7 = sabVar2.h;
                if (tLObject3 instanceof TL_stories.TL_albums) {
                    TL_stories.TL_albums tL_albums = (TL_stories.TL_albums) tLObject3;
                    ArrayList arrayList8 = new ArrayList(tL_albums.albums.size());
                    ArrayList<TL_stories.TL_storyAlbum> arrayList9 = tL_albums.albums;
                    int size3 = arrayList9.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList9.get(i9);
                        i9++;
                        arrayList8.add(xab.a(tL_storyAlbum));
                    }
                    arrayList7.clear();
                    arrayList7.addAll(arrayList8);
                    arrayList6.clear();
                    arrayList6.addAll(arrayList8);
                    sabVar2.f = true;
                    sabVar2.e = false;
                    sabVar2.f(true);
                    break;
                } else if (tLObject3 instanceof TL_stories.TL_albumsNotModified) {
                    arrayList7.clear();
                    arrayList7.addAll(arrayList6);
                    sabVar2.f = true;
                    sabVar2.e = false;
                    nr7.f(sabVar2.a).k(nr7.k3, Long.valueOf(sabVar2.b), sabVar2);
                    break;
                }
                break;
            case 12:
                ((shc) obj).a((wab) obj2);
                break;
            case 13:
                fg7.s1(((cbb) obj2).N.a).O1().b0((TL_stories.TL_updateStory) obj);
                break;
            case 14:
                cbb cbbVar = (cbb) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                cdb cdbVar = cbbVar.c;
                cdbVar.w = true;
                dbb dbbVar = cbbVar.N;
                if (dbbVar.m(tL_error2)) {
                    cdbVar.x = null;
                } else {
                    cdbVar.x = tL_error2;
                }
                cbbVar.d = true;
                cbbVar.J = true;
                cbbVar.I = true;
                dbbVar.w.d(cdbVar);
                break;
            case 15:
                cbb cbbVar2 = (cbb) obj2;
                cbbVar2.c.c((File) obj);
                gl.d3(new abb(cbbVar2, b3));
                break;
            case 16:
                obb obbVar = (obb) obj2;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj;
                vi7 vi7Var = obbVar.b;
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
                                wcb.a(TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true), byteBufferValue2);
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
                            obbVar.l(n, storyItem);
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
            case 17:
                ((obb) obj2).j((ArrayList) obj);
                break;
            case 18:
                iab iabVar = (iab) obj;
                vi7 vi7Var2 = ((obb) obj2).b;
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
                gl.d3(new y1b(iabVar, longSparseIntArray, (byte) 19));
                break;
            case 19:
                ((iab) obj2).a((LongSparseIntArray) obj);
                break;
            case 20:
                ((obb) obj2).f((iab) obj);
                break;
            case 21:
                ((iab) obj2).a((TL_stories.TL_stories_allStories) obj);
                break;
            case 22:
                Runnable runnable2 = (Runnable) obj;
                if (!((aw0) obj2).b) {
                    runnable2.run();
                    break;
                }
                break;
            case 23:
                aw0 aw0Var = (aw0) obj;
                ((Runnable[]) obj2)[0] = null;
                ((y1b) aw0Var.d).run();
                pbb pbbVar = (pbb) aw0Var.e;
                if (pbbVar != null) {
                    pbbVar.K();
                    break;
                }
                break;
            case 24:
                qbb qbbVar = (qbb) obj2;
                View view = (View) obj;
                qbbVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                h51 h51Var = qbbVar.H;
                if (h51Var != null) {
                    h51Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                qbbVar.N = false;
                qbbVar.e();
                break;
            case 25:
                fcb fcbVar = (fcb) obj2;
                u96 u96Var = (u96) obj;
                u96 u96Var2 = fcbVar.a;
                if (u96Var == u96Var2 && u96Var2 != null) {
                    CharacterStyle characterStyle = u96Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        gcb gcbVar = fcbVar.v;
                        q96 q96Var = fcbVar.c;
                        Objects.requireNonNull(q96Var);
                        gcbVar.L.H((URLSpan) characterStyle, gcbVar, new ubb(q96Var, r8 ? (byte) 1 : (byte) 0));
                        fcbVar.a = null;
                        break;
                    }
                }
                break;
            case 26:
                rcb rcbVar = (rcb) obj2;
                vn3 vn3Var = (vn3) obj;
                if (vn3Var != null) {
                    rcb.z = rcbVar.b;
                    rcb.A = vn3Var;
                }
                if (!rcbVar.h) {
                    rcbVar.f = vn3Var;
                    if (vn3Var != null && (runnable = rcbVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 27:
                cdb cdbVar2 = (cdb) obj2;
                TLObject tLObject4 = (TLObject) obj;
                cdbVar2.e1 = 0;
                if (tLObject4 instanceof Vector) {
                    cdbVar2.V0 = new ArrayList();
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
                            cdbVar2.V0.add(tL_inputDocument);
                        }
                    }
                    break;
                }
                break;
            case 28:
                rdb rdbVar = (rdb) obj2;
                TLObject tLObject5 = (TLObject) obj;
                if (tLObject5 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject5;
                    fg7.s1(rdbVar.a).j4(webpagepreview.users, false);
                    fg7.s1(rdbVar.a).c4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage == null) {
                            TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                            rdbVar.X1 = webPage;
                            if (rdb.W0(webPage)) {
                                TLRPC.WebPage webPage2 = rdbVar.X1;
                                j = webPage2 == null ? 0L : webPage2.id;
                                rdbVar.W1 = j;
                                rdbVar.X1 = null;
                                rdbVar.Y1 = j != 0;
                                p84Var = rdbVar.O1;
                                if (p84Var != null) {
                                    p84Var.O(true);
                                    break;
                                }
                            } else {
                                rdbVar.W1 = 0L;
                            }
                        } else {
                            rdbVar.X1 = null;
                            rdbVar.W1 = 0L;
                        }
                        j = 0;
                        rdbVar.Y1 = j != 0;
                        p84Var = rdbVar.O1;
                        if (p84Var != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage == null) {
                }
                j = 0;
                rdbVar.Y1 = j != 0;
                p84Var = rdbVar.O1;
                if (p84Var != null) {
                }
                break;
            default:
                rdb rdbVar2 = (rdb) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) rdbVar2.getContext().getSystemService("clipboard");
                hv3 hv3Var = rdbVar2.P1.d;
                char c = ((TextUtils.isEmpty(hv3Var.getText()) || TextUtils.equals(hv3Var.getText(), "https://") || TextUtils.isEmpty(hv3Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip()) ? (char) 1 : (char) 0;
                yo8.t(textView.animate().alpha(c != 0 ? 1.0f : 0.0f).scaleX(c != 0 ? 1.0f : 0.7f).scaleY(c == 0 ? 0.7f : 1.0f), q53.h, 300L);
                break;
        }
    }

    public /* synthetic */ y1b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
