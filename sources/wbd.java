// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wbd implements ma1, y86, dw2, cg8, xs7, lx9, q12, yeb, lc1, yb2, gj, c37, b94, by9, j43, vb6 {
    public static wbd c;
    public static final dv4 d;
    public static final gmf e;
    public final /* synthetic */ byte a;
    public Object b;

    static {
        byte b = 1;
        d = new dv4(b);
        e = new gmf(b);
    }

    public wbd(byte b) {
        qnf qnfVar;
        k57 k57Var;
        this.a = b;
        byte b2 = 2;
        switch (b) {
            case 2:
                try {
                    qnfVar = (qnf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    qnfVar = e;
                }
                nnf nnfVar = new nnf(gmf.b, qnfVar);
                Charset charset = rmf.a;
                this.b = nnfVar;
                break;
            case 7:
                this.b = new AtomicInteger(0);
                break;
            case 9:
                this.b = new CopyOnWriteArrayList();
                break;
            case 24:
                break;
            case 26:
                this.b = new t29(iv4.l, b2);
                break;
            default:
                uy8 uy8Var = uy8.c;
                try {
                    k57Var = (k57) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    k57Var = d;
                }
                k57[] k57VarArr = {dv4.b, k57Var};
                il6 il6Var = new il6();
                il6Var.a = k57VarArr;
                Charset charset2 = ps5.a;
                this.b = il6Var;
                break;
        }
    }

    public static synchronized wbd B1(Context context) {
        wbd wbdVar;
        synchronized (wbd.class) {
            wbdVar = c;
            if (wbdVar == null) {
                wbdVar = new wbd(context);
                c = wbdVar;
            }
        }
        return wbdVar;
    }

    public static synchronized wbd s1(Context context) {
        wbd B1;
        synchronized (wbd.class) {
            B1 = B1(context.getApplicationContext());
        }
        return B1;
    }

    @Override // yb2
    public final boolean A1(gm gmVar) {
        return false;
    }

    @Override // ma1
    public final boolean B(String str, fa1 fa1Var) {
        return false;
    }

    @Override // lx9
    public final boolean B0(int i, View view) {
        byte b = this.a;
        return false;
    }

    @Override // y86
    public final void C(int i, int i2) {
        ((r99) this.b).p(i, i2);
    }

    @Override // by9
    public final boolean C1(int i) {
        return true;
    }

    @Override // cg8
    public final TextureView D() {
        return null;
    }

    @Override // by9
    public final ej6 D0() {
        return null;
    }

    @Override // yb2
    public final boolean E(ec2 ec2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // q12
    public final boolean E0() {
        return false;
    }

    @Override // yb2
    public final boolean G0(ec2 ec2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // c37
    public final void H0(int i, int i2, CharSequence charSequence, boolean z) {
        s12 s12Var = (s12) this.b;
        if (s12Var.V0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(s12Var.V0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                yv3.l(spannableStringBuilder, s12Var.V0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            s12Var.V0().setText(spannableStringBuilder);
            s12Var.V0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
    }

    @Override // ma1
    public final String I() {
        return null;
    }

    @Override // yb2
    public final fg8 J1() {
        return null;
    }

    @Override // yb2
    public final boolean K() {
        return false;
    }

    @Override // yb2
    public final boolean L1(long j) {
        return false;
    }

    @Override // yb2
    public final boolean M() {
        return false;
    }

    @Override // yb2
    public final String M0(ec2 ec2Var) {
        return null;
    }

    @Override // yb2
    public final int N() {
        return 0;
    }

    @Override // q12
    public final void O0(vq0 vq0Var) {
        int i;
        i = ((e) ((h41) this.b)).currentAccount;
        ep7.f(i).d(vq0Var);
    }

    @Override // yb2
    public final int P(ec2 ec2Var) {
        return 0;
    }

    @Override // yb2
    public final boolean P0(ec2 ec2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    public final void R0(ij0 ij0Var, hj0 hj0Var) {
        ir4 ir4Var = (ir4) this.b;
        if (ir4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        if (ir4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
            return;
        }
        ir4 ir4Var2 = (ir4) this.b;
        bj0 bj0Var = (bj0) ir4Var2.D("androidx.biometric.BiometricFragment");
        if (bj0Var == null) {
            bj0Var = new bj0();
            kd0 kd0Var = new kd0(ir4Var2);
            kd0Var.f(0, bj0Var, "androidx.biometric.BiometricFragment");
            kd0Var.e(true, true);
            ir4Var2.A(true);
            ir4Var2.E();
        }
        hq4 k = bj0Var.k();
        if (k == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        bj0Var.m0.d = ij0Var;
        int a = kud.a(ij0Var, hj0Var);
        if (Build.VERSION.SDK_INT < 30 && a == 15 && hj0Var == null) {
            bj0Var.m0.e = eie.a();
        } else {
            bj0Var.m0.e = hj0Var;
        }
        boolean R = bj0Var.R();
        mj0 mj0Var = bj0Var.m0;
        if (R) {
            mj0Var.i = bj0Var.q(R.string.confirm_device_credential_password);
        } else {
            mj0Var.i = null;
        }
        if (bj0Var.R() && new fj0(new ej0(k, (byte) 0)).a(ep7.d4) != 0) {
            bj0Var.m0.l = true;
            bj0Var.T();
        } else if (bj0Var.m0.n) {
            bj0Var.l0.postDelayed(new aj0(bj0Var), 600L);
        } else {
            bj0Var.Y();
        }
    }

    @Override // yb2
    public final boolean R1(y57 y57Var) {
        return true;
    }

    @Override // yb2
    public final lv1 S() {
        return null;
    }

    @Override // xs7
    public final void S0(Object obj) {
        bj0 bj0Var = (bj0) this.b;
        if (((Boolean) obj).booleanValue()) {
            if (bj0Var.S()) {
                bj0Var.X(bj0Var.q(R.string.fingerprint_not_recognized));
            }
            mj0 mj0Var = bj0Var.m0;
            if (mj0Var.l) {
                Executor executor = mj0Var.b;
                if (executor == null) {
                    executor = new zi0((byte) 1);
                }
                executor.execute(new si0(bj0Var, (byte) 0));
            } else {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            }
            mj0 mj0Var2 = bj0Var.m0;
            al7 al7Var = mj0Var2.s;
            if (al7Var == null) {
                al7Var = new al7();
                mj0Var2.s = al7Var;
            }
            mj0.f(al7Var, Boolean.FALSE);
        }
    }

    @Override // yb2
    public final boolean V1(ec2 ec2Var, TLRPC.User user) {
        return false;
    }

    public final d63 W0() {
        Context context = (Context) this.b;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        d63 d63Var = new d63();
        d63Var.a = aq3.a(xgd.a);
        or5 or5Var = new or5(context);
        d63Var.b = or5Var;
        d63Var.c = aq3.a(new rn4((Object) or5Var, (Object) new k23(or5Var, (byte) 0), (byte) 12));
        or5 or5Var2 = d63Var.b;
        d63Var.d = new us8((Object) or5Var2, (byte) 11);
        az8 a = aq3.a(new vn4(d63Var.d, aq3.a(new k23(or5Var2, (byte) 1)), (byte) 21));
        d63Var.e = a;
        w9f w9fVar = new w9f((byte) 25);
        or5 or5Var3 = d63Var.b;
        uq9 uq9Var = new uq9((Object) or5Var3, (Object) a, (Object) w9fVar, (byte) 2);
        az8 az8Var = d63Var.a;
        az8 az8Var2 = d63Var.c;
        jm2 jm2Var = new jm2(az8Var, az8Var2, uq9Var, a, a, (byte) 4);
        gr2 gr2Var = new gr2();
        gr2Var.a = or5Var3;
        gr2Var.b = az8Var2;
        gr2Var.c = a;
        gr2Var.d = uq9Var;
        gr2Var.e = az8Var;
        gr2Var.f = a;
        gr2Var.h = a;
        d63Var.f = aq3.a(new uq9((Object) jm2Var, (Object) gr2Var, (Object) new i1d(az8Var, a, uq9Var, a, (byte) 19), (byte) 9));
        return d63Var;
    }

    @Override // yb2
    public final boolean W1(ec2 ec2Var) {
        return false;
    }

    @Override // y86
    public final void X(int i, int i2) {
        ((r99) this.b).q(i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x033b, code lost:
    
        throw jp4.a();
     */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0397 A[LOOP:21: B:146:0x022e->B:193:0x0397, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0362 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ea3 X0(si4 si4Var) {
        xh7 xh7Var;
        a54 a54Var;
        int i;
        int f;
        int f2;
        ogc B = si4Var.B();
        a54 a54Var2 = si4Var.A().a;
        kp4 A = si4Var.A();
        ogc B2 = si4Var.B();
        int i2 = km8.G(8)[A.b];
        rj0 rj0Var = (rj0) si4Var.b;
        int i3 = rj0Var.b;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                if (ks2.a(i2, i5, i6)) {
                    rj0Var.a(i6, i5);
                }
            }
        }
        int i7 = 2;
        int i8 = B2.a << 2;
        int i9 = i8 + 17;
        int i10 = B2.d;
        rj0 rj0Var2 = new rj0(i9, i9);
        rj0Var2.d(0, 0, 9, 9);
        int i11 = i8 + 9;
        rj0Var2.d(i11, 0, 8, 9);
        rj0Var2.d(0, i11, 9, 8);
        int[] iArr = B2.b;
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = iArr[i12] - 2;
            int i14 = i7;
            for (int i15 = i4; i15 < length; i15++) {
                if ((i12 != 0 || (i15 != 0 && i15 != length - 1)) && (i12 != length - 1 || i15 != 0)) {
                    rj0Var2.d(iArr[i15] - 2, i13, 5, 5);
                }
            }
            i12++;
            i7 = i14;
            i4 = 0;
        }
        int i16 = i7;
        int i17 = 6;
        int i18 = 1;
        rj0Var2.d(6, 9, 1, i8);
        rj0Var2.d(9, 6, i8, 1);
        if (B2.a > 6) {
            int i19 = i8 + 6;
            rj0Var2.d(i19, 0, 3, 6);
            rj0Var2.d(0, i19, 6, 3);
        }
        byte[] bArr = new byte[i10];
        int i20 = i3 - 1;
        int i21 = i20;
        boolean z = true;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        while (i21 > 0) {
            if (i21 == i17) {
                i21--;
            }
            int i25 = 0;
            while (i25 < i3) {
                int i26 = z ? i20 - i25 : i25;
                int i27 = i18;
                int i28 = 0;
                for (int i29 = i16; i28 < i29; i29 = 2) {
                    int i30 = i21 - i28;
                    if (!rj0Var2.b(i30, i26)) {
                        i23++;
                        i24 <<= 1;
                        if (rj0Var.b(i30, i26)) {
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
            z = !z;
            i21 -= 2;
            i16 = 2;
            i17 = 6;
        }
        int i31 = i18;
        if (i22 != i10) {
            throw jp4.a();
        }
        if (i10 != B.d) {
            q09.c();
            return null;
        }
        bnd bndVar = B.c[a54Var2.ordinal()];
        ngc[] ngcVarArr = (ngc[]) bndVar.b;
        byte b = bndVar.a;
        int i32 = 0;
        for (ngc ngcVar : ngcVarArr) {
            i32 += ngcVar.a;
        }
        bnd[] bndVarArr = new bnd[i32];
        int i33 = 0;
        for (ngc ngcVar2 : ngcVarArr) {
            int i34 = 0;
            while (i34 < ngcVar2.a) {
                byte b2 = ngcVar2.b;
                bndVarArr[i33] = new bnd(b2, new byte[b + b2]);
                i34++;
                i33++;
            }
        }
        int length2 = ((byte[]) bndVarArr[0].b).length;
        int i35 = i32 - 1;
        while (i35 >= 0 && ((byte[]) bndVarArr[i35].b).length != length2) {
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
                ((byte[]) bndVarArr[i41].b)[i38] = bArr[i40];
                i41++;
                i40++;
            }
            i38++;
            i39 = i40;
        }
        int i42 = i36;
        while (i42 < i33) {
            ((byte[]) bndVarArr[i42].b)[i37] = bArr[i39];
            i42++;
            i39++;
        }
        boolean z2 = false;
        int length3 = ((byte[]) bndVarArr[0].b).length;
        while (i37 < length3) {
            int i43 = i39;
            int i44 = 0;
            while (i44 < i33) {
                ((byte[]) bndVarArr[i44].b)[i44 < i36 ? i37 : i37 + 1] = bArr[i43];
                i44++;
                i43++;
            }
            i37++;
            i39 = i43;
        }
        int i45 = 0;
        for (int i46 = 0; i46 < i32; i46++) {
            i45 += bndVarArr[i46].a;
        }
        byte[] bArr2 = new byte[i45];
        int i47 = 0;
        int i48 = 0;
        int i49 = 0;
        while (i48 < i32) {
            bnd bndVar2 = bndVarArr[i48];
            byte[] bArr3 = (byte[]) bndVar2.b;
            byte b3 = bndVar2.a;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i50 = 0; i50 < length4; i50++) {
                iArr2[i50] = bArr3[i50] & 255;
            }
            try {
                int n2 = ((t29) this.b).n2(iArr2, bArr3.length - b3);
                for (int i51 = 0; i51 < b3; i51++) {
                    bArr3[i51] = (byte) iArr2[i51];
                }
                i47 += n2;
                int i52 = i49;
                int i53 = 0;
                while (i53 < b3) {
                    bArr2[i52] = bArr3[i53];
                    i53++;
                    i52++;
                }
                i48++;
                i49 = i52;
            } catch (ta9 unused) {
                dh2 dh2Var = dh2.c;
                if (j79.a) {
                    throw new dh2();
                }
                throw dh2.c;
            }
        }
        sj0 sj0Var = new sj0(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(i31);
        int i54 = -1;
        int i55 = -1;
        boolean z3 = false;
        boolean z4 = false;
        lk1 lk1Var = null;
        while (true) {
            try {
                int d2 = sj0Var.d();
                xh7 xh7Var2 = xh7.c;
                if (d2 < 4 || (f2 = sj0Var.f(4)) == 0) {
                    xh7Var = xh7Var2;
                } else if (f2 == 1) {
                    xh7Var = xh7.d;
                } else if (f2 == 2) {
                    xh7Var = xh7.e;
                } else if (f2 == 3) {
                    xh7Var = xh7.f;
                } else if (f2 == 4) {
                    xh7Var = xh7.h;
                } else if (f2 == 5) {
                    xh7Var = xh7.s;
                } else if (f2 == 7) {
                    xh7Var = xh7.n;
                } else if (f2 == 8) {
                    xh7Var = xh7.r;
                } else if (f2 == 9) {
                    xh7Var = xh7.w;
                } else {
                    if (f2 != 13) {
                        throw new IllegalArgumentException();
                    }
                    xh7Var = xh7.x;
                }
                int ordinal = xh7Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 3) {
                        a54Var = a54Var2;
                        i = 1;
                        if (sj0Var.d() < 16) {
                            throw jp4.a();
                        }
                        i54 = sj0Var.f(8);
                        i55 = sj0Var.f(8);
                    } else if (ordinal == 5) {
                        a54Var = a54Var2;
                        i = 1;
                        int f3 = sj0Var.f(8);
                        if ((f3 & 128) == 0) {
                            f = f3 & ep7.K1;
                        } else if ((f3 & ep7.V2) == 128) {
                            f = ((f3 & 63) << 8) | sj0Var.f(8);
                        } else {
                            if ((f3 & ep7.A3) != 192) {
                                throw jp4.a();
                            }
                            f = ((f3 & 31) << 16) | sj0Var.f(16);
                        }
                        HashMap hashMap = lk1.c;
                        if (f < 0 || f >= 900) {
                            break;
                        }
                        lk1Var = (lk1) lk1.c.get(Integer.valueOf(f));
                        if (lk1Var == null) {
                            throw jp4.a();
                        }
                    } else if (ordinal == 7) {
                        a54Var = a54Var2;
                        i = 1;
                        z3 = true;
                        z2 = true;
                    } else if (ordinal == 8) {
                        a54Var = a54Var2;
                        i = 1;
                        z3 = true;
                        z4 = true;
                    } else if (ordinal != 9) {
                        int f4 = sj0Var.f(xh7Var.a(B));
                        int ordinal2 = xh7Var.ordinal();
                        a54Var = a54Var2;
                        if (ordinal2 == 1) {
                            ro7.e(sj0Var, sb, f4);
                        } else if (ordinal2 == 2) {
                            ro7.a(sj0Var, sb, f4, z3);
                        } else if (ordinal2 == 4) {
                            ro7.b(sj0Var, sb, f4, lk1Var, arrayList);
                        } else {
                            if (ordinal2 != 6) {
                                throw jp4.a();
                            }
                            ro7.d(sj0Var, sb, f4);
                        }
                    } else {
                        a54Var = a54Var2;
                        int f5 = sj0Var.f(4);
                        int f6 = sj0Var.f(xh7Var.a(B));
                        i = 1;
                        if (f5 == 1) {
                            ro7.c(sj0Var, sb, f6);
                        }
                    }
                    if (xh7Var != xh7Var2) {
                        ea3 ea3Var = new ea3(bArr2, sb.toString(), arrayList.isEmpty() ? null : arrayList, a54Var.toString(), i54, i55, lk1Var != null ? z2 ? 4 : z4 ? 6 : 2 : z2 ? 3 : z4 ? 5 : i);
                        ea3Var.d = Integer.valueOf(i47);
                        return ea3Var;
                    }
                    a54Var2 = a54Var;
                } else {
                    a54Var = a54Var2;
                }
                i = 1;
                if (xh7Var != xh7Var2) {
                }
            } catch (IllegalArgumentException unused2) {
                throw jp4.a();
            }
        }
    }

    @Override // yb2
    public final boolean Z() {
        return false;
    }

    @Override // by9
    public final ej6 Z0() {
        return null;
    }

    @Override // lx9
    public final void a(float f) {
        switch (this.a) {
            case 12:
                break;
            default:
                kg3 kg3Var = (kg3) this.b;
                jg3[] jg3VarArr = kg3Var.f;
                if (f != 1.0f || jg3VarArr[1].getVisibility() == 0) {
                    if (kg3Var.r) {
                        jg3VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                        jg3VarArr[1].setTranslationX(jg3VarArr[0].getMeasuredWidth() - (f * jg3VarArr[0].getMeasuredWidth()));
                    } else {
                        jg3VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                        jg3VarArr[1].setTranslationX((f * jg3VarArr[0].getMeasuredWidth()) - jg3VarArr[0].getMeasuredWidth());
                    }
                    if (f == 1.0f) {
                        jg3 jg3Var = jg3VarArr[0];
                        jg3VarArr[0] = jg3VarArr[1];
                        jg3VarArr[1] = jg3Var;
                        jg3Var.setVisibility(8);
                        break;
                    }
                }
                break;
        }
    }

    @Override // yb2
    public final CharacterStyle a0(ec2 ec2Var) {
        return null;
    }

    @Override // yb2
    public final boolean b() {
        return false;
    }

    @Override // j43
    public final void b0() {
        ((u33) this.b).d.invalidate();
    }

    @Override // lx9
    public final void c(int i, boolean z) {
        switch (this.a) {
            case 12:
                lo0 lo0Var = ((eo0) this.b).d;
                lo0Var.e0 = i;
                lo0Var.I0(true);
                break;
            default:
                kg3 kg3Var = (kg3) this.b;
                jg3[] jg3VarArr = kg3Var.f;
                if (jg3VarArr[0].f != i) {
                    kg3Var.x = i == kg3Var.e.getFirstTabId();
                    jg3 jg3Var = jg3VarArr[1];
                    jg3Var.f = i;
                    jg3Var.setVisibility(0);
                    kg3Var.p0(true);
                    kg3Var.r = z;
                    break;
                }
                break;
        }
    }

    @Override // yb2
    public final boolean c0() {
        return false;
    }

    @Override // lx9
    public final void e() {
        byte b = this.a;
    }

    @Override // vb6
    public final void g() {
        r63 r63Var = (r63) this.b;
        r63Var.F.g();
        IOException iOException = r63Var.H;
        if (iOException != null) {
            throw iOException;
        }
    }

    public final void g1() {
        ((nx0) this.b).p0 = false;
    }

    @Override // yb2
    public final boolean h() {
        return true;
    }

    @Override // yb2
    public final void i() {
        a.t();
        boolean z = g11.a;
        a.q();
        n01.u(((vf1) this.b).n.getParentActivity(), g11.g);
    }

    @Override // yb2
    public final boolean i1() {
        return false;
    }

    @Override // yb2
    public final boolean i2(int i) {
        return false;
    }

    @Override // yeb
    public final boolean j(long j, int i, int i2, int i3, zeb zebVar) {
        l81 l81Var = (l81) this.b;
        if (l81Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= l81Var.b.getChildCount()) {
                    break;
                }
                View childAt = l81Var.b.getChildAt(i4);
                if (childAt instanceof i81) {
                    i81 i81Var = (i81) childAt;
                    if (i81Var.n != null) {
                        for (int i5 = 0; i5 < i81Var.n.size(); i5++) {
                            ArrayList arrayList = ((j81) i81Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = i81Var.n.keyAt(i5);
                                l81Var.i0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) i81Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    zebVar.c = imageReceiver;
                                    tg0 tg0Var = l81Var.j0;
                                    if (tg0Var == null) {
                                        tg0Var = new tg0(this, (byte) 24);
                                        l81Var.j0 = tg0Var;
                                    }
                                    zebVar.e = tg0Var;
                                    zebVar.a = i81Var;
                                    zebVar.g = l81Var.fragmentView;
                                    zebVar.h = gl.M(36.0f);
                                    zebVar.i = l81Var.fragmentView.getBottom();
                                    zebVar.b = null;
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

    @Override // yb2
    public final /* synthetic */ boolean j1(y57 y57Var) {
        return dp1.a(y57Var);
    }

    @Override // yb2
    public final boolean j2(ec2 ec2Var, y57 y57Var) {
        return false;
    }

    @Override // cg8
    public final void k(y57 y57Var) {
        m mVar = ((o) this.b).v0[0];
        if (mVar != null) {
            mVar.b.L0(true);
        }
    }

    @Override // yb2
    public final boolean k0(ec2 ec2Var, boolean z) {
        return false;
    }

    @Override // yb2
    public final boolean k1(ec2 ec2Var, int i) {
        return false;
    }

    @Override // yb2
    public final rob l2() {
        return null;
    }

    public final void m1(ml1 ml1Var) {
        ((nx0) this.b).I0 = ml1Var;
    }

    @Override // y86
    public final void n(int i, int i2) {
        ((r99) this.b).j(i, i2);
    }

    @Override // q12
    public final boolean o() {
        return false;
    }

    @Override // yb2
    public final boolean o0(ec2 ec2Var, TLRPC.Chat chat) {
        return false;
    }

    public final void o1() {
        ((nx0) this.b).show();
    }

    @Override // by9
    public final void p(int i) {
        gl.d3(new ee2(this, (byte) 3));
    }

    public final void p1(int i, Object obj, ow9 ow9Var) {
        gl2 gl2Var = (gl2) this.b;
        gl2Var.A(i, 3);
        ow9Var.g((p3) obj, gl2Var.a);
        gl2Var.A(i, 4);
    }

    @Override // ma1
    public final void q(String str) {
        u8 u8Var = (u8) this.b;
        u8Var.finishFragment(false);
        d44 d44Var = u8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) d44Var.b;
        u8 u8Var2 = (u8) d44Var.c;
        String str2 = LaunchActivity.C1;
        hd hdVar = new hd(3, null, launchActivity);
        hdVar.j0 = false;
        hdVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
        tL_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.P).sendRequest(tL_auth_acceptLoginToken, new vw3(hdVar, u8Var2, (byte) 13));
    }

    @Override // yb2
    public final boolean s0(ec2 ec2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        ((z82) this.b).h0(f);
    }

    @Override // yb2
    public final String u(long j) {
        return null;
    }

    @Override // yb2
    public final void u1(ec2 ec2Var, TLRPC.WebPage webPage, String str, boolean z) {
        n01.u(ec2Var.getContext(), str);
    }

    @Override // b94
    public final void v0(float f, int i) {
        z82 z82Var = (z82) this.b;
        z82Var.c.setLayerType(0, null);
        if (f == 0.0f && !z82Var.P) {
            z82Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                z82Var.F.setFocusableInTouchMode(false);
            }
        }
        ep7.e().k(ep7.k1, 512);
    }

    @Override // c37
    public final Paint.FontMetricsInt w() {
        return ((s12) this.b).B2.getEditText().getPaint().getFontMetricsInt();
    }

    @Override // yb2
    public final boolean w0(ec2 ec2Var) {
        return false;
    }

    @Override // yb2
    public final boolean w1() {
        return false;
    }

    @Override // yeb
    public final void x(long j, int i, v78 v78Var) {
        l81 l81Var = (l81) this.b;
        if (l81Var.b == null) {
            v78Var.run();
        }
        l81Var.b.post(v78Var);
    }

    @Override // y86
    public final void x0(int i, int i2) {
        ((r99) this.b).n(i, i2, null);
    }

    public final synchronized void x1() {
        q7b q7bVar = (q7b) this.b;
        ReentrantLock reentrantLock = q7bVar.a;
        reentrantLock.lock();
        try {
            q7bVar.b.edit().clear().apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        ((ew1) this.b).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // yb2
    public final boolean y0(long j) {
        return false;
    }

    private final void d1() {
    }

    private final void e1() {
    }

    @Override // j43
    public final void L0() {
    }

    @Override // yb2
    public final void Q0() {
    }

    @Override // q12
    public final void R() {
    }

    @Override // q12
    public final void V() {
    }

    @Override // yb2
    public final void d() {
    }

    @Override // yb2
    public final void d2() {
    }

    @Override // yb2
    public final void k2() {
    }

    @Override // ma1
    public final void onDismiss() {
    }

    @Override // yb2
    public final void r() {
    }

    @Override // yb2
    public final void r0() {
    }

    @Override // yb2
    public final void z1() {
    }

    private final void b1(float f) {
    }

    @Override // yb2
    public final void A(ec2 ec2Var) {
    }

    @Override // yb2
    public final void C0(ec2 ec2Var) {
    }

    @Override // j43
    public final void F0(boolean z) {
    }

    @Override // yb2
    public final void G(ec2 ec2Var) {
    }

    @Override // yb2
    public final void G1(ec2 ec2Var) {
    }

    @Override // yb2
    public final void I1(ec2 ec2Var) {
    }

    @Override // cg8
    public final void J(y57 y57Var) {
    }

    @Override // yb2
    public final void J0(ec2 ec2Var) {
    }

    @Override // yb2
    public final void N0(ec2 ec2Var) {
    }

    @Override // yb2
    public final void N1(ec2 ec2Var) {
    }

    @Override // yb2
    public final void O(ec2 ec2Var) {
    }

    @Override // yb2
    public final void Q(ec2 ec2Var) {
    }

    @Override // yb2
    public final void T(y57 y57Var) {
    }

    @Override // c37
    public final void T0(String str) {
    }

    @Override // yb2
    public final void U0(ec2 ec2Var) {
    }

    @Override // by9
    public final void X1(ArrayList arrayList) {
    }

    @Override // yb2
    public final void Y(int i) {
    }

    @Override // yb2
    public final void Y0(ec2 ec2Var) {
    }

    @Override // yb2
    public final void a1(ec2 ec2Var) {
    }

    @Override // yb2
    public final void d0(y57 y57Var) {
    }

    @Override // q12
    public final void e0(Object obj) {
    }

    @Override // yb2
    public final void e2(ec2 ec2Var) {
    }

    @Override // yeb
    public final void f(boolean z) {
    }

    @Override // yb2
    public final void g0(String str) {
    }

    @Override // yb2
    public final void h1(ec2 ec2Var) {
    }

    @Override // q12
    public final void i0(TLRPC.User user) {
    }

    @Override // yb2
    public final void j0(ec2 ec2Var) {
    }

    @Override // yb2
    public final void l(ec2 ec2Var) {
    }

    @Override // yb2
    public final void m2(ec2 ec2Var) {
    }

    @Override // yb2
    public final void n1(v57 v57Var) {
    }

    @Override // ma1
    public final void p0(oj7 oj7Var) {
    }

    @Override // j43
    public final void t0(boolean z) {
    }

    @Override // yb2
    public final void v1(ec2 ec2Var) {
    }

    @Override // yb2
    public final void A0(ec2 ec2Var, boolean z) {
    }

    @Override // yb2
    public final void I0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // yb2
    public final void K1(String str, String str2) {
    }

    @Override // yb2
    public final void M1(ec2 ec2Var, q58 q58Var) {
    }

    @Override // yb2
    public final void U(ec2 ec2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // yb2
    public final void U1(ec2 ec2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // yb2
    public final void h0(ec2 ec2Var, int i) {
    }

    @Override // yb2
    public final void l0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // yb2
    public final void l1(ec2 ec2Var, boolean z) {
    }

    @Override // yb2
    public final void q1(ec2 ec2Var, int i) {
    }

    @Override // yb2
    public final void u0(ec2 ec2Var, long j) {
    }

    @Override // yb2
    public final void y1(ec2 ec2Var, iq0 iq0Var) {
    }

    @Override // yb2
    public final void F(ec2 ec2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // yb2
    public final void F1(ec2 ec2Var, TLObject tLObject, boolean z) {
    }

    @Override // yb2
    public final void K0(ec2 ec2Var, float f, float f2) {
    }

    @Override // yb2
    public final void L(ec2 ec2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // yb2
    public final void a2(ec2 ec2Var, float f, float f2) {
    }

    @Override // yb2
    public final void f1(ec2 ec2Var, float f, float f2) {
    }

    @Override // yb2
    public final void h2(ec2 ec2Var, boolean z, boolean z2) {
    }

    @Override // c37
    public final void m0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override // yb2
    public final void n0(ec2 ec2Var, int i, int i2) {
    }

    @Override // yb2
    public final void r1(ec2 ec2Var, boolean z, boolean z2) {
    }

    @Override // c37
    public final void s(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override // yb2
    public final void v(ec2 ec2Var, float f, float f2) {
    }

    public wbd(Context context) {
        String e2;
        this.a = (byte) 0;
        q7b a = q7b.a(context);
        this.b = a;
        a.b();
        String e3 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e3) || (e2 = a.e(q7b.f("googleSignInOptions", e3))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e2);
        } catch (JSONException unused) {
        }
    }

    public wbd(gl2 gl2Var) {
        this.a = (byte) 22;
        Charset charset = ps5.a;
        this.b = gl2Var;
        gl2Var.a = this;
    }

    public /* synthetic */ wbd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public wbd(LaunchActivity launchActivity, Executor executor, ovd ovdVar) {
        this.a = (byte) 11;
        if (launchActivity == null) {
            kr5.i("FragmentActivity must not be null.");
            throw null;
        }
        if (executor != null) {
            ir4 u = launchActivity.u();
            mj0 mj0Var = (mj0) new us8(launchActivity).n(mj0.class);
            this.b = u;
            mj0Var.b = executor;
            mj0Var.c = ovdVar;
            return;
        }
        kr5.i("Executor must not be null.");
        throw null;
    }

    public wbd(Context context, kqb kqbVar) {
        this.a = (byte) 13;
        nx0 nx0Var = new nx0(1, kqbVar, context, false);
        this.b = nx0Var;
        nx0Var.J();
    }

    @Override // yb2
    public final void W(ec2 ec2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // yb2
    public final void m(ec2 ec2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // yb2
    public final void q0(ec2 ec2Var, float f, float f2, boolean z) {
    }

    @Override // yb2
    public final void z(ec2 ec2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // yb2
    public final void H(ec2 ec2Var, int i, float f, float f2, boolean z) {
    }

    @Override // yb2
    public final void V0(ec2 ec2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // yb2
    public final void c1(ec2 ec2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // q12
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // yb2
    public final void T1(ec2 ec2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // yb2
    public final void t1(y57 y57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override // q12
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
