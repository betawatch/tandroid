// default package

import android.net.Uri;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.TextView;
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
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class xab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xab(zfb zfbVar, boolean[] zArr, vwc vwcVar) {
        this.a = (byte) 12;
        this.b = zArr;
        this.c = vwcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e3 A[Catch: all -> 0x010d, TryCatch #1 {all -> 0x010d, blocks: (B:5:0x002a, B:8:0x003a, B:10:0x005a, B:12:0x0064, B:14:0x0074, B:16:0x007a, B:19:0x00cb, B:21:0x00e3, B:22:0x00e7, B:28:0x009e, B:30:0x00a2), top: B:4:0x002a }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        qh7 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.TL_messageReactions tL_messageReactions2;
        Uri build;
        int i;
        Object[] objArr;
        byte b = this.a;
        int i2 = 4;
        byte b2 = 3;
        byte b3 = 2;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        r9 = null;
        String str = null;
        arrayList = null;
        arrayList = null;
        arrayList = null;
        byte b4 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ndb ndbVar = (ndb) obj2;
                if (((zfb) obj).e) {
                    ndbVar.e2.setLoading(false);
                    ndbVar.k1();
                    break;
                } else {
                    u51 Q = ndbVar.j().Q(R.raw.error, 36, uo6.a0(null, null, 2131743327, "NO_BALANCE"));
                    Q.u = true;
                    Q.j();
                    break;
                }
            case 1:
                TextView textView = (TextView) obj2;
                CharSequence charSequence = (CharSequence) obj;
                int width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight();
                if (width > 0 && (charSequence instanceof Spanned)) {
                    Spanned spanned = (Spanned) charSequence;
                    a81[] a81VarArr = (a81[]) spanned.getSpans(0, spanned.length(), a81.class);
                    float f = width;
                    if (Layout.getDesiredWidth(charSequence, textView.getPaint()) > f) {
                        if (a81VarArr.length == 0) {
                            charSequence = TextUtils.ellipsize(charSequence, textView.getPaint(), f, TextUtils.TruncateAt.END);
                        } else {
                            int max = Math.max(0, spanned.getSpanStart(a81VarArr[0]) - 1);
                            CharSequence subSequence = charSequence.subSequence(0, max);
                            CharSequence subSequence2 = charSequence.subSequence(max, charSequence.length());
                            charSequence = TextUtils.concat(TextUtils.ellipsize(subSequence, textView.getPaint(), Math.max(0.0f, (f - Layout.getDesiredWidth(subSequence2, textView.getPaint())) - cn.M(1.0f)), TextUtils.TruncateAt.END), subSequence2);
                        }
                    }
                    if (!TextUtils.equals(charSequence, textView.getText())) {
                        textView.setText(charSequence);
                        break;
                    }
                }
                break;
            case 2:
                Boolean bool = Boolean.FALSE;
                ((qt2) obj2).a(bool);
                ((z08) obj).a(bool);
                break;
            case 3:
                cq7.w1(((ndb) obj2).a).e4((TLRPC.Updates) ((TLObject) obj), false);
                break;
            case 4:
                ((ndb) obj2).j().g0((TLRPC.TL_error) obj, false);
                break;
            case 5:
                ndb ndbVar2 = (ndb) obj2;
                b61.b0((wx1) obj).L(R.raw.gift, uo6.M0(2131744549, null), cn.W2(uo6.a0(null, null, 2131744547, im3.s(ndbVar2.R1))), uo6.M0(2131744548, null), new hbb(ndbVar2, b2)).k(true);
                break;
            case 6:
                ndb ndbVar3 = (ndb) obj2;
                ((boolean[]) obj)[0] = true;
                ndbVar3.e2.setLoading(false);
                ndbVar3.k1();
                break;
            case 7:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                y50.w(uo6.a0(null, null, 2131749307, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), ((ndb) obj2).j(), R.raw.ic_delete, 36);
                break;
            case 8:
                ((ndb) obj2).v2((CharSequence) obj);
                break;
            case 9:
                ((ndb) obj2).J1((TL_stars.TL_payments_uniqueStarGift) obj);
                break;
            case 10:
                beb bebVar = (beb) obj2;
                wx1 wx1Var = (wx1) obj;
                di0 di0Var = bebVar.b;
                if (di0Var != null) {
                    try {
                        di0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    bebVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    di0 di0Var2 = bebVar.b;
                    if (di0Var2 instanceof dg2) {
                        messageObject = ((dg2) di0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message = messageObject.k;
                            if (message != null && (tL_messageReactions2 = message.reactions) != null) {
                                arrayList = tL_messageReactions2.top_reactors;
                            }
                        }
                    } else if ((di0Var2 instanceof do1) && (messageObject = ((do1) di0Var2).getMessageObject()) != null) {
                        TLRPC.Message message2 = messageObject.k;
                        if (message2 != null && (tL_messageReactions = message2.reactions) != null) {
                            arrayList = tL_messageReactions.top_reactors;
                        }
                    }
                    ArrayList<TLRPC.MessageReactor> arrayList2 = arrayList;
                    xfb xfbVar = zfb.v(messageObject.K1, false).B;
                    if (xfbVar != null) {
                        xfbVar.b();
                    }
                    TLRPC.ChatFull chatFull = wx1Var.x8;
                    qh7 qh7Var = messageObject;
                    vib vibVar = new vib(bebVar.getContext(), wx1Var.getCurrentAccount(), wx1Var.a(), wx1Var, qh7Var, arrayList2, chatFull == null || chatFull.paid_reactions_available, false, 0L, wx1Var.getResourceProvider());
                    qh7Var.i1();
                    di0 di0Var3 = bebVar.b;
                    vibVar.O1 = wx1Var;
                    vibVar.P1 = di0Var3;
                    vibVar.show();
                    break;
                }
                break;
            case 11:
                TLObject tLObject = (TLObject) obj2;
                yw9 yw9Var = (yw9) obj;
                if (tLObject instanceof TL_stars.StarGifts) {
                    yw9Var.a((TL_stars.StarGifts) tLObject);
                    break;
                } else {
                    yw9Var.a(null);
                    break;
                }
            case 12:
                boolean[] zArr = (boolean[]) obj2;
                vwc vwcVar = (vwc) obj;
                if (!zArr[0]) {
                    vwcVar.a("cancelled", 0L);
                    zArr[0] = true;
                    break;
                }
                break;
            case 13:
                qfb qfbVar = (qfb) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList3 = qfbVar.l;
                int i3 = qfbVar.a;
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    cq7.w1(i3).p4(tL_payments_savedStarGifts.users, false);
                    cq7.w1(i3).i4(tL_payments_savedStarGifts.chats, false);
                    if (tL_payments_savedStarGifts.gifts.size() > 0) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(0);
                        int i4 = 0;
                        while (i4 < arrayList3.size() && ((TL_stars.SavedStarGift) arrayList3.get(i4)).pinned_to_top) {
                            i4++;
                        }
                        arrayList3.add(i4, savedStarGift);
                        v28.f(i3).k(v28.M3, Long.valueOf(qfbVar.b), qfbVar);
                        break;
                    }
                }
                break;
            case 14:
                new b61(((h01[]) obj2)[0].H, (z6c) obj).Q(R.raw.copy, 36, uo6.M0(2131744400, null)).k(false);
                break;
            case 15:
                vib vibVar2 = (vib) obj2;
                vibVar2.M1 = true;
                vibVar2.A0(new vfb((xfb) obj, b3));
                cn.h3(new fib(vibVar2, (byte) 1), 240L);
                break;
            case 16:
                zkb zkbVar = (zkb) obj;
                sp4 sp4Var = (sp4) ((w26) ((ap8) obj2).b).f;
                sp4Var.getClass();
                bt5 bt5Var = (bt5) sp4Var.b;
                tjf.q(bt5Var.k);
                x06 x06Var = zkbVar.e;
                HashSet hashSet = bt5Var.h;
                zv4 listIterator = x06Var.listIterator(0);
                while (listIterator.hasNext()) {
                    xkb xkbVar = (xkb) listIterator.next();
                    Object obj3 = xkbVar.a;
                    ykb ykbVar = xkbVar.c;
                    String str2 = xkbVar.b;
                    if (hashSet.contains(obj3) && !hashSet.contains(str2)) {
                        v06 v06Var = new v06(i2);
                        v06 v06Var2 = new v06(i2);
                        x06 x06Var2 = bt5Var.d;
                        b16 b16Var = ykbVar.c;
                        int size = x06Var2.size();
                        int i5 = b4;
                        while (i5 < size) {
                            Object obj4 = x06Var2.get(i5);
                            i5++;
                            byte b5 = b4;
                            xt5 xt5Var = (xt5) obj4;
                            Uri uri = (Uri) xt5Var.b.get(obj3);
                            String str3 = xt5Var.a.b;
                            uri.getClass();
                            if (b16Var.containsKey(str3)) {
                                build = (Uri) b16Var.get(str3);
                                build.getClass();
                            } else {
                                build = bt5.b(uri, ykbVar).build();
                            }
                            if (build != null) {
                                v06Var.c(build);
                                v06Var2.c(uri);
                            }
                            b4 = b5;
                        }
                        byte b6 = b4;
                        bt5.d(xkbVar, bt5Var.e, v06Var, v06Var2);
                        bt5.d(xkbVar, bt5Var.f, v06Var, v06Var2);
                        bt5.d(xkbVar, bt5Var.g, v06Var, v06Var2);
                        hashSet.add(str2);
                        bw6 bw6Var = bt5Var.b;
                        zp9 g = v06Var.g();
                        zp9 g2 = v06Var2.g();
                        HashMap hashMap = ((fh3) bw6Var.a).d;
                        tjf.q(g.d == g2.d ? 1 : b6);
                        for (int i6 = b6; i6 < g.d; i6++) {
                            eh3 eh3Var = (eh3) hashMap.get(g2.get(i6));
                            eh3Var.getClass();
                            Uri uri2 = (Uri) g.get(i6);
                            eh3Var.a.b.put(str2, uri2);
                            HashMap hashMap2 = eh3Var.b;
                            dh3 dh3Var = (dh3) hashMap2.get(uri2);
                            if (dh3Var == null) {
                                hashMap2.put(uri2, new dh3(eh3Var.d, uri2, str2));
                            } else {
                                dh3Var.b.add(str2);
                            }
                            hashMap.put(uri2, eh3Var);
                        }
                        b4 = b6;
                        i2 = 4;
                    }
                }
                bt5Var.m = zkbVar.d;
                bt5Var.e(-9223372036854775807L);
                break;
            case 17:
                cmb cmbVar = (cmb) obj2;
                cmbVar.K = false;
                zlb[] zlbVarArr = (zlb[]) ((ArrayList) obj).toArray(new zlb[0]);
                cmbVar.L = zlbVarArr;
                if (zlbVarArr.length > 0) {
                    cmbVar.f0.setScaleX(0.3f);
                    cmbVar.f0.setScaleY(0.3f);
                    cmbVar.f0.setAlpha(0.0f);
                    cmbVar.f0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(k93.f).start();
                    break;
                }
                break;
            case 18:
                hmb hmbVar = (hmb) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (hmbVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = hmbVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document.id) {
                        tL_messages_stickerSet.documents.add(document);
                        hmbVar.d(hmbVar.r, hmbVar.f, hmbVar.s);
                        break;
                    }
                }
                break;
            case 19:
                ((StickersActivity) obj2).z0((hmb) obj);
                break;
            case 20:
                v28 f2 = v28.f(yuc.w0);
                Boolean bool2 = Boolean.FALSE;
                f2.m(v28.y3, bool2, (TLObject) obj2, (TLRPC.Document) obj, null, bool2);
                break;
            case 21:
                wy1 wy1Var = (wy1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (wy1Var != null) {
                    wy1Var.a(Boolean.valueOf(tL_error == null));
                    break;
                }
                break;
            case 22:
                iob iobVar = (iob) obj2;
                TLObject tLObject3 = (TLObject) obj;
                kob kobVar = iobVar.q;
                int i7 = iobVar.c;
                ArrayList arrayList4 = iobVar.i;
                iobVar.I = 0;
                if (tLObject3 instanceof TL_stories.TL_foundStories) {
                    TL_stories.TL_foundStories tL_foundStories = (TL_stories.TL_foundStories) tLObject3;
                    cq7.w1(i7).p4(tL_foundStories.users, false);
                    cq7.w1(i7).i4(tL_foundStories.chats, false);
                    ArrayList<TL_stories.TL_foundStory> arrayList5 = tL_foundStories.stories;
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        TL_stories.TL_foundStory tL_foundStory = arrayList5.get(i8);
                        i8++;
                        TL_stories.TL_foundStory tL_foundStory2 = tL_foundStory;
                        tL_foundStory2.storyItem.dialogId = im3.n(tL_foundStory2.peer);
                        tL_foundStory2.storyItem.messageId = arrayList4.size();
                        qh7 qh7Var2 = new qh7(i7, tL_foundStory2.storyItem);
                        qh7Var2.s0(false);
                        ArrayList arrayList6 = new ArrayList();
                        arrayList6.add(Integer.valueOf(arrayList4.size()));
                        iobVar.F.add(arrayList6);
                        arrayList4.add(qh7Var2);
                    }
                    iobVar.J = Math.max(arrayList4.size(), tL_foundStories.count);
                    if (tL_foundStories.stories.isEmpty()) {
                        iobVar.J = arrayList4.size();
                    }
                    if (arrayList4.size() < tL_foundStories.count && !tL_foundStories.stories.isEmpty()) {
                        str = tL_foundStories.next_offset;
                    }
                    iobVar.H = str;
                    iobVar.G = false;
                    cn.r(kobVar);
                    cn.g3(kobVar);
                    break;
                }
                break;
            case 23:
                job jobVar = (job) obj2;
                ArrayList arrayList7 = jobVar.h;
                arrayList7.clear();
                arrayList7.addAll((List) obj);
                jobVar.d = true;
                jobVar.e = false;
                jobVar.d();
                v28.f(jobVar.a).k(v28.p3, Long.valueOf(jobVar.b), jobVar);
                break;
            case 24:
                job jobVar2 = (job) obj2;
                TLObject tLObject4 = (TLObject) obj;
                ArrayList arrayList8 = jobVar2.g;
                ArrayList arrayList9 = jobVar2.h;
                if (tLObject4 instanceof TL_stories.TL_albums) {
                    TL_stories.TL_albums tL_albums = (TL_stories.TL_albums) tLObject4;
                    ArrayList arrayList10 = new ArrayList(tL_albums.albums.size());
                    ArrayList<TL_stories.TL_storyAlbum> arrayList11 = tL_albums.albums;
                    int size3 = arrayList11.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList11.get(i9);
                        i9++;
                        arrayList10.add(oob.a(tL_storyAlbum));
                    }
                    arrayList9.clear();
                    arrayList9.addAll(arrayList10);
                    arrayList8.clear();
                    arrayList8.addAll(arrayList10);
                    jobVar2.f = true;
                    jobVar2.e = false;
                    jobVar2.g(true);
                    break;
                } else if (tLObject4 instanceof TL_stories.TL_albumsNotModified) {
                    arrayList9.clear();
                    arrayList9.addAll(arrayList8);
                    jobVar2.f = true;
                    jobVar2.e = false;
                    v28.f(jobVar2.a).k(v28.p3, Long.valueOf(jobVar2.b), jobVar2);
                    break;
                }
                break;
            case 25:
                ((cxc) obj).a((nob) obj2);
                break;
            case 26:
                cq7.w1(((tob) obj2).Q.a).S1().b0((TL_stories.TL_updateStory) obj);
                break;
            case 27:
                tob tobVar = (tob) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                crb crbVar = tobVar.c;
                crbVar.w = true;
                uob uobVar = tobVar.Q;
                if (uobVar.m(tL_error2)) {
                    crbVar.x = null;
                } else {
                    crbVar.x = tL_error2;
                }
                tobVar.d = true;
                tobVar.M = true;
                tobVar.L = true;
                uobVar.w.d(crbVar);
                break;
            case 28:
                tob tobVar2 = (tob) obj2;
                tobVar2.c.c((File) obj);
                cn.g3(new rob(tobVar2, b4));
                break;
            default:
                gpb gpbVar = (gpb) obj2;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj;
                qs7 qs7Var = gpbVar.b;
                SQLiteDatabase sQLiteDatabase = qs7Var.b;
                try {
                    long n = im3.n(tL_updateStory.peer);
                    TL_stories.StoryItem storyItem = tL_updateStory.story;
                    int i10 = storyItem.id;
                    if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + n + " AND story_id = " + i10, new Object[0]);
                        if (queryFinalized.next()) {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                            NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(1);
                            if (byteBufferValue != null) {
                                wqb.a(TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true), byteBufferValue2);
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
                            gpbVar.l(n, storyItem);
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
                    qs7Var.p(th, true);
                }
        }
    }

    public /* synthetic */ xab(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
