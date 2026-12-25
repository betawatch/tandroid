// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.Serializable;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class xz2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Serializable e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xz2(Object obj, Object obj2, int i, Serializable serializable, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = serializable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004f  */
    /* JADX WARN: Type inference failed for: r1v19, types: [ij6] */
    /* JADX WARN: Type inference failed for: r6v2, types: [j$.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r7v6, types: [rv3] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        switch (this.a) {
            case 0:
                final h03 h03Var = (h03) this.c;
                final ArrayList arrayList3 = (ArrayList) this.d;
                final byte b = this.b;
                final ArrayList arrayList4 = (ArrayList) this.e;
                h03Var.getMessagesController().p4(arrayList3, b == 1);
                final jv6 jv6Var = new jv6();
                final boolean isEmpty = arrayList4.isEmpty();
                if (b == 2 && !h03Var.i0.isEmpty()) {
                    int i = 0;
                    while (i < arrayList4.size()) {
                        if (h03Var.j0.get(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i)).user_id)) != null) {
                            arrayList4.remove(i);
                            i--;
                        }
                        i++;
                    }
                    arrayList4.addAll(h03Var.i0);
                }
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    TLRPC.User b2 = h03Var.getMessagesController().b2(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i2)).user_id));
                    if (b2 != null) {
                        jv6Var.k(b2.id, b2);
                    }
                }
                Utilities.d.b(new Runnable() { // from class: zz2
                    @Override // java.lang.Runnable
                    public final void run() {
                        long j;
                        HashMap hashMap;
                        HashMap hashMap2;
                        int i3;
                        ArrayList arrayList5;
                        int i4;
                        ConcurrentHashMap concurrentHashMap;
                        long j2;
                        long s;
                        final h03 h03Var2 = h03.this;
                        ArrayList arrayList6 = h03Var2.x;
                        if (e41.a) {
                            rk4.b("done loading contacts");
                        }
                        final byte b3 = b;
                        ArrayList arrayList7 = arrayList4;
                        long j3 = 1000;
                        int i5 = 0;
                        byte b4 = 1;
                        if (b3 != 1 || (!arrayList7.isEmpty() && Math.abs((System.currentTimeMillis() / 1000) - h03Var2.getUserConfig().r) < 86400)) {
                            j = 1000;
                        } else {
                            ArrayList arrayList8 = new ArrayList(arrayList7);
                            Collections.sort(arrayList8, new wa((byte) 28));
                            int size = arrayList8.size();
                            long j4 = 0;
                            int i6 = -1;
                            while (i6 < size) {
                                if (i6 == -1) {
                                    j2 = j3;
                                    s = i57.s(j4, h03Var2.getUserConfig().h);
                                } else {
                                    j2 = j3;
                                    s = i57.s(j4, ((TLRPC.TL_contact) arrayList8.get(i6)).user_id);
                                }
                                j4 = s;
                                i6++;
                                j3 = j2;
                            }
                            j = j3;
                            h03Var2.A(j4, false);
                            if (arrayList7.isEmpty()) {
                                cn.g3(new mz2(h03Var2, (byte) 9));
                                return;
                            }
                        }
                        if (b3 == 0) {
                            h03Var2.getUserConfig().r = (int) (System.currentTimeMillis() / j);
                            h03Var2.getUserConfig().u(false);
                        }
                        int i7 = 0;
                        final boolean z = false;
                        while (i7 < arrayList7.size()) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList7.get(i7);
                            if (cq7.w1(h03Var2.currentAccount).b2(Long.valueOf(tL_contact.user_id)) == null && tL_contact.user_id != h03Var2.getUserConfig().e()) {
                                arrayList7.remove(i7);
                                i7--;
                                z = true;
                            }
                            i7++;
                        }
                        if (b3 != 1) {
                            h03Var2.getMessagesStorage().q1(arrayList3, null, true, true);
                            h03Var2.getMessagesStorage().g1(arrayList7, b3 != 2);
                        }
                        Collator u = h03.u();
                        jv6 jv6Var2 = jv6Var;
                        Collections.sort(arrayList7, new tz2(jv6Var2, u, b4));
                        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap(20, 1.0f, 2);
                        final HashMap hashMap3 = new HashMap();
                        final HashMap hashMap4 = new HashMap();
                        final ArrayList arrayList9 = new ArrayList();
                        final ArrayList arrayList10 = new ArrayList();
                        if (h03Var2.r) {
                            hashMap = null;
                            hashMap2 = null;
                        } else {
                            hashMap2 = new HashMap();
                            hashMap = new HashMap();
                        }
                        while (i5 < arrayList7.size()) {
                            TLRPC.TL_contact tL_contact2 = (TLRPC.TL_contact) arrayList7.get(i5);
                            boolean z2 = z;
                            ArrayList arrayList11 = arrayList6;
                            TLRPC.User user = (TLRPC.User) jv6Var2.f(tL_contact2.user_id);
                            if (user == null) {
                                arrayList5 = arrayList7;
                                concurrentHashMap = concurrentHashMap2;
                                i3 = i5;
                            } else {
                                i3 = i5;
                                concurrentHashMap2.put(Long.valueOf(tL_contact2.user_id), tL_contact2);
                                if (hashMap2 == null || TextUtils.isEmpty(user.phone)) {
                                    arrayList5 = arrayList7;
                                    i4 = 0;
                                } else {
                                    hashMap2.put(user.phone, tL_contact2);
                                    arrayList5 = arrayList7;
                                    i4 = 0;
                                    hashMap.put(user.phone.substring(Math.max(0, r11.length() - 7)), tL_contact2);
                                }
                                String k = lvc.k(user, true);
                                concurrentHashMap = concurrentHashMap2;
                                if (k.length() > 1) {
                                    k = k.substring(i4, 1);
                                }
                                String upperCase = k.length() == 0 ? "#" : k.toUpperCase();
                                String str = (String) h03Var2.I.get(upperCase);
                                if (str != null) {
                                    upperCase = str;
                                }
                                ArrayList arrayList12 = (ArrayList) hashMap3.get(upperCase);
                                if (arrayList12 == null) {
                                    arrayList12 = new ArrayList();
                                    hashMap3.put(upperCase, arrayList12);
                                    arrayList9.add(upperCase);
                                }
                                arrayList12.add(tL_contact2);
                                if (user.mutual_contact) {
                                    ArrayList arrayList13 = (ArrayList) hashMap4.get(upperCase);
                                    if (arrayList13 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap4.put(upperCase, arrayList13);
                                        arrayList10.add(upperCase);
                                    }
                                    arrayList13.add(tL_contact2);
                                }
                            }
                            i5 = i3 + 1;
                            arrayList6 = arrayList11;
                            z = z2;
                            arrayList7 = arrayList5;
                            concurrentHashMap2 = concurrentHashMap;
                        }
                        final ArrayList arrayList14 = arrayList7;
                        final ConcurrentHashMap concurrentHashMap3 = concurrentHashMap2;
                        ArrayList arrayList15 = arrayList6;
                        Collections.sort(arrayList9, new iq0(u, (byte) 5));
                        Collections.sort(arrayList10, new iq0(u, (byte) 6));
                        final boolean z3 = isEmpty;
                        cn.g3(new Runnable() { // from class: a03
                            @Override // java.lang.Runnable
                            public final void run() {
                                h03 h03Var3 = h03.this;
                                ArrayList arrayList16 = arrayList14;
                                ConcurrentHashMap concurrentHashMap4 = concurrentHashMap3;
                                HashMap hashMap5 = hashMap3;
                                HashMap hashMap6 = hashMap4;
                                ArrayList arrayList17 = arrayList9;
                                ArrayList arrayList18 = arrayList10;
                                byte b5 = b3;
                                boolean z4 = z3;
                                boolean z5 = z;
                                h03Var3.i0 = arrayList16;
                                h03Var3.j0 = concurrentHashMap4;
                                h03Var3.k0 = hashMap5;
                                h03Var3.m0 = hashMap6;
                                h03Var3.l0 = arrayList17;
                                h03Var3.n0 = arrayList18;
                                h03Var3.n = true;
                                byte b6 = 0;
                                if (b5 != 2) {
                                    synchronized (h03Var3.c) {
                                        h03Var3.b = false;
                                    }
                                }
                                Utilities.h.b(new wz2(h03Var3, new ArrayList(h03Var3.i0), b6));
                                h03Var3.N();
                                h03Var3.getNotificationCenter().k(v28.N, new Object[0]);
                                if (b5 == 1 || z4) {
                                    h03Var3.J(false);
                                } else {
                                    h03Var3.L();
                                }
                                if (z5) {
                                    h03Var3.A(0L, false);
                                }
                            }
                        });
                        if (!arrayList15.isEmpty() && h03Var2.h && h03Var2.r) {
                            h03Var2.c(arrayList15, null, null, null);
                            arrayList15.clear();
                        }
                        if (hashMap2 != null) {
                            cn.g3(new b03(h03Var2, hashMap2, hashMap, (byte) 0));
                        } else {
                            h03Var2.h = true;
                        }
                    }
                });
                break;
            case 1:
                sz5 sz5Var = (sz5) this.c;
                String str = (String) this.d;
                byte b3 = this.b;
                File file = (File) this.e;
                ?? r6 = sz5Var.i;
                HashMap hashMap = sz5Var.g;
                HashMap hashMap2 = sz5Var.l;
                qz5 qz5Var = (qz5) hashMap2.get(str);
                if (qz5Var != null && qz5Var.a != null) {
                    sz5Var.r(b3, file, qz5Var);
                    hashMap2.remove(str);
                }
                gz5 gz5Var = (gz5) hashMap.get(str);
                if (gz5Var != null) {
                    ArrayList arrayList5 = gz5Var.v;
                    hashMap.remove(str);
                    sz5Var.h.remove(str);
                    ArrayList arrayList6 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                        String str2 = (String) gz5Var.x.get(i3);
                        String str3 = (String) gz5Var.y.get(i3);
                        int intValue = ((Integer) gz5Var.z.get(i3)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList5.get(i3);
                        int intValue2 = ((Integer) gz5Var.w.get(i3)).intValue();
                        gz5 gz5Var2 = (gz5) r6.get(str2);
                        if (gz5Var2 == null) {
                            gz5Var2 = new gz5(sz5Var);
                            gz5Var2.a = gz5Var.a;
                            gz5Var2.h = gz5Var.h;
                            gz5Var2.o = gz5Var.o;
                            gz5Var2.p = file;
                            gz5Var2.j = gz5Var.j;
                            gz5Var2.c = gz5Var.c;
                            gz5Var2.d = str2;
                            gz5Var2.n = gz5Var.n;
                            gz5Var2.i = gz5Var.i;
                            gz5Var2.m = intValue;
                            gz5Var2.g = gz5Var.g;
                            gz5Var2.r = gz5Var.r;
                            gz5Var2.u = new hz5(sz5Var, gz5Var2);
                            gz5Var2.f = str3;
                            gz5Var2.l = gz5Var.l;
                            r6.put(str2, gz5Var2);
                            sz5Var.j.add(sz5.j(str2));
                            arrayList6.add(gz5Var2.u);
                        }
                        gz5Var2.a(imageReceiver, str2, str3, intValue, intValue2);
                    }
                    for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                        hz5 hz5Var = (hz5) arrayList6.get(i4);
                        gz5 gz5Var3 = hz5Var.c;
                        if (gz5Var3.m == 1) {
                            sz5Var.q.b(hz5Var);
                        } else {
                            o13 o13Var = sz5Var.p;
                            boolean z = gz5Var3.a;
                            if (!z) {
                                o13Var.getClass();
                                hz5Var = new rv3(z ? 1 : 0, hz5Var);
                            }
                            ((qv3) o13Var.b).execute(hz5Var);
                        }
                    }
                    break;
                }
                break;
            default:
                ?? r1 = (ij6) this.c;
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.d;
                byte b4 = this.b;
                String str4 = (String) this.e;
                r1.c();
                ArrayList arrayList7 = null;
                if (b4 == 1) {
                    arrayList = notificationsSettingsActivity.d;
                } else if (b4 != 0) {
                    if (b4 == 4) {
                        arrayList2 = null;
                    } else if (b4 == 3) {
                        arrayList7 = notificationsSettingsActivity.h;
                        arrayList2 = notificationsSettingsActivity.n;
                    } else {
                        arrayList = notificationsSettingsActivity.f;
                    }
                    NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = new NotificationsCustomSettingsActivity(b4, arrayList7, arrayList2, false);
                    notificationsCustomSettingsActivity.K = true;
                    notificationsCustomSettingsActivity.y0(false);
                    r1.v(notificationsCustomSettingsActivity, false);
                    if ("show".equalsIgnoreCase(str4)) {
                        r1.y("showRow");
                    }
                    if ("new".equalsIgnoreCase(str4)) {
                        r1.y("newRow");
                    }
                    if ("important".equalsIgnoreCase(str4)) {
                        r1.y("importantRow");
                    }
                    if ("messages".equalsIgnoreCase(str4)) {
                        r1.y("messagesRow");
                    }
                    if ("stories".equalsIgnoreCase(str4)) {
                        r1.y("storiesRow");
                    }
                    if ("preview".equalsIgnoreCase(str4)) {
                        r1.y("previewRow");
                    }
                    if ("show-sender".equalsIgnoreCase(str4)) {
                        r1.y("showSenderRow");
                    }
                    if ("sound".equalsIgnoreCase(str4)) {
                        r1.y("soundRow");
                    }
                    if ("add-exception".equalsIgnoreCase(str4)) {
                        r1.y("addExceptionRow");
                    }
                    if ("delete-exceptions".equalsIgnoreCase(str4)) {
                        r1.y("deleteExceptionsRow");
                    }
                    if ("light-color".equalsIgnoreCase(str4)) {
                        r1.y("lightColorRow");
                    }
                    if ("vibrate".equalsIgnoreCase(str4)) {
                        r1.y("vibrateRow");
                    }
                    if ("popup".equalsIgnoreCase(str4)) {
                        r1.y("popupRow");
                    }
                    if (!"priority".equalsIgnoreCase(str4)) {
                        r1.y("priorityRow");
                        break;
                    }
                } else {
                    arrayList = notificationsSettingsActivity.e;
                }
                arrayList7 = arrayList;
                arrayList2 = null;
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity2 = new NotificationsCustomSettingsActivity(b4, arrayList7, arrayList2, false);
                notificationsCustomSettingsActivity2.K = true;
                notificationsCustomSettingsActivity2.y0(false);
                r1.v(notificationsCustomSettingsActivity2, false);
                if ("show".equalsIgnoreCase(str4)) {
                }
                if ("new".equalsIgnoreCase(str4)) {
                }
                if ("important".equalsIgnoreCase(str4)) {
                }
                if ("messages".equalsIgnoreCase(str4)) {
                }
                if ("stories".equalsIgnoreCase(str4)) {
                }
                if ("preview".equalsIgnoreCase(str4)) {
                }
                if ("show-sender".equalsIgnoreCase(str4)) {
                }
                if ("sound".equalsIgnoreCase(str4)) {
                }
                if ("add-exception".equalsIgnoreCase(str4)) {
                }
                if ("delete-exceptions".equalsIgnoreCase(str4)) {
                }
                if ("light-color".equalsIgnoreCase(str4)) {
                }
                if ("vibrate".equalsIgnoreCase(str4)) {
                }
                if ("popup".equalsIgnoreCase(str4)) {
                }
                if (!"priority".equalsIgnoreCase(str4)) {
                }
                break;
        }
    }
}
