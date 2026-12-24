// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.media.MediaExtractor;
import android.media.session.MediaController;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.a;
import android.text.Editable;
import android.util.Log;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.Closeable;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class xq4 implements jq4, ll9, w79, f5c, ja9, ce6, vq9, atc, v79, SuccessContinuation, ujb {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public xq4(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 3;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public static xq4 d0(int i, boolean z, byte[] bArr, byte[] bArr2) {
        xq4 xq4Var = new xq4((byte) 10);
        if (bArr == null || bArr.length == 0) {
            xq4Var.c = null;
            xq4Var.b = null;
            return xq4Var;
        }
        int i2 = z ? 8 : 0;
        if (i != 1) {
            if (i != 2) {
                return xq4Var;
            }
            SerializedData serializedData = new SerializedData();
            serializedData.writeBytes(bArr2, 0, 16);
            serializedData.writeBytes(bArr, i2, 36);
            byte[] byteArray = serializedData.toByteArray();
            Pattern pattern = Utilities.a;
            byte[] o = Utilities.o(byteArray.length, byteArray);
            serializedData.cleanup();
            SerializedData serializedData2 = new SerializedData();
            serializedData2.writeBytes(bArr, i2 + 40, 36);
            serializedData2.writeBytes(bArr2, 0, 16);
            byte[] o2 = Utilities.o(r9.length, serializedData2.toByteArray());
            serializedData2.cleanup();
            SerializedData serializedData3 = new SerializedData();
            serializedData3.writeBytes(o, 0, 8);
            serializedData3.writeBytes(o2, 8, 16);
            serializedData3.writeBytes(o, 24, 8);
            xq4Var.b = serializedData3.toByteArray();
            serializedData3.cleanup();
            SerializedData serializedData4 = new SerializedData();
            serializedData4.writeBytes(o2, 0, 8);
            serializedData4.writeBytes(o, 8, 16);
            serializedData4.writeBytes(o2, 24, 8);
            xq4Var.c = serializedData4.toByteArray();
            serializedData4.cleanup();
            return xq4Var;
        }
        SerializedData serializedData5 = new SerializedData();
        serializedData5.writeBytes(bArr2);
        serializedData5.writeBytes(bArr, i2, 32);
        byte[] n = Utilities.n(serializedData5.toByteArray());
        serializedData5.cleanup();
        SerializedData serializedData6 = new SerializedData();
        serializedData6.writeBytes(bArr, i2 + 32, 16);
        serializedData6.writeBytes(bArr2);
        serializedData6.writeBytes(bArr, i2 + 48, 16);
        byte[] n2 = Utilities.n(serializedData6.toByteArray());
        serializedData6.cleanup();
        SerializedData serializedData7 = new SerializedData();
        serializedData7.writeBytes(bArr, i2 + 64, 32);
        serializedData7.writeBytes(bArr2);
        byte[] n3 = Utilities.n(serializedData7.toByteArray());
        serializedData7.cleanup();
        SerializedData serializedData8 = new SerializedData();
        serializedData8.writeBytes(bArr2);
        serializedData8.writeBytes(bArr, i2 + 96, 32);
        byte[] n4 = Utilities.n(serializedData8.toByteArray());
        serializedData8.cleanup();
        SerializedData serializedData9 = new SerializedData();
        serializedData9.writeBytes(n, 0, 8);
        serializedData9.writeBytes(n2, 8, 12);
        serializedData9.writeBytes(n3, 4, 12);
        xq4Var.b = serializedData9.toByteArray();
        serializedData9.cleanup();
        SerializedData serializedData10 = new SerializedData();
        serializedData10.writeBytes(n, 8, 12);
        serializedData10.writeBytes(n2, 0, 8);
        serializedData10.writeBytes(n3, 16, 4);
        serializedData10.writeBytes(n4, 0, 8);
        xq4Var.c = serializedData10.toByteArray();
        serializedData10.cleanup();
        return xq4Var;
    }

    public final void A(et4 et4Var, boolean z) {
        et4 et4Var2 = ((hu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.A(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                gic.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // ll9
    public final void B() {
        sm8 sm8Var = (sm8) this.c;
        if (sm8Var.L0) {
            sm8Var.L0 = false;
        } else {
            sm8Var.U0.b(1);
            sm8Var.s((b21) b21.a.get(0));
        }
    }

    @Override // ce6
    public final void D() {
        ((tl9) this.b).d((ul9) this.c);
    }

    @Override // vq9
    public final boolean E0(wq9 wq9Var) {
        return false;
    }

    public final void F(et4 et4Var, boolean z) {
        et4 et4Var2 = ((hu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.F(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                gic.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void G(et4 et4Var, boolean z) {
        et4 et4Var2 = ((hu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.G(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                gic.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // vq9
    public final void H1(Editable editable) {
        ((bq9) this.c).i();
        ((aq9) this.b).L1();
    }

    @Override // vq9
    public final void J(wq9 wq9Var, int i, int i2) {
        qyb O0;
        aq9 aq9Var = (aq9) this.b;
        if (((bq9) this.c).d || i == i2 || (O0 = aq9Var.O0()) == null) {
            return;
        }
        if (O0.w() && O0.W == aq9Var.f1()) {
            return;
        }
        wq9Var.post(new o01(this, wq9Var, i2, O0, aq9Var, i, (byte) 3));
    }

    public final void K(et4 et4Var, boolean z) {
        et4 et4Var2 = ((hu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.K(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                gic.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void L(et4 et4Var, boolean z) {
        hu4 hu4Var = (hu4) this.b;
        Context context = hu4Var.w.b;
        et4 et4Var2 = hu4Var.y;
        if (et4Var2 != null) {
            et4Var2.p().o.L(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                gic.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void M(et4 et4Var, boolean z) {
        et4 et4Var2 = ((hu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.M(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                gic.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // ll9
    public final boolean N() {
        sm8 sm8Var = (sm8) this.c;
        boolean z = sm8Var.t0 == null;
        if (!z) {
            sm8Var.o0(null, true);
        }
        return z;
    }

    public final void Q(et4 et4Var, boolean z) {
        et4 et4Var2 = ((hu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.Q(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                gic.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void R(et4 et4Var, Bundle bundle, boolean z) {
        et4 et4Var2 = ((hu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.R(et4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                gic.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // vq9
    public final boolean S(wq9 wq9Var) {
        return false;
    }

    @Override // vq9
    public final void T1(wq9 wq9Var) {
        ((aq9) this.b).s();
    }

    public final void U(et4 et4Var, boolean z) {
        et4 et4Var2 = ((hu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.U(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                gic.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void W(et4 et4Var, boolean z) {
        et4 et4Var2 = ((hu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.W(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                gic.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void X(et4 et4Var, boolean z) {
        et4 et4Var2 = ((hu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.X(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                gic.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void Z(int[] iArr, int i) {
        iz4 iz4Var = (iz4) this.b;
        if (i == 0) {
            vi6.i("No error correction bytes");
            return;
        }
        int length = iArr.length - i;
        if (length <= 0) {
            vi6.i("No data bytes provided");
            return;
        }
        ArrayList arrayList = (ArrayList) this.c;
        if (i >= arrayList.size()) {
            jz4 jz4Var = (jz4) o40.h(1, arrayList);
            for (int size = arrayList.size(); size <= i; size++) {
                jz4Var = jz4Var.g(new jz4(iz4Var, new int[]{1, iz4Var.a[(size - 1) + (iz4Var.g ? 1 : 0)]}));
                arrayList.add(jz4Var);
            }
        }
        jz4 jz4Var2 = (jz4) arrayList.get(i);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        if (length == 0) {
            ze8.h();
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
            ze8.h();
            return;
        }
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2 + i];
        for (int i4 = 0; i4 < length2; i4++) {
            iArr4[i4] = iz4Var.c(iArr2[i4], 1);
        }
        jz4 jz4Var3 = new jz4(iz4Var, iArr4);
        if (!iz4Var.equals(jz4Var2.a)) {
            vi6.i("GenericGFPolys do not have same GenericGF field");
            return;
        }
        if (jz4Var2.e()) {
            vi6.i("Divide by 0");
            return;
        }
        jz4 jz4Var4 = iz4Var.c;
        int b = iz4Var.b(jz4Var2.c(jz4Var2.d()));
        while (jz4Var3.d() >= jz4Var2.d() && !jz4Var3.e()) {
            int d = jz4Var3.d() - jz4Var2.d();
            int c = iz4Var.c(jz4Var3.c(jz4Var3.d()), b);
            jz4 h = jz4Var2.h(d, c);
            jz4Var4 = jz4Var4.a(iz4Var.a(d, c));
            jz4Var3 = jz4Var3.a(h);
        }
        int[] iArr5 = new jz4[]{jz4Var4, jz4Var3}[1].b;
        int length3 = i - iArr5.length;
        for (int i5 = 0; i5 < length3; i5++) {
            iArr[length + i5] = 0;
        }
        System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
    }

    @Override // ce6
    public final void a() {
        ((tl9) this.b).a();
    }

    @Override // vq9
    public final boolean b2(boolean z) {
        return false;
    }

    @Override // ujb
    public final boolean c() {
        return false;
    }

    @Override // vq9
    public final void d(wq9 wq9Var) {
        ((aq9) this.b).d(wq9Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    @Override // jq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(kq4 kq4Var, nz2 nz2Var) {
        wq4 wq4Var;
        int i;
        tq4 tq4Var;
        if (nz2Var instanceof wq4) {
            wq4Var = (wq4) nz2Var;
            int i2 = wq4Var.b;
            if ((i2 & TLObject.FLAG_31) != 0) {
                wq4Var.b = i2 - TLObject.FLAG_31;
                Object obj = wq4Var.a;
                i = wq4Var.b;
                if (i != 0) {
                    icf.b(obj);
                    fn4 fn4Var = (fn4) this.b;
                    tq4 tq4Var2 = new tq4((la3) this.c, kq4Var);
                    try {
                        wq4Var.d = tq4Var2;
                        wq4Var.b = 1;
                        Object e = fn4Var.e(tq4Var2, wq4Var);
                        j03 j03Var = j03.a;
                        if (e == j03Var) {
                            return j03Var;
                        }
                    } catch (j1 e2) {
                        e = e2;
                        tq4Var = tq4Var2;
                        if (e.a != tq4Var) {
                        }
                        return emc.a;
                    }
                } else {
                    if (i != 1) {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tq4Var = wq4Var.d;
                    try {
                        icf.b(obj);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != tq4Var) {
                            throw e;
                        }
                        return emc.a;
                    }
                }
                return emc.a;
            }
        }
        wq4Var = new wq4(this, nz2Var);
        Object obj2 = wq4Var.a;
        i = wq4Var.b;
        if (i != 0) {
        }
        return emc.a;
    }

    public final synchronized Map e0() {
        Map map;
        map = (Map) this.c;
        if (map == null) {
            map = DesugarCollections.unmodifiableMap(new HashMap((HashMap) this.b));
            this.c = map;
        }
        return map;
    }

    public final lw6 f0() {
        MediaController.TransportControls transportControls = ((a) this.b).a.getTransportControls();
        int i = Build.VERSION.SDK_INT;
        return i >= 29 ? new nw6(transportControls) : i >= 24 ? new mw6(transportControls) : new lw6(transportControls);
    }

    @Override // ujb
    public final String g() {
        StringBuilder sb = new StringBuilder();
        sb.append((String) this.b);
        sb.append("|");
        File file = (File) this.c;
        sb.append(file.length());
        sb.append("|");
        sb.append(file.lastModified());
        return sb.toString();
    }

    @Override // w79
    public final Object get() {
        switch (this.a) {
            case 11:
                return new qn7((Context) ((lx5) this.b).a, (b57) ((q43) this.c).get());
            default:
                return new dla((q4c) ((v79) this.b).get(), (iqc) ((v79) this.c).get());
        }
    }

    @Override // ce6
    public final boolean i() {
        return false;
    }

    @Override // vq9
    public final void i1(CharSequence charSequence) {
        ((aq9) this.b).W0(charSequence);
    }

    @Override // ce6
    public final boolean j(float f) {
        return false;
    }

    public final void j0(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        jb8 jb8Var = ((ua8) this.c).a;
        if (equals) {
            jb8Var.S1(true, str2, (a58) this.b, this, jb8Var.C1);
        } else {
            jb8Var.R1(true, false);
        }
    }

    public final void k0(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        qg8 qg8Var = (qg8) this.c;
        qob qobVar = qg8Var.e;
        qob.B1 = f;
        pob pobVar = qobVar.A0;
        if (pobVar != null) {
            pobVar.setSpeed(f);
        }
        vg8 vg8Var = qg8Var.x;
        int i = vg8.F3;
        vg8Var.a1(z);
        if (!z2 || actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() == null) {
            return;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
    }

    public final void l(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(j47.o(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    public final void l0(i27 i27Var) {
        if (i27Var == null) {
            vi6.i("callback must not be null");
            return;
        }
        if (!((Set) this.c).add(i27Var)) {
            Log.w("MediaControllerCompat", "the callback has already been registered");
            return;
        }
        Handler handler = new Handler();
        i27Var.f(handler);
        a aVar = (a) this.b;
        aVar.a.registerCallback(i27Var.a, handler);
        synchronized (aVar.b) {
            if (aVar.e.a() != null) {
                gw6 gw6Var = new gw6(i27Var);
                aVar.d.put(i27Var, gw6Var);
                i27Var.c = gw6Var;
                try {
                    aVar.e.a().F(gw6Var);
                    i27Var.e(13, null, null);
                } catch (RemoteException e) {
                    Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                }
            } else {
                i27Var.c = null;
                aVar.c.add(i27Var);
            }
        }
    }

    @Override // vq9
    public final boolean m() {
        return ((aq9) this.b).n1();
    }

    public final void m0(int i) {
        try {
            epe epeVar = (epe) this.b;
            Parcel R = epeVar.R();
            R.writeInt(i);
            epeVar.V(R, 16);
        } catch (RemoteException e) {
            hed.g(e);
        }
    }

    public final List n0(CharSequence charSequence) {
        charSequence.getClass();
        x0b x0bVar = new x0b((k59) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (x0bVar.hasNext()) {
            arrayList.add((String) x0bVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    @Override // ujb
    public final Closeable o(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    public final void o0(i27 i27Var) {
        if (i27Var == null) {
            vi6.i("callback must not be null");
        } else {
            if (!((Set) this.c).remove(i27Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(i27Var);
            } finally {
                i27Var.f(null);
            }
        }
    }

    @Override // atc
    public final void onError(ctc ctcVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.a0;
        if (i <= 0) {
            zf4.g(exc, true);
        } else {
            secretMediaViewer.a0 = i - 1;
            bm.h3(new ay9(this, (File) this.b, (byte) 17), 100L);
        }
    }

    @Override // atc
    public final void onRenderedFirstFrame() {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        if (secretMediaViewer.b0) {
            return;
        }
        secretMediaViewer.b0 = true;
        secretMediaViewer.e.invalidate();
    }

    @Override // atc
    public final void onStateChanged(boolean z, int i) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        r8a r8aVar = secretMediaViewer.h1;
        if (secretMediaViewer.E == null || secretMediaViewer.g0 == null) {
            return;
        }
        bm.r(r8aVar);
        bm.g3(r8aVar);
        if (i == 4 || i == 1) {
            try {
                secretMediaViewer.b.getWindow().clearFlags(128);
            } catch (Exception e) {
                zf4.g(e, true);
            }
        } else {
            try {
                secretMediaViewer.b.getWindow().addFlags(128);
            } catch (Exception e2) {
                zf4.g(e2, true);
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

    @Override // atc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // atc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        gy gyVar = ((SecretMediaViewer) this.c).x;
        if (gyVar != null) {
            gyVar.a(i2 == 0 ? 1.0f : (i * f) / i2, 0);
        }
    }

    @Override // ll9
    public final void p0() {
        sm8 sm8Var = (sm8) this.c;
        sm8Var.g0.a.l();
        sm8Var.M0.setViewHidden(false);
    }

    @Override // ja9
    public final void r(String str) {
        ((cqc) this.b).a(str);
    }

    @Override // ja9
    public final void s(ka9 ka9Var) {
        bm.F2(ka9Var);
        ((Runnable) this.c).run();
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
        rd1 rd1Var = (rd1) this.c;
        JSONObject jSONObject = (JSONObject) ((w23) ((b57) this.b).d).a.submit(new gl(this, (byte) 3)).get();
        Closeable closeable2 = null;
        if (jSONObject != null) {
            nma Q2 = ((hm8) rd1Var.d).Q2(jSONObject);
            cq6 cq6Var = (cq6) rd1Var.e;
            long j = Q2.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                r3 = new FileWriter((File) cq6Var.b);
                try {
                    try {
                        r3.write(jSONObject.toString());
                        r3.flush();
                        closeable = r3;
                    } catch (Throwable th) {
                        th = th;
                        closeable2 = r3;
                        sp2.b(closeable2, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                    closeable = r3;
                    sp2.b(closeable, "Failed to close settings writer.");
                    rd1.f("Loaded settings: ", jSONObject);
                    String str = ((jna) rd1Var.c).f;
                    SharedPreferences.Editor edit = ((Context) rd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                    r3 = "existing_instance_identifier";
                    edit.putString("existing_instance_identifier", str);
                    edit.apply();
                    ((AtomicReference) rd1Var.g).set(Q2);
                    ((TaskCompletionSource) ((AtomicReference) rd1Var.h).get()).trySetResult(Q2);
                    return Tasks.forResult(null);
                }
            } catch (Exception e2) {
                e = e2;
                r3 = 0;
            } catch (Throwable th2) {
                th = th2;
                sp2.b(closeable2, "Failed to close settings writer.");
                throw th;
            }
            sp2.b(closeable, "Failed to close settings writer.");
            rd1.f("Loaded settings: ", jSONObject);
            String str2 = ((jna) rd1Var.c).f;
            SharedPreferences.Editor edit2 = ((Context) rd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            r3 = "existing_instance_identifier";
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            ((AtomicReference) rd1Var.g).set(Q2);
            ((TaskCompletionSource) ((AtomicReference) rd1Var.h).get()).trySetResult(Q2);
        }
        return Tasks.forResult(null);
    }

    public final String toString() {
        switch (this.a) {
            case 14:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.c.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final void u(et4 et4Var, boolean z) {
        et4 et4Var2 = ((hu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.u(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                gic.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // f5c
    public final void v(boolean z, float f) {
        zm8 zm8Var = (zm8) this.b;
        xn8 xn8Var = (xn8) this.c;
        ctc ctcVar = xn8Var.d;
        if (ctcVar != null) {
            float max = 2.8f / Math.max(60L, r1);
            long U = (long) ((((f / (1.0f - max)) * max) + f) * ctcVar.U());
            xn8Var.e = U;
            xn8Var.d.p0(U, !z);
            if (z) {
                return;
            }
            bm.r(zm8Var);
            bm.h3(zm8Var, 120L);
        }
    }

    @Override // ll9
    public final void v0() {
        sm8 sm8Var = (sm8) this.c;
        if (sm8Var.t0 != null) {
            sm8Var.o0(null, true);
        }
        sm8Var.M0.setViewHidden(true);
    }

    public final void w(et4 et4Var, boolean z) {
        hu4 hu4Var = (hu4) this.b;
        Context context = hu4Var.w.b;
        et4 et4Var2 = hu4Var.y;
        if (et4Var2 != null) {
            et4Var2.p().o.w(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                gic.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // ll9
    public final void x() {
        ((gk8) this.b).run();
    }

    @Override // vq9
    public final void y(int i, int i2) {
        ((aq9) this.b).w1(i, i2);
    }

    @Override // ll9
    public final void z() {
        wb wbVar = ((sm8) this.c).y0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override // atc
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override // vq9
    public final void F0() {
    }

    @Override // f5c
    public final void c0() {
    }

    @Override // ce6
    public final void n() {
    }

    @Override // f5c
    public final void t() {
    }

    @Override // f5c
    public final void C(float f) {
    }

    @Override // f5c
    public final void E(boolean z) {
    }

    @Override // f5c
    public final void I(float f) {
    }

    @Override // f5c
    public final void O(long j) {
    }

    @Override // f5c
    public final void P(boolean z) {
    }

    @Override // f5c
    public final void V(float f) {
    }

    @Override // f5c
    public final void Y(float f) {
    }

    @Override // f5c
    public final void b(int i) {
    }

    @Override // f5c
    public final void b0(float f) {
    }

    @Override // f5c
    public final void f(float f) {
    }

    @Override // f5c
    public final void g0(float f) {
    }

    @Override // ce6
    public final void h(boolean z) {
    }

    @Override // f5c
    public final void i0(long j) {
    }

    @Override // f5c
    public final void k(float f) {
    }

    @Override // atc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // atc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // atc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // f5c
    public final void H(float f, int i) {
    }

    @Override // f5c
    public final void T(float f, int i) {
    }

    @Override // f5c
    public final void a0(float f, int i) {
    }

    @Override // f5c
    public final void h0(int i, long j) {
    }

    @Override // f5c
    public final void p(long j, boolean z) {
    }

    public /* synthetic */ xq4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ xq4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ xq4(Object obj) {
        this.a = (byte) 14;
        this.c = obj;
        this.b = new ArrayList();
    }

    public xq4(epe epeVar) {
        this.a = (byte) 2;
        raf.h(epeVar);
        this.b = epeVar;
    }

    public xq4(hu4 hu4Var) {
        this.a = (byte) 1;
        this.b = hu4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public xq4(iz4 iz4Var) {
        this.a = (byte) 21;
        this.b = iz4Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new jz4(iz4Var, new int[]{1}));
    }

    public xq4(z58 z58Var) {
        this.a = (byte) 15;
        this.b = z58Var;
    }

    public xq4(xn8 xn8Var) {
        this.a = (byte) 18;
        this.c = xn8Var;
        this.b = new zm8(this, (byte) 5);
    }

    public xq4() {
        this.a = (byte) 4;
        this.b = new HashMap();
    }

    public xq4(k59 k59Var) {
        this.a = (byte) 28;
        il1 il1Var = il1.f;
        this.c = k59Var;
        this.b = il1Var;
    }

    public /* synthetic */ xq4(byte b) {
        this.a = b;
    }

    public xq4(int i, int i2) {
        this.a = (byte) 3;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public xq4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.a = (byte) 8;
        if (mediaSessionCompat$Token != null) {
            this.c = DesugarCollections.synchronizedSet(new HashSet());
            if (Build.VERSION.SDK_INT >= 29) {
                this.b = new jw6(context, mediaSessionCompat$Token);
                return;
            } else {
                this.b = new a(context, mediaSessionCompat$Token);
                return;
            }
        }
        vi6.i("sessionToken must not be null");
        throw null;
    }

    public xq4(int i, int i2, int i3) {
        this.a = (byte) 3;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public xq4(gk9 gk9Var, int[] iArr) {
        this.a = (byte) 13;
        this.b = lv5.q(gk9Var);
        this.c = iArr;
    }
}
