// default package

import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class v87 implements p5a, ow3, vd1, bc1, fd8, do8, y53, a5a, wgf, kqe, hmb, ohf, ok, fu5, zb4, wff, kha, y65 {
    public final /* synthetic */ byte a;
    public final Object b;

    public v87(String str, Charset charset) {
        int i;
        this.a = (byte) 1;
        nw3 nw3Var = new nw3(str, charset);
        int i2 = 0;
        int i3 = -1;
        if (!str.isEmpty()) {
            CharsetEncoder[] charsetEncoderArr = nw3Var.a;
            if (charsetEncoderArr.length != 1) {
                int length = str.length();
                yn7[][] yn7VarArr = (yn7[][]) Array.newInstance((Class<?>) yn7.class, length + 1, charsetEncoderArr.length);
                G(str, nw3Var, yn7VarArr, 0, null);
                for (int i4 = 1; i4 <= length; i4++) {
                    for (int i5 = 0; i5 < charsetEncoderArr.length; i5++) {
                        yn7 yn7Var = yn7VarArr[i4][i5];
                        if (yn7Var != null && i4 < length) {
                            G(str, nw3Var, yn7VarArr, i4, yn7Var);
                        }
                    }
                    for (int i6 = 0; i6 < charsetEncoderArr.length; i6++) {
                        yn7VarArr[i4 - 1][i6] = null;
                    }
                }
                int i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
                    yn7 yn7Var2 = yn7VarArr[length][i8];
                    if (yn7Var2 != null && (i = yn7Var2.f) < i7) {
                        i3 = i8;
                        i7 = i;
                    }
                }
                if (i3 < 0) {
                    rfe.b(zt6.o("Failed to encode \"", str, "\""));
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                yn7 yn7Var3 = yn7VarArr[length][i3];
                while (yn7Var3 != null) {
                    yn7 yn7Var4 = yn7Var3.e;
                    int i9 = yn7Var3.d;
                    if (yn7Var3.c) {
                        arrayList.add(0, 1000);
                    } else {
                        byte b = yn7Var3.b;
                        int i10 = yn7Var3.a;
                        byte[] bytes = b == 2 ? str.substring(i10, i10 + 2).getBytes(charsetEncoderArr[i9].charset()) : String.valueOf(str.charAt(i10)).getBytes(charsetEncoderArr[i9].charset());
                        for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                            arrayList.add(0, Integer.valueOf(bytes[length2] & 255));
                        }
                    }
                    if ((yn7Var4 == null ? 0 : yn7Var4.d) != i9) {
                        arrayList.add(0, Integer.valueOf(zl1.a(charsetEncoderArr[i9].charset()).a[0] + 256));
                    }
                    yn7Var3 = yn7Var4;
                }
                int size = arrayList.size();
                int[] iArr = new int[size];
                while (i2 < size) {
                    iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
                    i2++;
                }
                this.b = iArr;
                return;
            }
        }
        this.b = new int[str.length()];
        while (i2 < ((int[]) this.b).length) {
            char charAt = str.charAt(i2);
            int[] iArr2 = (int[]) this.b;
            if (charAt == 65535) {
                charAt = 1000;
            }
            iArr2[i2] = charAt;
            i2++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void G(String str, nw3 nw3Var, yn7[][] yn7VarArr, int i, yn7 yn7Var) {
        yn7 yn7Var2;
        yn7 yn7Var3;
        int i2 = i;
        CharsetEncoder[] charsetEncoderArr = nw3Var.a;
        char charAt = str.charAt(i2);
        String substring = nw3.c(i2, str) ? str.substring(i2, i2 + 2) : null;
        int i3 = nw3Var.b;
        int length = charsetEncoderArr.length;
        if (i3 < 0 || (substring == null ? !(charAt == 65535 || nw3.b(charsetEncoderArr[i3], charAt)) : !nw3Var.a(i3, substring))) {
            i3 = 0;
        } else {
            length = i3 + 1;
        }
        int i4 = length;
        int i5 = i3;
        while (i5 < i4) {
            if (substring != null) {
                if (!nw3Var.a(i5, substring)) {
                    i5++;
                    i2 = i;
                }
                int i6 = substring == null ? 2 : 1;
                yn7Var2 = new yn7(str, i2, i6, nw3Var, i5, yn7Var);
                yn7[] yn7VarArr2 = yn7VarArr[i2 + i6];
                int i7 = yn7Var2.d;
                yn7Var3 = yn7VarArr2[i7];
                if (yn7Var3 != null || yn7Var3.f > yn7Var2.f) {
                    yn7VarArr2[i7] = yn7Var2;
                }
                i5++;
                i2 = i;
            } else {
                if (charAt != 65535 && !nw3.b(charsetEncoderArr[i5], charAt)) {
                    i5++;
                    i2 = i;
                }
                int i62 = substring == null ? 2 : 1;
                yn7Var2 = new yn7(str, i2, i62, nw3Var, i5, yn7Var);
                yn7[] yn7VarArr22 = yn7VarArr[i2 + i62];
                int i72 = yn7Var2.d;
                yn7Var3 = yn7VarArr22[i72];
                if (yn7Var3 != null) {
                }
                yn7VarArr22[i72] = yn7Var2;
                i5++;
                i2 = i;
            }
        }
    }

    @Override // wgf
    public final void A0(ygf ygfVar) {
        Iterator it = ((bq8) this.b).h.iterator();
        while (it.hasNext()) {
            yp8 yp8Var = (yp8) it.next();
            hef a = hef.a(ygfVar, -9223372036854775807L);
            yp8Var.i.execute(new s28((Object) yp8Var, (Object) yp8Var.h, (Object) a, (byte) 21));
        }
    }

    @Override // y65
    public final long B() {
        return ((bp7) this.b).i0;
    }

    @Override // y53
    public final void B0(boolean z) {
        ((li8) this.b).c.setAspectLock(z);
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        ((qq9) this.b).E0(i, i2, z);
    }

    @Override // ohf
    public final int E() {
        return ((nh9) this.b).C();
    }

    @Override // kqe
    public final void F(float f) {
        tw8 tw8Var = (tw8) this.b;
        fib fibVar = tw8Var.d;
        if (fibVar == null) {
            return;
        }
        fibVar.s0 = f;
        fibVar.j = true;
        tw8Var.y(true);
    }

    @Override // vd1
    public final long F0() {
        fib fibVar = ((wkb) this.b).R1;
        if (fibVar == null) {
            return 0L;
        }
        return (long) (fibVar.Z * fibVar.h0);
    }

    @Override // kqe
    public final void H(boolean z) {
        tw8 tw8Var = (tw8) this.b;
        if (tw8Var.i()) {
            tw8Var.I.getClass();
        }
        tw8Var.x(-4, z);
    }

    @Override // p5a
    public final void H1(ArrayList arrayList) {
        d97 d97Var = (d97) this.b;
        String str = d97Var.d0;
        if (str != null) {
            d97Var.U(str, d97Var.g0, d97Var.h0, d97Var.f0, d97Var.e0);
        }
    }

    @Override // vd1
    public final be1 I() {
        m78 m78Var = ((wkb) this.b).v0;
        for (int i = 0; i < m78Var.getChildCount(); i++) {
            if (m78Var.getChildAt(i) instanceof be1) {
                return (be1) m78Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // vd1
    public final void J0(be1 be1Var) {
        ((wkb) this.b).U(be1Var);
    }

    @Override // kqe
    public final void K(float f, int i) {
        ArrayList arrayList;
        tw8 tw8Var = (tw8) this.b;
        fib fibVar = tw8Var.d;
        if (fibVar == null || (arrayList = fibVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((fib) tw8Var.d.T.get(i)).P = f;
    }

    @Override // ohf
    public final int L() {
        nh9 nh9Var = (nh9) this.b;
        return nh9Var.m - nh9Var.D();
    }

    @Override // vd1
    public final void L0(long j) {
        fa4 fa4Var;
        hlb hlbVar = ((wkb) this.b).M1;
        if (hlbVar != null) {
            yff yffVar = hlbVar.e;
            if (yffVar == null || ((fa4Var = yffVar.d) != null && fa4Var.c0())) {
                hlbVar.m(j);
            }
        }
    }

    @Override // do8
    public final TextureView M() {
        return null;
    }

    @Override // vd1
    public final void M0(o74 o74Var) {
        ((wkb) this.b).v0(o74Var);
    }

    @Override // fd8
    public final void N(eae eaeVar) {
        m mVar = (m) this.b;
        mVar.M0 = eaeVar;
        mVar.P0(eaeVar.info);
    }

    @Override // bc1
    public final void N0(yp7 yp7Var) {
        mb8 mb8Var = (mb8) this.b;
        if (!TextUtils.isEmpty(yp7Var.b)) {
            mb8Var.c0[0].setText(yp7Var.b);
        }
        if (!TextUtils.isEmpty(yp7Var.d)) {
            mb8Var.c0[1].setText(yp7Var.d);
        }
        if (!TextUtils.isEmpty(yp7Var.c)) {
            mb8Var.c0[2].setText(yp7Var.c);
        }
        int i = yp7Var.n;
        if (i != 0) {
            if (i == 1) {
                mb8Var.x = "male";
                mb8Var.c0[4].setText(fj6.M0(2131747040, null));
            } else if (i == 2) {
                mb8Var.x = "female";
                mb8Var.c0[4].setText(fj6.M0(2131747101, null));
            }
        }
        if (!TextUtils.isEmpty(yp7Var.m)) {
            String str = yp7Var.m;
            mb8Var.s = str;
            String str2 = (String) mb8Var.c1.get(str);
            if (str2 != null) {
                mb8Var.c0[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(yp7Var.l)) {
            String str3 = yp7Var.l;
            mb8Var.w = str3;
            String str4 = (String) mb8Var.c1.get(str3);
            if (str4 != null) {
                mb8Var.c0[6].setText(str4);
            }
        }
        int i2 = yp7Var.k;
        if (i2 <= 0 || yp7Var.j <= 0 || yp7Var.i <= 0) {
            return;
        }
        mb8Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(yp7Var.j), Integer.valueOf(yp7Var.i)));
    }

    @Override // kqe
    public final void O(float f) {
        tw8 tw8Var = (tw8) this.b;
        fib fibVar = tw8Var.d;
        if (fibVar == null) {
            return;
        }
        fibVar.P = f;
        tw8Var.b();
    }

    @Override // kha
    public final void P() {
        oha ohaVar = (oha) this.b;
        HashMap hashMap = ohaVar.n;
        ohaVar.getNotificationCenter().k(ex7.T0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override // kha
    public final void Q(Location location) {
        oha ohaVar = (oha) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        l3c l3cVar = new l3c();
        tL_messageMediaGeo.geo = l3cVar;
        l3cVar.lat = nm.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = nm.c0(location.getLongitude());
        HashMap hashMap = ohaVar.n;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            dc7 dc7Var = (dc7) ((Map.Entry) it.next()).getValue();
            ohaVar.q0(mha.e(tL_messageMediaGeo, dc7.E0(dc7Var.k), dc7Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override // y53
    public final void Q0(boolean z) {
        ki8 ki8Var = ((li8) this.b).a;
        if (ki8Var != null) {
            ((vk8) ki8Var).b(z);
        }
    }

    @Override // ohf
    public final View R(int i) {
        return ((nh9) this.b).q(i);
    }

    @Override // kqe
    public final void S(long j) {
        tw8 tw8Var = (tw8) this.b;
        fib fibVar = tw8Var.d;
        if (fibVar == null) {
            return;
        }
        fibVar.r0 = j;
        fibVar.j = true;
        tw8Var.y(true);
    }

    @Override // bc1
    public final boolean T(String str, ub1 ub1Var) {
        return false;
    }

    @Override // vd1
    public final long U() {
        hlb hlbVar = ((wkb) this.b).M1;
        if (hlbVar != null) {
            return hlbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // y65
    public final void V(int i, int i2, float f, float f2, Matrix matrix) {
        Object obj = this.b;
        bp7 bp7Var = (bp7) obj;
        if (!(bp7Var.t != null)) {
            bp7Var.e(i, i2, 0.0f, f, f2, matrix);
            return;
        }
        float intrinsicWidth = bp7Var.getIntrinsicWidth();
        float intrinsicHeight = bp7Var.getIntrinsicHeight();
        float max = Math.max(f / intrinsicWidth, f2 / intrinsicHeight);
        float f3 = intrinsicHeight * max;
        float f4 = (f2 - f3) / 2.0f;
        ((bp7) obj).e(i, i2, f4, intrinsicWidth * max, f4 + f3, matrix);
    }

    @Override // kqe
    public final void W(boolean z) {
        uz9 uz9Var;
        rlb rlbVar = ((hlb) ((tw8) this.b)).G0;
        wkb wkbVar = rlbVar.z1;
        if (wkbVar != null) {
            uz9 uz9Var2 = null;
            if (!z) {
                if (wkbVar.getSelectedEntity() instanceof uz9) {
                    rlbVar.z1.x0(null, true);
                    return;
                }
                return;
            }
            if (wkbVar.getSelectedEntity() instanceof uz9) {
                return;
            }
            m78 m78Var = rlbVar.z1.v0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= m78Var.getChildCount()) {
                    uz9Var = null;
                    break;
                }
                View childAt = m78Var.getChildAt(i2);
                if (childAt instanceof uz9) {
                    uz9Var = (uz9) childAt;
                    break;
                }
                i2++;
            }
            if (uz9Var != null) {
                wkb wkbVar2 = rlbVar.z1;
                m78 m78Var2 = wkbVar2.v0;
                while (true) {
                    if (i >= m78Var2.getChildCount()) {
                        break;
                    }
                    View childAt2 = m78Var2.getChildAt(i);
                    if (childAt2 instanceof uz9) {
                        uz9Var2 = (uz9) childAt2;
                        break;
                    }
                    i++;
                }
                wkbVar2.x0(uz9Var2, true);
            }
        }
    }

    @Override // kqe
    public final void X(float f, int i) {
        ArrayList arrayList;
        tw8 tw8Var = (tw8) this.b;
        fib fibVar = tw8Var.d;
        if (fibVar == null || (arrayList = fibVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((fib) tw8Var.d.T.get(i)).V = f;
    }

    @Override // p5a
    public final sp6 X0() {
        return null;
    }

    @Override // kqe
    public final void Y(float f) {
        tw8 tw8Var = (tw8) this.b;
        fib fibVar = tw8Var.d;
        if (fibVar == null) {
            return;
        }
        fibVar.F = f;
        fibVar.j = true;
        tw8Var.w(true);
    }

    @Override // kqe
    public final void Z(float f) {
        tw8 tw8Var = (tw8) this.b;
        fib fibVar = tw8Var.d;
        if (fibVar == null) {
            return;
        }
        fibVar.E = f;
        fibVar.j = true;
        tw8Var.w(true);
    }

    @Override // zb4
    public final e0f Z0(int i, int i2) {
        e0f Z0 = ((zb4) this.b).Z0(i, i2);
        return i2 != 1 ? Z0 : new k1a(Z0);
    }

    @Override // a5a, wk4
    public final void a(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                sj8 sj8Var = (sj8) obj;
                rj8[] rj8VarArr = sj8Var.n;
                if (f != 1.0f || rj8VarArr[1].getVisibility() == 0) {
                    if (sj8Var.w) {
                        rj8VarArr[0].setTranslationX((-f) * r10.getMeasuredWidth());
                        rj8VarArr[1].setTranslationX(rj8VarArr[0].getMeasuredWidth() - (f * rj8VarArr[0].getMeasuredWidth()));
                    } else {
                        rj8VarArr[0].setTranslationX(r10.getMeasuredWidth() * f);
                        rj8VarArr[1].setTranslationX((f * rj8VarArr[0].getMeasuredWidth()) - rj8VarArr[0].getMeasuredWidth());
                    }
                    if (f == 1.0f) {
                        rj8 rj8Var = rj8VarArr[0];
                        rj8VarArr[0] = rj8VarArr[1];
                        rj8VarArr[1] = rj8Var;
                        rj8Var.setVisibility(8);
                        break;
                    }
                }
                break;
            default:
                nsa nsaVar = (nsa) obj;
                r7 r7Var = nsaVar.e0;
                lra[] lraVarArr = nsaVar.b0;
                if (f != 1.0f || lraVarArr[1].getVisibility() == 0) {
                    if (nsaVar.a1) {
                        lraVarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                        lraVarArr[1].setTranslationX(lraVarArr[0].getMeasuredWidth() - (lraVarArr[0].getMeasuredWidth() * f));
                    } else {
                        lraVarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                        lraVarArr[1].setTranslationX((lraVarArr[0].getMeasuredWidth() * f) - lraVarArr[0].getMeasuredWidth());
                    }
                    nsaVar.a1(nsaVar.getTabProgress());
                    float W = nsaVar.W(f);
                    nsaVar.g0 = W;
                    nsaVar.i0.setVisibility((W == 0.0f || !nsaVar.q() || nsaVar.o0()) ? 4 : 0);
                    if (r7Var == null || nsaVar.q()) {
                        nsaVar.f0 = nsaVar.X(f);
                        nsaVar.R1();
                    } else {
                        nsaVar.setSearchItemVisibility(nsaVar.z0() ? 8 : 4);
                        nsaVar.f0 = 0.0f;
                    }
                    nsaVar.M1(false);
                    if (f == 1.0f) {
                        lra lraVar = lraVarArr[0];
                        lraVarArr[0] = lraVarArr[1];
                        lraVarArr[1] = lraVar;
                        lraVar.setVisibility(8);
                        if (r7Var != null && nsaVar.o0 == 2) {
                            nsaVar.setSearchItemVisibility(nsaVar.z0() ? 8 : 4);
                        }
                        nsaVar.o0 = (byte) 0;
                        nsaVar.w1();
                        break;
                    }
                }
                break;
        }
    }

    @Override // ohf
    public final int a0(View view) {
        return nh9.x(view) + ((ViewGroup.MarginLayoutParams) ((oh9) view.getLayoutParams())).rightMargin;
    }

    @Override // a5a
    public final void b(int i, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                sj8 sj8Var = (sj8) obj;
                rj8[] rj8VarArr = sj8Var.n;
                if (rj8VarArr[0].e != i) {
                    sj8Var.e = i == sj8Var.h.getFirstTabId();
                    rj8 rj8Var = rj8VarArr[1];
                    rj8Var.e = i;
                    rj8Var.setVisibility(0);
                    sj8Var.w0(true);
                    sj8Var.w = z;
                    r7 r7Var = sj8Var.c;
                    if (i != 0) {
                        r7Var.setSearchFieldHint(fj6.M0(2131745293, null));
                        break;
                    } else {
                        r7Var.setSearchFieldHint(fj6.M0(2131745290, null));
                        break;
                    }
                }
                break;
            default:
                nsa nsaVar = (nsa) obj;
                nsaVar.R0 = true;
                lra[] lraVarArr = nsaVar.b0;
                if (lraVarArr[0].y != i) {
                    gqa gqaVar = nsaVar.P;
                    if (gqaVar != null && i == 8) {
                        gqaVar.b.h(1.0f, 0);
                    }
                    lra lraVar = lraVarArr[1];
                    lraVar.y = i;
                    lraVar.setVisibility(0);
                    nsaVar.k0();
                    nsaVar.E1(true);
                    nsaVar.a1 = z;
                    nsaVar.Z0();
                    nsaVar.m(!nsaVar.w0(i));
                    nsaVar.M1(true);
                    break;
                }
                break;
        }
    }

    public final void b0() {
        kk9 kk9Var = ((mk9) this.b).d;
        if (kk9Var != null) {
            jk9 jk9Var = kk9Var.s;
            if (jk9Var != null) {
                kk9Var.cancelRunnable(jk9Var);
                kk9Var.s = null;
            }
            jk9 jk9Var2 = new jk9(kk9Var, (byte) 2);
            kk9Var.s = jk9Var2;
            kk9Var.postRunnable(jk9Var2, 1L);
        }
    }

    @Override // ow3
    public final char charAt(int i) {
        int[] iArr = (int[]) this.b;
        if (i < 0 || i >= iArr.length) {
            bs3.d(String.valueOf(i));
            return (char) 0;
        }
        if (l(i)) {
            ej6.j(sh4.p(i, "value at ", " is not a character but an ECI"));
            return (char) 0;
        }
        if (i < 0 || i >= iArr.length) {
            bs3.d(String.valueOf(i));
            return (char) 0;
        }
        int i2 = iArr[i];
        if (i2 == 1000) {
            return (char) 65535;
        }
        return (char) i2;
    }

    @Override // kqe
    public final void d(int i) {
        fn2 fn2Var = ((tw8) this.b).I;
        if (fn2Var != null) {
            ArrayList arrayList = fn2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                en2 en2Var = (en2) obj;
                if (en2Var.a == i) {
                    en2Var.b.f(true, 1.0f);
                    fn2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override // kqe
    public final void d0(float f, int i) {
        ArrayList arrayList;
        tw8 tw8Var = (tw8) this.b;
        fib fibVar = tw8Var.d;
        if (fibVar == null || (arrayList = fibVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((fib) tw8Var.d.T.get(i)).W = f;
    }

    @Override // wgf
    public final void e(ahf ahfVar) {
        Iterator it = ((bq8) this.b).h.iterator();
        while (it.hasNext()) {
            yp8 yp8Var = (yp8) it.next();
            yp8Var.i.execute(new oc8(yp8Var.h, ahfVar, (byte) 21));
        }
    }

    @Override // kqe
    public final void e0(float f) {
        fib fibVar = ((tw8) this.b).d;
        if (fibVar == null) {
            return;
        }
        fibVar.a0 = f;
        fibVar.j = true;
    }

    @Override // a5a, wk4
    public final void f() {
        int a;
        switch (this.a) {
            case 9:
                break;
            default:
                nsa nsaVar = (nsa) this.b;
                nsaVar.R0 = true;
                nsaVar.w();
                lra[] lraVarArr = nsaVar.b0;
                int i = lraVarArr[0].y;
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i == 3) {
                            a = nm.M(100.0f);
                        } else if (i != 4) {
                            a = i != 5 ? nm.M(58.0f) : nm.M(60.0f);
                        }
                    }
                    a = nm.M(56.0f);
                } else {
                    a = rsa.a(1);
                }
                lra lraVar = lraVarArr[0];
                int i2 = lraVar.y;
                iqa iqaVar = lraVar.s;
                if ((i2 == 0 ? (iqaVar.K0() / nsaVar.f1[0]) * a : iqaVar.K0() * a) < lraVarArr[0].h.getMeasuredHeight() * 1.2f) {
                    lraVarArr[0].h.E0(0);
                    break;
                } else {
                    t37 t37Var = lraVarArr[0].x;
                    t37Var.b = 1;
                    t37Var.d(0, 0, false, false);
                    break;
                }
                break;
        }
    }

    @Override // do8
    public final void f0(dc7 dc7Var) {
        ((cmb) ((tg8) this.b).u1).f(false);
    }

    @Override // kqe
    public final void g(float f) {
        tw8 tw8Var = (tw8) this.b;
        fib fibVar = tw8Var.d;
        if (fibVar == null) {
            return;
        }
        fibVar.u0 = f;
        fibVar.j = true;
        tw8Var.b();
    }

    @Override // kqe
    public final void g0() {
        ((tw8) this.b).p(null);
    }

    @Override // hmb
    public final boolean h(long j, int i, int i2, int i3, imb imbVar) {
        ImageReceiver imageReceiver;
        r59 r59Var;
        r59 r59Var2;
        imbVar.b = null;
        imbVar.c = null;
        r09 r09Var = (r09) this.b;
        p09 p09Var = r09Var.h;
        ArrayList arrayList = r09Var.x;
        if (r09Var.R < 0.2f) {
            imbVar.b = p09Var.getImageReceiver();
            imbVar.c = null;
            imbVar.a = p09Var;
            imbVar.h = 0.0f;
            imbVar.i = nm.q.y;
            imbVar.g = (View) r09Var.getParent();
            imbVar.d = r09Var.H;
            imbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                imageReceiver = null;
                r59Var = null;
                r59Var2 = null;
                break;
            }
            r59 r59Var3 = (r59) arrayList.get(i4);
            if (r59Var3.e < 1.0f || r59Var3.a != i2) {
                i4++;
            } else {
                int i5 = i4 - 1;
                int i6 = i4 - 2;
                r59 d = ProfileStoriesView.d(i5 >= 0 ? (r59) arrayList.get(i5) : null, i6 >= 0 ? (r59) arrayList.get(i6) : null, r59Var3);
                imageReceiver = r59Var3.b;
                r59Var2 = d;
                r59Var = r59Var3;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        imbVar.c = imageReceiver;
        imbVar.b = null;
        imbVar.a = r09Var;
        imbVar.h = 0.0f;
        imbVar.i = nm.q.y;
        imbVar.g = (View) r09Var.getParent();
        if (r59Var == null || r59Var2 == null) {
            imbVar.f = null;
            return true;
        }
        imbVar.f = new qi(this, new RectF(r59Var.m), r59Var, new RectF(r59Var2.m), r59Var2);
        return true;
    }

    public final ila h0(JSONObject jSONObject) {
        zla lo7Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            lo7Var = new jbi((byte) 18);
        } else {
            lo7Var = new lo7();
        }
        return lo7Var.N0((jbi) this.b, jSONObject);
    }

    @Override // zb4
    public final void h1(b9a b9aVar) {
        ((zb4) this.b).h1(b9aVar);
    }

    @Override // do8
    public final void i(dc7 dc7Var) {
        ((cmb) ((tg8) this.b).u1).f(true);
    }

    @Override // vd1
    public final FrameLayout i0() {
        return (wkb) this.b;
    }

    @Override // y53
    public final void i1() {
        ki8 ki8Var = ((li8) this.b).a;
        if (ki8Var != null) {
            PhotoViewer photoViewer = ((vk8) ki8Var).a;
            if (photoViewer.g2 == 1) {
                photoViewer.K2 = true;
                photoViewer.C2();
            }
        }
    }

    @Override // ohf
    public final int j(View view) {
        return nh9.w(view) - ((ViewGroup.MarginLayoutParams) ((oh9) view.getLayoutParams())).leftMargin;
    }

    @Override // kqe
    public final void j0(float f) {
        tw8 tw8Var = (tw8) this.b;
        fib fibVar = tw8Var.d;
        if (fibVar == null) {
            return;
        }
        fibVar.t0 = f;
        fibVar.j = true;
        tw8Var.y(true);
    }

    @Override // ow3
    public final int k(int i) {
        int[] iArr = (int[]) this.b;
        if (i < 0 || i >= iArr.length) {
            bs3.d(String.valueOf(i));
            return 0;
        }
        if (l(i)) {
            return iArr[i] - 256;
        }
        ej6.j(sh4.p(i, "value at ", " is not an ECI but a character"));
        return 0;
    }

    public final void k0(ci9 ci9Var, ua9 ua9Var, ua9 ua9Var2) {
        int i;
        int i2;
        boolean z;
        ci9 W;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(ci9Var);
        recyclerView.h(ci9Var);
        ci9Var.q(false);
        zva zvaVar = (zva) recyclerView.g0;
        zvaVar.getClass();
        int i4 = ua9Var.b;
        int i5 = ua9Var.c;
        View view = ci9Var.a;
        if (ua9Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = ua9Var2.b;
            i = ua9Var2.c;
            i2 = i6;
        }
        if (ci9Var.j() || (i4 == i2 && i5 == i)) {
            int i7 = ci9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (W = recyclerView.W(childAt)) != null && !W.j() && (i3 = W.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            ci9Var.i = (ci9Var.h - i8) + (i8 * 1000);
            zvaVar.s(ci9Var, ua9Var);
            z = true;
        } else {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = zvaVar.r(ci9Var, ua9Var, i4, i5, i2, i);
        }
        if (z) {
            recyclerView.r0();
        }
    }

    @Override // ow3
    public final boolean l(int i) {
        if (i >= 0) {
            int[] iArr = (int[]) this.b;
            if (i < iArr.length) {
                int i2 = iArr[i];
                return i2 > 255 && i2 <= 999;
            }
        }
        bs3.d(String.valueOf(i));
        return false;
    }

    @Override // kqe
    public final void l0(int i, long j) {
        ArrayList arrayList;
        tw8 tw8Var = (tw8) this.b;
        fib fibVar = tw8Var.d;
        if (fibVar == null || (arrayList = fibVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((fib) tw8Var.d.T.get(i)).X = j;
    }

    @Override // ow3
    public final int length() {
        return ((int[]) this.b).length;
    }

    @Override // vd1
    public final void m(boolean z) {
        hlb hlbVar = ((wkb) this.b).M1;
        if (hlbVar != null) {
            hlbVar.x(-8713, z);
        }
    }

    @Override // y53
    public final void m0() {
        ki8 ki8Var = ((li8) this.b).a;
        if (ki8Var != null) {
            ((vk8) ki8Var).a.i0.invalidate();
        }
    }

    @Override // kqe
    public final void n(float f) {
        tw8 tw8Var = (tw8) this.b;
        fib fibVar = tw8Var.d;
        if (fibVar == null) {
            return;
        }
        fibVar.G = f;
        fibVar.j = true;
        tw8Var.b();
    }

    public final void n0(ci9 ci9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        nh9 nh9Var = recyclerView.y;
        View view = ci9Var.a;
        jj2 jj2Var = recyclerView.b;
        d57 d57Var = nh9Var.a;
        xa8 xa8Var = (xa8) d57Var.b;
        int indexOfChild = ((RecyclerView) xa8Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((ui2) d57Var.c).I(indexOfChild)) {
                d57Var.s0(view);
            }
            xa8Var.B(indexOfChild);
        }
        jj2Var.h(view);
    }

    @Override // vd1
    public final FrameLayout o() {
        return ((wkb) this.b).s1;
    }

    @Override // vd1
    public final long o0() {
        fib fibVar = ((wkb) this.b).R1;
        if (fibVar == null) {
            return 0L;
        }
        return (long) (fibVar.a0 * fibVar.h0);
    }

    @Override // wgf
    public final void onFirstFrameRendered() {
        Iterator it = ((bq8) this.b).h.iterator();
        while (it.hasNext()) {
            yp8 yp8Var = (yp8) it.next();
            yp8Var.i.execute(new xp8(yp8Var.h, (byte) 2));
        }
    }

    @Override // wff
    public final void onRenderedFirstFrame() {
        nm.h3(new um9(this, (byte) 29));
    }

    @Override // wff
    public final void onStateChanged(boolean z, int i) {
        i8a i8aVar = (i8a) this.b;
        if (i == 4) {
            i8aVar.dismiss();
        } else {
            nm.r(i8aVar.e0);
            nm.i3(i8aVar.e0, 16L);
        }
    }

    @Override // wff
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // fu5
    public final void p(ImageReceiver imageReceiver) {
        ((fu9) this.b).u0(true);
    }

    @Override // wgf
    public final void p0() {
        Iterator it = ((bq8) this.b).h.iterator();
        while (it.hasNext()) {
            yp8 yp8Var = (yp8) it.next();
            yp8Var.i.execute(new xp8(yp8Var.h, (byte) 1));
        }
    }

    @Override // p5a
    public final void q(int i) {
        ((d97) this.b).f();
    }

    @Override // bc1
    public final String q0() {
        return null;
    }

    @Override // p5a
    public final boolean q1(int i) {
        return true;
    }

    @Override // kqe
    public final void r(long j, boolean z) {
        tw8 tw8Var = (tw8) this.b;
        if (!z) {
            tw8Var.m(j);
            return;
        }
        yff yffVar = tw8Var.e;
        if (yffVar != null) {
            yffVar.p0(j, true);
            return;
        }
        if (tw8Var.i()) {
            tw8Var.I.m(j, true);
            return;
        }
        yff yffVar2 = tw8Var.H;
        if (yffVar2 != null) {
            yffVar2.p0(j, false);
        }
    }

    @Override // kqe
    public final void r0(long j) {
        tw8 tw8Var = (tw8) this.b;
        fib fibVar = tw8Var.d;
        if (fibVar == null) {
            return;
        }
        fibVar.D = j;
        fibVar.j = true;
        tw8Var.w(true);
    }

    @Override // hmb
    public final void s(long j, int i, dg8 dg8Var) {
        r09 r09Var = (r09) this.b;
        int i2 = ProfileStoriesView.w0;
        r09Var.f(true, false);
        dg8Var.run();
    }

    @Override // a5a
    public final boolean s0(int i, View view) {
        l2d l2dVar;
        pnc pncVar;
        switch (this.a) {
            case 9:
                return false;
            default:
                nsa nsaVar = (nsa) this.b;
                e eVar = nsaVar.k1;
                if (eVar == null) {
                    return false;
                }
                boolean q0 = nsaVar.q0();
                if (nsa.a0(i, q0) == null) {
                    return false;
                }
                byte b = 5;
                if (q0) {
                    if (!qe2.w(5, eVar.getMessagesController().O0(Long.valueOf(nsaVar.W0.id)))) {
                        return false;
                    }
                    pncVar = nsaVar.W0.main_tab;
                } else {
                    if (nsaVar.c1 != eVar.getUserConfig().e() || (l2dVar = nsaVar.X0) == null) {
                        return false;
                    }
                    pncVar = l2dVar.main_tab;
                }
                if (pncVar != null && (i == nsa.b0(pncVar) || nsaVar.I1 == i)) {
                    return false;
                }
                h16 K = h16.K(eVar, view);
                K.Z(yle.Z(nm.M(24.0f), yle.u0(yle.X5, nsaVar.u1)));
                K.b(R.drawable.tabs_reorder, fj6.M0(2131746153, null), new ga4(this, q0, i, b), false);
                K.c0();
                return true;
        }
    }

    @Override // ow3
    public final CharSequence subSequence(int i, int i2) {
        if (i < 0 || i > i2 || i2 > ((int[]) this.b).length) {
            bs3.d(String.valueOf(i));
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (i < i2) {
            if (l(i)) {
                ej6.j(sh4.p(i, "value at ", " is not a character but an ECI"));
                return null;
            }
            sb.append(charAt(i));
            i++;
        }
        return sb;
    }

    @Override // p5a
    public final sp6 t0() {
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < ((int[]) this.b).length; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    if (l(i)) {
                        sb.append("ECI(");
                        sb.append(k(i));
                        sb.append(')');
                    } else if (charAt(i) < 128) {
                        sb.append('\'');
                        sb.append(charAt(i));
                        sb.append('\'');
                    } else {
                        sb.append((int) charAt(i));
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // kqe
    public final void u() {
        tw8 tw8Var = (tw8) this.b;
        tw8Var.s(null, null, true);
        rlb rlbVar = ((hlb) tw8Var).G0;
        hlb hlbVar = rlbVar.b1;
        if (hlbVar != null) {
            hlbVar.s(null, null, true);
        }
        wkb wkbVar = rlbVar.z1;
        if (wkbVar != null) {
            wkbVar.h0();
        }
        ilb ilbVar = rlbVar.g1;
        if (ilbVar != null) {
            ilbVar.setHasRoundVideo(false);
        }
        fib fibVar = rlbVar.O1;
        if (fibVar != null) {
            File file = fibVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                fibVar = rlbVar.O1;
                fibVar.o0 = null;
            }
            if (fibVar.p0 != null) {
                try {
                    new File(rlbVar.O1.p0).delete();
                } catch (Exception unused2) {
                }
                rlbVar.O1.p0 = null;
            }
        }
    }

    @Override // fd8
    public final boolean v(String str, String str2, boolean z, e8c e8cVar, tkc tkcVar) {
        return false;
    }

    @Override // vd1
    public final ule x() {
        return ((wkb) this.b).m1;
    }

    @Override // vd1
    public final be1 y() {
        wkb wkbVar = (wkb) this.b;
        wkbVar.V1 = true;
        return wkbVar.Y();
    }

    @Override // kqe
    public final void z(boolean z, float f) {
        tw8 tw8Var = (tw8) this.b;
        fib fibVar = tw8Var.d;
        if (fibVar != null) {
            fibVar.Z = f;
            fibVar.j = true;
            yff yffVar = tw8Var.e;
            if (yffVar == null || yffVar.U() == -9223372036854775807L) {
                return;
            }
            tw8Var.m((long) (f * tw8Var.e.U()));
        }
    }

    @Override // zb4
    public final void z0() {
        ((zb4) this.b).z0();
    }

    @Override // wff
    public final void onRenderedFirstFrame(al alVar) {
    }

    private final void c0() {
    }

    @Override // wgf
    public final void E0() {
    }

    @Override // bc1
    public final void onDismiss() {
    }

    @Override // fd8
    public final void t() {
    }

    @Override // bc1
    public final void D(String str) {
    }

    @Override // hmb
    public final void c(boolean z) {
    }

    @Override // wff
    public final void onSeekFinished(al alVar) {
    }

    @Override // wff
    public final void onSeekStarted(al alVar) {
    }

    @Override // wff
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // fd8
    public final void w(j6d j6dVar) {
    }

    @Override // fu5
    public final void J(int i, Drawable drawable) {
    }

    @Override // wff
    public final void onError(yff yffVar, Exception exc) {
    }

    @Override // fu5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    @Override // wff
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    public v87(View view) {
        this.a = (byte) 29;
        if (Build.VERSION.SDK_INT >= 30) {
            yxa yxaVar = new yxa(view, (byte) 20);
            yxaVar.c = view;
            this.b = yxaVar;
            return;
        }
        this.b = new hj8((Object) view, (byte) 20);
    }

    public /* synthetic */ v87(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
