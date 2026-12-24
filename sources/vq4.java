// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.google.firebase.messaging.FirebaseMessaging;
import j$.util.Objects;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vq4 implements kc3, eq8, vf4 {
    public static final uq4 e = new uq4();
    public static vq4 f;
    public boolean a;
    public Object b;
    public Object c;
    public Object d;

    public vq4(View view) {
        nm[] nmVarArr = {new nm(), new nm(), new nm()};
        this.b = nmVarArr;
        this.c = new ArrayList();
        AnimatorSet animatorSet = new AnimatorSet();
        this.d = animatorSet;
        animatorSet.playTogether(k(nmVarArr[0], 0, j38.d4, 0, j38.W4), k(nmVarArr[1], 0, j38.d4, j38.f2, j38.W4), k(nmVarArr[2], 0, j38.d4, j38.W4, j38.W4), k(nmVarArr[0], j38.d4, 0, 1000, 400), k(nmVarArr[1], j38.d4, 0, 1000, 400), k(nmVarArr[2], j38.d4, 0, 1000, 400));
        animatorSet.addListener(new k8(this, view));
    }

    public static double H(tq4 tq4Var, tq4 tq4Var2) {
        double d = tq4Var.a - tq4Var2.a;
        double d2 = tq4Var.b - tq4Var2.b;
        return (d2 * d2) + (d * d);
    }

    public static void a(bu7[][][] bu7VarArr, int i, bu7 bu7Var) {
        bu7[] bu7VarArr2 = bu7VarArr[i + bu7Var.d][bu7Var.c];
        lu7 lu7Var = bu7Var.a;
        int ordinal = lu7Var.ordinal();
        char c = 2;
        if (ordinal != 1) {
            if (ordinal == 2) {
                c = 1;
            } else if (ordinal == 4) {
                c = 3;
            } else {
                if (ordinal != 6) {
                    jr4.g(lu7Var, "Illegal mode ");
                    return;
                }
                c = 0;
            }
        }
        bu7 bu7Var2 = bu7VarArr2[c];
        if (bu7Var2 == null || bu7Var2.f > bu7Var.f) {
            bu7VarArr2[c] = bu7Var;
        }
    }

    public static boolean g(lu7 lu7Var, char c) {
        int ordinal = lu7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                if ((c < '`' ? ma4.a[c] : -1) == -1) {
                    return false;
                }
            } else if (ordinal != 4) {
                if (ordinal == 6) {
                    return ma4.c(String.valueOf(c));
                }
                return false;
            }
        } else if (c < '0' || c > '9') {
            return false;
        }
        return true;
    }

    public static boolean h(se0 se0Var) {
        return (se0Var.a == null && se0Var.b == null) ? false : true;
    }

    public static float i(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static boolean p(int[] iArr) {
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i < 5) {
                int i3 = iArr[i];
                if (i3 == 0) {
                    break;
                }
                i2 += i3;
                i++;
            } else if (i2 >= 7) {
                float f2 = i2 / 7.0f;
                float f3 = f2 / 2.0f;
                if (Math.abs(f2 - iArr[0]) >= f3 || Math.abs(f2 - iArr[1]) >= f3 || Math.abs((f2 * 3.0f) - iArr[2]) >= 3.0f * f3 || Math.abs(f2 - iArr[3]) >= f3 || Math.abs(f2 - iArr[4]) >= f3) {
                    break;
                }
                return true;
            }
        }
        return false;
    }

    public static vq4 q() {
        vq4 vq4Var = f;
        if (vq4Var != null) {
            return vq4Var;
        }
        vq4 vq4Var2 = new vq4();
        f = vq4Var2;
        return vq4Var2;
    }

    public static vzc t(int i) {
        int F = j19.F(i);
        return F != 0 ? F != 1 ? vzc.c(40) : vzc.c(26) : vzc.c(9);
    }

    public final vzc A() {
        vzc vzcVar = (vzc) this.c;
        if (vzcVar != null) {
            return vzcVar;
        }
        int i = ((mm0) this.b).b;
        int i2 = (i - 17) / 4;
        if (i2 <= 6) {
            return vzc.c(i2);
        }
        int i3 = i - 11;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 5; i6 >= 0; i6--) {
            for (int i7 = i - 9; i7 >= i3; i7--) {
                i5 = j(i7, i6, i5);
            }
        }
        vzc b = vzc.b(i5);
        if (b != null && (b.a << 2) + 17 == i) {
            this.c = b;
            return b;
        }
        for (int i8 = 5; i8 >= 0; i8--) {
            for (int i9 = i - 9; i9 >= i3; i9--) {
                i4 = j(i8, i9, i4);
            }
        }
        vzc b2 = vzc.b(i4);
        if (b2 == null || (b2.a << 2) + 17 != i) {
            throw jx4.a();
        }
        this.c = b2;
        return b2;
    }

    @Override // vf4
    public final void A1(iha ihaVar) {
        ((vf4) this.b).A1(ihaVar);
    }

    public final void B() {
        if (((kx4) this.d) != null) {
            int i = j19.G(8)[((kx4) this.d).b];
            mm0 mm0Var = (mm0) this.b;
            int i2 = mm0Var.b;
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = 0; i4 < i2; i4++) {
                    if (ax2.a(i, i3, i4)) {
                        mm0Var.a(i4, i3);
                    }
                }
            }
        }
    }

    public final void C(View view) {
        ArrayList arrayList = (ArrayList) this.c;
        arrayList.remove(view);
        if (arrayList.isEmpty()) {
            ((AnimatorSet) this.d).cancel();
        }
    }

    public final void D() {
        if (this.a) {
            ((h1c) this.d).f(new h00(this, (byte) 4));
            this.a = false;
        }
    }

    public final boolean E(String str, String str2) {
        synchronized (this) {
            if (!((wa6) ((AtomicMarkableReference) this.b).getReference()).c(str, str2)) {
                return false;
            }
            AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) this.b;
            atomicMarkableReference.set((wa6) atomicMarkableReference.getReference(), true);
            bpc bpcVar = new bpc(this, (byte) 10);
            AtomicReference atomicReference = (AtomicReference) this.c;
            while (!atomicReference.compareAndSet(null, bpcVar)) {
                if (atomicReference.get() != null) {
                    return true;
                }
            }
            ((g53) ((bb7) ((am4) this.d).c).c).a(bpcVar);
            return true;
        }
    }

    public final void F(boolean z) {
        if (((boolean[]) this.c)[0]) {
            return;
        }
        vad vadVar = (vad) ((tz) this.d).d;
        vadVar.N3 = z;
        vadVar.invalidate();
    }

    public final void G(ViewGroup viewGroup, h8c h8cVar, se0 se0Var, qe0 qe0Var) {
        Objects.requireNonNull(viewGroup);
        Context context = viewGroup.getContext();
        if (((ViewGroup) this.b) != viewGroup) {
            if (this.a) {
                ne0 ne0Var = (ne0) this.d;
                int i = xe0.J;
                ne0Var.b(false);
            }
            this.b = viewGroup;
            this.c = (WindowManager) context.getSystemService(WindowManager.class);
            ne0 ne0Var2 = new ne0(this, context, h8cVar, qe0Var);
            this.d = ne0Var2;
            l0 l0Var = new l0(this, (byte) 29);
            WeakHashMap weakHashMap = m4d.a;
            e4d.i(ne0Var2, l0Var);
        }
        ((ne0) this.d).a(se0Var);
        if (this.a) {
            return;
        }
        if (((ne0) this.d).getParent() != null) {
            ((WindowManager) this.c).removeView((ne0) this.d);
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 1000, 0, -3);
        layoutParams.softInputMode = 16;
        layoutParams.flags |= -1945959040;
        cn.m(layoutParams);
        cn.w3((WindowManager) this.c, (ne0) this.d, layoutParams);
        ((WindowManager) this.c).addView((ne0) this.d, layoutParams);
        viewGroup.requestDisallowInterceptTouchEvent(true);
        this.a = true;
    }

    public final void J(Runnable runnable, Executor executor) {
        synchronized (this.b) {
            if (this.a) {
                ((ArrayDeque) this.c).add(new s8g(runnable, executor));
            } else {
                this.a = true;
                N(runnable, executor);
            }
        }
    }

    public final void K(SpannableString spannableString, int i) {
        nm[] nmVarArr = (nm[]) this.b;
        int i2 = i + 1;
        spannableString.setSpan(nmVarArr[0], i, i2, 0);
        int i3 = i + 2;
        spannableString.setSpan(nmVarArr[1], i2, i3, 0);
        spannableString.setSpan(nmVarArr[2], i3, i + 3, 0);
    }

    @Override // eq8
    public final void L(int i, boolean z, boolean z2) {
        ArrayList arrayList = (ArrayList) this.c;
        m06 m06Var = (m06) this.d;
        HashMap hashMap = (HashMap) this.b;
        if (hashMap.isEmpty() || m06Var.b == null || this.a || z) {
            return;
        }
        this.a = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            dqa dqaVar = new dqa();
            arrayList2.add(dqaVar);
            if (obj instanceof e27) {
                e27 e27Var = (e27) obj;
                String str = e27Var.h;
                if (str != null) {
                    dqaVar.c = str;
                } else {
                    dqaVar.l = e27Var;
                }
                dqaVar.k = e27Var.s;
                dqaVar.e = e27Var.c;
                CharSequence charSequence = e27Var.I;
                dqaVar.d = charSequence != null ? charSequence.toString() : null;
                dqaVar.i = e27Var.n;
                dqaVar.j = e27Var.r;
                dqaVar.h = e27Var.x;
            }
        }
        m06Var.e(arrayList2, false);
    }

    public final void M() {
        synchronized (this.b) {
            if (((ArrayDeque) this.c).isEmpty()) {
                this.a = false;
                return;
            }
            s8g s8gVar = (s8g) ((ArrayDeque) this.c).remove();
            N(s8gVar.b, s8gVar.a);
        }
    }

    public final void N(Runnable runnable, Executor executor) {
        try {
            executor.execute(new mee((Object) this, (Object) runnable, (byte) 22));
        } catch (RejectedExecutionException unused) {
            M();
        }
    }

    @Override // vf4
    public final void a0() {
        SparseArray sparseArray = (SparseArray) this.d;
        ((vf4) this.b).a0();
        if (this.a) {
            for (int i = 0; i < sparseArray.size(); i++) {
                ((bzb) sparseArray.valueAt(i)).i = true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(vzc vzcVar, bu7[][][] bu7VarArr, int i, bu7 bu7Var) {
        int i2;
        int i3;
        char charAt;
        lu7 lu7Var;
        char charAt2;
        lu7 lu7Var2;
        char charAt3;
        lu7 lu7Var3;
        int i4;
        String str = (String) this.b;
        tz3 tz3Var = (tz3) this.c;
        CharsetEncoder[] charsetEncoderArr = tz3Var.a;
        int length = charsetEncoderArr.length;
        int i5 = tz3Var.b;
        if (i5 >= 0) {
            if (charsetEncoderArr[i5].canEncode(String.valueOf(str.charAt(i)))) {
                length = i5 + 1;
                i2 = length;
                for (i3 = i5; i3 < i2; i3++) {
                    if (charsetEncoderArr[i3].canEncode(String.valueOf(str.charAt(i)))) {
                        a(bu7VarArr, i, new bu7(this, lu7.h, i, i3, 1, bu7Var, vzcVar));
                    }
                }
                charAt = str.charAt(i);
                lu7Var = lu7.r;
                if (g(lu7Var, charAt)) {
                    a(bu7VarArr, i, new bu7(this, lu7Var, i, 0, 1, bu7Var, vzcVar));
                }
                int length2 = str.length();
                charAt2 = str.charAt(i);
                lu7Var2 = lu7.e;
                int i6 = 2;
                if (g(lu7Var2, charAt2)) {
                    int i7 = i + 1;
                    a(bu7VarArr, i, new bu7(this, lu7Var2, i, 0, (i7 >= length2 || !g(lu7Var2, str.charAt(i7))) ? 1 : 2, bu7Var, vzcVar));
                }
                charAt3 = str.charAt(i);
                lu7Var3 = lu7.d;
                if (g(lu7Var3, charAt3)) {
                    return;
                }
                int i8 = i + 1;
                if (i8 >= length2 || !g(lu7Var3, str.charAt(i8))) {
                    i4 = 1;
                } else {
                    int i9 = i + 2;
                    if (i9 < length2 && g(lu7Var3, str.charAt(i9))) {
                        i6 = 3;
                    }
                    i4 = i6;
                }
                a(bu7VarArr, i, new bu7(this, lu7Var3, i, 0, i4, bu7Var, vzcVar));
                return;
            }
        }
        i5 = 0;
        i2 = length;
        while (i3 < i2) {
        }
        charAt = str.charAt(i);
        lu7Var = lu7.r;
        if (g(lu7Var, charAt)) {
        }
        int length22 = str.length();
        charAt2 = str.charAt(i);
        lu7Var2 = lu7.e;
        int i62 = 2;
        if (g(lu7Var2, charAt2)) {
        }
        charAt3 = str.charAt(i);
        lu7Var3 = lu7.d;
        if (g(lu7Var3, charAt3)) {
        }
    }

    public final void c(View view) {
        ArrayList arrayList = (ArrayList) this.c;
        if (arrayList.isEmpty()) {
            ((AnimatorSet) this.d).start();
        }
        if (arrayList.contains(view)) {
            return;
        }
        arrayList.add(view);
    }

    @Override // kc3
    public final mc3 createDataSource() {
        jh3 jh3Var = new jh3((String) this.d, 8000, 8000, this.a, (ct4) this.b);
        snc sncVar = (snc) this.c;
        if (sncVar != null) {
            jh3Var.addTransferListener(sncVar);
        }
        return jh3Var;
    }

    public final void d(umd umdVar) {
        ArrayList arrayList = (ArrayList) r();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yf5 yf5Var = (yf5) obj;
            try {
                try {
                    cn.g3(new u27((Object) yf5Var.c, this.b, yf5Var.a, (Object) "websocket error: ".concat(zf5.b(umdVar)), (byte) 25));
                } catch (Throwable unused) {
                    yf5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void e() {
        ArrayList arrayList = (ArrayList) r();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yf5 yf5Var = (yf5) obj;
            try {
                try {
                    yf5Var.getClass();
                } catch (Throwable unused) {
                    yf5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    @Override // eq8
    public final boolean f() {
        return ((m06) this.d).b.f();
    }

    public final int j(int i, int i2, int i3) {
        boolean z = this.a;
        mm0 mm0Var = (mm0) this.b;
        int i4 = i3 << 1;
        return z ? mm0Var.b(i2, i) : mm0Var.b(i, i2) ? i4 | 1 : i4;
    }

    public final ValueAnimator k(nm nmVar, int i, int i2, int i3, int i4) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i, i2);
        ofInt.addUpdateListener(new gm(this, nmVar, (byte) 15));
        ofInt.setDuration(i4);
        ofInt.setStartDelay(i3);
        ofInt.setInterpolator(m93.f);
        return ofInt;
    }

    public final b73 l(vzc vzcVar) {
        int i;
        String str = (String) this.b;
        int length = str.length();
        CharsetEncoder[] charsetEncoderArr = ((tz3) this.c).a;
        bu7[][][] bu7VarArr = (bu7[][][]) Array.newInstance((Class<?>) bu7.class, length + 1, charsetEncoderArr.length, 4);
        b(vzcVar, bu7VarArr, 0, null);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < charsetEncoderArr.length; i3++) {
                for (int i4 = 0; i4 < 4; i4++) {
                    bu7 bu7Var = bu7VarArr[i2][i3][i4];
                    if (bu7Var != null && i2 < length) {
                        b(vzcVar, bu7VarArr, i2, bu7Var);
                    }
                }
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        int i7 = -1;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            for (int i9 = 0; i9 < 4; i9++) {
                bu7 bu7Var2 = bu7VarArr[length][i8][i9];
                if (bu7Var2 != null && (i = bu7Var2.f) < i6) {
                    i5 = i8;
                    i7 = i9;
                    i6 = i;
                }
            }
        }
        if (i5 >= 0) {
            return new b73(this, vzcVar, bu7VarArr[length][i5][i7]);
        }
        throw new p60(yz6.m("Internal error: failed to encode \"", str, "\""));
    }

    public final b67 m(UUID uuid, gd4 gd4Var) {
        String str = gd4Var.b;
        if (this.a || TextUtils.isEmpty(str)) {
            str = (String) this.c;
        }
        if (TextUtils.isEmpty(str)) {
            Map map = Collections.EMPTY_MAP;
            Uri uri = Uri.EMPTY;
            alf.l(uri, "The uri must be set.");
            throw new c67(new sc3(uri, 1, null, map, 0L, -1L, null, 0), uri, er9.h, 0L, new IllegalStateException("No license URL"));
        }
        HashMap hashMap = new HashMap();
        UUID uuid2 = r81.f;
        hashMap.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : r81.d.equals(uuid) ? "application/json" : "application/octet-stream");
        if (uuid2.equals(uuid)) {
            hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (((HashMap) this.d)) {
            hashMap.putAll((HashMap) this.d);
        }
        return h8f.a(((vq4) this.b).createDataSource(), str, gd4Var.a, hashMap);
    }

    @Override // vf4
    public final vmc n1(int i, int i2) {
        SparseArray sparseArray = (SparseArray) this.d;
        vf4 vf4Var = (vf4) this.b;
        if (i2 != 3 && i2 != 5) {
            this.a = true;
        }
        if (i2 != 3) {
            return vf4Var.n1(i, i2);
        }
        bzb bzbVar = (bzb) sparseArray.get(i);
        if (bzbVar != null) {
            return bzbVar;
        }
        bzb bzbVar2 = new bzb(vf4Var.n1(i, i2), (yyb) this.c);
        sparseArray.put(i, bzbVar2);
        return bzbVar2;
    }

    public final b67 o(hd4 hd4Var) {
        Charset charset = StandardCharsets.UTF_8;
        byte[][] bArr = {"{\"signedRequest\":\"".getBytes(charset), hd4Var.a, "\"}".getBytes(charset)};
        long j = 0;
        for (int i = 0; i < 3; i++) {
            j += bArr[i].length;
        }
        int i2 = (int) j;
        alf.d(j, "the total number of elements (%s) in the arrays must fit in an int", j == ((long) i2));
        byte[] bArr2 = new byte[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            byte[] bArr3 = bArr[i4];
            System.arraycopy(bArr3, 0, bArr2, i3, bArr3.length);
            i3 += bArr3.length;
        }
        mc3 createDataSource = ((vq4) this.b).createDataSource();
        String str = hd4Var.b;
        String zd7Var = zd7.i.toString();
        String valueOf = String.valueOf(i2);
        ime.a("Content-Length", valueOf);
        return h8f.a(createDataSource, str, bArr2, er9.j(2, new Object[]{"Content-Type", zd7Var, "Content-Length", valueOf}, null));
    }

    public final List r() {
        synchronized (((ArrayList) this.c)) {
            if (!this.a) {
                return (ArrayList) this.d;
            }
            ArrayList arrayList = new ArrayList(((ArrayList) this.c).size());
            ArrayList arrayList2 = (ArrayList) this.c;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                arrayList.add((yf5) obj);
            }
            this.d = arrayList;
            this.a = false;
            return arrayList;
        }
    }

    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v5 */
    public final boolean u(int i, int i2, int[] iArr) {
        float f2;
        char c;
        float f3;
        ?? r16;
        char c2;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList = (ArrayList) this.c;
        boolean z = false;
        char c3 = 2;
        char c4 = 3;
        int i6 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int i7 = (int) i(iArr, i2);
        int i8 = iArr[2];
        mm0 mm0Var = (mm0) this.b;
        int i9 = mm0Var.b;
        int i10 = mm0Var.a;
        int[] iArr2 = (int[]) this.d;
        Arrays.fill(iArr2, 0);
        int i11 = i;
        while (true) {
            f2 = Float.NaN;
            if (i11 < 0) {
                c = 2;
                break;
            }
            if (mm0Var.b(i7, i11)) {
                iArr2[2] = iArr2[2] + 1;
                i11--;
            } else {
                while (i11 >= 0 && !mm0Var.b(i7, i11)) {
                    c = c3;
                    int i12 = iArr2[1];
                    if (i12 > i8) {
                        break;
                    }
                    iArr2[1] = i12 + 1;
                    i11--;
                    c3 = c;
                }
                c = c3;
                if (i11 >= 0 && iArr2[1] <= i8) {
                    while (i11 >= 0 && mm0Var.b(i7, i11)) {
                        int i13 = iArr2[0];
                        if (i13 > i8) {
                            break;
                        }
                        iArr2[0] = i13 + 1;
                        i11--;
                    }
                    if (iArr2[0] <= i8) {
                        int i14 = i + 1;
                        while (i14 < i9 && mm0Var.b(i7, i14)) {
                            iArr2[c] = iArr2[c] + 1;
                            i14++;
                        }
                        if (i14 != i9) {
                            while (i14 < i9 && !mm0Var.b(i7, i14)) {
                                int i15 = iArr2[3];
                                if (i15 >= i8) {
                                    break;
                                }
                                iArr2[3] = i15 + 1;
                                i14++;
                            }
                            if (i14 != i9 && iArr2[3] < i8) {
                                while (i14 < i9 && mm0Var.b(i7, i14)) {
                                    int i16 = iArr2[4];
                                    if (i16 >= i8) {
                                        break;
                                    }
                                    iArr2[4] = i16 + 1;
                                    i14++;
                                }
                                int i17 = iArr2[4];
                                if (i17 < i8 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i17) - i6) * 5 < (i6 << 1) && p(iArr2)) {
                                    f3 = i(iArr2, i14);
                                }
                            }
                        }
                    }
                }
            }
        }
        f3 = Float.NaN;
        if (!Float.isNaN(f3)) {
            int i18 = (int) f3;
            int i19 = iArr[c];
            Arrays.fill(iArr2, 0);
            int i20 = i7;
            while (true) {
                if (i20 < 0) {
                    break;
                }
                if (mm0Var.b(i20, i18)) {
                    iArr2[c] = iArr2[c] + 1;
                    i20--;
                } else {
                    while (i20 >= 0 && !mm0Var.b(i20, i18)) {
                        int i21 = iArr2[1];
                        if (i21 > i19) {
                            break;
                        }
                        iArr2[1] = i21 + 1;
                        i20--;
                    }
                    if (i20 >= 0 && iArr2[1] <= i19) {
                        while (i20 >= 0 && mm0Var.b(i20, i18)) {
                            int i22 = iArr2[0];
                            if (i22 > i19) {
                                break;
                            }
                            iArr2[0] = i22 + 1;
                            i20--;
                        }
                        if (iArr2[0] <= i19) {
                            int i23 = i7 + 1;
                            while (i23 < i10 && mm0Var.b(i23, i18)) {
                                iArr2[c] = iArr2[c] + 1;
                                i23++;
                            }
                            if (i23 != i10) {
                                while (i23 < i10 && !mm0Var.b(i23, i18)) {
                                    int i24 = iArr2[3];
                                    if (i24 >= i19) {
                                        break;
                                    }
                                    iArr2[3] = i24 + 1;
                                    i23++;
                                }
                                if (i23 != i10 && iArr2[3] < i19) {
                                    while (i23 < i10 && mm0Var.b(i23, i18)) {
                                        int i25 = iArr2[4];
                                        if (i25 >= i19) {
                                            break;
                                        }
                                        iArr2[4] = i25 + 1;
                                        i23++;
                                    }
                                    int i26 = iArr2[4];
                                    if (i26 < i19 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i26) - i6) * 5 < i6 && p(iArr2)) {
                                        f2 = i(iArr2, i23);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            float f4 = f2;
            if (!Float.isNaN(f4)) {
                int i27 = (int) f4;
                Arrays.fill(iArr2, 0);
                int i28 = 0;
                while (i18 >= i28 && i27 >= i28) {
                    r16 = z;
                    if (!mm0Var.b(i27 - i28, i18 - i28)) {
                        break;
                    }
                    iArr2[c] = iArr2[c] + 1;
                    i28++;
                    z = r16 == true ? 1 : 0;
                }
                r16 = z;
                if (iArr2[c] == 0) {
                    return r16;
                }
                while (i18 >= i28 && i27 >= i28 && !mm0Var.b(i27 - i28, i18 - i28)) {
                    iArr2[1] = iArr2[1] + 1;
                    i28++;
                }
                if (iArr2[1] == 0) {
                    return r16;
                }
                while (i18 >= i28 && i27 >= i28 && mm0Var.b(i27 - i28, i18 - i28)) {
                    iArr2[r16] = iArr2[r16] + 1;
                    i28++;
                }
                if (iArr2[r16] == 0) {
                    return r16;
                }
                int i29 = mm0Var.b;
                int i30 = 1;
                while (true) {
                    int i31 = i18 + i30;
                    c2 = c4;
                    if (i31 >= i29 || (i5 = i27 + i30) >= i10 || !mm0Var.b(i5, i31)) {
                        break;
                    }
                    iArr2[c] = iArr2[c] + 1;
                    i30++;
                    c4 = c2;
                }
                while (true) {
                    int i32 = i18 + i30;
                    if (i32 >= i29 || (i4 = i27 + i30) >= i10 || mm0Var.b(i4, i32)) {
                        break;
                    }
                    iArr2[c2] = iArr2[c2] + 1;
                    i30++;
                }
                if (iArr2[c2] == 0) {
                    return r16;
                }
                while (true) {
                    int i33 = i18 + i30;
                    if (i33 >= i29 || (i3 = i27 + i30) >= i10 || !mm0Var.b(i3, i33)) {
                        break;
                    }
                    iArr2[4] = iArr2[4] + 1;
                    i30++;
                }
                if (iArr2[4] == 0) {
                    return r16;
                }
                int i34 = r16;
                int i35 = i34;
                while (i34 < 5) {
                    int i36 = iArr2[i34];
                    if (i36 == 0) {
                        return r16;
                    }
                    i35 += i36;
                    i34++;
                }
                if (i35 < 7) {
                    return r16;
                }
                float f5 = i35 / 7.0f;
                float f6 = f5 / 1.333f;
                if (Math.abs(f5 - iArr2[r16]) >= f6 || Math.abs(f5 - iArr2[1]) >= f6 || Math.abs((f5 * 3.0f) - iArr2[c]) >= 3.0f * f6 || Math.abs(f5 - iArr2[c2]) >= f6 || Math.abs(f5 - iArr2[4]) >= f6) {
                    return r16;
                }
                float f7 = i6 / 7.0f;
                for (int i37 = r16; i37 < arrayList.size(); i37++) {
                    tq4 tq4Var = (tq4) arrayList.get(i37);
                    float f8 = tq4Var.c;
                    float f9 = tq4Var.a;
                    float f10 = tq4Var.b;
                    if (Math.abs(f3 - f10) <= f7 && Math.abs(f4 - f9) <= f7) {
                        float abs = Math.abs(f7 - f8);
                        if (abs <= 1.0f || abs <= f8) {
                            int i38 = tq4Var.d;
                            int i39 = i38 + 1;
                            float f11 = i38;
                            float f12 = (f9 * f11) + f4;
                            float f13 = i39;
                            arrayList.set(i37, new tq4(f12 / f13, y50.A(f11, f10, f3, f13), y50.A(f11, tq4Var.c, f7, f13), i39));
                            return true;
                        }
                    }
                }
                arrayList.add(new tq4(f4, f3, f7, 1));
                return true;
            }
        }
        return false;
    }

    public final boolean v() {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        int size2 = arrayList.size();
        float f2 = 0.0f;
        int i = 0;
        int i2 = 0;
        float f3 = 0.0f;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            tq4 tq4Var = (tq4) obj;
            if (tq4Var.d >= 2) {
                i++;
                f3 += tq4Var.c;
            }
        }
        if (i >= 3) {
            float f4 = f3 / size;
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList.get(i3);
                i3++;
                f2 += Math.abs(((tq4) obj2).c - f4);
            }
            if (f2 <= f3 * 0.05f) {
                return true;
            }
        }
        return false;
    }

    public final synchronized void w() {
        if (this.a) {
            return;
        }
        Boolean y = y();
        this.c = y;
        if (y == null) {
            ((yb4) ((nyb) this.b)).a(new jr4((byte) 6));
        }
        this.a = true;
    }

    public final synchronized boolean x() {
        Boolean bool;
        w();
        bool = (Boolean) this.c;
        return bool != null ? bool.booleanValue() : ((FirebaseMessaging) this.d).a.h();
    }

    public final Boolean y() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        hr4 hr4Var = ((FirebaseMessaging) this.d).a;
        hr4Var.a();
        Context context = hr4Var.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
        if (sharedPreferences.contains("auto_init")) {
            return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final kx4 z() {
        kx4 kx4Var = (kx4) this.d;
        if (kx4Var != null) {
            return kx4Var;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            i2 = j(i3, 8, i2);
        }
        int j = j(8, 7, j(8, 8, j(7, 8, i2)));
        for (int i4 = 5; i4 >= 0; i4--) {
            j = j(8, i4, j);
        }
        int i5 = ((mm0) this.b).b;
        int i6 = i5 - 7;
        for (int i7 = i5 - 1; i7 >= i6; i7--) {
            i = j(8, i7, i);
        }
        for (int i8 = i5 - 8; i8 < i5; i8++) {
            i = j(i8, 8, i);
        }
        kx4 a = kx4.a(j, i);
        if (a == null) {
            a = kx4.a(j ^ 21522, i ^ 21522);
        }
        this.d = a;
        if (a != null) {
            return a;
        }
        throw jx4.a();
    }

    @Override // eq8
    public final void I() {
    }

    @Override // eq8
    public final void n() {
    }

    @Override // eq8
    public final void s(Editable editable) {
    }

    public vq4(vf4 vf4Var, yyb yybVar) {
        this.b = vf4Var;
        this.c = yybVar;
        this.d = new SparseArray();
    }

    public vq4(mm0 mm0Var, byte b) {
        switch (b) {
            case 3:
                int i = mm0Var.b;
                if (i >= 21 && (i & 3) == 1) {
                    this.b = mm0Var;
                    return;
                }
                throw jx4.a();
            default:
                this.b = mm0Var;
                this.c = new ArrayList();
                this.d = new int[5];
                return;
        }
    }

    public vq4(byte b) {
        switch (b) {
            case 13:
                this.b = new Object();
                this.c = new ArrayDeque();
                this.d = new AtomicReference();
                break;
            default:
                this.b = new ct4((byte) 5);
                break;
        }
    }

    public vq4(am4 am4Var, boolean z) {
        this.d = am4Var;
        this.c = new AtomicReference(null);
        this.a = z;
        this.b = new AtomicMarkableReference(new wa6(z ? TLObject.FLAG_13 : 1024), false);
    }
}
