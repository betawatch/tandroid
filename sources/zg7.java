// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
import android.net.Uri;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.SparseArray;
import android.view.View;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zg7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01e8 A[Catch: Exception -> 0x05c1, TryCatch #8 {Exception -> 0x05c1, blocks: (B:77:0x017a, B:81:0x0188, B:91:0x0196, B:93:0x01b1, B:97:0x01cd, B:98:0x01c4, B:101:0x01dd, B:102:0x01e4, B:104:0x01e8, B:106:0x01f2, B:108:0x0200, B:111:0x0203, B:113:0x020f, B:115:0x0220, B:116:0x0232, B:118:0x023c, B:120:0x0248, B:122:0x025c, B:124:0x0272, B:126:0x0278, B:129:0x0280, B:131:0x0225, B:133:0x022b, B:134:0x022d, B:138:0x028f, B:139:0x0297, B:141:0x029d, B:147:0x02c3, B:148:0x02c8, B:150:0x02ce, B:152:0x02d5, B:153:0x02de, B:155:0x02e4, B:157:0x02ee, B:158:0x02f5, B:164:0x030b, B:166:0x0319, B:172:0x0322, B:176:0x0325, B:175:0x0329, B:180:0x02d1, B:181:0x02c6, B:183:0x032c, B:185:0x0332, B:187:0x033e, B:189:0x0343, B:205:0x0382, B:215:0x03a9, B:218:0x03c3, B:285:0x04c8), top: B:76:0x017a }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0203 A[EDGE_INSN: B:110:0x0203->B:111:0x0203 BREAK  A[LOOP:4: B:102:0x01e4->B:108:0x0200], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x020f A[Catch: Exception -> 0x05c1, TryCatch #8 {Exception -> 0x05c1, blocks: (B:77:0x017a, B:81:0x0188, B:91:0x0196, B:93:0x01b1, B:97:0x01cd, B:98:0x01c4, B:101:0x01dd, B:102:0x01e4, B:104:0x01e8, B:106:0x01f2, B:108:0x0200, B:111:0x0203, B:113:0x020f, B:115:0x0220, B:116:0x0232, B:118:0x023c, B:120:0x0248, B:122:0x025c, B:124:0x0272, B:126:0x0278, B:129:0x0280, B:131:0x0225, B:133:0x022b, B:134:0x022d, B:138:0x028f, B:139:0x0297, B:141:0x029d, B:147:0x02c3, B:148:0x02c8, B:150:0x02ce, B:152:0x02d5, B:153:0x02de, B:155:0x02e4, B:157:0x02ee, B:158:0x02f5, B:164:0x030b, B:166:0x0319, B:172:0x0322, B:176:0x0325, B:175:0x0329, B:180:0x02d1, B:181:0x02c6, B:183:0x032c, B:185:0x0332, B:187:0x033e, B:189:0x0343, B:205:0x0382, B:215:0x03a9, B:218:0x03c3, B:285:0x04c8), top: B:76:0x017a }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x028f A[Catch: Exception -> 0x05c1, TryCatch #8 {Exception -> 0x05c1, blocks: (B:77:0x017a, B:81:0x0188, B:91:0x0196, B:93:0x01b1, B:97:0x01cd, B:98:0x01c4, B:101:0x01dd, B:102:0x01e4, B:104:0x01e8, B:106:0x01f2, B:108:0x0200, B:111:0x0203, B:113:0x020f, B:115:0x0220, B:116:0x0232, B:118:0x023c, B:120:0x0248, B:122:0x025c, B:124:0x0272, B:126:0x0278, B:129:0x0280, B:131:0x0225, B:133:0x022b, B:134:0x022d, B:138:0x028f, B:139:0x0297, B:141:0x029d, B:147:0x02c3, B:148:0x02c8, B:150:0x02ce, B:152:0x02d5, B:153:0x02de, B:155:0x02e4, B:157:0x02ee, B:158:0x02f5, B:164:0x030b, B:166:0x0319, B:172:0x0322, B:176:0x0325, B:175:0x0329, B:180:0x02d1, B:181:0x02c6, B:183:0x032c, B:185:0x0332, B:187:0x033e, B:189:0x0343, B:205:0x0382, B:215:0x03a9, B:218:0x03c3, B:285:0x04c8), top: B:76:0x017a }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0332 A[Catch: Exception -> 0x05c1, TryCatch #8 {Exception -> 0x05c1, blocks: (B:77:0x017a, B:81:0x0188, B:91:0x0196, B:93:0x01b1, B:97:0x01cd, B:98:0x01c4, B:101:0x01dd, B:102:0x01e4, B:104:0x01e8, B:106:0x01f2, B:108:0x0200, B:111:0x0203, B:113:0x020f, B:115:0x0220, B:116:0x0232, B:118:0x023c, B:120:0x0248, B:122:0x025c, B:124:0x0272, B:126:0x0278, B:129:0x0280, B:131:0x0225, B:133:0x022b, B:134:0x022d, B:138:0x028f, B:139:0x0297, B:141:0x029d, B:147:0x02c3, B:148:0x02c8, B:150:0x02ce, B:152:0x02d5, B:153:0x02de, B:155:0x02e4, B:157:0x02ee, B:158:0x02f5, B:164:0x030b, B:166:0x0319, B:172:0x0322, B:176:0x0325, B:175:0x0329, B:180:0x02d1, B:181:0x02c6, B:183:0x032c, B:185:0x0332, B:187:0x033e, B:189:0x0343, B:205:0x0382, B:215:0x03a9, B:218:0x03c3, B:285:0x04c8), top: B:76:0x017a }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x033e A[Catch: Exception -> 0x05c1, TryCatch #8 {Exception -> 0x05c1, blocks: (B:77:0x017a, B:81:0x0188, B:91:0x0196, B:93:0x01b1, B:97:0x01cd, B:98:0x01c4, B:101:0x01dd, B:102:0x01e4, B:104:0x01e8, B:106:0x01f2, B:108:0x0200, B:111:0x0203, B:113:0x020f, B:115:0x0220, B:116:0x0232, B:118:0x023c, B:120:0x0248, B:122:0x025c, B:124:0x0272, B:126:0x0278, B:129:0x0280, B:131:0x0225, B:133:0x022b, B:134:0x022d, B:138:0x028f, B:139:0x0297, B:141:0x029d, B:147:0x02c3, B:148:0x02c8, B:150:0x02ce, B:152:0x02d5, B:153:0x02de, B:155:0x02e4, B:157:0x02ee, B:158:0x02f5, B:164:0x030b, B:166:0x0319, B:172:0x0322, B:176:0x0325, B:175:0x0329, B:180:0x02d1, B:181:0x02c6, B:183:0x032c, B:185:0x0332, B:187:0x033e, B:189:0x0343, B:205:0x0382, B:215:0x03a9, B:218:0x03c3, B:285:0x04c8), top: B:76:0x017a }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0343 A[Catch: Exception -> 0x05c1, TRY_LEAVE, TryCatch #8 {Exception -> 0x05c1, blocks: (B:77:0x017a, B:81:0x0188, B:91:0x0196, B:93:0x01b1, B:97:0x01cd, B:98:0x01c4, B:101:0x01dd, B:102:0x01e4, B:104:0x01e8, B:106:0x01f2, B:108:0x0200, B:111:0x0203, B:113:0x020f, B:115:0x0220, B:116:0x0232, B:118:0x023c, B:120:0x0248, B:122:0x025c, B:124:0x0272, B:126:0x0278, B:129:0x0280, B:131:0x0225, B:133:0x022b, B:134:0x022d, B:138:0x028f, B:139:0x0297, B:141:0x029d, B:147:0x02c3, B:148:0x02c8, B:150:0x02ce, B:152:0x02d5, B:153:0x02de, B:155:0x02e4, B:157:0x02ee, B:158:0x02f5, B:164:0x030b, B:166:0x0319, B:172:0x0322, B:176:0x0325, B:175:0x0329, B:180:0x02d1, B:181:0x02c6, B:183:0x032c, B:185:0x0332, B:187:0x033e, B:189:0x0343, B:205:0x0382, B:215:0x03a9, B:218:0x03c3, B:285:0x04c8), top: B:76:0x017a }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x034f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        boolean z;
        vi7 vi7Var;
        boolean z2;
        vi7 vi7Var2;
        TLRPC.TL_messages_dialogs H0;
        int i;
        int i2;
        SparseArray sparseArray;
        Runnable runnable;
        boolean z3;
        HashMap hashMap;
        HashMap hashMap2;
        ArrayList arrayList;
        HashMap hashMap3;
        int i3;
        int i4;
        HashMap hashMap4;
        TLRPC.DialogFilter dialogFilter;
        HashMap hashMap5;
        ArrayList arrayList2;
        Long valueOf;
        boolean z4;
        boolean z5;
        ArrayList arrayList3;
        HashMap hashMap6;
        LinkedHashMap linkedHashMap;
        int size;
        int i5;
        LongSparseIntArray longSparseIntArray;
        int size2;
        int i6;
        LinkedHashMap linkedHashMap2;
        boolean z6;
        boolean z7;
        int i7;
        int i8;
        Long valueOf2;
        ArrayList arrayList4;
        vi7 vi7Var3 = (vi7) this.b;
        ArrayList arrayList5 = (ArrayList) this.c;
        Runnable runnable2 = (Runnable) this.d;
        try {
            SparseArray sparseArray2 = new SparseArray();
            int size3 = vi7Var3.I.size();
            for (int i9 = 0; i9 < size3; i9++) {
                lf7 lf7Var = (lf7) vi7Var3.I.get(i9);
                sparseArray2.put(lf7Var.a, lf7Var);
            }
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            HashMap hashMap7 = new HashMap();
            ArrayList arrayList8 = new ArrayList();
            HashMap hashMap8 = new HashMap();
            ArrayList arrayList9 = new ArrayList();
            final HashMap hashMap9 = new HashMap();
            final ArrayList arrayList10 = new ArrayList();
            HashMap hashMap10 = new HashMap();
            final HashSet hashSet = new HashSet();
            int size4 = arrayList5.size();
            int i10 = 0;
            while (i10 < size4) {
                try {
                    ArrayList arrayList11 = arrayList5;
                    TLRPC.DialogFilter dialogFilter2 = (TLRPC.DialogFilter) arrayList5.get(i10);
                    int i11 = size4;
                    arrayList6.add(Integer.valueOf(dialogFilter2.id));
                    if (dialogFilter2.contacts) {
                        int i12 = fg7.s5;
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (dialogFilter2.non_contacts) {
                        int i13 = fg7.s5;
                        i |= 2;
                    }
                    if (dialogFilter2.groups) {
                        int i14 = fg7.s5;
                        i |= 4;
                    }
                    if (dialogFilter2.broadcasts) {
                        int i15 = fg7.s5;
                        i |= 8;
                    }
                    if (dialogFilter2.bots) {
                        int i16 = fg7.s5;
                        i |= 16;
                    }
                    if (dialogFilter2.exclude_muted) {
                        int i17 = fg7.s5;
                        i |= 32;
                    }
                    if (dialogFilter2.exclude_read) {
                        int i18 = fg7.s5;
                        i2 = i | 64;
                    } else {
                        i2 = i;
                    }
                    ArrayList arrayList12 = arrayList6;
                    if (dialogFilter2.exclude_archived) {
                        int i19 = fg7.s5;
                        i2 |= 128;
                    }
                    if (dialogFilter2 instanceof TLRPC.TL_dialogFilterChatlist) {
                        int i20 = fg7.s5;
                        i2 = dialogFilter2.has_my_invites ? i2 | 1536 : i2 | 512;
                    }
                    int i21 = i10;
                    lf7 lf7Var2 = (lf7) vi7Var3.J.get(dialogFilter2.id);
                    if (lf7Var2 != null) {
                        sparseArray2.remove(dialogFilter2.id);
                        sparseArray = sparseArray2;
                        if (TextUtils.equals(lf7Var2.b, dialogFilter2.title.text) && ov6.M(lf7Var2.c, dialogFilter2.title.entities)) {
                            z4 = false;
                        } else {
                            TLRPC.TL_textWithEntities tL_textWithEntities = dialogFilter2.title;
                            lf7Var2.b = tL_textWithEntities.text;
                            lf7Var2.c = tL_textWithEntities.entities;
                            z4 = true;
                        }
                        boolean z8 = lf7Var2.n;
                        boolean z9 = z4;
                        boolean z10 = dialogFilter2.title_noanimate;
                        if (z8 != z10) {
                            lf7Var2.n = z10;
                            z9 = true;
                        }
                        int i22 = (dialogFilter2.flags & TLObject.FLAG_27) != 0 ? dialogFilter2.color : -1;
                        if (lf7Var2.m != i22) {
                            lf7Var2.m = i22;
                            z9 = true;
                        }
                        if (lf7Var2.g != i2) {
                            lf7Var2.g = i2;
                            z5 = true;
                            z9 = true;
                        } else {
                            z5 = false;
                        }
                        HashSet hashSet2 = new HashSet(lf7Var2.h);
                        hashSet2.addAll(lf7Var2.i);
                        HashSet hashSet3 = new HashSet();
                        boolean z11 = z5;
                        if (lf7Var2.j.size() != 0) {
                            ArrayList arrayList13 = new ArrayList();
                            runnable = runnable2;
                            int size5 = lf7Var2.j.size();
                            vi7Var = vi7Var3;
                            int i23 = 0;
                            boolean z12 = false;
                            while (i23 < size5) {
                                int i24 = size5;
                                try {
                                    long keyAt = lf7Var2.j.keyAt(i23);
                                    if (bh3.B(keyAt)) {
                                        z12 = true;
                                    }
                                    arrayList13.add(Long.valueOf(keyAt));
                                    i23++;
                                    size5 = i24;
                                } catch (Exception e) {
                                    e = e;
                                    vi7Var3 = vi7Var;
                                    z = true;
                                    vi7Var3.p(e, z);
                                    return;
                                }
                            }
                            if (z12) {
                                linkedHashMap = new LinkedHashMap();
                                arrayList3 = arrayList8;
                                hashMap6 = hashMap8;
                                Collections.sort(arrayList13, new kg4(lf7Var2.j, (byte) 1));
                                int size6 = arrayList13.size();
                                int i25 = 0;
                                while (i25 < size6) {
                                    Long l = (Long) arrayList13.get(i25);
                                    if (bh3.B(l.longValue())) {
                                        arrayList4 = arrayList13;
                                        linkedHashMap.put(Integer.valueOf(i25), l);
                                    } else {
                                        arrayList4 = arrayList13;
                                    }
                                    i25++;
                                    arrayList13 = arrayList4;
                                }
                                size = lf7Var2.j.size();
                                i5 = 0;
                                while (true) {
                                    longSparseIntArray = lf7Var2.j;
                                    if (i5 < size) {
                                        break;
                                    }
                                    long keyAt2 = longSparseIntArray.keyAt(i5);
                                    if (!bh3.B(keyAt2)) {
                                        hashSet3.add(Long.valueOf(keyAt2));
                                        hashSet2.remove(Long.valueOf(keyAt2));
                                    }
                                    i5++;
                                }
                                longSparseIntArray.clear();
                                size2 = dialogFilter2.pinned_peers.size();
                                i6 = 0;
                                while (i6 < size2) {
                                    TLRPC.InputPeer inputPeer = dialogFilter2.pinned_peers.get(i6);
                                    int i26 = size2;
                                    int i27 = i6;
                                    long j = inputPeer.user_id;
                                    if (j != 0) {
                                        valueOf2 = Long.valueOf(j);
                                    } else {
                                        long j2 = inputPeer.chat_id;
                                        if (j2 == 0) {
                                            j2 = inputPeer.channel_id;
                                        }
                                        valueOf2 = Long.valueOf(-j2);
                                    }
                                    int size7 = lf7Var2.j.size();
                                    if (linkedHashMap != null) {
                                        while (true) {
                                            Long l2 = (Long) linkedHashMap.remove(Integer.valueOf(size7));
                                            if (l2 == null) {
                                                break;
                                            }
                                            lf7Var2.j.put(l2.longValue(), size7);
                                            size7++;
                                            linkedHashMap = linkedHashMap;
                                            hashSet = hashSet;
                                        }
                                    }
                                    LinkedHashMap linkedHashMap3 = linkedHashMap;
                                    HashSet hashSet4 = hashSet;
                                    lf7Var2.j.put(valueOf2.longValue(), size7);
                                    hashSet2.remove(valueOf2);
                                    if (!hashSet3.remove(valueOf2)) {
                                        if (!hashMap9.containsKey(valueOf2)) {
                                            arrayList9.add(valueOf2);
                                            hashMap9.put(valueOf2, inputPeer);
                                        }
                                        z9 = true;
                                    }
                                    i6 = i27 + 1;
                                    size2 = i26;
                                    linkedHashMap = linkedHashMap3;
                                    hashSet = hashSet4;
                                }
                                linkedHashMap2 = linkedHashMap;
                                HashSet hashSet5 = hashSet;
                                if (linkedHashMap2 != null) {
                                    Iterator it = linkedHashMap2.entrySet().iterator();
                                    while (it.hasNext()) {
                                        lf7Var2.j.put(((Long) ((Map.Entry) it.next()).getValue()).longValue(), lf7Var2.j.size());
                                    }
                                }
                                z6 = z11;
                                z7 = z9;
                                i7 = 0;
                                while (i7 < 2) {
                                    ArrayList N1 = vi7.N1(i7 == 0 ? dialogFilter2.include_peers : dialogFilter2.exclude_peers);
                                    ArrayList arrayList14 = i7 == 0 ? lf7Var2.h : lf7Var2.i;
                                    if (i7 == 0) {
                                        ArrayList N12 = vi7.N1(dialogFilter2.pinned_peers);
                                        i8 = i7;
                                        for (int i28 = 0; i28 < N12.size(); i28++) {
                                            N1.remove(N12.get(i28));
                                        }
                                        N1.addAll(0, N12);
                                    } else {
                                        i8 = i7;
                                    }
                                    int size8 = N1.size();
                                    boolean z13 = N1.size() != arrayList14.size();
                                    if (!z13) {
                                        int i29 = 0;
                                        while (true) {
                                            if (i29 >= size8) {
                                                break;
                                            }
                                            int i30 = size8;
                                            if (!arrayList14.contains(N1.get(i29))) {
                                                z13 = true;
                                                break;
                                            } else {
                                                i29++;
                                                size8 = i30;
                                            }
                                        }
                                    }
                                    if (z13) {
                                        if (i8 == 0) {
                                            lf7Var2.h = N1;
                                        } else {
                                            lf7Var2.i = N1;
                                        }
                                        z6 = true;
                                        z7 = true;
                                    }
                                    i7 = i8 + 1;
                                }
                                if (!hashSet3.isEmpty()) {
                                    hashMap10.put(Integer.valueOf(lf7Var2.a), hashSet3);
                                    z7 = true;
                                }
                                if (z7) {
                                    arrayList10.add(lf7Var2);
                                }
                                if (z6) {
                                    hashSet = hashSet5;
                                } else {
                                    hashSet = hashSet5;
                                    hashSet.add(Integer.valueOf(lf7Var2.a));
                                }
                                hashMap = hashMap7;
                                hashMap2 = hashMap10;
                                arrayList = arrayList3;
                                hashMap3 = hashMap6;
                            }
                        } else {
                            vi7Var = vi7Var3;
                            runnable = runnable2;
                        }
                        arrayList3 = arrayList8;
                        hashMap6 = hashMap8;
                        linkedHashMap = null;
                        size = lf7Var2.j.size();
                        i5 = 0;
                        while (true) {
                            longSparseIntArray = lf7Var2.j;
                            if (i5 < size) {
                            }
                            i5++;
                        }
                        longSparseIntArray.clear();
                        size2 = dialogFilter2.pinned_peers.size();
                        i6 = 0;
                        while (i6 < size2) {
                        }
                        linkedHashMap2 = linkedHashMap;
                        HashSet hashSet52 = hashSet;
                        if (linkedHashMap2 != null) {
                        }
                        z6 = z11;
                        z7 = z9;
                        i7 = 0;
                        while (i7 < 2) {
                        }
                        if (!hashSet3.isEmpty()) {
                        }
                        if (z7) {
                        }
                        if (z6) {
                        }
                        hashMap = hashMap7;
                        hashMap2 = hashMap10;
                        arrayList = arrayList3;
                        hashMap3 = hashMap6;
                    } else {
                        vi7Var = vi7Var3;
                        ArrayList arrayList15 = arrayList8;
                        HashMap hashMap11 = hashMap8;
                        sparseArray = sparseArray2;
                        runnable = runnable2;
                        try {
                            lf7 lf7Var3 = new lf7();
                            lf7Var3.a = dialogFilter2.id;
                            lf7Var3.g = i2;
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = dialogFilter2.title;
                            lf7Var3.b = tL_textWithEntities2.text;
                            lf7Var3.c = tL_textWithEntities2.entities;
                            lf7Var3.n = dialogFilter2.title_noanimate;
                            lf7Var3.m = (dialogFilter2.flags & TLObject.FLAG_27) != 0 ? dialogFilter2.color : -1;
                            lf7Var3.e = -1;
                            int i31 = 0;
                            while (i31 < 2) {
                                if (i31 == 0) {
                                    int size9 = dialogFilter2.pinned_peers.size();
                                    int i32 = 0;
                                    while (i32 < size9) {
                                        TLRPC.InputPeer inputPeer2 = dialogFilter2.pinned_peers.get(i32);
                                        HashMap hashMap12 = hashMap7;
                                        long j3 = inputPeer2.user_id;
                                        if (j3 != 0) {
                                            valueOf = Long.valueOf(j3);
                                        } else {
                                            long j4 = inputPeer2.chat_id;
                                            if (j4 == 0) {
                                                j4 = inputPeer2.channel_id;
                                            }
                                            valueOf = Long.valueOf(-j4);
                                        }
                                        if (!lf7Var3.h.contains(valueOf)) {
                                            lf7Var3.h.add(valueOf);
                                        }
                                        HashMap hashMap13 = hashMap10;
                                        int i33 = i31;
                                        z3 = true;
                                        try {
                                            lf7Var3.j.put(valueOf.longValue(), lf7Var3.j.size() + 1);
                                            if (!hashMap9.containsKey(valueOf)) {
                                                arrayList9.add(valueOf);
                                                hashMap9.put(valueOf, inputPeer2);
                                            }
                                            i32++;
                                            hashMap10 = hashMap13;
                                            hashMap7 = hashMap12;
                                            i31 = i33;
                                        } catch (Exception e2) {
                                            e = e2;
                                            z = z3;
                                            vi7Var3 = vi7Var;
                                            vi7Var3.p(e, z);
                                            return;
                                        }
                                    }
                                }
                                int i34 = i31;
                                HashMap hashMap14 = hashMap7;
                                HashMap hashMap15 = hashMap10;
                                ArrayList<TLRPC.InputPeer> arrayList16 = i34 == 0 ? dialogFilter2.include_peers : dialogFilter2.exclude_peers;
                                ArrayList arrayList17 = i34 == 0 ? lf7Var3.h : lf7Var3.i;
                                int size10 = arrayList16.size();
                                int i35 = 0;
                                while (i35 < size10) {
                                    TLRPC.InputPeer inputPeer3 = arrayList16.get(i35);
                                    long j5 = inputPeer3.user_id;
                                    if (j5 != 0) {
                                        Long valueOf3 = Long.valueOf(j5);
                                        if (!arrayList17.contains(valueOf3)) {
                                            arrayList17.add(valueOf3);
                                        }
                                        hashMap4 = hashMap14;
                                        if (!hashMap4.containsKey(valueOf3)) {
                                            arrayList7.add(valueOf3);
                                            hashMap4.put(valueOf3, inputPeer3);
                                        }
                                        dialogFilter = dialogFilter2;
                                        i3 = size10;
                                        i4 = i35;
                                        arrayList2 = arrayList15;
                                        hashMap5 = hashMap11;
                                    } else {
                                        i3 = size10;
                                        i4 = i35;
                                        hashMap4 = hashMap14;
                                        long j6 = inputPeer3.chat_id;
                                        if (j6 == 0) {
                                            j6 = inputPeer3.channel_id;
                                        }
                                        dialogFilter = dialogFilter2;
                                        Long valueOf4 = Long.valueOf(j6);
                                        Long valueOf5 = Long.valueOf(-j6);
                                        if (!arrayList17.contains(valueOf5)) {
                                            arrayList17.add(valueOf5);
                                        }
                                        hashMap5 = hashMap11;
                                        if (hashMap5.containsKey(valueOf4)) {
                                            arrayList2 = arrayList15;
                                        } else {
                                            arrayList2 = arrayList15;
                                            arrayList2.add(valueOf4);
                                            hashMap5.put(valueOf4, inputPeer3);
                                        }
                                    }
                                    hashMap11 = hashMap5;
                                    arrayList15 = arrayList2;
                                    size10 = i3;
                                    i35 = i4 + 1;
                                    dialogFilter2 = dialogFilter;
                                    hashMap14 = hashMap4;
                                }
                                i31 = i34 + 1;
                                hashMap7 = hashMap14;
                                hashMap10 = hashMap15;
                            }
                            hashMap = hashMap7;
                            hashMap2 = hashMap10;
                            arrayList = arrayList15;
                            hashMap3 = hashMap11;
                            arrayList10.add(lf7Var3);
                        } catch (Exception e3) {
                            e = e3;
                            z3 = true;
                        }
                    }
                    arrayList8 = arrayList;
                    hashMap10 = hashMap2;
                    size4 = i11;
                    arrayList6 = arrayList12;
                    sparseArray2 = sparseArray;
                    runnable2 = runnable;
                    vi7Var3 = vi7Var;
                    hashMap8 = hashMap3;
                    hashMap7 = hashMap;
                    i10 = i21 + 1;
                    arrayList5 = arrayList11;
                } catch (Exception e4) {
                    e = e4;
                    z2 = true;
                    z = z2;
                    vi7Var3.p(e, z);
                    return;
                }
            }
            vi7Var = vi7Var3;
            final HashMap hashMap16 = hashMap7;
            final HashMap hashMap17 = hashMap8;
            final SparseArray sparseArray3 = sparseArray2;
            final ArrayList arrayList18 = arrayList6;
            final Runnable runnable3 = runnable2;
            z2 = true;
            ArrayList arrayList19 = arrayList8;
            final HashMap hashMap18 = hashMap10;
            String str = ",";
            if (arrayList9.isEmpty()) {
                vi7Var2 = vi7Var;
                try {
                    H0 = new TLRPC.TL_messages_dialogs();
                } catch (Exception e5) {
                    e = e5;
                    vi7Var3 = vi7Var2;
                    z = true;
                    vi7Var3.p(e, z);
                    return;
                }
            } else {
                try {
                    vi7Var2 = vi7Var;
                } catch (Exception e6) {
                    e = e6;
                    vi7Var2 = vi7Var;
                    vi7Var3 = vi7Var2;
                    z = z2;
                    vi7Var3.p(e, z);
                    return;
                }
                try {
                    H0 = vi7Var2.H0(arrayList7, arrayList19, new ArrayList(), TextUtils.join(",", arrayList9));
                    int size11 = H0.dialogs.size();
                    for (int i36 = 0; i36 < size11; i36++) {
                        hashMap9.remove(Long.valueOf(H0.dialogs.get(i36).id));
                    }
                } catch (Exception e7) {
                    e = e7;
                    vi7Var3 = vi7Var2;
                    z = z2;
                    vi7Var3.p(e, z);
                    return;
                }
            }
            final TLRPC.TL_messages_dialogs tL_messages_dialogs = H0;
            final ArrayList arrayList20 = new ArrayList();
            if (!arrayList7.isEmpty()) {
                vi7Var2.m0(arrayList7, arrayList20, false);
                int size12 = arrayList20.size();
                int i37 = 0;
                while (i37 < size12) {
                    String str2 = str;
                    hashMap16.remove(Long.valueOf(((TLRPC.User) arrayList20.get(i37)).id));
                    i37++;
                    str = str2;
                }
            }
            String str3 = str;
            final ArrayList arrayList21 = new ArrayList();
            if (!arrayList19.isEmpty()) {
                vi7Var2.R(TextUtils.join(str3, arrayList19), arrayList21);
                int size13 = arrayList21.size();
                for (int i38 = 0; i38 < size13; i38++) {
                    hashMap17.remove(Long.valueOf(((TLRPC.Chat) arrayList21.get(i38)).id));
                }
            }
            if (hashMap16.isEmpty() && hashMap17.isEmpty()) {
                if (hashMap9.isEmpty()) {
                    vi7Var3 = vi7Var2;
                    try {
                        vi7Var3.Z0(tL_messages_dialogs, null, arrayList20, arrayList21, arrayList10, sparseArray3, arrayList18, hashMap18, hashSet, runnable3);
                        return;
                    } catch (Exception e8) {
                        e = e8;
                        z = z2;
                        vi7Var3.p(e, z);
                        return;
                    }
                }
            }
            vi7Var3 = vi7Var2;
            final fg7 messagesController = vi7Var3.getMessagesController();
            final TLRPC.TL_messages_dialogs tL_messages_dialogs2 = new TLRPC.TL_messages_dialogs();
            messagesController.getClass();
            Utilities.d.c(new Runnable() { // from class: he7
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:41:0x015f  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    TLRPC.TL_users_getUsers tL_users_getUsers;
                    fg7 fg7Var;
                    TLRPC.TL_messages_dialogs tL_messages_dialogs3;
                    TLRPC.TL_messages_dialogs tL_messages_dialogs4;
                    ArrayList arrayList22;
                    ArrayList arrayList23;
                    ArrayList arrayList24;
                    SparseArray sparseArray4;
                    ArrayList arrayList25;
                    HashMap hashMap19;
                    HashSet hashSet6;
                    Runnable runnable4;
                    TLRPC.TL_channels_getChannels tL_channels_getChannels;
                    TLRPC.TL_messages_getPeerDialogs tL_messages_getPeerDialogs;
                    fg7 fg7Var2;
                    TLRPC.TL_messages_dialogs tL_messages_dialogs5;
                    TLRPC.TL_messages_dialogs tL_messages_dialogs6;
                    TLRPC.TL_channels_getChannels tL_channels_getChannels2;
                    ArrayList arrayList26;
                    ArrayList arrayList27;
                    ArrayList arrayList28;
                    TLRPC.TL_inputChannel tL_inputChannel;
                    ArrayList arrayList29;
                    ArrayList arrayList30 = new ArrayList();
                    Iterator it2 = hashMap16.entrySet().iterator();
                    loop0: while (true) {
                        tL_users_getUsers = null;
                        while (true) {
                            boolean hasNext = it2.hasNext();
                            fg7Var = fg7.this;
                            tL_messages_dialogs3 = tL_messages_dialogs;
                            tL_messages_dialogs4 = tL_messages_dialogs2;
                            arrayList22 = arrayList20;
                            arrayList23 = arrayList21;
                            arrayList24 = arrayList10;
                            sparseArray4 = sparseArray3;
                            arrayList25 = arrayList18;
                            hashMap19 = hashMap18;
                            hashSet6 = hashSet;
                            runnable4 = runnable3;
                            if (!hasNext) {
                                break loop0;
                            }
                            Map.Entry entry = (Map.Entry) it2.next();
                            if (tL_users_getUsers == null) {
                                tL_users_getUsers = new TLRPC.TL_users_getUsers();
                                arrayList30.add(tL_users_getUsers);
                            }
                            arrayList29 = arrayList30;
                            tL_users_getUsers.id.add(fg7Var.p1((TLRPC.InputPeer) entry.getValue()));
                            if (tL_users_getUsers.id.size() == 100) {
                                break;
                            } else {
                                arrayList30 = arrayList29;
                            }
                        }
                        arrayList30 = arrayList29;
                        fg7Var.N4(tL_users_getUsers, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (tL_users_getUsers != null) {
                        fg7Var.N4(tL_users_getUsers, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    TLRPC.TL_messages_getChats tL_messages_getChats = null;
                    loop2: while (true) {
                        tL_channels_getChannels = null;
                        for (Map.Entry entry2 : hashMap17.entrySet()) {
                            fg7Var2 = fg7Var;
                            TLRPC.InputPeer inputPeer4 = (TLRPC.InputPeer) entry2.getValue();
                            tL_messages_dialogs5 = tL_messages_dialogs3;
                            tL_messages_dialogs6 = tL_messages_dialogs4;
                            if (inputPeer4.chat_id != 0) {
                                if (tL_messages_getChats == null) {
                                    tL_messages_getChats = new TLRPC.TL_messages_getChats();
                                    arrayList30.add(tL_messages_getChats);
                                }
                                tL_messages_getChats.id.add((Long) entry2.getKey());
                                if (tL_messages_getChats.id.size() == 100) {
                                    tL_messages_dialogs3 = tL_messages_dialogs5;
                                    fg7Var = fg7Var2;
                                    tL_messages_dialogs4 = tL_messages_dialogs6;
                                    fg7Var.N4(tL_messages_getChats, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                                    tL_messages_getChats = null;
                                } else {
                                    tL_messages_dialogs3 = tL_messages_dialogs5;
                                    fg7Var = fg7Var2;
                                    tL_messages_dialogs4 = tL_messages_dialogs6;
                                }
                            } else if (inputPeer4.channel_id != 0) {
                                if (tL_channels_getChannels == null) {
                                    tL_channels_getChannels2 = new TLRPC.TL_channels_getChannels();
                                    arrayList30.add(tL_channels_getChannels2);
                                } else {
                                    tL_channels_getChannels2 = tL_channels_getChannels;
                                }
                                ArrayList<TLRPC.InputChannel> arrayList31 = tL_channels_getChannels2.id;
                                arrayList26 = arrayList22;
                                if (inputPeer4.access_hash == 0) {
                                    arrayList27 = arrayList23;
                                    TLRPC.Chat M0 = fg7.s1(bgc.t0).M0(Long.valueOf(inputPeer4.channel_id));
                                    if (M0 != null && M0.access_hash == 0 && M0.fromMessageId != 0 && M0.fromMessageDialogId != 0) {
                                        TLRPC.TL_inputChannelFromMessage tL_inputChannelFromMessage = new TLRPC.TL_inputChannelFromMessage();
                                        arrayList28 = arrayList24;
                                        tL_inputChannelFromMessage.channel_id = inputPeer4.channel_id;
                                        tL_inputChannelFromMessage.peer = fg7.s1(bgc.t0).j1(M0.fromMessageDialogId);
                                        tL_inputChannelFromMessage.msg_id = M0.fromMessageId;
                                        tL_inputChannel = tL_inputChannelFromMessage;
                                        arrayList31.add(tL_inputChannel);
                                        if (tL_channels_getChannels2.id.size() != 100) {
                                            break;
                                        }
                                        tL_messages_dialogs3 = tL_messages_dialogs5;
                                        fg7Var = fg7Var2;
                                        tL_messages_dialogs4 = tL_messages_dialogs6;
                                        arrayList24 = arrayList28;
                                        arrayList22 = arrayList26;
                                        arrayList23 = arrayList27;
                                        tL_channels_getChannels = tL_channels_getChannels2;
                                    }
                                } else {
                                    arrayList27 = arrayList23;
                                }
                                arrayList28 = arrayList24;
                                TLRPC.TL_inputChannel tL_inputChannel2 = new TLRPC.TL_inputChannel();
                                tL_inputChannel2.channel_id = inputPeer4.channel_id;
                                tL_inputChannel2.access_hash = inputPeer4.access_hash;
                                tL_inputChannel = tL_inputChannel2;
                                arrayList31.add(tL_inputChannel);
                                if (tL_channels_getChannels2.id.size() != 100) {
                                }
                            } else {
                                tL_messages_dialogs3 = tL_messages_dialogs5;
                                fg7Var = fg7Var2;
                                tL_messages_dialogs4 = tL_messages_dialogs6;
                            }
                        }
                        tL_messages_dialogs3 = tL_messages_dialogs5;
                        fg7Var = fg7Var2;
                        tL_messages_dialogs4 = tL_messages_dialogs6;
                        arrayList24 = arrayList28;
                        arrayList22 = arrayList26;
                        arrayList23 = arrayList27;
                        fg7Var.N4(tL_channels_getChannels2, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (tL_messages_getChats != null) {
                        fg7Var.N4(tL_messages_getChats, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (tL_channels_getChannels != null) {
                        fg7Var.N4(tL_channels_getChannels, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    fg7 fg7Var3 = fg7Var;
                    loop4: while (true) {
                        tL_messages_getPeerDialogs = null;
                        for (Map.Entry entry3 : hashMap9.entrySet()) {
                            if (tL_messages_getPeerDialogs == null) {
                                tL_messages_getPeerDialogs = new TLRPC.TL_messages_getPeerDialogs();
                                arrayList30.add(tL_messages_getPeerDialogs);
                            }
                            TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                            tL_inputDialogPeer.peer = (TLRPC.InputPeer) entry3.getValue();
                            tL_messages_getPeerDialogs.peers.add(tL_inputDialogPeer);
                            if (tL_messages_getPeerDialogs.peers.size() == 100) {
                                break;
                            }
                        }
                        ArrayList arrayList32 = arrayList30;
                        TLRPC.TL_messages_dialogs tL_messages_dialogs7 = tL_messages_dialogs3;
                        TLRPC.TL_messages_dialogs tL_messages_dialogs8 = tL_messages_dialogs4;
                        ArrayList arrayList33 = arrayList22;
                        ArrayList arrayList34 = arrayList23;
                        ArrayList arrayList35 = arrayList24;
                        SparseArray sparseArray5 = sparseArray4;
                        ArrayList arrayList36 = arrayList25;
                        HashMap hashMap20 = hashMap19;
                        HashSet hashSet7 = hashSet6;
                        fg7Var3.N4(tL_messages_getPeerDialogs, arrayList32, tL_messages_dialogs7, tL_messages_dialogs8, arrayList33, arrayList34, arrayList35, sparseArray5, arrayList36, hashMap20, hashSet7, runnable4);
                        hashSet6 = hashSet7;
                        hashMap19 = hashMap20;
                        arrayList25 = arrayList36;
                        sparseArray4 = sparseArray5;
                        arrayList24 = arrayList35;
                        arrayList23 = arrayList34;
                        arrayList22 = arrayList33;
                        tL_messages_dialogs4 = tL_messages_dialogs8;
                        tL_messages_dialogs3 = tL_messages_dialogs7;
                        arrayList30 = arrayList32;
                    }
                    if (tL_messages_getPeerDialogs != null) {
                        fg7Var3.N4(tL_messages_getPeerDialogs, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                }
            });
        } catch (Exception e9) {
            e = e9;
        }
    }

    private final void b() {
        int i;
        z48 z48Var = (z48) this.b;
        byte[] bArr = (byte[]) this.c;
        String str = (String) this.d;
        SecureRandom secureRandom = Utilities.b;
        j58 j58Var = z48Var.e;
        secureRandom.setSeed(j58Var.K.secure_random);
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        TL_account.Password password = j58Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = xw9.d(bArr, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        byte[] i1 = j58.i1();
        j58Var.d1 = i1;
        j58Var.c1 = Utilities.g(Utilities.o(32L, i1));
        TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = j58Var.K.new_secure_algo;
        byte b = 0;
        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
            byte[] m = Utilities.m(gl.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
            j58Var.f1 = m;
            byte[] bArr2 = new byte[32];
            System.arraycopy(m, 0, bArr2, 0, 32);
            byte[] bArr3 = new byte[16];
            System.arraycopy(j58Var.f1, 32, bArr3, 0, 16);
            byte[] bArr4 = j58Var.d1;
            Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
            updatepasswordsettings.new_settings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
            TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
            TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordinputsettings.new_secure_settings;
            tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
            tL_secureSecretSettings.secure_secret = j58Var.d1;
            tL_secureSecretSettings.secure_secret_id = j58Var.c1;
            passwordinputsettings.flags |= 4;
        }
        i = ((e) j58Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(updatepasswordsettings, new w48(z48Var, b));
    }

    private final void c() {
        int i;
        int i2;
        int i3;
        f58 f58Var = (f58) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TL_account.verifyPhone verifyphone = (TL_account.verifyPhone) this.d;
        int i4 = f58Var.M;
        j58 j58Var = f58Var.R;
        j58Var.z1();
        f58Var.K = false;
        if (tL_error == null) {
            f58Var.r();
            f58Var.q();
            j58Var.C1.c(j58Var.F, (String) j58Var.t1.get("phone"), null, null, null, null, null, null, null, null, new a48(j58Var, (byte) 6), null);
            return;
        }
        f58Var.L = tL_error.text;
        if ((i4 == 3 && ((i3 = f58Var.N) == 4 || i3 == 2)) || ((i4 == 2 && ((i = f58Var.N) == 4 || i == 3)) || (i4 == 4 && f58Var.N == 2))) {
            f58Var.p();
        }
        if (i4 == 2) {
            gl.z3(true);
            nr7.e().a(f58Var, nr7.j4);
        } else if (i4 == 3) {
            gl.y3(true);
            nr7.e().a(f58Var, nr7.k4);
        }
        f58Var.J = true;
        if (i4 != 3) {
            i2 = ((e) j58Var).currentAccount;
            ij.c0(i2, tL_error, j58Var, verifyphone, new Object[0]);
        }
        j58Var.P1(true, false);
        if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                f58Var.c(true);
                j58Var.M1(null, 0, true);
                return;
            }
            return;
        }
        int i5 = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = f58Var.d;
            if (i5 >= editTextBoldCursorArr.length) {
                editTextBoldCursorArr[0].requestFocus();
                return;
            } else {
                editTextBoldCursorArr[i5].setText("");
                i5++;
            }
        }
    }

    private final void d() {
        ((p) this.b).l0((TL_account.Password) this.c, (byte[]) this.d);
    }

    private final void e() {
        ((p) this.b).t0((TLRPC.TL_error) this.c, (TLRPC.TL_payments_sendPaymentForm) this.d);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f() {
        TLRPC.TL_availableReaction tL_availableReaction;
        TLRPC.Reaction reaction;
        ImageReceiver imageReceiver;
        TLRPC.TL_availableReaction tL_availableReaction2;
        vl vlVar;
        ba8 ba8Var = (ba8) this.b;
        m99 m99Var = (m99) this.c;
        View view = (View) this.d;
        xa8 xa8Var = ba8Var.a;
        xa8Var.k3 = true;
        wa8 wa8Var = xa8Var.E1;
        ImageReceiver imageReceiver2 = xa8Var.b3;
        boolean[] zArr = {false};
        hbb hbbVar = xa8Var.u0;
        hbbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new uk(hbbVar, (byte) 2)).setDuration(150L).start();
        int M = gl.M(8.0f);
        hbb hbbVar2 = new hbb(xa8Var.getContext(), xa8Var.n1);
        xa8Var.u0 = hbbVar2;
        hbbVar2.setPadding(M, M, M, M);
        xa8Var.t0.addView(xa8Var.u0, uxe.e(40, 40, 3));
        vl vlVar2 = xa8Var.e3;
        if (vlVar2 != null) {
            vlVar2.o(xa8Var);
            xa8Var.e3 = null;
        }
        xl xlVar = xa8Var.c3;
        if (xlVar != null) {
            xlVar.d(xa8Var);
            xa8Var.c3 = null;
        }
        xa8Var.f3 = false;
        if (m99Var.g != 0) {
            xa8Var.f3 = true;
            vl vlVar3 = new vl(2, xa8Var.s2, m99Var.g);
            xa8Var.e3 = vlVar3;
            vlVar3.b(xa8Var);
        } else if (m99Var.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) ov6.d0(xa8Var.s2).r.get(m99Var.f)) != null) {
            xa8Var.d3.Y(null, null, jq5.b(tL_availableReaction.select_animation), "60_60", null, null, null, 0L, null, null, 0);
            reaction = null;
            imageReceiver2.d0(jq5.b(tL_availableReaction.around_animation), i99.a(), null, null, null, 0);
            if (imageReceiver2.y() != null) {
                imageReceiver2.y().I(0, false, true);
            }
            xa8Var.u0.setReaction(m99Var);
            if (xa8Var.t1) {
                TL_stories.StoryItem storyItem = wa8Var.a;
                if (storyItem.sent_reaction == null) {
                    if (storyItem.views == null) {
                        storyItem.views = new TL_stories.TL_storyViews();
                    }
                    TL_stories.StoryItem storyItem2 = wa8Var.a;
                    TL_stories.StoryViews storyViews = storyItem2.views;
                    storyViews.reactions_count++;
                    p99.b(reaction, storyItem2.sent_reaction, storyViews);
                    xa8Var.i1(true);
                }
            }
            if (m99Var.g != 0 && (vlVar = xa8Var.u0.f) != null) {
                xl a = xl.a(vlVar, false, true);
                xa8Var.c3 = a;
                a.f(xa8Var);
            }
            xa8Var.I1.i0(xa8Var.r1, wa8Var.a, m99Var);
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            int[] iArr2 = new int[2];
            xa8Var.getLocationInWindow(iArr2);
            xa8Var.m3 = iArr[0] - iArr2[0];
            xa8Var.n3 = iArr[1] - iArr2[1];
            xa8Var.o3 = view.getMeasuredHeight();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            xa8Var.l3 = 0.0f;
            xa8Var.invalidate();
            hbb hbbVar3 = xa8Var.u0;
            hbbVar3.setAllowDrawReaction(false);
            imageReceiver = hbbVar3.e;
            if (m99Var.g == 0 && (tL_availableReaction2 = (TLRPC.TL_availableReaction) ov6.d0(bgc.t0).r.get(m99Var.f)) != null) {
                imageReceiver.d0(jq5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                imageReceiver.M(0);
            }
            ofFloat.addUpdateListener(new mk(ba8Var, ofFloat, zArr, (byte) 4));
            ofFloat.addListener(new i8(ba8Var, zArr, hbbVar3, (byte) 10));
            ofFloat.setDuration(220L);
            ofFloat.start();
            xa8Var.W0(false);
        }
        reaction = null;
        xa8Var.u0.setReaction(m99Var);
        if (xa8Var.t1) {
        }
        if (m99Var.g != 0) {
            xl a2 = xl.a(vlVar, false, true);
            xa8Var.c3 = a2;
            a2.f(xa8Var);
        }
        xa8Var.I1.i0(xa8Var.r1, wa8Var.a, m99Var);
        int[] iArr3 = new int[2];
        view.getLocationInWindow(iArr3);
        int[] iArr22 = new int[2];
        xa8Var.getLocationInWindow(iArr22);
        xa8Var.m3 = iArr3[0] - iArr22[0];
        xa8Var.n3 = iArr3[1] - iArr22[1];
        xa8Var.o3 = view.getMeasuredHeight();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        xa8Var.l3 = 0.0f;
        xa8Var.invalidate();
        hbb hbbVar32 = xa8Var.u0;
        hbbVar32.setAllowDrawReaction(false);
        imageReceiver = hbbVar32.e;
        if (m99Var.g == 0) {
            imageReceiver.d0(jq5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
            imageReceiver.M(0);
        }
        ofFloat2.addUpdateListener(new mk(ba8Var, ofFloat2, zArr, (byte) 4));
        ofFloat2.addListener(new i8(ba8Var, zArr, hbbVar32, (byte) 10));
        ofFloat2.setDuration(220L);
        ofFloat2.start();
        xa8Var.W0(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:278:0x0681, code lost:
    
        if (r12 == null) goto L237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x0858, code lost:
    
        if (r3 != 0) goto L308;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0362 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x08b2  */
    /* JADX WARN: Removed duplicated region for block: B:386:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:390:0x08b9  */
    /* JADX WARN: Type inference failed for: r19v5 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        Exception e;
        gl6 gl6Var;
        SQLitePreparedStatement sQLitePreparedStatement;
        int i;
        SQLitePreparedStatement executeFast;
        SQLiteCursor sQLiteCursor2;
        SQLiteCursor sQLiteCursor3;
        NativeByteBuffer byteBufferValue;
        TL_ephemeral.EphemeralMessage W;
        int i2;
        TLRPC.User user;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i3;
        TLRPC.Chat chat;
        String S0;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        ArrayList arrayList4;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        TLRPC.Document document2;
        byte b = 6;
        byte b2 = 15;
        int i8 = 2;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                vi7 vi7Var = (vi7) this.b;
                gl6 gl6Var2 = (gl6) this.c;
                gl6 gl6Var3 = (gl6) this.d;
                if (gl6Var2 != null) {
                    try {
                        int m = gl6Var2.m();
                        for (int i9 = 0; i9 < m; i9++) {
                            SQLiteDatabase sQLiteDatabase = vi7Var.b;
                            Locale locale = Locale.US;
                            sQLiteDatabase.executeFast("DELETE FROM enc_tasks_v4 WHERE mid IN(" + TextUtils.join(",", (Iterable) gl6Var2.n(i9)) + ") AND uid = " + gl6Var2.j(i9) + " AND media = 0").stepThis().dispose();
                        }
                    } catch (Exception e2) {
                        e = e2;
                        sQLiteCursor = null;
                        try {
                            vi7Var.p(e, true);
                            if (sQLiteCursor == null) {
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sQLiteCursor = null;
                        if (sQLiteCursor != null) {
                        }
                        throw th;
                    }
                }
                if (gl6Var3 != null) {
                    int m2 = gl6Var3.m();
                    for (int i10 = 0; i10 < m2; i10++) {
                        SQLiteDatabase sQLiteDatabase2 = vi7Var.b;
                        Locale locale2 = Locale.US;
                        sQLiteDatabase2.executeFast("DELETE FROM enc_tasks_v4 WHERE mid IN(" + TextUtils.join(",", (Iterable) gl6Var3.n(i10)) + ") AND uid = " + gl6Var3.j(i10) + " AND media = 1").stepThis().dispose();
                    }
                }
                SQLiteCursor queryFinalized = vi7Var.b.queryFinalized("SELECT mid, date, media, uid FROM enc_tasks_v4 WHERE date = (SELECT min(date) FROM enc_tasks_v4)", new Object[0]);
                int i11 = 0;
                gl6 gl6Var4 = null;
                gl6 gl6Var5 = null;
                while (queryFinalized.next()) {
                    try {
                        int intValue = queryFinalized.intValue(0);
                        i11 = queryFinalized.intValue(1);
                        int intValue2 = queryFinalized.intValue(2);
                        long longValue = queryFinalized.longValue(3);
                        if (intValue2 == -1) {
                            if (intValue > 0) {
                                if (gl6Var5 == null) {
                                    gl6Var5 = new gl6();
                                }
                                gl6Var = gl6Var5;
                            }
                            if (gl6Var4 == null) {
                                gl6Var4 = new gl6();
                            }
                            gl6Var = gl6Var4;
                        }
                        ArrayList arrayList5 = (ArrayList) gl6Var.f(longValue);
                        if (arrayList5 == null) {
                            arrayList5 = new ArrayList();
                            gl6Var.k(longValue, arrayList5);
                        }
                        arrayList5.add(Integer.valueOf(intValue));
                    } catch (Exception e3) {
                        e = e3;
                        sQLiteCursor = queryFinalized;
                        vi7Var.p(e, true);
                        if (sQLiteCursor == null) {
                            sQLiteCursor.dispose();
                            return;
                        }
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteCursor = queryFinalized;
                        if (sQLiteCursor != null) {
                        }
                        throw th;
                    }
                }
                queryFinalized.dispose();
                fg7 messagesController = vi7Var.getMessagesController();
                messagesController.getClass();
                Utilities.d.c(new b76((Object) messagesController, (Object) gl6Var4, (Object) gl6Var5, i11, (byte) 10));
                return;
            case 1:
                vi7 vi7Var2 = (vi7) this.b;
                String str2 = (String) this.c;
                String str3 = (String) this.d;
                try {
                    if (str2.length() != 0) {
                        SQLiteDatabase sQLiteDatabase3 = vi7Var2.b;
                        Locale locale3 = Locale.US;
                        sQLiteDatabase3.executeFast("UPDATE user_phones_v7 SET deleted = 0 WHERE sphone IN(" + str2 + ")").stepThis().dispose();
                    }
                    if (str3.length() != 0) {
                        SQLiteDatabase sQLiteDatabase4 = vi7Var2.b;
                        Locale locale4 = Locale.US;
                        sQLiteDatabase4.executeFast("UPDATE user_phones_v7 SET deleted = 1 WHERE sphone IN(" + str3 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e4) {
                    vi7Var2.p(e4, true);
                    return;
                }
            case 2:
                vi7 vi7Var3 = (vi7) this.b;
                TLObject tLObject = (TLObject) this.c;
                String str4 = (String) this.d;
                try {
                    int currentTime = vi7Var3.getConnectionsManager().getCurrentTime();
                    try {
                        if (!(tLObject instanceof TLRPC.TL_messages_botCallbackAnswer)) {
                            if (tLObject instanceof TLRPC.TL_messages_botResults) {
                                i = ((TLRPC.TL_messages_botResults) tLObject).cache_time;
                            }
                            executeFast = vi7Var3.b.executeFast("REPLACE INTO botcache VALUES(?, ?, ?)");
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tLObject.getObjectSize());
                            tLObject.serializeToStream(nativeByteBuffer);
                            executeFast.bindString(1, str4);
                            executeFast.bindInteger(2, currentTime);
                            executeFast.bindByteBuffer(3, nativeByteBuffer);
                            executeFast.step();
                            executeFast.dispose();
                            nativeByteBuffer.reuse();
                            return;
                        }
                        i = ((TLRPC.TL_messages_botCallbackAnswer) tLObject).cache_time;
                        NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tLObject.getObjectSize());
                        tLObject.serializeToStream(nativeByteBuffer2);
                        executeFast.bindString(1, str4);
                        executeFast.bindInteger(2, currentTime);
                        executeFast.bindByteBuffer(3, nativeByteBuffer2);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer2.reuse();
                        return;
                    } catch (Exception e5) {
                        e = e5;
                        sQLitePreparedStatement = executeFast;
                        try {
                            vi7Var3.p(e, true);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                                return;
                            }
                            return;
                        } catch (Throwable th4) {
                            th = th4;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        sQLitePreparedStatement = executeFast;
                        if (sQLitePreparedStatement != null) {
                        }
                        throw th;
                    }
                    currentTime += i;
                    executeFast = vi7Var3.b.executeFast("REPLACE INTO botcache VALUES(?, ?, ?)");
                } catch (Exception e6) {
                    e = e6;
                    sQLitePreparedStatement = null;
                } catch (Throwable th6) {
                    th = th6;
                    sQLitePreparedStatement = null;
                }
            case 3:
                ((vi7) this.b).getNotificationCenter().k(50, Long.valueOf(a87.B0(((a87) this.c).k)), (ArrayList) this.d);
                return;
            case 4:
                int i12 = 2;
                vi7 vi7Var4 = (vi7) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ep1 ep1Var = (ep1) this.d;
                long e7 = vi7Var4.getUserConfig().e();
                int size = arrayList6.size();
                int i13 = 0;
                while (i13 < size) {
                    int i14 = i13 + 1;
                    a87 a87Var = (a87) arrayList6.get(i13);
                    if (a87Var.r1 || a87.a4(a87Var.k)) {
                        i13 = i14;
                    } else {
                        try {
                            SQLiteDatabase sQLiteDatabase5 = vi7Var4.b;
                            Long valueOf = Long.valueOf(a87.B0(a87Var.k));
                            Integer valueOf2 = Integer.valueOf(a87Var.e1());
                            Object[] objArr = new Object[i12];
                            objArr[0] = valueOf;
                            objArr[1] = valueOf2;
                            sQLiteCursor3 = sQLiteDatabase5.queryFinalized("SELECT data FROM messages_v2 WHERE uid = ? AND mid = ?", objArr);
                            try {
                                try {
                                    if (sQLiteCursor3.next() && (byteBufferValue = sQLiteCursor3.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                        TLdeserialize.readAttachPath(byteBufferValue, e7);
                                        byteBufferValue.reuse();
                                        a87Var.k.attachPath = TLdeserialize.attachPath;
                                        a87Var.K(true);
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    sQLiteCursor2 = sQLiteCursor3;
                                    if (sQLiteCursor2 != null) {
                                        sQLiteCursor2.dispose();
                                    }
                                    throw th;
                                }
                            } catch (Exception e8) {
                                e = e8;
                                ae4.g(e, true);
                                break;
                            }
                        } catch (Exception e9) {
                            e = e9;
                            sQLiteCursor3 = null;
                        } catch (Throwable th8) {
                            th = th8;
                            sQLiteCursor2 = null;
                        }
                        sQLiteCursor3.dispose();
                        i13 = i14;
                        i12 = 2;
                    }
                }
                gl.d3(ep1Var);
                return;
            case 5:
                a();
                return;
            case 6:
                vi7 vi7Var5 = (vi7) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                va7 va7Var = (va7) this.d;
                vi7Var5.getClass();
                int size2 = arrayList7.size();
                int i15 = 0;
                while (i15 < size2) {
                    Object obj = arrayList7.get(i15);
                    i15++;
                    TL_ephemeral.EphemeralMessage ephemeralMessage = (TL_ephemeral.EphemeralMessage) obj;
                    if (ephemeralMessage.top_msg_id == 0 && (W = vi7Var5.W(ephemeralMessage.id, bh3.n(ephemeralMessage.peer_id))) != null && (i2 = W.top_msg_id) != 0) {
                        ephemeralMessage.top_msg_id = i2;
                        TLRPC.MessageReplyHeader messageReplyHeader = ephemeralMessage.reply_to;
                        if (messageReplyHeader != null) {
                            messageReplyHeader.forum_topic = true;
                        }
                        ephemeralMessage.flags |= 2;
                    }
                }
                vi7Var5.h1(arrayList7, true);
                va7Var.run();
                return;
            case 7:
                gl.d3(new cp7((a65) this.d, vi7.a0(((ep7) this.b).a).i0(((TLRPC.TL_contact) this.c).user_id), (byte) 1));
                return;
            case 8:
                ep7 ep7Var = (ep7) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                a65 a65Var = (a65) this.d;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    fg7.s1(ep7Var.a).j4(tL_contacts_resolvedPeer.users, false);
                    fg7.s1(ep7Var.a).c4(tL_contacts_resolvedPeer.chats, false);
                    long n = bh3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        user = fg7.s1(ep7Var.a).X1(Long.valueOf(n));
                        a65Var.a(user);
                        return;
                    }
                }
                user = null;
                a65Var.a(user);
                return;
            case 9:
                gq7 gq7Var = (gq7) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = (TL_feed.TL_feed_setInterestCategories) this.d;
                HashSet hashSet = gq7Var.e;
                dq7[] dq7VarArr = gq7Var.b;
                if (gq7Var.h) {
                    return;
                }
                gq7Var.f = false;
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    hashSet.clear();
                    hashSet.addAll(tL_feed_setInterestCategories.category_ids);
                    gq7Var.s = true;
                    for (int size3 = dq7VarArr[0].a.size() - 1; size3 >= 0; size3--) {
                        if (dq7VarArr[0].a.get(size3) instanceof TL_feed.TL_feedItemInterestCategories) {
                            dq7VarArr[0].a.remove(size3);
                        }
                    }
                    gq7.c1(dq7VarArr[0]);
                    h31 Q = p31.b0(gq7Var).Q(R.raw.contact_check, 36, ve6.M0(2131747979, null));
                    l21 l21Var = Q.e;
                    Q.l = true;
                    l21Var.pillStyle = true;
                    l21Var.f();
                    if (l21Var instanceof o21) {
                        int themedColor = gq7Var.getThemedColor(ctb.yj);
                        ((o21) l21Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
                    }
                    Q.j();
                } else {
                    nsb.y(null, 2131747980, p31.b0(gq7Var), null);
                }
                gq7Var.d1(true);
                return;
            case 10:
                gq7 gq7Var2 = (gq7) this.b;
                dq7 dq7Var = (dq7) this.c;
                a87 a87Var2 = (a87) this.d;
                if (gq7Var2.h || !dq7Var.a.remove(a87Var2)) {
                    return;
                }
                dq7Var.c.remove(a87Var2);
                gq7.c1(dq7Var);
                return;
            case 11:
                pq7 pq7Var = (pq7) this.b;
                fz9 fz9Var = (fz9) this.c;
                TLRPC.User user2 = (TLRPC.User) this.d;
                fz9Var.dismiss();
                pq7Var.a.presentFragment(ProfileActivity.P2(user2.id));
                return;
            case 12:
                pq7 pq7Var2 = (pq7) this.b;
                ix5 ix5Var = (ix5) this.c;
                String str5 = (String) this.d;
                ix5Var.v();
                gq7 gq7Var3 = pq7Var2.a;
                ep7 ep7Var2 = new ep7(gq7Var3, gq7Var3.getParentActivity());
                ep7Var2.C0(str5, false);
                ep7Var2.show();
                return;
            case 13:
                pq7 pq7Var3 = (pq7) this.b;
                String str6 = (String) this.c;
                pw2 pw2Var = (pw2) this.d;
                gq7 gq7Var4 = pq7Var3.a;
                if (gq7Var4.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str6, null));
                        intent.putExtra("sms_body", pw2Var.s(1));
                        gq7Var4.getParentActivity().startActivityForResult(intent, 500);
                        return;
                    } catch (Exception e10) {
                        ae4.g(e10, true);
                        return;
                    }
                }
                return;
            case 14:
                ((pq7) this.b).c((a87) this.c, (CharacterStyle) this.d);
                return;
            case 15:
                gl.d3(new cp7((m75) this.d, ((pq7) this.b).a.getMessagesStorage().i0(((TLRPC.TL_contact) this.c).user_id), b));
                return;
            case 16:
                zt7 zt7Var = (zt7) this.b;
                String str7 = (String) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = zt7Var.n;
                String lowerCase = str7.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    gl.d3(new s17(zt7Var, new ArrayList(), new ArrayList(), new ArrayList()));
                    return;
                }
                String S02 = ve6.D0().S0(lowerCase, true, false);
                if (lowerCase.equals(S02) || S02.length() == 0) {
                    S02 = null;
                }
                int i16 = (S02 != null ? 1 : 0) + 1;
                String[] strArr = new String[i16];
                strArr[0] = lowerCase;
                if (S02 != null) {
                    strArr[1] = S02;
                }
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                String[] strArr2 = new String[2];
                int i17 = 0;
                while (i17 < arrayList8.size()) {
                    cu7 cu7Var = (cu7) arrayList8.get(i17);
                    int i18 = i8;
                    if (bh3.B(cu7Var.d)) {
                        boolean z4 = z3;
                        arrayList = arrayList11;
                        TLRPC.EncryptedChat a1 = notificationsCustomSettingsActivity.getMessagesController().a1(Integer.valueOf((int) (cu7Var.d & 4294967295L)));
                        if (a1 != null) {
                            z = z4;
                            TLRPC.User X1 = notificationsCustomSettingsActivity.getMessagesController().X1(Long.valueOf(a1.user_id));
                            if (X1 != null) {
                                strArr2[0] = pw2.m(0, X1.first_name, X1.last_name);
                                strArr2[z ? 1 : 0] = ogc.p(X1);
                            }
                        } else {
                            z = z4;
                        }
                    } else {
                        z = z3;
                        arrayList = arrayList11;
                        if (bh3.D(cu7Var.d)) {
                            TLRPC.User X12 = notificationsCustomSettingsActivity.getMessagesController().X1(Long.valueOf(cu7Var.d));
                            if (X12 != null && !X12.deleted) {
                                strArr2[0] = pw2.m(0, X12.first_name, X12.last_name);
                                strArr2[z ? 1 : 0] = ogc.p(X12);
                                z2 = false;
                                chat = X12;
                                String str8 = strArr2[z2 ? 1 : 0];
                                strArr2[z2 ? 1 : 0] = str8.toLowerCase();
                                i3 = i18;
                                S0 = ve6.D0().S0(strArr2[z2 ? 1 : 0], z, z2);
                                str = strArr2[z2 ? 1 : 0];
                                if (str != null && str.equals(S0)) {
                                    S0 = null;
                                }
                                i4 = z2 ? 1 : 0;
                                i5 = i4;
                                while (true) {
                                    if (i4 < i16) {
                                        String str9 = strArr[i4];
                                        ?? r19 = z2;
                                        String str10 = strArr2[r19];
                                        arrayList3 = arrayList8;
                                        if ((str10 == null || !(str10.startsWith(str9) || mm9.s(" ", str9, strArr2[r19]))) && (S0 == null || !(S0.startsWith(str9) || mm9.s(" ", str9, S0)))) {
                                            i6 = 1;
                                            String str11 = strArr2[1];
                                            i7 = (str11 == null || !str11.startsWith(str9)) ? i5 : i3;
                                        } else {
                                            i7 = 1;
                                            i6 = 1;
                                        }
                                        if (i7 != 0) {
                                            if (i7 == i6) {
                                                CharSequence s0 = gl.s0(str8, null, str9);
                                                arrayList4 = arrayList;
                                                arrayList4.add(s0);
                                            } else {
                                                arrayList4 = arrayList;
                                                arrayList4.add(gl.s0("@" + strArr2[i6], null, "@" + str9));
                                            }
                                            arrayList10.add(cu7Var);
                                            if (chat != null) {
                                                arrayList9.add(chat);
                                            }
                                            arrayList2 = arrayList4;
                                        } else {
                                            i4++;
                                            i5 = i7;
                                            arrayList8 = arrayList3;
                                            z2 = false;
                                        }
                                    } else {
                                        arrayList2 = arrayList;
                                        arrayList3 = arrayList8;
                                    }
                                }
                            }
                            arrayList2 = arrayList;
                            arrayList3 = arrayList8;
                            i3 = i18;
                        } else {
                            TLRPC.Chat M0 = notificationsCustomSettingsActivity.getMessagesController().M0(Long.valueOf(-cu7Var.d));
                            if (M0 != null) {
                                if (!M0.left && !M0.kicked && M0.migrated_to == null) {
                                    z2 = false;
                                    strArr2[0] = M0.title;
                                    strArr2[z ? 1 : 0] = ae2.K(M0, false);
                                    chat = M0;
                                    String str82 = strArr2[z2 ? 1 : 0];
                                    strArr2[z2 ? 1 : 0] = str82.toLowerCase();
                                    i3 = i18;
                                    S0 = ve6.D0().S0(strArr2[z2 ? 1 : 0], z, z2);
                                    str = strArr2[z2 ? 1 : 0];
                                    if (str != null) {
                                        S0 = null;
                                    }
                                    i4 = z2 ? 1 : 0;
                                    i5 = i4;
                                    while (true) {
                                        if (i4 < i16) {
                                        }
                                        i4++;
                                        i5 = i7;
                                        arrayList8 = arrayList3;
                                        z2 = false;
                                    }
                                }
                                arrayList2 = arrayList;
                                arrayList3 = arrayList8;
                                i3 = i18;
                            }
                        }
                        i17++;
                        arrayList11 = arrayList2;
                        i8 = i3;
                        arrayList8 = arrayList3;
                        z3 = true;
                    }
                    z2 = false;
                    chat = null;
                    String str822 = strArr2[z2 ? 1 : 0];
                    strArr2[z2 ? 1 : 0] = str822.toLowerCase();
                    i3 = i18;
                    S0 = ve6.D0().S0(strArr2[z2 ? 1 : 0], z, z2);
                    str = strArr2[z2 ? 1 : 0];
                    if (str != null) {
                    }
                    i4 = z2 ? 1 : 0;
                    i5 = i4;
                    while (true) {
                        if (i4 < i16) {
                        }
                        i4++;
                        i5 = i7;
                        arrayList8 = arrayList3;
                        z2 = false;
                    }
                    i17++;
                    arrayList11 = arrayList2;
                    i8 = i3;
                    arrayList8 = arrayList3;
                    z3 = true;
                }
                gl.d3(new s17(zt7Var, arrayList10, arrayList11, arrayList9));
                return;
            case 17:
                ((NotificationsSettingsActivity) this.b).D0((ArrayList) this.c, (ew2) this.d);
                return;
            case 18:
                boolean[] zArr = (boolean[]) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                wu7 wu7Var = (wu7) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                wu7Var.a(0L);
                return;
            case 19:
                boolean[] zArr2 = (boolean[]) this.b;
                x01 x01Var = (x01) this.c;
                hd hdVar = (hd) this.d;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                x01Var.c(false);
                hdVar.dismiss();
                return;
            case 20:
                ((cy7) this.b).g0((TLObject) this.d, (TLRPC.TL_error) this.c);
                return;
            case 21:
                j58 j58Var = (j58) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                j58Var.z1();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        j58Var.O1(ve6.M0(R.string.AppName, null), tL_error.text);
                        return;
                    } else {
                        int intValue3 = Utilities.z(tL_error.text).intValue();
                        j58Var.O1(ve6.M0(R.string.AppName, null), ve6.a0("FloodWaitTime", null, 2131750638, intValue3 < 60 ? ve6.G(intValue3, "Seconds", new Object[0]) : ve6.G(intValue3 / 60, "Minutes", new Object[0])));
                        return;
                    }
                }
                TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject4;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j58Var.getParentActivity());
                alertDialog$Builder.a.U = ve6.a0("RestoreEmailSent", null, 2131745799, tL_auth_passwordRecovery.email_pattern);
                alertDialog$Builder.a.S = ve6.M0(2131745797, null);
                alertDialog$Builder.j(ve6.M0(2131747550, null), new xp6(j58Var, tL_auth_passwordRecovery, b2));
                Dialog showDialog = j58Var.showDialog(alertDialog$Builder.a);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    return;
                }
                return;
            case 22:
                ((ap4) this.b).b0(((TLRPC.TL_error) this.c).text, (String) this.d);
                return;
            case 23:
                b();
                return;
            case 24:
                c();
                return;
            case 25:
                p pVar = (p) this.b;
                TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo = (TLRPC.TL_payments_validatedRequestedInfo) this.c;
                cp7 cp7Var = (cp7) this.d;
                pVar.getClass();
                pVar.F0 = tL_payments_validatedRequestedInfo;
                cp7Var.run();
                pVar.I0(false);
                pVar.M0(true, false);
                return;
            case 26:
                d();
                return;
            case 27:
                e();
                return;
            case 28:
                f();
                return;
            default:
                qab qabVar = (qab) this.b;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.c;
                shc shcVar = (shc) this.d;
                for (int i19 = 0; i19 < qabVar.i.size(); i19++) {
                    a87 a87Var3 = (a87) qabVar.i.get(i19);
                    if (a87Var3 != null && (storyItem = a87Var3.l) != null && (messageMedia = storyItem.media) != null && (document = storyItem2.media.document) != null && (document2 = messageMedia.document) != null && document2.id == document.id) {
                        shcVar.a(document2);
                        return;
                    }
                }
                shcVar.a(null);
                return;
        }
    }
}
