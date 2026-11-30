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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zt4 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public final Object c;

    public /* synthetic */ zt4(vh0 vh0Var, wt2 wt2Var, vt2 vt2Var) {
        this.a = (byte) 17;
        this.b = vh0Var;
        this.c = wt2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        rgf rgfVar = (rgf) this.b;
        synchronized (rgfVar) {
            if (iBinder == null) {
                rgfVar.b("Null service connection");
                return;
            }
            try {
                rgfVar.c = new ylc(iBinder);
                rgfVar.a = (byte) 2;
                ((ScheduledExecutorService) rgfVar.f.c).execute(new awe(rgfVar, (byte) 1));
            } catch (RemoteException e) {
                rgfVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        jkf jkfVar = (jkf) this.c;
        rgf rgfVar = (rgf) this.b;
        int i = jkfVar.a;
        synchronized (rgfVar) {
            SparseArray sparseArray = rgfVar.e;
            jkf jkfVar2 = (jkf) sparseArray.get(i);
            if (jkfVar2 != null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                jkfVar2.c(new v30("Timed out waiting for response", null));
                rgfVar.d();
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
    
        gca.f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.b), (java.lang.Throwable) r3);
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
                synchronized (((gca) this.c).b) {
                    if (!z) {
                        gca gcaVar = (gca) this.c;
                        if (gcaVar.c != 4) {
                            gcaVar.d++;
                            gcaVar.c = 4;
                            z = true;
                        }
                    }
                    Runnable runnable = (Runnable) ((gca) this.c).b.poll();
                    this.b = runnable;
                    if (runnable == null) {
                        ((gca) this.c).c = 1;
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
        j47 j47Var;
        boolean z;
        Throwable th = null;
        int i = 0;
        switch (this.a) {
            case 0:
                yt4 yt4Var = (yt4) this.c;
                da6 da6Var = (da6) this.b;
                if (da6Var instanceof u2) {
                    u2 u2Var = (u2) da6Var;
                    if (u2Var instanceof p2) {
                        Object obj = u2Var.a;
                        if (obj instanceof k2) {
                            th = ((k2) obj).a;
                        }
                    }
                    if (th != null) {
                        yt4Var.j(th);
                        return;
                    }
                }
                try {
                    yt4Var.onSuccess(zre.a(da6Var));
                    return;
                } catch (ExecutionException e) {
                    yt4Var.j(e.getCause());
                    return;
                } catch (Throwable th2) {
                    yt4Var.j(th2);
                    return;
                }
            case 1:
                y8 y8Var = (y8) this.b;
                b9 b9Var = (b9) this.c;
                l47 l47Var = b9Var.c;
                if (l47Var != null && (j47Var = l47Var.e) != null) {
                    j47Var.Q1(l47Var);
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
                mj0 mj0Var = ((bj0) this.c).m0;
                mxd mxdVar = mj0Var.c;
                if (mxdVar == null) {
                    mxdVar = new jj0();
                    mj0Var.c = mxdVar;
                }
                mxdVar.c((gj0) this.b);
                return;
            case 4:
                cv1 cv1Var = ((nt1) this.c).b;
                if (this == cv1Var.b6) {
                    cv1Var.tb((CharSequence) this.b, false);
                    cv1Var.b6 = null;
                    return;
                }
                return;
            case 5:
                sob sobVar = (sob) this.b;
                boolean z2 = sobVar.d.h;
                sobVar.setChecked(!z2);
                lg2 lg2Var = ((hg2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = lg2Var.E;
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
                hl.W3(lg2Var.c);
                fg2 z0 = lg2Var.z0();
                lg2Var.E0();
                lg2Var.C0(z0);
                return;
            case 6:
                lc3 lc3Var = (lc3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    jc3 jc3Var = (jc3) obj2;
                    lc3Var.B(jc3Var);
                    lc3Var.x.add(jc3Var);
                }
                arrayList.clear();
                lc3Var.v.remove(arrayList);
                return;
            case 7:
                ((w21) this.b).j();
                ((fw3) this.c).F = null;
                return;
            case 8:
                lw5 lw5Var = (lw5) this.b;
                ub9 ub9Var = lw5Var.e;
                pw5 pw5Var = (pw5) this.c;
                RecyclerView recyclerView = pw5Var.I;
                if (recyclerView == null || !recyclerView.H || lw5Var.w || ub9Var.b() == -1) {
                    return;
                }
                cb9 itemAnimator = pw5Var.I.getItemAnimator();
                if (itemAnimator == null || !itemAnimator.k()) {
                    ArrayList arrayList2 = pw5Var.G;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        if (((lw5) arrayList2.get(i)).x) {
                            i++;
                        }
                    }
                    pw5Var.y.r(ub9Var);
                    return;
                }
                pw5Var.I.post(this);
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    if (arrayList3.get(i2) != null && ((xe2) arrayList3.get(i2)).a != null) {
                        ((xe2) arrayList3.get(i2)).a.m(0);
                    }
                }
                hl.d3(new vp6((Object) this, (Object) arrayList3, (byte) 10));
                return;
            case 10:
                ((bp4) this.b).accept(this.c);
                return;
            case 11:
                try {
                    c();
                    return;
                } catch (Error e2) {
                    synchronized (((gca) this.c).b) {
                        ((gca) this.c).c = 1;
                        throw e2;
                    }
                }
            case 12:
                jh9 jh9Var = (jh9) this.c;
                try {
                    ((jh9) this.b).get();
                    jh9Var.k(null);
                    return;
                } catch (Exception e3) {
                    jh9Var.l(e3);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                ps psVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((js) psVar.values()).iterator();
                while (it.hasNext()) {
                    ((da6) it.next()).cancel(false);
                }
                psVar.clear();
                shortcutInfoCompatSaverImpl.h((jh9) this.b);
                return;
            case 14:
                if (((jh9) this.b).a instanceof u3) {
                    return;
                }
                try {
                    ((Runnable) this.c).run();
                    ((jh9) this.b).k(null);
                    return;
                } catch (Exception e4) {
                    ((jh9) this.b).l(e4);
                    return;
                }
            case 15:
                ga6 ga6Var = (ga6) this.b;
                fa6 fa6Var = (fa6) this.c;
                ea6 ea6Var = ga6Var.b;
                if (ea6Var != null) {
                    fa6Var.R(ea6Var.a);
                    return;
                }
                return;
            case 16:
                vh0 vh0Var = (vh0) this.b;
                gi0 gi0Var = (gi0) this.c;
                di0 di0Var = (di0) vh0Var.f.c;
                fi0 fi0Var = vh0Var.f;
                if (di0Var != null) {
                    ((di0) fi0Var.c).m(gi0Var, null, null);
                    return;
                } else {
                    dqd.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 17:
                vh0 vh0Var2 = (vh0) this.b;
                wt2 wt2Var = (wt2) this.c;
                gi0 gi0Var2 = wsd.i;
                vh0Var2.x(24, 4, gi0Var2);
                wt2Var.d(gi0Var2);
                return;
            case 18:
                vh0 vh0Var3 = (vh0) this.b;
                w19 w19Var = (w19) this.c;
                gi0 gi0Var3 = wsd.i;
                vh0Var3.x(24, 9, gi0Var3);
                ynd yndVar = kod.b;
                w19Var.a(gi0Var3, tqd.e);
                return;
            case 19:
                ((wld) this.b).V((iy6) this.c);
                return;
            case 20:
                god godVar = ((znd) this.b).c;
                ied iedVar = (ied) this.c;
                rg6 rg6Var = god.H;
                String str = iedVar.a;
                if (sd1.d(str, godVar.v)) {
                    z = false;
                } else {
                    godVar.v = str;
                    z = true;
                }
                god.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(godVar.o));
                zqf zqfVar = godVar.E;
                if (zqfVar != null && (z || godVar.o)) {
                    zqfVar.d();
                }
                godVar.o = false;
                return;
            case 21:
                a();
                return;
            case 22:
                b();
                return;
            case 23:
                WearAuthListenerService wearAuthListenerService = ((med) this.c).c;
                oee oeeVar = (oee) this.b;
                String str2 = oeeVar.b;
                String str3 = oeeVar.d;
                byte[] bArr = oeeVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, (Class<?>) LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e5) {
                        ed4.e("wear-auth: failed to pop LaunchActivity", e5);
                    }
                }
                hl.d3(new kwc(bArr, str2, str3));
                return;
            case 24:
                zi4 zi4Var = (zi4) this.b;
                AtomicReference atomicReference = (AtomicReference) zi4Var.d;
                r0f.k(((Thread) atomicReference.getAndSet(Thread.currentThread())) == null);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    zi4Var.N();
                    return;
                } catch (Throwable th3) {
                    try {
                        atomicReference.set(null);
                        zi4Var.N();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            default:
                bmd bmdVar = (bmd) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((med) this.c).c;
                bmdVar.b(wearAuthListenerService2);
                bmdVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                cn3 cn3Var = new cn3(zt4.class.getSimpleName(), (byte) 23);
                wn4 wn4Var = new wn4((byte) 13);
                ((wn4) cn3Var.d).c = wn4Var;
                cn3Var.d = wn4Var;
                wn4Var.b = (yt4) obj;
                return cn3Var.toString();
            case 11:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((gca) obj).c;
                sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE");
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ zt4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ zt4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public zt4(gca gcaVar) {
        this.a = (byte) 11;
        this.c = gcaVar;
    }

    public zt4(pw5 pw5Var, lw5 lw5Var, int i) {
        this.a = (byte) 8;
        this.c = pw5Var;
        this.b = lw5Var;
    }
}
