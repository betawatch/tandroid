// default package

import android.net.Uri;
import android.view.MotionEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class yza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yza(x4b x4bVar, boolean[] zArr, fkc fkcVar) {
        this.a = (byte) 11;
        this.b = zArr;
        this.c = fkcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ea A[Catch: all -> 0x0114, TryCatch #0 {all -> 0x0114, blocks: (B:8:0x0031, B:11:0x0041, B:13:0x0061, B:15:0x006b, B:17:0x007b, B:19:0x0081, B:22:0x00d2, B:24:0x00ea, B:25:0x00ee, B:30:0x00a5, B:32:0x00a9), top: B:7:0x0031 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        k97 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.TL_messageReactions tL_messageReactions2;
        Uri build;
        int i;
        Object[] objArr;
        byte b = this.a;
        int i2 = 4;
        byte b2 = 2;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        r7 = null;
        String str = null;
        arrayList = null;
        arrayList = null;
        arrayList = null;
        byte b3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                m2b m2bVar = (m2b) obj2;
                if (((x4b) obj).e) {
                    m2bVar.b2.setLoading(false);
                    m2bVar.g1();
                    break;
                } else {
                    z31 Q = m2bVar.j().Q(R.raw.error, 36, fg6.a0(null, null, 2131743475, "NO_BALANCE"));
                    Q.u = true;
                    Q.j();
                    break;
                }
            case 1:
                ((m2b) obj2).j().g0((TLRPC.TL_error) obj, false);
                break;
            case 2:
                qh7.s1(((m2b) obj2).a).Z3((TLRPC.Updates) ((TLObject) obj), false);
                break;
            case 3:
                m2b m2bVar2 = (m2b) obj2;
                h41.b0((gw1) obj).L(R.raw.gift, fg6.M0(2131744695, null), ul.U2(fg6.a0(null, null, 2131744693, ai3.s(m2bVar2.O1))), fg6.M0(2131744694, null), new yya(m2bVar2, (byte) 10)).k(true);
                break;
            case 4:
                m2b m2bVar3 = (m2b) obj2;
                ((boolean[]) obj)[0] = true;
                m2bVar3.b2.setLoading(false);
                m2bVar3.g1();
                break;
            case 5:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                f10.v(fg6.a0(null, null, 2131749400, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), ((m2b) obj2).j(), R.raw.ic_delete, 36);
                break;
            case 6:
                ((m2b) obj2).o2((CharSequence) obj);
                break;
            case 7:
                ((m2b) obj2).E1((TL_stars.TL_payments_uniqueStarGift) obj);
                break;
            case 8:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((wd) obj2).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tL_error == null || !"STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        gu2.u(null, 2131743478, h41.b0(S), R.raw.error, 36);
                        break;
                    } else {
                        gu2.u(null, 2131743477, h41.b0(S), R.raw.fire_on, 36);
                        break;
                    }
                }
                break;
            case 9:
                a3b a3bVar = (a3b) obj2;
                gw1 gw1Var = (gw1) obj;
                mg0 mg0Var = a3bVar.b;
                if (mg0Var != null) {
                    try {
                        mg0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    a3bVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    mg0 mg0Var2 = a3bVar.b;
                    if (mg0Var2 instanceof qd2) {
                        messageObject = ((qd2) mg0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message = messageObject.k;
                            if (message != null && (tL_messageReactions2 = message.reactions) != null) {
                                arrayList = tL_messageReactions2.top_reactors;
                            }
                        }
                    } else if ((mg0Var2 instanceof km1) && (messageObject = ((km1) mg0Var2).getMessageObject()) != null) {
                        TLRPC.Message message2 = messageObject.k;
                        if (message2 != null && (tL_messageReactions = message2.reactions) != null) {
                            arrayList = tL_messageReactions.top_reactors;
                        }
                    }
                    ArrayList<TLRPC.MessageReactor> arrayList2 = arrayList;
                    v4b v4bVar = x4b.v(messageObject.K1, false).B;
                    if (v4bVar != null) {
                        v4bVar.b();
                    }
                    TLRPC.ChatFull chatFull = gw1Var.s8;
                    k97 k97Var = messageObject;
                    t7b t7bVar = new t7b(a3bVar.getContext(), gw1Var.getCurrentAccount(), gw1Var.a(), gw1Var, k97Var, arrayList2, chatFull == null || chatFull.paid_reactions_available, false, 0L, gw1Var.getResourceProvider());
                    k97Var.f1();
                    mg0 mg0Var3 = a3bVar.b;
                    t7bVar.L1 = gw1Var;
                    t7bVar.M1 = mg0Var3;
                    t7bVar.show();
                    break;
                }
                break;
            case 10:
                TLObject tLObject = (TLObject) obj2;
                ax9 ax9Var = (ax9) obj;
                if (tLObject instanceof TL_stars.StarGifts) {
                    ax9Var.a((TL_stars.StarGifts) tLObject);
                    break;
                } else {
                    ax9Var.a(null);
                    break;
                }
            case 11:
                boolean[] zArr = (boolean[]) obj2;
                fkc fkcVar = (fkc) obj;
                if (!zArr[0]) {
                    fkcVar.a("cancelled", 0L);
                    zArr[0] = true;
                    break;
                }
                break;
            case 12:
                o4b o4bVar = (o4b) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList3 = o4bVar.l;
                int i3 = o4bVar.a;
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    qh7.s1(i3).k4(tL_payments_savedStarGifts.users, false);
                    qh7.s1(i3).d4(tL_payments_savedStarGifts.chats, false);
                    if (tL_payments_savedStarGifts.gifts.size() > 0) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(0);
                        int i4 = 0;
                        while (i4 < arrayList3.size() && ((TL_stars.SavedStarGift) arrayList3.get(i4)).pinned_to_top) {
                            i4++;
                        }
                        arrayList3.add(i4, savedStarGift);
                        yt7.f(i3).k(yt7.J3, Long.valueOf(o4bVar.b), o4bVar);
                        break;
                    }
                }
                break;
            case 13:
                new h41(((qy0[]) obj2)[0].E, (nvb) obj).Q(R.raw.copy, 36, fg6.M0(2131744546, null)).k(false);
                break;
            case 14:
                t7b t7bVar2 = (t7b) obj2;
                t7bVar2.J1 = true;
                t7bVar2.z0(new t4b((v4b) obj, b2));
                ul.f3(new d7b(t7bVar2, (byte) 1), 240L);
                break;
            case 15:
                y9b y9bVar = (y9b) obj;
                ad3 ad3Var = ((aab) ((he9) obj2).b).e;
                ad3Var.getClass();
                dl5 dl5Var = (dl5) ad3Var.b;
                u4f.p(dl5Var.k);
                ys5 ys5Var = y9bVar.e;
                HashSet hashSet = dl5Var.h;
                ws5 listIterator = ys5Var.listIterator(0);
                while (listIterator.hasNext()) {
                    w9b w9bVar = (w9b) listIterator.next();
                    Object obj3 = w9bVar.a;
                    x9b x9bVar = w9bVar.c;
                    String str2 = w9bVar.b;
                    if (hashSet.contains(obj3) && !hashSet.contains(str2)) {
                        vs5 vs5Var = new vs5(i2);
                        vs5 vs5Var2 = new vs5(i2);
                        ys5 ys5Var2 = dl5Var.d;
                        ct5 ct5Var = x9bVar.c;
                        int size = ys5Var2.size();
                        int i5 = b3;
                        while (i5 < size) {
                            Object obj4 = ys5Var2.get(i5);
                            i5++;
                            byte b4 = b3;
                            zl5 zl5Var = (zl5) obj4;
                            Uri uri = (Uri) zl5Var.b.get(obj3);
                            String str3 = zl5Var.a.b;
                            uri.getClass();
                            if (ct5Var.containsKey(str3)) {
                                build = (Uri) ct5Var.get(str3);
                                build.getClass();
                            } else {
                                build = dl5.b(uri, x9bVar).build();
                            }
                            if (build != null) {
                                vs5Var.c(build);
                                vs5Var2.c(uri);
                            }
                            b3 = b4;
                        }
                        byte b5 = b3;
                        dl5.d(w9bVar, dl5Var.e, vs5Var, vs5Var2);
                        dl5.d(w9bVar, dl5Var.f, vs5Var, vs5Var2);
                        dl5.d(w9bVar, dl5Var.g, vs5Var, vs5Var2);
                        hashSet.add(str2);
                        v35 v35Var = dl5Var.b;
                        ig9 f = vs5Var.f();
                        ig9 f2 = vs5Var2.f();
                        HashMap hashMap = ((rd3) v35Var.b).d;
                        u4f.p(f.d == f2.d ? 1 : b5);
                        for (int i6 = b5; i6 < f.d; i6++) {
                            qd3 qd3Var = (qd3) hashMap.get(f2.get(i6));
                            qd3Var.getClass();
                            Uri uri2 = (Uri) f.get(i6);
                            qd3Var.a.b.put(str2, uri2);
                            HashMap hashMap2 = qd3Var.b;
                            pd3 pd3Var = (pd3) hashMap2.get(uri2);
                            if (pd3Var == null) {
                                hashMap2.put(uri2, new pd3(qd3Var.d, uri2, str2));
                            } else {
                                pd3Var.b.add(str2);
                            }
                            hashMap.put(uri2, qd3Var);
                        }
                        b3 = b5;
                        i2 = 4;
                    }
                }
                dl5Var.m = y9bVar.d;
                dl5Var.e(-9223372036854775807L);
                break;
            case 16:
                bbb bbbVar = (bbb) obj2;
                bbbVar.H = false;
                yab[] yabVarArr = (yab[]) ((ArrayList) obj).toArray(new yab[0]);
                bbbVar.I = yabVarArr;
                if (yabVarArr.length > 0) {
                    bbbVar.c0.setScaleX(0.3f);
                    bbbVar.c0.setScaleY(0.3f);
                    bbbVar.c0.setAlpha(0.0f);
                    bbbVar.c0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(n63.f).start();
                    break;
                }
                break;
            case 17:
                gbb gbbVar = (gbb) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (gbbVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = gbbVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document.id) {
                        tL_messages_stickerSet.documents.add(document);
                        gbbVar.d(gbbVar.r, gbbVar.f, gbbVar.s);
                        break;
                    }
                }
                break;
            case 18:
                ((StickersActivity) obj2).r0((gbb) obj);
                break;
            case 19:
                yt7 f3 = yt7.f(uic.t0);
                Boolean bool = Boolean.FALSE;
                f3.m(yt7.v3, bool, (TLObject) obj2, (TLRPC.Document) obj, null, bool);
                break;
            case 20:
                dx1 dx1Var = (dx1) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                if (dx1Var != null) {
                    dx1Var.a(Boolean.valueOf(tL_error2 == null));
                    break;
                }
                break;
            case 21:
                jdb jdbVar = (jdb) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ldb ldbVar = jdbVar.q;
                int i7 = jdbVar.c;
                ArrayList arrayList4 = jdbVar.i;
                jdbVar.I = 0;
                if (tLObject3 instanceof TL_stories.TL_foundStories) {
                    TL_stories.TL_foundStories tL_foundStories = (TL_stories.TL_foundStories) tLObject3;
                    qh7.s1(i7).k4(tL_foundStories.users, false);
                    qh7.s1(i7).d4(tL_foundStories.chats, false);
                    ArrayList<TL_stories.TL_foundStory> arrayList5 = tL_foundStories.stories;
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        TL_stories.TL_foundStory tL_foundStory = arrayList5.get(i8);
                        i8++;
                        TL_stories.TL_foundStory tL_foundStory2 = tL_foundStory;
                        tL_foundStory2.storyItem.dialogId = ai3.n(tL_foundStory2.peer);
                        tL_foundStory2.storyItem.messageId = arrayList4.size();
                        k97 k97Var2 = new k97(i7, tL_foundStory2.storyItem);
                        k97Var2.r0(false);
                        ArrayList arrayList6 = new ArrayList();
                        arrayList6.add(Integer.valueOf(arrayList4.size()));
                        jdbVar.F.add(arrayList6);
                        arrayList4.add(k97Var2);
                    }
                    jdbVar.J = Math.max(arrayList4.size(), tL_foundStories.count);
                    if (tL_foundStories.stories.isEmpty()) {
                        jdbVar.J = arrayList4.size();
                    }
                    if (arrayList4.size() < tL_foundStories.count && !tL_foundStories.stories.isEmpty()) {
                        str = tL_foundStories.next_offset;
                    }
                    jdbVar.H = str;
                    jdbVar.G = false;
                    ul.r(ldbVar);
                    ul.e3(ldbVar);
                    break;
                }
                break;
            case 22:
                kdb kdbVar = (kdb) obj2;
                ArrayList arrayList7 = kdbVar.h;
                arrayList7.clear();
                arrayList7.addAll((List) obj);
                kdbVar.d = true;
                kdbVar.e = false;
                kdbVar.d();
                yt7.f(kdbVar.a).k(yt7.m3, Long.valueOf(kdbVar.b), kdbVar);
                break;
            case 23:
                kdb kdbVar2 = (kdb) obj2;
                TLObject tLObject4 = (TLObject) obj;
                ArrayList arrayList8 = kdbVar2.g;
                ArrayList arrayList9 = kdbVar2.h;
                if (tLObject4 instanceof TL_stories.TL_albums) {
                    TL_stories.TL_albums tL_albums = (TL_stories.TL_albums) tLObject4;
                    ArrayList arrayList10 = new ArrayList(tL_albums.albums.size());
                    ArrayList<TL_stories.TL_storyAlbum> arrayList11 = tL_albums.albums;
                    int size3 = arrayList11.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList11.get(i9);
                        i9++;
                        arrayList10.add(pdb.a(tL_storyAlbum));
                    }
                    arrayList9.clear();
                    arrayList9.addAll(arrayList10);
                    arrayList8.clear();
                    arrayList8.addAll(arrayList10);
                    kdbVar2.f = true;
                    kdbVar2.e = false;
                    kdbVar2.g(true);
                    break;
                } else if (tLObject4 instanceof TL_stories.TL_albumsNotModified) {
                    arrayList9.clear();
                    arrayList9.addAll(arrayList8);
                    kdbVar2.f = true;
                    kdbVar2.e = false;
                    yt7.f(kdbVar2.a).k(yt7.m3, Long.valueOf(kdbVar2.b), kdbVar2);
                    break;
                }
                break;
            case 24:
                ((mkc) obj).a((odb) obj2);
                break;
            case 25:
                qh7.s1(((udb) obj2).N.a).O1().b0((TL_stories.TL_updateStory) obj);
                break;
            case 26:
                udb udbVar = (udb) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                ufb ufbVar = udbVar.c;
                ufbVar.w = true;
                vdb vdbVar = udbVar.N;
                if (vdbVar.m(tL_error3)) {
                    ufbVar.x = null;
                } else {
                    ufbVar.x = tL_error3;
                }
                udbVar.d = true;
                udbVar.J = true;
                udbVar.I = true;
                vdbVar.w.d(ufbVar);
                break;
            case 27:
                udb udbVar2 = (udb) obj2;
                udbVar2.c.c((File) obj);
                ul.e3(new sdb(udbVar2, b3));
                break;
            case 28:
                heb hebVar = (heb) obj2;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj;
                gk7 gk7Var = hebVar.b;
                SQLiteDatabase sQLiteDatabase = gk7Var.b;
                try {
                    long n = ai3.n(tL_updateStory.peer);
                    TL_stories.StoryItem storyItem = tL_updateStory.story;
                    int i10 = storyItem.id;
                    if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + n + " AND story_id = " + i10, new Object[0]);
                        if (queryFinalized.next()) {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                            NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(1);
                            if (byteBufferValue != null) {
                                ofb.a(TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true), byteBufferValue2);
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
                            hebVar.l(n, storyItem);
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
                    gk7Var.p(th, true);
                    return;
                }
            default:
                ((heb) obj2).j((ArrayList) obj);
                break;
        }
    }

    public /* synthetic */ yza(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
