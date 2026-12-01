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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wu4 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public final Object c;

    public /* synthetic */ wu4(fi0 fi0Var, qu2 qu2Var, pu2 pu2Var) {
        this.a = (byte) 17;
        this.b = fi0Var;
        this.c = qu2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        thf thfVar = (thf) this.b;
        synchronized (thfVar) {
            if (iBinder == null) {
                thfVar.b("Null service connection");
                return;
            }
            try {
                thfVar.c = new pob(iBinder);
                thfVar.a = (byte) 2;
                ((ScheduledExecutorService) thfVar.f.c).execute(new cxe(thfVar, (byte) 1));
            } catch (RemoteException e) {
                thfVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        llf llfVar = (llf) this.c;
        thf thfVar = (thf) this.b;
        int i = llfVar.a;
        synchronized (thfVar) {
            SparseArray sparseArray = thfVar.e;
            llf llfVar2 = (llf) sparseArray.get(i);
            if (llfVar2 != null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                llfVar2.c(new f40("Timed out waiting for response", null));
                thfVar.d();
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
    
        kda.f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.b), (java.lang.Throwable) r3);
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
                synchronized (((kda) this.c).b) {
                    if (!z) {
                        kda kdaVar = (kda) this.c;
                        if (kdaVar.c != 4) {
                            kdaVar.d++;
                            kdaVar.c = 4;
                            z = true;
                        }
                    }
                    Runnable runnable = (Runnable) ((kda) this.c).b.poll();
                    this.b = runnable;
                    if (runnable == null) {
                        ((kda) this.c).c = 1;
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
        i57 i57Var;
        boolean z;
        byte b = 9;
        Throwable th = null;
        int i = 0;
        switch (this.a) {
            case 0:
                vu4 vu4Var = (vu4) this.c;
                bb6 bb6Var = (bb6) this.b;
                if (bb6Var instanceof u2) {
                    u2 u2Var = (u2) bb6Var;
                    if (u2Var instanceof p2) {
                        Object obj = u2Var.a;
                        if (obj instanceof k2) {
                            th = ((k2) obj).a;
                        }
                    }
                    if (th != null) {
                        vu4Var.k(th);
                        return;
                    }
                }
                try {
                    vu4Var.onSuccess(ete.a(bb6Var));
                    return;
                } catch (ExecutionException e) {
                    vu4Var.k(e.getCause());
                    return;
                } catch (Throwable th2) {
                    vu4Var.k(th2);
                    return;
                }
            case 1:
                y8 y8Var = (y8) this.b;
                b9 b9Var = (b9) this.c;
                k57 k57Var = b9Var.c;
                if (k57Var != null && (i57Var = k57Var.e) != null) {
                    i57Var.T1(k57Var);
                }
                View view = (View) b9Var.n;
                if (view != null && view.getWindowToken() != null) {
                    if (!y8Var.b()) {
                        if (y8Var.e != null) {
                            y8Var.d(0, 0, false, false);
                        }
                    }
                    b9Var.J = y8Var;
                }
                b9Var.L = null;
                return;
            case 2:
                ((Application) this.b).unregisterActivityLifecycleCallbacks((o9) this.c);
                return;
            case 3:
                xj0 xj0Var = ((mj0) this.c).m0;
                vyd vydVar = xj0Var.c;
                if (vydVar == null) {
                    vydVar = new uj0();
                    xj0Var.c = vydVar;
                }
                vydVar.c((rj0) this.b);
                return;
            case 4:
                ov1 ov1Var = ((zt1) this.c).b;
                if (this == ov1Var.b6) {
                    ov1Var.tb((CharSequence) this.b, false);
                    ov1Var.b6 = null;
                    return;
                }
                return;
            case 5:
                ypb ypbVar = (ypb) this.b;
                boolean z2 = ypbVar.d.h;
                ypbVar.setChecked(!z2);
                eh2 eh2Var = ((ah2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = eh2Var.E;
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
                gl.W3(eh2Var.c);
                yg2 z0 = eh2Var.z0();
                eh2Var.E0();
                eh2Var.C0(z0);
                return;
            case 6:
                fd3 fd3Var = (fd3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    dd3 dd3Var = (dd3) obj2;
                    fd3Var.B(dd3Var);
                    fd3Var.x.add(dd3Var);
                }
                arrayList.clear();
                fd3Var.v.remove(arrayList);
                return;
            case 7:
                ((h31) this.b).j();
                ((dx3) this.c).F = null;
                return;
            case 8:
                kx5 kx5Var = (kx5) this.b;
                yc9 yc9Var = kx5Var.e;
                ox5 ox5Var = (ox5) this.c;
                RecyclerView recyclerView = ox5Var.I;
                if (recyclerView == null || !recyclerView.H || kx5Var.w || yc9Var.b() == -1) {
                    return;
                }
                gc9 itemAnimator = ox5Var.I.getItemAnimator();
                if (itemAnimator == null || !itemAnimator.k()) {
                    ArrayList arrayList2 = ox5Var.G;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        if (((kx5) arrayList2.get(i)).x) {
                            i++;
                        }
                    }
                    ox5Var.y.r(yc9Var);
                    return;
                }
                ox5Var.I.post(this);
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    if (arrayList3.get(i2) != null && ((qf2) arrayList3.get(i2)).a != null) {
                        ((qf2) arrayList3.get(i2)).a.m(0);
                    }
                }
                gl.d3(new tq6(this, arrayList3, b));
                return;
            case 10:
                ((yp4) this.b).accept(this.c);
                return;
            case 11:
                try {
                    c();
                    return;
                } catch (Error e2) {
                    synchronized (((kda) this.c).b) {
                        ((kda) this.c).c = 1;
                        throw e2;
                    }
                }
            case 12:
                ni9 ni9Var = (ni9) this.c;
                try {
                    ((ni9) this.b).get();
                    ni9Var.k(null);
                    return;
                } catch (Exception e3) {
                    ni9Var.l(e3);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                os osVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((is) osVar.values()).iterator();
                while (it.hasNext()) {
                    ((bb6) it.next()).cancel(false);
                }
                osVar.clear();
                shortcutInfoCompatSaverImpl.h((ni9) this.b);
                return;
            case 14:
                if (((ni9) this.b).a instanceof u3) {
                    return;
                }
                try {
                    ((Runnable) this.c).run();
                    ((ni9) this.b).k(null);
                    return;
                } catch (Exception e4) {
                    ((ni9) this.b).l(e4);
                    return;
                }
            case 15:
                eb6 eb6Var = (eb6) this.b;
                db6 db6Var = (db6) this.c;
                cb6 cb6Var = eb6Var.b;
                if (cb6Var != null) {
                    db6Var.a(cb6Var.a);
                    return;
                }
                return;
            case 16:
                fi0 fi0Var = (fi0) this.b;
                ri0 ri0Var = (ri0) this.c;
                ni0 ni0Var = (ni0) fi0Var.f.c;
                qi0 qi0Var = fi0Var.f;
                if (ni0Var != null) {
                    ((ni0) qi0Var.c).m(ri0Var, null, null);
                    return;
                } else {
                    grd.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 17:
                fi0 fi0Var2 = (fi0) this.b;
                qu2 qu2Var = (qu2) this.c;
                ri0 ri0Var2 = aud.i;
                fi0Var2.y(24, 4, ri0Var2);
                qu2Var.d(ri0Var2);
                return;
            case 18:
                fi0 fi0Var3 = (fi0) this.b;
                z29 z29Var = (z29) this.c;
                ri0 ri0Var3 = aud.i;
                fi0Var3.y(24, 9, ri0Var3);
                cpd cpdVar = opd.b;
                z29Var.a(ri0Var3, wrd.e);
                return;
            case 19:
                ((and) this.b).V((hz6) this.c);
                return;
            case 20:
                kpd kpdVar = ((dpd) this.b).c;
                lfd lfdVar = (lfd) this.c;
                ph6 ph6Var = kpd.H;
                String str = lfdVar.a;
                if (ee1.d(str, kpdVar.v)) {
                    z = false;
                } else {
                    kpdVar.v = str;
                    z = true;
                }
                kpd.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(kpdVar.o));
                bsf bsfVar = kpdVar.E;
                if (bsfVar != null && (z || kpdVar.o)) {
                    bsfVar.d();
                }
                kpdVar.o = false;
                return;
            case 21:
                a();
                return;
            case 22:
                b();
                return;
            case 23:
                WearAuthListenerService wearAuthListenerService = ((pfd) this.c).c;
                qfe qfeVar = (qfe) this.b;
                String str2 = qfeVar.b;
                String str3 = qfeVar.d;
                byte[] bArr = qfeVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, (Class<?>) LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e5) {
                        ae4.e("wear-auth: failed to pop LaunchActivity", e5);
                    }
                }
                gl.d3(new pxc(str2, str3, bArr, false, (byte) 5));
                return;
            case 24:
                wj4 wj4Var = (wj4) this.b;
                AtomicReference atomicReference = (AtomicReference) wj4Var.d;
                w1f.k(((Thread) atomicReference.getAndSet(Thread.currentThread())) == null);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    wj4Var.N();
                    return;
                } finally {
                }
            default:
                fnd fndVar = (fnd) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((pfd) this.c).c;
                fndVar.b(wearAuthListenerService2);
                fndVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                vn3 vn3Var = new vn3(wu4.class.getSimpleName(), (byte) 23);
                ap4 ap4Var = new ap4((byte) 12);
                ((ap4) vn3Var.d).c = ap4Var;
                vn3Var.d = ap4Var;
                ap4Var.b = (vu4) obj;
                return vn3Var.toString();
            case 11:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((kda) obj).c;
                sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE");
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ wu4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ wu4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public wu4(kda kdaVar) {
        this.a = (byte) 11;
        this.c = kdaVar;
    }

    public wu4(ox5 ox5Var, kx5 kx5Var, int i) {
        this.a = (byte) 8;
        this.c = ox5Var;
        this.b = kx5Var;
    }
}
