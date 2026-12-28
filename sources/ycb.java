// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ycb implements Runnable {
    public final /* synthetic */ zcb a;

    public ycb(zcb zcbVar) {
        this.a = zcbVar;
    }

    public final void a() {
        zcb zcbVar = this.a;
        if (zcbVar.U) {
            return;
        }
        zcbVar.U = true;
        zcbVar.M.clear();
        zcbVar.N.clear();
        zcbVar.J.clear();
        zcbVar.I.clear();
        zcbVar.K.clear();
        zcbVar.L.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007f, code lost:
    
        if (r14.charAt(r7) <= 57343) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009c, code lost:
    
        if (r14.charAt(r7) != 9794) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v28, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v38, types: [java.lang.CharSequence] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int C1;
        HashMap hashMap;
        int C12;
        int i3;
        String str;
        zcb zcbVar = this.a;
        HashMap hashMap2 = zcbVar.K;
        HashMap hashMap3 = zcbVar.L;
        HashMap hashMap4 = zcbVar.M;
        ArrayList arrayList = zcbVar.J;
        ck9 ck9Var = zcbVar.e;
        int i4 = zcbVar.c;
        if (TextUtils.isEmpty(zcbVar.V)) {
            return;
        }
        ll2 progressDrawable = ((g1f) ck9Var.c).h.getProgressDrawable();
        progressDrawable.e = true;
        progressDrawable.b = System.currentTimeMillis();
        progressDrawable.invalidateSelf();
        zcbVar.U = false;
        int i5 = zcbVar.T + 1;
        zcbVar.T = i5;
        ArrayList arrayList2 = new ArrayList(0);
        LongSparseArray longSparseArray = new LongSparseArray(0);
        HashMap hashMap5 = sy6.e0(i4).h0;
        if (zcbVar.V.length() <= 14) {
            String str2 = zcbVar.V;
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
                hashMap4.put(arrayList2, zcbVar.V);
                zcbVar.N.add(arrayList2);
            }
        } else {
            i = i4;
            i2 = 1;
        }
        if (hashMap5 != null && !hashMap5.isEmpty() && zcbVar.V.length() > i2) {
            String[] H0 = nm.H0();
            if (!Arrays.equals(((d1f) ck9Var.b).b(), H0)) {
                sy6.e0(i).P(H0, false);
            }
            ((d1f) ck9Var.b).i(H0);
            sy6.e0(i).X(((d1f) ck9Var.b).b(), zcbVar.V, false, new tg(this, i5, hashMap5, (byte) 19), false);
        }
        ArrayList u0 = sy6.e0(i).u0(0);
        int size2 = u0.size();
        int i11 = 0;
        while (i11 < size2) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u0.get(i11);
            int C13 = nm.C1(tL_messages_stickerSet.set.title, zcbVar.V);
            if (C13 >= 0) {
                if (C13 != 0) {
                    hashMap = hashMap4;
                    if (tL_messages_stickerSet.set.title.charAt(C13 - 1) != ' ') {
                    }
                } else {
                    hashMap = hashMap4;
                }
                a();
                arrayList.add(tL_messages_stickerSet);
                hashMap3.put(tL_messages_stickerSet, Integer.valueOf(C13));
            } else {
                hashMap = hashMap4;
                String str3 = tL_messages_stickerSet.set.short_name;
                if (str3 != null && (C12 = nm.C1(str3, zcbVar.V)) >= 0 && (C12 == 0 || tL_messages_stickerSet.set.short_name.charAt(C12 - 1) == ' ')) {
                    a();
                    arrayList.add(tL_messages_stickerSet);
                    hashMap2.put(tL_messages_stickerSet, Boolean.TRUE);
                }
            }
            i11++;
            hashMap4 = hashMap;
        }
        HashMap hashMap6 = hashMap4;
        ArrayList u02 = sy6.e0(i).u0(3);
        int size3 = u02.size();
        for (int i12 = 0; i12 < size3; i12++) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) u02.get(i12);
            int C14 = nm.C1(tL_messages_stickerSet2.set.title, zcbVar.V);
            if (C14 < 0) {
                String str4 = tL_messages_stickerSet2.set.short_name;
                if (str4 != null && (C1 = nm.C1(str4, zcbVar.V)) >= 0 && (C1 == 0 || tL_messages_stickerSet2.set.short_name.charAt(C1 - 1) == ' ')) {
                    a();
                    arrayList.add(tL_messages_stickerSet2);
                    hashMap2.put(tL_messages_stickerSet2, Boolean.TRUE);
                }
            } else if (C14 == 0 || tL_messages_stickerSet2.set.title.charAt(C14 - 1) == ' ') {
                a();
                arrayList.add(tL_messages_stickerSet2);
                hashMap3.put(tL_messages_stickerSet2, Integer.valueOf(C14));
            }
        }
        if (!arrayList.isEmpty() || !hashMap6.isEmpty()) {
            ck9Var.p(true);
        }
        r2e r2eVar = new r2e();
        r2eVar.q = zcbVar.V;
        zcbVar.R = ConnectionsManager.getInstance(i).sendRequest(r2eVar, new ata(this, r2eVar, (byte) 11));
        if (nz3.h(zcbVar.V)) {
            i0e i0eVar = new i0e();
            i0eVar.emoticon = zcbVar.V;
            i0eVar.hash = 0L;
            zcbVar.S = ConnectionsManager.getInstance(i).sendRequest(i0eVar, new rv0((Object) this, (Object) i0eVar, (Object) arrayList2, (Object) longSparseArray, (byte) 26));
        }
        zcbVar.f();
    }
}
