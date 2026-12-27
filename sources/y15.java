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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class y15 implements Runnable {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public y15(c76 c76Var, y66 y66Var, int i) {
        this.a = (byte) 8;
        this.c = c76Var;
        this.b = y66Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        re7 re7Var;
        Exception exc;
        FileOutputStream C0;
        boolean z;
        wu5 wu5Var;
        wu5 nohVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Throwable th = null;
        FileOutputStream fileOutputStream = null;
        th = null;
        switch (this.a) {
            case 0:
                x15 x15Var = (x15) this.c;
                vk6 vk6Var = (vk6) this.b;
                if (vk6Var instanceof t2) {
                    t2 t2Var = (t2) vk6Var;
                    if (t2Var instanceof o2) {
                        Object obj = t2Var.a;
                        if (obj instanceof j2) {
                            th = ((j2) obj).a;
                        }
                    }
                    if (th != null) {
                        x15Var.g(th);
                        return;
                    }
                }
                try {
                    x15Var.onSuccess(wtg.a(vk6Var));
                    return;
                } catch (ExecutionException e) {
                    x15Var.g(e.getCause());
                    return;
                } catch (Throwable th2) {
                    x15Var.g(th2);
                    return;
                }
            case 1:
                b9 b9Var = (b9) this.b;
                e9 e9Var = (e9) this.c;
                te7 te7Var = e9Var.c;
                if (te7Var != null && (re7Var = te7Var.e) != null) {
                    re7Var.u0(te7Var);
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
                kzf kzfVar = em0Var.c;
                if (kzfVar == null) {
                    kzfVar = new bm0();
                    em0Var.c = kzfVar;
                }
                kzfVar.c((yl0) this.b);
                return;
            case 4:
                qx1 qx1Var = ((aw1) this.c).b;
                if (this == qx1Var.g6) {
                    qx1Var.Fb((CharSequence) this.b, false);
                    qx1Var.g6 = null;
                    return;
                }
                return;
            case 5:
                bnd bndVar = (bnd) this.b;
                boolean z9 = bndVar.d.h;
                bndVar.setChecked(!z9);
                gk2 gk2Var = ((ck2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = gk2Var.H;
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
                an.a4(gk2Var.c);
                ak2 I0 = gk2Var.I0();
                gk2Var.N0();
                gk2Var.L0(I0);
                return;
            case 6:
                kh3 kh3Var = (kh3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ih3 ih3Var = (ih3) obj2;
                    kh3Var.B(ih3Var);
                    kh3Var.x.add(ih3Var);
                }
                arrayList.clear();
                kh3Var.v.remove(arrayList);
                return;
            case 7:
                ((p51) this.b).j();
                ((s24) this.c).I = null;
                return;
            case 8:
                y66 y66Var = (y66) this.b;
                qo9 qo9Var = y66Var.e;
                c76 c76Var = (c76) this.c;
                RecyclerView recyclerView = c76Var.L;
                if (recyclerView == null || !recyclerView.K || y66Var.w || qo9Var.b() == -1) {
                    return;
                }
                zn9 itemAnimator = c76Var.L.getItemAnimator();
                if (itemAnimator == null || !itemAnimator.k()) {
                    ArrayList arrayList2 = c76Var.J;
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        if (((y66) arrayList2.get(i2)).x) {
                        }
                    }
                    c76Var.y.r(qo9Var);
                    return;
                }
                c76Var.L.post(this);
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    if (arrayList3.get(i3) != null && ((ri2) arrayList3.get(i3)).a != null) {
                        ((ri2) arrayList3.get(i3)).a.n(0);
                    }
                }
                an.h3(new bt6((Object) this, (Object) arrayList3, (byte) 23));
                return;
            case 10:
                ((pw4) this.b).accept(this.c);
                return;
            case 11:
                sd4 sd4Var = (sd4) this.c;
                e36 e36Var = (e36) this.b;
                e36Var.removeCallbacks(this);
                if (y5a.n0 == this) {
                    y5a.n0 = null;
                }
                sd4Var.T0(e36Var);
                sd4Var.h1();
                return;
            case 12:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                shortcutInfoCompatSaverImpl.e(arrayList4);
                File file = shortcutInfoCompatSaverImpl.f;
                fa7 fa7Var = new fa7(file);
                File file2 = (File) fa7Var.c;
                try {
                    C0 = fa7Var.C0();
                } catch (Exception e2) {
                    exc = e2;
                }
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
                        m5h.e(newSerializer, (a2b) obj3);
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
                    } catch (IOException e3) {
                        Log.e("AtomicFile", "Failed to close file output stream", e3);
                    }
                    fa7.n0(file2, file);
                    return;
                } catch (Exception e4) {
                    exc = e4;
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
                        } catch (IOException e5) {
                            Log.e("AtomicFile", "Failed to close file output stream", e5);
                        }
                        if (!file2.delete()) {
                            Log.e("AtomicFile", "Failed to delete new file " + file2);
                        }
                    }
                    ku9.c("Failed to write to file ", file, exc);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                pu puVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    puVar.putAll(m5h.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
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
                    no6.j("path is empty");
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
                    mvd.h(w50.i("Unable to write bitmap to file ", str), e7);
                    return;
                }
            case 15:
                mx2 mx2Var = (mx2) this.b;
                hcf hcfVar = (hcf) this.c;
                ac5 ac5Var = hcfVar.f;
                rb5 rb5Var = hcfVar.a;
                fcf fcfVar = (fcf) ac5Var.s.get(hcfVar.b);
                if (fcfVar != null) {
                    if (!mx2Var.d()) {
                        fcfVar.l(mx2Var, null);
                        return;
                    }
                    hcfVar.e = true;
                    if (rb5Var.w()) {
                        if (!hcfVar.e || (wu5Var = hcfVar.c) == null) {
                            return;
                        }
                        rb5Var.j(wu5Var, hcfVar.d);
                        return;
                    }
                    try {
                        rb5Var.j(null, rb5Var.w() ? rb5Var.E : Collections.EMPTY_SET);
                        return;
                    } catch (SecurityException e8) {
                        Log.e("GoogleApiManager", "Failed to get service from broker. ", e8);
                        rb5Var.d("Failed to get service from broker.");
                        fcfVar.l(new mx2(10, null, null), null);
                        return;
                    }
                }
                return;
            case 16:
                tcf tcfVar = (tcf) this.c;
                ndf ndfVar = (ndf) this.b;
                mx2 mx2Var2 = ndfVar.b;
                if (mx2Var2.d()) {
                    ydf ydfVar = ndfVar.c;
                    t2h.h(ydfVar);
                    mx2 mx2Var3 = ydfVar.c;
                    if (!mx2Var3.d()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(mx2Var3)), new Exception());
                        tcfVar.k.b(mx2Var3);
                        tcfVar.j.c();
                        return;
                    }
                    hcf hcfVar2 = tcfVar.k;
                    IBinder iBinder = ydfVar.b;
                    if (iBinder == null) {
                        nohVar = null;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        nohVar = queryLocalInterface instanceof wu5 ? (wu5) queryLocalInterface : new noh(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                    }
                    Set set = tcfVar.f;
                    hcfVar2.getClass();
                    if (nohVar == null || set == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        hcfVar2.b(new mx2(4, null, null));
                    } else {
                        hcfVar2.c = nohVar;
                        hcfVar2.d = set;
                        if (hcfVar2.e) {
                            hcfVar2.a.j(nohVar, set);
                        }
                    }
                } else {
                    tcfVar.k.b(mx2Var2);
                }
                tcfVar.j.c();
                return;
            case 17:
                Future future = (Future) this.b;
                if (future.isDone() || future.isCancelled()) {
                    return;
                }
                Runnable runnable = (Runnable) this.c;
                future.cancel(true);
                grf.h("BillingClient", "Async task is taking too long, cancel it!");
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 18:
                nk0 nk0Var = (nk0) this.b;
                tg0 tg0Var = (tg0) this.c;
                yk0 yk0Var = auf.i;
                nk0Var.x(24, 7, yk0Var);
                bpf bpfVar = npf.b;
                ((uk0) tg0Var.b).b(yk0Var, wrf.e);
                return;
            case 19:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        rxf rxfVar = (rxf) referenceQueue.remove();
                        if (rxfVar.a.remove(rxfVar)) {
                            rxfVar.clear();
                            rxfVar.b.getClass();
                        }
                    } catch (InterruptedException unused3) {
                    }
                }
                return;
            case 20:
                jpf jpfVar = ((cpf) this.b).c;
                cgf cgfVar = (cgf) this.c;
                jr6 jr6Var = jpf.H;
                vt vtVar = cgfVar.d;
                nkf nkfVar = cgfVar.f;
                vt vtVar2 = jpfVar.u;
                yrh yrhVar = jpfVar.E;
                if (!og1.d(vtVar, vtVar2)) {
                    jpfVar.u = vtVar;
                    yrhVar.c();
                }
                double d = cgfVar.a;
                if (Double.isNaN(d) || Math.abs(d - jpfVar.w) <= 1.0E-7d) {
                    z2 = false;
                } else {
                    jpfVar.w = d;
                    z2 = true;
                }
                boolean z10 = cgfVar.b;
                if (z10 != jpfVar.x) {
                    jpfVar.x = z10;
                    z2 = true;
                }
                jr6 jr6Var2 = jpf.H;
                jr6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(jpfVar.n));
                if (yrhVar != null && (z2 || jpfVar.n)) {
                    yrhVar.f();
                }
                Double.isNaN(cgfVar.h);
                int i6 = cgfVar.c;
                if (i6 != jpfVar.y) {
                    jpfVar.y = i6;
                    z3 = true;
                } else {
                    z3 = false;
                }
                jr6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(jpfVar.n));
                if (yrhVar != null && (z3 || jpfVar.n)) {
                    yrhVar.a();
                }
                int i7 = cgfVar.e;
                if (i7 != jpfVar.z) {
                    jpfVar.z = i7;
                    z4 = true;
                } else {
                    z4 = false;
                }
                jr6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(jpfVar.n));
                if (yrhVar != null && (z4 || jpfVar.n)) {
                    yrhVar.e();
                }
                if (!og1.d(jpfVar.A, nkfVar)) {
                    jpfVar.A = nkfVar;
                }
                jpfVar.n = false;
                return;
            case 21:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (ot7 e9) {
                    taskCompletionSource.setException(e9);
                    return;
                } catch (Exception e10) {
                    taskCompletionSource.setException(new ot7("Internal error has occurred when executing ML Kit tasks", e10));
                    return;
                }
            case 22:
                jv2 jv2Var = (jv2) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = ((AtomicInteger) jv2Var.b).decrementAndGet();
                t2h.k(decrementAndGet >= 0);
                if (decrementAndGet == 0) {
                    jv2Var.l();
                    ((AtomicBoolean) jv2Var.c).set(false);
                }
                imh.a.clear();
                eoh.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 23:
                ofg ofgVar = (ofg) this.b;
                a8g a8gVar = (a8g) this.c;
                ofgVar.getClass();
                try {
                    a8gVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(a8gVar.c);
                    int i8 = krf.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    try {
                        a8gVar.b.transact(1, obtain, null, 1);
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
                crh crhVar = (crh) this.b;
                cgf cgfVar2 = (cgf) this.c;
                jr6 jr6Var3 = crh.X;
                vt vtVar3 = cgfVar2.d;
                nkf nkfVar2 = cgfVar2.f;
                vt vtVar4 = crhVar.F;
                yrh yrhVar2 = crhVar.H;
                if (!og1.d(vtVar3, vtVar4)) {
                    crhVar.F = vtVar3;
                    yrhVar2.c();
                }
                double d2 = cgfVar2.a;
                if (Double.isNaN(d2) || Math.abs(d2 - crhVar.P) <= 1.0E-7d) {
                    z5 = false;
                } else {
                    crhVar.P = d2;
                    z5 = true;
                }
                boolean z11 = cgfVar2.b;
                if (z11 != crhVar.M) {
                    crhVar.M = z11;
                    z5 = true;
                }
                Double.isNaN(cgfVar2.h);
                jr6 jr6Var4 = crh.X;
                jr6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(crhVar.O));
                if (yrhVar2 != null && (z5 || crhVar.O)) {
                    yrhVar2.f();
                }
                int i9 = cgfVar2.c;
                if (i9 != crhVar.R) {
                    crhVar.R = i9;
                    z6 = true;
                } else {
                    z6 = false;
                }
                jr6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(crhVar.O));
                if (yrhVar2 != null && (z6 || crhVar.O)) {
                    yrhVar2.a();
                }
                int i10 = cgfVar2.e;
                if (i10 != crhVar.S) {
                    crhVar.S = i10;
                    z7 = true;
                } else {
                    z7 = false;
                }
                jr6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(crhVar.O));
                if (yrhVar2 != null && (z7 || crhVar.O)) {
                    yrhVar2.e();
                }
                if (!og1.d(crhVar.Q, nkfVar2)) {
                    crhVar.Q = nkfVar2;
                }
                crhVar.O = false;
                return;
            default:
                crh crhVar2 = (crh) this.b;
                qff qffVar = (qff) this.c;
                jr6 jr6Var5 = crh.X;
                String str2 = qffVar.a;
                if (og1.d(str2, crhVar2.L)) {
                    z8 = false;
                } else {
                    crhVar2.L = str2;
                    z8 = true;
                }
                crh.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z8), Boolean.valueOf(crhVar2.N));
                yrh yrhVar3 = crhVar2.H;
                if (yrhVar3 != null && (z8 || crhVar2.N)) {
                    yrhVar3.d();
                }
                crhVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                s63 s63Var = new s63(y15.class.getSimpleName());
                x15 x15Var = (x15) this.c;
                si4 si4Var = new si4((byte) 15, false);
                ((si4) s63Var.d).c = si4Var;
                s63Var.d = si4Var;
                si4Var.b = x15Var;
                return s63Var.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ y15(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ y15(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ y15(Object obj, Parcelable parcelable, Object obj2, byte b) {
        this.a = b;
        this.b = parcelable;
        this.c = obj2;
    }
}
