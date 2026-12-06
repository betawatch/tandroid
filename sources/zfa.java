// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.zip.Inflater;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zfa implements cw4, vt7, jmb, ki9 {
    public static zfa e;
    public static final String[] f = {"Connection", "Upgrade"};
    public static final String[] h = {"Upgrade", "websocket"};
    public static final String[] n = {"Sec-WebSocket-Version", "13"};
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public zfa(Typeface typeface, vk7 vk7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.d = typeface;
        this.a = vk7Var;
        this.c = new xk7(1024);
        int a = vk7Var.a(6);
        if (a != 0) {
            int i5 = a + vk7Var.a;
            i = vk7Var.b.getInt(vk7Var.b.getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.b = new char[i << 1];
        int a2 = vk7Var.a(6);
        if (a2 != 0) {
            int i6 = a2 + vk7Var.a;
            i2 = vk7Var.b.getInt(vk7Var.b.getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            yz3 yz3Var = new yz3(this, i7);
            uk7 b = yz3Var.b();
            int a3 = b.a(4);
            Character.toChars(a3 != 0 ? b.b.getInt(a3 + b.a) : 0, (char[]) this.b, i7 << 1);
            uk7 b2 = yz3Var.b();
            int a4 = b2.a(16);
            if (a4 != 0) {
                int i8 = a4 + b2.a;
                i3 = b2.b.getInt(b2.b.getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (!(i3 > 0)) {
                eg6.i("invalid metadata codepoint length");
                throw null;
            }
            xk7 xk7Var = (xk7) this.c;
            uk7 b3 = yz3Var.b();
            int a5 = b3.a(16);
            if (a5 != 0) {
                int i9 = a5 + b3.a;
                i4 = b3.b.getInt(b3.b.getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            xk7Var.a(yz3Var, 0, i4 - 1);
        }
    }

    public static void E(long j, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            hashMap.remove(arrayList.get(i));
        }
    }

    public static synchronized zfa v() {
        zfa zfaVar;
        synchronized (zfa.class) {
            zfaVar = e;
            if (zfaVar == null) {
                zfaVar = new zfa((byte) 0);
                e = zfaVar;
            }
        }
        return zfaVar;
    }

    public final void A() {
        long uptimeMillis = SystemClock.uptimeMillis();
        Iterator it = ((LinkedHashMap) this.d).values().iterator();
        while (it.hasNext()) {
            l((long[]) it.next(), uptimeMillis);
        }
        this.d = new LinkedHashMap();
    }

    public final boolean B(h9 h9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(p(h9Var), new c77((Context) this.b, (lnb) menuItem));
    }

    public final boolean C(h9 h9Var, u67 u67Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.a;
        gnb p = p(h9Var);
        kta ktaVar = (kta) this.d;
        Menu menu = (Menu) ktaVar.get(u67Var);
        if (menu == null) {
            menu = new s77((Context) this.b, u67Var);
            ktaVar.put(u67Var, menu);
        }
        return callback.onCreateActionMode(p, menu);
    }

    public final pr3 D(String str) {
        if (str == null) {
            i8d.i("input must not be null");
            return null;
        }
        tr3 tr3Var = new tr3((ArrayList) this.a, (du5) this.c, (ArrayList) this.b);
        int i = 0;
        while (true) {
            int length = str.length();
            int i2 = i;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                char charAt = str.charAt(i2);
                if (charAt == '\n' || charAt == '\r') {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                break;
            }
            tr3Var.i(str.substring(i, i2));
            i = i2 + 1;
            if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                i = i2 + 2;
            }
        }
        if (str.length() > 0 && (i == 0 || i < str.length())) {
            tr3Var.i(str.substring(i));
        }
        tr3Var.f(tr3Var.n);
        cu5 X1 = tr3Var.j.X1(new et4((Object) tr3Var.k, (Object) tr3Var.m, (byte) 4));
        Iterator it = tr3Var.o.iterator();
        while (it.hasNext()) {
            ((y1) it.next()).g(X1);
        }
        pr3 pr3Var = (pr3) tr3Var.l.b;
        Iterator it2 = ((ArrayList) this.d).iterator();
        if (it2.hasNext()) {
            throw ez6.l(it2);
        }
        return pr3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x005f, code lost:
    
        if (r9.d(r0) != r6) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071 A[Catch: all -> 0x008d, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x008d, blocks: (B:25:0x0061, B:29:0x0071), top: B:24:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object F(cz2 cz2Var) {
        az9 az9Var;
        int i;
        qo7 qo7Var;
        Throwable th;
        qo7 qo7Var2;
        zfa zfaVar;
        try {
            if (cz2Var instanceof az9) {
                az9Var = (az9) cz2Var;
                int i2 = az9Var.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    az9Var.e = i2 - TLObject.FLAG_31;
                    Object obj = az9Var.c;
                    i = az9Var.e;
                    chc chcVar = chc.a;
                    xz2 xz2Var = xz2.a;
                    if (i != 0) {
                        i6f.b(obj);
                        if (!(((qr2) this.b).v() instanceof qt5)) {
                            return chcVar;
                        }
                        qo7Var = (qo7) this.a;
                        az9Var.a = this;
                        az9Var.b = qo7Var;
                        az9Var.e = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                fpb.c("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            qo7Var2 = az9Var.b;
                            zfaVar = az9Var.a;
                            try {
                                i6f.b(obj);
                                ((qr2) zfaVar.b).B(chcVar);
                                qo7Var2.f(null);
                                return chcVar;
                            } catch (Throwable th2) {
                                th = th2;
                                qo7Var2.f(null);
                                throw th;
                            }
                        }
                        qo7 qo7Var3 = az9Var.b;
                        zfa zfaVar2 = az9Var.a;
                        i6f.b(obj);
                        qo7Var = qo7Var3;
                        this = zfaVar2;
                    }
                    if (((qr2) this.b).v() instanceof qt5) {
                        qo7Var.f(null);
                        return chcVar;
                    }
                    az9Var.a = this;
                    az9Var.b = qo7Var;
                    az9Var.e = 2;
                    if (this.i(az9Var) != xz2Var) {
                        zfaVar = this;
                        qo7Var2 = qo7Var;
                        ((qr2) zfaVar.b).B(chcVar);
                        qo7Var2.f(null);
                        return chcVar;
                    }
                    return xz2Var;
                }
            }
            if (((qr2) this.b).v() instanceof qt5) {
            }
        } catch (Throwable th3) {
            qo7 qo7Var4 = qo7Var;
            th = th3;
            qo7Var2 = qo7Var4;
            qo7Var2.f(null);
            throw th;
        }
        az9Var = new az9(this, cz2Var);
        Object obj2 = az9Var.c;
        i = az9Var.e;
        chc chcVar2 = chc.a;
        xz2 xz2Var2 = xz2.a;
        if (i != 0) {
        }
    }

    public final ai0 G(List list) {
        ai0 ai0Var;
        HashMap hashMap = (HashMap) this.c;
        ArrayList g = g(list);
        if (g.size() < 2) {
            return (ai0) sye.a(g, null);
        }
        Collections.sort(g, new va((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((ai0) g.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= g.size()) {
                break;
            }
            ai0 ai0Var2 = (ai0) g.get(i3);
            if (i2 == ai0Var2.c) {
                arrayList.add(new Pair(ai0Var2.b, Integer.valueOf(ai0Var2.d)));
                i3++;
            } else if (arrayList.size() == 1) {
                return (ai0) g.get(0);
            }
        }
        ai0 ai0Var3 = (ai0) hashMap.get(arrayList);
        if (ai0Var3 != null) {
            return ai0Var3;
        }
        List subList = g.subList(0, arrayList.size());
        int i4 = 0;
        for (int i5 = 0; i5 < subList.size(); i5++) {
            i4 += ((ai0) subList.get(i5)).d;
        }
        int nextInt = ((Random) this.d).nextInt(i4);
        int i6 = 0;
        while (true) {
            if (i >= subList.size()) {
                ai0Var = (ai0) sye.b(subList);
                break;
            }
            ai0Var = (ai0) subList.get(i);
            i6 += ai0Var.d;
            if (nextInt < i6) {
                break;
            }
            i++;
        }
        hashMap.put(arrayList, ai0Var);
        return ai0Var;
    }

    public final synchronized void H(Exception exc) {
        CountDownLatch countDownLatch = (CountDownLatch) this.a;
        if (countDownLatch == null || ((ArrayList) this.b) == null) {
            throw new IllegalStateException("Cannot set exception before awaiting!");
        }
        if (((Exception) this.d) == null) {
            this.d = exc;
        }
        countDownLatch.countDown();
    }

    public final Bundle I(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.c;
        return bundle != null ? (Bundle) hashMap.put(str, bundle) : (Bundle) hashMap.remove(str);
    }

    public final synchronized void J(mva mvaVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.a) == null || (arrayList = (ArrayList) this.b) == null) {
            throw new IllegalStateException("Cannot set socket before awaiting!");
        }
        if (((Socket) this.c) == null) {
            this.c = socket;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                mva mvaVar2 = (mva) obj;
                if (mvaVar2 != mvaVar) {
                    mvaVar2.a(new InterruptedException());
                    mvaVar2.interrupt();
                }
            }
        } else {
            try {
                socket.close();
            } catch (IOException unused) {
            }
        }
        ((CountDownLatch) this.a).countDown();
    }

    @Override // vt7
    public final void a() {
        io7 io7Var = (io7) this.c;
        if (((ut7) this.b) == null) {
            return;
        }
        zfa zfaVar = (zfa) this.d;
        if (zfaVar != null) {
            zfaVar.a();
            this.d = null;
        }
        int i = io7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            yt7 yt7Var = (yt7) this.a;
            ut7 ut7Var = (ut7) this.b;
            if (i2 < 0 || i2 >= io7Var.b) {
                eg6.g(io7Var.b - 1, to9.m(i2, "Index ", " must be in 0.."));
                return;
            }
            yt7Var.n(ut7Var, io7Var.a[i2]);
        }
        io7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final zfa b(int i) {
        if (((ut7) this.b) == null) {
            return this;
        }
        io7 io7Var = (io7) this.c;
        int i2 = io7Var.b + 1;
        int[] iArr = io7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            io7Var.a = iArr;
        }
        int i3 = io7Var.b;
        iArr[i3] = i;
        io7Var.b = i3 + 1;
        ((yt7) this.a).a((ut7) this.b, i);
        return this;
    }

    public final void c(ks4 ks4Var) {
        if (((ArrayList) this.a).contains(ks4Var)) {
            ql4.h(ks4Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.a)) {
            ((ArrayList) this.a).add(ks4Var);
        }
        ks4Var.w = true;
    }

    @Override // ki9
    public final void d() {
        ul.f3(new fi9((e) this.a, (Context) this.b, (nvb) this.c, (si9) this.d, (byte) 2), 200L);
    }

    public final zfa e(int i) {
        if (((ut7) this.b) == null) {
            return this;
        }
        zfa zfaVar = (zfa) this.d;
        if (zfaVar == null) {
            zfaVar = new zfa(yt7.e(), (ut7) this.b);
            this.d = zfaVar;
        }
        zfaVar.b(i);
        return this;
    }

    @Override // ki9
    public final void f() {
        ul.f3(new zy8((e) this.a, (si9) this.d, (byte) 29), 200L);
    }

    public final ArrayList g(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.a;
        E(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.b;
        E(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            ai0 ai0Var = (ai0) list.get(i);
            if (!hashMap.containsKey(ai0Var.b) && !hashMap2.containsKey(Integer.valueOf(ai0Var.c))) {
                arrayList.add(ai0Var);
            }
        }
        return arrayList;
    }

    public final u40 h() {
        j47 j47Var;
        if (!((uzb) this.c).p() && (j47Var = (j47) this.d) != null) {
            u4f.f(((uzb) this.c).b(j47Var.a) != -1);
        }
        return new u40(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (r7 != r2) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
    
        if (r7 == r2) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(cz2 cz2Var) {
        t93 t93Var;
        int i;
        o83 o83Var;
        sa3 sa3Var = (sa3) this.d;
        if (cz2Var instanceof t93) {
            t93Var = (t93) cz2Var;
            int i2 = t93Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                t93Var.d = i2 - TLObject.FLAG_31;
                Object obj = t93Var.b;
                i = t93Var.d;
                if (i != 0) {
                    i6f.b(obj);
                    List list = (List) this.c;
                    xz2 xz2Var = xz2.a;
                    if (list == null || list.isEmpty()) {
                        t93Var.a = this;
                        t93Var.d = 1;
                        obj = sa3Var.h(false, t93Var);
                    } else {
                        wv5 c = sa3Var.c();
                        w93 w93Var = new w93(sa3Var, this, null);
                        t93Var.a = this;
                        t93Var.d = 2;
                        obj = c.c(w93Var, t93Var);
                    }
                    return xz2Var;
                }
                if (i == 1) {
                    this = t93Var.a;
                    i6f.b(obj);
                    o83Var = (o83) obj;
                } else {
                    if (i != 2) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = t93Var.a;
                    i6f.b(obj);
                    o83Var = (o83) obj;
                }
                ((sa3) this.d).h.K(o83Var);
                return chc.a;
            }
        }
        t93Var = new t93(this, cz2Var);
        Object obj2 = t93Var.b;
        i = t93Var.d;
        if (i != 0) {
        }
        ((sa3) this.d).h.K(o83Var);
        return chc.a;
    }

    @Override // ki9
    public final void j() {
        e eVar = (e) this.a;
        eVar.showDialog(new tr8(eVar, 3, true));
    }

    @Override // cw4
    public final void k(Throwable th) {
        ((g47) this.d).c.remove((l17) this.a);
        h7f.a((po5) this.c);
    }

    public final void l(long[] jArr, long j) {
        if (j - jArr[3] >= 2000) {
            HashSet hashSet = (HashSet) this.b;
            StringBuilder sb = new StringBuilder();
            byte b = 0;
            sb.append(jArr[0]);
            sb.append(":");
            sb.append(jArr[1]);
            if (hashSet.add(sb.toString())) {
                me meVar = (me) this.c;
                long j2 = jArr[0];
                int i = (int) jArr[1];
                long j3 = jArr[3];
                int i2 = meVar.b;
                TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-j2));
                nd4 nd4Var = new nd4(j2, (M0 == null || M0.min) ? 0L : M0.access_hash, i, "list_view", null, "chat_list", null, kd4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j3) / 1000)), Utilities.b.nextLong());
                nd4Var.i = Integer.valueOf((int) (j - j3));
                String i3 = kd4.i(i2);
                if (i3 != null) {
                    kd4.e.postRunnable(new dd4(i3, nd4Var, b));
                }
            }
        }
    }

    public final ks4 m(String str) {
        cu4 cu4Var = (cu4) ((HashMap) this.b).get(str);
        if (cu4Var != null) {
            return cu4Var.c;
        }
        return null;
    }

    public final ks4 n(String str) {
        for (cu4 cu4Var : ((HashMap) this.b).values()) {
            if (cu4Var != null) {
                ks4 ks4Var = cu4Var.c;
                if (!str.equals(ks4Var.e)) {
                    ks4Var = ks4Var.M.c.n(str);
                }
                if (ks4Var != null) {
                    return ks4Var;
                }
            }
        }
        return null;
    }

    @Override // jmb
    public final /* synthetic */ zlb o(int i, int i2, byte[] bArr) {
        return to9.c(this, bArr, i2);
    }

    @Override // cw4
    public final void onSuccess(Object obj) {
        j17 j17Var = (j17) obj;
        po5 po5Var = (po5) this.c;
        m27 m27Var = (m27) this.b;
        g47 g47Var = (g47) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = g47Var.c;
        f27 f27Var = g47Var.b;
        l17 l17Var = (l17) this.a;
        copyOnWriteArraySet.remove(l17Var);
        boolean z = false;
        try {
            if (!m27Var.i()) {
                z37 z37Var = (z37) l17Var.e;
                z37Var.getClass();
                IBinder asBinder = z37Var.a.asBinder();
                j17Var.getClass();
                if (f27Var.Y(l17Var)) {
                    vnd.f("MediaSessionStub", "Controller " + l17Var + " has sent connection request multiple times");
                }
                f27Var.a(asBinder, l17Var, j17Var.a, j17Var.b);
                zz0 S = f27Var.S(l17Var);
                if (S == null) {
                    vnd.f("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    m27Var.t();
                    in8 in8Var = m27Var.t;
                    en8 en8Var = m27Var.s;
                    m27Var.t();
                    tm8 tm8Var = j17Var.b;
                    en8 a0 = g47Var.a0(g47Var.b0(en8Var));
                    if (f27Var.Y(l17Var)) {
                        uzb uzbVar = a0.j;
                        x9c x9cVar = a0.F;
                        f27Var.E0();
                        uu2 uu2Var = (uu2) ((ht) f27Var.c).get(l17Var);
                        if (uu2Var != null) {
                            uu2Var.h = uzbVar;
                            uu2Var.i = x9cVar;
                        }
                    }
                    MediaSession.Token token = ((u17) m27Var.h.p.b).c.b;
                    m27Var.t();
                    ys5 ys5Var = j17Var.c;
                    if (ys5Var == null) {
                        m27Var.t();
                        ys5Var = m27Var.y;
                    }
                    ys5 ys5Var2 = j17Var.d;
                    if (ys5Var2 == null) {
                        m27Var.t();
                        ys5Var2 = m27Var.z;
                    }
                    m27Var.t();
                    ys5 ys5Var3 = ys5Var;
                    ig9 ig9Var = m27Var.r;
                    ys5 ys5Var4 = ys5Var2;
                    nga ngaVar = j17Var.a;
                    tm8 q = in8Var.q();
                    Bundle bundle = new Bundle(m27Var.j.a.d);
                    Bundle bundle2 = j17Var.e;
                    if (bundle2 == null) {
                        m27Var.t();
                        bundle2 = m27Var.A;
                    }
                    xu2 xu2Var = new xu2(g47Var, ys5Var3, ys5Var4, ig9Var, ngaVar, tm8Var, q, bundle, bundle2, a0, token);
                    if (!m27Var.i()) {
                        try {
                            ((oo5) po5Var).a(S.d(), xu2Var.a(l17Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (!z) {
                            h7f.a(po5Var);
                            return;
                        } else {
                            if (m27Var.x && m27.j(l17Var)) {
                                return;
                            }
                            m27Var.e.getClass();
                            return;
                        }
                    }
                }
            }
            h7f.a(po5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                h7f.a(po5Var);
            }
            throw th;
        }
    }

    public final gnb p(h9 h9Var) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            gnb gnbVar = (gnb) arrayList.get(i);
            if (gnbVar != null && gnbVar.b == h9Var) {
                return gnbVar;
            }
        }
        gnb gnbVar2 = new gnb((Context) this.b, h9Var);
        arrayList.add(gnbVar2);
        return gnbVar2;
    }

    public final ArrayList q() {
        ArrayList arrayList = new ArrayList();
        for (cu4 cu4Var : ((HashMap) this.b).values()) {
            if (cu4Var != null) {
                arrayList.add(cu4Var);
            }
        }
        return arrayList;
    }

    public final ArrayList r() {
        ArrayList arrayList = new ArrayList();
        for (cu4 cu4Var : ((HashMap) this.b).values()) {
            if (cu4Var != null) {
                arrayList.add(cu4Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    @Override // jmb
    public final void s(byte[] bArr, int i, int i2, imb imbVar, ov2 ov2Var) {
        p63 p63Var;
        int i3;
        int i4;
        int i5;
        int D;
        td8 td8Var = (td8) this.c;
        int[] iArr = td8Var.b;
        r48 r48Var = td8Var.a;
        r48 r48Var2 = (r48) this.b;
        r48 r48Var3 = (r48) this.a;
        r48Var3.L(i + i2, bArr);
        r48Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (dkc.R(r48Var3, r48Var2, inflater)) {
            r48Var3.L(r48Var2.c, r48Var2.a);
        }
        int i6 = 0;
        td8Var.d = 0;
        td8Var.e = 0;
        td8Var.f = 0;
        td8Var.g = 0;
        td8Var.h = 0;
        td8Var.i = 0;
        r48Var.K(0);
        td8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (r48Var3.a() >= 3) {
            int i7 = r48Var3.c;
            int A = r48Var3.A();
            int H = r48Var3.H();
            int i8 = r48Var3.b + H;
            if (i8 > i7) {
                r48Var3.N(i7);
                i3 = i6;
                p63Var = null;
            } else {
                char c = 128;
                if (A != 128) {
                    switch (A) {
                        case 20:
                            if (H % 5 == 2) {
                                r48Var3.O(2);
                                Arrays.fill(iArr, i6);
                                int i9 = H / 5;
                                int i10 = i6;
                                while (i10 < i9) {
                                    int A2 = r48Var3.A();
                                    char c2 = c;
                                    double A3 = r48Var3.A();
                                    double A4 = r48Var3.A() - 128;
                                    double A5 = r48Var3.A() - 128;
                                    iArr[A2] = (r48Var3.A() << 24) | (dkc.i((int) ((1.402d * A4) + A3), 0, yt7.d4) << 16) | (dkc.i((int) ((A3 - (0.34414d * A5)) - (A4 * 0.71414d)), 0, yt7.d4) << 8) | dkc.i((int) ((A5 * 1.772d) + A3), 0, yt7.d4);
                                    i10++;
                                    c = c2;
                                    td8Var = td8Var;
                                }
                                td8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                r48Var3.O(3);
                                int i11 = H - 4;
                                if (((r48Var3.A() & 128) != 0 ? 1 : i6) != 0) {
                                    if (i11 >= 7 && (D = r48Var3.D()) >= 4) {
                                        td8Var.h = r48Var3.H();
                                        td8Var.i = r48Var3.H();
                                        r48Var.K(D - 4);
                                        i11 = H - 11;
                                    }
                                }
                                int i12 = r48Var.b;
                                int i13 = r48Var.c;
                                if (i12 < i13 && i11 > 0) {
                                    int min = Math.min(i11, i13 - i12);
                                    r48Var3.k(i12, min, r48Var.a);
                                    r48Var.N(i12 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                td8Var.d = r48Var3.H();
                                td8Var.e = r48Var3.H();
                                r48Var3.O(11);
                                td8Var.f = r48Var3.H();
                                td8Var.g = r48Var3.H();
                                break;
                            }
                            break;
                    }
                    p63Var = null;
                    i3 = 0;
                } else {
                    if (td8Var.d == 0 || td8Var.e == 0 || td8Var.h == 0 || td8Var.i == 0 || (i4 = r48Var.c) == 0 || r48Var.b != i4 || !td8Var.c) {
                        p63Var = null;
                    } else {
                        r48Var.N(0);
                        int i14 = td8Var.h * td8Var.i;
                        int[] iArr2 = new int[i14];
                        int i15 = 0;
                        while (i15 < i14) {
                            int A6 = r48Var.A();
                            if (A6 != 0) {
                                i5 = i15 + 1;
                                iArr2[i15] = iArr[A6];
                            } else {
                                int A7 = r48Var.A();
                                if (A7 != 0) {
                                    i5 = ((A7 & 64) == 0 ? A7 & 63 : ((A7 & 63) << 8) | r48Var.A()) + i15;
                                    Arrays.fill(iArr2, i15, i5, (A7 & 128) == 0 ? iArr[0] : iArr[r48Var.A()]);
                                }
                            }
                            i15 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, td8Var.h, td8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = td8Var.f;
                        float f3 = td8Var.d;
                        float f4 = f2 / f3;
                        float f5 = td8Var.g;
                        float f6 = td8Var.e;
                        p63Var = new p63(null, null, null, createBitmap, f5 / f6, 0, 0, f4, 0, TLObject.FLAG_31, -3.4028235E38f, td8Var.h / f3, td8Var.i / f6, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                    }
                    i3 = 0;
                    td8Var.d = 0;
                    td8Var.e = 0;
                    td8Var.f = 0;
                    td8Var.g = 0;
                    td8Var.h = 0;
                    td8Var.i = 0;
                    r48Var.K(0);
                    td8Var.c = false;
                }
                r48Var3.N(i8);
            }
            if (p63Var != null) {
                arrayList.add(p63Var);
            }
            i6 = i3;
        }
        ov2Var.accept(new s63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public final List t() {
        ArrayList arrayList;
        if (((ArrayList) this.a).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.a)) {
            arrayList = new ArrayList((ArrayList) this.a);
        }
        return arrayList;
    }

    @Override // jmb
    public final int u() {
        return 2;
    }

    public final boolean w(Context context) {
        if (((Boolean) this.c) == null) {
            this.c = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!((Boolean) this.b).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.c).booleanValue();
    }

    public final boolean x(Context context) {
        Boolean bool = (Boolean) this.b;
        if (bool == null) {
            bool = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
            this.b = bool;
        }
        if (!bool.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.b).booleanValue();
    }

    public final void y(cu4 cu4Var) {
        ks4 ks4Var = cu4Var.c;
        String str = ks4Var.e;
        HashMap hashMap = (HashMap) this.b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(ks4Var.e, cu4Var);
        if (pt4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + ks4Var);
        }
    }

    public final void z(cu4 cu4Var) {
        HashMap hashMap = (HashMap) this.b;
        ks4 ks4Var = cu4Var.c;
        if (ks4Var.T) {
            ((st4) this.d).f(ks4Var);
        }
        if (hashMap.get(ks4Var.e) == cu4Var && ((cu4) hashMap.put(ks4Var.e, null)) != null && pt4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + ks4Var);
        }
    }

    @Override // jmb
    public final void reset() {
    }

    public /* synthetic */ zfa(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public zfa(byte b) {
        switch (b) {
            case 3:
                Random random = new Random();
                this.c = new HashMap();
                this.d = random;
                this.a = new HashMap();
                this.b = new HashMap();
                break;
            case 6:
                this.a = new ArrayList();
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            case 12:
                this.a = new r48();
                this.b = new r48();
                this.c = new td8();
                break;
            default:
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = new ArrayDeque();
                break;
        }
    }

    public zfa(or4 or4Var) {
        this.a = or4Var;
        this.b = null;
        this.c = uzb.a;
        this.d = null;
    }

    public zfa(yt7 yt7Var, ut7 ut7Var) {
        io7 io7Var = new io7();
        io7Var.a = new int[16];
        this.c = io7Var;
        this.a = yt7Var;
        this.b = ut7Var;
    }
}
