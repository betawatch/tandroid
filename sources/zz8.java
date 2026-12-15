// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zz8 implements pra, xt5, co9, ml2, jq4, y59, r7a, OnCompleteListener, gz4, vz7, btc, WebMessageListenerBoundaryInterface, ri9, hja {
    public final /* synthetic */ byte a;
    public Object b;

    public zz8(Context context) {
        boolean isEmpty;
        this.a = (byte) 17;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.b = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (file.createNewFile()) {
                synchronized (this) {
                    isEmpty = sharedPreferences.getAll().isEmpty();
                }
                if (isEmpty) {
                    return;
                }
                Log.i("FirebaseMessaging", "App restored, clearing state");
                h();
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
            }
        }
    }

    @Override // hja
    public final /* bridge */ /* synthetic */ void C(aia aiaVar, String str) {
    }

    @Override // hja
    public final void D(aia aiaVar, String str) {
        pz6 pz6Var;
        bl6 bl6Var = qtd.i;
        qtd qtdVar = (qtd) this.b;
        byte b = 1;
        bl6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(qtdVar.e));
        if (qtdVar.a.E && qtdVar.e == 2) {
            if (qtdVar.h == null) {
                bl6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                ui9 a = qtdVar.a();
                if (a == null) {
                    bl6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    bl6Var.b("resume SessionState to current session", new Object[0]);
                    nja njaVar = qtdVar.h;
                    if (njaVar != null && (pz6Var = njaVar.a) != null) {
                        ui9.k.b("resume SessionState", new Object[0]);
                        j7f.e("Must be called from the main thread.");
                        if (a.w()) {
                            ui9.x(new ipd(a, pz6Var, b));
                        } else {
                            ui9.t();
                        }
                    }
                }
            }
        }
        qtdVar.c();
    }

    @Override // co9
    public final fwb E0() {
        er9 er9Var = ((ro9) this.b).T;
        if (er9Var == null) {
            return null;
        }
        return er9Var.a.getTextSelectionHelper();
    }

    public final void I(ka kaVar) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        byte b = kaVar.a;
        if (b == 1) {
            recyclerView.y.U(recyclerView, kaVar.b, kaVar.d);
            return;
        }
        if (b == 2) {
            recyclerView.y.X(recyclerView, kaVar.b, kaVar.d);
        } else if (b == 4) {
            recyclerView.y.Z(recyclerView, kaVar.b, kaVar.d, kaVar.c);
        } else {
            if (b != 8) {
                return;
            }
            recyclerView.y.W(recyclerView, kaVar.b, kaVar.d);
        }
    }

    public final void J(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int S = recyclerView.e.S();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < S; i6++) {
            View R = recyclerView.e.R(i6);
            eh9 W = RecyclerView.W(R);
            if (W != null && !W.r() && (i4 = W.c) >= i && i4 < i5) {
                W.a(2);
                if (obj == null) {
                    W.a(1024);
                } else if ((W.l & 1024) == 0) {
                    if (W.m == null) {
                        ArrayList arrayList = new ArrayList();
                        W.m = arrayList;
                        W.n = DesugarCollections.unmodifiableList(arrayList);
                    }
                    W.m.add(obj);
                }
                ((qg9) R.getLayoutParams()).c = true;
            }
        }
        yj2 yj2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) yj2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            eh9 eh9Var = (eh9) arrayList2.get(size);
            if (eh9Var != null && (i3 = eh9Var.c) >= i && i3 < i5) {
                eh9Var.a(2);
                yj2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    public final void K(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int S = recyclerView.e.S();
        for (int i3 = 0; i3 < S; i3++) {
            eh9 W = RecyclerView.W(recyclerView.e.R(i3));
            if (W != null && !W.r() && W.c >= i) {
                W.n(i2, false);
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            eh9 eh9Var = (eh9) arrayList.get(i4);
            if (eh9Var != null && eh9Var.c >= i) {
                eh9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override // ml2
    public final boolean K0(float f, float f2) {
        at9 at9Var = (at9) this.b;
        zs9 j0 = at9Var.j0(f, f2);
        if (j0 == null || j0.b) {
            j0 = null;
        }
        at9Var.d0 = j0;
        return j0 != null;
    }

    public final void L(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int S = recyclerView.e.S();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < S; i11++) {
            eh9 W = RecyclerView.W(recyclerView.e.R(i11));
            if (W != null && (i9 = W.c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    W.n(i2 - i, false);
                } else {
                    W.n(i5, false);
                }
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            eh9 eh9Var = (eh9) arrayList.get(i12);
            if (eh9Var != null && (i8 = eh9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    eh9Var.n(i2 - i, false);
                } else {
                    eh9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override // co9
    public final void L0(CharSequence charSequence) {
        er9 er9Var = ((ro9) this.b).T;
        if (er9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        er9Var.a.B4(charSequence.toString());
    }

    @Override // ml2
    public final void M(float f, float f2) {
        cu9 cu9Var;
        sd2 sd2Var;
        at9 at9Var = (at9) this.b;
        zs9 zs9Var = at9Var.d0;
        if (zs9Var == null || (sd2Var = (cu9Var = at9Var.a).F) == null) {
            return;
        }
        sd2Var.Z0(cu9Var.E, zs9Var.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O(int i) {
        TLRPC.TL_exportedNoPaidMessagesToken c;
        z89 z89Var = ((v89) this.b).e;
        if (z89Var == null || z89Var.d == i) {
            return;
        }
        byte b = i;
        b = i;
        if (z89Var.c.d && i == 2) {
            b = 1;
        }
        z89Var.d = b;
        z89Var.f().edit().putBoolean("qrNoPaidPermanent", z89Var.d == 2).apply();
        byte b2 = z89Var.d;
        if (b2 == 0) {
            if (z89Var.n != 0) {
                ConnectionsManager.getInstance(z89Var.a).cancelRequest(z89Var.n, true);
                z89Var.n = 0;
                return;
            }
            return;
        }
        if (b2 == 2 && (c = z89Var.c()) != null) {
            z89Var.f = c;
            z89Var.b.setFreeLink(z89Var.d(c));
        }
        z89Var.n(false, z89Var.d == 1);
    }

    @Override // co9
    public final ewb P0() {
        return (ro9) this.b;
    }

    @Override // ml2
    public final boolean T0(View view, float f, float f2) {
        at9 at9Var = (at9) this.b;
        if (at9Var.d0 == null) {
            return false;
        }
        zs9 j0 = at9Var.j0(f, f2);
        zs9 zs9Var = at9Var.d0;
        if (j0 != zs9Var) {
            return false;
        }
        cu9 cu9Var = at9Var.a;
        sd2 sd2Var = cu9Var.F;
        if (sd2Var == null) {
            return true;
        }
        sd2Var.x0(cu9Var.E, zs9Var.c);
        return true;
    }

    @Override // co9
    public final wl0 V0() {
        return ((ro9) this.b).a;
    }

    @Override // co9
    public final boolean Y0() {
        er9 er9Var = ((ro9) this.b).T;
        return er9Var != null && er9Var.a.c5();
    }

    @Override // btc
    public final void a(float f) {
        dtc dtcVar = (dtc) this.b;
        View[] viewArr = dtcVar.e;
        if (f == 1.0f) {
            if (viewArr[1] != null) {
                dtcVar.G();
                dtcVar.h.put(dtcVar.f[1], viewArr[1]);
                dtcVar.removeView(viewArr[1]);
                dtcVar.F(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            dtcVar.A(dtcVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (dtcVar.E) {
            dtcVar.F(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            dtcVar.F(viewArr[0], (-r0.getMeasuredWidth()) * f);
        } else {
            dtcVar.F(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            dtcVar.F(viewArr[0], r0.getMeasuredWidth() * f);
        }
        dtcVar.x(false);
    }

    @Override // ri9
    public final void accept(Object obj, Object obj2) {
        byte b = 1;
        switch (this.a) {
            case 25:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                qid qidVar = (qid) ((zid) obj).k();
                mub mubVar = (mub) this.b;
                Parcel c = qidVar.c();
                uhd.b(c, mubVar);
                try {
                    qidVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 26:
                ijd ijdVar = (ijd) this.b;
                hjd hjdVar = new hjd((TaskCompletionSource) obj2);
                dkd dkdVar = (dkd) ((jjd) obj).k();
                String str = ijdVar.l;
                Parcel e = dkdVar.e();
                int i = ojd.a;
                e.writeStrongBinder(hjdVar);
                e.writeString(str);
                dkdVar.f(e, 2);
                return;
            case 27:
                a06 a06Var = (a06) this.b;
                nld nldVar = (nld) obj;
                nldVar.getClass();
                eld eldVar = new eld((TaskCompletionSource) obj2, b);
                try {
                    msf msfVar = (msf) nldVar.k();
                    Bundle B = nldVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = rwd.a;
                    obtain.writeInt(1);
                    a06Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(eldVar);
                    try {
                        msfVar.a.transact(14, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th2) {
                        obtain.recycle();
                        throw th2;
                    }
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    dbf.a(Status.h, Boolean.FALSE, eldVar.c);
                    return;
                }
            default:
                bxf bxfVar = (bxf) obj;
                qmd qmdVar = (qmd) bxfVar.k();
                lud ludVar = ((sud) this.b).l;
                Parcel R = qmdVar.R();
                awd.d(R, ludVar);
                qmdVar.W(R, 18);
                qmd qmdVar2 = (qmd) bxfVar.k();
                qmdVar2.W(qmdVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
        }
    }

    @Override // btc
    public final boolean b() {
        dtc dtcVar = (dtc) this.b;
        return (dtcVar.y || dtcVar.I) ? false : true;
    }

    @Override // btc
    public final void c(int i, boolean z) {
        dtc dtcVar = (dtc) this.b;
        dtcVar.E = z;
        dtcVar.d = i;
        dtcVar.K(1);
        dtcVar.z(i, z);
        View[] viewArr = dtcVar.e;
        View view = viewArr[0];
        int measuredWidth = view != null ? view.getMeasuredWidth() : 0;
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                dtcVar.F(view2, measuredWidth);
            } else {
                dtcVar.F(view2, -measuredWidth);
            }
        }
    }

    @Override // co9, xo9
    public final void d(yo9 yo9Var) {
        er9 er9Var = ((ro9) this.b).T;
        if (er9Var != null) {
            jr9 jr9Var = er9Var.a;
            jr9Var.p4(yo9Var);
            jr9Var.q3.r(yo9Var, true);
        }
    }

    @Override // co9
    public final void d1(int i, int i2) {
        xp9 xp9Var;
        er9 er9Var = ((ro9) this.b).T;
        if (er9Var == null || (xp9Var = er9Var.a.S3) == null) {
            return;
        }
        xp9Var.f(i, i2);
    }

    public final int e(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        bz4 bz4Var = (bz4) this.b;
        if (iArr.length == 0) {
            id8.h();
            return 0;
        }
        int length = iArr.length;
        if (length <= 1 || iArr[0] != 0) {
            iArr2 = iArr;
        } else {
            int i4 = 1;
            while (i4 < length && iArr[i4] == 0) {
                i4++;
            }
            if (i4 == length) {
                iArr2 = new int[]{0};
            } else {
                int i5 = length - i4;
                int[] iArr4 = new int[i5];
                System.arraycopy(iArr, i4, iArr4, 0, i5);
                iArr2 = iArr4;
            }
        }
        int[] iArr5 = new int[i];
        int i6 = 0;
        boolean z = true;
        while (i6 < i) {
            int i7 = bz4Var.a[(bz4Var.g ? 1 : 0) + i6];
            if (i7 == 0) {
                i3 = iArr2[iArr2.length - 1];
            } else {
                if (i7 == 1) {
                    i2 = 0;
                    for (int i8 : iArr2) {
                        bz4 bz4Var2 = bz4.h;
                        i2 ^= i8;
                    }
                } else {
                    i2 = iArr2[0];
                    int length2 = iArr2.length;
                    for (int i9 = 1; i9 < length2; i9++) {
                        i2 = bz4Var.c(i7, i2) ^ iArr2[i9];
                    }
                }
                i3 = i2;
            }
            iArr5[(i - 1) - i6] = i3;
            if (i3 != 0) {
                z = false;
            }
            i6++;
            z = z;
        }
        if (z) {
            return 0;
        }
        cz4 cz4Var = new cz4(bz4Var, iArr5);
        cz4 a = bz4Var.a(i, 1);
        cz4 cz4Var2 = bz4Var.c;
        if (a.d() >= cz4Var.d()) {
            a = cz4Var;
            cz4Var = a;
        }
        cz4 cz4Var3 = bz4Var.d;
        cz4 cz4Var4 = a;
        cz4 cz4Var5 = cz4Var;
        cz4 cz4Var6 = cz4Var4;
        cz4 cz4Var7 = cz4Var2;
        while ((cz4Var6.d() << 1) >= i) {
            if (cz4Var6.e()) {
                throw new kh9("r_{i-1} was zero");
            }
            int b = bz4Var.b(cz4Var6.c(cz4Var6.d()));
            cz4 cz4Var8 = cz4Var2;
            while (cz4Var5.d() >= cz4Var6.d() && !cz4Var5.e()) {
                int d = cz4Var5.d() - cz4Var6.d();
                int c = bz4Var.c(cz4Var5.c(cz4Var5.d()), b);
                cz4Var8 = cz4Var8.a(bz4Var.a(d, c));
                cz4Var5 = cz4Var5.a(cz4Var6.h(d, c));
            }
            cz4 a2 = cz4Var8.g(cz4Var3).a(cz4Var7);
            if (cz4Var5.d() >= cz4Var6.d()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + cz4Var5 + ", rLast: " + cz4Var6);
            }
            cz4 cz4Var9 = cz4Var5;
            cz4Var5 = cz4Var6;
            cz4Var6 = cz4Var9;
            cz4Var7 = cz4Var3;
            cz4Var3 = a2;
        }
        int c2 = cz4Var3.c(0);
        if (c2 == 0) {
            throw new kh9("sigmaTilde(0) was zero");
        }
        int b2 = bz4Var.b(c2);
        cz4[] cz4VarArr = {cz4Var3.f(b2), cz4Var6.f(b2)};
        cz4 cz4Var10 = cz4VarArr[0];
        cz4 cz4Var11 = cz4VarArr[1];
        int d2 = cz4Var10.d();
        if (d2 == 1) {
            iArr3 = new int[]{cz4Var10.c(1)};
        } else {
            int[] iArr6 = new int[d2];
            int i10 = 0;
            for (int i11 = 1; i11 < bz4Var.e && i10 < d2; i11++) {
                if (cz4Var10.b(i11) == 0) {
                    iArr6[i10] = bz4Var.b(i11);
                    i10++;
                }
            }
            if (i10 != d2) {
                throw new kh9("Error locator degree does not match number of roots");
            }
            iArr3 = iArr6;
        }
        int length3 = iArr3.length;
        int[] iArr7 = new int[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            int b3 = bz4Var.b(iArr3[i12]);
            int i13 = 1;
            for (int i14 = 0; i14 < length3; i14++) {
                if (i12 != i14) {
                    int c3 = bz4Var.c(iArr3[i14], b3);
                    i13 = bz4Var.c(i13, (c3 & 1) == 0 ? c3 | 1 : c3 & (-2));
                }
            }
            int c4 = bz4Var.c(cz4Var11.b(b3), bz4Var.b(i13));
            iArr7[i12] = c4;
            if (bz4Var.g) {
                iArr7[i12] = bz4Var.c(c4, b3);
            }
        }
        for (int i15 = 0; i15 < iArr3.length; i15++) {
            int length4 = iArr.length - 1;
            int i16 = iArr3[i15];
            if (i16 == 0) {
                id8.h();
                return 0;
            }
            int i17 = length4 - bz4Var.b[i16];
            if (i17 < 0) {
                throw new kh9("Bad error location");
            }
            iArr[i17] = iArr[i17] ^ iArr7[i15];
        }
        return iArr3.length;
    }

    @Override // hja
    public final void f(aia aiaVar, int i) {
        bl6 bl6Var = qtd.i;
        bl6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        qtd qtdVar = (qtd) this.b;
        byte b = qtdVar.e;
        if (b != 0) {
            if (qtdVar.h != null) {
                bl6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), qtdVar.h);
                Iterator it = new HashSet(qtdVar.b).iterator();
                while (it.hasNext()) {
                    o2f o2fVar = (o2f) it.next();
                    byte b2 = qtdVar.e;
                    switch (o2fVar.a) {
                        case 0:
                            u7f.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                            u7f u7fVar = (u7f) o2fVar.b;
                            u7fVar.c();
                            njf b3 = u7fVar.c.b(u7fVar.g);
                            bjf m = cjf.m(b3.d());
                            m.c();
                            cjf.v((cjf) m.b, b2);
                            b3.e((cjf) m.a());
                            u7fVar.a.a((pjf) b3.a(), 231);
                            u7fVar.i = false;
                            u7fVar.g = null;
                            break;
                    }
                }
            } else {
                bl6Var.b("No need to notify with null sessionState", new Object[0]);
            }
        } else {
            bl6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        }
        if (qtdVar.e == 2) {
            return;
        }
        qtdVar.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // jq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(kq4 kq4Var, qz2 qz2Var) {
        g2 g2Var;
        int i;
        d1a d1aVar;
        if (qz2Var instanceof g2) {
            g2Var = (g2) qz2Var;
            int i2 = g2Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                g2Var.d = i2 - TLObject.FLAG_31;
                Object obj = g2Var.b;
                i = g2Var.d;
                mjc mjcVar = mjc.a;
                if (i != 0) {
                    a9f.b(obj);
                    d1a d1aVar2 = new d1a(kq4Var, g2Var.getContext());
                    try {
                        g2Var.a = d1aVar2;
                        g2Var.d = 1;
                        try {
                            Object invoke = ((gw4) this.b).invoke(d1aVar2, g2Var);
                            m03 m03Var = m03.a;
                            if (invoke != m03Var) {
                                invoke = mjcVar;
                            }
                            if (invoke == m03Var) {
                                return m03Var;
                            }
                            d1aVar = d1aVar2;
                        } catch (Throwable th) {
                            th = th;
                            d1aVar = d1aVar2;
                            d1aVar.releaseIntercepted();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    if (i != 1) {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d1aVar = g2Var.a;
                    try {
                        a9f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        d1aVar.releaseIntercepted();
                        throw th;
                    }
                }
                d1aVar.releaseIntercepted();
                return mjcVar;
            }
        }
        g2Var = new g2(this, qz2Var);
        Object obj2 = g2Var.b;
        i = g2Var.d;
        mjc mjcVar2 = mjc.a;
        if (i != 0) {
        }
        d1aVar.releaseIntercepted();
        return mjcVar2;
    }

    @Override // z59
    public final Object get() {
        return new uia((eja) ((y59) this.b).get());
    }

    @Override // r7a
    public final CharSequence getContentDescription() {
        rmc rmcVar;
        rwa rwaVar = (rwa) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(rwaVar.s)) {
                sb.append(rwaVar.s);
            }
            qwa qwaVar = rwaVar.r;
            if (qwaVar != null && (rmcVar = qwaVar.e) != null) {
                CharSequence charSequence = (CharSequence) rmcVar.f(0, Integer.valueOf(rwaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) rwaVar.r.e.f(-1, Integer.valueOf(rwaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) rwaVar.r.e.f(1, Integer.valueOf(rwaVar.r.a()));
                if (!TextUtils.isEmpty(charSequence2) && !TextUtils.isEmpty(charSequence3)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence2);
                    sb.append(" – ");
                    sb.append(charSequence3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Throwable th) {
            bg4.g(th, true);
            return rwaVar.s;
        }
    }

    @Override // ml2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    public final synchronized void h() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override // btc
    public final void i() {
        ((dtc) this.b).q();
    }

    @Override // ml2
    public final boolean i0() {
        return true;
    }

    @Override // hja
    public final /* bridge */ /* synthetic */ void j(aia aiaVar) {
    }

    @Override // r7a
    public final void k(boolean z, float f) {
        int round;
        rwa rwaVar = (rwa) this.b;
        qwa qwaVar = rwaVar.r;
        if (qwaVar == null || rwaVar.n == null) {
            return;
        }
        if (qwaVar.c != null) {
            double length = f * (r0.length - 1);
            int j = Utilities.j((int) Math.floor(length), rwaVar.r.c.length - 1, 0);
            int j2 = Utilities.j((int) Math.ceil(length), rwaVar.r.c.length - 1, 0);
            int[] iArr = rwaVar.r.c;
            round = Math.round(bm.X1(Math.round(((float) (length - Math.floor(length))) * rwaVar.r.d) / rwaVar.r.d, iArr[j], iArr[j2]));
        } else {
            round = Math.round(((rwaVar.r.a() - rwaVar.r.b()) * f) + qwaVar.b());
        }
        int i = rwaVar.h;
        if (i != Integer.MIN_VALUE) {
            round = Math.max(round, i);
        }
        int i2 = rwaVar.f;
        if (i2 != round) {
            if (rwaVar.c(i2) != rwaVar.c(round)) {
                bm.Z3(rwaVar.e);
            }
            rwaVar.f = round;
            rwaVar.e(round, true);
            xmc xmcVar = rwaVar.n;
            if (xmcVar != null) {
                xmcVar.a(Integer.valueOf(rwaVar.f));
            }
        }
    }

    @Override // hja
    public final /* bridge */ /* synthetic */ void l(aia aiaVar, int i) {
    }

    @Override // ml2
    public final void m0() {
        at9 at9Var = (at9) this.b;
        at9Var.m0(at9Var.d0);
    }

    @Override // co9
    public final void m1() {
        er9 er9Var = ((ro9) this.b).T;
        if (er9Var != null) {
            jr9 jr9Var = er9Var.a;
            xp9 xp9Var = jr9Var.S3;
            if (xp9Var != null) {
                xp9Var.g();
            }
            jr9Var.q3.onContentChanged();
        }
    }

    @Override // ml2
    public final boolean m2() {
        return true;
    }

    @Override // co9
    public final void n2() {
        er9 er9Var = ((ro9) this.b).T;
        if (er9Var != null) {
            er9Var.a.d4();
        }
    }

    @Override // ml2
    public final void o(float f, float f2) {
        at9 at9Var = (at9) this.b;
        zs9 j0 = at9Var.j0(f, f2);
        zs9 zs9Var = at9Var.d0;
        if (j0 != zs9Var) {
            zs9Var = null;
        }
        at9Var.m0(zs9Var);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        jc1 jc1Var = (jc1) this.b;
        Exception exception = task.getException();
        if (exception != null) {
            jc1Var.resumeWith(new an9(exception));
        } else if (task.isCanceled()) {
            jc1Var.m(null);
        } else {
            jc1Var.resumeWith(task.getResult());
        }
    }

    @Override // gz4
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((w0c) this.b).c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        return true;
    }

    @Override // gz4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        w0c w0cVar = (w0c) this.b;
        Scroller scroller = w0cVar.c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        w0cVar.c.fling((int) w0cVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) w0cVar.Y1, 0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        w0cVar.z0.postInvalidate();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        oy oyVar;
        oy oyVar2;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) yz0.a(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        r89[] r89VarArr = new r89[ports.length];
        for (int i = 0; i < ports.length; i++) {
            InvocationHandler invocationHandler3 = ports[i];
            r89 r89Var = new r89();
            r89Var.b = (WebMessagePortBoundaryInterface) yz0.a(WebMessagePortBoundaryInterface.class, invocationHandler3);
            r89VarArr[i] = r89Var;
        }
        if (ead.a.b()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) yz0.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type == 0) {
                oyVar = new oy(webMessagePayloadBoundaryInterface.getAsString());
            } else {
                if (type != 1) {
                    oyVar2 = null;
                    if (oyVar2 == null) {
                        JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) yz0.a(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                        ((aad) this.b).i(webView, oyVar2, uri, z, (p16) jsReplyProxyBoundaryInterface.getOrCreatePeer(new gl(jsReplyProxyBoundaryInterface, (byte) 2)));
                        return;
                    }
                    return;
                }
                oyVar = new oy(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
            }
        } else {
            oyVar = new oy(webMessageBoundaryInterface.getData());
        }
        oyVar2 = oyVar;
        if (oyVar2 == null) {
        }
    }

    @Override // gz4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        w0c w0cVar = (w0c) this.b;
        Scroller scroller = w0cVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        w0cVar.Z1 = Utilities.i(w0cVar.Z1 + f, w0cVar.Y1, 0.0f);
        w0cVar.Y0();
        w0cVar.z0.invalidate();
        return true;
    }

    @Override // gz4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // co9
    public final void p() {
        ro9 ro9Var = (ro9) this.b;
        er9 er9Var = ro9Var.T;
        if (er9Var != null) {
            er9Var.a.a4(ro9Var.a);
        }
    }

    @Override // r7a
    public final int p0() {
        qwa qwaVar = ((rwa) this.b).r;
        if (qwaVar == null) {
            return 0;
        }
        return qwaVar.c != null ? (r0.length - 1) * qwaVar.d : qwaVar.a() - qwaVar.b();
    }

    @Override // xt5
    public final void q(ImageReceiver imageReceiver) {
        switch (this.a) {
            case 1:
                g29 g29Var = ((j29) this.b).h.H0;
                if (g29Var != null) {
                    g29Var.d();
                    break;
                }
                break;
        }
    }

    @Override // hja
    public final /* bridge */ /* synthetic */ void r(aia aiaVar) {
    }

    @Override // ml2
    public final void r0() {
        at9 at9Var = (at9) this.b;
        at9Var.m0(null);
        at9Var.d0 = null;
    }

    @Override // vz7
    public final ndd r1(View view, ndd nddVar) {
        s3c s3cVar = (s3c) this.b;
        uw5 g = nddVar.a.g(519);
        s3cVar.n = g;
        s3cVar.c.setPadding(g.a, g.b, g.c, g.d);
        s3cVar.b.requestLayout();
        return ndd.b;
    }

    @Override // btc
    public final boolean s(int i) {
        vsc vscVar = ((dtc) this.b).M;
        if (vscVar == null) {
            return false;
        }
        return vscVar.c(i);
    }

    @Override // xt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        db9 y;
        switch (this.a) {
            case 1:
                break;
            default:
                boolean[] zArr = (boolean[]) this.b;
                if (z && (y = imageReceiver.y()) != null) {
                    byte b = 0;
                    if (!zArr[0]) {
                        y.J(0, false, false);
                        bm.f3(new f05(y, b));
                        zArr[0] = true;
                        break;
                    }
                }
                break;
        }
    }

    @Override // hja
    public final /* bridge */ /* synthetic */ void u(aia aiaVar, boolean z) {
    }

    @Override // hja
    public final /* bridge */ /* synthetic */ void w(aia aiaVar, int i) {
    }

    @Override // xt5
    public final void x(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // hja
    public final /* bridge */ /* synthetic */ void y(aia aiaVar, int i) {
    }

    @Override // btc
    public final void z(ArrayList arrayList) {
        vsc vscVar = ((dtc) this.b).M;
        if (vscVar == null) {
            return;
        }
        vscVar.a(arrayList);
    }

    @Override // r7a
    public final void A() {
    }

    @Override // gz4
    public final void B() {
    }

    @Override // btc
    public final void F() {
    }

    private final void N(ImageReceiver imageReceiver) {
    }

    @Override // gz4
    public final void onLongPress(MotionEvent motionEvent) {
    }

    private final void G(int i, Drawable drawable) {
    }

    private final void H(int i, Drawable drawable) {
    }

    @Override // ml2
    public final void n(View view, float f, float f2) {
    }

    @Override // ml2
    public final void v(View view, float f, float f2) {
    }

    @Override // ml2
    public final void v1(View view, float f, float f2) {
    }

    public /* synthetic */ zz8(kx8 kx8Var) {
        this.a = (byte) 3;
        this.b = (wud) kx8Var.b;
    }

    public /* synthetic */ zz8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ zz8(byte b) {
        this.a = b;
    }

    public zz8(ArrayList arrayList) {
        this.a = (byte) 15;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }

    private final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
