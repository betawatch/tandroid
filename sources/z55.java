// default package

import android.app.Activity;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ z55(xn9 xn9Var, Uri uri, boolean z, String str, int i, jl0 jl0Var) {
        this.a = (byte) 3;
        this.d = xn9Var;
        this.e = uri;
        this.c = z;
        this.f = str;
        this.b = i;
        this.h = jl0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:494:0x07ef, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x025c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:229:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x035b A[Catch: Exception -> 0x035e, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x035e, blocks: (B:238:0x02e3, B:265:0x035b), top: B:231:0x02d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0356 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x043f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:284:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x043a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x05d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:397:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:399:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x019e  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v100 */
    /* JADX WARN: Type inference failed for: r3v72, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v73 */
    /* JADX WARN: Type inference failed for: r3v74 */
    /* JADX WARN: Type inference failed for: r3v75, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v77, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v98, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v2, types: [wq7] */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r7v13 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int i;
        int i2;
        int i3;
        byte b;
        ?? r7;
        sq7 sq7Var;
        lq7 lq7Var;
        sq7 sq7Var2;
        sq7 sq7Var3;
        int i4;
        int i5;
        boolean z2;
        int i6;
        TLRPC.Photo photo;
        String str;
        ?? r4;
        FileOutputStream fileOutputStream;
        String extensionFromMimeType;
        final String str2;
        boolean z3;
        int i7;
        int i8;
        int ceil;
        final int i9;
        int i10;
        final int i11;
        final int i12;
        final int i13;
        Pair O0;
        final int intValue;
        boolean z4;
        int i14;
        TLRPC.InputMedia inputMedia;
        TLRPC.InputMedia inputMedia2;
        int i15;
        TLRPC.TL_inputSingleMedia tL_inputSingleMedia;
        TLRPC.InputMedia inputMedia3;
        int i16;
        int i17;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ld2 ld2Var;
        String w2;
        byte b2 = this.a;
        int i18 = 4;
        int i19 = this.b;
        boolean z5 = this.c;
        WalletEngine2.ImportedWalletProof importedWalletProof = null;
        r13 = null;
        MediaMetadataRetriever mediaMetadataRetriever = null;
        InputStream inputStream = null;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        ?? r3 = true;
        switch (b2) {
            case 0:
                c cVar = (c) obj4;
                l65 l65Var = (l65) obj3;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj2;
                iic iicVar = (iic) obj;
                try {
                    try {
                        String str3 = proofchallenge.domain;
                        WalletEngine2.ImportedWalletProof createImportProof = z5 ? WalletEngine2.createImportProof(l65Var, str3, proofchallenge.payload, i19) : WalletEngine2.createOwnershipProof(l65Var, str3, proofchallenge.payload, i19);
                        l65Var.close();
                        importedWalletProof = createImportProof;
                        e = null;
                    } catch (Exception e) {
                        e = e;
                        c.n("createImportProof", e);
                        l65Var.close();
                    }
                    ol.d3(new oh4(cVar, importedWalletProof, e, iicVar));
                    return;
                } catch (Throwable th) {
                    l65Var.close();
                    throw th;
                }
            case 1:
                ?? r42 = (wq7) obj4;
                tq7 tq7Var = (tq7) obj3;
                String str4 = (String) obj2;
                TLObject tLObject = (TLObject) obj;
                HashSet hashSet = r42.d;
                if (r42.h) {
                    return;
                }
                tq7Var.s = false;
                ArrayList arrayList = tq7Var.a;
                if (tq7Var.w) {
                    tq7Var.w = false;
                    r42.S0(i19, true);
                    return;
                }
                if (i19 == 2 && !str4.equals(r42.R)) {
                    if (TextUtils.isEmpty(r42.R) || r42.S != null) {
                        wq7.r1(tq7Var);
                        return;
                    } else {
                        r42.S0(i19, true);
                        return;
                    }
                }
                boolean z6 = z5 || !tq7Var.t;
                tq7Var.t = true;
                tq7Var.x = false;
                if (z5 && ((tLObject instanceof TL_feed.ForYouFeed) || (tLObject instanceof TL_feed.TL_feedMessages))) {
                    arrayList.clear();
                    tq7Var.b.clear();
                    tq7Var.c.clear();
                    tq7Var.d.clear();
                    tq7Var.e.clear();
                    tq7Var.p = null;
                    tq7Var.r = Utilities.b.nextInt(3);
                    tq7Var.F = null;
                    tq7Var.u = false;
                    tq7Var.I.clear();
                    yq7 f0 = r42.f0(i19);
                    if (f0 != null) {
                        f0.d.clear();
                    }
                }
                if (tLObject instanceof TL_feed.ForYouFeed) {
                    TL_feed.ForYouFeed forYouFeed = (TL_feed.ForYouFeed) tLObject;
                    Long valueOf = (forYouFeed.flags & 1) != 0 ? Long.valueOf(forYouFeed.recommendation_id) : null;
                    r42.k0(forYouFeed.users, forYouFeed.chats);
                    int size = forYouFeed.items.size();
                    ArrayList<TL_feed.FeedItem> arrayList2 = forYouFeed.items;
                    int size2 = arrayList2.size();
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = 0;
                    while (i22 < size2) {
                        TL_feed.FeedItem feedItem = arrayList2.get(i22);
                        i22++;
                        TL_feed.FeedItem feedItem2 = feedItem;
                        boolean z7 = z6;
                        if (feedItem2 instanceof TL_feed.TL_feedItemMessage) {
                            TL_feed.TL_feedItemMessage tL_feedItemMessage = (TL_feed.TL_feedItemMessage) feedItem2;
                            i4 = size;
                            i20++;
                            wq7.i0(tq7Var, Collections.singletonList(tL_feedItemMessage.message), new wc4(valueOf, i20, "preview"));
                            if (r42.g0(tq7Var, tL_feedItemMessage.message, -1)) {
                                i21++;
                            }
                        } else {
                            i4 = size;
                            if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                                ArrayList<TLRPC.Message> arrayList3 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                                if (arrayList3 != null) {
                                    i20++;
                                    wq7.i0(tq7Var, arrayList3, new wc4(valueOf, i20, "preview"));
                                }
                                TLRPC.Message Y0 = wq7.Y0(arrayList3);
                                if (r42.g0(tq7Var, Y0, -1)) {
                                    i21++;
                                }
                                if (arrayList3 != null) {
                                    int size3 = arrayList3.size();
                                    int i23 = 0;
                                    while (i23 < size3) {
                                        TLRPC.Message message = arrayList3.get(i23);
                                        i23++;
                                        ArrayList<TLRPC.Message> arrayList4 = arrayList3;
                                        TLRPC.Message message2 = message;
                                        TLRPC.Message message3 = Y0;
                                        if (message2 != Y0) {
                                            r42.g0(tq7Var, message2, -1);
                                        }
                                        Y0 = message3;
                                        arrayList3 = arrayList4;
                                    }
                                }
                            } else if ((feedItem2 instanceof TL_feed.TL_feedItemInterestCategories) && i19 == 0 && !r42.s && !wq7.C0(tq7Var)) {
                                arrayList.add(feedItem2);
                            }
                        }
                        z6 = z7;
                        size = i4;
                    }
                    z = z6;
                    i2 = i21;
                    i = size;
                } else {
                    z = z6;
                    if (tLObject instanceof TL_feed.TL_feedMessages) {
                        TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject;
                        r42.k0(tL_feedMessages.users, tL_feedMessages.chats);
                        TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
                        if (feedPosition != null && wq7.I0(feedPosition, tq7Var.G)) {
                            tq7Var.G = tL_feedMessages.read_max_position;
                        }
                        i = tL_feedMessages.messages.size();
                        ArrayList<TLRPC.Message> arrayList5 = tL_feedMessages.messages;
                        int size4 = arrayList5.size();
                        i2 = 0;
                        int i24 = 0;
                        while (i24 < size4) {
                            TLRPC.Message message4 = arrayList5.get(i24);
                            i24++;
                            if (r42.g0(tq7Var, message4, -1)) {
                                i2++;
                            }
                        }
                        TL_feed.FeedPosition feedPosition2 = tL_feedMessages.min_position;
                        if (feedPosition2 != null) {
                            tq7Var.F = feedPosition2;
                        } else if (!tL_feedMessages.messages.isEmpty()) {
                            TLRPC.Message message5 = (TLRPC.Message) z00.g(1, tL_feedMessages.messages);
                            TL_feed.FeedPosition feedPosition3 = new TL_feed.FeedPosition();
                            tq7Var.F = feedPosition3;
                            feedPosition3.date = message5.date;
                            feedPosition3.peer = message5.peer_id;
                            feedPosition3.id = message5.id;
                        }
                    } else {
                        if (!(tLObject instanceof TL_feed.TL_feedMessagesNotModified)) {
                            tq7Var.v = true;
                        }
                        i = 0;
                        i2 = 0;
                    }
                }
                if (!tq7Var.v) {
                    if (i19 != 2) {
                        if (i19 != 0) {
                            break;
                        }
                        tq7Var.u = r1;
                        if (i19 != 0 || i19 == 1) {
                            r42.h1(i19);
                        }
                    }
                    boolean z8 = true;
                    tq7Var.u = z8;
                    if (i19 != 0) {
                    }
                    r42.h1(i19);
                }
                boolean z9 = z & ((tq7Var.v || tq7Var.g == null) ? false : true);
                if (z9) {
                    i3 = 0;
                    tq7Var.g.g3.O(false);
                } else {
                    i3 = 0;
                    wq7.r1(tq7Var);
                }
                if (z5 && !tq7Var.v && (sq7Var3 = tq7Var.g) != null) {
                    sq7Var3.z0(i3);
                }
                if (z9 && (sq7Var2 = tq7Var.g) != null) {
                    sq7Var2.getViewTreeObserver().addOnPreDrawListener(new gb(sq7Var2, (byte) 7));
                    sq7Var2.invalidate();
                }
                if (!z5 || (lq7Var = tq7Var.i) == null) {
                    b = 0;
                } else {
                    b = 0;
                    lq7Var.setRefreshing(false);
                }
                if (i19 == 1 && (sq7Var = tq7Var.g) != null) {
                    sq7Var.post(new dq7(r42, tq7Var, b));
                }
                if (i19 == 0) {
                    if (z5 && !r42.f && !wq7.C0(tq7Var)) {
                        hashSet.clear();
                        hashSet.addAll(r42.e);
                    }
                    r7 = 1;
                    r42.s1(true);
                } else {
                    r7 = 1;
                }
                if (i19 == 0 || i19 == r7) {
                    r42.u1(i19, r7);
                }
                if (z5) {
                    r42.l0(i19);
                }
                sq7 sq7Var4 = tq7Var.g;
                if (sq7Var4 != null) {
                    sq7Var4.post(new aq7(r42, i19, r7));
                    return;
                }
                return;
            case 2:
                je8 je8Var = (je8) obj4;
                String str5 = (String) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                HashMap hashMap = je8Var.h;
                ArrayList arrayList6 = je8Var.f;
                ArrayList arrayList7 = je8Var.n;
                int size5 = arrayList7.size();
                int i25 = 0;
                while (true) {
                    if (i25 < size5) {
                        if (((String) arrayList7.get(i25)).equalsIgnoreCase(str5)) {
                            arrayList7.remove(i25);
                        } else {
                            i25++;
                        }
                    }
                }
                arrayList7.add(0, str5);
                while (arrayList7.size() > 20) {
                    ig4.v(1, arrayList7);
                }
                je8Var.h0();
                if (i19 != je8Var.E) {
                    return;
                }
                int size6 = arrayList6.size();
                if (tLObject2 != null) {
                    TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject2;
                    je8Var.x = messages_botresults.next_offset;
                    int i26 = 0;
                    i5 = 0;
                    for (int size7 = messages_botresults.results.size(); i26 < size7; size7 = i6) {
                        TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i26);
                        if (z5 ? "gif".equals(botInlineResult.type) : "photo".equals(botInlineResult.type)) {
                            if (!hashMap.containsKey(botInlineResult.id)) {
                                os6 os6Var = new os6();
                                if (!z5) {
                                    i6 = size7;
                                    TLRPC.Photo photo2 = botInlineResult.photo;
                                    if (photo2 != null) {
                                        TLRPC.PhotoSize x = pe4.x(photo2.sizes, ol.Z0(false), false, null, false);
                                        TLRPC.PhotoSize x2 = pe4.x(botInlineResult.photo.sizes, ds7.q5, false, null, false);
                                        if (x != null) {
                                            os6Var.E = x.w;
                                            os6Var.F = x.h;
                                            os6Var.L = x;
                                            os6Var.K = botInlineResult.photo;
                                            os6Var.G = x.size;
                                            os6Var.M = x2;
                                            os6Var.B = botInlineResult.id;
                                            os6Var.H = z5;
                                            os6Var.N = botInlineResult;
                                            HashMap hashMap2 = new HashMap();
                                            os6Var.O = hashMap2;
                                            hashMap2.put("id", botInlineResult.id);
                                            os6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                            os6Var.O.put("bot_name", lhc.p(user));
                                            arrayList6.add(os6Var);
                                            hashMap.put(os6Var.B, os6Var);
                                            i5++;
                                        }
                                    }
                                    if (botInlineResult.content == null) {
                                    }
                                } else if (botInlineResult.document != null) {
                                    for (int i27 = 0; i27 < botInlineResult.document.attributes.size(); i27++) {
                                        TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i27);
                                        if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                                            os6Var.E = documentAttribute.w;
                                            os6Var.F = documentAttribute.h;
                                            os6Var.J = botInlineResult.document;
                                            os6Var.G = 0;
                                            photo = botInlineResult.photo;
                                            if (photo == null) {
                                                i6 = size7;
                                                TLRPC.PhotoSize x3 = pe4.x(photo.sizes, je8Var.S, true, null, false);
                                                if (x3 != null) {
                                                    botInlineResult.document.thumbs.add(x3);
                                                    botInlineResult.document.flags |= 1;
                                                }
                                            } else {
                                                i6 = size7;
                                            }
                                            os6Var.B = botInlineResult.id;
                                            os6Var.H = z5;
                                            os6Var.N = botInlineResult;
                                            HashMap hashMap22 = new HashMap();
                                            os6Var.O = hashMap22;
                                            hashMap22.put("id", botInlineResult.id);
                                            os6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                            os6Var.O.put("bot_name", lhc.p(user));
                                            arrayList6.add(os6Var);
                                            hashMap.put(os6Var.B, os6Var);
                                            i5++;
                                        }
                                    }
                                    os6Var.J = botInlineResult.document;
                                    os6Var.G = 0;
                                    photo = botInlineResult.photo;
                                    if (photo == null) {
                                    }
                                    os6Var.B = botInlineResult.id;
                                    os6Var.H = z5;
                                    os6Var.N = botInlineResult;
                                    HashMap hashMap222 = new HashMap();
                                    os6Var.O = hashMap222;
                                    hashMap222.put("id", botInlineResult.id);
                                    os6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                    os6Var.O.put("bot_name", lhc.p(user));
                                    arrayList6.add(os6Var);
                                    hashMap.put(os6Var.B, os6Var);
                                    i5++;
                                } else {
                                    i6 = size7;
                                    if (botInlineResult.content == null) {
                                        int i28 = 0;
                                        while (true) {
                                            if (i28 < botInlineResult.content.attributes.size()) {
                                                TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i28);
                                                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) {
                                                    os6Var.E = documentAttribute2.w;
                                                    os6Var.F = documentAttribute2.h;
                                                } else {
                                                    i28++;
                                                }
                                            }
                                        }
                                        TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                        if (webDocument != null) {
                                            os6Var.D = webDocument.url;
                                        } else {
                                            os6Var.D = null;
                                        }
                                        TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                        os6Var.C = webDocument2.url;
                                        os6Var.G = z5 ? 0 : webDocument2.size;
                                        os6Var.B = botInlineResult.id;
                                        os6Var.H = z5;
                                        os6Var.N = botInlineResult;
                                        HashMap hashMap2222 = new HashMap();
                                        os6Var.O = hashMap2222;
                                        hashMap2222.put("id", botInlineResult.id);
                                        os6Var.O.put("query_id", String.valueOf(messages_botresults.query_id));
                                        os6Var.O.put("bot_name", lhc.p(user));
                                        arrayList6.add(os6Var);
                                        hashMap.put(os6Var.B, os6Var);
                                        i5++;
                                    }
                                }
                                i26++;
                            }
                        }
                        i6 = size7;
                        i26++;
                    }
                    je8Var.s = size6 == arrayList6.size() || je8Var.x == null;
                } else {
                    i5 = 0;
                }
                je8Var.r = false;
                if (i5 != 0) {
                    je8Var.M.p(size6, i5);
                } else if (je8Var.s) {
                    z2 = true;
                    je8Var.M.s(arrayList6.size() - 1);
                    if (arrayList6.size() > 0) {
                        je8Var.O.e(false, z2);
                        return;
                    }
                    return;
                }
                z2 = true;
                if (arrayList6.size() > 0) {
                }
                break;
            case 3:
                final xn9 xn9Var = (xn9) obj4;
                Uri uri = (Uri) obj3;
                String str6 = (String) obj2;
                final jl0 jl0Var = (jl0) obj;
                try {
                    str = ol.T0(uri);
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    str = null;
                }
                final boolean z10 = this.c;
                final int i29 = this.b;
                if (str == null || !cq1.t(str)) {
                    ?? context = xn9Var.getContext();
                    try {
                        try {
                            if (context != 0) {
                                try {
                                    context = context.getContentResolver().openInputStream(uri);
                                } catch (Exception e3) {
                                    e = e3;
                                    context = 0;
                                    fileOutputStream = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    r4 = 0;
                                    if (inputStream != null) {
                                    }
                                    if (r4 != 0) {
                                    }
                                }
                                if (context != 0) {
                                    if (str6 != null) {
                                        try {
                                            extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str6);
                                        } catch (Exception e4) {
                                            e = e4;
                                            fileOutputStream = null;
                                            ue4.g(e, true);
                                            if (context != 0) {
                                            }
                                            if (fileOutputStream != null) {
                                            }
                                            str = null;
                                            str2 = str;
                                            if (str2 == null) {
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            obj4 = null;
                                            inputStream = context;
                                            r4 = obj4;
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Exception unused) {
                                                }
                                            }
                                            if (r4 != 0) {
                                                throw th;
                                            }
                                            try {
                                                r4.close();
                                                throw th;
                                            } catch (Exception unused2) {
                                                throw th;
                                            }
                                        }
                                    } else {
                                        extensionFromMimeType = null;
                                    }
                                    if (TextUtils.isEmpty(extensionFromMimeType)) {
                                        extensionFromMimeType = z10 ? "mp4" : "jpg";
                                    }
                                    File file = new File(pe4.A(4), "rich_external_" + (-i29) + "_" + lka.p() + "." + extensionFromMimeType);
                                    fileOutputStream = new FileOutputStream(file);
                                    try {
                                        ol.D(context, fileOutputStream);
                                        str = file.getAbsolutePath();
                                        try {
                                            context.close();
                                        } catch (Exception unused3) {
                                        }
                                        try {
                                            fileOutputStream.close();
                                        } catch (Exception unused4) {
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                        ue4.g(e, true);
                                        if (context != 0) {
                                            try {
                                                context.close();
                                            } catch (Exception unused5) {
                                            }
                                        }
                                        if (fileOutputStream != null) {
                                            fileOutputStream.close();
                                        }
                                        str = null;
                                        str2 = str;
                                        if (str2 == null) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                } else if (context != 0) {
                                    context.close();
                                }
                            }
                        } catch (Exception unused6) {
                        }
                        str = null;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                str2 = str;
                if (str2 == null || !cq1.t(str2)) {
                    return;
                }
                if (z10) {
                    try {
                        try {
                            MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
                            try {
                                try {
                                    mediaMetadataRetriever2.setDataSource(str2);
                                    String extractMetadata = mediaMetadataRetriever2.extractMetadata(18);
                                    String extractMetadata2 = mediaMetadataRetriever2.extractMetadata(19);
                                    String extractMetadata3 = mediaMetadataRetriever2.extractMetadata(9);
                                    i8 = extractMetadata != null ? Integer.parseInt(extractMetadata) : 0;
                                    if (extractMetadata2 != null) {
                                        try {
                                            i7 = Integer.parseInt(extractMetadata2);
                                        } catch (Exception e6) {
                                            e = e6;
                                            mediaMetadataRetriever = mediaMetadataRetriever2;
                                            z3 = true;
                                            i7 = 0;
                                            ue4.g(e, z3);
                                            if (mediaMetadataRetriever != null) {
                                            }
                                            i9 = 0;
                                            if (!z10) {
                                            }
                                            intValue = 0;
                                            ol.d3(new Runnable() { // from class: xm9
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z11 = z10;
                                                    ks6 ks6Var = new ks6(i29, str2, z11 ? i9 : 0, z11, i13, i12);
                                                    ks6Var.J = i11;
                                                    ks6Var.K = intValue;
                                                    xn9 xn9Var2 = xn9.this;
                                                    jl0 jl0Var2 = jl0Var;
                                                    if (jl0Var2 == null || !xn9.G3(jl0Var2.b)) {
                                                        xn9Var2.h2(ks6Var);
                                                    } else {
                                                        xn9Var2.W1(jl0Var2, ks6Var);
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                    } else {
                                        i7 = 0;
                                    }
                                    if (extractMetadata3 != null) {
                                        try {
                                            ceil = (int) Math.ceil(Long.parseLong(extractMetadata3) / 1000.0d);
                                        } catch (Exception e7) {
                                            e = e7;
                                            mediaMetadataRetriever = mediaMetadataRetriever2;
                                            z3 = true;
                                            ue4.g(e, z3);
                                            if (mediaMetadataRetriever != null) {
                                                try {
                                                    mediaMetadataRetriever.release();
                                                } catch (Exception unused7) {
                                                }
                                            }
                                            i9 = 0;
                                            if (!z10) {
                                            }
                                            intValue = 0;
                                            ol.d3(new Runnable() { // from class: xm9
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z11 = z10;
                                                    ks6 ks6Var = new ks6(i29, str2, z11 ? i9 : 0, z11, i13, i12);
                                                    ks6Var.J = i11;
                                                    ks6Var.K = intValue;
                                                    xn9 xn9Var2 = xn9.this;
                                                    jl0 jl0Var2 = jl0Var;
                                                    if (jl0Var2 == null || !xn9.G3(jl0Var2.b)) {
                                                        xn9Var2.h2(ks6Var);
                                                    } else {
                                                        xn9Var2.W1(jl0Var2, ks6Var);
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                    } else {
                                        ceil = 0;
                                    }
                                    try {
                                        mediaMetadataRetriever2.release();
                                    } catch (Exception unused8) {
                                    }
                                    i9 = ceil;
                                } catch (Throwable th5) {
                                    th = th5;
                                    mediaMetadataRetriever = mediaMetadataRetriever2;
                                    if (mediaMetadataRetriever != null) {
                                        try {
                                            mediaMetadataRetriever.release();
                                        } catch (Exception unused9) {
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Exception e8) {
                                e = e8;
                                mediaMetadataRetriever = mediaMetadataRetriever2;
                                z3 = true;
                                i7 = 0;
                                i8 = 0;
                                ue4.g(e, z3);
                                if (mediaMetadataRetriever != null) {
                                }
                                i9 = 0;
                                if (!z10) {
                                }
                                intValue = 0;
                                ol.d3(new Runnable() { // from class: xm9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z11 = z10;
                                        ks6 ks6Var = new ks6(i29, str2, z11 ? i9 : 0, z11, i13, i12);
                                        ks6Var.J = i11;
                                        ks6Var.K = intValue;
                                        xn9 xn9Var2 = xn9.this;
                                        jl0 jl0Var2 = jl0Var;
                                        if (jl0Var2 == null || !xn9.G3(jl0Var2.b)) {
                                            xn9Var2.h2(ks6Var);
                                        } else {
                                            xn9Var2.W1(jl0Var2, ks6Var);
                                        }
                                    }
                                });
                                return;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                        }
                    } catch (Exception e9) {
                        e = e9;
                    }
                    if (!z10) {
                        try {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(str2, options);
                            i8 = options.outWidth;
                            i7 = options.outHeight;
                        } catch (Exception e10) {
                            ue4.g(e10, true);
                        }
                        try {
                            O0 = ol.O0(str2);
                            i10 = ((Integer) O0.first).intValue();
                        } catch (Exception e11) {
                            e = e11;
                            i10 = 0;
                        }
                        try {
                            intValue = ((Integer) O0.second).intValue();
                            i11 = i10;
                            i12 = i7;
                            i13 = i8;
                        } catch (Exception e12) {
                            e = e12;
                            ue4.g(e, true);
                            i11 = i10;
                            i12 = i7;
                            i13 = i8;
                            intValue = 0;
                            ol.d3(new Runnable() { // from class: xm9
                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean z11 = z10;
                                    ks6 ks6Var = new ks6(i29, str2, z11 ? i9 : 0, z11, i13, i12);
                                    ks6Var.J = i11;
                                    ks6Var.K = intValue;
                                    xn9 xn9Var2 = xn9.this;
                                    jl0 jl0Var2 = jl0Var;
                                    if (jl0Var2 == null || !xn9.G3(jl0Var2.b)) {
                                        xn9Var2.h2(ks6Var);
                                    } else {
                                        xn9Var2.W1(jl0Var2, ks6Var);
                                    }
                                }
                            });
                            return;
                        }
                        ol.d3(new Runnable() { // from class: xm9
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z11 = z10;
                                ks6 ks6Var = new ks6(i29, str2, z11 ? i9 : 0, z11, i13, i12);
                                ks6Var.J = i11;
                                ks6Var.K = intValue;
                                xn9 xn9Var2 = xn9.this;
                                jl0 jl0Var2 = jl0Var;
                                if (jl0Var2 == null || !xn9.G3(jl0Var2.b)) {
                                    xn9Var2.h2(ks6Var);
                                } else {
                                    xn9Var2.W1(jl0Var2, ks6Var);
                                }
                            }
                        });
                        return;
                    }
                    i12 = i7;
                    i13 = i8;
                    i11 = 0;
                    intValue = 0;
                    ol.d3(new Runnable() { // from class: xm9
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z11 = z10;
                            ks6 ks6Var = new ks6(i29, str2, z11 ? i9 : 0, z11, i13, i12);
                            ks6Var.J = i11;
                            ks6Var.K = intValue;
                            xn9 xn9Var2 = xn9.this;
                            jl0 jl0Var2 = jl0Var;
                            if (jl0Var2 == null || !xn9.G3(jl0Var2.b)) {
                                xn9Var2.h2(ks6Var);
                            } else {
                                xn9Var2.W1(jl0Var2, ks6Var);
                            }
                        }
                    });
                    return;
                }
                i7 = 0;
                i8 = 0;
                i9 = 0;
                if (!z10) {
                }
                intValue = 0;
                ol.d3(new Runnable() { // from class: xm9
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z11 = z10;
                        ks6 ks6Var = new ks6(i29, str2, z11 ? i9 : 0, z11, i13, i12);
                        ks6Var.J = i11;
                        ks6Var.K = intValue;
                        xn9 xn9Var2 = xn9.this;
                        jl0 jl0Var2 = jl0Var;
                        if (jl0Var2 == null || !xn9.G3(jl0Var2.b)) {
                            xn9Var2.h2(ks6Var);
                        } else {
                            xn9Var2.W1(jl0Var2, ks6Var);
                        }
                    }
                });
                return;
            case 4:
                cda cdaVar = (cda) obj4;
                TLObject tLObject3 = (TLObject) obj3;
                oca ocaVar = (oca) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                if (tLObject3 instanceof TLRPC.TL_messages_sendMultiMedia) {
                    TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia = (TLRPC.TL_messages_sendMultiMedia) tLObject3;
                    int size8 = tL_messages_sendMultiMedia.multi_media.size();
                    z4 = false;
                    while (i15 < size8) {
                        if (i19 >= 0) {
                            i15 = i19 != i15 ? i15 + 1 : 0;
                            cdaVar.h0(((s87) arrayList8.get(i15)).e1(), z5);
                            tL_inputSingleMedia = tL_messages_sendMultiMedia.multi_media.get(i15);
                            inputMedia3 = tL_inputSingleMedia.media;
                            if (!(inputMedia3 instanceof TLRPC.TL_inputMediaPhoto)) {
                                tL_inputSingleMedia.media = (TLRPC.InputMedia) ocaVar.A.get(i15);
                            } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                                tL_inputSingleMedia.media = (TLRPC.InputMedia) ocaVar.A.get(i15);
                            }
                            ocaVar.o = (okc) ocaVar.w.get(i15);
                            ocaVar.l = (String) ocaVar.v.get(i15);
                            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) ocaVar.u.get(i15);
                            ocaVar.g = photoSize;
                            ocaVar.p = true;
                            if (tL_inputSingleMedia.media.file != null || photoSize != null) {
                                z4 = true;
                            }
                            cdaVar.L(ocaVar, i15);
                        } else {
                            if (ocaVar.y.get(i15) == null) {
                            }
                            cdaVar.h0(((s87) arrayList8.get(i15)).e1(), z5);
                            tL_inputSingleMedia = tL_messages_sendMultiMedia.multi_media.get(i15);
                            inputMedia3 = tL_inputSingleMedia.media;
                            if (!(inputMedia3 instanceof TLRPC.TL_inputMediaPhoto)) {
                            }
                            ocaVar.o = (okc) ocaVar.w.get(i15);
                            ocaVar.l = (String) ocaVar.v.get(i15);
                            TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) ocaVar.u.get(i15);
                            ocaVar.g = photoSize2;
                            ocaVar.p = true;
                            if (tL_inputSingleMedia.media.file != null) {
                            }
                            z4 = true;
                            cdaVar.L(ocaVar, i15);
                        }
                    }
                } else if (tLObject3 instanceof TLRPC.TL_messages_sendMedia) {
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) ((TLRPC.TL_messages_sendMedia) tLObject3).media;
                    int size9 = tL_inputMediaPaidMedia.extended_media.size();
                    boolean z11 = false;
                    while (i14 < size9) {
                        if (i19 >= 0) {
                            i14 = i19 != i14 ? i14 + 1 : 0;
                            cdaVar.h0(((s87) arrayList8.get(i14)).e1(), z5);
                            inputMedia = tL_inputMediaPaidMedia.extended_media.get(i14);
                            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                                if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                                    ArrayList<TLRPC.InputMedia> arrayList9 = tL_inputMediaPaidMedia.extended_media;
                                    inputMedia2 = (TLRPC.InputMedia) ocaVar.A.get(i14);
                                    arrayList9.set(i14, inputMedia2);
                                }
                                ocaVar.o = (okc) ocaVar.w.get(i14);
                                ocaVar.l = (String) ocaVar.v.get(i14);
                                TLRPC.PhotoSize photoSize3 = (TLRPC.PhotoSize) ocaVar.u.get(i14);
                                ocaVar.g = photoSize3;
                                ocaVar.p = true;
                                if (inputMedia.file != null || photoSize3 != null) {
                                    z11 = true;
                                }
                                cdaVar.L(ocaVar, i14);
                            } else {
                                ArrayList<TLRPC.InputMedia> arrayList10 = tL_inputMediaPaidMedia.extended_media;
                                inputMedia2 = (TLRPC.InputMedia) ocaVar.A.get(i14);
                                arrayList10.set(i14, inputMedia2);
                            }
                            inputMedia = inputMedia2;
                            ocaVar.o = (okc) ocaVar.w.get(i14);
                            ocaVar.l = (String) ocaVar.v.get(i14);
                            TLRPC.PhotoSize photoSize32 = (TLRPC.PhotoSize) ocaVar.u.get(i14);
                            ocaVar.g = photoSize32;
                            ocaVar.p = true;
                            if (inputMedia.file != null) {
                            }
                            z11 = true;
                            cdaVar.L(ocaVar, i14);
                        } else {
                            if (ocaVar.y.get(i14) == null) {
                            }
                            cdaVar.h0(((s87) arrayList8.get(i14)).e1(), z5);
                            inputMedia = tL_inputMediaPaidMedia.extended_media.get(i14);
                            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                            }
                            inputMedia = inputMedia2;
                            ocaVar.o = (okc) ocaVar.w.get(i14);
                            ocaVar.l = (String) ocaVar.v.get(i14);
                            TLRPC.PhotoSize photoSize322 = (TLRPC.PhotoSize) ocaVar.u.get(i14);
                            ocaVar.g = photoSize322;
                            ocaVar.p = true;
                            if (inputMedia.file != null) {
                            }
                            z11 = true;
                            cdaVar.L(ocaVar, i14);
                        }
                    }
                    z4 = z11;
                } else {
                    z4 = false;
                }
                if (z4) {
                    return;
                }
                for (int i30 = 0; i30 < arrayList8.size(); i30++) {
                    TLRPC.Message message6 = ((s87) arrayList8.get(i30)).k;
                    cdaVar.getMessagesStorage().N0(z5 ? 1 : 0, message6);
                    message6.send_state = 2;
                    message6.errorAllowedPriceStars = 0L;
                    message6.errorNewPriceStars = 0L;
                    cdaVar.getNotificationCenter().k(23, Integer.valueOf(message6.id));
                    cdaVar.c0(message6.id);
                    cdaVar.h0(message6.id, z5);
                }
                return;
            case 5:
                dta dtaVar = (dta) obj4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj3;
                s87 s87Var = (s87) obj2;
                ld2 ld2Var2 = (ld2) obj;
                RLottieNative[] rLottieNativeArr = dtaVar.g1;
                RLottieNative[] rLottieNativeArr2 = dtaVar.j1;
                int[] iArr = dtaVar.e;
                if (dtaVar.X0) {
                    ol.d3(new bta(dtaVar, (byte) 0));
                    return;
                }
                int i31 = 0;
                boolean z12 = false;
                while (true) {
                    int length = rLottieNativeArr2.length + 2;
                    int i32 = this.b;
                    if (i31 >= length) {
                        ld2 ld2Var3 = ld2Var2;
                        if (z12) {
                            ol.d3(new bta(dtaVar, (byte) 1));
                            return;
                        } else {
                            ol.d3(new qt1(dtaVar, z5, i32, ld2Var3));
                            return;
                        }
                    }
                    if (i31 <= 2) {
                        if (rLottieNativeArr2[i31] == null) {
                            if (i31 == 0) {
                                int i33 = dtaVar.c1;
                                if (i33 == r3) {
                                    i17 = 5;
                                } else if (i33 == 2) {
                                    i17 = 6;
                                } else {
                                    if (i33 == 3) {
                                        i16 = i18;
                                        i17 = 7;
                                    } else if (i33 == i18) {
                                        i17 = i18;
                                        i16 = i17;
                                    } else {
                                        i17 = 3;
                                    }
                                    TLRPC.Document document = tL_messages_stickerSet2.documents.get(i17);
                                    pe4.H(xgc.t0);
                                    w2 = ol.w2(pe4.L(document, null, r3, r3), 0);
                                    if (TextUtils.isEmpty(w2)) {
                                        tL_messages_stickerSet = tL_messages_stickerSet2;
                                        ld2Var = ld2Var2;
                                        RLottieNative b3 = RLottieNative.b(w2, iArr, null, null);
                                        if (i31 <= 2) {
                                            rLottieNativeArr2[i31] = b3;
                                            dtaVar.k1[i31] = iArr[0];
                                        } else {
                                            rLottieNativeArr[i31 == 3 ? 0 : i16] = b3;
                                            dtaVar.h1[i31 == 3 ? 0 : i16] = iArr[0];
                                        }
                                    } else {
                                        tL_messages_stickerSet = tL_messages_stickerSet2;
                                        cta ctaVar = new cta(document, i32, s87Var, ld2Var2, tL_messages_stickerSet, (byte) 0);
                                        ld2Var = ld2Var2;
                                        ol.d3(ctaVar);
                                        z12 = true;
                                    }
                                }
                                i16 = i18;
                                TLRPC.Document document2 = tL_messages_stickerSet2.documents.get(i17);
                                pe4.H(xgc.t0);
                                w2 = ol.w2(pe4.L(document2, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            } else if (i31 == r3) {
                                int i34 = dtaVar.d1;
                                if (i34 == r3) {
                                    i17 = 11;
                                } else if (i34 == 2) {
                                    i17 = 12;
                                } else if (i34 == 3) {
                                    i17 = 13;
                                } else if (i34 == i18) {
                                    i17 = 10;
                                } else {
                                    i16 = i18;
                                    i17 = 9;
                                    TLRPC.Document document22 = tL_messages_stickerSet2.documents.get(i17);
                                    pe4.H(xgc.t0);
                                    w2 = ol.w2(pe4.L(document22, null, r3, r3), 0);
                                    if (TextUtils.isEmpty(w2)) {
                                    }
                                }
                                i16 = i18;
                                TLRPC.Document document222 = tL_messages_stickerSet2.documents.get(i17);
                                pe4.H(xgc.t0);
                                w2 = ol.w2(pe4.L(document222, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            } else {
                                int i35 = dtaVar.e1;
                                if (i35 == r3) {
                                    i17 = 17;
                                } else {
                                    if (i35 == 2) {
                                        i16 = i18;
                                        i17 = 18;
                                    } else if (i35 == 3) {
                                        i16 = i18;
                                        i17 = 19;
                                    } else {
                                        i17 = i35 == i18 ? 16 : 15;
                                    }
                                    TLRPC.Document document2222 = tL_messages_stickerSet2.documents.get(i17);
                                    pe4.H(xgc.t0);
                                    w2 = ol.w2(pe4.L(document2222, null, r3, r3), 0);
                                    if (TextUtils.isEmpty(w2)) {
                                    }
                                }
                                i16 = i18;
                                TLRPC.Document document22222 = tL_messages_stickerSet2.documents.get(i17);
                                pe4.H(xgc.t0);
                                w2 = ol.w2(pe4.L(document22222, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            }
                        }
                        tL_messages_stickerSet = tL_messages_stickerSet2;
                        i16 = i18;
                        ld2Var = ld2Var2;
                    } else {
                        if (rLottieNativeArr[i31] == null) {
                            if (i31 == 3) {
                                i17 = r3;
                                i16 = i18;
                                TLRPC.Document document222222 = tL_messages_stickerSet2.documents.get(i17);
                                pe4.H(xgc.t0);
                                w2 = ol.w2(pe4.L(document222222, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            } else {
                                i16 = i18;
                                i17 = 2;
                                TLRPC.Document document2222222 = tL_messages_stickerSet2.documents.get(i17);
                                pe4.H(xgc.t0);
                                w2 = ol.w2(pe4.L(document2222222, null, r3, r3), 0);
                                if (TextUtils.isEmpty(w2)) {
                                }
                            }
                        }
                        tL_messages_stickerSet = tL_messages_stickerSet2;
                        i16 = i18;
                        ld2Var = ld2Var2;
                    }
                    i31++;
                    ld2Var2 = ld2Var;
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                    i18 = i16;
                    r3 = true;
                }
            default:
                arc.a = 0L;
                arc.g((Activity) obj4, this.b, (TLRPC.InputGroupCall) obj3, this.c, (TLRPC.GroupCall) obj2, (HashSet) obj);
                return;
        }
    }

    public /* synthetic */ z55(Activity activity, int i, TLRPC.InputGroupCall inputGroupCall, boolean z, TLRPC.GroupCall groupCall, HashSet hashSet) {
        this.a = (byte) 6;
        this.d = activity;
        this.b = i;
        this.e = inputGroupCall;
        this.c = z;
        this.f = groupCall;
        this.h = hashSet;
    }

    public /* synthetic */ z55(Object obj, TLObject tLObject, int i, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.b = i;
        this.f = obj2;
        this.h = obj3;
        this.c = z;
    }

    public /* synthetic */ z55(e eVar, Object obj, int i, Object obj2, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.d = eVar;
        this.e = obj;
        this.b = i;
        this.f = obj2;
        this.c = z;
        this.h = tLObject;
    }

    public /* synthetic */ z55(c cVar, boolean z, l65 l65Var, TL_wallet.proofChallenge proofchallenge, int i, iic iicVar) {
        this.a = (byte) 0;
        this.d = cVar;
        this.c = z;
        this.e = l65Var;
        this.f = proofchallenge;
        this.b = i;
        this.h = iicVar;
    }
}
