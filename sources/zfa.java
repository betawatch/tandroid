// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class zfa implements Runnable {
    public final /* synthetic */ byte a = 7;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ zfa(ii2 ii2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, k2d k2dVar) {
        this.b = ii2Var;
        this.c = tL_error;
        this.d = tLObject;
        this.n = iArr;
        this.h = arrayList;
        this.e = z;
        this.f = k2dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v62 */
    /* JADX WARN: Type inference failed for: r3v63 */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        boolean z;
        oha ohaVar;
        ?? r3;
        String str;
        int i2;
        oha ohaVar2;
        boolean z2;
        TLRPC.Message message;
        char c;
        sp6 sp6Var;
        int i3;
        final dc7 dc7Var;
        TLRPC.Message message2;
        ArrayList arrayList;
        final SparseArray sparseArray;
        ArrayList arrayList2;
        TLRPC.Message message3;
        boolean z3;
        oha ohaVar3;
        sp6 sp6Var2;
        ArrayList arrayList3;
        ArrayList<rvc> arrayList4;
        int i4;
        String O1;
        int i5;
        TLRPC.MessageReplyHeader messageReplyHeader;
        sp6 sp6Var3;
        SparseArray sparseArray2;
        sp6 sp6Var4;
        byte b;
        ArrayList arrayList5;
        int i6;
        int i7 = 1;
        switch (this.a) {
            case 0:
                oha ohaVar4 = (oha) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z4 = this.e;
                ArrayList arrayList6 = (ArrayList) this.h;
                ArrayList arrayList7 = (ArrayList) this.n;
                TLMethod tLMethod = (TLMethod) this.f;
                if (tL_error == null) {
                    SparseArray sparseArray3 = new SparseArray();
                    sp6 sp6Var5 = new sp6();
                    y1d y1dVar = (y1d) tLObject;
                    ArrayList<rvc> arrayList8 = y1dVar.updates;
                    ArrayList arrayList9 = new ArrayList();
                    final boolean z5 = z4 ? 1 : 0;
                    int i8 = 0;
                    i = 2;
                    sp6 sp6Var6 = null;
                    boolean z6 = z4;
                    oha ohaVar5 = ohaVar4;
                    while (i8 < arrayList8.size()) {
                        rvc rvcVar = arrayList8.get(i8);
                        if (rvcVar instanceof nyc) {
                            nyc nycVar = (nyc) rvcVar;
                            sp6Var5.k(nycVar.random_id, Integer.valueOf(nycVar.id));
                            arrayList8.remove(i8);
                            i8--;
                            z3 = z6;
                            sp6Var2 = sp6Var5;
                            arrayList4 = arrayList8;
                            ohaVar3 = ohaVar5;
                            i5 = 1;
                            arrayList3 = arrayList9;
                        } else {
                            oha ohaVar6 = ohaVar5;
                            if (rvcVar instanceof zyc) {
                                zyc zycVar = (zyc) rvcVar;
                                TLRPC.Message message4 = zycVar.message;
                                sparseArray3.put(message4.id, message4);
                                z3 = z6;
                                Utilities.d.b(new gfa(ohaVar6, zycVar, (byte) 1));
                                arrayList8.remove(i8);
                                i8--;
                                sp6 sp6Var7 = sp6Var5;
                                ohaVar3 = ohaVar6;
                                sp6Var2 = sp6Var7;
                                arrayList4 = arrayList8;
                                arrayList3 = arrayList9;
                            } else {
                                z3 = z6;
                                if (rvcVar instanceof yyc) {
                                    yyc yycVar = (yyc) rvcVar;
                                    TLRPC.TL_message b2 = v74.b(yycVar.message);
                                    sparseArray3.put(b2.id, b2);
                                    arrayList9.add(yycVar.message);
                                    arrayList8.remove(i8);
                                    i8--;
                                    sp6 sp6Var8 = sp6Var5;
                                    ohaVar3 = ohaVar6;
                                    sp6Var2 = sp6Var8;
                                    arrayList4 = arrayList8;
                                    arrayList3 = arrayList9;
                                } else if (rvcVar instanceof wyc) {
                                    wyc wycVar = (wyc) rvcVar;
                                    ArrayList arrayList10 = arrayList9;
                                    sp6 sp6Var9 = sp6Var6;
                                    long W1 = mk7.W1(wycVar);
                                    mk7 messagesController = ohaVar6.getMessagesController();
                                    arrayList3 = arrayList10;
                                    bxb O0 = messagesController.O0(Long.valueOf(W1));
                                    if (!(O0 == null || O0.megagroup) || (messageReplyHeader = wycVar.message.reply_to) == null || (messageReplyHeader.reply_to_top_id == 0 && messageReplyHeader.reply_to_msg_id == 0)) {
                                        sp6Var3 = sp6Var5;
                                        b = 1;
                                        sp6Var4 = sp6Var9;
                                    } else {
                                        sp6 sp6Var10 = sp6Var9 == null ? new sp6() : sp6Var9;
                                        long E0 = dc7.E0(wycVar.message);
                                        SparseArray sparseArray4 = (SparseArray) sp6Var10.f(E0);
                                        sp6Var3 = sp6Var5;
                                        if (sparseArray4 == null) {
                                            sparseArray2 = new SparseArray();
                                            sp6Var10.k(E0, sparseArray2);
                                        } else {
                                            sparseArray2 = sparseArray4;
                                        }
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = wycVar.message.reply_to;
                                        int i9 = messageReplyHeader2.reply_to_top_id;
                                        if (i9 == 0) {
                                            i9 = messageReplyHeader2.reply_to_msg_id;
                                        }
                                        nic nicVar = (nic) sparseArray2.get(i9);
                                        if (nicVar == null) {
                                            nicVar = new oic();
                                            sparseArray2.put(i9, nicVar);
                                        }
                                        ukc ukcVar = wycVar.message.from_id;
                                        if (ukcVar != null) {
                                            sp6Var4 = sp6Var10;
                                            nicVar.recent_repliers.add(0, ukcVar);
                                        } else {
                                            sp6Var4 = sp6Var10;
                                        }
                                        b = 1;
                                        nicVar.replies++;
                                    }
                                    TLRPC.Message message5 = wycVar.message;
                                    sparseArray3.put(message5.id, message5);
                                    Utilities.d.b(new hfa(ohaVar6, wycVar, b));
                                    arrayList8.remove(i8);
                                    int i10 = i8 - 1;
                                    if (wycVar.message.pinned) {
                                        arrayList4 = arrayList8;
                                        ohaVar3 = ohaVar6;
                                        sp6Var2 = sp6Var3;
                                        Utilities.d.b(new ifa(ohaVar3, wycVar, W1, (byte) 1));
                                    } else {
                                        ohaVar3 = ohaVar6;
                                        arrayList4 = arrayList8;
                                        sp6Var2 = sp6Var3;
                                    }
                                    i8 = i10;
                                    sp6Var6 = sp6Var4;
                                } else {
                                    sp6 sp6Var11 = sp6Var5;
                                    ohaVar3 = ohaVar6;
                                    sp6Var2 = sp6Var11;
                                    ArrayList<rvc> arrayList11 = arrayList8;
                                    arrayList3 = arrayList9;
                                    sp6 sp6Var12 = sp6Var6;
                                    if (rvcVar instanceof bzc) {
                                        TLRPC.Message message6 = ((bzc) rvcVar).message;
                                        sparseArray3.put(message6.id, message6);
                                        arrayList11.remove(i8);
                                        i8--;
                                        arrayList4 = arrayList11;
                                        sp6Var6 = sp6Var12;
                                        i5 = 1;
                                        z5 = true;
                                    } else if (rvcVar instanceof wzc) {
                                        jb9 f = jb9.f(ohaVar3.currentAccount);
                                        if (arrayList6.isEmpty()) {
                                            i4 = 0;
                                            O1 = null;
                                        } else {
                                            i4 = 0;
                                            O1 = dc7.O1(((dc7) arrayList6.get(0)).k);
                                        }
                                        f.j(rvcVar, O1, (arrayList6.isEmpty() ? null : Integer.valueOf(dc7.N1(((dc7) arrayList6.get(i4)).k))).intValue());
                                        TLRPC.Message message7 = ((wzc) rvcVar).message;
                                        sparseArray3.put(message7.id, message7);
                                        arrayList11.remove(i8);
                                        i8--;
                                        arrayList4 = arrayList11;
                                        sp6Var6 = sp6Var12;
                                        z3 = z3;
                                    } else {
                                        arrayList4 = arrayList11;
                                        sp6Var6 = sp6Var12;
                                    }
                                }
                                i5 = 1;
                            }
                            i5 = 1;
                            z5 = false;
                        }
                        i8 += i5;
                        i7 = i5;
                        ohaVar5 = ohaVar3;
                        arrayList8 = arrayList4;
                        arrayList9 = arrayList3;
                        sp6Var5 = sp6Var2;
                        z6 = z3;
                    }
                    final boolean z7 = z6;
                    int i11 = i7;
                    sp6 sp6Var13 = sp6Var5;
                    ArrayList arrayList12 = arrayList9;
                    oha ohaVar7 = ohaVar5;
                    sp6 sp6Var14 = sp6Var6;
                    if (!arrayList12.isEmpty()) {
                        ohaVar7.getMessagesStorage().l1(arrayList12, i11);
                    }
                    char c2 = 3;
                    char c3 = 4;
                    if (sp6Var14 != null) {
                        ohaVar7.getMessagesStorage().g1(null, null, sp6Var14, i11);
                        ex7 notificationCenter = ohaVar7.getNotificationCenter();
                        Object[] objArr = new Object[4];
                        i2 = 0;
                        objArr[0] = null;
                        objArr[i11] = null;
                        objArr[2] = sp6Var14;
                        objArr[3] = Boolean.TRUE;
                        notificationCenter.k(80, objArr);
                    } else {
                        i2 = 0;
                    }
                    int[] iArr = new int[i11];
                    iArr[i2] = i2;
                    final int[] iArr2 = {i2};
                    final ArrayList arrayList13 = new ArrayList();
                    int i12 = 0;
                    while (i12 < arrayList6.size()) {
                        dc7 dc7Var2 = (dc7) arrayList6.get(i12);
                        String str2 = (String) arrayList7.get(i12);
                        TLRPC.Message message8 = dc7Var2.k;
                        final int i13 = message8.id;
                        char c4 = c2;
                        final ArrayList arrayList14 = new ArrayList();
                        final int[] iArr3 = iArr;
                        final oha ohaVar8 = ohaVar7;
                        Integer num = (Integer) sp6Var13.f(message8.random_id);
                        if (num == null || (message = (TLRPC.Message) sparseArray3.get(num.intValue())) == null) {
                            ohaVar2 = ohaVar8;
                            z2 = z7;
                            z = true;
                            Utilities.d.b(new jfa(ohaVar2, y1dVar, (byte) 1));
                            r3 = z2;
                            ohaVar = ohaVar2;
                        } else {
                            dc7.E0(message);
                            arrayList14.add(message);
                            if ((message.flags & 33554432) != 0) {
                                TLRPC.Message message9 = dc7Var2.k;
                                c = c3;
                                message9.ttl_period = message.ttl_period;
                                message9.flags |= 33554432;
                            } else {
                                c = c3;
                            }
                            if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                dc7Var = dc7Var2;
                                ArrayList arrayList15 = arrayList7;
                                sparseArray = sparseArray3;
                                sp6Var = sp6Var13;
                                i3 = i12;
                                message2 = message8;
                                arrayList2 = arrayList13;
                                message3 = message;
                                ohaVar8.y0((dc7) arrayList6.get(0), message3, message.id, arrayList15, false, -1, message.params);
                                arrayList = arrayList15;
                            } else {
                                sp6Var = sp6Var13;
                                i3 = i12;
                                dc7Var = dc7Var2;
                                message2 = message8;
                                arrayList = arrayList7;
                                sparseArray = sparseArray3;
                                arrayList2 = arrayList13;
                                message3 = message;
                                ohaVar8.y0(dc7Var, message3, message3.id, Collections.singletonList(str2), false, -1, message3.params);
                            }
                            final int t1 = dc7Var.t1();
                            message2.id = message3.id;
                            int i14 = message3.quick_reply_shortcut_id;
                            message2.quick_reply_shortcut_id = i14;
                            if (i14 != 0) {
                                message2.flags |= TLObject.FLAG_30;
                            }
                            final long j = message3.grouped_id;
                            if (!z7) {
                                Integer num2 = (Integer) ohaVar8.getMessagesController().V.get(Long.valueOf(message3.dialog_id));
                                if (num2 == null) {
                                    num2 = Integer.valueOf(ohaVar8.getMessagesStorage().W(message3.dialog_id, message3.out));
                                    ohaVar8.getMessagesController().V.put(Long.valueOf(message3.dialog_id), num2);
                                }
                                message3.unread = num2.intValue() < message3.id;
                            }
                            iArr3[0] = iArr3[0] + 1;
                            arrayList2.add(Integer.valueOf(i13));
                            ohaVar8.getStatsController().i(a.f(), 1, 1);
                            message2.send_state = 0;
                            message2.errorAllowedPriceStars = 0L;
                            message2.errorNewPriceStars = 0L;
                            ex7 notificationCenter2 = ohaVar8.getNotificationCenter();
                            Integer valueOf = Integer.valueOf(i13);
                            Integer valueOf2 = Integer.valueOf(message2.id);
                            Long valueOf3 = Long.valueOf(message2.dialog_id);
                            Long valueOf4 = Long.valueOf(j);
                            Integer valueOf5 = Integer.valueOf(t1);
                            Boolean valueOf6 = Boolean.valueOf(z5);
                            Object[] objArr2 = new Object[7];
                            objArr2[0] = valueOf;
                            objArr2[1] = valueOf2;
                            objArr2[2] = message2;
                            objArr2[c4] = valueOf3;
                            objArr2[c] = valueOf4;
                            objArr2[5] = valueOf5;
                            objArr2[6] = valueOf6;
                            notificationCenter2.k(21, objArr2);
                            ex7 notificationCenter3 = ohaVar8.getNotificationCenter();
                            Integer valueOf7 = Integer.valueOf(i13);
                            Integer valueOf8 = Integer.valueOf(message2.id);
                            Long valueOf9 = Long.valueOf(message2.dialog_id);
                            Long valueOf10 = Long.valueOf(j);
                            Integer valueOf11 = Integer.valueOf(t1);
                            Boolean valueOf12 = Boolean.valueOf(z5);
                            Object[] objArr3 = new Object[7];
                            objArr3[0] = valueOf7;
                            objArr3[1] = valueOf8;
                            objArr3[2] = message2;
                            objArr3[c4] = valueOf9;
                            objArr3[c] = valueOf10;
                            objArr3[5] = valueOf11;
                            objArr3[6] = valueOf12;
                            notificationCenter3.k(22, objArr3);
                            final TLRPC.Message message10 = message2;
                            arrayList13 = arrayList2;
                            ohaVar8.getMessagesStorage().a.b(new Runnable() { // from class: rga
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:7:0x0061  */
                                /* JADX WARN: Type inference failed for: r1v2 */
                                /* JADX WARN: Type inference failed for: r1v5 */
                                /* JADX WARN: Type inference failed for: r1v6 */
                                @Override // java.lang.Runnable
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void run() {
                                    ?? r1;
                                    boolean z8;
                                    final TLRPC.Message message11 = message10;
                                    boolean r5 = dc7.r5(message11);
                                    final boolean z9 = z5;
                                    if (r5) {
                                        r1 = 9;
                                    } else {
                                        if (message11.quick_reply_shortcut_id == 0 && message11.quick_reply_shortcut == null) {
                                            z8 = z9;
                                            final oha ohaVar9 = oha.this;
                                            cn7 messagesStorage = ohaVar9.getMessagesStorage();
                                            long j2 = message11.random_id;
                                            long G1 = dc7.G1(message11.peer_id);
                                            final int i15 = i13;
                                            boolean z10 = z8;
                                            messagesStorage.h2(j2, G1, Integer.valueOf(i15), message11.id, 0, z10 ? 1 : 0, message11.quick_reply_shortcut_id);
                                            ohaVar9.getMessagesStorage().p1(arrayList14, true, false, false, 0, false, z10 ? 1 : 0, message11.quick_reply_shortcut_id);
                                            if (dc7.s3(message11)) {
                                                long G12 = dc7.G1(message11.peer_id);
                                                ArrayList arrayList16 = new ArrayList(1);
                                                arrayList16.add(Integer.valueOf(message11.id));
                                                ohaVar9.getMessagesStorage().U0(G12, arrayList16, false, false, z10 ? 1 : 0, (int) dc7.h2(ohaVar9.currentAccount, message11, 0));
                                                ohaVar9.getMessagesStorage().Y1(G12, -G12, arrayList16, null);
                                                nm.h3(new afa(ohaVar9, G12, arrayList16, (byte) 0));
                                            }
                                            final int[] iArr4 = iArr2;
                                            final int[] iArr5 = iArr3;
                                            final boolean z11 = z7;
                                            final dc7 dc7Var3 = dc7Var;
                                            final SparseArray sparseArray5 = sparseArray;
                                            final ArrayList arrayList17 = arrayList13;
                                            final long j3 = j;
                                            final int i16 = t1;
                                            nm.h3(new Runnable() { // from class: bfa
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z12;
                                                    int i17;
                                                    int[] iArr6 = iArr4;
                                                    int i18 = iArr6[0] + 1;
                                                    iArr6[0] = i18;
                                                    int i19 = iArr5[0];
                                                    oha ohaVar10 = oha.this;
                                                    boolean z13 = z11;
                                                    boolean z14 = z9;
                                                    if (i18 != i19 || z13 == z14) {
                                                        z12 = z14;
                                                    } else {
                                                        long E02 = dc7.E0(dc7Var3.k);
                                                        if (z14) {
                                                            SparseArray sparseArray6 = sparseArray5;
                                                            if (sparseArray6.size() > 1) {
                                                                i17 = sparseArray6.keyAt(0);
                                                                z12 = z14;
                                                                ohaVar10.getMessagesController().Z(arrayList17, null, null, E02, false, z13 ? 1 : 0, false, 0L, null, 0, (z12 || z13) ? false : true, i17);
                                                            }
                                                        }
                                                        i17 = 0;
                                                        z12 = z14;
                                                        ohaVar10.getMessagesController().Z(arrayList17, null, null, E02, false, z13 ? 1 : 0, false, 0L, null, 0, (z12 || z13) ? false : true, i17);
                                                    }
                                                    zz6 mediaDataController = ohaVar10.getMediaDataController();
                                                    TLRPC.Message message12 = message11;
                                                    mediaDataController.y0(message12.dialog_id);
                                                    ex7 notificationCenter4 = ohaVar10.getNotificationCenter();
                                                    int i20 = i15;
                                                    Integer valueOf13 = Integer.valueOf(i20);
                                                    Integer valueOf14 = Integer.valueOf(message12.id);
                                                    Long valueOf15 = Long.valueOf(message12.dialog_id);
                                                    long j4 = j3;
                                                    Long valueOf16 = Long.valueOf(j4);
                                                    int i21 = i16;
                                                    notificationCenter4.k(ex7.J, valueOf13, valueOf14, message12, valueOf15, valueOf16, Integer.valueOf(i21), Boolean.valueOf(z12));
                                                    ohaVar10.getNotificationCenter().k(ex7.K, Integer.valueOf(i20), Integer.valueOf(message12.id), message12, Long.valueOf(message12.dialog_id), Long.valueOf(j4), Integer.valueOf(i21), Boolean.valueOf(z12));
                                                    ohaVar10.c0(i20);
                                                    ohaVar10.h0(i20, z13);
                                                }
                                            });
                                        }
                                        r1 = 5;
                                    }
                                    z8 = r1;
                                    final oha ohaVar92 = oha.this;
                                    cn7 messagesStorage2 = ohaVar92.getMessagesStorage();
                                    long j22 = message11.random_id;
                                    long G13 = dc7.G1(message11.peer_id);
                                    final int i152 = i13;
                                    boolean z102 = z8;
                                    messagesStorage2.h2(j22, G13, Integer.valueOf(i152), message11.id, 0, z102 ? 1 : 0, message11.quick_reply_shortcut_id);
                                    ohaVar92.getMessagesStorage().p1(arrayList14, true, false, false, 0, false, z102 ? 1 : 0, message11.quick_reply_shortcut_id);
                                    if (dc7.s3(message11)) {
                                    }
                                    final int[] iArr42 = iArr2;
                                    final int[] iArr52 = iArr3;
                                    final boolean z112 = z7;
                                    final dc7 dc7Var32 = dc7Var;
                                    final SparseArray sparseArray52 = sparseArray;
                                    final ArrayList arrayList172 = arrayList13;
                                    final long j32 = j;
                                    final int i162 = t1;
                                    nm.h3(new Runnable() { // from class: bfa
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z12;
                                            int i17;
                                            int[] iArr6 = iArr42;
                                            int i18 = iArr6[0] + 1;
                                            iArr6[0] = i18;
                                            int i19 = iArr52[0];
                                            oha ohaVar10 = oha.this;
                                            boolean z13 = z112;
                                            boolean z14 = z9;
                                            if (i18 != i19 || z13 == z14) {
                                                z12 = z14;
                                            } else {
                                                long E02 = dc7.E0(dc7Var32.k);
                                                if (z14) {
                                                    SparseArray sparseArray6 = sparseArray52;
                                                    if (sparseArray6.size() > 1) {
                                                        i17 = sparseArray6.keyAt(0);
                                                        z12 = z14;
                                                        ohaVar10.getMessagesController().Z(arrayList172, null, null, E02, false, z13 ? 1 : 0, false, 0L, null, 0, (z12 || z13) ? false : true, i17);
                                                    }
                                                }
                                                i17 = 0;
                                                z12 = z14;
                                                ohaVar10.getMessagesController().Z(arrayList172, null, null, E02, false, z13 ? 1 : 0, false, 0L, null, 0, (z12 || z13) ? false : true, i17);
                                            }
                                            zz6 mediaDataController = ohaVar10.getMediaDataController();
                                            TLRPC.Message message12 = message11;
                                            mediaDataController.y0(message12.dialog_id);
                                            ex7 notificationCenter4 = ohaVar10.getNotificationCenter();
                                            int i20 = i152;
                                            Integer valueOf13 = Integer.valueOf(i20);
                                            Integer valueOf14 = Integer.valueOf(message12.id);
                                            Long valueOf15 = Long.valueOf(message12.dialog_id);
                                            long j4 = j32;
                                            Long valueOf16 = Long.valueOf(j4);
                                            int i21 = i162;
                                            notificationCenter4.k(ex7.J, valueOf13, valueOf14, message12, valueOf15, valueOf16, Integer.valueOf(i21), Boolean.valueOf(z12));
                                            ohaVar10.getNotificationCenter().k(ex7.K, Integer.valueOf(i20), Integer.valueOf(message12.id), message12, Long.valueOf(message12.dialog_id), Long.valueOf(j4), Integer.valueOf(i21), Boolean.valueOf(z12));
                                            ohaVar10.c0(i20);
                                            ohaVar10.h0(i20, z13);
                                        }
                                    });
                                }
                            });
                            i12 = i3 + 1;
                            ohaVar7 = ohaVar8;
                            c2 = c4;
                            iArr = iArr3;
                            sparseArray3 = sparseArray;
                            c3 = c;
                            sp6Var13 = sp6Var;
                            arrayList7 = arrayList;
                        }
                    }
                    ohaVar2 = ohaVar7;
                    z2 = z7;
                    z = false;
                    Utilities.d.b(new jfa(ohaVar2, y1dVar, (byte) 1));
                    r3 = z2;
                    ohaVar = ohaVar2;
                } else {
                    i = 2;
                    qk.c0(ohaVar4.currentAccount, tL_error, null, tLMethod, new Object[0]);
                    z = true;
                    r3 = z4;
                    ohaVar = ohaVar4;
                }
                if (z) {
                    int i15 = 0;
                    while (i15 < arrayList6.size()) {
                        dc7 dc7Var3 = (dc7) arrayList6.get(i15);
                        TLRPC.Message message11 = dc7Var3.k;
                        ohaVar.getMessagesStorage().S0(r3, message11);
                        int i16 = i;
                        message11.send_state = i16;
                        if (r3 == 0 && tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            h7b.v(ohaVar.currentAccount, false);
                            message11.errorAllowedPriceStars = h7b.l(tLMethod);
                            message11.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                            h7b.v(ohaVar.currentAccount, false).e0(Arrays.asList(dc7Var3));
                            ohaVar.getMessagesStorage().e2(dc7.E0(message11), message11);
                        }
                        ohaVar.getNotificationCenter().k(23, Integer.valueOf(message11.id));
                        ohaVar.c0(message11.id);
                        ohaVar.h0(message11.id, r3);
                        i15++;
                        i = i16;
                    }
                    break;
                }
                break;
            case 1:
                oha ohaVar9 = (oha) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.Message message12 = (TLRPC.Message) this.h;
                TLObject tLObject2 = (TLObject) this.d;
                dc7 dc7Var4 = (dc7) this.n;
                boolean z8 = this.e;
                TLMethod tLMethod2 = (TLMethod) this.f;
                if (tL_error2 == null) {
                    String str3 = message12.attachPath;
                    y1d y1dVar2 = (y1d) tLObject2;
                    ArrayList<rvc> arrayList16 = y1dVar2.updates;
                    message12.send_state = 0;
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.add(message12);
                    ohaVar9.getMessagesStorage().p1(arrayList17, false, true, false, 0, false, 0, 0L);
                    wwe wweVar = ohaVar9.getMessagesController().m4;
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) wweVar.e.f(wwe.q(message12.id, -message12.dialog_id));
                    if (tL_forumTopic != null) {
                        tL_forumTopic.topMessage = message12;
                        wweVar.z(-message12.dialog_id, true);
                    }
                    Utilities.d.b(new yga(ohaVar9, y1dVar2, message12, z8, (byte) 0));
                    break;
                } else {
                    qk.c0(ohaVar9.currentAccount, tL_error2, null, tLMethod2, new Object[0]);
                    ohaVar9.h0(message12.id, z8);
                    ohaVar9.k0(dc7Var4);
                    break;
                }
            case 2:
                ((ii2) this.b).l0((TLRPC.TL_error) this.c, (TLObject) this.d, (int[]) this.n, (ArrayList) this.h, this.e, (k2d) this.f);
                break;
            case 3:
                sz4 sz4Var = (sz4) this.b;
                oz4 oz4Var = (oz4) this.c;
                boolean z9 = this.e;
                int[] iArr4 = (int[]) this.d;
                oz4 oz4Var2 = (oz4) this.h;
                rz4[] rz4VarArr = (rz4[]) this.n;
                Object[] objArr4 = (Object[]) this.f;
                ArrayList arrayList18 = sz4Var.c;
                sz4Var.f = false;
                if (oz4Var != null && (z9 || iArr4.length > 0)) {
                    if (oz4Var2 != null) {
                        sz4Var.d = oz4Var;
                    }
                    for (int i17 = 0; i17 < rz4VarArr.length; i17++) {
                        if (arrayList18.contains(rz4VarArr[i17])) {
                            rz4 rz4Var = rz4VarArr[i17];
                            Object obj = objArr4[i17];
                            rz4Var.a(oz4Var, iArr4);
                        }
                    }
                    for (rz4 rz4Var2 : (rz4[]) arrayList18.toArray(new rz4[0])) {
                        int i18 = 0;
                        while (true) {
                            if (i18 >= rz4VarArr.length) {
                                i18 = -1;
                            } else if (rz4VarArr[i18] != rz4Var2) {
                                i18++;
                            }
                        }
                        if (i18 < 0 && arrayList18.contains(rz4Var2)) {
                            rz4Var2.a(oz4Var, iArr4);
                        }
                    }
                }
                sz4Var.e();
                break;
            case 4:
                q87 q87Var = (q87) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                myb mybVar = (myb) this.h;
                boolean z10 = this.e;
                k2d k2dVar = (k2d) this.n;
                q3e q3eVar = (q3e) this.f;
                int i19 = q87Var.k;
                ArrayList arrayList19 = q87Var.e;
                e eVar = q87Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        qk.c0(i19, tL_error3, eVar, q3eVar, new Object[0]);
                        break;
                    } else {
                        d2d d2dVar = (d2d) tLObject3;
                        if (!d2dVar.chats.isEmpty()) {
                            mk7.w1(i19).h3(0, d2dVar.chats.get(0).id, true);
                        }
                        int i20 = 0;
                        while (true) {
                            if (i20 < arrayList19.size()) {
                                if (((myb) arrayList19.get(i20)).user_id == mybVar.user_id) {
                                    arrayList19.remove(i20);
                                } else {
                                    i20++;
                                }
                            }
                        }
                        vc vcVar = q87Var.f;
                        q87 q87Var2 = (q87) vcVar.d;
                        int i21 = 0;
                        while (true) {
                            arrayList5 = q87Var2.c;
                            if (i21 >= arrayList5.size()) {
                                i6 = -1;
                            } else if (((myb) arrayList5.get(i21)).user_id == mybVar.user_id) {
                                i6 = i21;
                            } else {
                                i21++;
                            }
                        }
                        if (i6 >= 0) {
                            arrayList5.remove(i6);
                            vcVar.s((!((q87) vcVar.d).B ? 1 : 0) + i6);
                            if (arrayList5.isEmpty()) {
                                vcVar.s(1);
                            }
                        }
                        q87Var.f(q87Var.t, false, true);
                        if (z10) {
                            a41 a41Var = new a41(eVar.getParentActivity(), eVar.getResourceProvider());
                            cg0 cg0Var = a41Var.a;
                            cg0Var.setRoundRadius(nm.M(15.0f));
                            cg0Var.g(k2dVar, new sd0(0, k2dVar));
                            String k = faf.k(k2dVar, true);
                            String a0 = q87Var.a ? fj6.a0("HasBeenAddedToChannel", null, 2131749006, k) : fj6.a0("HasBeenAddedToGroup", null, 2131749005, k);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                            int indexOf = a0.indexOf(k);
                            spannableStringBuilder.setSpan(new s6f(nm.o()), indexOf, k.length() + indexOf, 18);
                            a41Var.b.setText(spannableStringBuilder);
                            if (arrayList19.isEmpty()) {
                                o41.g(eVar, a41Var, 2750).j();
                            } else {
                                o41.f(q87Var.h, a41Var, 2750).j();
                            }
                        }
                        r6 y = eVar.getActionBar().y();
                        if (TextUtils.isEmpty(q87Var.t) && q87Var.l) {
                            y.i(0).setVisibility(arrayList19.isEmpty() ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
            case 5:
                yua yuaVar = (yua) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                jac jacVar = (jac) this.h;
                fq9 fq9Var = (fq9) this.n;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                boolean z11 = this.e;
                String str4 = (String) this.f;
                String str5 = "none";
                if (tLObject4 instanceof y1d) {
                    Utilities.d.b(new xma((Object) yuaVar, jacVar.matched_subscription_id, tLObject4, (Object) str5, (byte) 6));
                    fq9Var.a("ok");
                    break;
                } else {
                    String str6 = tL_error4 != null ? tL_error4.text : null;
                    yuaVar.v("confirmSimBindNative error " + str6);
                    Utilities.d.b(new uka((Object) yuaVar, (Object) tL_error4, (Object) str5, (byte) 9));
                    if (!"SIM_BIND_STORE_FAILED".equals(str6) || !z11) {
                        if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(str6)) {
                            fq9Var.a("strong_primary");
                            break;
                        } else if (!"SIM_BIND_NATIVE_REJECTED".equals(str6) && !"SIM_BIND_UNAVAILABLE".equals(str6)) {
                            if (str6 == null) {
                                str6 = "error";
                            }
                            fq9Var.a(str6);
                            break;
                        } else {
                            fq9Var.a("fallback");
                            break;
                        }
                    } else {
                        yuaVar.u(null);
                        Utilities.d.c(new pz8((Object) yuaVar, (Object) str4, (Object) jacVar, (Object) fq9Var, (byte) 28), 2000L);
                        break;
                    }
                }
                break;
            case 6:
                File file = (File) this.b;
                ArrayList arrayList20 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                yv1 yv1Var = (yv1) this.d;
                TLRPC.Document document = (TLRPC.Document) this.n;
                boolean z12 = this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.f;
                arrayList20.add(new bw6(0, file.getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.s0().U1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.s0().p1(arrayList20, 0, 11, false, new ceb(), yv1Var);
                PhotoViewer.s0().U(document, z12 ? document : null, false, null);
                oy2.e().T = z12 ? tL_messages_stickerSet : null;
                break;
            default:
                ((i6f) this.b).B0((TLRPC.TL_error) this.c, this.e, (TLObject) this.d, (byte[]) this.h, (String) this.n, (k6d) this.f);
                break;
        }
    }

    public /* synthetic */ zfa(sz4 sz4Var, oz4 oz4Var, boolean z, int[] iArr, oz4 oz4Var2, rz4[] rz4VarArr, oz4 oz4Var3, Object[] objArr) {
        this.b = sz4Var;
        this.c = oz4Var;
        this.e = z;
        this.d = iArr;
        this.h = oz4Var2;
        this.n = rz4VarArr;
        this.f = objArr;
    }

    public /* synthetic */ zfa(q87 q87Var, TLRPC.TL_error tL_error, TLObject tLObject, myb mybVar, boolean z, k2d k2dVar, q3e q3eVar) {
        this.b = q87Var;
        this.c = tL_error;
        this.d = tLObject;
        this.h = mybVar;
        this.e = z;
        this.n = k2dVar;
        this.f = q3eVar;
    }

    public /* synthetic */ zfa(oha ohaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLMethod tLMethod) {
        this.b = ohaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLMethod;
    }

    public /* synthetic */ zfa(oha ohaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, dc7 dc7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = ohaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = dc7Var;
        this.e = z;
        this.f = tLMethod;
    }

    public /* synthetic */ zfa(yua yuaVar, TLObject tLObject, jac jacVar, fq9 fq9Var, TLRPC.TL_error tL_error, boolean z, String str) {
        this.b = yuaVar;
        this.d = tLObject;
        this.h = jacVar;
        this.n = fq9Var;
        this.c = tL_error;
        this.e = z;
        this.f = str;
    }

    public /* synthetic */ zfa(i6f i6fVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, k6d k6dVar) {
        this.b = i6fVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.h = bArr;
        this.n = str;
        this.f = k6dVar;
    }

    public /* synthetic */ zfa(File file, ArrayList arrayList, e eVar, yv1 yv1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = yv1Var;
        this.n = document;
        this.e = z;
        this.f = tL_messages_stickerSet;
    }
}
