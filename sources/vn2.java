// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Point;
import android.net.Uri;
import android.opengl.GLSurfaceView;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.StrictMode;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.media3.exoplayer.dash.DashMediaSource$Factory;
import androidx.media3.exoplayer.hls.HlsMediaSource$Factory;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.GenericDeclaration;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vn2 implements wa4, u39, go5, t39, ls2, w5a, zlb {
    public static final bz6 h = new bz6(4);
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public vn2(int[] iArr, int i, g48[] g48VarArr) {
        un2 un2Var;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = g48VarArr;
        int[] iArr2 = new int[32768];
        this.c = iArr2;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            int i3 = iArr[i2];
            int v = (v(Color.red(i3), 8, 5) << 10) | (v(Color.green(i3), 8, 5) << 5) | v(Color.blue(i3), 8, 5);
            iArr[i2] = v;
            iArr2[v] = iArr2[v] + 1;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < 32768; i5++) {
            if (iArr2[i5] > 0) {
                int rgb = Color.rgb(v((i5 >> 10) & 31, 5, 8), v((i5 >> 5) & 31, 5, 8), v(i5 & 31, 5, 8));
                float[] fArr = (float[]) this.f;
                qo2.c(Color.red(rgb), Color.green(rgb), Color.blue(rgb), fArr);
                if (H(fArr)) {
                    iArr2[i5] = 0;
                }
            }
            if (iArr2[i5] > 0) {
                i4++;
            }
        }
        int[] iArr3 = new int[i4];
        this.b = iArr3;
        int i6 = 0;
        for (int i7 = 0; i7 < 32768; i7++) {
            if (iArr2[i7] > 0) {
                iArr3[i6] = i7;
                i6++;
            }
        }
        if (i4 <= i) {
            this.d = new ArrayList();
            for (int i8 = 0; i8 < i4; i8++) {
                int i9 = iArr3[i8];
                ((ArrayList) this.d).add(new i48(Color.rgb(v((i9 >> 10) & 31, 5, 8), v((i9 >> 5) & 31, 5, 8), v(i9 & 31, 5, 8)), iArr2[i9]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new un2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (un2Var = (un2) priorityQueue.poll()) != null) {
            int i10 = un2Var.b;
            int i11 = un2Var.a;
            if ((i10 + 1) - i11 <= 1) {
                break;
            }
            vn2 vn2Var = un2Var.j;
            if ((i10 + 1) - i11 <= 1) {
                fpb.c("Can not split a box with only 1 color");
                throw null;
            }
            int i12 = un2Var.e - un2Var.d;
            int i13 = un2Var.g - un2Var.f;
            int i14 = un2Var.i - un2Var.h;
            int i15 = (i12 < i13 || i12 < i14) ? (i13 < i12 || i13 < i14) ? -1 : -2 : -3;
            int[] iArr4 = (int[]) vn2Var.b;
            int[] iArr5 = (int[]) vn2Var.c;
            u(i15, i11, i10, iArr4);
            Arrays.sort(iArr4, i11, un2Var.b + 1);
            u(i15, i11, un2Var.b, iArr4);
            int i16 = un2Var.c / 2;
            int i17 = 0;
            int i18 = i11;
            while (true) {
                int i19 = un2Var.b;
                if (i18 > i19) {
                    break;
                }
                i17 += iArr5[iArr4[i18]];
                if (i17 >= i16) {
                    i11 = Math.min(i19 - 1, i18);
                    break;
                }
                i18++;
            }
            un2 un2Var2 = new un2(vn2Var, i11 + 1, un2Var.b);
            un2Var.b = i11;
            un2Var.a();
            priorityQueue.offer(un2Var2);
            priorityQueue.offer(un2Var);
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            un2 un2Var3 = (un2) it.next();
            vn2 vn2Var2 = un2Var3.j;
            int[] iArr6 = (int[]) vn2Var2.b;
            int[] iArr7 = (int[]) vn2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = un2Var3.a; i24 <= un2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            i48 i48Var = new i48(Color.rgb(v(Math.round(i20 / f), 5, 8), v(Math.round(i22 / f), 5, 8), v(Math.round(i23 / f), 5, 8)), i21);
            if (!H(i48Var.b())) {
                arrayList.add(i48Var);
            }
        }
        this.d = arrayList;
    }

    public static void L(vn2 vn2Var, avf avfVar) {
        puf M;
        byte b = avfVar.e;
        if (b == 2 && ((puf) vn2Var.e) != null) {
            vn2Var.N();
        }
        if (b == 2) {
            M = new puf((jje) vn2Var.b, (String) vn2Var.d);
            vn2Var.e = M;
        } else {
            M = vn2Var.M();
            vn2Var.e = M;
        }
        r4f.h(M);
        avfVar.d = M.h;
        M.b.add(avfVar);
    }

    public static Exception r(Task task) {
        return task.getException() != null ? task.getException() : new ExecutionException(new RuntimeException("Unexpected Error"));
    }

    public static void u(int i, int i2, int i3, int[] iArr) {
        if (i == -2) {
            while (i2 <= i3) {
                int i4 = iArr[i2];
                iArr[i2] = (((i4 >> 5) & 31) << 10) | (((i4 >> 10) & 31) << 5) | (i4 & 31);
                i2++;
            }
            return;
        }
        if (i == -1) {
            while (i2 <= i3) {
                int i5 = iArr[i2];
                iArr[i2] = ((i5 & 31) << 10) | (((i5 >> 5) & 31) << 5) | ((i5 >> 10) & 31);
                i2++;
            }
        }
    }

    public static int v(int i, int i2, int i3) {
        return (i3 > i2 ? i << (i3 - i2) : i >> (i2 - i3)) & ((1 << i3) - 1);
    }

    public final void A() {
        j5c j5cVar = (j5c) ((ku) this.b).b;
        ou9 ou9Var = (ou9) j5cVar.b;
        if (ou9Var == null) {
            while (!((LinkedList) j5cVar.c).isEmpty() && ((gfd) ((LinkedList) j5cVar.c).getLast()).a() >= 5) {
                ((LinkedList) j5cVar.c).removeLast();
            }
        } else {
            try {
                m9f m9fVar = (m9f) ou9Var.c;
                m9fVar.V(m9fVar.R(), 4);
            } catch (RemoteException e) {
                i8d.j(e);
            }
        }
    }

    public final void B() {
        j5c j5cVar = (j5c) ((ku) this.b).b;
        j5cVar.getClass();
        j5cVar.f(new gfd(j5cVar, (byte) 1));
    }

    public final void C() {
        WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.d;
        if (wallpapersListActivity == null) {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) this.c).startActivityForResult(intent, 11);
            return;
        }
        Activity parentActivity = wallpapersListActivity.getParentActivity();
        if (parentActivity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0) {
                    parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES"}, 4);
                    return;
                }
            } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        le8 le8Var = new le8(2, false, false, null);
        le8Var.F = false;
        le8Var.Y = new sg9((Object) this, (byte) 18);
        wallpapersListActivity.presentFragment(le8Var);
    }

    public final void D(String str, String... strArr) {
        Bundle bundle = (Bundle) this.b;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (strArr2.length <= 0) {
            jjf.a("String array is empty and is ignored by put method.");
            return;
        }
        int i = 0;
        for (int i2 = 0; i2 < Math.min(strArr2.length, 100); i2++) {
            String str2 = strArr2[i2];
            strArr2[i] = str2;
            if (strArr2[i2] == null) {
                StringBuilder sb = new StringBuilder(59);
                sb.append("String at ");
                sb.append(i2);
                sb.append(" is null and is ignored by put method.");
                jjf.a(sb.toString());
            } else {
                int i3 = 20000;
                if (str2.length() > 20000) {
                    StringBuilder sb2 = new StringBuilder(53);
                    sb2.append("String at ");
                    sb2.append(i2);
                    sb2.append(" is too long, truncating string.");
                    jjf.a(sb2.toString());
                    String str3 = strArr2[i];
                    if (str3.length() > 20000) {
                        if (Character.isHighSurrogate(str3.charAt(19999)) && Character.isLowSurrogate(str3.charAt(20000))) {
                            i3 = 19999;
                        }
                        str3 = str3.substring(0, i3);
                    }
                    strArr2[i] = str3;
                }
                i++;
            }
        }
        if (i > 0) {
            Object[] objArr = (String[]) Arrays.copyOfRange(strArr2, 0, i);
            if (objArr.length >= 100) {
                jjf.a("Input Array of elements is too big, cutting off.");
                objArr = Arrays.copyOf(objArr, 100);
            }
            bundle.putStringArray(str, (String[]) objArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Task E() {
        Task forException;
        int i;
        boolean s = s();
        final byte b = 0;
        Object[] objArr = 0;
        final byte b2 = 1;
        if (s && ((qk7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new zw7("Firebase-Messaging-Network-Io"));
            return ((wl4) ((xl4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: e45
                public final /* synthetic */ vn2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b2;
                    ExecutorService executorService = newSingleThreadExecutor;
                    vn2 vn2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(vn2.r(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            ol4 ol4Var = (ol4) vn2Var.c;
                            ol4Var.a();
                            dm4 dm4Var = ol4Var.c;
                            String str3 = dm4Var.a;
                            ol4Var.a();
                            wf9 wf9Var = new wf9(qk7.b(ol4Var), dm4Var.b, str3, str, str2);
                            wd4 wd4Var = (wd4) vn2Var.b;
                            nrb b4 = orb.b();
                            b4.c = new eb4[]{jxd.a};
                            b4.a = new cxa(wd4Var, wf9Var, (byte) 19);
                            b4.d = (char) 39001;
                            return wd4Var.e(0, b4.a()).continueWith(executorService, new ed4(str, (byte) 1));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(vn2.r(task)) : ((wl4) ((xl4) vn2Var.d)).e().continueWithTask(executorService, new ed4(vn2Var, ((cb0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: e45
                public final /* synthetic */ vn2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b;
                    ExecutorService executorService = newSingleThreadExecutor;
                    vn2 vn2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(vn2.r(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            ol4 ol4Var = (ol4) vn2Var.c;
                            ol4Var.a();
                            dm4 dm4Var = ol4Var.c;
                            String str3 = dm4Var.a;
                            ol4Var.a();
                            wf9 wf9Var = new wf9(qk7.b(ol4Var), dm4Var.b, str3, str, str2);
                            wd4 wd4Var = (wd4) vn2Var.b;
                            nrb b4 = orb.b();
                            b4.c = new eb4[]{jxd.a};
                            b4.a = new cxa(wd4Var, wf9Var, (byte) 19);
                            b4.d = (char) 39001;
                            return wd4Var.e(0, b4.a()).continueWith(executorService, new ed4(str, (byte) 1));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(vn2.r(task)) : ((wl4) ((xl4) vn2Var.d)).e().continueWithTask(executorService, new ed4(vn2Var, ((cb0) task.getResult()).a));
                    }
                }
            });
        }
        wp wpVar = (wp) this.e;
        String b3 = qk7.b((ol4) wpVar.a);
        Bundle bundle = new Bundle();
        try {
            wpVar.k(b3, bundle, s);
            ww9 ww9Var = (ww9) wpVar.c;
            uq3 uq3Var = uq3.d;
            buf bufVar = ww9Var.c;
            if (bufVar.b() >= 12000000) {
                ktf t = ktf.t(ww9Var.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new gof(i, 1, bundle, (byte) 1)).continueWith(uq3Var, kjd.b);
            } else if (bufVar.a() != 0) {
                forException = ww9Var.d(bundle).continueWithTask(uq3Var, new bec(ww9Var, bundle, objArr == true ? 1 : 0, (byte) 24));
            } else {
                forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new sc(b2), new ql4(wpVar));
    }

    public final void F() {
        id3 id3Var = (id3) this.b;
        synchronized (id3Var) {
            id3Var.d = true;
        }
    }

    public final Set G(Class cls) {
        return c(l79.a(cls));
    }

    public final boolean H(float[] fArr) {
        g48[] g48VarArr = (g48[]) this.e;
        if (g48VarArr != null && g48VarArr.length > 0) {
            for (g48 g48Var : g48VarArr) {
                g48Var.getClass();
                float f = fArr[2];
                if (f < 0.95f && f > 0.05f) {
                    float f2 = fArr[0];
                    if (f2 < 10.0f || f2 > 37.0f || fArr[1] > 0.82f) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void I(Uri uri) {
        bce bceVar;
        int i;
        Context context = (Context) this.b;
        if (uri == null) {
            K();
            return;
        }
        if (uri.equals((Uri) this.d)) {
            return;
        }
        K();
        this.d = uri;
        qq5 qq5Var = (qq5) this.c;
        int i2 = qq5Var.b;
        if (i2 == 0 || (i = qq5Var.c) == 0) {
            bceVar = new bce(context, 0, 0, this);
            this.e = bceVar;
        } else {
            bceVar = new bce(context, i2, i, this);
            this.e = bceVar;
        }
        Uri uri2 = (Uri) this.d;
        r4f.h(uri2);
        bceVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
    }

    public final void K() {
        bce bceVar = (bce) this.e;
        if (bceVar != null) {
            bceVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final puf M() {
        if (((puf) this.e) == null) {
            puf pufVar = new puf((jje) this.b, (String) this.d);
            this.e = pufVar;
            pufVar.b(1);
        }
        return (puf) this.e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void N() {
        int i;
        ahf ahfVar;
        int i2;
        long j;
        puf pufVar = (puf) this.e;
        if (pufVar != null) {
            Map map = pufVar.e;
            List<pmf> list = pufVar.d;
            List<tid> list2 = pufVar.c;
            List<avf> list3 = pufVar.b;
            se1 se1Var = pufVar.j;
            if (se1Var != null) {
                se1Var.l = null;
                pufVar.j = null;
            }
            long j2 = pufVar.i;
            ahf m = chf.m();
            m.c();
            chf.t((chf) m.b, j2);
            String str = pufVar.l;
            if (str != null) {
                m.c();
                chf.y((chf) m.b, str);
            }
            String str2 = pufVar.m;
            if (str2 != null) {
                m.c();
                chf.u((chf) m.b, str2);
            }
            jgf l = mgf.l();
            String str3 = puf.o;
            l.c();
            mgf.n((mgf) l.b, str3);
            String str4 = pufVar.g;
            l.c();
            mgf.m((mgf) l.b, str4);
            mgf mgfVar = (mgf) l.a();
            m.c();
            chf.r((chf) m.b, mgfVar);
            uy2 uy2Var = pufVar.a;
            mhf l2 = ohf.l();
            Object zza = uy2Var.zza();
            if (zza != null) {
                ijf l3 = kjf.l();
                l3.c();
                kjf.m((kjf) l3.b, (String) zza);
                kjf kjfVar = (kjf) l3.a();
                l2.c();
                ohf.m((ohf) l2.b, kjfVar);
            }
            String str5 = pufVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    zi6 zi6Var = puf.n;
                    Log.w(zi6Var.a, zi6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                ohf.n((ohf) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (avf avfVar : list3) {
                    avfVar.getClass();
                    ihf l4 = khf.l();
                    byte b = avfVar.e;
                    l4.c();
                    khf.p((khf) l4.b, b);
                    int i3 = (int) (avfVar.b - avfVar.d);
                    l4.c();
                    khf.m((khf) l4.b, i3);
                    Integer num = avfVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        khf.n((khf) l4.b, intValue);
                    }
                    Boolean bool = avfVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        khf.o((khf) l4.b, booleanValue);
                    }
                    arrayList.add((khf) l4.a());
                }
                l2.c();
                ohf.o((ohf) l2.b, arrayList);
            }
            int i4 = 2;
            if (list2.isEmpty()) {
                i = 1;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (tid tidVar : list2) {
                    tidVar.getClass();
                    vhf l5 = xhf.l();
                    int i5 = (int) (tidVar.b - tidVar.c);
                    l5.c();
                    xhf.m((xhf) l5.b, i5);
                    byte b2 = tidVar.a;
                    int i6 = b2 != 1 ? b2 != 2 ? b2 != 3 ? 1 : 4 : 3 : 2;
                    l5.c();
                    xhf.n((xhf) l5.b, i6);
                    arrayList2.add((xhf) l5.a());
                }
                i = 1;
                l2.c();
                ohf.q((ohf) l2.b, arrayList2);
            }
            if (list.isEmpty()) {
                ahfVar = m;
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (pmf pmfVar : list) {
                    String str6 = pmfVar.a;
                    fhf l6 = ghf.l();
                    switch (str6.hashCode()) {
                        case -1189611734:
                            if (str6.equals("queueInsert")) {
                                i2 = 13;
                                break;
                            }
                            i2 = i;
                            break;
                        case -1109843021:
                            if (str6.equals("launch")) {
                                i2 = 22;
                                break;
                            }
                            i2 = i;
                            break;
                        case -940430091:
                            if (str6.equals("queueRemove")) {
                                i2 = 15;
                                break;
                            }
                            i2 = i;
                            break;
                        case -936597225:
                            if (str6.equals("queueFetchItems")) {
                                i2 = 19;
                                break;
                            }
                            i2 = i;
                            break;
                        case -930425472:
                            if (str6.equals("setPlaybackDevices")) {
                                i2 = 23;
                                break;
                            }
                            i2 = i;
                            break;
                        case -921113364:
                            if (str6.equals("volume-mute")) {
                                i2 = 9;
                                break;
                            }
                            i2 = i;
                            break;
                        case -900560382:
                            if (str6.equals("skipAd")) {
                                i2 = 21;
                                break;
                            }
                            i2 = i;
                            break;
                        case -892481550:
                            if (str6.equals("status")) {
                                i2 = 10;
                                break;
                            }
                            i2 = i;
                            break;
                        case -844665542:
                            if (str6.equals("queueUpdate")) {
                                i2 = 14;
                                break;
                            }
                            i2 = i;
                            break;
                        case -810883302:
                            if (str6.equals("volume")) {
                                i2 = 7;
                                break;
                            }
                            i2 = i;
                            break;
                        case -402284771:
                            if (str6.equals("setPlaybackRate")) {
                                i2 = 20;
                                break;
                            }
                            i2 = i;
                            break;
                        case 3327206:
                            if (str6.equals("load")) {
                                i2 = i4;
                                break;
                            }
                            i2 = i;
                            break;
                        case 3363353:
                            if (str6.equals("mute")) {
                                i2 = 8;
                                break;
                            }
                            i2 = i;
                            break;
                        case 3443508:
                            if (str6.equals("play")) {
                                i2 = 3;
                                break;
                            }
                            i2 = i;
                            break;
                        case 3526264:
                            if (str6.equals("seek")) {
                                i2 = 6;
                                break;
                            }
                            i2 = i;
                            break;
                        case 3540994:
                            if (str6.equals("stop")) {
                                i2 = 5;
                                break;
                            }
                            i2 = i;
                            break;
                        case 106440182:
                            if (str6.equals("pause")) {
                                i2 = 4;
                                break;
                            }
                            i2 = i;
                            break;
                        case 525402049:
                            if (str6.equals("queueFetchItemRange")) {
                                i2 = 18;
                                break;
                            }
                            i2 = i;
                            break;
                        case 913357482:
                            if (str6.equals("queueReorder")) {
                                i2 = 16;
                                break;
                            }
                            i2 = i;
                            break;
                        case 1148867366:
                            if (str6.equals("trackStyle")) {
                                i2 = 12;
                                break;
                            }
                            i2 = i;
                            break;
                        case 1451542318:
                            if (str6.equals("activeTracks")) {
                                i2 = 11;
                                break;
                            }
                            i2 = i;
                            break;
                        case 1873161788:
                            if (str6.equals("queueFetchItemIds")) {
                                i2 = 17;
                                break;
                            }
                            i2 = i;
                            break;
                        default:
                            i2 = i;
                            break;
                    }
                    l6.c();
                    ghf.q((ghf) l6.b, i2);
                    int i7 = (int) pmfVar.b;
                    l6.c();
                    ghf.m((ghf) l6.b, i7);
                    int i8 = pmfVar.c;
                    l6.c();
                    ghf.n((ghf) l6.b, i8);
                    int i9 = (int) (pmfVar.d - pmfVar.f);
                    l6.c();
                    ghf.o((ghf) l6.b, i9);
                    int i10 = (int) (pmfVar.e - pmfVar.f);
                    l6.c();
                    ghf.p((ghf) l6.b, i10);
                    arrayList3.add((ghf) l6.a());
                    m = m;
                    i4 = 2;
                }
                ahfVar = m;
                l2.c();
                ohf.p((ohf) l2.b, arrayList3);
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (fjd fjdVar : map.values()) {
                    fjdVar.getClass();
                    qhf l7 = shf.l();
                    byte b3 = fjdVar.e;
                    l7.c();
                    shf.p((shf) l7.b, b3);
                    int i11 = fjdVar.d.get();
                    l7.c();
                    shf.m((shf) l7.b, i11);
                    int i12 = (int) (fjdVar.a - fjdVar.c);
                    l7.c();
                    shf.n((shf) l7.b, i12);
                    int i13 = (int) (fjdVar.b - fjdVar.c);
                    l7.c();
                    shf.o((shf) l7.b, i13);
                    arrayList4.add((shf) l7.a());
                }
                l2.c();
                ohf.r((ohf) l2.b, arrayList4);
            }
            ohf ohfVar = (ohf) l2.a();
            ahfVar.c();
            chf.q((chf) ahfVar.b, ohfVar);
            pufVar.f.a((chf) ahfVar.a(), yt7.I3);
            this.e = null;
        }
    }

    @Override // zlb
    public final int a(long j) {
        long[] jArr = (long[]) this.c;
        int b = dkc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override // ls2
    public final Object b(Class cls) {
        if (!((Set) this.b).contains(l79.a(cls))) {
            hb8.k(cls, ".", "Attempting to request an undeclared dependency ");
            return null;
        }
        Object b = ((ls2) this.f).b(cls);
        if (!cls.equals(e59.class)) {
            return b;
        }
        return new el9();
    }

    @Override // ls2
    public final Set c(l79 l79Var) {
        if (((Set) this.e).contains(l79Var)) {
            return ((ls2) this.f).c(l79Var);
        }
        hb8.k(l79Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override // zlb
    public final long d(int i) {
        return ((long[]) this.c)[i];
    }

    @Override // ls2
    public final v39 e(Class cls) {
        return i(l79.a(cls));
    }

    @Override // zlb
    public final List f(long j) {
        gec gecVar = (gec) this.b;
        Map map = (Map) this.d;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        gecVar.g(j, gecVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        gecVar.i(j, false, gecVar.h, treeMap);
        gecVar.h(j, map, hashMap, gecVar.h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Pair pair = (Pair) obj;
            String str = (String) hashMap2.get(pair.second);
            if (str != null) {
                byte[] decode = Base64.decode(str, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                jec jecVar = (jec) hashMap.get(pair.first);
                jecVar.getClass();
                arrayList2.add(new p63(null, null, null, decodeByteArray, jecVar.c, 0, jecVar.e, jecVar.b, 0, TLObject.FLAG_31, -3.4028235E38f, jecVar.f, jecVar.g, false, -16777216, jecVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            jec jecVar2 = (jec) hashMap.get(entry.getKey());
            jecVar2.getClass();
            o63 o63Var = (o63) entry.getValue();
            CharSequence charSequence = o63Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (sg3 sg3Var : (sg3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), sg3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(sg3Var), spannableStringBuilder.getSpanEnd(sg3Var), (CharSequence) "");
            }
            for (int i2 = 0; i2 < spannableStringBuilder.length(); i2++) {
                if (spannableStringBuilder.charAt(i2) == ' ') {
                    int i3 = i2 + 1;
                    int i4 = i3;
                    while (i4 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i4) == ' ') {
                        i4++;
                    }
                    int i5 = i4 - i3;
                    if (i5 > 0) {
                        spannableStringBuilder.delete(i2, i5 + i2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i6 = 0; i6 < spannableStringBuilder.length() - 1; i6++) {
                if (spannableStringBuilder.charAt(i6) == '\n') {
                    int i7 = i6 + 1;
                    if (spannableStringBuilder.charAt(i7) == ' ') {
                        spannableStringBuilder.delete(i7, i6 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i8 = 0; i8 < spannableStringBuilder.length() - 1; i8++) {
                if (spannableStringBuilder.charAt(i8) == ' ') {
                    int i9 = i8 + 1;
                    if (spannableStringBuilder.charAt(i9) == '\n') {
                        spannableStringBuilder.delete(i8, i9);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            float f = jecVar2.c;
            int i10 = jecVar2.d;
            o63Var.e = f;
            o63Var.f = i10;
            o63Var.g = jecVar2.e;
            o63Var.h = jecVar2.b;
            o63Var.l = jecVar2.f;
            float f2 = jecVar2.i;
            int i11 = jecVar2.h;
            o63Var.k = f2;
            o63Var.j = i11;
            o63Var.p = jecVar2.j;
            arrayList2.add(o63Var.a());
        }
        return arrayList2;
    }

    @Override // zlb
    public final int g() {
        return ((long[]) this.c).length;
    }

    @Override // u39
    public final Object get() {
        switch (this.a) {
            case 4:
                return new we3((Executor) ((u39) this.b).get(), (sk7) ((u39) this.c).get(), (uo3) ((ou9) this.d).get(), (fz9) ((u39) this.e).get(), (fz9) ((u39) this.f).get());
            case 9:
                return new ah9((mzb) ((t39) this.b).get(), (xl4) ((u9) this.c).a, (ks) ((t39) this.d).get(), (ch9) ((t39) this.e).get(), (cja) ((t39) this.f).get());
            default:
                return new dha((ol4) ((u9) this.b).a, (xl4) ((u9) this.c).a, (gia) ((t39) this.d).get(), (d74) ((t39) this.e).get(), (oz2) ((u9) this.f).a);
        }
    }

    @Override // w5a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // ls2
    public final n08 h(l79 l79Var) {
        if (((Set) this.d).contains(l79Var)) {
            return ((ls2) this.f).h(l79Var);
        }
        hb8.k(l79Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override // w5a
    public final int h0() {
        return 0;
    }

    @Override // ls2
    public final v39 i(l79 l79Var) {
        if (((Set) this.c).contains(l79Var)) {
            return ((ls2) this.f).i(l79Var);
        }
        hb8.k(l79Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override // ls2
    public final Object j(l79 l79Var) {
        if (((Set) this.b).contains(l79Var)) {
            return ((ls2) this.f).j(l79Var);
        }
        hb8.k(l79Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    public final byte[] k() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = x4d.b;
        BigInteger bigInteger3 = x4d.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) <= 0 || modPow.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            fpb.c("our pubkey invalid (extremely unlikely)");
            return null;
        }
        byte[] b = x4d.b(modPow);
        BigInteger bigInteger5 = new BigInteger(1, bArr);
        if (bigInteger5.compareTo(bigInteger4) <= 0 || bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            eg6.i("peer pubkey out of range");
            return null;
        }
        byte[] b2 = x4d.b(bigInteger5.modPow(bigInteger, bigInteger3));
        byte[] bArr3 = new byte[16];
        secureRandom.nextBytes(bArr3);
        byte[] d = x4d.d(b2, bArr2, bArr3);
        byte[] d2 = x4d.d(b2, bArr);
        this.f = d;
        String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            int i2 = i << 3;
            arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
        }
        this.d = arrayList;
        if4.b("wear-auth: built answer; session " + x4d.c(bArr2) + " emojis=" + ((ArrayList) this.d));
        byte[] bArr4 = new byte[yt7.K4];
        System.arraycopy(bArr2, 0, bArr4, 0, 16);
        System.arraycopy(bArr3, 0, bArr4, 16, 16);
        System.arraycopy(b, 0, bArr4, 32, 256);
        return bArr4;
    }

    public final jud l() {
        r4f.i((String) this.f, "setActionToken is required before calling build().");
        new String((String) this.e);
        D("actionToken", (String) this.f);
        String str = (String) this.c;
        if ((str == null ? null : new String(str)) == null) {
            this.c = "AssistAction";
            D("name", "AssistAction");
        }
        String str2 = (String) this.d;
        if ((str2 != null ? new String(str2) : null) == null) {
            String valueOf = String.valueOf((String) this.f);
            String concat = valueOf.length() != 0 ? "https://developers.google.com/actions?invocation=".concat(valueOf) : new String("https://developers.google.com/actions?invocation=");
            this.d = concat;
            D("url", concat);
        }
        r4f.i((String) this.c, "setObject is required before calling build().");
        r4f.i((String) this.d, "setObject is required before calling build().");
        return new jud("AssistAction", (String) this.c, (String) this.d, null, new qod(), (String) this.e, (Bundle) this.b);
    }

    public final void m(View view) {
        if (view instanceof GLSurfaceView) {
            this.f = (GLSurfaceView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m(viewGroup.getChildAt(i));
            }
        }
    }

    @Override // w5a
    public final void n(boolean z, float f) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((h0a) this.f).d;
        j0a j0aVar = (j0a) this.e;
        j0a j0aVar2 = (j0a) this.c;
        j0a j0aVar3 = (j0a) this.d;
        boolean isAttachedToWindow = ((x5a) this.b).isAttachedToWindow();
        long B = (long) (f > 0.7f ? (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f : f10.B(f, 0.7f, 1.0433331E8f, 524288.0f));
        if (f >= 1.0f) {
            j0aVar2.e(false, isAttachedToWindow);
            j0aVar3.e(false, isAttachedToWindow);
            j0aVar.e(true, isAttachedToWindow);
            ul.V3(j0aVar3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            j0aVar2.e(true, isAttachedToWindow);
            j0aVar3.e(false, isAttachedToWindow);
            j0aVar.e(false, isAttachedToWindow);
            ul.V3(j0aVar3, false, 0.8f, true, isAttachedToWindow);
        } else {
            j0aVar3.c(fg6.a0("UpToFileSize", null, 2131743420, ul.j0(B, true, false)), false, true);
            j0aVar2.e(false, isAttachedToWindow);
            j0aVar3.e(true, isAttachedToWindow);
            j0aVar.e(false, isAttachedToWindow);
            ul.V3(j0aVar3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.c0().c = B;
            saveToGallerySettingsActivity.d0();
        }
    }

    public final n08 o(Class cls) {
        return h(l79.a(cls));
    }

    public final void p(pv2 pv2Var) {
        ku kuVar = (ku) this.b;
        y45 y45Var = new y45(this, pv2Var);
        kuVar.getClass();
        r4f.e("getMapAsync() must be called on the main thread");
        j5c j5cVar = (j5c) kuVar.b;
        ou9 ou9Var = (ou9) j5cVar.b;
        if (ou9Var != null) {
            ou9Var.s(y45Var);
        } else {
            ((ArrayList) j5cVar.h).add(y45Var);
        }
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        ((TextView) this.c).setAlpha(ul.T1(0.5f, 1.0f, ((in0) this.e).e));
        ((hw1) this.f).b(this);
    }

    public final boolean s() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        ol4 ol4Var = (ol4) this.c;
        ol4Var.a();
        Context context = ol4Var.a;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (bundle = (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)).metaData) == null || !bundle.containsKey("firebase_messaging_installation_id_enabled")) {
                return false;
            }
            return applicationInfo.metaData.getBoolean("firebase_messaging_installation_id_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public final dnb t(int i) {
        dnb dnbVar;
        HashMap hashMap = (HashMap) this.c;
        dnb dnbVar2 = (dnb) hashMap.get(Integer.valueOf(i));
        if (dnbVar2 != null) {
            return dnbVar2;
        }
        final e27 e27Var = (e27) this.e;
        e27Var.getClass();
        final byte b = 0;
        if (i != 0) {
            final byte b2 = 1;
            if (i != 1) {
                final byte b3 = 2;
                if (i != 2) {
                    final byte b4 = 3;
                    if (i == 3) {
                        dnbVar = new me3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(i47.class), b);
                    } else {
                        if (i != 4) {
                            eg6.i(to9.k(i, "Unrecognized contentType: "));
                            return null;
                        }
                        dnbVar = new dnb() { // from class: le3
                            @Override // dnb
                            public final Object get() {
                                byte b5 = b4;
                                e27 e27Var2 = e27Var;
                                Object obj = this;
                                switch (b5) {
                                    case 0:
                                        return oe3.e((Class) obj, e27Var2);
                                    case 1:
                                        return oe3.e((Class) obj, e27Var2);
                                    case 2:
                                        return oe3.e((Class) obj, e27Var2);
                                    default:
                                        return new d39(e27Var2, (id3) ((vn2) obj).b);
                                }
                            }
                        };
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(i47.class);
                    dnbVar = new dnb() { // from class: le3
                        @Override // dnb
                        public final Object get() {
                            byte b5 = b3;
                            e27 e27Var2 = e27Var;
                            Object obj = asSubclass;
                            switch (b5) {
                                case 0:
                                    return oe3.e((Class) obj, e27Var2);
                                case 1:
                                    return oe3.e((Class) obj, e27Var2);
                                case 2:
                                    return oe3.e((Class) obj, e27Var2);
                                default:
                                    return new d39(e27Var2, (id3) ((vn2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(i47.class);
                dnbVar = new dnb() { // from class: le3
                    @Override // dnb
                    public final Object get() {
                        byte b5 = b2;
                        e27 e27Var2 = e27Var;
                        Object obj = asSubclass2;
                        switch (b5) {
                            case 0:
                                return oe3.e((Class) obj, e27Var2);
                            case 1:
                                return oe3.e((Class) obj, e27Var2);
                            case 2:
                                return oe3.e((Class) obj, e27Var2);
                            default:
                                return new d39(e27Var2, (id3) ((vn2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(i47.class);
            dnbVar = new dnb() { // from class: le3
                @Override // dnb
                public final Object get() {
                    byte b5 = b;
                    e27 e27Var2 = e27Var;
                    Object obj = asSubclass3;
                    switch (b5) {
                        case 0:
                            return oe3.e((Class) obj, e27Var2);
                        case 1:
                            return oe3.e((Class) obj, e27Var2);
                        case 2:
                            return oe3.e((Class) obj, e27Var2);
                        default:
                            return new d39(e27Var2, (id3) ((vn2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), dnbVar);
        return dnbVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
    
        if (r10 == null) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.io.FileOutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(int i, int i2, Intent intent) {
        FileOutputStream fileOutputStream;
        d4d d4dVar = (d4d) this.e;
        if (i2 == -1) {
            ?? r10 = 10;
            FileOutputStream fileOutputStream2 = null;
            if (i != 10) {
                if (i != 11 || intent == null || intent.getData() == null) {
                    return;
                }
                try {
                    this.f = new File(df4.A(4), Utilities.b.nextInt() + ".jpg");
                    Point d1 = ul.d1();
                    Bitmap H = rr5.H(null, intent.getData(), (float) d1.x, (float) d1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) this.f));
                    d4dVar.b((File) this.f, H, false);
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            }
            ul.e((String) this.b);
            try {
                try {
                    this.f = new File(df4.A(4), Utilities.b.nextInt() + ".jpg");
                    Point d12 = ul.d1();
                    Bitmap H2 = rr5.H((String) this.b, null, (float) d12.x, (float) d12.y, true);
                    fileOutputStream = new FileOutputStream((File) this.f);
                    try {
                        H2.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        d4dVar.b((File) this.f, H2, false);
                        r10 = fileOutputStream;
                    } catch (Exception e2) {
                        e = e2;
                        if4.g(e, true);
                        r10 = fileOutputStream;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = r10;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception e3) {
                            if4.g(e3, true);
                        }
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                fileOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (fileOutputStream2 != null) {
                }
                throw th;
            }
            try {
                r10.close();
            } catch (Exception e5) {
                if4.g(e5, true);
            }
            this.b = null;
        }
    }

    public final void y() {
        ku kuVar = (ku) this.b;
        j5c j5cVar = (j5c) kuVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            j5cVar.getClass();
            j5cVar.f(new gfd(j5cVar, (byte) 0));
            if (((ou9) j5cVar.b) == null) {
                j5c.d(kuVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void z() {
        j5c j5cVar = (j5c) ((ku) this.b).b;
        ou9 ou9Var = (ou9) j5cVar.b;
        if (ou9Var == null) {
            while (!((LinkedList) j5cVar.c).isEmpty() && ((gfd) ((LinkedList) j5cVar.c).getLast()).a() >= 1) {
                ((LinkedList) j5cVar.c).removeLast();
            }
        } else {
            try {
                m9f m9fVar = (m9f) ou9Var.c;
                m9fVar.V(m9fVar.R(), 5);
            } catch (RemoteException e) {
                i8d.j(e);
            }
        }
    }

    @Override // w5a
    public final void x() {
    }

    @Override // wa4
    public final void J(float f, int i) {
    }

    public /* synthetic */ vn2(Object obj, Object obj2, Object obj3, Object obj4, u39 u39Var, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = u39Var;
    }

    public vn2(jje jjeVar, ujd ujdVar, String str) {
        this.a = (byte) 23;
        this.b = jjeVar;
        this.c = ujdVar;
        this.d = str;
        this.f = new hje((Object) this, (byte) 4);
    }

    public vn2(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = tr3.p;
                break;
            default:
                this.b = new Bundle();
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public vn2(Context context) {
        this(context, new qq5(-1, 0, 0));
        this.a = (byte) 19;
    }

    public vn2(Context context, ol4 ol4Var, xl4 xl4Var, wp wpVar, qk7 qk7Var) {
        this.a = (byte) 5;
        this.b = new wd4(context, wd4.t, po.g, f45.c);
        this.c = ol4Var;
        this.d = xl4Var;
        this.e = wpVar;
        this.f = qk7Var;
    }

    public vn2(Context context, qq5 qq5Var) {
        this.a = (byte) 19;
        this.b = context;
        this.c = qq5Var;
        K();
    }

    public vn2(as2 as2Var, ls2 ls2Var) {
        this.a = (byte) 10;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<vg3> set = as2Var.c;
        Set set2 = as2Var.g;
        for (vg3 vg3Var : set) {
            byte b = vg3Var.c;
            byte b2 = vg3Var.b;
            boolean z = b == 0;
            l79 l79Var = vg3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(l79Var);
                } else {
                    hashSet.add(l79Var);
                }
            } else if (b == 2) {
                hashSet3.add(l79Var);
            } else if (b2 == 2) {
                hashSet5.add(l79Var);
            } else {
                hashSet2.add(l79Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(l79.a(e59.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = ls2Var;
    }

    public vn2(gec gecVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 15;
        this.b = gecVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        gecVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public vn2(Activity activity, WallpapersListActivity wallpapersListActivity, d4d d4dVar) {
        this.a = (byte) 16;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = d4dVar;
    }

    public /* synthetic */ vn2(byte b, boolean z) {
        this.a = b;
    }

    public vn2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 17;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public vn2(hw1 hw1Var) {
        this.a = (byte) 2;
        this.f = hw1Var;
        n63 n63Var = n63.h;
        this.d = new in0(0, this, n63Var, 320L, true);
        this.e = new in0(1, this, n63Var, 320L, true);
    }

    public vn2(int i) {
        this.a = (byte) 18;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public vn2(h0a h0aVar, x5a x5aVar, j0a j0aVar, j0a j0aVar2, j0a j0aVar3) {
        this.a = (byte) 12;
        this.f = h0aVar;
        this.b = x5aVar;
        this.c = j0aVar;
        this.d = j0aVar2;
        this.e = j0aVar3;
    }

    public vn2(id3 id3Var, grf grfVar) {
        this.a = (byte) 3;
        this.b = id3Var;
        this.f = grfVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
