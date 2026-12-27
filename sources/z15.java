// default package

import android.app.Application;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.xmlpull.v1.XmlSerializer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class z15 implements Runnable {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public z15(e76 e76Var, a76 a76Var, int i) {
        this.a = (byte) 8;
        this.c = e76Var;
        this.b = a76Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ff7 ff7Var;
        Exception exc;
        boolean z;
        yu5 yu5Var;
        yu5 cqhVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        byte b = 24;
        Throwable th = null;
        FileOutputStream fileOutputStream = null;
        th = null;
        switch (this.a) {
            case 0:
                y15 y15Var = (y15) this.c;
                xk6 xk6Var = (xk6) this.b;
                if (xk6Var instanceof t2) {
                    t2 t2Var = (t2) xk6Var;
                    if (t2Var instanceof o2) {
                        Object obj = t2Var.a;
                        if (obj instanceof j2) {
                            th = ((j2) obj).a;
                        }
                    }
                    if (th != null) {
                        y15Var.g(th);
                        return;
                    }
                }
                try {
                    y15Var.onSuccess(kvg.a(xk6Var));
                    return;
                } catch (ExecutionException e) {
                    y15Var.g(e.getCause());
                    return;
                } catch (Throwable th2) {
                    y15Var.g(th2);
                    return;
                }
            case 1:
                b9 b9Var = (b9) this.b;
                e9 e9Var = (e9) this.c;
                hf7 hf7Var = e9Var.c;
                if (hf7Var != null && (ff7Var = hf7Var.e) != null) {
                    ff7Var.u0(hf7Var);
                }
                View view = (View) e9Var.n;
                if (view != null && view.getWindowToken() != null) {
                    if (!b9Var.b()) {
                        if (b9Var.e != null) {
                            b9Var.d(0, 0, false, false);
                        }
                    }
                    e9Var.M = b9Var;
                }
                e9Var.O = null;
                return;
            case 2:
                ((Application) this.b).unregisterActivityLifecycleCallbacks((r9) this.c);
                return;
            case 3:
                em0 em0Var = ((tl0) this.c).p0;
                v0g v0gVar = em0Var.c;
                if (v0gVar == null) {
                    v0gVar = new bm0();
                    em0Var.c = v0gVar;
                }
                v0gVar.c((yl0) this.b);
                return;
            case 4:
                rx1 rx1Var = ((bw1) this.c).b;
                if (this == rx1Var.g6) {
                    rx1Var.Fb((CharSequence) this.b, false);
                    rx1Var.g6 = null;
                    return;
                }
                return;
            case 5:
                kod kodVar = (kod) this.b;
                boolean z9 = kodVar.d.h;
                kodVar.setChecked(!z9);
                hk2 hk2Var = ((dk2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = hk2Var.H;
                tL_chatBannedRights.send_media = z9;
                tL_chatBannedRights.send_gifs = z9;
                tL_chatBannedRights.send_inline = z9;
                tL_chatBannedRights.send_games = z9;
                tL_chatBannedRights.send_photos = z9;
                tL_chatBannedRights.send_videos = z9;
                tL_chatBannedRights.send_stickers = z9;
                tL_chatBannedRights.send_audios = z9;
                tL_chatBannedRights.send_docs = z9;
                tL_chatBannedRights.send_voices = z9;
                tL_chatBannedRights.send_roundvideos = z9;
                tL_chatBannedRights.embed_links = z9;
                tL_chatBannedRights.send_polls = z9;
                tL_chatBannedRights.send_reactions = z9;
                an.a4(hk2Var.c);
                bk2 I0 = hk2Var.I0();
                hk2Var.N0();
                hk2Var.L0(I0);
                return;
            case 6:
                lh3 lh3Var = (lh3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    jh3 jh3Var = (jh3) obj2;
                    lh3Var.B(jh3Var);
                    lh3Var.x.add(jh3Var);
                }
                arrayList.clear();
                lh3Var.v.remove(arrayList);
                return;
            case 7:
                ((q51) this.b).j();
                ((t24) this.c).I = null;
                return;
            case 8:
                a76 a76Var = (a76) this.b;
                pp9 pp9Var = a76Var.e;
                e76 e76Var = (e76) this.c;
                RecyclerView recyclerView = e76Var.L;
                if (recyclerView == null || !recyclerView.K || a76Var.w || pp9Var.b() == -1) {
                    return;
                }
                yo9 itemAnimator = e76Var.L.getItemAnimator();
                if (itemAnimator == null || !itemAnimator.k()) {
                    ArrayList arrayList2 = e76Var.J;
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        if (((a76) arrayList2.get(i2)).x) {
                        }
                    }
                    e76Var.y.r(pp9Var);
                    return;
                }
                e76Var.L.post(this);
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    if (arrayList3.get(i3) != null && ((si2) arrayList3.get(i3)).a != null) {
                        ((si2) arrayList3.get(i3)).a.n(0);
                    }
                }
                an.h3(new dt6(this, arrayList3, b));
                return;
            case 10:
                ((qw4) this.b).accept(this.c);
                return;
            case 11:
                td4 td4Var = (td4) this.c;
                g36 g36Var = (g36) this.b;
                g36Var.removeCallbacks(this);
                if (y6a.n0 == this) {
                    y6a.n0 = null;
                }
                td4Var.T0(g36Var);
                td4Var.h1();
                return;
            case 12:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                shortcutInfoCompatSaverImpl.e(arrayList4);
                File file = shortcutInfoCompatSaverImpl.f;
                ta7 ta7Var = new ta7(file);
                File file2 = (File) ta7Var.c;
                try {
                    FileOutputStream C0 = ta7Var.C0();
                    try {
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(C0);
                        XmlSerializer newSerializer = Xml.newSerializer();
                        newSerializer.setOutput(bufferedOutputStream, "UTF_8");
                        newSerializer.startDocument(null, Boolean.TRUE);
                        newSerializer.startTag(null, "share_targets");
                        int size3 = arrayList4.size();
                        int i4 = 0;
                        while (i4 < size3) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            z6h.e(newSerializer, (z2b) obj3);
                        }
                        newSerializer.endTag(null, "share_targets");
                        newSerializer.endDocument();
                        bufferedOutputStream.flush();
                        C0.flush();
                        try {
                            C0.getFD().sync();
                            z = true;
                        } catch (IOException unused) {
                            z = false;
                        }
                        if (!z) {
                            Log.e("AtomicFile", "Failed to sync file output stream");
                        }
                        try {
                            C0.close();
                        } catch (IOException e2) {
                            Log.e("AtomicFile", "Failed to close file output stream", e2);
                        }
                        ta7.n0(file2, file);
                        return;
                    } catch (Exception e3) {
                        exc = e3;
                        fileOutputStream = C0;
                        Log.e("ShortcutInfoCompatSaver", "Failed to write to file " + file, exc);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.getFD().sync();
                            } catch (IOException unused2) {
                                Log.e("AtomicFile", "Failed to sync file output stream");
                            }
                            try {
                                fileOutputStream.close();
                            } catch (IOException e4) {
                                Log.e("AtomicFile", "Failed to close file output stream", e4);
                            }
                            if (!file2.delete()) {
                                Log.e("AtomicFile", "Failed to delete new file " + file2);
                            }
                        }
                        jv9.c("Failed to write to file ", file, exc);
                        return;
                    }
                } catch (Exception e5) {
                    exc = e5;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                pu puVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    puVar.putAll(z6h.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
                    shortcutInfoCompatSaverImpl2.e(new ArrayList(puVar.values()));
                    return;
                } catch (Exception e6) {
                    Log.w("ShortcutInfoCompatSaver", "ShortcutInfoCompatSaver started with an exceptions ", e6);
                    return;
                }
            case 14:
                Bitmap bitmap = (Bitmap) this.b;
                String str = (String) this.c;
                if (TextUtils.isEmpty(str)) {
                    po6.j("path is empty");
                    return;
                }
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(new File(str));
                    try {
                        if (bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream2)) {
                            fileOutputStream2.close();
                            return;
                        }
                        Log.wtf("ShortcutInfoCompatSaver", "Unable to compress bitmap");
                        throw new RuntimeException("Unable to compress bitmap for saving " + str);
                    } finally {
                    }
                } catch (IOException | OutOfMemoryError | RuntimeException e7) {
                    Log.wtf("ShortcutInfoCompatSaver", "Unable to write bitmap to file", e7);
                    zwd.h(w50.i("Unable to write bitmap to file ", str), e7);
                    return;
                }
            case 15:
                nx2 nx2Var = (nx2) this.b;
                wdf wdfVar = (wdf) this.c;
                bc5 bc5Var = wdfVar.f;
                sb5 sb5Var = wdfVar.a;
                udf udfVar = (udf) bc5Var.s.get(wdfVar.b);
                if (udfVar != null) {
                    if (!nx2Var.d()) {
                        udfVar.l(nx2Var, null);
                        return;
                    }
                    wdfVar.e = true;
                    if (sb5Var.w()) {
                        if (!wdfVar.e || (yu5Var = wdfVar.c) == null) {
                            return;
                        }
                        sb5Var.j(yu5Var, wdfVar.d);
                        return;
                    }
                    try {
                        sb5Var.j(null, sb5Var.w() ? sb5Var.E : Collections.EMPTY_SET);
                        return;
                    } catch (SecurityException e8) {
                        Log.e("GoogleApiManager", "Failed to get service from broker. ", e8);
                        sb5Var.d("Failed to get service from broker.");
                        udfVar.l(new nx2(10, null, null), null);
                        return;
                    }
                }
                return;
            case 16:
                ief iefVar = (ief) this.c;
                cff cffVar = (cff) this.b;
                nx2 nx2Var2 = cffVar.b;
                if (nx2Var2.d()) {
                    nff nffVar = cffVar.c;
                    g4h.h(nffVar);
                    nx2 nx2Var3 = nffVar.c;
                    if (!nx2Var3.d()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(nx2Var3)), new Exception());
                        iefVar.k.b(nx2Var3);
                        iefVar.j.c();
                        return;
                    }
                    wdf wdfVar2 = iefVar.k;
                    IBinder iBinder = nffVar.b;
                    if (iBinder == null) {
                        cqhVar = null;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        cqhVar = queryLocalInterface instanceof yu5 ? (yu5) queryLocalInterface : new cqh(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                    }
                    Set set = iefVar.f;
                    wdfVar2.getClass();
                    if (cqhVar == null || set == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        wdfVar2.b(new nx2(4, null, null));
                    } else {
                        wdfVar2.c = cqhVar;
                        wdfVar2.d = set;
                        if (wdfVar2.e) {
                            wdfVar2.a.j(cqhVar, set);
                        }
                    }
                } else {
                    iefVar.k.b(nx2Var2);
                }
                iefVar.j.c();
                return;
            case 17:
                Future future = (Future) this.b;
                if (future.isDone() || future.isCancelled()) {
                    return;
                }
                Runnable runnable = (Runnable) this.c;
                future.cancel(true);
                vsf.h("BillingClient", "Async task is taking too long, cancel it!");
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 18:
                nk0 nk0Var = (nk0) this.b;
                tg0 tg0Var = (tg0) this.c;
                yk0 yk0Var = pvf.i;
                nk0Var.x(24, 7, yk0Var);
                qqf qqfVar = crf.b;
                ((uk0) tg0Var.b).b(yk0Var, ltf.e);
                return;
            case 19:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        gzf gzfVar = (gzf) referenceQueue.remove();
                        if (gzfVar.a.remove(gzfVar)) {
                            gzfVar.clear();
                            gzfVar.b.getClass();
                        }
                    } catch (InterruptedException unused3) {
                    }
                }
                return;
            case 20:
                yqf yqfVar = ((rqf) this.b).c;
                rhf rhfVar = (rhf) this.c;
                lr6 lr6Var = yqf.H;
                vt vtVar = rhfVar.d;
                cmf cmfVar = rhfVar.f;
                vt vtVar2 = yqfVar.u;
                nth nthVar = yqfVar.E;
                if (!pg1.d(vtVar, vtVar2)) {
                    yqfVar.u = vtVar;
                    nthVar.c();
                }
                double d = rhfVar.a;
                if (Double.isNaN(d) || Math.abs(d - yqfVar.w) <= 1.0E-7d) {
                    z2 = false;
                } else {
                    yqfVar.w = d;
                    z2 = true;
                }
                boolean z10 = rhfVar.b;
                if (z10 != yqfVar.x) {
                    yqfVar.x = z10;
                    z2 = true;
                }
                lr6 lr6Var2 = yqf.H;
                lr6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(yqfVar.n));
                if (nthVar != null && (z2 || yqfVar.n)) {
                    nthVar.f();
                }
                Double.isNaN(rhfVar.h);
                int i6 = rhfVar.c;
                if (i6 != yqfVar.y) {
                    yqfVar.y = i6;
                    z3 = true;
                } else {
                    z3 = false;
                }
                lr6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(yqfVar.n));
                if (nthVar != null && (z3 || yqfVar.n)) {
                    nthVar.a();
                }
                int i7 = rhfVar.e;
                if (i7 != yqfVar.z) {
                    yqfVar.z = i7;
                    z4 = true;
                } else {
                    z4 = false;
                }
                lr6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(yqfVar.n));
                if (nthVar != null && (z4 || yqfVar.n)) {
                    nthVar.e();
                }
                if (!pg1.d(yqfVar.A, cmfVar)) {
                    yqfVar.A = cmfVar;
                }
                yqfVar.n = false;
                return;
            case 21:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (cu7 e9) {
                    taskCompletionSource.setException(e9);
                    return;
                } catch (Exception e10) {
                    taskCompletionSource.setException(new cu7("Internal error has occurred when executing ML Kit tasks", e10));
                    return;
                }
            case 22:
                kv2 kv2Var = (kv2) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = ((AtomicInteger) kv2Var.b).decrementAndGet();
                g4h.k(decrementAndGet >= 0);
                if (decrementAndGet == 0) {
                    kv2Var.l();
                    ((AtomicBoolean) kv2Var.c).set(false);
                }
                xnh.a.clear();
                tph.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 23:
                dhg dhgVar = (dhg) this.b;
                o9g o9gVar = (o9g) this.c;
                dhgVar.getClass();
                try {
                    o9gVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(o9gVar.c);
                    int i8 = zsf.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    try {
                        o9gVar.b.transact(1, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th3) {
                        obtain.recycle();
                        throw th3;
                    }
                } catch (RemoteException e11) {
                    Log.e("WearableLS", "Failed to send a response back", e11);
                    return;
                }
            case 24:
                rsh rshVar = (rsh) this.b;
                rhf rhfVar2 = (rhf) this.c;
                lr6 lr6Var3 = rsh.X;
                vt vtVar3 = rhfVar2.d;
                cmf cmfVar2 = rhfVar2.f;
                vt vtVar4 = rshVar.F;
                nth nthVar2 = rshVar.H;
                if (!pg1.d(vtVar3, vtVar4)) {
                    rshVar.F = vtVar3;
                    nthVar2.c();
                }
                double d2 = rhfVar2.a;
                if (Double.isNaN(d2) || Math.abs(d2 - rshVar.P) <= 1.0E-7d) {
                    z5 = false;
                } else {
                    rshVar.P = d2;
                    z5 = true;
                }
                boolean z11 = rhfVar2.b;
                if (z11 != rshVar.M) {
                    rshVar.M = z11;
                    z5 = true;
                }
                Double.isNaN(rhfVar2.h);
                lr6 lr6Var4 = rsh.X;
                lr6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(rshVar.O));
                if (nthVar2 != null && (z5 || rshVar.O)) {
                    nthVar2.f();
                }
                int i9 = rhfVar2.c;
                if (i9 != rshVar.R) {
                    rshVar.R = i9;
                    z6 = true;
                } else {
                    z6 = false;
                }
                lr6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(rshVar.O));
                if (nthVar2 != null && (z6 || rshVar.O)) {
                    nthVar2.a();
                }
                int i10 = rhfVar2.e;
                if (i10 != rshVar.S) {
                    rshVar.S = i10;
                    z7 = true;
                } else {
                    z7 = false;
                }
                lr6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(rshVar.O));
                if (nthVar2 != null && (z7 || rshVar.O)) {
                    nthVar2.e();
                }
                if (!pg1.d(rshVar.Q, cmfVar2)) {
                    rshVar.Q = cmfVar2;
                }
                rshVar.O = false;
                return;
            default:
                rsh rshVar2 = (rsh) this.b;
                fhf fhfVar = (fhf) this.c;
                lr6 lr6Var5 = rsh.X;
                String str2 = fhfVar.a;
                if (pg1.d(str2, rshVar2.L)) {
                    z8 = false;
                } else {
                    rshVar2.L = str2;
                    z8 = true;
                }
                rsh.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z8), Boolean.valueOf(rshVar2.N));
                nth nthVar3 = rshVar2.H;
                if (nthVar3 != null && (z8 || rshVar2.N)) {
                    nthVar3.d();
                }
                rshVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                t63 t63Var = new t63(z15.class.getSimpleName());
                y15 y15Var = (y15) this.c;
                ti4 ti4Var = new ti4((byte) 15, false);
                ((ti4) t63Var.d).c = ti4Var;
                t63Var.d = ti4Var;
                ti4Var.b = y15Var;
                return t63Var.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ z15(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ z15(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ z15(Object obj, Parcelable parcelable, Object obj2, byte b) {
        this.a = b;
        this.b = parcelable;
        this.c = obj2;
    }
}
