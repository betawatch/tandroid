// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.media.MediaExtractor;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.xml.sax.Attributes;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xp4 implements qp4, v22, du5, aya, l35, t39, l69, lb6, dn9, gnc, SuccessContinuation, hfb {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public xp4(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 29;
        this.c = attributes;
        String k = ynb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new wnb(k));
            return;
        }
        String k2 = ynb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                wnb wnbVar = (wnb) hashMap.get(str.trim());
                if (wnbVar != null) {
                    ((ArrayList) this.b).add(wnbVar);
                }
            }
        }
    }

    public final lb0 A() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[TLObject.FLAG_14];
        try {
            FileInputStream fileInputStream = new FileInputStream(p());
            while (true) {
                try {
                    int read = fileInputStream.read(bArr, 0, TLObject.FLAG_14);
                    if (read < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } finally {
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String optString = jSONObject.optString("Fid", null);
        int optInt = jSONObject.optInt("Status", 0);
        String optString2 = jSONObject.optString("AuthToken", null);
        String optString3 = jSONObject.optString("RefreshToken", null);
        long optLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long optLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String optString4 = jSONObject.optString("FisError", null);
        int i = lb0.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = er8.G(5)[optInt];
        if (i2 == 0) {
            i8d.i("Null registrationStatus");
            return null;
        }
        byte b2 = (byte) (((byte) (b | 2)) | 1);
        if (b2 == 3 && i2 != 0) {
            return new lb0(optString, i2, optString2, optString3, optLong2, optLong, optString4);
        }
        StringBuilder sb = new StringBuilder();
        if (i2 == 0) {
            sb.append(" registrationStatus");
        }
        if ((b2 & 1) == 0) {
            sb.append(" expiresInSecs");
        }
        if ((b2 & 2) == 0) {
            sb.append(" tokenCreationEpochInSecs");
        }
        fpb.c(gu2.n("Missing required properties:", sb));
        return null;
    }

    @Override // l35
    public final void B(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        wr8 wr8Var = premiumPreviewFragment.n0;
        if (premiumPreviewFragment.i0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(svb.a7));
            canvas.drawRect(f, f2, f3, f4, paint);
        } else {
            wr8Var.d(0, (-premiumPreviewFragment.e0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.c0, 0, premiumPreviewFragment.e0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.e0.getMeasuredHeight());
            canvas.drawRect(f, f2, f3, f4, wr8Var.f);
        }
    }

    public final void C() {
        rj2 rj2Var = (rj2) this.b;
        rj2Var.getClass();
        try {
            qze qzeVar = (qze) rj2Var.a;
            qzeVar.V(qzeVar.R(), 1);
            ((w45) this.c).c.remove(rj2Var);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    @Override // v22
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var = (b32) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = b32Var.p1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            ct6 ct6Var = (ct6) selectedPhotos.values().iterator().next();
            String str = ct6Var.h;
            if (str == null) {
                str = ct6Var.I;
            }
            i36 i36Var = (i36) this.c;
            i36Var.U(i36Var.X(str, true));
            b32Var.dismiss();
        } catch (Throwable th) {
            if4.g(th, true);
        }
    }

    @Override // dn9
    public final boolean E(en9 en9Var) {
        return false;
    }

    public final void G(int i) {
        rj2 rj2Var = (rj2) this.b;
        rj2Var.getClass();
        try {
            qze qzeVar = (qze) rj2Var.a;
            Parcel R = qzeVar.R();
            R.writeInt(i);
            qzeVar.V(R, 11);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    @Override // l69
    public final void H(m69 m69Var) {
        ul.D2(m69Var);
        ((Runnable) this.c).run();
    }

    public final void I(double d) {
        rj2 rj2Var = (rj2) this.b;
        rj2Var.getClass();
        try {
            qze qzeVar = (qze) rj2Var.a;
            Parcel R = qzeVar.R();
            R.writeDouble(d);
            qzeVar.V(R, 5);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    @Override // v22
    public final boolean I0() {
        System.currentTimeMillis();
        return true;
    }

    @Override // dn9
    public final void J(CharSequence charSequence) {
        ((jm9) this.b).I0(charSequence);
    }

    public final void K(int i) {
        rj2 rj2Var = (rj2) this.b;
        rj2Var.getClass();
        try {
            qze qzeVar = (qze) rj2Var.a;
            Parcel R = qzeVar.R();
            R.writeInt(i);
            qzeVar.V(R, 9);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    public final List L(CharSequence charSequence) {
        charSequence.getClass();
        uwa uwaVar = new uwa((he9) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (uwaVar.hasNext()) {
            arrayList.add((String) uwaVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    @Override // dn9
    public final void M(Editable editable) {
        ((km9) this.c).i();
        ((jm9) this.b).r1();
    }

    @Override // dn9
    public final void P(en9 en9Var) {
        ((jm9) this.b).o();
    }

    @Override // dn9
    public final boolean R(boolean z) {
        return false;
    }

    @Override // du5
    public final cu5 X1(et4 et4Var) {
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) et4Var.b;
        int size = arrayList2 != null ? arrayList2.size() : 0;
        if (size > 0) {
            ArrayList arrayList3 = new ArrayList(arrayList.size() + size);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            arrayList = arrayList3;
        }
        return new wp6(et4Var, (ArrayList) this.b, arrayList);
    }

    @Override // lb6
    public final void a() {
        ((wh9) this.b).a();
    }

    public final void b() {
        this.b = null;
        this.c = null;
    }

    @Override // l69
    public final void c(String str) {
        ((mkc) this.b).a(str);
    }

    @Override // dn9
    public final void d(en9 en9Var) {
        ((jm9) this.b).d(en9Var);
    }

    @Override // hfb
    public final String e() {
        StringBuilder sb = new StringBuilder();
        sb.append((String) this.b);
        sb.append("|");
        File file = (File) this.c;
        sb.append(file.length());
        sb.append("|");
        sb.append(file.lastModified());
        return sb.toString();
    }

    public final void f(String str, PrintWriter printWriter) {
        jf6 jf6Var = (jf6) this.c;
        if (jf6Var.b.c <= 0) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Loaders:");
        String concat = str.concat("    ");
        int i = 0;
        while (true) {
            yva yvaVar = jf6Var.b;
            if (i >= yvaVar.c) {
                return;
            }
            if6 if6Var = (if6) yvaVar.b[i];
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(jf6Var.b.a[i]);
            printWriter.print(": ");
            printWriter.println(if6Var.toString());
            printWriter.print(concat);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(concat);
            printWriter.print("mLoader=");
            printWriter.println(if6Var.l);
            zgd zgdVar = if6Var.l;
            String concat2 = concat.concat("  ");
            zgdVar.getClass();
            printWriter.print(concat2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mListener=");
            printWriter.println(zgdVar.a);
            if (zgdVar.b || zgdVar.e) {
                printWriter.print(concat2);
                printWriter.print("mStarted=");
                printWriter.print(zgdVar.b);
                printWriter.print(" mContentChanged=");
                printWriter.print(zgdVar.e);
                printWriter.print(" mProcessingChange=");
                printWriter.println(false);
            }
            if (zgdVar.c || zgdVar.d) {
                printWriter.print(concat2);
                printWriter.print("mAbandoned=");
                printWriter.print(zgdVar.c);
                printWriter.print(" mReset=");
                printWriter.println(zgdVar.d);
            }
            if (zgdVar.g != null) {
                printWriter.print(concat2);
                printWriter.print("mTask=");
                printWriter.print(zgdVar.g);
                printWriter.print(" waiting=");
                zgdVar.g.getClass();
                printWriter.println(false);
            }
            if (zgdVar.h != null) {
                printWriter.print(concat2);
                printWriter.print("mCancellingTask=");
                printWriter.print(zgdVar.h);
                printWriter.print(" waiting=");
                zgdVar.h.getClass();
                printWriter.println(false);
            }
            if (if6Var.n != null) {
                printWriter.print(concat);
                printWriter.print("mCallbacks=");
                printWriter.println(if6Var.n);
                r41 r41Var = if6Var.n;
                String concat3 = concat.concat("  ");
                r41Var.getClass();
                printWriter.print(concat3);
                printWriter.print("mDeliveredData=");
                printWriter.println(r41Var.b);
            }
            printWriter.print(concat);
            printWriter.print("mData=");
            zgd zgdVar2 = if6Var.l;
            Object obj = if6Var.e;
            Object obj2 = obj != jo7.k ? obj : null;
            zgdVar2.getClass();
            StringBuilder sb = new StringBuilder(64);
            if (obj2 == null) {
                sb.append("null");
            } else {
                Class<?> cls = obj2.getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}");
            }
            printWriter.println(sb.toString());
            printWriter.print(concat);
            printWriter.print("mStarted=");
            printWriter.println(if6Var.c > 0);
            i++;
        }
    }

    public final void g(int[] iArr, int i) {
        jy4 jy4Var = (jy4) this.b;
        if (i == 0) {
            eg6.i("No error correction bytes");
            return;
        }
        int length = iArr.length - i;
        if (length <= 0) {
            eg6.i("No data bytes provided");
            return;
        }
        ArrayList arrayList = (ArrayList) this.c;
        if (i >= arrayList.size()) {
            ky4 ky4Var = (ky4) f10.g(1, arrayList);
            for (int size = arrayList.size(); size <= i; size++) {
                ky4Var = ky4Var.g(new ky4(jy4Var, new int[]{1, jy4Var.a[(size - 1) + (jy4Var.g ? 1 : 0)]}));
                arrayList.add(ky4Var);
            }
        }
        ky4 ky4Var2 = (ky4) arrayList.get(i);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        if (length == 0) {
            hb8.i();
            return;
        }
        if (length > 1 && iArr2[0] == 0) {
            int i2 = 1;
            while (i2 < length && iArr2[i2] == 0) {
                i2++;
            }
            if (i2 == length) {
                iArr2 = new int[]{0};
            } else {
                int i3 = length - i2;
                int[] iArr3 = new int[i3];
                System.arraycopy(iArr2, i2, iArr3, 0, i3);
                iArr2 = iArr3;
            }
        }
        if (i < 0) {
            hb8.i();
            return;
        }
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2 + i];
        for (int i4 = 0; i4 < length2; i4++) {
            iArr4[i4] = jy4Var.c(iArr2[i4], 1);
        }
        ky4 ky4Var3 = new ky4(jy4Var, iArr4);
        if (!jy4Var.equals(ky4Var2.a)) {
            eg6.i("GenericGFPolys do not have same GenericGF field");
            return;
        }
        if (ky4Var2.e()) {
            eg6.i("Divide by 0");
            return;
        }
        ky4 ky4Var4 = jy4Var.c;
        int b = jy4Var.b(ky4Var2.c(ky4Var2.d()));
        while (ky4Var3.d() >= ky4Var2.d() && !ky4Var3.e()) {
            int d = ky4Var3.d() - ky4Var2.d();
            int c = jy4Var.c(ky4Var3.c(ky4Var3.d()), b);
            ky4 h = ky4Var2.h(d, c);
            ky4Var4 = ky4Var4.a(jy4Var.a(d, c));
            ky4Var3 = ky4Var3.a(h);
        }
        int[] iArr5 = new ky4[]{ky4Var4, ky4Var3}[1].b;
        int length3 = i - iArr5.length;
        for (int i5 = 0; i5 < length3; i5++) {
            iArr[length + i5] = 0;
        }
        System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
    }

    @Override // u39
    public final Object get() {
        switch (this.a) {
            case 17:
                return new hv8((Context) ((u9) this.b).a, (skc) ((t39) this.c).get());
            default:
                return new eha((mzb) ((t39) this.b).get(), (skc) ((t39) this.c).get());
        }
    }

    @Override // hfb
    public final Closeable h(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    @Override // dn9
    public final boolean i() {
        return ((jm9) this.b).Z0();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    @Override // qp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(rp4 rp4Var, bz2 bz2Var) {
        wp4 wp4Var;
        int i;
        Throwable th;
        iz9 iz9Var;
        xp4 xp4Var;
        qp4 qp4Var;
        byte b = this.a;
        chc chcVar = chc.a;
        xz2 xz2Var = xz2.a;
        switch (b) {
            case 0:
                if (bz2Var instanceof wp4) {
                    wp4Var = (wp4) bz2Var;
                    int i2 = wp4Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        wp4Var.b = i2 - TLObject.FLAG_31;
                        Object obj = wp4Var.a;
                        i = wp4Var.b;
                        if (i != 0) {
                            i6f.b(obj);
                            iz9 iz9Var2 = new iz9(rp4Var, wp4Var.getContext());
                            try {
                                y93 y93Var = (y93) this.b;
                                try {
                                    wp4Var.d = this;
                                    wp4Var.e = rp4Var;
                                    wp4Var.f = iz9Var2;
                                    wp4Var.b = 1;
                                    if (y93Var.invoke(iz9Var2, wp4Var) != xz2Var) {
                                        xp4Var = this;
                                        iz9Var = iz9Var2;
                                    }
                                    return xz2Var;
                                } catch (Throwable th2) {
                                    th = th2;
                                    iz9Var = iz9Var2;
                                    iz9Var.releaseIntercepted();
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    i6f.b(obj);
                                    return chcVar;
                                }
                                fpb.c("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            iz9Var = wp4Var.f;
                            rp4Var = wp4Var.e;
                            xp4Var = wp4Var.d;
                            try {
                                i6f.b(obj);
                            } catch (Throwable th4) {
                                th = th4;
                                iz9Var.releaseIntercepted();
                                throw th;
                            }
                        }
                        iz9Var.releaseIntercepted();
                        qp4Var = (qp4) xp4Var.c;
                        wp4Var.d = null;
                        wp4Var.e = null;
                        wp4Var.f = null;
                        wp4Var.b = 2;
                        if (qp4Var.j(rp4Var, wp4Var) != xz2Var) {
                            return chcVar;
                        }
                        return xz2Var;
                    }
                }
                wp4Var = new wp4(this, bz2Var);
                Object obj2 = wp4Var.a;
                i = wp4Var.b;
                if (i != 0) {
                }
                iz9Var.releaseIntercepted();
                qp4Var = (qp4) xp4Var.c;
                wp4Var.d = null;
                wp4Var.e = null;
                wp4Var.f = null;
                wp4Var.b = 2;
                if (qp4Var.j(rp4Var, wp4Var) != xz2Var) {
                }
                return xz2Var;
            default:
                Object j = ((e27) this.b).j(new dq4(new lf9(), rp4Var, (aa3) this.c), bz2Var);
                return j == xz2Var ? j : chcVar;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CctBackendFactory k(String str) {
        Bundle bundle;
        PackageManager packageManager;
        Map map = (Map) this.c;
        if (map == null) {
            Context context = (Context) this.b;
            try {
                packageManager = context.getPackageManager();
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            if (packageManager == null) {
                Log.w("BackendRegistry", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                if (serviceInfo == null) {
                    Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                    if (bundle != null) {
                        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        map = Collections.EMPTY_MAP;
                    } else {
                        HashMap hashMap = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            Object obj = bundle.get(str2);
                            if ((obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String trim = str3.trim();
                                    if (!trim.isEmpty()) {
                                        hashMap.put(trim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        map = hashMap;
                    }
                    this.c = map;
                }
            }
            bundle = null;
            if (bundle != null) {
            }
            this.c = map;
        }
        String str4 = (String) map.get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e);
            return null;
        } catch (IllegalAccessException e2) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e2);
            return null;
        } catch (InstantiationException e3) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e3);
            return null;
        } catch (NoSuchMethodException e4) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e4);
            return null;
        } catch (InvocationTargetException e5) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e5);
            return null;
        }
    }

    public final String l(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((wnb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        return str2 == null ? ynb.k(str, (Attributes) this.c) : str2;
    }

    @Override // dn9
    public final void m(int i, int i2) {
        ((jm9) this.b).g1(i, i2);
    }

    @Override // v22
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override // aya
    public final StackTraceElement[] o(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        aya[] ayaVarArr = (aya[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            aya ayaVar = ayaVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = ayaVar.o(stackTraceElementArr);
        }
        return stackTraceElementArr2.length > 1024 ? ((ol7) this.c).o(stackTraceElementArr2) : stackTraceElementArr2;
    }

    @Override // gnc
    public final void onError(inc incVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.a0;
        if (i <= 0) {
            if4.g(exc, true);
        } else {
            secretMediaViewer.a0 = i - 1;
            ul.f3(new b4a((Object) this, this.b, (byte) 3), 100L);
        }
    }

    @Override // gnc
    public final void onRenderedFirstFrame() {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        if (secretMediaViewer.b0) {
            return;
        }
        secretMediaViewer.b0 = true;
        secretMediaViewer.e.invalidate();
    }

    @Override // gnc
    public final void onStateChanged(boolean z, int i) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        a5a a5aVar = secretMediaViewer.h1;
        if (secretMediaViewer.E == null || secretMediaViewer.g0 == null) {
            return;
        }
        ul.r(a5aVar);
        ul.e3(a5aVar);
        if (i == 4 || i == 1) {
            try {
                secretMediaViewer.b.getWindow().clearFlags(128);
            } catch (Exception e) {
                if4.g(e, true);
            }
        } else {
            try {
                secretMediaViewer.b.getWindow().addFlags(128);
            } catch (Exception e2) {
                if4.g(e2, true);
            }
        }
        if (i == 3 && secretMediaViewer.x.getVisibility() != 0) {
            secretMediaViewer.x.setVisibility(0);
        }
        if (secretMediaViewer.E.c0() && i != 4) {
            if (secretMediaViewer.F) {
                return;
            }
            secretMediaViewer.F = true;
        } else if (secretMediaViewer.F) {
            secretMediaViewer.F = false;
            if (i == 4) {
                secretMediaViewer.I = true;
                if (secretMediaViewer.J) {
                    secretMediaViewer.c(true, !secretMediaViewer.p1);
                } else {
                    secretMediaViewer.E.p0(0L, false);
                    secretMediaViewer.E.g0();
                }
            }
        }
    }

    @Override // gnc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // gnc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        ay ayVar = ((SecretMediaViewer) this.c).x;
        if (ayVar != null) {
            ayVar.a(i2 == 0 ? 1.0f : (i * f) / i2, 0);
        }
    }

    public final File p() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((ol4) this.c).d() + ".json";
                    ol4 ol4Var = (ol4) this.c;
                    ol4Var.a();
                    File file = new File(ol4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    ol4 ol4Var2 = (ol4) this.c;
                    ol4Var2.a();
                    File file2 = new File(ol4Var2.a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.b)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.b;
    }

    @Override // dn9
    public final void q(en9 en9Var, int i, int i2) {
        ttb D0;
        jm9 jm9Var = (jm9) this.b;
        if (((km9) this.c).d || i == i2 || (D0 = jm9Var.D0()) == null) {
            return;
        }
        if (D0.w() && D0.W == jm9Var.L0()) {
            return;
        }
        en9Var.post(new m01(this, en9Var, i2, D0, jm9Var, i));
    }

    @Override // lb6
    public final void q0() {
        ((wh9) this.b).h((xh9) this.c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0077, code lost:
    
        if (r3.equals("red") == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer r(String str) {
        String l = l(str);
        if (l == null) {
            return null;
        }
        char c = 1;
        try {
            return Integer.valueOf(Integer.parseInt(l.substring(1), 16));
        } catch (NumberFormatException unused) {
            double[] dArr = ynb.a;
            String lowerCase = l.toLowerCase();
            lowerCase.getClass();
            switch (lowerCase.hashCode()) {
                case -734239628:
                    if (lowerCase.equals("yellow")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 112785:
                    break;
                case 3027034:
                    if (lowerCase.equals("blue")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 3068707:
                    if (lowerCase.equals("cyan")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 3181155:
                    if (lowerCase.equals("gray")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 93818879:
                    if (lowerCase.equals("black")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 98619139:
                    if (lowerCase.equals("green")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 113101865:
                    if (lowerCase.equals("white")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 828922025:
                    if (lowerCase.equals("magenta")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    return -256;
                case 1:
                    return -65536;
                case 2:
                    return -16776961;
                case 3:
                    return -16711681;
                case 4:
                    return -7829368;
                case 5:
                    return -16777216;
                case 6:
                    return -16711936;
                case 7:
                    return -1;
                case '\b':
                    return -65281;
                default:
                    return null;
            }
        }
    }

    public final void t(lb0 lb0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", lb0Var.a);
            jSONObject.put("Status", er8.F(lb0Var.b));
            jSONObject.put("AuthToken", lb0Var.c);
            jSONObject.put("RefreshToken", lb0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", lb0Var.f);
            jSONObject.put("ExpiresInSecs", lb0Var.e);
            jSONObject.put("FisError", lb0Var.g);
            ol4 ol4Var = (ol4) this.c;
            ol4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", ol4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (createTempFile.renameTo(p())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.FileWriter, java.io.Writer] */
    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        ?? r3;
        Closeable closeable;
        md1 md1Var = (md1) this.c;
        JSONObject jSONObject = (JSONObject) ((j23) ((f27) this.b).d).a.submit(new al(this, (byte) 3)).get();
        Closeable closeable2 = null;
        if (jSONObject != null) {
            mia o0 = ((cp8) md1Var.d).o0(jSONObject);
            v35 v35Var = (v35) md1Var.e;
            long j = o0.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                r3 = new FileWriter((File) v35Var.b);
                try {
                    try {
                        r3.write(jSONObject.toString());
                        r3.flush();
                        closeable = r3;
                    } catch (Throwable th) {
                        th = th;
                        closeable2 = r3;
                        dp2.b(closeable2, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                    closeable = r3;
                    dp2.b(closeable, "Failed to close settings writer.");
                    md1.f("Loaded settings: ", jSONObject);
                    String str = ((gja) md1Var.c).f;
                    SharedPreferences.Editor edit = ((Context) md1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                    r3 = "existing_instance_identifier";
                    edit.putString("existing_instance_identifier", str);
                    edit.apply();
                    ((AtomicReference) md1Var.g).set(o0);
                    ((TaskCompletionSource) ((AtomicReference) md1Var.h).get()).trySetResult(o0);
                    return Tasks.forResult(null);
                }
            } catch (Exception e2) {
                e = e2;
                r3 = 0;
            } catch (Throwable th2) {
                th = th2;
                dp2.b(closeable2, "Failed to close settings writer.");
                throw th;
            }
            dp2.b(closeable, "Failed to close settings writer.");
            md1.f("Loaded settings: ", jSONObject);
            String str2 = ((gja) md1Var.c).f;
            SharedPreferences.Editor edit2 = ((Context) md1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            r3 = "existing_instance_identifier";
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            ((AtomicReference) md1Var.g).set(o0);
            ((TaskCompletionSource) ((AtomicReference) md1Var.h).get()).trySetResult(o0);
        }
        return Tasks.forResult(null);
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((u76) this.b).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // lb6
    public final boolean u() {
        return false;
    }

    @Override // lb6
    public final boolean v(float f) {
        return false;
    }

    @Override // dn9
    public final boolean w(en9 en9Var) {
        return false;
    }

    @Override // v22
    public final boolean x() {
        return false;
    }

    public final boolean y(i37 i37Var, String str) {
        int i = i37Var.b;
        Context context = (Context) this.b;
        return i < 0 ? context.getPackageManager().checkPermission(str, i37Var.a) == 0 : context.checkPermission(str, i, i37Var.c) == 0;
    }

    @Override // gnc
    public final void onRenderedFirstFrame(ik ikVar) {
    }

    @Override // dn9
    public final void F() {
    }

    @Override // v22
    public final void Q() {
    }

    @Override // v22
    public final void e0() {
    }

    @Override // lb6
    public final void z() {
    }

    @Override // v22
    public final void h0(Object obj) {
    }

    @Override // gnc
    public final void onSeekFinished(ik ikVar) {
    }

    @Override // gnc
    public final void onSeekStarted(ik ikVar) {
    }

    @Override // gnc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // lb6
    public final void s(boolean z) {
    }

    @Override // v22
    public final void y0(TLRPC.User user) {
    }

    public /* synthetic */ xp4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ xp4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public xp4() {
        this.a = (byte) 12;
        this.b = new AtomicInteger();
        this.c = new AtomicInteger();
    }

    public xp4(aya[] ayaVarArr) {
        this.a = (byte) 11;
        this.b = ayaVarArr;
        this.c = new ol7((byte) 22);
    }

    public xp4(jy4 jy4Var) {
        this.a = (byte) 19;
        this.b = jy4Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new ky4(jy4Var, new int[]{1}));
    }

    public xp4(u76 u76Var, ppc ppcVar) {
        this.a = (byte) 6;
        this.b = u76Var;
        this.c = (jf6) new sg9(ppcVar, jf6.d).i(jf6.class);
    }

    public xp4(byte[] bArr) {
        this.a = (byte) 8;
        this.b = bArr;
    }

    public xp4(ol4 ol4Var) {
        this.a = (byte) 15;
        this.c = ol4Var;
    }

    public xp4(Context context) {
        this.a = (byte) 10;
        this.c = null;
        this.b = context;
    }

    public xp4(he9 he9Var) {
        this.a = (byte) 26;
        gl1 gl1Var = gl1.f;
        this.c = he9Var;
        this.b = gl1Var;
    }

    public xp4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 16;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }

    public /* synthetic */ xp4(byte b) {
        this.a = b;
    }

    @Override // v22
    public final void o0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
