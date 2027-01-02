// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.RippleDrawable;
import android.os.Handler;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yhg implements gb1, d96, fv2, pg8, f86, oia, yf7, i37, p79, z27, i14, hmf, iv9, g33, ac6, ni2, yv2 {
    public static yhg c;
    public static final pv4 d;
    public static final rri e;
    public final /* synthetic */ byte a;
    public final Object b;

    static {
        byte b = 1;
        d = new pv4(b);
        e = new rri(b);
    }

    public yhg(byte b) {
        bti btiVar;
        b57 b57Var;
        this.a = b;
        switch (b) {
            case 2:
                try {
                    btiVar = (bti) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    btiVar = e;
                }
                ysi ysiVar = new ysi(rri.b, btiVar);
                Charset charset = csi.a;
                this.b = ysiVar;
                break;
            case 25:
                this.b = new vm7(uv4.l, (byte) 13);
                break;
            case 27:
                this.b = new ConcurrentHashMap(16);
                break;
            default:
                hy8 hy8Var = hy8.c;
                try {
                    b57Var = (b57) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    b57Var = d;
                }
                b57[] b57VarArr = {pv4.b, b57Var};
                vl6 vl6Var = new vl6();
                vl6Var.a = b57VarArr;
                Charset charset2 = ht5.a;
                this.b = vl6Var;
                break;
        }
    }

    public static synchronized yhg Y0(Context context) {
        yhg f1;
        synchronized (yhg.class) {
            f1 = f1(context.getApplicationContext());
        }
        return f1;
    }

    public static synchronized yhg f1(Context context) {
        yhg yhgVar;
        synchronized (yhg.class) {
            yhgVar = c;
            if (yhgVar == null) {
                yhgVar = new yhg(context);
                c = yhgVar;
            }
        }
        return yhgVar;
    }

    @Override // i14
    public final void B1() {
        byte b = this.a;
    }

    @Override // yv2
    public final void C(dsb dsbVar) {
        e eVar = ((d24) this.b).c2;
        if (eVar instanceof ku1) {
            ((ku1) eVar).Jb(dsbVar);
        }
    }

    @Override // yv2
    public final void C2() {
        ((d24) this.b).W();
    }

    @Override // z27
    public final Paint.FontMetricsInt D() {
        return ((f12) this.b).Q1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override // i14
    public final void D0(String str) {
        EditTextBoldCursor editField;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                jk8 jk8Var = ((s62) obj).v1;
                if (jk8Var != null && (editField = jk8Var.getEditField()) != null) {
                    int selectionEnd = editField.getSelectionEnd();
                    if (selectionEnd < 0) {
                        selectionEnd = 0;
                    }
                    try {
                        CharSequence m = lw3.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
                        editField.setText(editField.getText().insert(selectionEnd, m));
                        int length = selectionEnd + m.length();
                        editField.setSelection(length, length);
                        break;
                    } catch (Exception e2) {
                        xc4.g(e2, true);
                        return;
                    }
                }
                break;
            default:
                k72 k72Var = (k72) obj;
                kg9 n0 = k72Var.n0();
                if (n0 != null) {
                    int o0 = k72Var.o0(n0);
                    try {
                        CharSequence m2 = lw3.m(str, n0.getPaint().getFontMetricsInt(), false, null, 0);
                        n0.setText(n0.getText().insert(o0, m2));
                        int length2 = o0 + m2.length();
                        n0.setSelection(length2, length2);
                        if (n0 == k72Var.U) {
                            k72Var.V = length2;
                            break;
                        }
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // ni2
    public final boolean D1(float f, float f2) {
        return ((wj3) this.b).i0.isInPreviewMode();
    }

    @Override // i14
    public final void E(Object obj, Object obj2) {
        byte b = this.a;
    }

    @Override // yv2
    public final boolean E1(dsb dsbVar) {
        return ((d24) this.b).x1.s0();
    }

    @Override // yv2
    public final Boolean F(dsb dsbVar) {
        w8d f;
        if (!yhf.h(yhf.w0).p() || (f = yhf.h(yhf.w0).f()) == null) {
            return null;
        }
        Long i = hif.i(f);
        return Boolean.valueOf(dsbVar != null && (i == null || i.longValue() != dsbVar.id));
    }

    @Override // i14
    public final int G() {
        byte b = this.a;
        return 0;
    }

    @Override // oia
    public final float G1() {
        wr5 wr5Var;
        int h;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                wr5Var = ((e) ((du0) obj)).mSystemInsets;
                h = wh0.h(wr5Var.b);
                break;
            case 11:
            default:
                h = wh0.h(((zj1) obj).X0);
                break;
            case 12:
                h = wh0.h(((b81) obj).T);
                break;
        }
        return b50.d(9.66f, h, 0);
    }

    @Override // i14
    public final void G2(uzc uzcVar, a5c a5cVar, boolean z) {
        byte b = this.a;
    }

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    @Override // i14
    public final void H1(int i) {
        byte b = this.a;
    }

    @Override // i14
    public final void H2(long j) {
        byte b = this.a;
    }

    @Override // f86
    public final void I() {
        ((ee0) this.b).a.invalidate();
    }

    @Override // ni2
    public final boolean I1(View view, float f, float f2) {
        return false;
    }

    @Override // gb1
    public final void J(String str) {
        x8 x8Var = (x8) this.b;
        x8Var.finishFragment(false);
        ju3 ju3Var = x8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) ju3Var.b;
        x8 x8Var2 = (x8) ju3Var.c;
        String str2 = LaunchActivity.I1;
        bf bfVar = new bf(3, null, launchActivity);
        bfVar.m0 = false;
        bfVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        l0e l0eVar = new l0e();
        l0eVar.token = decode;
        ConnectionsManager.getInstance(launchActivity.S).sendRequest(l0eVar, new fx3(bfVar, x8Var2, (byte) 14));
    }

    @Override // iv9
    public final xj6 J0() {
        return null;
    }

    @Override // yv2
    public final boolean J1() {
        return false;
    }

    @Override // i14
    public final boolean J2() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                return ((s62) obj).w1;
            default:
                return ((k72) obj).S;
        }
    }

    @Override // yv2
    public final boolean K() {
        return false;
    }

    @Override // i37
    public final void L(f37 f37Var, j37 j37Var) {
        be1 be1Var = (be1) this.b;
        Handler handler = be1Var.f;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = be1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (f37Var == ((ae1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new zd1(this, i2 < arrayList.size() ? (ae1) arrayList.get(i2) : null, j37Var, f37Var), f37Var, SystemClock.uptimeMillis() + 200);
    }

    @Override // oia
    public final int L1() {
        wr5 wr5Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                wr5Var = ((e) ((du0) obj)).mSystemInsets;
                return wr5Var.d;
            case 11:
            default:
                zj1 zj1Var = (zj1) obj;
                return zj1Var.Y0 + zj1Var.Z0;
            case 12:
                return ((b81) obj).U;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x01c5, code lost:
    
        if (r1 == r3) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x01d5, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x0348, code lost:
    
        throw xo4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x034d, code lost:
    
        throw xo4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x035b, code lost:
    
        throw xo4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x03d2, code lost:
    
        throw xo4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x03d7, code lost:
    
        throw xo4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0402, code lost:
    
        throw xo4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x01c8, code lost:
    
        if (r1 != r3) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x01d7, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x01d3, code lost:
    
        if (r2 != 1) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:269:0x03c9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final g93 M(mi4 mi4Var) {
        int i;
        oh7 oh7Var;
        int d2;
        int d3;
        hlf f0 = mi4Var.f0();
        g44 g44Var = mi4Var.e0().a;
        yo4 e0 = mi4Var.e0();
        hlf f02 = mi4Var.f0();
        int i2 = qm8.G(8)[e0.b];
        gl0 gl0Var = (gl0) mi4Var.c;
        int i3 = gl0Var.b;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                if (sr2.a(i2, i5, i6)) {
                    gl0Var.a(i6, i5);
                }
            }
        }
        int i7 = 2;
        int i8 = f02.a << 2;
        int i9 = i8 + 17;
        int i10 = f02.d;
        gl0 gl0Var2 = new gl0(i9, i9);
        gl0Var2.e(0, 0, 9, 9);
        int i11 = i8 + 9;
        gl0Var2.e(i11, 0, 8, 9);
        gl0Var2.e(0, i11, 9, 8);
        int[] iArr = f02.b;
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = iArr[i12] - 2;
            int i14 = i7;
            for (int i15 = i4; i15 < length; i15++) {
                if ((i12 != 0 || (i15 != 0 && i15 != length - 1)) && (i12 != length - 1 || i15 != 0)) {
                    gl0Var2.e(iArr[i15] - 2, i13, 5, 5);
                }
            }
            i12++;
            i7 = i14;
            i4 = 0;
        }
        int i16 = i7;
        int i17 = 6;
        byte b = 1;
        gl0Var2.e(6, 9, 1, i8);
        gl0Var2.e(9, 6, i8, 1);
        if (f02.a > 6) {
            int i18 = i8 + 6;
            gl0Var2.e(i18, 0, 3, 6);
            gl0Var2.e(0, i18, 6, 3);
        }
        byte[] bArr = new byte[i10];
        int i19 = i3 - 1;
        int i20 = i19;
        boolean z = true;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        while (i20 > 0) {
            if (i20 == i17) {
                i20--;
            }
            int i24 = 0;
            while (i24 < i3) {
                int i25 = z ? i19 - i24 : i24;
                byte b2 = b;
                int i26 = 0;
                for (int i27 = i16; i26 < i27; i27 = 2) {
                    int i28 = i20 - i26;
                    if (!gl0Var2.b(i28, i25)) {
                        i22++;
                        i23 <<= 1;
                        if (gl0Var.b(i28, i25)) {
                            i23 |= 1;
                        }
                        if (i22 == 8) {
                            bArr[i21] = (byte) i23;
                            i21++;
                            i22 = 0;
                            i23 = 0;
                        }
                    }
                    i26++;
                }
                i24++;
                b = b2;
                i16 = 2;
            }
            z = !z;
            i20 -= 2;
            i16 = 2;
            i17 = 6;
        }
        byte b3 = b;
        if (i21 != i10) {
            throw xo4.a();
        }
        if (i10 != f0.d) {
            r28.d();
            return null;
        }
        vsg vsgVar = f0.c[g44Var.ordinal()];
        glf[] glfVarArr = (glf[]) vsgVar.b;
        byte b4 = vsgVar.a;
        int i29 = 0;
        for (glf glfVar : glfVarArr) {
            i29 += glfVar.a;
        }
        vsg[] vsgVarArr = new vsg[i29];
        int i30 = 0;
        for (glf glfVar2 : glfVarArr) {
            int i31 = 0;
            while (i31 < glfVar2.a) {
                byte b5 = glfVar2.b;
                vsgVarArr[i30] = new vsg(b5, new byte[b4 + b5]);
                i31++;
                i30++;
            }
        }
        int length2 = ((byte[]) vsgVarArr[0].b).length;
        int i32 = i29 - 1;
        while (i32 >= 0 && ((byte[]) vsgVarArr[i32].b).length != length2) {
            i32--;
        }
        int i33 = i32 + 1;
        int i34 = length2 - b4;
        int i35 = 0;
        for (int i36 = 0; i36 < i34; i36++) {
            int i37 = 0;
            while (i37 < i30) {
                ((byte[]) vsgVarArr[i37].b)[i36] = bArr[i35];
                i37++;
                i35++;
            }
        }
        int i38 = i33;
        while (i38 < i30) {
            ((byte[]) vsgVarArr[i38].b)[i34] = bArr[i35];
            i38++;
            i35++;
        }
        int length3 = ((byte[]) vsgVarArr[0].b).length;
        while (i34 < length3) {
            int i39 = i35;
            int i40 = 0;
            while (i40 < i30) {
                ((byte[]) vsgVarArr[i40].b)[i40 < i33 ? i34 : i34 + 1] = bArr[i39];
                i40++;
                i39++;
            }
            i34++;
            i35 = i39;
        }
        int i41 = 0;
        for (int i42 = 0; i42 < i29; i42++) {
            i41 += vsgVarArr[i42].a;
        }
        byte[] bArr2 = new byte[i41];
        byte b6 = f0.a;
        if (b6 != b3) {
            g44 g44Var2 = g44.b;
            if (b6 != 2) {
                if (b6 == 3) {
                }
            }
            i = 0;
        } else {
            int ordinal = g44Var.ordinal();
            if (ordinal == 0) {
                i = 3;
            }
        }
        int i43 = 0;
        int i44 = 0;
        for (int i45 = 0; i45 < i29; i45++) {
            vsg vsgVar2 = vsgVarArr[i45];
            byte[] bArr3 = (byte[]) vsgVar2.b;
            byte b7 = vsgVar2.a;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i46 = 0; i46 < length4; i46++) {
                iArr2[i46] = bArr3[i46] & 255;
            }
            int length5 = bArr3.length - b7;
            try {
                int l0 = ((vm7) this.b).l0(iArr2, length5);
                if ((l0 << 1) > length5 - i) {
                    ig2 ig2Var = ig2.c;
                    if (e69.a) {
                        throw new ig2();
                    }
                    throw ig2.c;
                }
                if (l0 > 0) {
                    for (int i47 = 0; i47 < b7; i47++) {
                        bArr3[i47] = (byte) iArr2[i47];
                    }
                }
                i43 += l0;
                System.arraycopy(bArr3, 0, bArr2, i44, b7);
                i44 += b7;
            } catch (f99 unused) {
                ig2 ig2Var2 = ig2.c;
                if (e69.a) {
                    throw new ig2();
                }
                throw ig2.c;
            }
        }
        hl0 hl0Var = new hl0(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(1);
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        zk1 zk1Var = null;
        int i48 = -1;
        int i49 = -1;
        while (true) {
            try {
                int a = hl0Var.a();
                oh7 oh7Var2 = oh7.c;
                g44 g44Var3 = g44Var;
                if (a < 4 || (d3 = hl0Var.d(4)) == 0) {
                    oh7Var = oh7Var2;
                } else if (d3 == 1) {
                    oh7Var = oh7.d;
                } else if (d3 == 2) {
                    oh7Var = oh7.e;
                } else if (d3 == 3) {
                    oh7Var = oh7.f;
                } else if (d3 == 4) {
                    oh7Var = oh7.h;
                } else if (d3 == 5) {
                    oh7Var = oh7.s;
                } else if (d3 == 7) {
                    oh7Var = oh7.n;
                } else if (d3 == 8) {
                    oh7Var = oh7.r;
                } else if (d3 == 9) {
                    oh7Var = oh7.w;
                } else {
                    if (d3 != 13) {
                        throw new IllegalArgumentException();
                    }
                    oh7Var = oh7.x;
                }
                int ordinal2 = oh7Var.ordinal();
                int i50 = i43;
                if (ordinal2 != 0) {
                    if (ordinal2 == 3) {
                        if (i48 != -1 || hl0Var.a() < 16) {
                            break;
                        }
                        i48 = hl0Var.d(8);
                        if ((i48 >>> 4) > (i48 & 15)) {
                            throw xo4.a();
                        }
                        i49 = hl0Var.d(8);
                    } else if (ordinal2 == 5) {
                        int d4 = hl0Var.d(8);
                        if ((d4 & 128) != 0) {
                            if ((d4 & jq7.V2) != 128) {
                                if ((d4 & jq7.A3) != 192) {
                                    throw xo4.a();
                                }
                                d2 = ((d4 & 31) << 16) | hl0Var.d(16);
                                if (d2 < 16384 || d2 > 999999) {
                                    break;
                                }
                            } else {
                                d2 = ((d4 & 63) << 8) | hl0Var.d(8);
                                if (d2 < 128) {
                                    throw xo4.a();
                                }
                            }
                        } else {
                            d2 = d4 & jq7.K1;
                        }
                        HashMap hashMap = zk1.d;
                        if (d2 < 0 || d2 >= 900) {
                            break;
                        }
                        zk1 zk1Var2 = (zk1) zk1.d.get(Integer.valueOf(d2));
                        if (zk1Var2 != null) {
                            if (!(zk1Var2.b != null || Charset.isSupported(zk1Var2.name()))) {
                                zk1Var = null;
                                if (zk1Var == null) {
                                    throw xo4.a();
                                }
                            }
                        }
                        zk1Var = zk1Var2;
                        if (zk1Var == null) {
                        }
                    } else if (ordinal2 == 7) {
                        if (z2 || z3) {
                            break;
                        }
                        z2 = true;
                        z4 = true;
                    } else if (ordinal2 == 8) {
                        if (z2 || z3) {
                            break;
                        }
                        int d5 = hl0Var.d(8);
                        if (d5 < 100) {
                            sb.append((char) ((d5 / 10) + 48));
                            sb.append((char) ((d5 % 10) + 48));
                        } else {
                            int i51 = d5 - 100;
                            if ((i51 < 65 || i51 > 90) && (i51 < 97 || i51 > 122)) {
                                break;
                            }
                            sb.append((char) i51);
                        }
                        z2 = true;
                        z5 = true;
                    } else if (ordinal2 != 9) {
                        int d6 = hl0Var.d(oh7Var.a(f0));
                        int ordinal3 = oh7Var.ordinal();
                        if (ordinal3 == 1) {
                            um6.e(hl0Var, sb, d6);
                        } else if (ordinal3 == 2) {
                            um6.a(hl0Var, sb, d6, z2);
                        } else if (ordinal3 == 4) {
                            um6.b(hl0Var, sb, d6, zk1Var, arrayList);
                        } else {
                            if (ordinal3 != 6) {
                                throw xo4.a();
                            }
                            um6.d(hl0Var, sb, d6);
                        }
                        z3 = true;
                    } else {
                        if (hl0Var.d(4) != 1) {
                            throw xo4.a();
                        }
                        um6.c(hl0Var, sb, hl0Var.d(oh7Var.a(f0)));
                        z3 = true;
                    }
                }
                if (oh7Var == oh7Var2) {
                    g93 g93Var = new g93(bArr2, sb.toString(), arrayList.isEmpty() ? null : arrayList, g44Var3.toString(), i48, i49, zk1Var != null ? z4 ? 4 : z5 ? 6 : 2 : z4 ? 3 : z5 ? 5 : 1);
                    g93Var.d = Integer.valueOf(i50);
                    return g93Var;
                }
                g44Var = g44Var3;
                i43 = i50;
            } catch (IllegalArgumentException unused2) {
                throw xo4.a();
            }
        }
    }

    @Override // yv2
    public final boolean M0(dsb dsbVar) {
        return true;
    }

    @Override // i14
    public final void M2(vzc vzcVar) {
        byte b = this.a;
    }

    @Override // oia
    public final void N(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                wn0 wn0Var = ((du0) obj).s;
                if (wn0Var != null) {
                    wn0Var.a(z, true);
                    break;
                }
                break;
            case 11:
            default:
                Runnable runnable = ((zj1) obj).V0;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 12:
                wn0 wn0Var2 = ((b81) obj).X;
                if (wn0Var2 != null && wn0Var2.f != z) {
                    wn0Var2.a(z, true);
                    break;
                }
                break;
        }
    }

    @Override // yv2
    public final boolean N0() {
        return true;
    }

    @Override // yv2
    public final uv5 N1(ViewGroup viewGroup) {
        return null;
    }

    @Override // ni2
    public final boolean N2() {
        return false;
    }

    @Override // i14
    public final void O(View view, dsb dsbVar, String str, Object obj, j57 j57Var, boolean z, int i) {
        byte b = this.a;
    }

    @Override // d96
    public final void P(int i, int i2) {
        ((d89) this.b).q(i, i2);
    }

    @Override // i14
    public final boolean P2() {
        byte b = this.a;
        return false;
    }

    @Override // yv2
    public final boolean Q(int i) {
        e eVar = ((d24) this.b).c2;
        if (i != 2) {
            return true;
        }
        if (!(eVar instanceof ku1) || !((ku1) eVar).U4()) {
            return false;
        }
        if (yhf.h(yhf.w0).p()) {
            return true;
        }
        return ((ku1) eVar).l() != null && hif.D(((ku1) eVar).l());
    }

    @Override // yv2
    public final void Q0(Object obj, Object obj2, boolean z, int i, int i2) {
        d24 d24Var = (d24) this.b;
        a04 a04Var = d24Var.l0;
        if (a04Var.getAdapter() == d24Var.r0) {
            d24Var.x1.k2(null, obj, null, obj2, z, i, i2);
        } else if (a04Var.getAdapter() == d24Var.n0) {
            d24Var.x1.k2(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override // i14
    public final void R(ddf ddfVar) {
        byte b = this.a;
    }

    @Override // d96
    public final void S(int i, int i2) {
        ((d89) this.b).o(i, i2, null);
    }

    @Override // yv2
    public final void T(dsb dsbVar) {
        bme bmeVar = new bme();
        bmeVar.sticker = ut6.d0(dsbVar, "").document;
        ConnectionsManager.getInstance(((d24) this.b).g1).sendRequest(bmeVar, new jg(this, (byte) 23));
    }

    @Override // yv2
    public final void U(dsb dsbVar, String str, Object obj, boolean z, int i, int i2) {
        ((d24) this.b).x1.O(null, dsbVar, str, obj, null, z, i);
    }

    @Override // yv2
    public final void W(dsb dsbVar) {
        if (dsbVar != null) {
            String str = "animated_" + dsbVar.id;
            HashMap hashMap = lw3.h;
            hashMap.remove(str);
            ArrayList arrayList = lw3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                lw3.a(lw3.o[0]);
            }
            u04 u04Var = ((d24) this.b).V;
            if (u04Var != null) {
                u04Var.F(false);
            }
        }
    }

    @Override // i14
    public final void W1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override // yv2
    public final void X(a5c a5cVar, boolean z) {
        if (a5cVar == null) {
            return;
        }
        ((d24) this.b).x1.G2(null, a5cVar, false);
    }

    public final void X0(int i, Object obj, yt9 yt9Var) {
        jk2 jk2Var = (jk2) this.b;
        jk2Var.A(i, 3);
        yt9Var.g((q3) obj, jk2Var.a);
        jk2Var.A(i, 4);
    }

    @Override // iv9
    public final boolean X1(int i) {
        return true;
    }

    @Override // i14
    public final void Y1() {
        byte b = this.a;
    }

    @Override // z27
    public final void Z(int i, int i2, CharSequence charSequence, boolean z) {
        f12 f12Var = (f12) this.b;
        if (f12Var.j0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(f12Var.j0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                lw3.l(spannableStringBuilder, f12Var.j0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            f12Var.j0().setText(spannableStringBuilder);
            f12Var.j0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    public final synchronized void Z0() {
        l2b l2bVar = (l2b) this.b;
        ReentrantLock reentrantLock = l2bVar.a;
        reentrantLock.lock();
        try {
            l2bVar.b.edit().clear().apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // yv2
    public final void Z1(Object obj, Object obj2) {
        d24 d24Var = (d24) this.b;
        a04 a04Var = d24Var.l0;
        if (a04Var.getAdapter() == d24Var.r0 || a04Var.getAdapter() == d24Var.n0) {
            d24Var.x1.E(obj, obj2);
        }
    }

    @Override // i14
    public final long a() {
        switch (this.a) {
            case 18:
            case 19:
                return 0L;
            default:
                return ((d24) this.b).x1.a();
        }
    }

    @Override // i14
    public final boolean a0() {
        byte b = this.a;
        return false;
    }

    @Override // i14, f2b
    public final boolean b() {
        switch (this.a) {
            case 18:
            case 19:
                return false;
            default:
                return ((d24) this.b).x1.b();
        }
    }

    @Override // ni2
    public final void b0(float f, float f2) {
        hm5 hm5Var;
        hm5Var = ((e) ((wj3) this.b).i0).parentLayout;
        ((ActionBarLayout) hm5Var).p();
    }

    @Override // yv2
    public final n57 b1() {
        return null;
    }

    @Override // yv2
    public final boolean b3() {
        return true;
    }

    @Override // yv2
    public final boolean c1() {
        return false;
    }

    @Override // pg8
    public final void d(n57 n57Var) {
        k kVar = ((l) this.b).y0[0];
        if (kVar != null) {
            kVar.b.P0(true);
        }
    }

    @Override // ac6
    public final void e() {
        q53 q53Var = (q53) this.b;
        q53Var.F.e();
        IOException iOException = q53Var.H;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // i14
    public final void e1(vzc vzcVar) {
        byte b = this.a;
    }

    @Override // i14, f2b
    public final boolean f() {
        switch (this.a) {
            case 18:
            case 19:
                return false;
            default:
                return ((d24) this.b).x1.f();
        }
    }

    @Override // yv2
    public final boolean f0() {
        return false;
    }

    @Override // yv2
    public final boolean f2() {
        return false;
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        n57 messageObject;
        pg1 pg1Var = (pg1) this.b;
        HashSet hashSet = pg1Var.u0;
        if ((view instanceof pl1) && (messageObject = ((pl1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                pg1Var.i1(true);
                pg1Var.W0();
                pg1Var.I.f();
                return;
            }
        }
        pg1Var.U0(view, f, f2);
    }

    @Override // yv2
    public final boolean g1() {
        return true;
    }

    @Override // ni2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // i37
    public final void h(f37 f37Var, j37 j37Var) {
        ((be1) this.b).f.removeCallbacksAndMessages(f37Var);
    }

    @Override // i14
    public final void i1() {
        switch (this.a) {
            case 18:
                s62 s62Var = (s62) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s62Var.c, s62Var.getContext());
                String M0 = md6.M0(2131751991, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = md6.M0(2131751992, null);
                alertDialog$Builder.j(md6.M0(2131752022, null), new rc1((Object) this, (byte) 20));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                alertDialog$Builder.o();
                break;
        }
    }

    @Override // hmf
    public final void invalidate() {
        ((nb2) ((eb2) this.b).b).invalidate();
    }

    @Override // f86
    public final boolean j() {
        return false;
    }

    @Override // f86
    public final boolean k(float f) {
        return false;
    }

    @Override // i14
    public final void k2(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
        byte b = this.a;
    }

    @Override // d96
    public final void l(int i, int i2) {
        ((d89) this.b).j(i, i2);
    }

    @Override // i14
    public final void l1(long j, dsb dsbVar, String str, boolean z) {
        EditTextBoldCursor editField;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                jk8 jk8Var = ((s62) obj).v1;
                if (jk8Var != null && (editField = jk8Var.getEditField()) != null) {
                    int selectionEnd = editField.getSelectionEnd();
                    if (selectionEnd < 0) {
                        selectionEnd = 0;
                    }
                    try {
                        SpannableString spannableString = new SpannableString(str);
                        pn pnVar = dsbVar != null ? new pn(dsbVar, editField.getPaint().getFontMetricsInt()) : new pn(j, editField.getPaint().getFontMetricsInt());
                        pnVar.cacheType = 3;
                        spannableString.setSpan(pnVar, 0, spannableString.length(), 33);
                        editField.setText(editField.getText().insert(selectionEnd, spannableString));
                        int length = selectionEnd + spannableString.length();
                        editField.setSelection(length, length);
                        break;
                    } catch (Exception e2) {
                        xc4.g(e2, true);
                        return;
                    }
                }
                break;
            default:
                k72 k72Var = (k72) obj;
                kg9 n0 = k72Var.n0();
                if (n0 != null) {
                    int o0 = k72Var.o0(n0);
                    try {
                        if (str == null) {
                            str = "😀";
                        }
                        SpannableString spannableString2 = new SpannableString(str);
                        pn pnVar2 = dsbVar != null ? new pn(dsbVar, n0.getPaint().getFontMetricsInt()) : new pn(j, n0.getPaint().getFontMetricsInt());
                        pnVar2.cacheType = en.f();
                        spannableString2.setSpan(pnVar2, 0, spannableString2.length(), 33);
                        n0.setText(n0.getText().insert(o0, spannableString2));
                        int length2 = o0 + spannableString2.length();
                        n0.setSelection(length2, length2);
                        if (n0 == k72Var.U) {
                            k72Var.V = length2;
                            break;
                        }
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // i14
    public final void m0(int i) {
        kg9 focusedEditTextOrNull;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                s62 s62Var = (s62) obj;
                s62Var.w1 = i != 0;
                s62Var.d.B2.requestLayout();
                break;
            default:
                k72 k72Var = (k72) obj;
                if (i != 0 && (focusedEditTextOrNull = k72Var.N.getFocusedEditTextOrNull()) != null) {
                    k72Var.U = focusedEditTextOrNull;
                    k72Var.V = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
                }
                k72Var.S = i != 0;
                k72Var.k0();
                break;
        }
    }

    @Override // yv2
    public final void n2(dsb dsbVar) {
        xtb xtbVar;
        d24 d24Var = (d24) this.b;
        FrameLayout frameLayout = d24Var.r;
        e eVar = d24Var.c2;
        ave aveVar = d24Var.d2;
        if (dsbVar == null) {
            xtbVar = new aub();
        } else {
            ytb ytbVar = new ytb();
            ytbVar.document_id = dsbVar.id;
            xtbVar = ytbVar;
        }
        w8d f = yhf.h(yhf.w0).f();
        Object aubVar = f == null ? new aub() : f.emoji_status;
        rd7.w1(d24Var.g1).A5(xtbVar, null);
        yw3 yw3Var = new yw3(this, aubVar, (byte) 2);
        if (dsbVar != null) {
            (eVar != null ? d41.b0(eVar) : new d41(frameLayout, aveVar)).r(dsbVar, md6.M0(2131745068, null), md6.M0(2131743236, null), yw3Var).j();
            return;
        }
        o31 o31Var = new o31(d24Var.getContext(), aveVar);
        o31Var.b.setText(md6.M0(2131745818, null));
        ImageView imageView = o31Var.a;
        imageView.setImageResource(R.drawable.msg_settings_premium);
        imageView.setScaleX(0.8f);
        imageView.setScaleY(0.8f);
        fwe.s(imageView, eve.t9, aveVar, PorterDuff.Mode.MULTIPLY);
        u31 u31Var = new u31(aveVar, d24Var.getContext(), true);
        u31Var.b = yw3Var;
        o31Var.setButton(u31Var);
        if (eVar != null) {
            w31.g(eVar, o31Var, 1500).j();
        } else {
            w31.f(frameLayout, o31Var, 1500).j();
        }
    }

    @Override // yf7
    public final void o(boolean z) {
        hm5 hm5Var;
        hm5 hm5Var2;
        hm5 hm5Var3;
        hm5 hm5Var4;
        k91 k91Var = (k91) this.b;
        k91Var.finishFragment();
        hm5Var = ((e) k91Var).parentLayout;
        if (hm5Var != null) {
            hm5Var2 = ((e) k91Var).parentLayout;
            if (hm5Var2.getFragmentStack().size() >= 2) {
                hm5Var3 = ((e) k91Var).parentLayout;
                List fragmentStack = hm5Var3.getFragmentStack();
                hm5Var4 = ((e) k91Var).parentLayout;
                e eVar = (e) fragmentStack.get(hm5Var4.getFragmentStack().size() - 2);
                if (eVar instanceof ku1) {
                    ((ku1) eVar).q6(k91Var.T, k91Var.U + 86400, z);
                    return;
                }
                return;
            }
        }
        ku1 ku1Var = k91Var.R;
        if (ku1Var != null) {
            ku1Var.q6(k91Var.T, k91Var.U + 86400, z);
        }
    }

    @Override // yv2
    public final void o0() {
        w04 w04Var = ((d24) this.b).T;
        if (w04Var == null || w04Var.j3 == null) {
            return;
        }
        while (w04Var.j3.size() > 0) {
            v04 v04Var = (v04) w04Var.j3.valueAt(0);
            w04Var.j3.removeAt(0);
            if (v04Var != null) {
                if (v04Var.d.getBackground() instanceof RippleDrawable) {
                    v04Var.d.getBackground().setState(new int[0]);
                }
                v04Var.d.setPressed(false);
            }
        }
    }

    @Override // iv9
    public final xj6 o1() {
        return null;
    }

    @Override // i14
    public final void o2() {
        byte b = this.a;
    }

    @Override // pg8
    public final TextureView p() {
        return null;
    }

    @Override // gb1
    public final boolean q0(String str, za1 za1Var) {
        return false;
    }

    @Override // yv2
    public final bfc r() {
        return null;
    }

    @Override // g33
    public final void r0() {
        ((r23) this.b).d.invalidate();
    }

    @Override // i14
    public final boolean s0() {
        byte b = this.a;
        return false;
    }

    @Override // yv2
    public final boolean t() {
        return false;
    }

    @Override // yv2
    public final boolean t0(dsb dsbVar) {
        if (dsbVar == null) {
            return false;
        }
        ArrayList arrayList = lw3.i;
        StringBuilder sb = new StringBuilder("animated_");
        sb.append(dsbVar.id);
        return arrayList.contains(sb.toString());
    }

    @Override // yv2
    public final boc u() {
        return null;
    }

    @Override // yv2
    public final void v(dsb dsbVar) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(n57.V(dsbVar));
        valueOf.setSpan(new pn(dsbVar, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (pm.g(valueOf)) {
            d24 d24Var = (d24) this.b;
            e eVar = d24Var.c2;
            (eVar != null ? d41.b0(eVar) : new d41(d24Var.r, d24Var.d2)).i(md6.M0(2131751107, null)).j();
        }
    }

    @Override // yv2
    public final String w1(boolean z) {
        d24 d24Var = (d24) this.b;
        if (z) {
            d89 adapter = d24Var.l0.getAdapter();
            m14 m14Var = d24Var.n0;
            if (adapter == m14Var) {
                return m14Var.x;
            }
            return null;
        }
        d89 adapter2 = d24Var.T.getAdapter();
        h14 h14Var = d24Var.W;
        if (adapter2 == h14Var) {
            return h14Var.w;
        }
        return null;
    }

    @Override // iv9
    public final void x(int i) {
        pm.h3(new w82(this, (byte) 7));
    }

    @Override // gb1
    public final String x0() {
        return null;
    }

    @Override // i14
    public final float x1() {
        byte b = this.a;
        return 0.0f;
    }

    @Override // yv2
    public final boolean y() {
        d24 d24Var = (d24) this.b;
        return (d24Var.c2 == null && d24Var.y0) ? false : true;
    }

    @Override // ni2
    public final boolean y0() {
        return true;
    }

    @Override // yv2
    public final void y2(dsb dsbVar) {
        a5c a5cVar;
        d24 d24Var = (d24) this.b;
        int i = 0;
        while (true) {
            if (i >= dsbVar.attributes.size()) {
                a5cVar = null;
                break;
            }
            esb esbVar = dsbVar.attributes.get(i);
            if ((esbVar instanceof msb) && (a5cVar = esbVar.stickerset) != null) {
                break;
            } else {
                i++;
            }
        }
        i2b.C0(d24Var.c2, ut6.e0(d24Var.g1).o0(a5cVar, true), dsbVar);
    }

    @Override // d96
    public final void z(int i, int i2) {
        ((d89) this.b).p(i, i2);
    }

    @Override // i14
    public final boolean z0() {
        EditTextBoldCursor editField;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                jk8 jk8Var = ((s62) obj).v1;
                if (jk8Var == null || (editField = jk8Var.getEditField()) == null) {
                    return false;
                }
                editField.dispatchKeyEvent(new KeyEvent(0, 67));
                return true;
            default:
                kg9 n0 = ((k72) obj).n0();
                if (n0 == null || n0.length() == 0) {
                    return false;
                }
                n0.dispatchKeyEvent(new KeyEvent(0, 67));
                return true;
        }
    }

    private final void L0() {
    }

    private final void O0() {
    }

    private final void d0() {
    }

    private final void e0() {
    }

    private final void g0() {
    }

    private final void h0() {
    }

    private final void i0() {
    }

    @Override // ni2
    public final void P0() {
    }

    @Override // g33
    public final void S2() {
    }

    @Override // ni2
    public final void a1() {
    }

    @Override // f86
    public final void c() {
    }

    @Override // yv2
    public final void l0() {
    }

    @Override // yv2
    public final void m2() {
    }

    @Override // f86
    public final void n() {
    }

    @Override // gb1
    public final void onDismiss() {
    }

    private final void E0(vzc vzcVar) {
    }

    private final void F0(vzc vzcVar) {
    }

    private final void G0(vzc vzcVar) {
    }

    private final void H0(vzc vzcVar) {
    }

    private final void I0(long j) {
    }

    private final void K0(long j) {
    }

    private final void S0(int i) {
    }

    private final void T0(int i) {
    }

    private final void U0(ddf ddfVar) {
    }

    private final void W0(ddf ddfVar) {
    }

    private final void j0(ArrayList arrayList) {
    }

    private final void k0(ArrayList arrayList) {
    }

    @Override // iv9
    public final void L2(ArrayList arrayList) {
    }

    @Override // g33
    public final void R0(boolean z) {
    }

    @Override // yv2
    public final void R2(String str) {
    }

    @Override // yv2
    public final void S1(o6a o6aVar) {
    }

    @Override // yv2
    public final void V0(String str) {
    }

    @Override // yv2
    public final void Y(String str) {
    }

    @Override // z27
    public final void c0(String str) {
    }

    @Override // gb1
    public final void d1(dj7 dj7Var) {
    }

    @Override // g33
    public final void h2(boolean z) {
    }

    @Override // f86
    public final void i(boolean z) {
    }

    @Override // pg8
    public final void s(n57 n57Var) {
    }

    private final void u0(Object obj, Object obj2) {
    }

    private final void v0(Object obj, Object obj2) {
    }

    @Override // yv2
    public final void m1(uzc uzcVar, String str) {
    }

    @Override // ni2
    public final void w(float f, float f2) {
    }

    private final void A0(uzc uzcVar, a5c a5cVar, boolean z) {
    }

    private final void w0(uzc uzcVar, a5c a5cVar, boolean z) {
    }

    @Override // z27
    public final void A(rsb rsbVar, String str, Object obj) {
    }

    @Override // ni2
    public final void B(View view, float f, float f2) {
    }

    @Override // z27
    public final void V(ghb ghbVar, boolean z, int i) {
    }

    @Override // yv2
    public final void l2(CharSequence charSequence, String str, aw1 aw1Var) {
    }

    @Override // ni2
    public final void m(View view, float f, float f2) {
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
    }

    @Override // ni2
    public final void u2(View view, float f, float f2) {
    }

    public yhg(Context context) {
        String e2;
        this.a = (byte) 0;
        l2b a = l2b.a(context);
        this.b = a;
        a.b();
        String e3 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e3) || (e2 = a.e(l2b.f("googleSignInOptions", e3))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e2);
        } catch (JSONException unused) {
        }
    }

    public yhg(jk2 jk2Var) {
        this.a = (byte) 22;
        Charset charset = ht5.a;
        this.b = jk2Var;
        jk2Var.a = this;
    }

    public yhg(boolean z) {
        this.a = (byte) 7;
        this.b = new AtomicBoolean(z);
    }

    public /* synthetic */ yhg(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void B0(View view, dsb dsbVar, String str, Object obj, j57 j57Var, boolean z, int i) {
    }

    private final void C0(View view, dsb dsbVar, String str, Object obj, j57 j57Var, boolean z, int i) {
    }

    private final void n0(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    private final void p0(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }
}
