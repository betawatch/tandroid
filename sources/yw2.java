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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Serializable e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yw2(Object obj, Object obj2, int i, Serializable serializable, byte b) {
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
    /* JADX WARN: Type inference failed for: r1v19, types: [da6] */
    /* JADX WARN: Type inference failed for: r6v2, types: [j$.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r7v6, types: [zq3] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        switch (this.a) {
            case 0:
                final jx2 jx2Var = (jx2) this.c;
                final ArrayList arrayList3 = (ArrayList) this.d;
                final byte b = this.b;
                final ArrayList arrayList4 = (ArrayList) this.e;
                jx2Var.getMessagesController().k4(arrayList3, b == 1);
                final bm6 bm6Var = new bm6();
                final boolean isEmpty = arrayList4.isEmpty();
                if (b == 2 && !jx2Var.f0.isEmpty()) {
                    int i = 0;
                    while (i < arrayList4.size()) {
                        if (jx2Var.g0.get(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i)).user_id)) != null) {
                            arrayList4.remove(i);
                            i--;
                        }
                        i++;
                    }
                    arrayList4.addAll(jx2Var.f0);
                }
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    TLRPC.User X1 = jx2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i2)).user_id));
                    if (X1 != null) {
                        bm6Var.k(X1.id, X1);
                    }
                }
                Utilities.d.b(new Runnable() { // from class: ax2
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
                        long r;
                        final jx2 jx2Var2 = jx2.this;
                        ArrayList arrayList6 = jx2Var2.x;
                        if (e21.a) {
                            ve4.b("done loading contacts");
                        }
                        final byte b2 = b;
                        ArrayList arrayList7 = arrayList4;
                        long j3 = 1000;
                        int i5 = 0;
                        if (b2 != 1 || (!arrayList7.isEmpty() && Math.abs((System.currentTimeMillis() / 1000) - jx2Var2.getUserConfig().r) < 86400)) {
                            j = 1000;
                        } else {
                            ArrayList arrayList8 = new ArrayList(arrayList7);
                            Collections.sort(arrayList8, new ta((byte) 28));
                            int size = arrayList8.size();
                            long j4 = 0;
                            int i6 = -1;
                            while (i6 < size) {
                                if (i6 == -1) {
                                    j2 = j3;
                                    r = iw6.r(j4, jx2Var2.getUserConfig().h);
                                } else {
                                    j2 = j3;
                                    r = iw6.r(j4, ((TLRPC.TL_contact) arrayList8.get(i6)).user_id);
                                }
                                j4 = r;
                                i6++;
                                j3 = j2;
                            }
                            j = j3;
                            jx2Var2.A(j4, false);
                            if (arrayList7.isEmpty()) {
                                pl.e3(new nw2(jx2Var2, (byte) 9));
                                return;
                            }
                        }
                        if (b2 == 0) {
                            jx2Var2.getUserConfig().r = (int) (System.currentTimeMillis() / j);
                            jx2Var2.getUserConfig().u(false);
                        }
                        int i7 = 0;
                        final boolean z = false;
                        while (i7 < arrayList7.size()) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList7.get(i7);
                            if (ah7.s1(jx2Var2.currentAccount).X1(Long.valueOf(tL_contact.user_id)) == null && tL_contact.user_id != jx2Var2.getUserConfig().e()) {
                                arrayList7.remove(i7);
                                i7--;
                                z = true;
                            }
                            i7++;
                        }
                        if (b2 != 1) {
                            jx2Var2.getMessagesStorage().o1(arrayList3, null, true, true);
                            jx2Var2.getMessagesStorage().e1(arrayList7, b2 != 2);
                        }
                        Collator u = jx2.u();
                        bm6 bm6Var2 = bm6Var;
                        Collections.sort(arrayList7, new uw2(bm6Var2, u, (byte) 1));
                        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap(20, 1.0f, 2);
                        final HashMap hashMap3 = new HashMap();
                        final HashMap hashMap4 = new HashMap();
                        final ArrayList arrayList9 = new ArrayList();
                        final ArrayList arrayList10 = new ArrayList();
                        if (jx2Var2.r) {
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
                            TLRPC.User user = (TLRPC.User) bm6Var2.f(tL_contact2.user_id);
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
                                String k = mhc.k(user, true);
                                concurrentHashMap = concurrentHashMap2;
                                if (k.length() > 1) {
                                    k = k.substring(i4, 1);
                                }
                                String upperCase = k.length() == 0 ? "#" : k.toUpperCase();
                                String str = (String) jx2Var2.F.get(upperCase);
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
                        Collections.sort(arrayList9, new io0(u, (byte) 5));
                        Collections.sort(arrayList10, new io0(u, (byte) 6));
                        final boolean z3 = isEmpty;
                        pl.e3(new Runnable() { // from class: bx2
                            @Override // java.lang.Runnable
                            public final void run() {
                                jx2 jx2Var3 = jx2.this;
                                ArrayList arrayList16 = arrayList14;
                                ConcurrentHashMap concurrentHashMap4 = concurrentHashMap3;
                                HashMap hashMap5 = hashMap3;
                                HashMap hashMap6 = hashMap4;
                                ArrayList arrayList17 = arrayList9;
                                ArrayList arrayList18 = arrayList10;
                                byte b3 = b2;
                                boolean z4 = z3;
                                boolean z5 = z;
                                jx2Var3.f0 = arrayList16;
                                jx2Var3.g0 = concurrentHashMap4;
                                jx2Var3.h0 = hashMap5;
                                jx2Var3.j0 = hashMap6;
                                jx2Var3.i0 = arrayList17;
                                jx2Var3.k0 = arrayList18;
                                jx2Var3.n = true;
                                byte b4 = 0;
                                if (b3 != 2) {
                                    synchronized (jx2Var3.c) {
                                        jx2Var3.b = false;
                                    }
                                }
                                Utilities.h.b(new xw2(jx2Var3, new ArrayList(jx2Var3.f0), b4));
                                jx2Var3.N();
                                jx2Var3.getNotificationCenter().k(es7.N, new Object[0]);
                                if (b3 == 1 || z4) {
                                    jx2Var3.J(false);
                                } else {
                                    jx2Var3.L();
                                }
                                if (z5) {
                                    jx2Var3.A(0L, false);
                                }
                            }
                        });
                        if (!arrayList15.isEmpty() && jx2Var2.h && jx2Var2.r) {
                            jx2Var2.c(arrayList15, null, null, null);
                            arrayList15.clear();
                        }
                        if (hashMap2 != null) {
                            pl.e3(new cx2(jx2Var2, hashMap2, hashMap, (byte) 0));
                        } else {
                            jx2Var2.h = true;
                        }
                    }
                });
                break;
            case 1:
                dr5 dr5Var = (dr5) this.c;
                String str = (String) this.d;
                byte b2 = this.b;
                File file = (File) this.e;
                ?? r6 = dr5Var.i;
                HashMap hashMap = dr5Var.g;
                HashMap hashMap2 = dr5Var.l;
                br5 br5Var = (br5) hashMap2.get(str);
                if (br5Var != null && br5Var.a != null) {
                    dr5Var.r(b2, file, br5Var);
                    hashMap2.remove(str);
                }
                rq5 rq5Var = (rq5) hashMap.get(str);
                if (rq5Var != null) {
                    ArrayList arrayList5 = rq5Var.v;
                    hashMap.remove(str);
                    dr5Var.h.remove(str);
                    ArrayList arrayList6 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                        String str2 = (String) rq5Var.x.get(i3);
                        String str3 = (String) rq5Var.y.get(i3);
                        int intValue = ((Integer) rq5Var.z.get(i3)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList5.get(i3);
                        int intValue2 = ((Integer) rq5Var.w.get(i3)).intValue();
                        rq5 rq5Var2 = (rq5) r6.get(str2);
                        if (rq5Var2 == null) {
                            rq5Var2 = new rq5(dr5Var);
                            rq5Var2.a = rq5Var.a;
                            rq5Var2.h = rq5Var.h;
                            rq5Var2.o = rq5Var.o;
                            rq5Var2.p = file;
                            rq5Var2.j = rq5Var.j;
                            rq5Var2.c = rq5Var.c;
                            rq5Var2.d = str2;
                            rq5Var2.n = rq5Var.n;
                            rq5Var2.i = rq5Var.i;
                            rq5Var2.m = intValue;
                            rq5Var2.g = rq5Var.g;
                            rq5Var2.r = rq5Var.r;
                            rq5Var2.u = new sq5(dr5Var, rq5Var2);
                            rq5Var2.f = str3;
                            rq5Var2.l = rq5Var.l;
                            r6.put(str2, rq5Var2);
                            dr5Var.j.add(dr5.j(str2));
                            arrayList6.add(rq5Var2.u);
                        }
                        rq5Var2.a(imageReceiver, str2, str3, intValue, intValue2);
                    }
                    for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                        sq5 sq5Var = (sq5) arrayList6.get(i4);
                        rq5 rq5Var3 = sq5Var.c;
                        if (rq5Var3.m == 1) {
                            dr5Var.q.b(sq5Var);
                        } else {
                            qy2 qy2Var = dr5Var.p;
                            boolean z = rq5Var3.a;
                            if (!z) {
                                qy2Var.getClass();
                                sq5Var = new zq3(z ? 1 : 0, sq5Var);
                            }
                            ((yq3) qy2Var.b).execute(sq5Var);
                        }
                    }
                    break;
                }
                break;
            default:
                ?? r1 = (da6) this.c;
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.d;
                byte b3 = this.b;
                String str4 = (String) this.e;
                r1.c();
                ArrayList arrayList7 = null;
                if (b3 == 1) {
                    arrayList = notificationsSettingsActivity.d;
                } else if (b3 != 0) {
                    if (b3 == 4) {
                        arrayList2 = null;
                    } else if (b3 == 3) {
                        arrayList7 = notificationsSettingsActivity.h;
                        arrayList2 = notificationsSettingsActivity.n;
                    } else {
                        arrayList = notificationsSettingsActivity.f;
                    }
                    NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = new NotificationsCustomSettingsActivity(b3, arrayList7, arrayList2, false);
                    notificationsCustomSettingsActivity.H = true;
                    notificationsCustomSettingsActivity.q0(false);
                    r1.u(notificationsCustomSettingsActivity, false);
                    if ("show".equalsIgnoreCase(str4)) {
                        r1.x("showRow");
                    }
                    if ("new".equalsIgnoreCase(str4)) {
                        r1.x("newRow");
                    }
                    if ("important".equalsIgnoreCase(str4)) {
                        r1.x("importantRow");
                    }
                    if ("messages".equalsIgnoreCase(str4)) {
                        r1.x("messagesRow");
                    }
                    if ("stories".equalsIgnoreCase(str4)) {
                        r1.x("storiesRow");
                    }
                    if ("preview".equalsIgnoreCase(str4)) {
                        r1.x("previewRow");
                    }
                    if ("show-sender".equalsIgnoreCase(str4)) {
                        r1.x("showSenderRow");
                    }
                    if ("sound".equalsIgnoreCase(str4)) {
                        r1.x("soundRow");
                    }
                    if ("add-exception".equalsIgnoreCase(str4)) {
                        r1.x("addExceptionRow");
                    }
                    if ("delete-exceptions".equalsIgnoreCase(str4)) {
                        r1.x("deleteExceptionsRow");
                    }
                    if ("light-color".equalsIgnoreCase(str4)) {
                        r1.x("lightColorRow");
                    }
                    if ("vibrate".equalsIgnoreCase(str4)) {
                        r1.x("vibrateRow");
                    }
                    if ("popup".equalsIgnoreCase(str4)) {
                        r1.x("popupRow");
                    }
                    if (!"priority".equalsIgnoreCase(str4)) {
                        r1.x("priorityRow");
                        break;
                    }
                } else {
                    arrayList = notificationsSettingsActivity.e;
                }
                arrayList7 = arrayList;
                arrayList2 = null;
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity2 = new NotificationsCustomSettingsActivity(b3, arrayList7, arrayList2, false);
                notificationsCustomSettingsActivity2.H = true;
                notificationsCustomSettingsActivity2.q0(false);
                r1.u(notificationsCustomSettingsActivity2, false);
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
