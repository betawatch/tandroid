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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class vu4 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public final Object c;

    public /* synthetic */ vu4(fi0 fi0Var, qu2 qu2Var, pu2 pu2Var) {
        this.a = (byte) 17;
        this.b = fi0Var;
        this.c = qu2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        uhf uhfVar = (uhf) this.b;
        synchronized (uhfVar) {
            if (iBinder == null) {
                uhfVar.b("Null service connection");
                return;
            }
            try {
                uhfVar.c = new qob(iBinder);
                uhfVar.a = (byte) 2;
                ((ScheduledExecutorService) uhfVar.f.c).execute(new dxe(uhfVar, (byte) 1));
            } catch (RemoteException e) {
                uhfVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        mlf mlfVar = (mlf) this.c;
        uhf uhfVar = (uhf) this.b;
        int i = mlfVar.a;
        synchronized (uhfVar) {
            SparseArray sparseArray = uhfVar.e;
            mlf mlfVar2 = (mlf) sparseArray.get(i);
            if (mlfVar2 != null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                mlfVar2.c(new f40("Timed out waiting for response", null));
                uhfVar.d();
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
    
        lda.f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.b), (java.lang.Throwable) r3);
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
                synchronized (((lda) this.c).b) {
                    if (!z) {
                        lda ldaVar = (lda) this.c;
                        if (ldaVar.c != 4) {
                            ldaVar.d++;
                            ldaVar.c = 4;
                            z = true;
                        }
                    }
                    Runnable runnable = (Runnable) ((lda) this.c).b.poll();
                    this.b = runnable;
                    if (runnable == null) {
                        ((lda) this.c).c = 1;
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
        h57 h57Var;
        boolean z;
        byte b = 9;
        Throwable th = null;
        int i = 0;
        switch (this.a) {
            case 0:
                uu4 uu4Var = (uu4) this.c;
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
                        uu4Var.j(th);
                        return;
                    }
                }
                try {
                    uu4Var.onSuccess(fte.a(bb6Var));
                    return;
                } catch (ExecutionException e) {
                    uu4Var.j(e.getCause());
                    return;
                } catch (Throwable th2) {
                    uu4Var.j(th2);
                    return;
                }
            case 1:
                y8 y8Var = (y8) this.b;
                b9 b9Var = (b9) this.c;
                j57 j57Var = b9Var.c;
                if (j57Var != null && (h57Var = j57Var.e) != null) {
                    h57Var.T1(j57Var);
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
                wyd wydVar = xj0Var.c;
                if (wydVar == null) {
                    wydVar = new uj0();
                    xj0Var.c = wydVar;
                }
                wydVar.c((rj0) this.b);
                return;
            case 4:
                ov1 ov1Var = ((zt1) this.c).b;
                if (this == ov1Var.b6) {
                    ov1Var.ub((CharSequence) this.b, false);
                    ov1Var.b6 = null;
                    return;
                }
                return;
            case 5:
                aqb aqbVar = (aqb) this.b;
                boolean z2 = aqbVar.d.h;
                aqbVar.setChecked(!z2);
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
                yg2 A0 = eh2Var.A0();
                eh2Var.F0();
                eh2Var.D0(A0);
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
                jx5 jx5Var = (jx5) this.b;
                zc9 zc9Var = jx5Var.e;
                nx5 nx5Var = (nx5) this.c;
                RecyclerView recyclerView = nx5Var.I;
                if (recyclerView == null || !recyclerView.H || jx5Var.w || zc9Var.b() == -1) {
                    return;
                }
                hc9 itemAnimator = nx5Var.I.getItemAnimator();
                if (itemAnimator == null || !itemAnimator.k()) {
                    ArrayList arrayList2 = nx5Var.G;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        if (((jx5) arrayList2.get(i)).x) {
                            i++;
                        }
                    }
                    nx5Var.y.r(zc9Var);
                    return;
                }
                nx5Var.I.post(this);
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    if (arrayList3.get(i2) != null && ((qf2) arrayList3.get(i2)).a != null) {
                        ((qf2) arrayList3.get(i2)).a.m(0);
                    }
                }
                gl.d3(new sq6(this, arrayList3, b));
                return;
            case 10:
                ((xp4) this.b).accept(this.c);
                return;
            case 11:
                try {
                    c();
                    return;
                } catch (Error e2) {
                    synchronized (((lda) this.c).b) {
                        ((lda) this.c).c = 1;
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
                    hrd.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 17:
                fi0 fi0Var2 = (fi0) this.b;
                qu2 qu2Var = (qu2) this.c;
                ri0 ri0Var2 = bud.i;
                fi0Var2.y(24, 4, ri0Var2);
                qu2Var.d(ri0Var2);
                return;
            case 18:
                fi0 fi0Var3 = (fi0) this.b;
                a39 a39Var = (a39) this.c;
                ri0 ri0Var3 = bud.i;
                fi0Var3.y(24, 9, ri0Var3);
                dpd dpdVar = ppd.b;
                a39Var.a(ri0Var3, xrd.e);
                return;
            case 19:
                ((bnd) this.b).V((gz6) this.c);
                return;
            case 20:
                lpd lpdVar = ((epd) this.b).c;
                mfd mfdVar = (mfd) this.c;
                oh6 oh6Var = lpd.H;
                String str = mfdVar.a;
                if (ee1.d(str, lpdVar.v)) {
                    z = false;
                } else {
                    lpdVar.v = str;
                    z = true;
                }
                lpd.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(lpdVar.o));
                csf csfVar = lpdVar.E;
                if (csfVar != null && (z || lpdVar.o)) {
                    csfVar.d();
                }
                lpdVar.o = false;
                return;
            case 21:
                a();
                return;
            case 22:
                b();
                return;
            case 23:
                WearAuthListenerService wearAuthListenerService = ((qfd) this.c).c;
                rfe rfeVar = (rfe) this.b;
                String str2 = rfeVar.b;
                String str3 = rfeVar.d;
                byte[] bArr = rfeVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, (Class<?>) LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e5) {
                        zd4.e("wear-auth: failed to pop LaunchActivity", e5);
                    }
                }
                gl.d3(new pxc(bArr, str2, str3));
                return;
            case 24:
                wj4 wj4Var = (wj4) this.b;
                AtomicReference atomicReference = (AtomicReference) wj4Var.d;
                x1f.k(((Thread) atomicReference.getAndSet(Thread.currentThread())) == null);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    wj4Var.N();
                    return;
                } catch (Throwable th3) {
                    try {
                        atomicReference.set(null);
                        wj4Var.N();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            default:
                gnd gndVar = (gnd) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((qfd) this.c).c;
                gndVar.b(wearAuthListenerService2);
                gndVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                un3 un3Var = new un3(vu4.class.getSimpleName(), (byte) 23);
                zo4 zo4Var = new zo4((byte) 12);
                ((zo4) un3Var.d).c = zo4Var;
                un3Var.d = zo4Var;
                zo4Var.b = (uu4) obj;
                return un3Var.toString();
            case 11:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((lda) obj).c;
                sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE");
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ vu4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ vu4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public vu4(lda ldaVar) {
        this.a = (byte) 11;
        this.c = ldaVar;
    }

    public vu4(nx5 nx5Var, jx5 jx5Var, int i) {
        this.a = (byte) 8;
        this.c = nx5Var;
        this.b = jx5Var;
    }
}
