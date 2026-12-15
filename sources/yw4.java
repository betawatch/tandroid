// default package

import android.app.Application;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.WearAuthListenerService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class yw4 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public final Object c;

    public /* synthetic */ yw4(ej0 ej0Var, dw2 dw2Var, cw2 cw2Var) {
        this.a = (byte) 17;
        this.b = ej0Var;
        this.c = dw2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        fnf fnfVar = (fnf) this.b;
        synchronized (fnfVar) {
            if (iBinder == null) {
                fnfVar.b("Null service connection");
                return;
            }
            try {
                fnfVar.c = new ugc(iBinder);
                fnfVar.a = (byte) 2;
                ((ScheduledExecutorService) fnfVar.f.c).execute(new n2f(fnfVar, (byte) 1));
            } catch (RemoteException e) {
                fnfVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        yqf yqfVar = (yqf) this.c;
        fnf fnfVar = (fnf) this.b;
        int i = yqfVar.a;
        synchronized (fnfVar) {
            SparseArray sparseArray = fnfVar.e;
            yqf yqfVar2 = (yqf) sparseArray.get(i);
            if (yqfVar2 != null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                yqfVar2.c(new e50("Timed out waiting for response", null));
                fnfVar.d();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0049, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
    
        ((java.lang.Runnable) r10.b).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0073, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0074, code lost:
    
        r10.b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0076, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        qha.f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.b), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        boolean z = false;
        boolean z2 = false;
        while (true) {
            try {
                synchronized (((qha) this.c).b) {
                    if (!z) {
                        qha qhaVar = (qha) this.c;
                        if (qhaVar.c != 4) {
                            qhaVar.d++;
                            qhaVar.c = 4;
                            z = true;
                        }
                    }
                    Runnable runnable = (Runnable) ((qha) this.c).b.poll();
                    this.b = runnable;
                    if (runnable == null) {
                        ((qha) this.c).c = 1;
                    }
                }
                if (!z2) {
                    return;
                }
                this.b = null;
            } finally {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        l87 l87Var;
        boolean z;
        Throwable th = null;
        int i = 0;
        switch (this.a) {
            case 0:
                xw4 xw4Var = (xw4) this.c;
                qe6 qe6Var = (qe6) this.b;
                if (qe6Var instanceof u2) {
                    u2 u2Var = (u2) qe6Var;
                    if (u2Var instanceof p2) {
                        Object obj = u2Var.a;
                        if (obj instanceof k2) {
                            th = ((k2) obj).a;
                        }
                    }
                    if (th != null) {
                        xw4Var.l(th);
                        return;
                    }
                }
                try {
                    xw4Var.onSuccess(rye.a(qe6Var));
                    return;
                } catch (ExecutionException e) {
                    xw4Var.l(e.getCause());
                    return;
                } catch (Throwable th2) {
                    xw4Var.l(th2);
                    return;
                }
            case 1:
                b9 b9Var = (b9) this.b;
                e9 e9Var = (e9) this.c;
                n87 n87Var = e9Var.c;
                if (n87Var != null && (l87Var = n87Var.e) != null) {
                    l87Var.R1(n87Var);
                }
                View view = (View) e9Var.n;
                if (view != null && view.getWindowToken() != null) {
                    if (!b9Var.b()) {
                        if (b9Var.e != null) {
                            b9Var.d(0, 0, false, false);
                        }
                    }
                    e9Var.J = b9Var;
                }
                e9Var.L = null;
                return;
            case 2:
                ((Application) this.b).unregisterActivityLifecycleCallbacks((r9) this.c);
                return;
            case 3:
                wk0 wk0Var = ((lk0) this.c).m0;
                i4e i4eVar = wk0Var.c;
                if (i4eVar == null) {
                    i4eVar = new tk0();
                    wk0Var.c = i4eVar;
                }
                i4eVar.c((qk0) this.b);
                return;
            case 4:
                gw1 gw1Var = ((ru1) this.c).b;
                if (this == gw1Var.b6) {
                    gw1Var.rb((CharSequence) this.b, false);
                    gw1Var.b6 = null;
                    return;
                }
                return;
            case 5:
                dvb dvbVar = (dvb) this.b;
                boolean z2 = dvbVar.d.h;
                dvbVar.setChecked(!z2);
                ji2 ji2Var = ((fi2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = ji2Var.E;
                tL_chatBannedRights.send_media = z2;
                tL_chatBannedRights.send_gifs = z2;
                tL_chatBannedRights.send_inline = z2;
                tL_chatBannedRights.send_games = z2;
                tL_chatBannedRights.send_photos = z2;
                tL_chatBannedRights.send_videos = z2;
                tL_chatBannedRights.send_stickers = z2;
                tL_chatBannedRights.send_audios = z2;
                tL_chatBannedRights.send_docs = z2;
                tL_chatBannedRights.send_voices = z2;
                tL_chatBannedRights.send_roundvideos = z2;
                tL_chatBannedRights.embed_links = z2;
                tL_chatBannedRights.send_polls = z2;
                tL_chatBannedRights.send_reactions = z2;
                bm.Y3(ji2Var.c);
                di2 B0 = ji2Var.B0();
                ji2Var.G0();
                ji2Var.E0(B0);
                return;
            case 6:
                ve3 ve3Var = (ve3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    te3 te3Var = (te3) obj2;
                    ve3Var.B(te3Var);
                    ve3Var.x.add(te3Var);
                }
                arrayList.clear();
                ve3Var.v.remove(arrayList);
                return;
            case 7:
                ((e41) this.b).j();
                ((vy3) this.c).F = null;
                return;
            case 8:
                x06 x06Var = (x06) this.b;
                hh9 hh9Var = x06Var.e;
                b16 b16Var = (b16) this.c;
                RecyclerView recyclerView = b16Var.I;
                if (recyclerView == null || !recyclerView.H || x06Var.w || hh9Var.b() == -1) {
                    return;
                }
                qg9 itemAnimator = b16Var.I.getItemAnimator();
                if (itemAnimator == null || !itemAnimator.k()) {
                    ArrayList arrayList2 = b16Var.G;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        if (((x06) arrayList2.get(i)).x) {
                            i++;
                        }
                    }
                    b16Var.y.r(hh9Var);
                    return;
                }
                b16Var.I.post(this);
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    if (arrayList3.get(i2) != null && ((ug2) arrayList3.get(i2)).a != null) {
                        ((ug2) arrayList3.get(i2)).a.m(0);
                    }
                }
                bm.f3(new qo6((Object) this, (Object) arrayList3, (byte) 13));
                return;
            case 10:
                ((wr4) this.b).accept(this.c);
                return;
            case 11:
                try {
                    c();
                    return;
                } catch (Error e2) {
                    synchronized (((qha) this.c).b) {
                        ((qha) this.c).c = 1;
                        throw e2;
                    }
                }
            case 12:
                pm9 pm9Var = (pm9) this.c;
                try {
                    ((pm9) this.b).get();
                    pm9Var.k(null);
                    return;
                } catch (Exception e3) {
                    pm9Var.l(e3);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                pt ptVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((jt) ptVar.values()).iterator();
                while (it.hasNext()) {
                    ((qe6) it.next()).cancel(false);
                }
                ptVar.clear();
                shortcutInfoCompatSaverImpl.h((pm9) this.b);
                return;
            case 14:
                if (((pm9) this.b).a instanceof u3) {
                    return;
                }
                try {
                    ((Runnable) this.c).run();
                    ((pm9) this.b).k(null);
                    return;
                } catch (Exception e4) {
                    ((pm9) this.b).l(e4);
                    return;
                }
            case 15:
                te6 te6Var = (te6) this.b;
                se6 se6Var = (se6) this.c;
                re6 re6Var = te6Var.b;
                if (re6Var != null) {
                    se6Var.b(re6Var.a);
                    return;
                }
                return;
            case 16:
                ej0 ej0Var = (ej0) this.b;
                qj0 qj0Var = (qj0) this.c;
                mj0 mj0Var = (mj0) ej0Var.f.c;
                pj0 pj0Var = ej0Var.f;
                if (mj0Var != null) {
                    ((mj0) pj0Var.c).m(qj0Var, null, null);
                    return;
                } else {
                    swd.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 17:
                ej0 ej0Var2 = (ej0) this.b;
                dw2 dw2Var = (dw2) this.c;
                qj0 qj0Var2 = mzd.i;
                ej0Var2.y(24, 4, qj0Var2);
                dw2Var.d(qj0Var2);
                return;
            case 18:
                ej0 ej0Var3 = (ej0) this.b;
                o79 o79Var = (o79) this.c;
                qj0 qj0Var3 = mzd.i;
                ej0Var3.y(24, 9, qj0Var3);
                oud oudVar = avd.b;
                o79Var.a(qj0Var3, ixd.e);
                return;
            case 19:
                ((msd) this.b).V((j27) this.c);
                return;
            case 20:
                wud wudVar = ((pud) this.b).c;
                xkd xkdVar = (xkd) this.c;
                el6 el6Var = wud.H;
                String str = xkdVar.a;
                if (ef1.d(str, wudVar.v)) {
                    z = false;
                } else {
                    wudVar.v = str;
                    z = true;
                }
                wud.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(wudVar.o));
                oxf oxfVar = wudVar.E;
                if (oxfVar != null && (z || wudVar.o)) {
                    oxfVar.d();
                }
                wudVar.o = false;
                return;
            case 21:
                a();
                return;
            case 22:
                b();
                return;
            case 23:
                WearAuthListenerService wearAuthListenerService = ((bld) this.c).c;
                cle cleVar = (cle) this.b;
                String str2 = cleVar.b;
                String str3 = cleVar.d;
                byte[] bArr = cleVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, (Class<?>) LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e5) {
                        cg4.e("wear-auth: failed to pop LaunchActivity", e5);
                    }
                }
                bm.f3(new f0d(str2, str3, bArr, (byte) 11));
                return;
            case 24:
                wl4 wl4Var = (wl4) this.b;
                AtomicReference atomicReference = (AtomicReference) wl4Var.d;
                n7f.k(((Thread) atomicReference.getAndSet(Thread.currentThread())) == null);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    wl4Var.N();
                    return;
                } catch (Throwable th3) {
                    try {
                        atomicReference.set(null);
                        wl4Var.N();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            default:
                rsd rsdVar = (rsd) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((bld) this.c).c;
                rsdVar.b(wearAuthListenerService2);
                rsdVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                lp3 lp3Var = new lp3(yw4.class.getSimpleName(), (byte) 24);
                yt4 yt4Var = new yt4((byte) 11, false);
                ((yt4) lp3Var.d).c = yt4Var;
                lp3Var.d = yt4Var;
                yt4Var.b = (xw4) obj;
                return lp3Var.toString();
            case 11:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((qha) obj).c;
                sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE");
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ yw4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ yw4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public yw4(qha qhaVar) {
        this.a = (byte) 11;
        this.c = qhaVar;
    }

    public yw4(b16 b16Var, x06 x06Var, int i) {
        this.a = (byte) 8;
        this.c = b16Var;
        this.b = x06Var;
    }
}
