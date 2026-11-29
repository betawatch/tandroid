// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class v7b implements Runnable {
    public final /* synthetic */ w7b a;

    public v7b(w7b w7bVar) {
        this.a = w7bVar;
    }

    public final void a() {
        w7b w7bVar = this.a;
        if (w7bVar.R) {
            return;
        }
        w7bVar.R = true;
        w7bVar.J.clear();
        w7bVar.K.clear();
        w7bVar.G.clear();
        w7bVar.F.clear();
        w7bVar.H.clear();
        w7bVar.I.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007d, code lost:
    
        if (r14.charAt(r7) <= 57343) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009a, code lost:
    
        if (r14.charAt(r7) != 9794) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v27, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v37, types: [java.lang.CharSequence] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int y1;
        HashMap hashMap;
        int y12;
        int i3;
        String str;
        w7b w7bVar = this.a;
        HashMap hashMap2 = w7bVar.H;
        HashMap hashMap3 = w7bVar.I;
        HashMap hashMap4 = w7bVar.J;
        ArrayList arrayList = w7bVar.G;
        r8c r8cVar = w7bVar.e;
        int i4 = w7bVar.c;
        if (TextUtils.isEmpty(w7bVar.S)) {
            return;
        }
        zk2 progressDrawable = r8cVar.b.h.getProgressDrawable();
        progressDrawable.e = true;
        progressDrawable.b = System.currentTimeMillis();
        progressDrawable.invalidateSelf();
        w7bVar.R = false;
        int i5 = w7bVar.Q + 1;
        w7bVar.Q = i5;
        ArrayList arrayList2 = new ArrayList(0);
        LongSparseArray longSparseArray = new LongSparseArray(0);
        HashMap hashMap5 = iu6.d0(i4).e0;
        if (w7bVar.S.length() <= 14) {
            String str2 = w7bVar.S;
            int length = str2.length();
            i2 = 1;
            int i6 = 0;
            while (i6 < length) {
                int i7 = i4;
                if (i6 < length - 1) {
                    if (str2.charAt(i6) == 55356) {
                        int i8 = i6 + 1;
                        i3 = length;
                        if (str2.charAt(i8) >= 57339) {
                        }
                    } else {
                        i3 = length;
                    }
                    if (str2.charAt(i6) == 8205) {
                        int i9 = i6 + 1;
                        if (str2.charAt(i9) != 9792) {
                        }
                        length = i3 - 2;
                        str = TextUtils.concat(str2.subSequence(0, i6), str2.subSequence(i6 + 2, str2.length()));
                        i6--;
                        str2 = str;
                        i6++;
                        i4 = i7;
                    }
                } else {
                    i3 = length;
                }
                if (str2.charAt(i6) == 65039) {
                    length = i3 - 1;
                    str = TextUtils.concat(str2.subSequence(0, i6), str2.subSequence(i6 + 1, str2.length()));
                    i6--;
                    str2 = str;
                    i6++;
                    i4 = i7;
                } else {
                    length = i3;
                    i6++;
                    i4 = i7;
                }
            }
            i = i4;
            ArrayList arrayList3 = hashMap5 != null ? (ArrayList) hashMap5.get(str2.toString()) : null;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                a();
                arrayList2.addAll(arrayList3);
                int i10 = 0;
                for (int size = arrayList3.size(); i10 < size; size = size) {
                    TLRPC.Document document = (TLRPC.Document) arrayList3.get(i10);
                    longSparseArray.put(document.id, document);
                    i10++;
                    arrayList3 = arrayList3;
                }
                hashMap4.put(arrayList2, w7bVar.S);
                w7bVar.K.add(arrayList2);
            }
        } else {
            i = i4;
            i2 = 1;
        }
        if (hashMap5 != null && !hashMap5.isEmpty() && w7bVar.S.length() > i2) {
            String[] F0 = hm.F0();
            if (!Arrays.equals(r8cVar.a.b(), F0)) {
                iu6.d0(i).O(F0, false);
            }
            r8cVar.a.i(F0);
            iu6.d0(i).W(r8cVar.a.b(), w7bVar.S, false, new cg(this, i5, hashMap5, (byte) 19), false);
        }
        ArrayList t0 = iu6.d0(i).t0(0);
        int size2 = t0.size();
        int i11 = 0;
        while (i11 < size2) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i11);
            int y13 = hm.y1(tL_messages_stickerSet.set.title, w7bVar.S);
            if (y13 >= 0) {
                if (y13 != 0) {
                    hashMap = hashMap4;
                    if (tL_messages_stickerSet.set.title.charAt(y13 - 1) != ' ') {
                    }
                } else {
                    hashMap = hashMap4;
                }
                a();
                arrayList.add(tL_messages_stickerSet);
                hashMap3.put(tL_messages_stickerSet, Integer.valueOf(y13));
            } else {
                hashMap = hashMap4;
                String str3 = tL_messages_stickerSet.set.short_name;
                if (str3 != null && (y12 = hm.y1(str3, w7bVar.S)) >= 0 && (y12 == 0 || tL_messages_stickerSet.set.short_name.charAt(y12 - 1) == ' ')) {
                    a();
                    arrayList.add(tL_messages_stickerSet);
                    hashMap2.put(tL_messages_stickerSet, Boolean.TRUE);
                }
            }
            i11++;
            hashMap4 = hashMap;
        }
        HashMap hashMap6 = hashMap4;
        ArrayList t02 = iu6.d0(i).t0(3);
        int size3 = t02.size();
        for (int i12 = 0; i12 < size3; i12++) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t02.get(i12);
            int y14 = hm.y1(tL_messages_stickerSet2.set.title, w7bVar.S);
            if (y14 < 0) {
                String str4 = tL_messages_stickerSet2.set.short_name;
                if (str4 != null && (y1 = hm.y1(str4, w7bVar.S)) >= 0 && (y1 == 0 || tL_messages_stickerSet2.set.short_name.charAt(y1 - 1) == ' ')) {
                    a();
                    arrayList.add(tL_messages_stickerSet2);
                    hashMap2.put(tL_messages_stickerSet2, Boolean.TRUE);
                }
            } else if (y14 == 0 || tL_messages_stickerSet2.set.title.charAt(y14 - 1) == ' ') {
                a();
                arrayList.add(tL_messages_stickerSet2);
                hashMap3.put(tL_messages_stickerSet2, Integer.valueOf(y14));
            }
        }
        if (!arrayList.isEmpty() || !hashMap6.isEmpty()) {
            r8cVar.b(true);
        }
        TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = new TLRPC.TL_messages_searchStickerSets();
        tL_messages_searchStickerSets.q = w7bVar.S;
        w7bVar.O = ConnectionsManager.getInstance(i).sendRequest(tL_messages_searchStickerSets, new dva(this, tL_messages_searchStickerSets, (byte) 8));
        if (uw3.h(w7bVar.S)) {
            TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
            tL_messages_getStickers.emoticon = w7bVar.S;
            tL_messages_getStickers.hash = 0L;
            w7bVar.P = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getStickers, new av0((Object) this, (Object) tL_messages_getStickers, (Object) arrayList2, (Object) longSparseArray, (byte) 25));
        }
        w7bVar.f();
    }
}
