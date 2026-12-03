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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vh7(Object obj, Object obj2, Object obj3, byte b) {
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
        pj7 pj7Var;
        boolean z2;
        pj7 pj7Var2;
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
        pj7 pj7Var3 = (pj7) this.b;
        ArrayList arrayList5 = (ArrayList) this.c;
        Runnable runnable2 = (Runnable) this.d;
        try {
            SparseArray sparseArray2 = new SparseArray();
            int size3 = pj7Var3.I.size();
            for (int i9 = 0; i9 < size3; i9++) {
                gg7 gg7Var = (gg7) pj7Var3.I.get(i9);
                sparseArray2.put(gg7Var.a, gg7Var);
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
                        int i12 = ah7.u5;
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (dialogFilter2.non_contacts) {
                        int i13 = ah7.u5;
                        i |= 2;
                    }
                    if (dialogFilter2.groups) {
                        int i14 = ah7.u5;
                        i |= 4;
                    }
                    if (dialogFilter2.broadcasts) {
                        int i15 = ah7.u5;
                        i |= 8;
                    }
                    if (dialogFilter2.bots) {
                        int i16 = ah7.u5;
                        i |= 16;
                    }
                    if (dialogFilter2.exclude_muted) {
                        int i17 = ah7.u5;
                        i |= 32;
                    }
                    if (dialogFilter2.exclude_read) {
                        int i18 = ah7.u5;
                        i2 = i | 64;
                    } else {
                        i2 = i;
                    }
                    ArrayList arrayList12 = arrayList6;
                    if (dialogFilter2.exclude_archived) {
                        int i19 = ah7.u5;
                        i2 |= 128;
                    }
                    if (dialogFilter2 instanceof TLRPC.TL_dialogFilterChatlist) {
                        int i20 = ah7.u5;
                        i2 = dialogFilter2.has_my_invites ? i2 | 1536 : i2 | 512;
                    }
                    int i21 = i10;
                    gg7 gg7Var2 = (gg7) pj7Var3.J.get(dialogFilter2.id);
                    if (gg7Var2 != null) {
                        sparseArray2.remove(dialogFilter2.id);
                        sparseArray = sparseArray2;
                        if (TextUtils.equals(gg7Var2.b, dialogFilter2.title.text) && iw6.M(gg7Var2.c, dialogFilter2.title.entities)) {
                            z4 = false;
                        } else {
                            TLRPC.TL_textWithEntities tL_textWithEntities = dialogFilter2.title;
                            gg7Var2.b = tL_textWithEntities.text;
                            gg7Var2.c = tL_textWithEntities.entities;
                            z4 = true;
                        }
                        boolean z8 = gg7Var2.n;
                        boolean z9 = z4;
                        boolean z10 = dialogFilter2.title_noanimate;
                        if (z8 != z10) {
                            gg7Var2.n = z10;
                            z9 = true;
                        }
                        int i22 = (dialogFilter2.flags & TLObject.FLAG_27) != 0 ? dialogFilter2.color : -1;
                        if (gg7Var2.m != i22) {
                            gg7Var2.m = i22;
                            z9 = true;
                        }
                        if (gg7Var2.g != i2) {
                            gg7Var2.g = i2;
                            z5 = true;
                            z9 = true;
                        } else {
                            z5 = false;
                        }
                        HashSet hashSet2 = new HashSet(gg7Var2.h);
                        hashSet2.addAll(gg7Var2.i);
                        HashSet hashSet3 = new HashSet();
                        boolean z11 = z5;
                        if (gg7Var2.j.size() != 0) {
                            ArrayList arrayList13 = new ArrayList();
                            runnable = runnable2;
                            int size5 = gg7Var2.j.size();
                            pj7Var = pj7Var3;
                            int i23 = 0;
                            boolean z12 = false;
                            while (i23 < size5) {
                                int i24 = size5;
                                try {
                                    long keyAt = gg7Var2.j.keyAt(i23);
                                    if (vh3.B(keyAt)) {
                                        z12 = true;
                                    }
                                    arrayList13.add(Long.valueOf(keyAt));
                                    i23++;
                                    size5 = i24;
                                } catch (Exception e) {
                                    e = e;
                                    pj7Var3 = pj7Var;
                                    z = true;
                                    pj7Var3.p(e, z);
                                    return;
                                }
                            }
                            if (z12) {
                                linkedHashMap = new LinkedHashMap();
                                arrayList3 = arrayList8;
                                hashMap6 = hashMap8;
                                Collections.sort(arrayList13, new fh4(gg7Var2.j, (byte) 1));
                                int size6 = arrayList13.size();
                                int i25 = 0;
                                while (i25 < size6) {
                                    Long l = (Long) arrayList13.get(i25);
                                    if (vh3.B(l.longValue())) {
                                        arrayList4 = arrayList13;
                                        linkedHashMap.put(Integer.valueOf(i25), l);
                                    } else {
                                        arrayList4 = arrayList13;
                                    }
                                    i25++;
                                    arrayList13 = arrayList4;
                                }
                                size = gg7Var2.j.size();
                                i5 = 0;
                                while (true) {
                                    longSparseIntArray = gg7Var2.j;
                                    if (i5 < size) {
                                        break;
                                    }
                                    long keyAt2 = longSparseIntArray.keyAt(i5);
                                    if (!vh3.B(keyAt2)) {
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
                                    int size7 = gg7Var2.j.size();
                                    if (linkedHashMap != null) {
                                        while (true) {
                                            Long l2 = (Long) linkedHashMap.remove(Integer.valueOf(size7));
                                            if (l2 == null) {
                                                break;
                                            }
                                            gg7Var2.j.put(l2.longValue(), size7);
                                            size7++;
                                            linkedHashMap = linkedHashMap;
                                            hashSet = hashSet;
                                        }
                                    }
                                    LinkedHashMap linkedHashMap3 = linkedHashMap;
                                    HashSet hashSet4 = hashSet;
                                    gg7Var2.j.put(valueOf2.longValue(), size7);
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
                                        gg7Var2.j.put(((Long) ((Map.Entry) it.next()).getValue()).longValue(), gg7Var2.j.size());
                                    }
                                }
                                z6 = z11;
                                z7 = z9;
                                i7 = 0;
                                while (i7 < 2) {
                                    ArrayList O1 = pj7.O1(i7 == 0 ? dialogFilter2.include_peers : dialogFilter2.exclude_peers);
                                    ArrayList arrayList14 = i7 == 0 ? gg7Var2.h : gg7Var2.i;
                                    if (i7 == 0) {
                                        ArrayList O12 = pj7.O1(dialogFilter2.pinned_peers);
                                        i8 = i7;
                                        for (int i28 = 0; i28 < O12.size(); i28++) {
                                            O1.remove(O12.get(i28));
                                        }
                                        O1.addAll(0, O12);
                                    } else {
                                        i8 = i7;
                                    }
                                    int size8 = O1.size();
                                    boolean z13 = O1.size() != arrayList14.size();
                                    if (!z13) {
                                        int i29 = 0;
                                        while (true) {
                                            if (i29 >= size8) {
                                                break;
                                            }
                                            int i30 = size8;
                                            if (!arrayList14.contains(O1.get(i29))) {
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
                                            gg7Var2.h = O1;
                                        } else {
                                            gg7Var2.i = O1;
                                        }
                                        z6 = true;
                                        z7 = true;
                                    }
                                    i7 = i8 + 1;
                                }
                                if (!hashSet3.isEmpty()) {
                                    hashMap10.put(Integer.valueOf(gg7Var2.a), hashSet3);
                                    z7 = true;
                                }
                                if (z7) {
                                    arrayList10.add(gg7Var2);
                                }
                                if (z6) {
                                    hashSet = hashSet5;
                                } else {
                                    hashSet = hashSet5;
                                    hashSet.add(Integer.valueOf(gg7Var2.a));
                                }
                                hashMap = hashMap7;
                                hashMap2 = hashMap10;
                                arrayList = arrayList3;
                                hashMap3 = hashMap6;
                            }
                        } else {
                            pj7Var = pj7Var3;
                            runnable = runnable2;
                        }
                        arrayList3 = arrayList8;
                        hashMap6 = hashMap8;
                        linkedHashMap = null;
                        size = gg7Var2.j.size();
                        i5 = 0;
                        while (true) {
                            longSparseIntArray = gg7Var2.j;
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
                        pj7Var = pj7Var3;
                        ArrayList arrayList15 = arrayList8;
                        HashMap hashMap11 = hashMap8;
                        sparseArray = sparseArray2;
                        runnable = runnable2;
                        try {
                            gg7 gg7Var3 = new gg7();
                            gg7Var3.a = dialogFilter2.id;
                            gg7Var3.g = i2;
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = dialogFilter2.title;
                            gg7Var3.b = tL_textWithEntities2.text;
                            gg7Var3.c = tL_textWithEntities2.entities;
                            gg7Var3.n = dialogFilter2.title_noanimate;
                            gg7Var3.m = (dialogFilter2.flags & TLObject.FLAG_27) != 0 ? dialogFilter2.color : -1;
                            gg7Var3.e = -1;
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
                                        if (!gg7Var3.h.contains(valueOf)) {
                                            gg7Var3.h.add(valueOf);
                                        }
                                        HashMap hashMap13 = hashMap10;
                                        int i33 = i31;
                                        z3 = true;
                                        try {
                                            gg7Var3.j.put(valueOf.longValue(), gg7Var3.j.size() + 1);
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
                                            pj7Var3 = pj7Var;
                                            pj7Var3.p(e, z);
                                            return;
                                        }
                                    }
                                }
                                int i34 = i31;
                                HashMap hashMap14 = hashMap7;
                                HashMap hashMap15 = hashMap10;
                                ArrayList<TLRPC.InputPeer> arrayList16 = i34 == 0 ? dialogFilter2.include_peers : dialogFilter2.exclude_peers;
                                ArrayList arrayList17 = i34 == 0 ? gg7Var3.h : gg7Var3.i;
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
                            arrayList10.add(gg7Var3);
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
                    pj7Var3 = pj7Var;
                    hashMap8 = hashMap3;
                    hashMap7 = hashMap;
                    i10 = i21 + 1;
                    arrayList5 = arrayList11;
                } catch (Exception e4) {
                    e = e4;
                    z2 = true;
                    z = z2;
                    pj7Var3.p(e, z);
                    return;
                }
            }
            pj7Var = pj7Var3;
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
                pj7Var2 = pj7Var;
                try {
                    H0 = new TLRPC.TL_messages_dialogs();
                } catch (Exception e5) {
                    e = e5;
                    pj7Var3 = pj7Var2;
                    z = true;
                    pj7Var3.p(e, z);
                    return;
                }
            } else {
                try {
                    pj7Var2 = pj7Var;
                } catch (Exception e6) {
                    e = e6;
                    pj7Var2 = pj7Var;
                    pj7Var3 = pj7Var2;
                    z = z2;
                    pj7Var3.p(e, z);
                    return;
                }
                try {
                    H0 = pj7Var2.H0(arrayList7, arrayList19, new ArrayList(), TextUtils.join(",", arrayList9));
                    int size11 = H0.dialogs.size();
                    for (int i36 = 0; i36 < size11; i36++) {
                        hashMap9.remove(Long.valueOf(H0.dialogs.get(i36).id));
                    }
                } catch (Exception e7) {
                    e = e7;
                    pj7Var3 = pj7Var2;
                    z = z2;
                    pj7Var3.p(e, z);
                    return;
                }
            }
            final TLRPC.TL_messages_dialogs tL_messages_dialogs = H0;
            final ArrayList arrayList20 = new ArrayList();
            if (!arrayList7.isEmpty()) {
                pj7Var2.m0(arrayList7, arrayList20, false);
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
                pj7Var2.R(TextUtils.join(str3, arrayList19), arrayList21);
                int size13 = arrayList21.size();
                for (int i38 = 0; i38 < size13; i38++) {
                    hashMap17.remove(Long.valueOf(((TLRPC.Chat) arrayList21.get(i38)).id));
                }
            }
            if (hashMap16.isEmpty() && hashMap17.isEmpty()) {
                if (hashMap9.isEmpty()) {
                    pj7Var3 = pj7Var2;
                    try {
                        pj7Var3.a1(tL_messages_dialogs, null, arrayList20, arrayList21, arrayList10, sparseArray3, arrayList18, hashMap18, hashSet, runnable3);
                        return;
                    } catch (Exception e8) {
                        e = e8;
                        z = z2;
                        pj7Var3.p(e, z);
                        return;
                    }
                }
            }
            pj7Var3 = pj7Var2;
            final ah7 messagesController = pj7Var3.getMessagesController();
            final TLRPC.TL_messages_dialogs tL_messages_dialogs2 = new TLRPC.TL_messages_dialogs();
            messagesController.getClass();
            Utilities.d.b(new Runnable() { // from class: cf7
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:41:0x015f  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    TLRPC.TL_users_getUsers tL_users_getUsers;
                    ah7 ah7Var;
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
                    ah7 ah7Var2;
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
                            ah7Var = ah7.this;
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
                            tL_users_getUsers.id.add(ah7Var.p1((TLRPC.InputPeer) entry.getValue()));
                            if (tL_users_getUsers.id.size() == 100) {
                                break;
                            } else {
                                arrayList30 = arrayList29;
                            }
                        }
                        arrayList30 = arrayList29;
                        ah7Var.O4(tL_users_getUsers, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (tL_users_getUsers != null) {
                        ah7Var.O4(tL_users_getUsers, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    TLRPC.TL_messages_getChats tL_messages_getChats = null;
                    loop2: while (true) {
                        tL_channels_getChannels = null;
                        for (Map.Entry entry2 : hashMap17.entrySet()) {
                            ah7Var2 = ah7Var;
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
                                    ah7Var = ah7Var2;
                                    tL_messages_dialogs4 = tL_messages_dialogs6;
                                    ah7Var.O4(tL_messages_getChats, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                                    tL_messages_getChats = null;
                                } else {
                                    tL_messages_dialogs3 = tL_messages_dialogs5;
                                    ah7Var = ah7Var2;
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
                                    TLRPC.Chat M0 = ah7.s1(ygc.t0).M0(Long.valueOf(inputPeer4.channel_id));
                                    if (M0 != null && M0.access_hash == 0 && M0.fromMessageId != 0 && M0.fromMessageDialogId != 0) {
                                        TLRPC.TL_inputChannelFromMessage tL_inputChannelFromMessage = new TLRPC.TL_inputChannelFromMessage();
                                        arrayList28 = arrayList24;
                                        tL_inputChannelFromMessage.channel_id = inputPeer4.channel_id;
                                        tL_inputChannelFromMessage.peer = ah7.s1(ygc.t0).j1(M0.fromMessageDialogId);
                                        tL_inputChannelFromMessage.msg_id = M0.fromMessageId;
                                        tL_inputChannel = tL_inputChannelFromMessage;
                                        arrayList31.add(tL_inputChannel);
                                        if (tL_channels_getChannels2.id.size() != 100) {
                                            break;
                                        }
                                        tL_messages_dialogs3 = tL_messages_dialogs5;
                                        ah7Var = ah7Var2;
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
                                ah7Var = ah7Var2;
                                tL_messages_dialogs4 = tL_messages_dialogs6;
                            }
                        }
                        tL_messages_dialogs3 = tL_messages_dialogs5;
                        ah7Var = ah7Var2;
                        tL_messages_dialogs4 = tL_messages_dialogs6;
                        arrayList24 = arrayList28;
                        arrayList22 = arrayList26;
                        arrayList23 = arrayList27;
                        ah7Var.O4(tL_channels_getChannels2, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (tL_messages_getChats != null) {
                        ah7Var.O4(tL_messages_getChats, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (tL_channels_getChannels != null) {
                        ah7Var.O4(tL_channels_getChannels, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    ah7 ah7Var3 = ah7Var;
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
                        ah7Var3.O4(tL_messages_getPeerDialogs, arrayList32, tL_messages_dialogs7, tL_messages_dialogs8, arrayList33, arrayList34, arrayList35, sparseArray5, arrayList36, hashMap20, hashSet7, runnable4);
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
                        ah7Var3.O4(tL_messages_getPeerDialogs, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                }
            });
        } catch (Exception e9) {
            e = e9;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x013d  */
    /* JADX WARN: Type inference failed for: r12v10, types: [qf6] */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String[] strArr;
        int i;
        TLRPC.Chat chat;
        Object obj;
        ArrayList arrayList;
        ?? r19;
        String S0;
        String str;
        int i2;
        int i3;
        qu7 qu7Var = (qu7) this.b;
        String str2 = (String) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = qu7Var.n;
        String lowerCase = str2.trim().toLowerCase();
        if (lowerCase.length() == 0) {
            pl.e3(new m27(qu7Var, new ArrayList(), new ArrayList(), new ArrayList()));
            return;
        }
        ?? r5 = 1;
        boolean z = false;
        String S02 = qf6.D0().S0(lowerCase, true, false);
        if (lowerCase.equals(S02) || S02.length() == 0) {
            S02 = null;
        }
        int i4 = (S02 != null ? 1 : 0) + 1;
        String[] strArr2 = new String[i4];
        strArr2[0] = lowerCase;
        if (S02 != null) {
            strArr2[1] = S02;
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String[] strArr3 = new String[2];
        int i5 = 0;
        while (i5 < arrayList2.size()) {
            tu7 tu7Var = (tu7) arrayList2.get(i5);
            String[] strArr4 = strArr3;
            if (vh3.B(tu7Var.d)) {
                strArr = strArr2;
                TLRPC.EncryptedChat a1 = notificationsCustomSettingsActivity.getMessagesController().a1(Integer.valueOf((int) (tu7Var.d & 4294967295L)));
                if (a1 != null) {
                    i = i5;
                    TLRPC.User X1 = notificationsCustomSettingsActivity.getMessagesController().X1(Long.valueOf(a1.user_id));
                    if (X1 != null) {
                        strArr4[z ? 1 : 0] = jx2.m(z ? 1 : 0, X1.first_name, X1.last_name);
                        strArr4[r5 == true ? 1 : 0] = mhc.p(X1);
                    }
                } else {
                    i = i5;
                }
            } else {
                strArr = strArr2;
                i = i5;
                if (vh3.D(tu7Var.d)) {
                    TLRPC.User X12 = notificationsCustomSettingsActivity.getMessagesController().X1(Long.valueOf(tu7Var.d));
                    if (X12 != null && !X12.deleted) {
                        strArr4[z ? 1 : 0] = jx2.m(z ? 1 : 0, X12.first_name, X12.last_name);
                        strArr4[r5 == true ? 1 : 0] = mhc.p(X12);
                        chat = X12;
                        obj = chat;
                        String str3 = strArr4[z ? 1 : 0];
                        strArr4[z ? 1 : 0] = str3.toLowerCase();
                        S0 = qf6.D0().S0(strArr4[z ? 1 : 0], r5, z);
                        str = strArr4[z ? 1 : 0];
                        if (str != null && str.equals(S0)) {
                            S0 = null;
                        }
                        i2 = z ? 1 : 0;
                        int i6 = i2;
                        r5 = r5;
                        while (i2 < i4) {
                            r19 = z ? 1 : 0;
                            String str4 = strArr[i2];
                            int i7 = r5 == true ? 1 : 0;
                            String str5 = strArr4[r19];
                            arrayList = arrayList2;
                            if ((str5 == null || !(str5.startsWith(str4) || ep9.s(" ", str4, strArr4[r19]))) && (S0 == null || !(S0.startsWith(str4) || ep9.s(" ", str4, S0)))) {
                                String str6 = strArr4[i7];
                                i3 = (str6 == null || !str6.startsWith(str4)) ? i6 : 2;
                            } else {
                                i3 = i7;
                            }
                            r5 = i7;
                            if (i3 != 0) {
                                if (i3 == r5) {
                                    arrayList5.add(pl.s0(str3, null, str4));
                                } else {
                                    arrayList5.add(pl.s0("@" + strArr4[r5 == true ? 1 : 0], null, "@" + str4));
                                }
                                arrayList4.add(tu7Var);
                                if (obj != null) {
                                    arrayList3.add(obj);
                                }
                                i5 = i + 1;
                                strArr3 = strArr4;
                                strArr2 = strArr;
                                z = r19;
                                arrayList2 = arrayList;
                                r5 = r5;
                            } else {
                                i2++;
                                i6 = i3;
                                z = r19;
                                arrayList2 = arrayList;
                                r5 = r5;
                            }
                        }
                    }
                } else {
                    TLRPC.Chat M0 = notificationsCustomSettingsActivity.getMessagesController().M0(Long.valueOf(-tu7Var.d));
                    if (M0 != null) {
                        if (!M0.left && !M0.kicked && M0.migrated_to == null) {
                            strArr4[z ? 1 : 0] = M0.title;
                            strArr4[r5 == true ? 1 : 0] = oe2.K(M0, z);
                            chat = M0;
                            obj = chat;
                            String str32 = strArr4[z ? 1 : 0];
                            strArr4[z ? 1 : 0] = str32.toLowerCase();
                            S0 = qf6.D0().S0(strArr4[z ? 1 : 0], r5, z);
                            str = strArr4[z ? 1 : 0];
                            if (str != null) {
                                S0 = null;
                            }
                            i2 = z ? 1 : 0;
                            int i62 = i2;
                            r5 = r5;
                            while (i2 < i4) {
                            }
                        }
                    }
                }
                arrayList = arrayList2;
                r19 = z;
                i5 = i + 1;
                strArr3 = strArr4;
                strArr2 = strArr;
                z = r19;
                arrayList2 = arrayList;
                r5 = r5;
            }
            obj = null;
            String str322 = strArr4[z ? 1 : 0];
            strArr4[z ? 1 : 0] = str322.toLowerCase();
            S0 = qf6.D0().S0(strArr4[z ? 1 : 0], r5, z);
            str = strArr4[z ? 1 : 0];
            if (str != null) {
            }
            i2 = z ? 1 : 0;
            int i622 = i2;
            r5 = r5;
            while (i2 < i4) {
            }
            arrayList = arrayList2;
            r19 = z;
            i5 = i + 1;
            strArr3 = strArr4;
            strArr2 = strArr;
            z = r19;
            arrayList2 = arrayList;
            r5 = r5;
        }
        pl.e3(new m27(qu7Var, arrayList4, arrayList5, arrayList3));
    }

    private final void c() {
        ((NotificationsSettingsActivity) this.b).E0((ArrayList) this.c, (yw2) this.d);
    }

    private final void d() {
        boolean[] zArr = (boolean[]) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        nv7 nv7Var = (nv7) this.d;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            runnable.run();
        }
        nv7Var.a(0L);
    }

    private final void e() {
        boolean[] zArr = (boolean[]) this.b;
        k11 k11Var = (k11) this.c;
        qd qdVar = (qd) this.d;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        k11Var.c(false);
        qdVar.dismiss();
    }

    private final void f() {
        ((ty7) this.b).h0((TLObject) this.d, (TLRPC.TL_error) this.c);
    }

    private final void g() {
        b68 b68Var = (b68) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        b68Var.A1();
        if (tL_error != null) {
            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                b68Var.P1(qf6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                b68Var.P1(qf6.M0(R.string.AppName, null), qf6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? qf6.G(intValue, "Seconds", new Object[0]) : qf6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b68Var.getParentActivity());
        String a0 = qf6.a0("RestoreEmailSent", null, 2131745791, tL_auth_passwordRecovery.email_pattern);
        qd qdVar = alertDialog$Builder.a;
        qdVar.U = a0;
        qdVar.S = qf6.M0(2131745789, null);
        alertDialog$Builder.j(qf6.M0(2131747545, null), new rq6(b68Var, tL_auth_passwordRecovery, (byte) 15));
        Dialog showDialog = b68Var.showDialog(qdVar);
        if (showDialog != null) {
            showDialog.setCanceledOnTouchOutside(false);
            showDialog.setCancelable(false);
        }
    }

    private final void h() {
        up4 up4Var = (up4) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        up4Var.b0(tL_error.text, (String) this.d);
    }

    private final void i() {
        int i;
        q58 q58Var = (q58) this.b;
        byte[] bArr = (byte[]) this.c;
        String str = (String) this.d;
        SecureRandom secureRandom = Utilities.b;
        b68 b68Var = q58Var.e;
        secureRandom.setSeed(b68Var.K.secure_random);
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        TL_account.Password password = b68Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = ox9.d(bArr, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        byte[] j1 = b68.j1();
        b68Var.d1 = j1;
        b68Var.c1 = Utilities.g(Utilities.o(32L, j1));
        TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = b68Var.K.new_secure_algo;
        byte b = 0;
        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
            byte[] m = Utilities.m(pl.i1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
            b68Var.f1 = m;
            byte[] bArr2 = new byte[32];
            System.arraycopy(m, 0, bArr2, 0, 32);
            byte[] bArr3 = new byte[16];
            System.arraycopy(b68Var.f1, 32, bArr3, 0, 16);
            byte[] bArr4 = b68Var.d1;
            Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
            updatepasswordsettings.new_settings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
            TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
            TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordinputsettings.new_secure_settings;
            tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
            tL_secureSecretSettings.secure_secret = b68Var.d1;
            tL_secureSecretSettings.secure_secret_id = b68Var.c1;
            passwordinputsettings.flags |= 4;
        }
        i = ((e) b68Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(updatepasswordsettings, new n58(q58Var, b));
    }

    private final void j() {
        int i;
        int i2;
        int i3;
        x58 x58Var = (x58) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TL_account.verifyPhone verifyphone = (TL_account.verifyPhone) this.d;
        int i4 = x58Var.M;
        b68 b68Var = x58Var.R;
        b68Var.A1();
        x58Var.K = false;
        if (tL_error == null) {
            x58Var.r();
            x58Var.q();
            b68Var.C1.c(b68Var.F, (String) b68Var.t1.get("phone"), null, null, null, null, null, null, null, null, new r48(b68Var, (byte) 6), null);
            return;
        }
        x58Var.L = tL_error.text;
        if ((i4 == 3 && ((i3 = x58Var.N) == 4 || i3 == 2)) || ((i4 == 2 && ((i = x58Var.N) == 4 || i == 3)) || (i4 == 4 && x58Var.N == 2))) {
            x58Var.p();
        }
        if (i4 == 2) {
            pl.A3(true);
            es7.e().a(x58Var, es7.j4);
        } else if (i4 == 3) {
            pl.z3(true);
            es7.e().a(x58Var, es7.k4);
        }
        x58Var.J = true;
        if (i4 != 3) {
            i2 = ((e) b68Var).currentAccount;
            rj.c0(i2, tL_error, b68Var, verifyphone, new Object[0]);
        }
        b68Var.Q1(true, false);
        if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                x58Var.c(true);
                b68Var.N1(null, 0, true);
                return;
            }
            return;
        }
        int i5 = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = x58Var.d;
            if (i5 >= editTextBoldCursorArr.length) {
                editTextBoldCursorArr[0].requestFocus();
                return;
            } else {
                editTextBoldCursorArr[i5].setText("");
                i5++;
            }
        }
    }

    private final void k() {
        p pVar = (p) this.b;
        TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo = (TLRPC.TL_payments_validatedRequestedInfo) this.c;
        sp7 sp7Var = (sp7) this.d;
        pVar.getClass();
        pVar.F0 = tL_payments_validatedRequestedInfo;
        sp7Var.run();
        pVar.J0(false);
        pVar.N0(true, false);
    }

    private final void l() {
        ((p) this.b).m0((TL_account.Password) this.c, (byte[]) this.d);
    }

    private final void m() {
        ((p) this.b).u0((TLRPC.TL_error) this.c, (TLRPC.TL_payments_sendPaymentForm) this.d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:325:0x073c, code lost:
    
        if (r3 != 0) goto L273;
     */
    /* JADX WARN: Removed duplicated region for block: B:178:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0795  */
    /* JADX WARN: Removed duplicated region for block: B:337:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:341:0x079c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        Exception e;
        bm6 bm6Var;
        SQLitePreparedStatement sQLitePreparedStatement;
        int currentTime;
        int i;
        SQLitePreparedStatement executeFast;
        int i2;
        SQLiteCursor sQLiteCursor2;
        NativeByteBuffer byteBufferValue;
        NativeByteBuffer nativeByteBuffer;
        SQLitePreparedStatement sQLitePreparedStatement2;
        NativeByteBuffer nativeByteBuffer2;
        TL_ephemeral.EphemeralMessage W;
        int i3;
        TLRPC.TL_availableReaction tL_availableReaction;
        TLRPC.TL_availableReaction tL_availableReaction2;
        em emVar;
        byte b = 7;
        NativeByteBuffer nativeByteBuffer3 = null;
        r8 = null;
        TLRPC.User user = null;
        r8 = null;
        r8 = null;
        NativeByteBuffer nativeByteBuffer4 = null;
        nativeByteBuffer3 = null;
        nativeByteBuffer3 = null;
        nativeByteBuffer3 = null;
        int i4 = 0;
        byte b2 = 2;
        switch (this.a) {
            case 0:
                pj7 pj7Var = (pj7) this.b;
                bm6 bm6Var2 = (bm6) this.c;
                bm6 bm6Var3 = (bm6) this.d;
                if (bm6Var2 != null) {
                    try {
                        int m = bm6Var2.m();
                        for (int i5 = 0; i5 < m; i5++) {
                            SQLiteDatabase sQLiteDatabase = pj7Var.b;
                            Locale locale = Locale.US;
                            sQLiteDatabase.executeFast("DELETE FROM enc_tasks_v4 WHERE mid IN(" + TextUtils.join(",", (Iterable) bm6Var2.n(i5)) + ") AND uid = " + bm6Var2.j(i5) + " AND media = 0").stepThis().dispose();
                        }
                    } catch (Exception e2) {
                        e = e2;
                        sQLiteCursor = null;
                        try {
                            pj7Var.p(e, true);
                            if (sQLiteCursor == null) {
                                sQLiteCursor.dispose();
                                return;
                            }
                            return;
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
                if (bm6Var3 != null) {
                    int m2 = bm6Var3.m();
                    for (int i6 = 0; i6 < m2; i6++) {
                        SQLiteDatabase sQLiteDatabase2 = pj7Var.b;
                        Locale locale2 = Locale.US;
                        sQLiteDatabase2.executeFast("DELETE FROM enc_tasks_v4 WHERE mid IN(" + TextUtils.join(",", (Iterable) bm6Var3.n(i6)) + ") AND uid = " + bm6Var3.j(i6) + " AND media = 1").stepThis().dispose();
                    }
                }
                SQLiteCursor queryFinalized = pj7Var.b.queryFinalized("SELECT mid, date, media, uid FROM enc_tasks_v4 WHERE date = (SELECT min(date) FROM enc_tasks_v4)", new Object[0]);
                int i7 = 0;
                bm6 bm6Var4 = null;
                bm6 bm6Var5 = null;
                while (queryFinalized.next()) {
                    try {
                        int intValue = queryFinalized.intValue(0);
                        i7 = queryFinalized.intValue(1);
                        int intValue2 = queryFinalized.intValue(2);
                        long longValue = queryFinalized.longValue(3);
                        if (intValue2 == -1) {
                            if (intValue > 0) {
                                if (bm6Var5 == null) {
                                    bm6Var5 = new bm6();
                                }
                                bm6Var = bm6Var5;
                            }
                            if (bm6Var4 == null) {
                                bm6Var4 = new bm6();
                            }
                            bm6Var = bm6Var5;
                            bm6Var5 = bm6Var4;
                        }
                        ArrayList arrayList = (ArrayList) bm6Var5.f(longValue);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            bm6Var5.k(longValue, arrayList);
                        }
                        arrayList.add(Integer.valueOf(intValue));
                        bm6Var5 = bm6Var;
                    } catch (Exception e3) {
                        e = e3;
                        sQLiteCursor = queryFinalized;
                        pj7Var.p(e, true);
                        if (sQLiteCursor == null) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteCursor = queryFinalized;
                        if (sQLiteCursor != null) {
                        }
                        throw th;
                    }
                }
                queryFinalized.dispose();
                ah7 messagesController = pj7Var.getMessagesController();
                messagesController.getClass();
                Utilities.d.b(new w76((Object) messagesController, (Object) bm6Var4, (Object) bm6Var5, i7, (byte) 10));
                return;
            case 1:
                pj7 pj7Var2 = (pj7) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    if (str.length() != 0) {
                        SQLiteDatabase sQLiteDatabase3 = pj7Var2.b;
                        Locale locale3 = Locale.US;
                        sQLiteDatabase3.executeFast("UPDATE user_phones_v7 SET deleted = 0 WHERE sphone IN(" + str + ")").stepThis().dispose();
                    }
                    if (str2.length() != 0) {
                        SQLiteDatabase sQLiteDatabase4 = pj7Var2.b;
                        Locale locale4 = Locale.US;
                        sQLiteDatabase4.executeFast("UPDATE user_phones_v7 SET deleted = 1 WHERE sphone IN(" + str2 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e4) {
                    pj7Var2.p(e4, true);
                    return;
                }
            case 2:
                pj7 pj7Var3 = (pj7) this.b;
                TLObject tLObject = (TLObject) this.c;
                String str3 = (String) this.d;
                try {
                    currentTime = pj7Var3.getConnectionsManager().getCurrentTime();
                } catch (Exception e5) {
                    e = e5;
                    sQLitePreparedStatement = null;
                } catch (Throwable th4) {
                    th = th4;
                    sQLitePreparedStatement = null;
                }
                try {
                    if (!(tLObject instanceof TLRPC.TL_messages_botCallbackAnswer)) {
                        if (tLObject instanceof TLRPC.TL_messages_botResults) {
                            i = ((TLRPC.TL_messages_botResults) tLObject).cache_time;
                        }
                        executeFast = pj7Var3.b.executeFast("REPLACE INTO botcache VALUES(?, ?, ?)");
                        NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(tLObject.getObjectSize());
                        tLObject.serializeToStream(nativeByteBuffer5);
                        executeFast.bindString(1, str3);
                        executeFast.bindInteger(2, currentTime);
                        executeFast.bindByteBuffer(3, nativeByteBuffer5);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer5.reuse();
                        return;
                    }
                    i = ((TLRPC.TL_messages_botCallbackAnswer) tLObject).cache_time;
                    NativeByteBuffer nativeByteBuffer52 = new NativeByteBuffer(tLObject.getObjectSize());
                    tLObject.serializeToStream(nativeByteBuffer52);
                    executeFast.bindString(1, str3);
                    executeFast.bindInteger(2, currentTime);
                    executeFast.bindByteBuffer(3, nativeByteBuffer52);
                    executeFast.step();
                    executeFast.dispose();
                    nativeByteBuffer52.reuse();
                    return;
                } catch (Exception e6) {
                    e = e6;
                    sQLitePreparedStatement = executeFast;
                    try {
                        pj7Var3.p(e, true);
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                            return;
                        }
                        return;
                    } catch (Throwable th5) {
                        th = th5;
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    sQLitePreparedStatement = executeFast;
                    if (sQLitePreparedStatement != null) {
                    }
                    throw th;
                }
                currentTime += i;
                executeFast = pj7Var3.b.executeFast("REPLACE INTO botcache VALUES(?, ?, ?)");
            case 3:
                ((pj7) this.b).getNotificationCenter().k(50, Long.valueOf(u87.B0(((u87) this.c).k)), (ArrayList) this.d);
                return;
            case 4:
                pj7 pj7Var4 = (pj7) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                sp1 sp1Var = (sp1) this.d;
                long e7 = pj7Var4.getUserConfig().e();
                int size = arrayList2.size();
                while (i2 < size) {
                    int i8 = i2 + 1;
                    u87 u87Var = (u87) arrayList2.get(i2);
                    if (!u87Var.r1 && !u87.b4(u87Var.k)) {
                        try {
                            sQLiteCursor2 = pj7Var4.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = ? AND mid = ?", Long.valueOf(u87.B0(u87Var.k)), Integer.valueOf(u87Var.f1()));
                            try {
                                try {
                                    if (sQLiteCursor2.next() && (byteBufferValue = sQLiteCursor2.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                        TLdeserialize.readAttachPath(byteBufferValue, e7);
                                        byteBufferValue.reuse();
                                        u87Var.k.attachPath = TLdeserialize.attachPath;
                                        u87Var.K(true);
                                    }
                                } catch (Exception e8) {
                                    e = e8;
                                    ve4.g(e, true);
                                    i2 = sQLiteCursor2 == null ? i8 : 0;
                                    sQLiteCursor2.dispose();
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                }
                                throw th;
                            }
                        } catch (Exception e9) {
                            e = e9;
                            sQLiteCursor2 = null;
                        } catch (Throwable th8) {
                            th = th8;
                            sQLiteCursor2 = null;
                        }
                        sQLiteCursor2.dispose();
                    }
                }
                pl.e3(sp1Var);
                return;
            case 5:
                pj7 pj7Var5 = (pj7) this.b;
                TL_feed.FeedPosition feedPosition = (TL_feed.FeedPosition) this.c;
                TL_feed.FeedPosition feedPosition2 = (TL_feed.FeedPosition) this.d;
                try {
                    sQLitePreparedStatement2 = pj7Var5.b.executeFast("REPLACE INTO news_feed_state VALUES(?, ?, ?, ?)");
                    try {
                        sQLitePreparedStatement2.requery();
                        sQLitePreparedStatement2.bindInteger(1, 1);
                        if (feedPosition == null || feedPosition.peer == null) {
                            sQLitePreparedStatement2.bindNull(2);
                            nativeByteBuffer2 = null;
                        } else {
                            nativeByteBuffer2 = new NativeByteBuffer(feedPosition.getObjectSize());
                            try {
                                feedPosition.serializeToStream(nativeByteBuffer2);
                                sQLitePreparedStatement2.bindByteBuffer(2, nativeByteBuffer2);
                            } catch (Exception e10) {
                                e = e10;
                                nativeByteBuffer = nativeByteBuffer4;
                                nativeByteBuffer3 = nativeByteBuffer2;
                                try {
                                    pj7Var5.p(e, true);
                                    if (nativeByteBuffer3 != null) {
                                        nativeByteBuffer3.reuse();
                                    }
                                    if (nativeByteBuffer != null) {
                                        nativeByteBuffer.reuse();
                                    }
                                    if (sQLitePreparedStatement2 == null) {
                                        return;
                                    }
                                    sQLitePreparedStatement2.dispose();
                                    return;
                                } catch (Throwable th9) {
                                    th = th9;
                                    if (nativeByteBuffer3 != null) {
                                        nativeByteBuffer3.reuse();
                                    }
                                    if (nativeByteBuffer != null) {
                                        nativeByteBuffer.reuse();
                                    }
                                    if (sQLitePreparedStatement2 != null) {
                                        sQLitePreparedStatement2.dispose();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                nativeByteBuffer = nativeByteBuffer4;
                                nativeByteBuffer3 = nativeByteBuffer2;
                                if (nativeByteBuffer3 != null) {
                                }
                                if (nativeByteBuffer != null) {
                                }
                                if (sQLitePreparedStatement2 != null) {
                                }
                                throw th;
                            }
                        }
                        if (feedPosition2 == null || feedPosition2.peer == null) {
                            sQLitePreparedStatement2.bindNull(3);
                        } else {
                            nativeByteBuffer = new NativeByteBuffer(feedPosition2.getObjectSize());
                            try {
                                feedPosition2.serializeToStream(nativeByteBuffer);
                                sQLitePreparedStatement2.bindByteBuffer(3, nativeByteBuffer);
                                nativeByteBuffer4 = nativeByteBuffer;
                            } catch (Exception e11) {
                                e = e11;
                                nativeByteBuffer3 = nativeByteBuffer2;
                                pj7Var5.p(e, true);
                                if (nativeByteBuffer3 != null) {
                                }
                                if (nativeByteBuffer != null) {
                                }
                                if (sQLitePreparedStatement2 == null) {
                                }
                                sQLitePreparedStatement2.dispose();
                                return;
                            } catch (Throwable th11) {
                                th = th11;
                                nativeByteBuffer3 = nativeByteBuffer2;
                                if (nativeByteBuffer3 != null) {
                                }
                                if (nativeByteBuffer != null) {
                                }
                                if (sQLitePreparedStatement2 != null) {
                                }
                                throw th;
                            }
                        }
                        sQLitePreparedStatement2.bindLong(4, System.currentTimeMillis());
                        sQLitePreparedStatement2.step();
                        if (nativeByteBuffer2 != null) {
                            nativeByteBuffer2.reuse();
                        }
                        if (nativeByteBuffer4 != null) {
                            nativeByteBuffer4.reuse();
                        }
                    } catch (Exception e12) {
                        e = e12;
                        nativeByteBuffer = null;
                    } catch (Throwable th12) {
                        th = th12;
                        nativeByteBuffer = null;
                    }
                } catch (Exception e13) {
                    e = e13;
                    nativeByteBuffer = null;
                    sQLitePreparedStatement2 = null;
                } catch (Throwable th13) {
                    th = th13;
                    nativeByteBuffer = null;
                    sQLitePreparedStatement2 = null;
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 6:
                a();
                return;
            case 7:
                pj7 pj7Var6 = (pj7) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ob7 ob7Var = (ob7) this.d;
                pj7Var6.getClass();
                int size2 = arrayList3.size();
                while (i4 < size2) {
                    Object obj = arrayList3.get(i4);
                    i4++;
                    TL_ephemeral.EphemeralMessage ephemeralMessage = (TL_ephemeral.EphemeralMessage) obj;
                    if (ephemeralMessage.top_msg_id == 0 && (W = pj7Var6.W(ephemeralMessage.id, vh3.n(ephemeralMessage.peer_id))) != null && (i3 = W.top_msg_id) != 0) {
                        ephemeralMessage.top_msg_id = i3;
                        TLRPC.MessageReplyHeader messageReplyHeader = ephemeralMessage.reply_to;
                        if (messageReplyHeader != null) {
                            messageReplyHeader.forum_topic = true;
                        }
                        ephemeralMessage.flags |= 2;
                    }
                }
                pj7Var6.i1(arrayList3, true);
                ob7Var.run();
                return;
            case 8:
                pl.e3(new sp7((v65) this.d, pj7.a0(((up7) this.b).a).i0(((TLRPC.TL_contact) this.c).user_id), b2));
                return;
            case 9:
                up7 up7Var = (up7) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                v65 v65Var = (v65) this.d;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    ah7.s1(up7Var.a).k4(tL_contacts_resolvedPeer.users, false);
                    ah7.s1(up7Var.a).d4(tL_contacts_resolvedPeer.chats, false);
                    long n = vh3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        user = ah7.s1(up7Var.a).X1(Long.valueOf(n));
                    }
                }
                v65Var.a(user);
                return;
            case 10:
                xq7 xq7Var = (xq7) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = (TL_feed.TL_feed_setInterestCategories) this.d;
                HashSet hashSet = xq7Var.e;
                uq7[] uq7VarArr = xq7Var.b;
                if (xq7Var.h) {
                    return;
                }
                xq7Var.f = false;
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    hashSet.clear();
                    hashSet.addAll(tL_feed_setInterestCategories.category_ids);
                    xq7Var.s = true;
                    for (int size3 = uq7VarArr[0].a.size() - 1; size3 >= 0; size3--) {
                        if (uq7VarArr[0].a.get(size3) instanceof TL_feed.TL_feedItemInterestCategories) {
                            uq7VarArr[0].a.remove(size3);
                        }
                    }
                    xq7.r1(uq7VarArr[0]);
                    u31 Q = c41.b0(xq7Var).Q(R.raw.contact_check, 36, qf6.M0(2131747976, null));
                    y21 y21Var = Q.e;
                    Q.l = true;
                    y21Var.pillStyle = true;
                    y21Var.f();
                    if (y21Var instanceof b31) {
                        int themedColor = xq7Var.getThemedColor(wtb.yj);
                        ((b31) y21Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
                    }
                    Q.j();
                } else {
                    zzb.x(null, 2131747977, c41.b0(xq7Var), null);
                }
                xq7Var.s1(true);
                return;
            case 11:
                xq7 xq7Var2 = (xq7) this.b;
                uq7 uq7Var = (uq7) this.c;
                u87 u87Var2 = (u87) this.d;
                if (xq7Var2.h || !uq7Var.a.remove(u87Var2)) {
                    return;
                }
                uq7Var.c.remove(u87Var2);
                xq7.r1(uq7Var);
                return;
            case 12:
                gr7 gr7Var = (gr7) this.b;
                wz9 wz9Var = (wz9) this.c;
                TLRPC.User user2 = (TLRPC.User) this.d;
                wz9Var.dismiss();
                gr7Var.a.presentFragment(ProfileActivity.Q2(user2.id));
                return;
            case 13:
                gr7 gr7Var2 = (gr7) this.b;
                dy5 dy5Var = (dy5) this.c;
                String str4 = (String) this.d;
                dy5Var.v();
                xq7 xq7Var3 = gr7Var2.a;
                up7 up7Var2 = new up7(xq7Var3, xq7Var3.getParentActivity());
                up7Var2.C0(str4, false);
                up7Var2.show();
                return;
            case 14:
                gr7 gr7Var3 = (gr7) this.b;
                String str5 = (String) this.c;
                jx2 jx2Var = (jx2) this.d;
                xq7 xq7Var4 = gr7Var3.a;
                if (xq7Var4.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str5, null));
                        intent.putExtra("sms_body", jx2Var.s(1));
                        xq7Var4.getParentActivity().startActivityForResult(intent, 500);
                        return;
                    } catch (Exception e14) {
                        ve4.g(e14, true);
                        return;
                    }
                }
                return;
            case 15:
                ((gr7) this.b).c((u87) this.c, (CharacterStyle) this.d);
                return;
            case 16:
                pl.e3(new sp7((h85) this.d, ((gr7) this.b).a.getMessagesStorage().i0(((TLRPC.TL_contact) this.c).user_id), b));
                return;
            case 17:
                b();
                return;
            case 18:
                c();
                return;
            case 19:
                d();
                return;
            case 20:
                e();
                return;
            case 21:
                f();
                return;
            case 22:
                g();
                return;
            case 23:
                h();
                return;
            case 24:
                i();
                return;
            case 25:
                j();
                return;
            case 26:
                k();
                return;
            case 27:
                l();
                return;
            case 28:
                m();
                return;
            default:
                sa8 sa8Var = (sa8) this.b;
                ga9 ga9Var = (ga9) this.c;
                View view = (View) this.d;
                ob8 ob8Var = sa8Var.a;
                ob8Var.o3 = true;
                nb8 nb8Var = ob8Var.I1;
                ImageReceiver imageReceiver = ob8Var.f3;
                boolean[] zArr = {false};
                bcb bcbVar = ob8Var.y0;
                bcbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new dl(bcbVar, (byte) 2)).setDuration(150L).start();
                int M = pl.M(8.0f);
                bcb bcbVar2 = new bcb(ob8Var.getContext(), ob8Var.r1);
                ob8Var.y0 = bcbVar2;
                bcbVar2.setPadding(M, M, M, M);
                ob8Var.x0.addView(ob8Var.y0, sye.e(40, 40, 3));
                em emVar2 = ob8Var.i3;
                if (emVar2 != null) {
                    emVar2.o(ob8Var);
                    ob8Var.i3 = null;
                }
                gm gmVar = ob8Var.g3;
                if (gmVar != null) {
                    gmVar.d(ob8Var);
                    ob8Var.g3 = null;
                }
                ob8Var.j3 = false;
                if (ga9Var.g != 0) {
                    ob8Var.j3 = true;
                    em emVar3 = new em(2, ob8Var.w2, ga9Var.g);
                    ob8Var.i3 = emVar3;
                    emVar3.b(ob8Var);
                } else if (ga9Var.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) iw6.d0(ob8Var.w2).r.get(ga9Var.f)) != null) {
                    ob8Var.h3.Y(null, null, er5.b(tL_availableReaction.select_animation), "60_60", null, null, null, 0L, null, null, 0);
                    imageReceiver.d0(er5.b(tL_availableReaction.around_animation), ca9.a(), null, null, null, 0);
                    if (imageReceiver.y() != null) {
                        imageReceiver.y().J(0, false, true);
                    }
                }
                ob8Var.y0.setReaction(ga9Var);
                if (ob8Var.x1) {
                    TL_stories.StoryItem storyItem = nb8Var.a;
                    if (storyItem.sent_reaction == null) {
                        if (storyItem.views == null) {
                            storyItem.views = new TL_stories.TL_storyViews();
                        }
                        TL_stories.StoryItem storyItem2 = nb8Var.a;
                        TL_stories.StoryViews storyViews = storyItem2.views;
                        storyViews.reactions_count++;
                        ja9.b(null, storyItem2.sent_reaction, storyViews);
                        ob8Var.k1(true);
                    }
                }
                if (ga9Var.g != 0 && (emVar = ob8Var.y0.f) != null) {
                    gm a = gm.a(emVar, false, true);
                    ob8Var.g3 = a;
                    a.f(ob8Var);
                }
                ob8Var.M1.i0(ob8Var.v1, nb8Var.a, ga9Var);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                int[] iArr2 = new int[2];
                ob8Var.getLocationInWindow(iArr2);
                ob8Var.q3 = iArr[0] - iArr2[0];
                ob8Var.r3 = iArr[1] - iArr2[1];
                ob8Var.s3 = view.getMeasuredHeight();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ob8Var.p3 = 0.0f;
                ob8Var.invalidate();
                bcb bcbVar3 = ob8Var.y0;
                bcbVar3.setAllowDrawReaction(false);
                ImageReceiver imageReceiver2 = bcbVar3.e;
                if (ga9Var.g == 0 && (tL_availableReaction2 = (TLRPC.TL_availableReaction) iw6.d0(ygc.t0).r.get(ga9Var.f)) != null) {
                    imageReceiver2.d0(er5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                    imageReceiver2.M(0);
                }
                ofFloat.addUpdateListener(new vk(sa8Var, ofFloat, zArr, (byte) 4));
                ofFloat.addListener(new i8(sa8Var, zArr, bcbVar3, (byte) 10));
                ofFloat.setDuration(220L);
                ofFloat.start();
                ob8Var.Y0(false);
                return;
        }
    }
}
