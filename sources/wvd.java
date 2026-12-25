// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import android.view.TextureView;
import android.view.View;
import android.widget.TextView;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tlgen.TLMethod_auth_acceptLoginToken;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wvd implements md1, zk6, q03, zt8, n68, fca, s42, jvb, mf1, wf2, cl, d14, fi5, fg4, vca, a93, wn6 {
    public static wvd c;
    public static final c45 d;
    public static final w5g e;
    public final /* synthetic */ byte a;
    public final Object b;

    static {
        byte b = 1;
        d = new c45(b);
        e = new w5g(b);
    }

    public wvd(byte b) {
        g7g g7gVar;
        ch7 ch7Var;
        this.a = b;
        switch (b) {
            case 2:
                try {
                    g7gVar = (g7g) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    g7gVar = e;
                }
                d7g d7gVar = new d7g(w5g.b, g7gVar);
                Charset charset = h6g.a;
                this.b = d7gVar;
                break;
            case 7:
                this.b = new AtomicInteger(0);
                break;
            case 25:
                this.b = new r29((Object) h45.l, (byte) 6);
                break;
            case 27:
                this.b = new ConcurrentHashMap(16);
                break;
            default:
                gd9 gd9Var = gd9.c;
                try {
                    ch7Var = (ch7) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    ch7Var = d;
                }
                ch7[] ch7VarArr = {c45.b, ch7Var};
                ox6 ox6Var = new ox6();
                ox6Var.a = ch7VarArr;
                Charset charset2 = i46.a;
                this.b = ox6Var;
                break;
        }
    }

    public static synchronized wvd C1(Context context) {
        wvd wvdVar;
        synchronized (wvd.class) {
            wvdVar = c;
            if (wvdVar == null) {
                wvdVar = new wvd(context);
                c = wvdVar;
            }
        }
        return wvdVar;
    }

    public static wvd a1(int i) {
        Point point = cn.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new wvd(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new wvd(i2, i3, new int[]{i3, i2});
        }
        return (i == 1) == (i2 < i3) ? new wvd(i2, i3, new int[0]) : new wvd(i3, i2, new int[0]);
    }

    public static synchronized wvd z1(Context context) {
        wvd C1;
        synchronized (wvd.class) {
            C1 = C1(context.getApplicationContext());
        }
        return C1;
    }

    @Override // wf2
    public final boolean A(dg2 dg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    public final synchronized void A1() {
        rnb rnbVar = (rnb) this.b;
        ReentrantLock reentrantLock = rnbVar.a;
        reentrantLock.lock();
        try {
            rnbVar.b.edit().clear().apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        ((dz1) this.b).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // md1
    public final void C(String str) {
        x8 x8Var = (x8) this.b;
        x8Var.finishFragment(false);
        v44 v44Var = x8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) v44Var.b;
        x8 x8Var2 = (x8) v44Var.c;
        String str2 = LaunchActivity.I1;
        ef efVar = new ef(3, null, launchActivity);
        efVar.m0 = false;
        efVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLMethod_auth_acceptLoginToken tLMethod_auth_acceptLoginToken = new TLMethod_auth_acceptLoginToken();
        tLMethod_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.S).sendRequest(tLMethod_auth_acceptLoginToken, new o34(efVar, x8Var2, (byte) 14));
    }

    @Override // zk6
    public final void C0(int i, int i2) {
        ((zn9) this.b).q(i, i2);
    }

    @Override // fi5
    public final void D0(Canvas canvas, View view, long j) {
        ((ChatAttachAlertPhotoLayout) this.b).T.drawChild(canvas, view, j);
    }

    @Override // wf2
    public final boolean F0(dg2 dg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // wf2
    public final boolean G() {
        return false;
    }

    @Override // vca
    public final jv6 G0() {
        byte b = this.a;
        return null;
    }

    @Override // wf2
    public final cu8 G1() {
        return null;
    }

    @Override // wf2
    public final boolean I() {
        return false;
    }

    @Override // wf2
    public final boolean I1(long j) {
        return false;
    }

    @Override // zt8
    public final TextureView J() {
        return null;
    }

    @Override // s42
    public final boolean K() {
        return false;
    }

    @Override // md1
    public final boolean L(String str, fd1 fd1Var) {
        return false;
    }

    @Override // zk6
    public final void M(int i, int i2) {
        ((zn9) this.b).p(i, i2);
    }

    @Override // s42
    public final boolean M0() {
        return false;
    }

    @Override // wf2
    public final int N() {
        return 0;
    }

    @Override // wf2
    public final String N0(dg2 dg2Var) {
        return null;
    }

    @Override // wf2
    public final int P(dg2 dg2Var) {
        return 0;
    }

    @Override // wf2
    public final boolean P0(dg2 dg2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // wf2
    public final boolean Q1(qh7 qh7Var) {
        return true;
    }

    @Override // wf2
    public final gy1 R() {
        return null;
    }

    @Override // wf2
    public final boolean T1(dg2 dg2Var, TLRPC.User user) {
        return false;
    }

    @Override // zk6
    public final void V0(int i, int i2) {
        ((zn9) this.b).n(i, i2, null);
    }

    @Override // wf2
    public final boolean V1(dg2 dg2Var) {
        return false;
    }

    @Override // wf2
    public final boolean W() {
        return false;
    }

    @Override // wf2
    public final CharacterStyle X(dg2 dg2Var) {
        return null;
    }

    @Override // fca
    public final boolean X0(int i, View view) {
        return false;
    }

    @Override // jvb
    public final void Z(long j, int i, tl8 tl8Var) {
        mb1 mb1Var = (mb1) this.b;
        if (mb1Var.b == null) {
            tl8Var.run();
        }
        mb1Var.b.post(tl8Var);
    }

    @Override // wf2
    public final boolean a0() {
        return false;
    }

    @Override // wf2
    public final boolean b() {
        return false;
    }

    @Override // fi5
    public final int c(View view) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return chatAttachAlertPhotoLayout.b1(view);
    }

    @Override // fca
    public final void d(int i, boolean z) {
        jr0 jr0Var = ((cr0) this.b).d;
        jr0Var.h0 = i;
        jr0Var.R0(true);
    }

    @Override // wf2
    public final boolean d1() {
        return false;
    }

    @Override // fi5
    public final int e0() {
        return cn.M(16.0f);
    }

    @Override // wf2
    public final /* synthetic */ boolean e1(qh7 qh7Var) {
        return bs1.a(qh7Var);
    }

    @Override // wf2
    public final boolean e2(int i) {
        return false;
    }

    @Override // wf2
    public final boolean f() {
        return true;
    }

    @Override // wf2
    public final boolean f1(dg2 dg2Var, int i) {
        return false;
    }

    @Override // wf2
    public final boolean f2(dg2 dg2Var, qh7 qh7Var) {
        return false;
    }

    @Override // wn6
    public final void g() {
        lb3 lb3Var = (lb3) this.b;
        lb3Var.F.g();
        IOException iOException = lb3Var.H;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // wf2
    public final boolean h0(dg2 dg2Var, boolean z) {
        return false;
    }

    @Override // vca
    public final boolean h1(int i) {
        switch (this.a) {
            case 21:
                break;
            default:
                if (i != ((lea) this.b).h0) {
                }
                break;
        }
        return true;
    }

    @Override // wf2
    public final g5c h2() {
        return null;
    }

    @Override // fi5
    public final int i() {
        return ((ChatAttachAlertPhotoLayout) this.b).d.i4;
    }

    @Override // wf2
    public final void j() {
        a.t();
        boolean z = e41.a;
        a.q();
        k31.u(((vi1) this.b).n.getParentActivity(), e41.g);
    }

    @Override // n68
    public final void j1(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        wl0 wl0Var = (wl0) this.b;
        if (charSequence != null) {
            if (wl0Var.S()) {
                wl0Var.X(charSequence);
            }
            hm0 hm0Var = wl0Var.p0;
            bx7 bx7Var = hm0Var.q;
            if (bx7Var == null) {
                bx7Var = new bx7();
                hm0Var.q = bx7Var;
            }
            hm0.f(bx7Var, null);
        }
    }

    @Override // vca
    public final void k1(ArrayList arrayList) {
        switch (this.a) {
            case 21:
                break;
            default:
                lea leaVar = (lea) this.b;
                for (int i = 0; i < arrayList.size(); i++) {
                    leaVar.N.add(((uca) arrayList.get(i)).a);
                }
                np3 np3Var = leaVar.Y;
                if (np3Var != null) {
                    np3Var.d(leaVar.H0 > 0, false);
                }
                leaVar.f();
                break;
        }
    }

    @Override // vca
    public final void l(int i) {
        switch (this.a) {
            case 21:
                cn.g3(new dd2(this, (byte) 7));
                break;
            default:
                lea leaVar = (lea) this.b;
                leaVar.H0--;
                leaVar.i0 = i;
                if (leaVar.j0 != i) {
                    leaVar.s.clear();
                }
                if (leaVar.k0 != i) {
                    leaVar.M.clear();
                }
                leaVar.R = true;
                np3 np3Var = leaVar.Y;
                if (np3Var != null) {
                    np3Var.d(leaVar.H0 > 0, true);
                }
                leaVar.f();
                np3 np3Var2 = leaVar.Y;
                if (np3Var2 != null) {
                    np3Var2.c();
                    break;
                }
                break;
        }
    }

    @Override // wf2
    public final boolean l0(dg2 dg2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // fi5
    public final void m(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        ((ChatAttachAlertPhotoLayout) this.b).i0.k(canvas, f, f2, f3, f4, z);
    }

    public final void m1() {
        ((h01) this.b).q0 = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x033b, code lost:
    
        throw hx4.a();
     */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0397 A[LOOP:21: B:146:0x022e->B:193:0x0397, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0362 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cf3 n(tq4 tq4Var) {
        xt7 xt7Var;
        rb4 rb4Var;
        int i;
        int f;
        int f2;
        kyc A = tq4Var.A();
        rb4 rb4Var2 = tq4Var.z().a;
        ix4 z = tq4Var.z();
        kyc A2 = tq4Var.A();
        int i2 = k09.G(8)[z.b];
        mm0 mm0Var = (mm0) tq4Var.b;
        int i3 = mm0Var.b;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                if (yw2.a(i2, i5, i6)) {
                    mm0Var.a(i6, i5);
                }
            }
        }
        int i7 = 2;
        int i8 = A2.a << 2;
        int i9 = i8 + 17;
        int i10 = A2.d;
        mm0 mm0Var2 = new mm0(i9, i9);
        mm0Var2.d(0, 0, 9, 9);
        int i11 = i8 + 9;
        mm0Var2.d(i11, 0, 8, 9);
        mm0Var2.d(0, i11, 9, 8);
        int[] iArr = A2.b;
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = iArr[i12] - 2;
            int i14 = i7;
            for (int i15 = i4; i15 < length; i15++) {
                if ((i12 != 0 || (i15 != 0 && i15 != length - 1)) && (i12 != length - 1 || i15 != 0)) {
                    mm0Var2.d(iArr[i15] - 2, i13, 5, 5);
                }
            }
            i12++;
            i7 = i14;
            i4 = 0;
        }
        int i16 = i7;
        int i17 = 6;
        int i18 = 1;
        mm0Var2.d(6, 9, 1, i8);
        mm0Var2.d(9, 6, i8, 1);
        if (A2.a > 6) {
            int i19 = i8 + 6;
            mm0Var2.d(i19, 0, 3, 6);
            mm0Var2.d(0, i19, 6, 3);
        }
        byte[] bArr = new byte[i10];
        int i20 = i3 - 1;
        int i21 = i20;
        boolean z2 = true;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        while (i21 > 0) {
            if (i21 == i17) {
                i21--;
            }
            int i25 = 0;
            while (i25 < i3) {
                int i26 = z2 ? i20 - i25 : i25;
                int i27 = i18;
                int i28 = 0;
                for (int i29 = i16; i28 < i29; i29 = 2) {
                    int i30 = i21 - i28;
                    if (!mm0Var2.b(i30, i26)) {
                        i23++;
                        i24 <<= 1;
                        if (mm0Var.b(i30, i26)) {
                            i24 |= 1;
                        }
                        if (i23 == 8) {
                            bArr[i22] = (byte) i24;
                            i22++;
                            i23 = 0;
                            i24 = 0;
                        }
                    }
                    i28++;
                }
                i25++;
                i18 = i27;
                i16 = 2;
            }
            z2 = !z2;
            i21 -= 2;
            i16 = 2;
            i17 = 6;
        }
        int i31 = i18;
        if (i22 != i10) {
            throw hx4.a();
        }
        if (i10 != A.d) {
            qe8.d();
            return null;
        }
        v6e v6eVar = A.c[rb4Var2.ordinal()];
        jyc[] jycVarArr = (jyc[]) v6eVar.b;
        byte b = v6eVar.a;
        int i32 = 0;
        for (jyc jycVar : jycVarArr) {
            i32 += jycVar.a;
        }
        v6e[] v6eVarArr = new v6e[i32];
        int i33 = 0;
        for (jyc jycVar2 : jycVarArr) {
            int i34 = 0;
            while (i34 < jycVar2.a) {
                byte b2 = jycVar2.b;
                v6eVarArr[i33] = new v6e(b2, new byte[b + b2]);
                i34++;
                i33++;
            }
        }
        int length2 = ((byte[]) v6eVarArr[0].b).length;
        int i35 = i32 - 1;
        while (i35 >= 0 && ((byte[]) v6eVarArr[i35].b).length != length2) {
            i35--;
        }
        int i36 = i35 + 1;
        int i37 = length2 - b;
        int i38 = 0;
        int i39 = 0;
        while (i38 < i37) {
            int i40 = i39;
            int i41 = 0;
            while (i41 < i33) {
                ((byte[]) v6eVarArr[i41].b)[i38] = bArr[i40];
                i41++;
                i40++;
            }
            i38++;
            i39 = i40;
        }
        int i42 = i36;
        while (i42 < i33) {
            ((byte[]) v6eVarArr[i42].b)[i37] = bArr[i39];
            i42++;
            i39++;
        }
        boolean z3 = false;
        int length3 = ((byte[]) v6eVarArr[0].b).length;
        while (i37 < length3) {
            int i43 = i39;
            int i44 = 0;
            while (i44 < i33) {
                ((byte[]) v6eVarArr[i44].b)[i44 < i36 ? i37 : i37 + 1] = bArr[i43];
                i44++;
                i43++;
            }
            i37++;
            i39 = i43;
        }
        int i45 = 0;
        for (int i46 = 0; i46 < i32; i46++) {
            i45 += v6eVarArr[i46].a;
        }
        byte[] bArr2 = new byte[i45];
        int i47 = 0;
        int i48 = 0;
        int i49 = 0;
        while (i48 < i32) {
            v6e v6eVar2 = v6eVarArr[i48];
            byte[] bArr3 = (byte[]) v6eVar2.b;
            byte b3 = v6eVar2.a;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i50 = 0; i50 < length4; i50++) {
                iArr2[i50] = bArr3[i50] & 255;
            }
            try {
                int b4 = ((r29) this.b).b(iArr2, bArr3.length - b3);
                for (int i51 = 0; i51 < b3; i51++) {
                    bArr3[i51] = (byte) iArr2[i51];
                }
                i47 += b4;
                int i52 = i49;
                int i53 = 0;
                while (i53 < b3) {
                    bArr2[i52] = bArr3[i53];
                    i53++;
                    i52++;
                }
                i48++;
                i49 = i52;
            } catch (bp9 unused) {
                jl2 jl2Var = jl2.c;
                if (ul9.a) {
                    throw new jl2();
                }
                throw jl2.c;
            }
        }
        nm0 nm0Var = new nm0(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(i31);
        int i54 = -1;
        int i55 = -1;
        boolean z4 = false;
        boolean z5 = false;
        nn1 nn1Var = null;
        while (true) {
            try {
                int d2 = nm0Var.d();
                xt7 xt7Var2 = xt7.c;
                if (d2 < 4 || (f2 = nm0Var.f(4)) == 0) {
                    xt7Var = xt7Var2;
                } else if (f2 == 1) {
                    xt7Var = xt7.d;
                } else if (f2 == 2) {
                    xt7Var = xt7.e;
                } else if (f2 == 3) {
                    xt7Var = xt7.f;
                } else if (f2 == 4) {
                    xt7Var = xt7.h;
                } else if (f2 == 5) {
                    xt7Var = xt7.s;
                } else if (f2 == 7) {
                    xt7Var = xt7.n;
                } else if (f2 == 8) {
                    xt7Var = xt7.r;
                } else if (f2 == 9) {
                    xt7Var = xt7.w;
                } else {
                    if (f2 != 13) {
                        throw new IllegalArgumentException();
                    }
                    xt7Var = xt7.x;
                }
                int ordinal = xt7Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 3) {
                        rb4Var = rb4Var2;
                        i = 1;
                        if (nm0Var.d() < 16) {
                            throw hx4.a();
                        }
                        i54 = nm0Var.f(8);
                        i55 = nm0Var.f(8);
                    } else if (ordinal == 5) {
                        rb4Var = rb4Var2;
                        i = 1;
                        int f3 = nm0Var.f(8);
                        if ((f3 & 128) == 0) {
                            f = f3 & v28.K1;
                        } else if ((f3 & v28.V2) == 128) {
                            f = ((f3 & 63) << 8) | nm0Var.f(8);
                        } else {
                            if ((f3 & v28.A3) != 192) {
                                throw hx4.a();
                            }
                            f = ((f3 & 31) << 16) | nm0Var.f(16);
                        }
                        HashMap hashMap = nn1.c;
                        if (f < 0 || f >= 900) {
                            break;
                        }
                        nn1Var = (nn1) nn1.c.get(Integer.valueOf(f));
                        if (nn1Var == null) {
                            throw hx4.a();
                        }
                    } else if (ordinal == 7) {
                        rb4Var = rb4Var2;
                        i = 1;
                        z4 = true;
                        z3 = true;
                    } else if (ordinal == 8) {
                        rb4Var = rb4Var2;
                        i = 1;
                        z4 = true;
                        z5 = true;
                    } else if (ordinal != 9) {
                        int f4 = nm0Var.f(xt7Var.a(A));
                        int ordinal2 = xt7Var.ordinal();
                        rb4Var = rb4Var2;
                        if (ordinal2 == 1) {
                            i28.e(nm0Var, sb, f4);
                        } else if (ordinal2 == 2) {
                            i28.a(nm0Var, sb, f4, z4);
                        } else if (ordinal2 == 4) {
                            i28.b(nm0Var, sb, f4, nn1Var, arrayList);
                        } else {
                            if (ordinal2 != 6) {
                                throw hx4.a();
                            }
                            i28.d(nm0Var, sb, f4);
                        }
                    } else {
                        rb4Var = rb4Var2;
                        int f5 = nm0Var.f(4);
                        int f6 = nm0Var.f(xt7Var.a(A));
                        i = 1;
                        if (f5 == 1) {
                            i28.c(nm0Var, sb, f6);
                        }
                    }
                    if (xt7Var != xt7Var2) {
                        cf3 cf3Var = new cf3(bArr2, sb.toString(), arrayList.isEmpty() ? null : arrayList, rb4Var.toString(), i54, i55, nn1Var != null ? z3 ? 4 : z5 ? 6 : 2 : z3 ? 3 : z5 ? 5 : i);
                        cf3Var.d = Integer.valueOf(i47);
                        return cf3Var;
                    }
                    rb4Var2 = rb4Var;
                } else {
                    rb4Var = rb4Var2;
                }
                i = 1;
                if (xt7Var != xt7Var2) {
                }
            } catch (IllegalArgumentException unused2) {
                throw hx4.a();
            }
        }
    }

    @Override // wf2
    public final boolean o0(dg2 dg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    public final int p(boolean z) {
        y42 y42Var = (y42) this.b;
        int i = y42Var.o() ? y42Var.F3 : y42Var.E3;
        if (i <= 0) {
            i = cq7.f1().getInt(y42Var.o() ? "kbd_height_land3" : "kbd_height", cn.M(200.0f));
        }
        int i2 = i + y42Var.W.e;
        if (z) {
            i2 += cn.M(200.0f);
        }
        int i3 = y42Var.k0;
        if (i3 <= 0) {
            return i2;
        }
        e14 i0 = y42Var.i0();
        return Math.max(cn.M(100.0f), Math.min(i2, ((i3 - y42Var.W.c) - y42Var.N0()) - (i0 != null ? i0.getMeasuredHeight() : 0)));
    }

    @Override // a93
    public final void p0() {
        ((l83) this.b).d.invalidate();
    }

    @Override // wf2
    public final void q1(dg2 dg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        k31.u(dg2Var.getContext(), str);
    }

    @Override // jvb
    public final boolean r(long j, int i, int i2, int i3, kvb kvbVar) {
        mb1 mb1Var = (mb1) this.b;
        if (mb1Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= mb1Var.b.getChildCount()) {
                    break;
                }
                View childAt = mb1Var.b.getChildAt(i4);
                if (childAt instanceof jb1) {
                    jb1 jb1Var = (jb1) childAt;
                    if (jb1Var.n != null) {
                        for (int i5 = 0; i5 < jb1Var.n.size(); i5++) {
                            ArrayList arrayList = ((kb1) jb1Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = jb1Var.n.keyAt(i5);
                                mb1Var.l0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) jb1Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    kvbVar.c = imageReceiver;
                                    wg0 wg0Var = mb1Var.m0;
                                    if (wg0Var == null) {
                                        wg0Var = new wg0(this, (byte) 27);
                                        mb1Var.m0 = wg0Var;
                                    }
                                    kvbVar.e = wg0Var;
                                    kvbVar.a = jb1Var;
                                    kvbVar.g = mb1Var.fragmentView;
                                    kvbVar.h = cn.M(36.0f);
                                    kvbVar.i = mb1Var.fragmentView.getBottom();
                                    kvbVar.b = null;
                                    return true;
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                }
                i4++;
            }
        }
        return false;
    }

    @Override // wf2
    public final boolean r0(dg2 dg2Var) {
        return false;
    }

    @Override // wf2
    public final String s(long j) {
        return null;
    }

    @Override // wf2
    public final int s0() {
        return 0;
    }

    @Override // wf2
    public final boolean s1() {
        return false;
    }

    @Override // zt8
    public final void t(qh7 qh7Var) {
        m mVar = ((o) this.b).y0[0];
        if (mVar != null) {
            mVar.b.P0(true);
        }
    }

    @Override // vca
    public final jv6 t0() {
        byte b = this.a;
        return null;
    }

    @Override // s42
    public final void u(o1 o1Var) {
        int i;
        i = ((e) ((e71) this.b)).currentAccount;
        v28.f(i).d(o1Var);
    }

    @Override // fg4
    public final void u0(float f, int i) {
        tc2 tc2Var = (tc2) this.b;
        tc2Var.c.setLayerType(0, null);
        if (f == 0.0f && !tc2Var.S) {
            tc2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                tc2Var.I.setFocusableInTouchMode(false);
            }
        }
        v28.e().k(v28.m1, 512);
    }

    public final void u1(io1 io1Var) {
        ((h01) this.b).J0 = io1Var;
    }

    @Override // md1
    public final String v0() {
        return null;
    }

    public final void v1() {
        ((h01) this.b).show();
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        ((tc2) this.b).q0(f);
    }

    @Override // wf2
    public final boolean w0(long j) {
        return false;
    }

    @Override // zk6
    public final void x(int i, int i2) {
        ((zn9) this.b).j(i, i2);
    }

    @Override // wf2
    public final boolean x1(co coVar) {
        return false;
    }

    public final void y1(int i, Object obj, jba jbaVar) {
        mp2 mp2Var = (mp2) this.b;
        mp2Var.A(i, 3);
        jbaVar.g((p3) obj, mp2Var.a);
        mp2Var.A(i, 4);
    }

    @Override // wf2
    public final void Q0() {
    }

    @Override // a93
    public final void Z0() {
    }

    @Override // wf2
    public final void a2() {
    }

    @Override // fca
    public final void e() {
    }

    @Override // s42
    public final void g0() {
    }

    @Override // wf2
    public final void g2() {
    }

    @Override // s42
    public final void j0() {
    }

    @Override // wf2
    public final void n0() {
    }

    @Override // md1
    public final void onDismiss() {
    }

    @Override // wf2
    public final void q() {
    }

    @Override // wf2
    public final void w1() {
    }

    private final void l1(ArrayList arrayList) {
    }

    @Override // s42
    public final void A0(TLRPC.User user) {
    }

    @Override // wf2
    public final void B0(dg2 dg2Var) {
    }

    @Override // wf2
    public final void D1(dg2 dg2Var) {
    }

    @Override // wf2
    public final void E(dg2 dg2Var) {
    }

    @Override // a93
    public final void E0(boolean z) {
    }

    @Override // wf2
    public final void F1(dg2 dg2Var) {
    }

    @Override // md1
    public final void J0(nv7 nv7Var) {
    }

    @Override // wf2
    public final void K0(dg2 dg2Var) {
    }

    @Override // wf2
    public final void M1(dg2 dg2Var) {
    }

    @Override // wf2
    public final void O(dg2 dg2Var) {
    }

    @Override // wf2
    public final void O0(dg2 dg2Var) {
    }

    @Override // wf2
    public final void Q(dg2 dg2Var) {
    }

    @Override // wf2
    public final void R0(dg2 dg2Var) {
    }

    @Override // wf2
    public final void S(qh7 qh7Var) {
    }

    @Override // a93
    public final void T0(boolean z) {
    }

    @Override // wf2
    public final void U0(dg2 dg2Var) {
    }

    @Override // wf2
    public final void V(int i) {
    }

    @Override // wf2
    public final void W0(dg2 dg2Var) {
    }

    @Override // zt8
    public final void Y(qh7 qh7Var) {
    }

    @Override // fca
    public final void a(float f) {
    }

    @Override // wf2
    public final void b0(qh7 qh7Var) {
    }

    @Override // wf2
    public final void b2(dg2 dg2Var) {
    }

    @Override // wf2
    public final void c0(String str) {
    }

    @Override // wf2
    public final void c1(dg2 dg2Var) {
    }

    @Override // wf2
    public final void f0(dg2 dg2Var) {
    }

    @Override // jvb
    public final void h(boolean z) {
    }

    @Override // wf2
    public final void i1(nh7 nh7Var) {
    }

    @Override // wf2
    public final void i2(dg2 dg2Var) {
    }

    @Override // wf2
    public final void k(dg2 dg2Var) {
    }

    @Override // wf2
    public final void r1(dg2 dg2Var) {
    }

    @Override // s42
    public final void x0(Object obj) {
    }

    @Override // wf2
    public final void z(dg2 dg2Var) {
    }

    @Override // wf2
    public final void H0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // wf2
    public final void H1(String str, String str2) {
    }

    @Override // wf2
    public final void K1(dg2 dg2Var, mj8 mj8Var) {
    }

    @Override // wf2
    public final void S1(dg2 dg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // wf2
    public final void T(dg2 dg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // wf2
    public final void d0(dg2 dg2Var, int i) {
    }

    @Override // wf2
    public final void g1(dg2 dg2Var, boolean z) {
    }

    @Override // wf2
    public final void i0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // wf2
    public final void n1(dg2 dg2Var, int i) {
    }

    @Override // wf2
    public final void q0(dg2 dg2Var, long j) {
    }

    @Override // wf2
    public final void t1(dg2 dg2Var, gt0 gt0Var) {
    }

    @Override // wf2
    public final void z0(dg2 dg2Var, boolean z) {
    }

    @Override // wf2
    public final void B1(dg2 dg2Var, TLObject tLObject, boolean z) {
    }

    @Override // wf2
    public final void D(dg2 dg2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // wf2
    public final void H(dg2 dg2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // wf2
    public final void L0(dg2 dg2Var, float f, float f2) {
    }

    @Override // wf2
    public final void Z1(dg2 dg2Var, float f, float f2) {
    }

    @Override // wf2
    public final void b1(dg2 dg2Var, float f, float f2) {
    }

    @Override // wf2
    public final void d2(dg2 dg2Var, boolean z, boolean z2) {
    }

    @Override // wf2
    public final void k0(dg2 dg2Var, int i, int i2) {
    }

    @Override // wf2
    public final void o1(dg2 dg2Var, boolean z, boolean z2) {
    }

    @Override // wf2
    public final void v(dg2 dg2Var, float f, float f2) {
    }

    public wvd(Context context) {
        String e2;
        this.a = (byte) 0;
        rnb a = rnb.a(context);
        this.b = a;
        a.b();
        String e3 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e3) || (e2 = a.e(rnb.f("googleSignInOptions", e3))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e2);
        } catch (JSONException unused) {
        }
    }

    public wvd(mp2 mp2Var) {
        this.a = (byte) 22;
        Charset charset = i46.a;
        this.b = mp2Var;
        mp2Var.a = this;
    }

    public wvd(int i, int i2, int[] iArr) {
        this.a = (byte) 9;
        e46[] e46VarArr = new e46[(iArr.length / 2) + 1];
        this.b = e46VarArr;
        e46 e46Var = new e46(i, i2);
        int i3 = 0;
        e46VarArr[0] = e46Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((e46[]) this.b)[i4] = new e46(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }

    public /* synthetic */ wvd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public wvd(TextView textView) {
        this.a = (byte) 29;
        this.b = new a64(textView);
    }

    public wvd(Context context, z6c z6cVar) {
        this.a = (byte) 12;
        h01 h01Var = new h01(1, z6cVar, context, false);
        this.b = h01Var;
        h01Var.E();
    }

    @Override // wf2
    public final void U(dg2 dg2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // wf2
    public final void m0(dg2 dg2Var, float f, float f2, boolean z) {
    }

    @Override // wf2
    public final void o(dg2 dg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // wf2
    public final void y(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // wf2
    public final void F(dg2 dg2Var, int i, float f, float f2, boolean z) {
    }

    @Override // wf2
    public final void S0(dg2 dg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // wf2
    public final void Y0(dg2 dg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // wf2
    public final void R1(dg2 dg2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // s42
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // wf2
    public final void p1(qh7 qh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override // s42
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
