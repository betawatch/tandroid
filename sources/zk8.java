// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zk8 implements vt8, s83, ap8, iie, s41, v68, ake, rz5, ov9, jn2, bv4, gja, id9, vfa, OnCompleteListener, i45, hea {
    public final /* synthetic */ byte a;
    public Object b;

    public zk8(Context context) {
        boolean isEmpty;
        this.a = (byte) 25;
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
                j();
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
            }
        }
    }

    @Override // s83
    public final void A0() {
        ao8 ao8Var = ((bo8) this.b).a;
        if (ao8Var != null) {
            PhotoViewer photoViewer = ((mq8) ao8Var).a;
            if (photoViewer.g2 == 1) {
                photoViewer.K2 = true;
                photoViewer.C2();
            }
        }
    }

    @Override // ov9
    public final void B1() {
        py9 py9Var = ((dw9) this.b).W;
        if (py9Var != null) {
            uy9 uy9Var = py9Var.a;
            jx9 jx9Var = uy9Var.U3;
            if (jx9Var != null) {
                jx9Var.g();
            }
            uy9Var.s3.onContentChanged();
        }
    }

    public final void C(ka kaVar) {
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

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        switch (this.a) {
            case 5:
                fy8 fy8Var = (fy8) this.b;
                r26 g = h8fVar.a.g(519);
                fy8Var.r = g;
                fy8Var.d.setPadding(g.a, g.b, g.c, g.d);
                fy8Var.c.requestLayout();
                break;
            default:
                bwd bwdVar = (bwd) this.b;
                r26 g2 = h8fVar.a.g(519);
                bwdVar.n = g2;
                bwdVar.c.setPadding(g2.a, g2.b, g2.c, g2.d);
                bwdVar.b.requestLayout();
                break;
        }
        return h8f.b;
    }

    @Override // hea
    public final void D(ul3 ul3Var) {
        h2e h2eVar = ((d2e) this.b).z0;
        HashSet hashSet = h2e.v1;
        h2eVar.Y0(ul3Var);
    }

    public final void E(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int W = recyclerView.e.W();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < W; i6++) {
            View V = recyclerView.e.V(i6);
            qo9 X = RecyclerView.X(V);
            if (X != null && !X.r() && (i4 = X.c) >= i && i4 < i5) {
                X.a(2);
                if (obj == null) {
                    X.a(1024);
                } else if ((X.l & 1024) == 0) {
                    if (X.m == null) {
                        ArrayList arrayList = new ArrayList();
                        X.m = arrayList;
                        X.n = DesugarCollections.unmodifiableList(arrayList);
                    }
                    X.m.add(obj);
                }
                ((co9) V.getLayoutParams()).c = true;
            }
        }
        ul2 ul2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) ul2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            qo9 qo9Var = (qo9) arrayList2.get(size);
            if (qo9Var != null && (i3 = qo9Var.c) >= i && i3 < i5) {
                qo9Var.a(2);
                ul2Var.g(size);
            }
        }
        recyclerView.C0 = true;
    }

    @Override // ov9
    public final hod E0() {
        py9 py9Var = ((dw9) this.b).W;
        if (py9Var == null) {
            return null;
        }
        return py9Var.a.getTextSelectionHelper();
    }

    public final void F(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int W = recyclerView.e.W();
        for (int i3 = 0; i3 < W; i3++) {
            qo9 X = RecyclerView.X(recyclerView.e.V(i3));
            if (X != null && !X.r() && X.c >= i) {
                X.n(i2, false);
                recyclerView.y0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            qo9 qo9Var = (qo9) arrayList.get(i4);
            if (qo9Var != null && qo9Var.c >= i) {
                qo9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.B0 = true;
    }

    @Override // jn2
    public final boolean G(float f, float f2) {
        l0a l0aVar = (l0a) this.b;
        k0a j0 = l0aVar.j0(f, f2);
        if (j0 == null || j0.b) {
            j0 = null;
        }
        l0aVar.g0 = j0;
        return j0 != null;
    }

    public final void H(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int W = recyclerView.e.W();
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
        for (int i11 = 0; i11 < W; i11++) {
            qo9 X = RecyclerView.X(recyclerView.e.V(i11));
            if (X != null && (i9 = X.c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    X.n(i2 - i, false);
                } else {
                    X.n(i5, false);
                }
                recyclerView.y0.f = true;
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
            qo9 qo9Var = (qo9) arrayList.get(i12);
            if (qo9Var != null && (i8 = qo9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    qo9Var.n(i2 - i, false);
                } else {
                    qo9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.B0 = true;
    }

    @Override // jn2
    public final boolean I(View view, float f, float f2) {
        l0a l0aVar = (l0a) this.b;
        if (l0aVar.g0 == null) {
            return false;
        }
        k0a j0 = l0aVar.j0(f, f2);
        k0a k0aVar = l0aVar.g0;
        if (j0 != k0aVar) {
            return false;
        }
        n1a n1aVar = l0aVar.a;
        of2 of2Var = n1aVar.F;
        if (of2Var == null) {
            return true;
        }
        of2Var.k0(n1aVar.E, k0aVar.c);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L(int i) {
        TLRPC.TL_exportedNoPaidMessagesToken c;
        mg9 mg9Var = ((ig9) this.b).e;
        if (mg9Var == null || mg9Var.d == i) {
            return;
        }
        byte b = i;
        b = i;
        if (mg9Var.c.d && i == 2) {
            b = 1;
        }
        mg9Var.d = b;
        mg9Var.f().edit().putBoolean("qrNoPaidPermanent", mg9Var.d == 2).apply();
        byte b2 = mg9Var.d;
        if (b2 == 0) {
            if (mg9Var.n != 0) {
                ConnectionsManager.getInstance(mg9Var.a).cancelRequest(mg9Var.n, true);
                mg9Var.n = 0;
                return;
            }
            return;
        }
        if (b2 == 2 && (c = mg9Var.c()) != null) {
            mg9Var.f = c;
            mg9Var.b.setFreeLink(mg9Var.d(c));
        }
        mg9Var.n(false, mg9Var.d == 1);
    }

    @Override // vt8
    public final void M(hh7 hh7Var) {
        switch (this.a) {
            case 0:
                ((xub) ((fm8) this.b).u1).f(false);
                break;
            default:
                e99 e99Var = ((ProfileActivity) this.b).q0;
                if (e99Var != null && e99Var.a) {
                    e99Var.O.f(true, 0.0f);
                    e99Var.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // ov9
    public final void M0(CharSequence charSequence) {
        py9 py9Var = ((dw9) this.b).W;
        if (py9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        py9Var.a.D4(charSequence.toString());
    }

    @Override // rz5
    public final void N(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // s83
    public final void O() {
        ao8 ao8Var = ((bo8) this.b).a;
        if (ao8Var != null) {
            ((mq8) ao8Var).a.i0.invalidate();
        }
    }

    @Override // jn2
    public final boolean Q() {
        return true;
    }

    @Override // ov9
    public final god X0() {
        return (dw9) this.b;
    }

    @Override // s83
    public final void Y(boolean z) {
        ((bo8) this.b).c.setAspectLock(z);
    }

    @Override // ap8
    public final void a() {
        jp8 jp8Var = (jp8) this.b;
        jp8Var.a.k0();
        jp8Var.b.k0();
    }

    public final int b(int[] iArr, int i) {
        int[] iArr2;
        int b;
        e45 e45Var;
        int b2;
        short s;
        int[] iArr3;
        int i2;
        int length = iArr.length;
        d45 d45Var = (d45) this.b;
        short s2 = d45Var.e;
        e45 e45Var2 = d45Var.c;
        boolean z = d45Var.g;
        short s3 = d45Var.e;
        if (length >= s2) {
            throw new wo9("Received data length exceeds field maximum");
        }
        if (i < 0 || i > iArr.length) {
            throw new wo9("Invalid number of error correction codewords");
        }
        int i3 = 0;
        for (int i4 : iArr) {
            if (i4 < 0 || i4 >= s3) {
                throw new wo9("Invalid codeword value");
            }
        }
        int i5 = s3 - 1;
        int i6 = (z ? 1 : 0) % i5;
        if (i6 < 0) {
            i6 += i5;
        }
        int[] iArr4 = null;
        for (int i7 = 0; i7 < i; i7++) {
            int b3 = d45Var.b(iArr, i6);
            if (b3 != 0) {
                if (iArr4 == null) {
                    iArr4 = new int[i];
                }
                iArr4[(i - 1) - i7] = b3;
            }
            i6++;
            if (i6 == i5) {
                i6 = 0;
            }
        }
        if (iArr4 == null) {
            return 0;
        }
        e45 e45Var3 = new e45(d45Var, iArr4);
        int i8 = 1;
        e45 a = d45Var.a(i, 1);
        if (a.c() < e45Var3.c()) {
            le8.d();
            return 0;
        }
        e45 e45Var4 = d45Var.d;
        e45 e45Var5 = e45Var2;
        while (!e45Var3.d() && (e45Var3.c() << i8) >= i) {
            if (e45Var3.d()) {
                throw new wo9("r_{i-1} was zero");
            }
            int c = d45Var.c(e45Var3.b(e45Var3.c()));
            e45 e45Var6 = e45Var2;
            while (a.c() >= e45Var3.c() && !a.d()) {
                int c2 = a.c() - e45Var3.c();
                int e = d45Var.e(a.b(a.c()), c);
                e45Var6 = e45Var6.a(d45Var.a(c2, e));
                a = a.a(e45Var3.g(c2, e));
                i8 = i8;
            }
            int i9 = i8;
            e45 a2 = e45Var6.f(e45Var4).a(e45Var5);
            if (!a.d() && a.c() >= e45Var3.c()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + a + ", rLast: " + e45Var3);
            }
            e45 e45Var7 = a;
            a = e45Var3;
            e45Var3 = e45Var7;
            e45Var5 = e45Var4;
            e45Var4 = a2;
            i8 = i9;
        }
        int i10 = i8;
        int b4 = e45Var4.b(0);
        if (b4 == 0) {
            throw new wo9("sigmaTilde(0) was zero");
        }
        int c3 = d45Var.c(b4);
        e45 e2 = e45Var4.e(c3);
        e45 e3 = e45Var3.e(c3);
        if (e3.d() || e3.c() >= e2.c()) {
            throw new wo9("Error evaluator degree is not less than error locator degree");
        }
        e45[] e45VarArr = new e45[2];
        e45VarArr[0] = e2;
        e45VarArr[i10] = e3;
        e45 e45Var8 = e45VarArr[0];
        e45 e45Var9 = e45VarArr[i10];
        int c4 = e45Var8.c();
        if (c4 == i10) {
            iArr2 = new int[]{e45Var8.b(i10)};
        } else {
            int[] iArr5 = new int[c4];
            int i11 = 0;
            for (int i12 = 1; i12 < s3 && i11 < c4; i12++) {
                if (i12 == 0) {
                    b = e45Var8.b(0);
                } else {
                    d45 d45Var2 = e45Var8.a;
                    b = d45Var2.b(e45Var8.b, d45Var2.d(i12));
                }
                if (b == 0) {
                    iArr5[i11] = d45Var.c(i12);
                    i11++;
                }
            }
            if (i11 != c4) {
                throw new wo9("Error locator degree does not match number of roots");
            }
            iArr2 = iArr5;
        }
        int length2 = iArr2.length;
        int[] iArr6 = new int[length2];
        for (int i13 = 0; i13 < iArr2.length; i13++) {
            int length3 = (iArr.length - 1) - d45Var.d(iArr2[i13]);
            if (length3 < 0) {
                throw new wo9("Bad error location");
            }
            iArr6[i13] = length3;
        }
        int length4 = iArr2.length;
        int[] iArr7 = new int[length4];
        int i14 = s3 - 1;
        int i15 = (z ? 1 : 0) % i14;
        if (i15 < 0) {
            i15 += i14;
        }
        int i16 = 0;
        while (i16 < length4) {
            int c5 = d45Var.c(iArr2[i16]);
            int d = d45Var.d(c5);
            int i17 = 1;
            while (i3 < length4) {
                if (i16 != i3) {
                    i17 = d45Var.e(i17, d45Var.f(iArr2[i3], d) ^ 1);
                }
                i3++;
            }
            if (c5 == 0) {
                b2 = e45Var9.b(0);
                e45Var = e45Var9;
            } else {
                d45 d45Var3 = e45Var9.a;
                e45Var = e45Var9;
                b2 = d45Var3.b(e45Var9.b, d45Var3.d(c5));
            }
            int e4 = d45Var.e(b2, d45Var.c(i17));
            iArr7[i16] = e4;
            if (i15 != 0) {
                if (i15 == 1) {
                    s = s3;
                    iArr3 = iArr6;
                } else {
                    s = s3;
                    iArr3 = iArr6;
                    int i18 = (int) ((d * i15) % i14);
                    int[] iArr8 = d45Var.a;
                    if (i18 < 0 || i18 >= iArr8.length) {
                        int i19 = s - 1;
                        int i20 = i18 % i19;
                        if (i20 < 0) {
                            i20 += i19;
                        }
                        i2 = iArr8[i20];
                    } else {
                        i2 = iArr8[i18];
                    }
                    c5 = i2;
                }
                iArr7[i16] = d45Var.e(e4, c5);
            } else {
                s = s3;
                iArr3 = iArr6;
            }
            i16++;
            s3 = s;
            iArr6 = iArr3;
            i3 = 0;
            e45Var9 = e45Var;
        }
        int[] iArr9 = iArr6;
        for (int i21 = 0; i21 < length2; i21++) {
            int i22 = iArr9[i21];
            iArr[i22] = iArr[i22] ^ iArr7[i21];
        }
        return iArr2.length;
    }

    @Override // ov9
    public final jn0 b1() {
        return ((dw9) this.b).a;
    }

    @Override // ov9
    public final boolean c1() {
        py9 py9Var = ((dw9) this.b).W;
        return py9Var != null && py9Var.a.e5();
    }

    @Override // s41
    public final void d(t41 t41Var, d41 d41Var, lu0 lu0Var, g82 g82Var) {
        ((rt8) this.b).g(true, d41Var, lu0Var, g82Var);
    }

    @Override // ov9, iw9
    public final void e(jw9 jw9Var) {
        py9 py9Var = ((dw9) this.b).W;
        if (py9Var != null) {
            uy9 uy9Var = py9Var.a;
            uy9Var.r4(jw9Var);
            uy9Var.s3.Y(jw9Var, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // bv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(cv4 cv4Var, o13 o13Var) {
        f2 f2Var;
        int i;
        z8a z8aVar;
        if (o13Var instanceof f2) {
            f2Var = (f2) o13Var;
            int i2 = f2Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                f2Var.d = i2 - TLObject.FLAG_31;
                Object obj = f2Var.b;
                i = f2Var.d;
                fce fceVar = fce.a;
                if (i != 0) {
                    c4h.b(obj);
                    z8a z8aVar2 = new z8a(cv4Var, f2Var.getContext());
                    try {
                        f2Var.a = z8aVar2;
                        f2Var.d = 1;
                        try {
                            Object invoke = ((j15) this.b).invoke(z8aVar2, f2Var);
                            k23 k23Var = k23.a;
                            if (invoke != k23Var) {
                                invoke = fceVar;
                            }
                            if (invoke == k23Var) {
                                return k23Var;
                            }
                            z8aVar = z8aVar2;
                        } catch (Throwable th) {
                            th = th;
                            z8aVar = z8aVar2;
                            z8aVar.releaseIntercepted();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    if (i != 1) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z8aVar = f2Var.a;
                    try {
                        c4h.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        z8aVar.releaseIntercepted();
                        throw th;
                    }
                }
                z8aVar.releaseIntercepted();
                return fceVar;
            }
        }
        f2Var = new f2(this, o13Var);
        Object obj2 = f2Var.b;
        i = f2Var.d;
        fce fceVar2 = fce.a;
        if (i != 0) {
        }
        z8aVar.releaseIntercepted();
        return fceVar2;
    }

    @Override // ov9
    public final void f2() {
        py9 py9Var = ((dw9) this.b).W;
        if (py9Var != null) {
            py9Var.a.f4();
        }
    }

    @Override // hea
    public final void finish() {
        Point point = an.q;
        if (point.x > point.y) {
            ((d2e) this.b).z0.finishPreviewFragment();
        }
    }

    @Override // jn2
    public final void g(float f, float f2) {
        l0a l0aVar = (l0a) this.b;
        k0a j0 = l0aVar.j0(f, f2);
        k0a k0aVar = l0aVar.g0;
        if (j0 != k0aVar) {
            k0aVar = null;
        }
        l0aVar.m0(k0aVar);
    }

    @Override // vfa
    public final int g0() {
        g5b g5bVar = ((h5b) this.b).r;
        if (g5bVar == null) {
            return 0;
        }
        return g5bVar.c != null ? (r0.length - 1) * g5bVar.d : g5bVar.a() - g5bVar.b();
    }

    @Override // jd9
    public final Object get() {
        return new era((ora) ((id9) this.b).get());
    }

    @Override // vfa
    public final CharSequence getContentDescription() {
        yfe yfeVar;
        h5b h5bVar = (h5b) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(h5bVar.s)) {
                sb.append(h5bVar.s);
            }
            g5b g5bVar = h5bVar.r;
            if (g5bVar != null && (yfeVar = g5bVar.e) != null) {
                CharSequence charSequence = (CharSequence) yfeVar.h(0, Integer.valueOf(h5bVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) h5bVar.r.e.h(-1, Integer.valueOf(h5bVar.r.b()));
                CharSequence charSequence3 = (CharSequence) h5bVar.r.e.h(1, Integer.valueOf(h5bVar.r.a()));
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
            lk4.g(th, true);
            return h5bVar.s;
        }
    }

    @Override // jn2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // ap8
    public final void i(String str) {
        ((jp8) this.b).u0(str);
    }

    @Override // iie
    public final void invalidate() {
        ((PhotoViewer) this.b).i0.invalidate();
    }

    public final synchronized void j() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override // vt8
    public final void k(hh7 hh7Var) {
        switch (this.a) {
            case 0:
                ((xub) ((fm8) this.b).u1).f(true);
                break;
            default:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                profileActivity.a.P0(true);
                b69 b69Var = profileActivity.R;
                if (b69Var != null && b69Var.getCurrentListView() != null) {
                    profileActivity.R.getCurrentListView().P0(true);
                }
                profileActivity.g1.setBackgroundColor(fr2.f(0.1f, profileActivity.l2(profileActivity.h5.f), fqd.u0(fqd.U6, profileActivity.D0)));
                break;
        }
    }

    @Override // hea
    public final void l(float f) {
        Point point = an.q;
        if (point.x > point.y) {
            ((d2e) this.b).z0.movePreviewFragment(f);
        }
    }

    @Override // s41
    public final void m(t41 t41Var, d41 d41Var, e41 e41Var, ey eyVar) {
        ((rt8) this.b).g(false, d41Var, e41Var, eyVar);
    }

    @Override // ov9
    public final void m1(int i, int i2) {
        jx9 jx9Var;
        py9 py9Var = ((dw9) this.b).W;
        if (py9Var == null || (jx9Var = py9Var.a.U3) == null) {
            return;
        }
        jx9Var.f(i, i2);
    }

    @Override // vfa
    public final void o(boolean z, float f) {
        int round;
        h5b h5bVar = (h5b) this.b;
        g5b g5bVar = h5bVar.r;
        if (g5bVar == null || h5bVar.n == null) {
            return;
        }
        if (g5bVar.c != null) {
            double length = f * (r0.length - 1);
            int j = Utilities.j((int) Math.floor(length), h5bVar.r.c.length - 1, 0);
            int j2 = Utilities.j((int) Math.ceil(length), h5bVar.r.c.length - 1, 0);
            int[] iArr = h5bVar.r.c;
            round = Math.round(an.Y1(Math.round(((float) (length - Math.floor(length))) * h5bVar.r.d) / h5bVar.r.d, iArr[j], iArr[j2]));
        } else {
            round = Math.round(((h5bVar.r.a() - h5bVar.r.b()) * f) + g5bVar.b());
        }
        int i = h5bVar.h;
        if (i != Integer.MIN_VALUE) {
            round = Math.max(round, i);
        }
        int i2 = h5bVar.f;
        if (i2 != round) {
            if (h5bVar.c(i2) != h5bVar.c(round)) {
                an.c4(h5bVar.e);
            }
            h5bVar.f = round;
            h5bVar.e(round, true);
            ege egeVar = h5bVar.n;
            if (egeVar != null) {
                egeVar.a(Integer.valueOf(h5bVar.f));
            }
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        sd1 sd1Var = (sd1) this.b;
        Exception exception = task.getException();
        if (exception != null) {
            sd1Var.resumeWith(new pu9(exception));
        } else if (task.isCanceled()) {
            sd1Var.m(null);
        } else {
            sd1Var.resumeWith(task.getResult());
        }
    }

    @Override // i45
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((atd) this.b).c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        return true;
    }

    @Override // i45
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        atd atdVar = (atd) this.b;
        Scroller scroller = atdVar.c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        atdVar.c.fling((int) atdVar.c2, 0, Math.round(-f), Math.round(f2), 0, (int) atdVar.b2, 0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        atdVar.C0.postInvalidate();
        return true;
    }

    @Override // i45
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        atd atdVar = (atd) this.b;
        Scroller scroller = atdVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        atdVar.c2 = Utilities.i(atdVar.c2 + f, atdVar.b2, 0.0f);
        atdVar.f1();
        atdVar.C0.invalidate();
        return true;
    }

    @Override // i45
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // ake
    public final void onStateChanged(boolean z, int i) {
        n29 n29Var = (n29) this.b;
        cke ckeVar = n29Var.y;
        if (ckeVar == null) {
            return;
        }
        boolean c0 = ckeVar.c0();
        m29 m29Var = n29Var.Q;
        if (c0) {
            an.h3(m29Var);
        } else {
            an.r(m29Var);
        }
    }

    @Override // ake
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // ake
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        l6a l6aVar = ((n29) this.b).x;
        if (l6aVar != null) {
            float f2 = i / i2;
            if (Math.abs(l6aVar.D0 - f2) >= 1.0E-4f) {
                l6aVar.D0 = f2;
                l6aVar.requestLayout();
            }
        }
    }

    @Override // jn2
    public final void p(float f, float f2) {
        n1a n1aVar;
        of2 of2Var;
        l0a l0aVar = (l0a) this.b;
        k0a k0aVar = l0aVar.g0;
        if (k0aVar == null || (of2Var = (n1aVar = l0aVar.a).F) == null) {
            return;
        }
        of2Var.H0(n1aVar.E, k0aVar.c);
    }

    @Override // jn2
    public final boolean q() {
        return true;
    }

    @Override // ov9
    public final void s() {
        dw9 dw9Var = (dw9) this.b;
        py9 py9Var = dw9Var.W;
        if (py9Var != null) {
            py9Var.a.c4(dw9Var.a);
        }
    }

    @Override // jn2
    public final void u() {
        l0a l0aVar = (l0a) this.b;
        l0aVar.m0(l0aVar.g0);
    }

    @Override // rz5
    public final void v(ImageReceiver imageReceiver) {
        switch (this.a) {
            case 8:
                i99 i99Var = ((l99) this.b).h.K0;
                if (i99Var != null) {
                    i99Var.d();
                    break;
                }
                break;
        }
    }

    @Override // s83
    public final void v0(boolean z) {
        ao8 ao8Var = ((bo8) this.b).a;
        if (ao8Var != null) {
            ((mq8) ao8Var).b(z);
        }
    }

    @Override // jn2
    public final void w() {
        l0a l0aVar = (l0a) this.b;
        l0aVar.m0(null);
        l0aVar.g0 = null;
    }

    @Override // rz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        qi9 x;
        switch (this.a) {
            case 8:
                break;
            default:
                boolean[] zArr = (boolean[]) this.b;
                if (z && (x = imageReceiver.x()) != null) {
                    byte b = 0;
                    if (!zArr[0]) {
                        x.J(0, false, false);
                        an.h3(new h55(x, b));
                        zArr[0] = true;
                        break;
                    }
                }
                break;
        }
    }

    @Override // vt8
    public final TextureView z() {
        byte b = this.a;
        return null;
    }

    @Override // ake
    public final void onRenderedFirstFrame() {
    }

    @Override // i45
    public final void A() {
    }

    @Override // vfa
    public final void x() {
    }

    private final void J(ImageReceiver imageReceiver) {
    }

    @Override // i45
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // ake
    public final void onRenderedFirstFrame(nl nlVar) {
    }

    @Override // ake
    public final void onSeekFinished(nl nlVar) {
    }

    @Override // ake
    public final void onSeekStarted(nl nlVar) {
    }

    @Override // ake
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    private final void B(int i, Drawable drawable) {
    }

    private final void t(int i, Drawable drawable) {
    }

    @Override // ake
    public final void onError(cke ckeVar, Exception exc) {
    }

    @Override // jn2
    public final void K(View view, float f, float f2) {
    }

    @Override // jn2
    public final void c(View view, float f, float f2) {
    }

    @Override // jn2
    public final void h(View view, float f, float f2) {
    }

    public /* synthetic */ zk8(jc5 jc5Var) {
        this.a = (byte) 10;
        this.b = (npf) jc5Var.b;
    }

    public /* synthetic */ zk8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ zk8(byte b) {
        this.a = b;
    }

    public zk8(ArrayList arrayList) {
        this.a = (byte) 23;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }

    private final void r(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
