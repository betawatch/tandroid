// default package

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xcg {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final geg b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final oeg i;
    public c8a m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final keg k = new IBinder.DeathRecipient() { // from class: keg
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            xcg xcgVar = xcg.this;
            int i = 0;
            xcgVar.b.b("reportBinderDeath", new Object[0]);
            if (xcgVar.j.get() != null) {
                o7f.e();
                return;
            }
            xcgVar.b.b("%s : Binder has died.", xcgVar.c);
            ArrayList arrayList = xcgVar.d;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ieg) obj).a(new RemoteException(String.valueOf(xcgVar.c).concat(" : Binder has died.")));
            }
            xcgVar.d.clear();
            synchronized (xcgVar.f) {
                xcgVar.e();
            }
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [keg] */
    public xcg(Context context, geg gegVar, String str, Intent intent, oeg oegVar) {
        this.a = context;
        this.b = gegVar;
        this.c = str;
        this.h = intent;
        this.i = oegVar;
    }

    public static void b(xcg xcgVar, ieg iegVar) {
        IInterface iInterface = xcgVar.n;
        geg gegVar = xcgVar.b;
        ArrayList arrayList = xcgVar.d;
        int i = 0;
        if (iInterface != null || xcgVar.g) {
            if (!xcgVar.g) {
                iegVar.run();
                return;
            } else {
                gegVar.b("Waiting to bind to the service.", new Object[0]);
                arrayList.add(iegVar);
                return;
            }
        }
        gegVar.b("Initiate binding to the service.", new Object[0]);
        arrayList.add(iegVar);
        c8a c8aVar = new c8a(xcgVar, (byte) 1);
        xcgVar.m = c8aVar;
        xcgVar.g = true;
        if (xcgVar.a.bindService(xcgVar.h, c8aVar, 1)) {
            return;
        }
        gegVar.b("Failed to bind to the service.", new Object[0]);
        xcgVar.g = false;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ieg) obj).a(new ycg("Failed to bind to the service."));
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap hashMap = o;
        synchronized (hashMap) {
            if (!hashMap.containsKey(this.c)) {
                HandlerThread handlerThread = new HandlerThread(this.c, 10);
                handlerThread.start();
                hashMap.put(this.c, new Handler(handlerThread.getLooper()));
            }
            handler = (Handler) hashMap.get(this.c);
        }
        return handler;
    }

    public final void c(ieg iegVar, TaskCompletionSource taskCompletionSource) {
        a().post(new meg(this, iegVar.c(), taskCompletionSource, iegVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new wcg(this, (byte) 1));
    }

    public final void e() {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
