// default package

import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class v76 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Serializable n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ v76(zz6 zz6Var, wqe wqeVar, sp6 sp6Var, AtomicInteger atomicInteger, Runnable runnable, int i, xqe xqeVar, sp6 sp6Var2, sp6 sp6Var3, boolean z, long j) {
        this.e = zz6Var;
        this.f = wqeVar;
        this.h = sp6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = xqeVar;
        this.w = sp6Var2;
        this.x = sp6Var3;
        this.c = z;
        this.d = j;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x013b A[Catch: Exception -> 0x0377, TryCatch #1 {Exception -> 0x0377, blocks: (B:21:0x00a2, B:25:0x0206, B:33:0x01a2, B:34:0x00d7, B:36:0x0135, B:38:0x013b, B:40:0x0141, B:42:0x0173, B:43:0x0178, B:45:0x0180, B:47:0x018f, B:51:0x019b, B:53:0x0107, B:55:0x01ae, B:57:0x01bf, B:60:0x01d1, B:65:0x01dd, B:67:0x01e3, B:69:0x01f2, B:78:0x021a, B:80:0x0229, B:81:0x0231, B:83:0x0237, B:84:0x0244, B:86:0x025c, B:88:0x0266, B:90:0x026c, B:92:0x02aa, B:94:0x035c, B:99:0x02c5, B:104:0x0307, B:106:0x030d, B:112:0x0319, B:117:0x034f, B:119:0x0355, B:125:0x0368, B:128:0x0373), top: B:20:0x00a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x019b A[Catch: Exception -> 0x0377, TryCatch #1 {Exception -> 0x0377, blocks: (B:21:0x00a2, B:25:0x0206, B:33:0x01a2, B:34:0x00d7, B:36:0x0135, B:38:0x013b, B:40:0x0141, B:42:0x0173, B:43:0x0178, B:45:0x0180, B:47:0x018f, B:51:0x019b, B:53:0x0107, B:55:0x01ae, B:57:0x01bf, B:60:0x01d1, B:65:0x01dd, B:67:0x01e3, B:69:0x01f2, B:78:0x021a, B:80:0x0229, B:81:0x0231, B:83:0x0237, B:84:0x0244, B:86:0x025c, B:88:0x0266, B:90:0x026c, B:92:0x02aa, B:94:0x035c, B:99:0x02c5, B:104:0x0307, B:106:0x030d, B:112:0x0319, B:117:0x034f, B:119:0x0355, B:125:0x0368, B:128:0x0373), top: B:20:0x00a2 }] */
    /* JADX WARN: Type inference failed for: r0v59, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r0v62, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v71 */
    /* JADX WARN: Type inference failed for: r0v72 */
    /* JADX WARN: Type inference failed for: r18v1, types: [ph0, zz6] */
    /* JADX WARN: Type inference failed for: r1v21, types: [cn7] */
    /* JADX WARN: Type inference failed for: r1v27, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r5v56, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v59, types: [java.lang.Object, org.telegram.tgnet.TLRPC$Message] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [org.telegram.tgnet.TLMethod, std] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v17, types: [org.telegram.tgnet.ConnectionsManager] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9, types: [long] */
    /* JADX WARN: Type inference failed for: r8v55, types: [org.telegram.tgnet.ConnectionsManager] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0196 -> B:33:0x0105). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        v76 v76Var;
        char c;
        final Runnable runnable;
        xqe xqeVar;
        final long j;
        int i;
        int i2;
        int i3;
        sp6 sp6Var;
        ArrayList arrayList;
        int i4;
        int i5;
        ?? r2;
        ?? r0;
        String str;
        ArrayList arrayList2;
        String str2;
        ArrayList arrayList3;
        v76 v76Var2 = this;
        byte b = v76Var2.a;
        Object obj = v76Var2.x;
        Object obj2 = v76Var2.w;
        Object obj3 = v76Var2.s;
        Object obj4 = v76Var2.r;
        Serializable serializable = v76Var2.n;
        Object obj5 = v76Var2.h;
        Object obj6 = v76Var2.f;
        Object obj7 = v76Var2.e;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                String str3 = (String) obj6;
                TLRPC.TL_chatAdminRights tL_chatAdminRights2 = (TLRPC.TL_chatAdminRights) obj4;
                String str4 = (String) obj5;
                bxb bxbVar = (bxb) obj3;
                an3 an3Var = (an3) obj2;
                k2d k2dVar = (k2d) obj;
                String str5 = (String) serializable;
                String str6 = LaunchActivity.I1;
                if (str3 != null) {
                    String[] split = str3.split("\\+| ");
                    tL_chatAdminRights = new TLRPC.TL_chatAdminRights();
                    for (String str7 : split) {
                        str7.getClass();
                        char c2 = 65535;
                        switch (str7.hashCode()) {
                            case -2110462504:
                                if (str7.equals("ban_users")) {
                                    c2 = 0;
                                    break;
                                }
                                break;
                            case -2095811475:
                                if (str7.equals("anonymous")) {
                                    c2 = 1;
                                    break;
                                }
                                break;
                            case -1654794275:
                                if (str7.equals("change_info")) {
                                    c2 = 2;
                                    break;
                                }
                                break;
                            case -1593320096:
                                if (str7.equals("delete_messages")) {
                                    c = 3;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case -939200543:
                                if (str7.equals("edit_messages")) {
                                    c = 4;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 22162680:
                                if (str7.equals("manage_call")) {
                                    c = 5;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 22169074:
                                if (str7.equals("manage_chat")) {
                                    c = 6;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 106069776:
                                if (str7.equals("other")) {
                                    c = 7;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 323243326:
                                if (str7.equals("manage_topics")) {
                                    c = '\b';
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 449085338:
                                if (str7.equals("promote_members")) {
                                    c = '\t';
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 632157522:
                                if (str7.equals("invite_users")) {
                                    c = '\n';
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 703163861:
                                if (str7.equals("manage_topic")) {
                                    c = 11;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 758599179:
                                if (str7.equals("post_messages")) {
                                    c = '\f';
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 1357805750:
                                if (str7.equals("pin_messages")) {
                                    c = '\r';
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 1529816162:
                                if (str7.equals("add_admins")) {
                                    c = 14;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 1542893206:
                                if (str7.equals("restrict_members")) {
                                    c = 15;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 1641337725:
                                if (str7.equals("manage_video_chats")) {
                                    c = 16;
                                    c2 = c;
                                    break;
                                }
                                break;
                        }
                        switch (c2) {
                            case 0:
                            case 15:
                                tL_chatAdminRights.ban_users = true;
                                break;
                            case 1:
                                tL_chatAdminRights.anonymous = true;
                                break;
                            case 2:
                                tL_chatAdminRights.change_info = true;
                                break;
                            case 3:
                                tL_chatAdminRights.delete_messages = true;
                                break;
                            case 4:
                                tL_chatAdminRights.edit_messages = true;
                                break;
                            case 5:
                            case 16:
                                tL_chatAdminRights.manage_call = true;
                                break;
                            case 6:
                            case 7:
                                tL_chatAdminRights.other = true;
                                break;
                            case '\b':
                            case 11:
                                tL_chatAdminRights.manage_topics = true;
                                break;
                            case '\t':
                            case 14:
                                tL_chatAdminRights.add_admins = true;
                                break;
                            case '\n':
                                tL_chatAdminRights.invite_users = true;
                                break;
                            case '\f':
                                tL_chatAdminRights.post_messages = true;
                                break;
                            case '\r':
                                tL_chatAdminRights.pin_messages = true;
                                break;
                        }
                    }
                } else {
                    tL_chatAdminRights = null;
                }
                if (tL_chatAdminRights == null) {
                    if (tL_chatAdminRights2 == null) {
                        v76Var = this;
                        tL_chatAdminRights2 = null;
                    }
                    v76Var = this;
                } else if (tL_chatAdminRights2 == null) {
                    v76Var = this;
                    tL_chatAdminRights2 = tL_chatAdminRights;
                } else {
                    tL_chatAdminRights2.change_info = tL_chatAdminRights.change_info || tL_chatAdminRights2.change_info;
                    tL_chatAdminRights2.post_messages = tL_chatAdminRights.post_messages || tL_chatAdminRights2.post_messages;
                    tL_chatAdminRights2.edit_messages = tL_chatAdminRights.edit_messages || tL_chatAdminRights2.edit_messages;
                    tL_chatAdminRights2.add_admins = tL_chatAdminRights.add_admins || tL_chatAdminRights2.add_admins;
                    tL_chatAdminRights2.delete_messages = tL_chatAdminRights.delete_messages || tL_chatAdminRights2.delete_messages;
                    tL_chatAdminRights2.ban_users = tL_chatAdminRights.ban_users || tL_chatAdminRights2.ban_users;
                    tL_chatAdminRights2.invite_users = tL_chatAdminRights.invite_users || tL_chatAdminRights2.invite_users;
                    tL_chatAdminRights2.pin_messages = tL_chatAdminRights.pin_messages || tL_chatAdminRights2.pin_messages;
                    tL_chatAdminRights2.manage_call = tL_chatAdminRights.manage_call || tL_chatAdminRights2.manage_call;
                    tL_chatAdminRights2.anonymous = tL_chatAdminRights.anonymous || tL_chatAdminRights2.anonymous;
                    tL_chatAdminRights2.other = tL_chatAdminRights.other || tL_chatAdminRights2.other;
                    v76Var = this;
                }
                boolean z = v76Var.c;
                int i6 = v76Var.b;
                if (!z || tL_chatAdminRights != null || TextUtils.isEmpty(str4)) {
                    mf2 mf2Var = new mf2(k2dVar.id, -v76Var.d, tL_chatAdminRights2, null, null, str5, 2, true, !z, str4);
                    mf2Var.b1 = new t86(an3Var, i6);
                    ((ActionBarLayout) launchActivity.O()).T(mf2Var, false);
                    break;
                } else {
                    mk7.w1(launchActivity.S).k(bxbVar.id, k2dVar, str4, an3Var, true, new ww6(launchActivity, i6, bxbVar, an3Var, (byte) 29), null);
                    break;
                }
                break;
            default:
                zz6 zz6Var = (zz6) obj7;
                sp6 sp6Var2 = (sp6) obj5;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                ?? r7 = (Runnable) obj4;
                int i7 = v76Var2.b;
                xqe xqeVar2 = (xqe) obj3;
                sp6 sp6Var3 = (sp6) obj2;
                sp6 sp6Var4 = (sp6) obj;
                xqe.a((wqe) obj6);
                try {
                    zz6Var.getMessagesController().S1().k.c(sp6Var2, new dn6(atomicInteger, (Object) r7, (byte) 23), i7, true, xqeVar2);
                    xqeVar = xqeVar2;
                } catch (Exception e) {
                    e = e;
                    runnable = r7;
                }
                if (!sp6Var3.i()) {
                    wqe d = xqe.d(xqeVar, "loadReplyMessagesForMessages: getting reply messages");
                    zz6 zz6Var2 = zz6Var;
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    ArrayList arrayList8 = new ArrayList();
                    int m = sp6Var3.m();
                    runnable = r7;
                    int i8 = 0;
                    while (true) {
                        final boolean z2 = v76Var2.c;
                        final AtomicInteger atomicInteger2 = atomicInteger;
                        r7 = v76Var2.d;
                        wqe wqeVar = d;
                        String str8 = ",";
                        if (i8 < m) {
                            int i9 = m;
                            zz6 zz6Var3 = zz6Var2;
                            try {
                                long j2 = sp6Var3.j(i8);
                                ArrayList arrayList9 = (ArrayList) sp6Var4.f(-j2);
                                if (arrayList9 == null) {
                                    i3 = i7;
                                    i2 = i8;
                                    sp6Var = sp6Var3;
                                    arrayList = arrayList5;
                                } else {
                                    i2 = i8;
                                    int i10 = 2;
                                    for (int i11 = 0; i11 < i10; i11 = i5 + 1) {
                                        sp6 sp6Var5 = sp6Var3;
                                        if (i11 != 1) {
                                            i4 = i7;
                                            i5 = i11;
                                            SQLiteDatabase sQLiteDatabase = zz6Var3.getMessagesStorage().b;
                                            Locale locale = Locale.US;
                                            r2 = 0;
                                            r0 = sQLiteDatabase.queryFinalized("SELECT data, mid, date, uid FROM messages_v2 WHERE mid IN(" + TextUtils.join(str8, arrayList9) + ") AND uid = " + r7, new Object[0]);
                                            if (r0.next()) {
                                            }
                                        } else if (z2) {
                                            SQLiteDatabase sQLiteDatabase2 = zz6Var3.getMessagesStorage().b;
                                            Locale locale2 = Locale.US;
                                            i5 = i11;
                                            String join = TextUtils.join(str8, arrayList9);
                                            ?? sb = new StringBuilder();
                                            i4 = i7;
                                            sb.append("SELECT data, mid, date, uid FROM scheduled_messages_v2 WHERE mid IN(");
                                            sb.append(join);
                                            sb.append(") AND uid = ");
                                            sb.append(r7);
                                            SQLiteCursor sQLiteCursor = sQLiteDatabase2.queryFinalized(sb.toString(), new Object[0]);
                                            r2 = 0;
                                            r0 = sQLiteCursor;
                                            if (r0.next()) {
                                                ?? byteBufferValue = r0.byteBufferValue(r2);
                                                if (byteBufferValue != 0) {
                                                    ?? TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r2), r2);
                                                    str2 = str8;
                                                    arrayList3 = arrayList5;
                                                    TLdeserialize.readAttachPath(byteBufferValue, zz6Var3.getUserConfig().n);
                                                    byteBufferValue.reuse();
                                                    TLdeserialize.id = r0.intValue(1);
                                                    TLdeserialize.date = r0.intValue(2);
                                                    TLdeserialize.dialog_id = r7;
                                                    cn7.d(TLdeserialize, arrayList7, arrayList8, null);
                                                    arrayList4.add(TLdeserialize);
                                                    ukc ukcVar = TLdeserialize.peer_id;
                                                    long j3 = ukcVar != null ? ukcVar.channel_id : 0L;
                                                    ArrayList arrayList10 = (ArrayList) sp6Var4.f(j3);
                                                    if (arrayList10 != null) {
                                                        arrayList10.remove(Integer.valueOf(TLdeserialize.id));
                                                        if (arrayList10.isEmpty()) {
                                                            sp6Var4.l(j3);
                                                        }
                                                    }
                                                } else {
                                                    str2 = str8;
                                                    arrayList3 = arrayList5;
                                                }
                                                arrayList5 = arrayList3;
                                                str8 = str2;
                                                sQLiteCursor = r0;
                                                r2 = 0;
                                                r0 = sQLiteCursor;
                                                if (r0.next()) {
                                                }
                                            } else {
                                                str = str8;
                                                arrayList2 = arrayList5;
                                                i10 = 2;
                                                r0.dispose();
                                                arrayList5 = arrayList2;
                                                sp6Var3 = sp6Var5;
                                                i7 = i4;
                                                str8 = str;
                                            }
                                        } else {
                                            i4 = i7;
                                            str = str8;
                                            i5 = i11;
                                            i10 = 2;
                                            arrayList2 = arrayList5;
                                            arrayList5 = arrayList2;
                                            sp6Var3 = sp6Var5;
                                            i7 = i4;
                                            str8 = str;
                                        }
                                    }
                                    i3 = i7;
                                    sp6Var = sp6Var3;
                                    arrayList = arrayList5;
                                    ArrayList arrayList11 = new ArrayList();
                                    int size = arrayList9.size();
                                    int i12 = 0;
                                    while (i12 < size) {
                                        Object obj8 = arrayList9.get(i12);
                                        i12++;
                                        int intValue = ((Integer) obj8).intValue();
                                        if (dc7.t3(intValue)) {
                                            arrayList11.add(Integer.valueOf(dc7.T(intValue)));
                                        }
                                    }
                                    if (!arrayList11.isEmpty()) {
                                        ArrayList a0 = zz6Var3.getMessagesStorage().a0(arrayList11, r7);
                                        int size2 = a0.size();
                                        int i13 = 0;
                                        while (i13 < size2) {
                                            Object obj9 = a0.get(i13);
                                            i13++;
                                            TLRPC.TL_message b2 = v74.b((k2c) obj9);
                                            cn7.d(b2, arrayList7, arrayList8, null);
                                            arrayList4.add(b2);
                                        }
                                    }
                                }
                                i8 = i2 + 1;
                                arrayList5 = arrayList;
                                zz6Var2 = zz6Var3;
                                m = i9;
                                sp6Var3 = sp6Var;
                                d = wqeVar;
                                atomicInteger = atomicInteger2;
                                i7 = i3;
                                v76Var2 = this;
                            } catch (Exception e2) {
                                e = e2;
                            }
                        } else {
                            int i14 = i7;
                            sp6 sp6Var6 = sp6Var3;
                            final ?? r18 = zz6Var2;
                            ArrayList arrayList12 = arrayList5;
                            if (!arrayList7.isEmpty()) {
                                r18.getMessagesStorage().o0(arrayList7, arrayList12, false);
                            }
                            if (!arrayList8.isEmpty()) {
                                r18.getMessagesStorage().T(TextUtils.join(",", arrayList8), arrayList6);
                            }
                            sp6 sp6Var7 = sp6Var6;
                            r18.o(arrayList4, sp6Var7, arrayList12, arrayList6, r7, true);
                            long j4 = r7;
                            if (sp6Var4.i()) {
                                xqe.a(wqeVar);
                                if (atomicInteger2.decrementAndGet() == 0 && runnable != null) {
                                    nm.h3(runnable);
                                }
                            } else {
                                xqe.a(wqeVar);
                                int m2 = sp6Var4.m();
                                int i15 = 0;
                                r7 = r7;
                                while (i15 < m2) {
                                    final long j5 = sp6Var4.j(i15);
                                    if (z2) {
                                        final wqe d2 = xqe.d(xqeVar, "loadReplyMessagesForMessages: load scheduled");
                                        final y2e y2eVar = new y2e();
                                        y2eVar.peer = r18.getMessagesController().n1(j4);
                                        y2eVar.id = (ArrayList) sp6Var4.n(i15);
                                        r7 = r18.getConnectionsManager();
                                        final long j6 = j4;
                                        final xqe xqeVar3 = xqeVar;
                                        final sp6 sp6Var8 = sp6Var7;
                                        j = j6;
                                        sp6Var7 = sp6Var8;
                                        xqeVar = xqeVar3;
                                        int sendRequest = r7.sendRequest(y2eVar, new RequestDelegate() { // from class: rx6
                                            /* JADX WARN: Multi-variable type inference failed */
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                Runnable runnable2;
                                                ArrayList<TLRPC.Message> arrayList13;
                                                ArrayList<TLRPC.Message> arrayList14;
                                                y1e y1eVar;
                                                xqe.a(d2);
                                                if (tL_error == null) {
                                                    final ifd ifdVar = (ifd) tLObject;
                                                    int i16 = 0;
                                                    int i17 = 0;
                                                    while (true) {
                                                        int size3 = ifdVar.messages.size();
                                                        arrayList13 = ifdVar.messages;
                                                        if (i17 >= size3) {
                                                            break;
                                                        }
                                                        if (arrayList13.get(i17) instanceof TLRPC.TL_messageEmpty) {
                                                            ifdVar.messages.remove(i17);
                                                            i17--;
                                                        }
                                                        i17++;
                                                    }
                                                    int size4 = arrayList13.size();
                                                    y2e y2eVar2 = y2eVar;
                                                    int size5 = y2eVar2.id.size();
                                                    final zz6 zz6Var4 = zz6.this;
                                                    final long j7 = j5;
                                                    final long j8 = j6;
                                                    final sp6 sp6Var9 = sp6Var8;
                                                    final boolean z3 = z2;
                                                    if (size4 < size5) {
                                                        if (j7 != 0) {
                                                            std stdVar = new std();
                                                            stdVar.channel = zz6Var4.getMessagesController().j1(j7);
                                                            stdVar.id = mk7.m1(y2eVar2.id);
                                                            y1eVar = stdVar;
                                                        } else {
                                                            y1e y1eVar2 = new y1e();
                                                            y1eVar2.id = mk7.m1(y2eVar2.id);
                                                            y1eVar = y1eVar2;
                                                        }
                                                        zz6Var4.getConnectionsManager().sendRequest(y1eVar, new RequestDelegate() { // from class: sy6
                                                            @Override // org.telegram.tgnet.RequestDelegate
                                                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                                                if (tL_error != null) {
                                                                    return;
                                                                }
                                                                ifd ifdVar2 = (ifd) tLObject2;
                                                                ifd ifdVar3 = ifdVar;
                                                                ifdVar3.messages.addAll(ifdVar2.messages);
                                                                ifdVar3.users.addAll(ifdVar2.users);
                                                                ifdVar3.chats.addAll(ifdVar2.chats);
                                                                int i18 = 0;
                                                                while (true) {
                                                                    int size6 = ifdVar3.messages.size();
                                                                    ArrayList<TLRPC.Message> arrayList15 = ifdVar3.messages;
                                                                    long j9 = j8;
                                                                    if (i18 >= size6) {
                                                                        dc7.c0(arrayList15, j7);
                                                                        zt5.T(ifdVar3.messages);
                                                                        ArrayList<TLRPC.Message> arrayList16 = ifdVar3.messages;
                                                                        ArrayList<k2d> arrayList17 = ifdVar3.users;
                                                                        ArrayList<bxb> arrayList18 = ifdVar3.chats;
                                                                        zz6 zz6Var5 = zz6.this;
                                                                        sp6 sp6Var10 = sp6Var9;
                                                                        zz6Var5.o(arrayList16, sp6Var10, arrayList17, arrayList18, j9, false);
                                                                        zz6Var5.getMessagesStorage().s1(ifdVar3.users, ifdVar3.chats, true, true);
                                                                        zz6Var5.Y1(sp6Var10, ifdVar3.messages, z3);
                                                                        return;
                                                                    }
                                                                    TLRPC.Message message = arrayList15.get(i18);
                                                                    if (message.dialog_id == 0) {
                                                                        message.dialog_id = j9;
                                                                    }
                                                                    i18++;
                                                                }
                                                            }
                                                        });
                                                    } else {
                                                        while (true) {
                                                            int size6 = ifdVar.messages.size();
                                                            arrayList14 = ifdVar.messages;
                                                            if (i16 >= size6) {
                                                                break;
                                                            }
                                                            TLRPC.Message message = arrayList14.get(i16);
                                                            if (message.dialog_id == 0) {
                                                                message.dialog_id = j8;
                                                            }
                                                            i16++;
                                                        }
                                                        dc7.c0(arrayList14, j7);
                                                        zt5.T(ifdVar.messages);
                                                        zz6Var4.o(ifdVar.messages, sp6Var9, ifdVar.users, ifdVar.chats, j8, false);
                                                        zz6Var4.getMessagesStorage().s1(ifdVar.users, ifdVar.chats, true, true);
                                                        zz6Var4.Y1(sp6Var9, ifdVar.messages, z3);
                                                    }
                                                } else {
                                                    xqe.c(xqeVar3, "getScheduledMessages error: " + tL_error.code + " " + tL_error.text);
                                                }
                                                if (atomicInteger2.decrementAndGet() != 0 || (runnable2 = runnable) == null) {
                                                    return;
                                                }
                                                nm.h3(runnable2);
                                            }
                                        });
                                        if (i14 != 0) {
                                            i = i14;
                                            r18.getConnectionsManager().bindRequestToGuid(sendRequest, i);
                                        } else {
                                            i = i14;
                                        }
                                    } else {
                                        j = j4;
                                        i = i14;
                                        if (j5 != 0) {
                                            final wqe d3 = xqe.d(xqeVar, "loadReplyMessagesForMessages: load channel messages");
                                            r7 = new std();
                                            r7.channel = r18.getMessagesController().j1(j5);
                                            r7.id = mk7.m1((ArrayList) sp6Var4.n(i15));
                                            ?? connectionsManager = r18.getConnectionsManager();
                                            final sp6 sp6Var9 = sp6Var7;
                                            final boolean z3 = z2;
                                            final AtomicInteger atomicInteger3 = atomicInteger2;
                                            final Runnable runnable2 = runnable;
                                            final xqe xqeVar4 = xqeVar;
                                            try {
                                                RequestDelegate requestDelegate = new RequestDelegate() { // from class: sx6
                                                    @Override // org.telegram.tgnet.RequestDelegate
                                                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                        Runnable runnable3;
                                                        ArrayList<TLRPC.Message> arrayList13;
                                                        long j7;
                                                        xqe.a(d3);
                                                        if (tL_error == null) {
                                                            ifd ifdVar = (ifd) tLObject;
                                                            int i16 = 0;
                                                            while (true) {
                                                                int size3 = ifdVar.messages.size();
                                                                arrayList13 = ifdVar.messages;
                                                                j7 = j;
                                                                if (i16 >= size3) {
                                                                    break;
                                                                }
                                                                TLRPC.Message message = arrayList13.get(i16);
                                                                if (message.dialog_id == 0) {
                                                                    message.dialog_id = j7;
                                                                }
                                                                i16++;
                                                            }
                                                            dc7.c0(arrayList13, j5);
                                                            zt5.T(ifdVar.messages);
                                                            ArrayList<TLRPC.Message> arrayList14 = ifdVar.messages;
                                                            ArrayList<k2d> arrayList15 = ifdVar.users;
                                                            ArrayList<bxb> arrayList16 = ifdVar.chats;
                                                            zz6 zz6Var4 = zz6.this;
                                                            sp6 sp6Var10 = sp6Var9;
                                                            zz6Var4.o(arrayList14, sp6Var10, arrayList15, arrayList16, j7, false);
                                                            zz6Var4.getMessagesStorage().s1(ifdVar.users, ifdVar.chats, true, true);
                                                            zz6Var4.Y1(sp6Var10, ifdVar.messages, z3);
                                                        } else {
                                                            xqe.c(xqeVar4, "channels.getMessages error: " + tL_error.code + " " + tL_error.text);
                                                        }
                                                        if (atomicInteger3.decrementAndGet() != 0 || (runnable3 = runnable2) == null) {
                                                            return;
                                                        }
                                                        nm.h3(runnable3);
                                                    }
                                                };
                                                sp6Var7 = sp6Var9;
                                                xqeVar = xqeVar4;
                                                runnable = runnable2;
                                                z2 = z3;
                                                atomicInteger2 = atomicInteger3;
                                                int sendRequest2 = connectionsManager.sendRequest(r7, requestDelegate);
                                                if (i != 0) {
                                                    r18.getConnectionsManager().bindRequestToGuid(sendRequest2, i);
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                runnable = runnable2;
                                            }
                                        } else {
                                            wqe d4 = xqe.d(xqeVar, "loadReplyMessagesForMessages: load messages");
                                            y1e y1eVar = new y1e();
                                            y1eVar.id = mk7.m1((ArrayList) sp6Var4.n(i15));
                                            ConnectionsManager connectionsManager2 = r18.getConnectionsManager();
                                            xqe xqeVar5 = xqeVar;
                                            sp6 sp6Var10 = sp6Var7;
                                            boolean z4 = z2;
                                            AtomicInteger atomicInteger4 = atomicInteger2;
                                            Runnable runnable3 = runnable;
                                            try {
                                                tx6 tx6Var = new tx6((zz6) r18, d4, j, sp6Var10, z4, xqeVar5, atomicInteger4, runnable3);
                                                sp6Var7 = sp6Var10;
                                                xqeVar = xqeVar5;
                                                atomicInteger2 = atomicInteger4;
                                                runnable = runnable3;
                                                z2 = z4;
                                                int sendRequest3 = connectionsManager2.sendRequest(y1eVar, tx6Var);
                                                if (i != 0) {
                                                    r18.getConnectionsManager().bindRequestToGuid(sendRequest3, i);
                                                }
                                            } catch (Exception e4) {
                                                e = e4;
                                                runnable = runnable3;
                                            }
                                        }
                                    }
                                    i15++;
                                    i14 = i;
                                    j4 = j;
                                    r7 = r7;
                                }
                            }
                        }
                        if (runnable != null) {
                            nm.h3(runnable);
                        }
                        ug4.g(e, true);
                        break;
                    }
                } else {
                    xqe.c(xqeVar, "loadReplyMessagesForMessages: empty replyMessageOwners");
                    if (atomicInteger.decrementAndGet() == 0 && r7 != 0) {
                        nm.h3(r7);
                    }
                }
                break;
        }
    }

    public /* synthetic */ v76(LaunchActivity launchActivity, String str, TLRPC.TL_chatAdminRights tL_chatAdminRights, boolean z, String str2, int i, bxb bxbVar, an3 an3Var, k2d k2dVar, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = tL_chatAdminRights;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = bxbVar;
        this.w = an3Var;
        this.x = k2dVar;
        this.d = j;
        this.n = str3;
    }
}
