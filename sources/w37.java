// default package

import android.app.Activity;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class w37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ w37(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r12 != null) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0121 A[Catch: Exception -> 0x012a, TryCatch #2 {Exception -> 0x012a, blocks: (B:3:0x000e, B:5:0x0015, B:8:0x001e, B:10:0x002b, B:11:0x002e, B:13:0x003b, B:15:0x0043, B:17:0x0054, B:19:0x005a, B:21:0x0062, B:23:0x006a, B:58:0x010b, B:60:0x0110, B:61:0x0113, B:66:0x0121, B:68:0x0126, B:69:0x0129), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0126 A[Catch: Exception -> 0x012a, TryCatch #2 {Exception -> 0x012a, blocks: (B:3:0x000e, B:5:0x0015, B:8:0x001e, B:10:0x002b, B:11:0x002e, B:13:0x003b, B:15:0x0043, B:17:0x0054, B:19:0x005a, B:21:0x0062, B:23:0x006a, B:58:0x010b, B:60:0x0110, B:61:0x0113, B:66:0x0121, B:68:0x0126, B:69:0x0129), top: B:2:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        BufferedInputStream bufferedInputStream;
        ZipOutputStream zipOutputStream;
        ee eeVar = (ee) this.b;
        Activity activity = (Activity) this.d;
        RectF rectF = ProfileActivity.v7;
        try {
            File Q0 = cm.Q0();
            byte b = 0;
            if (Q0 == null) {
                cm.f3(new fd(eeVar, b));
                return;
            }
            File file = new File(Q0, "logs.zip");
            if (file.exists()) {
                file.delete();
            }
            ArrayList arrayList = new ArrayList();
            for (File file2 : Q0.listFiles()) {
                arrayList.add(file2);
            }
            File file3 = new File(a.h(), "malformed_database/");
            if (file3.exists() && file3.isDirectory()) {
                for (File file4 : file3.listFiles()) {
                    arrayList.add(file4);
                }
            }
            boolean z = true;
            boolean[] zArr = new boolean[1];
            long currentTimeMillis = System.currentTimeMillis();
            try {
                zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
                try {
                    byte[] bArr = new byte[65536];
                    int i = 0;
                    while (i < arrayList.size()) {
                        File file5 = (File) arrayList.get(i);
                        boolean z2 = z;
                        if ((file5.getName().contains("cache4") || ((!this.c && !file5.getName().contains("_mtproto")) || currentTimeMillis - file5.lastModified() <= 86400000)) && file5.exists() && !file5.isDirectory()) {
                            bufferedInputStream = new BufferedInputStream(new FileInputStream(file5), 65536);
                            try {
                                try {
                                    zipOutputStream.putNextEntry(new ZipEntry(file5.getName()));
                                    while (true) {
                                        int read = bufferedInputStream.read(bArr, 0, 65536);
                                        if (read == -1) {
                                            break;
                                        } else {
                                            zipOutputStream.write(bArr, 0, read);
                                        }
                                    }
                                    bufferedInputStream.close();
                                } catch (Exception e) {
                                    e = e;
                                    e.printStackTrace();
                                    if (bufferedInputStream != null) {
                                        bufferedInputStream.close();
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                if (bufferedInputStream != null) {
                                    bufferedInputStream.close();
                                }
                                if (zipOutputStream != null) {
                                    zipOutputStream.close();
                                }
                                throw th;
                            }
                        }
                        i++;
                        z = z2;
                    }
                    zArr[0] = z;
                } catch (Exception e2) {
                    e = e2;
                    bufferedInputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream = null;
                    if (bufferedInputStream != null) {
                    }
                    if (zipOutputStream != null) {
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                bufferedInputStream = null;
                zipOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = null;
                zipOutputStream = null;
            }
            zipOutputStream.close();
            cm.f3(new y49((Object) eeVar, (Object) zArr, (Object) activity, (Object) file, (byte) 4));
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    private final void b() {
        it9 it9Var = (it9) this.b;
        c55 c55Var = (c55) this.d;
        it9Var.getClass();
        ArrayList arrayList = new ArrayList();
        ys9 ys9Var = it9Var.d;
        int i = 0;
        if (this.c) {
            ArrayList arrayList2 = ys9Var.i;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj;
                y45 y45Var = new y45();
                int i2 = stargiftattributebackdrop.backdrop_id;
                y45Var.a = i2;
                y45Var.b = stargiftattributebackdrop.name;
                y45Var.e = stargiftattributebackdrop;
                Integer num = (Integer) ys9Var.p.get(Integer.valueOf(i2));
                y45Var.c = num == null ? -1 : num.intValue();
                arrayList.add(y45Var);
            }
        } else {
            ArrayList arrayList3 = ys9Var.j;
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj2;
                TLRPC.Document document = stargiftattributepattern.document;
                if (document != null) {
                    y45 y45Var2 = new y45();
                    long j = document.id;
                    y45Var2.a = j;
                    y45Var2.b = stargiftattributepattern.name;
                    y45Var2.d = document;
                    Integer num2 = (Integer) ys9Var.q.get(Long.valueOf(j));
                    y45Var2.c = num2 == null ? -1 : num2.intValue();
                    arrayList.add(y45Var2);
                }
            }
        }
        c55Var.D0(arrayList);
    }

    private final void c() {
        ky9 ky9Var = (ky9) this.b;
        t1a t1aVar = (t1a) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        v1a v1aVar = t1aVar.w;
        Iterator it = t1aVar.L.iterator();
        while (it.hasNext()) {
            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
            w1a m = v1aVar.m(pagetablecell);
            if (m == null) {
                boolean z3 = true;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k1c.h(pagetablecell));
                if (spannableStringBuilder.length() <= 0 || (i2a.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                    z3 = false;
                }
                k1c.l(pagetablecell, z2);
                if (z) {
                    if (z3) {
                        i2a.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                } else if (spannableStringBuilder.length() > 0) {
                    i2a.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                }
                k1c.d(pagetablecell, spannableStringBuilder);
            } else if (m.b != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m.a.getText());
                boolean z4 = spannableStringBuilder2.length() > 0 && (i2a.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) != 0;
                k1c.l(m.b, z2);
                if (z) {
                    if (z4) {
                        i2a.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                    }
                } else if (spannableStringBuilder2.length() > 0) {
                    i2a.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                }
                k1c.d(m.b, spannableStringBuilder2);
                m.b(m.b);
            }
        }
        v1aVar.invalidate();
        rx9 rx9Var = t1aVar.I;
        if (rx9Var != null && t1aVar.a != null) {
            rx9Var.a();
        }
        ky9Var.P2();
    }

    private final void d() {
        g4a g4aVar = (g4a) this.b;
        boolean z = this.c;
        e3a e3aVar = (e3a) this.d;
        if (g4aVar.p) {
            if (!g4aVar.l0 && z != g4aVar.P && g4aVar.Y0 && g4aVar.O0 && g4aVar.M0 > 0 && g4aVar.P0 > 0) {
                g4aVar.O0 = false;
                g4aVar.d0 = SystemClock.elapsedRealtimeNanos();
                g4aVar.i0 = g4aVar.P;
            }
            g4aVar.P = z;
            Size size = z ? g4aVar.m : g4aVar.l;
            g4aVar.k = size;
            int i = z ? g4aVar.v : g4aVar.u;
            g4aVar.t = i;
            g4aVar.w = z ? g4aVar.y : g4aVar.x;
            p4a p4aVar = g4aVar.X;
            if (p4aVar != null) {
                p4aVar.D(size, i);
            }
            g4aVar.t0 = -1L;
            g4aVar.a1 = e3aVar;
            g4aVar.s.b("GL dual input selected: input=" + (z ? 1 : 0));
        }
    }

    private final void e() {
        long cameraFlipElapsedMs;
        pf9 pf9Var = (pf9) this.b;
        l3a l3aVar = (l3a) this.d;
        r5a r5aVar = (r5a) pf9Var.b;
        if (r5aVar.q()) {
            return;
        }
        k5a k5aVar = l3aVar.a;
        m5a m5aVar = l3aVar.c;
        l5a l5aVar = l3aVar.b;
        r5aVar.v = k5aVar;
        r5aVar.w = l5aVar;
        r5aVar.x = m5aVar;
        r5aVar.y = l3aVar.e;
        r5aVar.h0 = l3aVar.f;
        r5aVar.G();
        r5aVar.t();
        r3a r3aVar = r5aVar.o;
        StringBuilder sb = new StringBuilder("camera configured: facing=");
        sb.append(k5aVar);
        sb.append(", mode=");
        sb.append(l5aVar);
        sb.append(", recording=");
        sb.append(l3aVar.d);
        sb.append(", fps=");
        sb.append((int) m5aVar.a);
        sb.append(", maxZoom=");
        sb.append(r5aVar.y);
        sb.append(", flash=");
        sb.append(le9.z(r5aVar.l0));
        sb.append(", switch=");
        boolean z = this.c;
        sb.append(z);
        r3aVar.b(sb.toString());
        if (z || r5aVar.D) {
            r5aVar.D = false;
            if (r5aVar.A && r5aVar.k0 == 3 && r5aVar.l0 != 1) {
                r5aVar.z = true;
                r5aVar.a();
            }
            r5aVar.A = false;
            s sVar = (s) r5aVar.d.a;
            sVar.t0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(k5aVar);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            pj4.b(sb2.toString());
            sVar.A();
            r5aVar.u();
        }
    }

    private final void f() {
        q2b q2bVar = (q2b) this.b;
        boolean z = this.c;
        kg7 kg7Var = (kg7) this.d;
        s2b s2bVar = q2bVar.a;
        TL_account.inputSimBindDiagnosticEvent a = z ? q2bVar.a("logout") : null;
        if (!z) {
            s2bVar.a();
            kg7Var.run();
            return;
        }
        s2bVar.g = true;
        s2bVar.c(a);
        eza ezaVar = new eza((Object) s2bVar, (Object) new boolean[1], (Object) kg7Var, (byte) 2);
        if (ConnectionsManager.getInstance(s2bVar.a).getCurrentTime() < s2bVar.f || !s2bVar.i(ezaVar)) {
            ezaVar.run();
        } else {
            Utilities.d.c(ezaVar, 5000L);
        }
    }

    private final void g() {
        ((rvc) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void h() {
        ((c45) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void i() {
        ((ai2) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    /* JADX WARN: Removed duplicated region for block: B:213:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:217:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:289:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x04f5  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor queryFinalized;
        TLRPC.Message message;
        NativeByteBuffer byteBufferValue;
        SQLiteCursor queryFinalized2;
        SQLiteCursor sQLiteCursor;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement executeFast;
        SQLiteCursor sQLiteCursor2;
        SQLitePreparedStatement sQLitePreparedStatement2;
        String str;
        int i;
        int i2;
        SQLitePreparedStatement sQLitePreparedStatement3;
        SQLitePreparedStatement executeFast2;
        int i3;
        int i4;
        byte b = this.a;
        SQLitePreparedStatement sQLitePreparedStatement4 = null;
        Object obj = this.d;
        boolean z = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                l47 l47Var = (l47) obj2;
                rr7 rr7Var = (rr7) obj;
                try {
                    if (rr7Var.b != 0) {
                        SQLiteDatabase sQLiteDatabase = l47Var.getMessagesStorage().b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT info FROM bot_keyboard_topics WHERE uid = " + rr7Var.a + " AND tid = " + rr7Var.b, new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = l47Var.getMessagesStorage().b;
                        Locale locale2 = Locale.US;
                        queryFinalized = sQLiteDatabase2.queryFinalized("SELECT info FROM bot_keyboard WHERE uid = " + rr7Var.a, new Object[0]);
                    }
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        message = null;
                    } else {
                        message = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (message != null || z) {
                        cm.f3(new y17(l47Var, message, rr7Var));
                        return;
                    }
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 1:
                ((l47) obj2).E0((ArrayList) obj, z);
                return;
            case 2:
                ep7 ep7Var = (ep7) obj2;
                j18 j18Var = (j18) obj;
                if (z) {
                    ep7Var.C4 = Math.max(0, ep7Var.C4 - 1);
                    ep7Var.D4++;
                }
                if (j18Var != null) {
                    j18Var.run();
                    return;
                }
                return;
            case 3:
                sr7 sr7Var = (sr7) obj2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                TLRPC.User user = userFull.user;
                long j = user != null ? user.id : userFull.id;
                if (z) {
                    try {
                        queryFinalized2 = sr7Var.b.queryFinalized("SELECT uid FROM user_settings WHERE uid = " + j, new Object[0]);
                    } catch (Exception e2) {
                        e = e2;
                        sQLitePreparedStatement = null;
                        sQLiteCursor = null;
                        try {
                            sr7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sQLitePreparedStatement = null;
                        sQLiteCursor = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        throw th;
                    }
                    try {
                        boolean next = queryFinalized2.next();
                        queryFinalized2.dispose();
                        if (!next) {
                            return;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        sQLiteCursor = queryFinalized2;
                        sQLitePreparedStatement = null;
                        sr7Var.p(e, true);
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteCursor = queryFinalized2;
                        sQLitePreparedStatement = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        throw th;
                    }
                }
                SQLitePreparedStatement executeFast3 = sr7Var.b.executeFast("REPLACE INTO user_settings VALUES(?, ?, ?)");
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(userFull.getObjectSize());
                    userFull.serializeToStream(nativeByteBuffer);
                    executeFast3.bindLong(1, j);
                    executeFast3.bindByteBuffer(2, nativeByteBuffer);
                    executeFast3.bindInteger(3, userFull.pinned_msg_id);
                    executeFast3.step();
                    executeFast3.dispose();
                    nativeByteBuffer.reuse();
                    if ((userFull.flags & 2048) != 0) {
                        executeFast = sr7Var.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                        try {
                            executeFast.bindInteger(1, userFull.folder_id);
                            executeFast.bindLong(2, j);
                            executeFast.step();
                            executeFast.dispose();
                            sr7Var.N.l(j);
                        } catch (Exception e4) {
                            e = e4;
                            sQLitePreparedStatement = executeFast;
                            sQLiteCursor = null;
                            sr7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            sQLitePreparedStatement = executeFast;
                            sQLiteCursor = null;
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            throw th;
                        }
                    }
                    if ((userFull.flags & TLObject.FLAG_14) != 0) {
                        executeFast = sr7Var.b.executeFast("UPDATE dialogs SET ttl_period = ? WHERE did = ?");
                        executeFast.bindInteger(1, userFull.ttl_period);
                        executeFast.bindLong(2, j);
                        executeFast.step();
                        executeFast.dispose();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    e = e5;
                    sQLitePreparedStatement = executeFast3;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = executeFast3;
                }
            case 4:
                sr7 sr7Var2 = (sr7) obj2;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj;
                try {
                    SQLiteCursor queryFinalized3 = sr7Var2.b.queryFinalized("SELECT online, inviter, links FROM chat_settings_v2 WHERE uid = " + chatFull.id, new Object[0]);
                    try {
                        if (queryFinalized3.next()) {
                            i = queryFinalized3.intValue(0);
                            str = "UPDATE dialogs SET ttl_period = ? WHERE did = ?";
                            chatFull.inviterId = queryFinalized3.longValue(1);
                            i2 = queryFinalized3.intValue(2);
                        } else {
                            str = "UPDATE dialogs SET ttl_period = ? WHERE did = ?";
                            i = -1;
                            i2 = 0;
                        }
                        queryFinalized3.dispose();
                        if (z && i == -1) {
                            return;
                        }
                        if (i >= 0 && (chatFull.flags & TLObject.FLAG_13) == 0) {
                            chatFull.online_count = i;
                        }
                        if (i2 >= 0) {
                            chatFull.invitesCount = i2;
                        }
                        SQLitePreparedStatement executeFast4 = sr7Var2.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
                        try {
                            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(chatFull.getObjectSize());
                            chatFull.serializeToStream(nativeByteBuffer2);
                            executeFast4.bindLong(1, chatFull.id);
                            executeFast4.bindByteBuffer(2, nativeByteBuffer2);
                            executeFast4.bindInteger(3, chatFull.pinned_msg_id);
                            executeFast4.bindInteger(4, chatFull.online_count);
                            executeFast4.bindLong(5, chatFull.inviterId);
                            executeFast4.bindInteger(6, chatFull.invitesCount);
                            executeFast4.bindInteger(7, chatFull.participants_count);
                            executeFast4.step();
                            executeFast4.dispose();
                            nativeByteBuffer2.reuse();
                            if (chatFull instanceof TLRPC.TL_channelFull) {
                                SQLiteCursor queryFinalized4 = sr7Var2.b.queryFinalized("SELECT inbox_max, outbox_max FROM dialogs WHERE did = " + (-chatFull.id), new Object[0]);
                                try {
                                    if (!queryFinalized4.next() || queryFinalized4.intValue(0) >= chatFull.read_inbox_max_id) {
                                        sQLitePreparedStatement3 = null;
                                    } else {
                                        int intValue = queryFinalized4.intValue(1);
                                        sQLitePreparedStatement3 = sr7Var2.b.executeFast("UPDATE dialogs SET unread_count = ?, inbox_max = ?, outbox_max = ? WHERE did = ?");
                                        try {
                                            sQLitePreparedStatement3.bindInteger(1, chatFull.unread_count);
                                            sQLitePreparedStatement3.bindInteger(2, chatFull.read_inbox_max_id);
                                            sQLitePreparedStatement3.bindInteger(3, Math.max(intValue, chatFull.read_outbox_max_id));
                                            sQLitePreparedStatement3.bindLong(4, -chatFull.id);
                                            sQLitePreparedStatement3.step();
                                            sQLitePreparedStatement3.dispose();
                                        } catch (Exception e6) {
                                            e = e6;
                                            sQLiteCursor2 = queryFinalized4;
                                            sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                            try {
                                                sr7Var2.p(e, true);
                                                if (sQLiteCursor2 != null) {
                                                }
                                                if (sQLitePreparedStatement2 != null) {
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                if (sQLiteCursor2 != null) {
                                                    sQLiteCursor2.dispose();
                                                }
                                                if (sQLitePreparedStatement2 != null) {
                                                    sQLitePreparedStatement2.dispose();
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            sQLiteCursor2 = queryFinalized4;
                                            sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                            if (sQLiteCursor2 != null) {
                                            }
                                            if (sQLitePreparedStatement2 != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    queryFinalized4.dispose();
                                } catch (Exception e7) {
                                    e = e7;
                                    sQLiteCursor2 = queryFinalized4;
                                    sQLitePreparedStatement2 = null;
                                    sr7Var2.p(e, true);
                                    if (sQLiteCursor2 != null) {
                                    }
                                    if (sQLitePreparedStatement2 != null) {
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    sQLiteCursor2 = queryFinalized4;
                                    sQLitePreparedStatement2 = null;
                                    if (sQLiteCursor2 != null) {
                                    }
                                    if (sQLitePreparedStatement2 != null) {
                                    }
                                    throw th;
                                }
                            } else {
                                sQLitePreparedStatement3 = null;
                            }
                            try {
                                if ((chatFull.flags & 2048) != 0) {
                                    executeFast2 = sr7Var2.b.executeFast("UPDATE dialogs SET folder_id = ? WHERE did = ?");
                                    try {
                                        executeFast2.bindInteger(1, chatFull.folder_id);
                                        executeFast2.bindLong(2, -chatFull.id);
                                        executeFast2.step();
                                        executeFast2.dispose();
                                        sr7Var2.N.l(-chatFull.id);
                                        sQLitePreparedStatement3 = null;
                                    } catch (Exception e8) {
                                        e = e8;
                                        sQLitePreparedStatement2 = executeFast2;
                                        sQLiteCursor2 = null;
                                        sr7Var2.p(e, true);
                                        if (sQLiteCursor2 != null) {
                                            sQLiteCursor2.dispose();
                                        }
                                        if (sQLitePreparedStatement2 != null) {
                                            sQLitePreparedStatement2.dispose();
                                            return;
                                        }
                                        return;
                                    } catch (Throwable th9) {
                                        th = th9;
                                        sQLitePreparedStatement2 = executeFast2;
                                        sQLiteCursor2 = null;
                                        if (sQLiteCursor2 != null) {
                                        }
                                        if (sQLitePreparedStatement2 != null) {
                                        }
                                        throw th;
                                    }
                                }
                                executeFast2 = sr7Var2.b.executeFast(str);
                                executeFast2.bindInteger(1, chatFull.ttl_period);
                                executeFast2.bindLong(2, -chatFull.id);
                                executeFast2.step();
                                executeFast2.dispose();
                                return;
                            } catch (Exception e9) {
                                e = e9;
                                sQLitePreparedStatement2 = sQLitePreparedStatement3;
                            } catch (Throwable th10) {
                                th = th10;
                                sQLitePreparedStatement2 = sQLitePreparedStatement3;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            sQLitePreparedStatement2 = executeFast4;
                        } catch (Throwable th11) {
                            th = th11;
                            sQLitePreparedStatement2 = executeFast4;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        sQLiteCursor2 = queryFinalized3;
                    } catch (Throwable th12) {
                        th = th12;
                        sQLiteCursor2 = queryFinalized3;
                    }
                } catch (Exception e12) {
                    e = e12;
                    sQLiteCursor2 = null;
                } catch (Throwable th13) {
                    th = th13;
                    sQLiteCursor2 = null;
                }
                break;
            case 5:
                sr7 sr7Var3 = (sr7) obj2;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj;
                try {
                    try {
                        sQLitePreparedStatement4 = sr7Var3.b.executeFast("UPDATE enc_chats SET seq_in = ?, seq_out = ?, use_count = ?, in_seq_no = ?, mtproto_seq = ? WHERE uid = ?");
                        sQLitePreparedStatement4.bindInteger(1, encryptedChat.seq_in);
                        sQLitePreparedStatement4.bindInteger(2, encryptedChat.seq_out);
                        sQLitePreparedStatement4.bindInteger(3, (encryptedChat.key_use_count_in << 16) | encryptedChat.key_use_count_out);
                        sQLitePreparedStatement4.bindInteger(4, encryptedChat.in_seq_no);
                        sQLitePreparedStatement4.bindInteger(5, encryptedChat.mtproto_seq);
                        sQLitePreparedStatement4.bindInteger(6, encryptedChat.id);
                        sQLitePreparedStatement4.step();
                        if (z && (i3 = encryptedChat.in_seq_no) != 0) {
                            long j2 = (int) (encryptedChat.id & 4294967295L);
                            SQLiteDatabase sQLiteDatabase3 = sr7Var3.b;
                            Locale locale3 = Locale.US;
                            sQLiteDatabase3.executeFast("DELETE FROM messages_v2 WHERE mid IN (SELECT m.mid FROM messages_v2 as m LEFT JOIN messages_seq as s ON m.mid = s.mid WHERE m.uid = " + j2 + " AND m.date = 0 AND m.mid < 0 AND s.seq_out <= " + i3 + ") AND uid = " + j2).stepThis().dispose();
                        }
                    } catch (Throwable th14) {
                        if (sQLitePreparedStatement4 != null) {
                            sQLitePreparedStatement4.dispose();
                        }
                        throw th14;
                    }
                } catch (Exception e13) {
                    sr7Var3.p(e13, true);
                    if (sQLitePreparedStatement4 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement4.dispose();
                return;
            case 6:
                sr7 sr7Var4 = (sr7) obj2;
                sr7Var4.B1((ko7) obj, z);
                sr7Var4.i(false);
                cm.f3(new qp7(sr7Var4, (byte) 22));
                return;
            case 7:
                me8 me8Var = (me8) obj2;
                rt7 rt7Var = (rt7) obj;
                if (z) {
                    rt7Var.y(true);
                } else {
                    rt7Var.z();
                }
                me8Var.a(rt7Var);
                return;
            case 8:
                xr6 xr6Var = (xr6) obj2;
                rt7 rt7Var2 = (rt7) obj;
                if (z) {
                    rt7Var2.y(true);
                } else {
                    rt7Var2.z();
                }
                ((me8) xr6Var.b).a(rt7Var2);
                return;
            case 9:
                ((lg8) obj2).E1((String) obj, z);
                return;
            case 10:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                lg8 lg8Var = ((bg8) obj2).e;
                if (!z) {
                    lg8Var.Y1(true, false);
                    if (tL_error.text.equals("PASSWORD_HASH_INVALID")) {
                        lg8Var.L1(true);
                        return;
                    } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        lg8Var.X1(on6.M0(R.string.AppName, null), tL_error.text);
                        return;
                    } else {
                        int intValue2 = Utilities.z(tL_error.text).intValue();
                        lg8Var.X1(on6.M0(R.string.AppName, null), on6.a0("FloodWaitTime", null, 2131750640, intValue2 < 60 ? on6.G(intValue2, "Seconds", new Object[0]) : on6.G(intValue2 / 60, "Minutes", new Object[0])));
                        return;
                    }
                }
                i4 = ((e) lg8Var).currentAccount;
                ztc.h(i4).t();
                lg8Var.R0 = (byte) 0;
                lg8Var.d2();
                ViewGroup[] viewGroupArr = lg8Var.d0;
                if (viewGroupArr == null || viewGroupArr[0].getVisibility() != 0) {
                    return;
                }
                lg8Var.c0[0].requestFocus();
                cm.H3(lg8Var.c0[0]);
                return;
            case 11:
                w84 w84Var = (w84) obj2;
                rg8 rg8Var = (rg8) obj;
                e S = LaunchActivity.S();
                if (w84Var.b) {
                    return;
                }
                if (S == null) {
                    w84Var.f();
                    return;
                } else {
                    if (!z) {
                        S.presentFragment(rg8Var);
                        return;
                    }
                    vh0 vh0Var = new vh0();
                    vh0Var.a = true;
                    S.showAsSheet(rg8Var, vh0Var);
                    return;
                }
            case 12:
                ((so8) obj2).l0((TLObject) obj, z);
                return;
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                View view = (View) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (!z) {
                    view.setVisibility(8);
                }
                photoViewer.D2();
                return;
            case 14:
                PhotoViewer photoViewer2 = (PhotoViewer) obj2;
                String str2 = (String) obj;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                if (str2.equals(photoViewer2.E4.U)) {
                    photoViewer2.y4 = z ? (byte) 1 : (byte) 0;
                    photoViewer2.z4 = str2;
                    return;
                }
                return;
            case 15:
                az8 az8Var = (az8) obj2;
                qsc qscVar = az8Var.c;
                ArrayList arrayList = (ArrayList) obj;
                if (z) {
                    arrayList = az8Var.e;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                if (qscVar.canScrollVertically(1)) {
                    for (int i5 = 0; i5 < qscVar.getChildCount(); i5++) {
                        if (!(qscVar.getChildAt(i5) instanceof js4)) {
                        }
                    }
                    return;
                }
                az8Var.a(false);
                return;
            case 16:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                boolean[] zArr = (boolean[]) obj;
                RectF rectF = ProfileActivity.v7;
                if (!z || profileActivity.S4 != -1) {
                    profileActivity.x4();
                    s79 s79Var = profileActivity.d;
                    if (s79Var != null) {
                        s79Var.f();
                        return;
                    }
                    return;
                }
                r49 r49Var = profileActivity.d0;
                if (r49Var != null) {
                    o49 i6 = r49.i(7, r49Var.a);
                    if (i6 != null && i6.s) {
                        i6.s = false;
                        r49Var.invalidate();
                    }
                    if (zArr[0]) {
                        r49 r49Var2 = profileActivity.d0;
                        r49Var2.J = true;
                        r49Var2.o(7, false);
                        profileActivity.d0.o(9, true);
                        r49 r49Var3 = profileActivity.d0;
                        if (r49Var3.J) {
                            r49Var3.J = false;
                            r49Var3.d();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                a();
                return;
            case 18:
                b();
                return;
            case 19:
                c();
                return;
            case 20:
                jy9 jy9Var = (jy9) obj;
                jy9Var.f.r3(true);
                xy9.k((e) obj2, z, new uy9(jy9Var, (byte) 2));
                return;
            case 21:
                d();
                return;
            case 22:
                e();
                return;
            case 23:
                bp5 bp5Var = (bp5) obj2;
                ay9 ay9Var = (ay9) obj;
                if (z) {
                    ep7.s1(bp5Var.a).n0(true);
                    ay9Var.run();
                } else {
                    e S2 = LaunchActivity.S();
                    if (S2 == null) {
                        return;
                    } else {
                        S2.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.w0(3)));
                    }
                }
                bp5Var.dismiss();
                return;
            case 24:
                y56 y56Var = (y56) obj;
                ((Runnable) obj2).run();
                if (z) {
                    y56Var.v();
                    return;
                }
                return;
            case 25:
                f();
                return;
            case 26:
                g();
                return;
            case 27:
                h();
                return;
            case 28:
                i();
                return;
            default:
                ((TwoStepVerificationActivity) obj2).u0((byte[]) obj, z);
                return;
        }
    }

    public /* synthetic */ w37(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
