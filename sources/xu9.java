// default package

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.provider.Settings;
import android.text.SpannableStringBuilder;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.widget.TextView;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xu9 implements bk, r87, yw0, q6a, zsa, v81, vmb, vyb, xj1, r77, ab4, o3a, j63, mg6, y2a, g5a, al2, vy7 {
    public static xu9 c;
    public static final yu9 d = new yu9(0, 0, 0, false, false);
    public static final Object e = new Object();
    public static volatile xu9 f;
    public final /* synthetic */ byte a;
    public Object b;

    public xu9(byte b) {
        this.a = b;
        switch (b) {
            case 22:
                this.b = new n19(ny4.l, (byte) 4);
                break;
            default:
                this.b = new jj2[jk.values().length];
                break;
        }
    }

    public static synchronized xu9 I() {
        xu9 xu9Var;
        synchronized (xu9.class) {
            xu9Var = c;
            if (xu9Var == null) {
                xu9Var = new xu9((byte) 0, false);
                c = xu9Var;
            }
        }
        return xu9Var;
    }

    public static xu9 J(Context context) {
        xu9 xu9Var;
        synchronized (e) {
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                xu9 xu9Var2 = new xu9((byte) 1, false);
                dq4 dq4Var = new dq4((byte) 9);
                dq4Var.b = applicationContext;
                dq4Var.c = applicationContext.getContentResolver();
                xu9Var2.b = dq4Var;
                f = xu9Var2;
            }
            xu9Var = f;
        }
        return xu9Var;
    }

    @Override // bk
    public final void A(int i, int i2, boolean z) {
        switch (this.a) {
            case 2:
                b1 b1Var = (b1) this.b;
                b1Var.h1(i, i2, z);
                b1Var.dismiss();
                break;
            default:
                bm.g3(new be((Object) this, i, (byte) 7), 50L);
                break;
        }
    }

    @Override // vy7
    public final void B(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        kl4 kl4Var = (kl4) this.b;
        Handler handler = kl4Var.B0;
        qw3 qw3Var = kl4Var.C0;
        handler.removeCallbacks(qw3Var);
        TextView textView = kl4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(qw3Var, 2000L);
    }

    @Override // vyb
    public final void C(boolean z) {
        iwb iwbVar;
        iwb iwbVar2;
        hj1 hj1Var = (hj1) this.b;
        iwbVar = ((e) hj1Var).resourceProvider;
        if (iwbVar instanceof gj1) {
            iwbVar2 = ((e) hj1Var).resourceProvider;
            hj1 hj1Var2 = ((gj1) iwbVar2).a;
            hj1Var2.K = !hj1Var2.K;
            hj1Var2.k1();
            hj1Var2.g1(false);
        }
        hj1Var.b1(b(), false);
        hj1Var.g1(false);
    }

    @Override // ab4
    public final void D(float f2, int i) {
        qa2 qa2Var = (qa2) this.b;
        qa2Var.c.setLayerType(0, null);
        if (f2 == 0.0f && !qa2Var.P) {
            qa2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                qa2Var.F.setFocusableInTouchMode(false);
            }
        }
        dv7.e().k(dv7.m1, 512);
    }

    @Override // o3a
    public final boolean D1(int i) {
        return true;
    }

    public final d83 E() {
        Context context = (Context) this.b;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        d83 d83Var = new d83();
        d83Var.a = bs3.a(gnd.a);
        u9 u9Var = new u9(context);
        d83Var.b = u9Var;
        byte b = 10;
        d83Var.c = bs3.a(new kt4(u9Var, new j43(u9Var, (byte) 0), b));
        u9 u9Var2 = d83Var.b;
        d83Var.d = new dk9((Object) u9Var2, (byte) 4);
        f59 a = bs3.a(new kt4((Object) d83Var.d, (Object) bs3.a(new j43(u9Var2, (byte) 1)), (byte) 26));
        d83Var.e = a;
        egf egfVar = new egf((byte) 25);
        u9 u9Var3 = d83Var.b;
        kv9 kv9Var = new kv9((Object) u9Var3, (Object) a, (Object) egfVar, (byte) 3);
        f59 f59Var = d83Var.a;
        f59 f59Var2 = d83Var.c;
        d83Var.f = bs3.a(new kv9(new ao2(f59Var, f59Var2, kv9Var, a, a, (byte) 4), new d6c(u9Var3, f59Var2, a, kv9Var, f59Var, a, a), new uga(f59Var, a, kv9Var, a, false, (byte) 20), b));
        return d83Var;
    }

    @Override // o3a
    public final wn6 E0() {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x033b, code lost:
    
        throw vr4.a();
     */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0397 A[LOOP:21: B:146:0x022e->B:193:0x0397, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0362 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ec3 F(hl4 hl4Var) {
        sm7 sm7Var;
        b74 b74Var;
        int i;
        int f2;
        int f3;
        omc D = hl4Var.D();
        b74 b74Var2 = hl4Var.C().a;
        wr4 C = hl4Var.C();
        omc D2 = hl4Var.D();
        int i2 = js8.G(8)[C.b];
        al0 al0Var = (al0) hl4Var.b;
        int i3 = al0Var.b;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                if (lu2.a(i2, i5, i6)) {
                    al0Var.a(i6, i5);
                }
            }
        }
        int i7 = 2;
        int i8 = D2.a << 2;
        int i9 = i8 + 17;
        int i10 = D2.d;
        al0 al0Var2 = new al0(i9, i9);
        al0Var2.d(0, 0, 9, 9);
        int i11 = i8 + 9;
        al0Var2.d(i11, 0, 8, 9);
        al0Var2.d(0, i11, 9, 8);
        int[] iArr = D2.b;
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = iArr[i12] - 2;
            int i14 = i7;
            for (int i15 = i4; i15 < length; i15++) {
                if ((i12 != 0 || (i15 != 0 && i15 != length - 1)) && (i12 != length - 1 || i15 != 0)) {
                    al0Var2.d(iArr[i15] - 2, i13, 5, 5);
                }
            }
            i12++;
            i7 = i14;
            i4 = 0;
        }
        int i16 = i7;
        int i17 = 6;
        int i18 = 1;
        al0Var2.d(6, 9, 1, i8);
        al0Var2.d(9, 6, i8, 1);
        if (D2.a > 6) {
            int i19 = i8 + 6;
            al0Var2.d(i19, 0, 3, 6);
            al0Var2.d(0, i19, 6, 3);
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
                    if (!al0Var2.b(i30, i26)) {
                        i23++;
                        i24 <<= 1;
                        if (al0Var.b(i30, i26)) {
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
            throw vr4.a();
        }
        if (i10 != D.d) {
            mc8.i();
            return null;
        }
        nj0 nj0Var = D.c[b74Var2.ordinal()];
        nmc[] nmcVarArr = (nmc[]) nj0Var.b;
        byte b = nj0Var.a;
        int i32 = 0;
        for (nmc nmcVar : nmcVarArr) {
            i32 += nmcVar.a;
        }
        nj0[] nj0VarArr = new nj0[i32];
        int i33 = 0;
        for (nmc nmcVar2 : nmcVarArr) {
            int i34 = 0;
            while (i34 < nmcVar2.a) {
                byte b2 = nmcVar2.b;
                nj0VarArr[i33] = new nj0(b2, new byte[b + b2]);
                i34++;
                i33++;
            }
        }
        int length2 = ((byte[]) nj0VarArr[0].b).length;
        int i35 = i32 - 1;
        while (i35 >= 0 && ((byte[]) nj0VarArr[i35].b).length != length2) {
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
                ((byte[]) nj0VarArr[i41].b)[i38] = bArr[i40];
                i41++;
                i40++;
            }
            i38++;
            i39 = i40;
        }
        int i42 = i36;
        while (i42 < i33) {
            ((byte[]) nj0VarArr[i42].b)[i37] = bArr[i39];
            i42++;
            i39++;
        }
        boolean z2 = false;
        int length3 = ((byte[]) nj0VarArr[0].b).length;
        while (i37 < length3) {
            int i43 = i39;
            int i44 = 0;
            while (i44 < i33) {
                ((byte[]) nj0VarArr[i44].b)[i44 < i36 ? i37 : i37 + 1] = bArr[i43];
                i44++;
                i43++;
            }
            i37++;
            i39 = i43;
        }
        int i45 = 0;
        for (int i46 = 0; i46 < i32; i46++) {
            i45 += nj0VarArr[i46].a;
        }
        byte[] bArr2 = new byte[i45];
        int i47 = 0;
        int i48 = 0;
        int i49 = 0;
        while (i48 < i32) {
            nj0 nj0Var2 = nj0VarArr[i48];
            byte[] bArr3 = (byte[]) nj0Var2.b;
            byte b3 = nj0Var2.a;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i50 = 0; i50 < length4; i50++) {
                iArr2[i50] = bArr3[i50] & 255;
            }
            try {
                int o2 = ((n19) this.b).o2(iArr2, bArr3.length - b3);
                for (int i51 = 0; i51 < b3; i51++) {
                    bArr3[i51] = (byte) iArr2[i51];
                }
                i47 += o2;
                int i52 = i49;
                int i53 = 0;
                while (i53 < b3) {
                    bArr2[i52] = bArr3[i53];
                    i53++;
                    i52++;
                }
                i48++;
                i49 = i52;
            } catch (og9 unused) {
                ti2 ti2Var = ti2.c;
                if (gd9.a) {
                    throw new ti2();
                }
                throw ti2.c;
            }
        }
        bl0 bl0Var = new bl0(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(i31);
        int i54 = -1;
        int i55 = -1;
        boolean z3 = false;
        boolean z4 = false;
        vl1 vl1Var = null;
        while (true) {
            try {
                int d2 = bl0Var.d();
                sm7 sm7Var2 = sm7.c;
                if (d2 < 4 || (f3 = bl0Var.f(4)) == 0) {
                    sm7Var = sm7Var2;
                } else if (f3 == 1) {
                    sm7Var = sm7.d;
                } else if (f3 == 2) {
                    sm7Var = sm7.e;
                } else if (f3 == 3) {
                    sm7Var = sm7.f;
                } else if (f3 == 4) {
                    sm7Var = sm7.h;
                } else if (f3 == 5) {
                    sm7Var = sm7.s;
                } else if (f3 == 7) {
                    sm7Var = sm7.n;
                } else if (f3 == 8) {
                    sm7Var = sm7.r;
                } else if (f3 == 9) {
                    sm7Var = sm7.w;
                } else {
                    if (f3 != 13) {
                        throw new IllegalArgumentException();
                    }
                    sm7Var = sm7.x;
                }
                int ordinal = sm7Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 3) {
                        b74Var = b74Var2;
                        i = 1;
                        if (bl0Var.d() < 16) {
                            throw vr4.a();
                        }
                        i54 = bl0Var.f(8);
                        i55 = bl0Var.f(8);
                    } else if (ordinal == 5) {
                        b74Var = b74Var2;
                        i = 1;
                        int f4 = bl0Var.f(8);
                        if ((f4 & 128) == 0) {
                            f2 = f4 & dv7.K1;
                        } else if ((f4 & dv7.V2) == 128) {
                            f2 = ((f4 & 63) << 8) | bl0Var.f(8);
                        } else {
                            if ((f4 & dv7.A3) != 192) {
                                throw vr4.a();
                            }
                            f2 = ((f4 & 31) << 16) | bl0Var.f(16);
                        }
                        HashMap hashMap = vl1.c;
                        if (f2 < 0 || f2 >= 900) {
                            break;
                        }
                        vl1Var = (vl1) vl1.c.get(Integer.valueOf(f2));
                        if (vl1Var == null) {
                            throw vr4.a();
                        }
                    } else if (ordinal == 7) {
                        b74Var = b74Var2;
                        i = 1;
                        z3 = true;
                        z2 = true;
                    } else if (ordinal == 8) {
                        b74Var = b74Var2;
                        i = 1;
                        z3 = true;
                        z4 = true;
                    } else if (ordinal != 9) {
                        int f5 = bl0Var.f(sm7Var.a(D));
                        int ordinal2 = sm7Var.ordinal();
                        b74Var = b74Var2;
                        if (ordinal2 == 1) {
                            qu7.e(bl0Var, sb, f5);
                        } else if (ordinal2 == 2) {
                            qu7.a(bl0Var, sb, f5, z3);
                        } else if (ordinal2 == 4) {
                            qu7.b(bl0Var, sb, f5, vl1Var, arrayList);
                        } else {
                            if (ordinal2 != 6) {
                                throw vr4.a();
                            }
                            qu7.d(bl0Var, sb, f5);
                        }
                    } else {
                        b74Var = b74Var2;
                        int f6 = bl0Var.f(4);
                        int f7 = bl0Var.f(sm7Var.a(D));
                        i = 1;
                        if (f6 == 1) {
                            qu7.c(bl0Var, sb, f7);
                        }
                    }
                    if (sm7Var != sm7Var2) {
                        ec3 ec3Var = new ec3(bArr2, sb.toString(), arrayList.isEmpty() ? null : arrayList, b74Var.toString(), i54, i55, vl1Var != null ? z2 ? 4 : z4 ? 6 : 2 : z2 ? 3 : z4 ? 5 : i);
                        ec3Var.d = Integer.valueOf(i47);
                        return ec3Var;
                    }
                    b74Var2 = b74Var;
                } else {
                    b74Var = b74Var2;
                }
                i = 1;
                if (sm7Var != sm7Var2) {
                }
            } catch (IllegalArgumentException unused2) {
                throw vr4.a();
            }
        }
    }

    @Override // r77
    public final void G0(int i, int i2, CharSequence charSequence, boolean z) {
        f32 f32Var = (f32) this.b;
        if (f32Var.j0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(f32Var.j0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                dy3.l(spannableStringBuilder, f32Var.j0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            f32Var.j0().setText(spannableStringBuilder);
            f32Var.j0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    @Override // al2
    public final void H(float f2, float f3) {
        jq5 jq5Var;
        jq5Var = ((e) ((ul3) this.b).e0).parentLayout;
        ((ActionBarLayout) jq5Var).p();
    }

    @Override // r87
    public final boolean I0(y77 y77Var) {
        switch (this.a) {
            case 3:
                d9 d9Var = (d9) this.b;
                if (y77Var != d9Var.c) {
                    c87 c87Var = ((nmb) y77Var).A;
                    r87 r87Var = d9Var.e;
                    if (r87Var != null) {
                        return r87Var.I0(y77Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((aq) this.b).f.getCallback();
                if (callback == null) {
                    return true;
                }
                callback.onMenuOpened(dv7.s1, y77Var);
                return true;
        }
    }

    public final boolean K(j47 j47Var) {
        dq4 dq4Var = (dq4) this.b;
        m47 m47Var = j47Var.a;
        dq4Var.getClass();
        int i = m47Var.c;
        String str = m47Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 == 23 && str.equals("android.media.session.MediaController")) {
                return true;
            }
            ApplicationInfo applicationInfo = ((Context) dq4Var.b).getPackageManager().getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                if (i2 < 28) {
                    i = applicationInfo.uid;
                }
                if (i == 1000 || i == Process.myUid() || dq4Var.x(m47Var, "android.permission.STATUS_BAR_SERVICE") || dq4Var.x(m47Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                    return true;
                }
                String string = Settings.Secure.getString((ContentResolver) dq4Var.c, "enabled_notification_listeners");
                if (string != null) {
                    for (String str2 : string.split(":")) {
                        ComponentName unflattenFromString = ComponentName.unflattenFromString(str2);
                        if (unflattenFromString != null && unflattenFromString.getPackageName().equals(str)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            ood.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    public final void L(int i, Object obj, c2a c2aVar) {
        xm2 xm2Var = (xm2) this.b;
        xm2Var.A(i, 3);
        c2aVar.g((p3) obj, xm2Var.a);
        xm2Var.A(i, 4);
    }

    @Override // y2a
    public final boolean U(int i, View view) {
        return false;
    }

    @Override // al2
    public final boolean U0(float f2, float f3) {
        return ((ul3) this.b).e0.isInPreviewMode();
    }

    @Override // al2
    public final boolean V0(View view, float f2, float f3) {
        return false;
    }

    @Override // j63
    public final void X() {
        ((u53) this.b).d.invalidate();
    }

    @Override // o3a
    public final wn6 Z0() {
        return null;
    }

    @Override // al2
    public final boolean Z1() {
        return false;
    }

    @Override // y2a
    public final void a(float f2) {
        li3 li3Var = (li3) this.b;
        ki3[] ki3VarArr = li3Var.f;
        if (f2 != 1.0f || ki3VarArr[1].getVisibility() == 0) {
            if (li3Var.r) {
                ki3VarArr[0].setTranslationX((-f2) * r6.getMeasuredWidth());
                ki3VarArr[1].setTranslationX(ki3VarArr[0].getMeasuredWidth() - (f2 * ki3VarArr[0].getMeasuredWidth()));
            } else {
                ki3VarArr[0].setTranslationX(r6.getMeasuredWidth() * f2);
                ki3VarArr[1].setTranslationX((f2 * ki3VarArr[0].getMeasuredWidth()) - ki3VarArr[0].getMeasuredWidth());
            }
            if (f2 == 1.0f) {
                ki3 ki3Var = ki3VarArr[0];
                ki3VarArr[0] = ki3VarArr[1];
                ki3VarArr[1] = ki3Var;
                ki3Var.setVisibility(8);
            }
        }
    }

    @Override // vyb
    public final boolean b() {
        iwb iwbVar;
        iwb iwbVar2;
        hj1 hj1Var = (hj1) this.b;
        iwbVar = ((e) hj1Var).resourceProvider;
        if (iwbVar == null) {
            return nwb.I.o();
        }
        iwbVar2 = ((e) hj1Var).resourceProvider;
        return iwbVar2.b();
    }

    @Override // y2a
    public final void c(int i, boolean z) {
        li3 li3Var = (li3) this.b;
        ki3[] ki3VarArr = li3Var.f;
        if (ki3VarArr[0].f == i) {
            return;
        }
        li3Var.x = i == li3Var.e.getFirstTabId();
        ki3 ki3Var = ki3VarArr[1];
        ki3Var.f = i;
        ki3Var.setVisibility(0);
        li3Var.r0(true);
        li3Var.r = z;
    }

    @Override // v81
    public final void clear() {
        ((i81) this.b).i0();
    }

    @Override // r87
    public final void e(y77 y77Var, boolean z) {
        switch (this.a) {
            case 3:
                if (y77Var instanceof nmb) {
                    ((nmb) y77Var).z.k().c(false);
                }
                r87 r87Var = ((d9) this.b).e;
                if (r87Var != null) {
                    r87Var.e(y77Var, z);
                    break;
                }
                break;
            default:
                ((aq) this.b).g(y77Var);
                break;
        }
    }

    @Override // al2
    public final boolean e0() {
        return true;
    }

    @Override // mg6
    public final void f() {
        r83 r83Var = (r83) this.b;
        r83Var.F.f();
        IOException iOException = r83Var.H;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // g5a
    public final void finish() {
        Point point = bm.q;
        if (point.x > point.y) {
            ((bm3) this.b).finishPreviewFragment();
        }
    }

    @Override // vmb
    public final int g(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // r77
    public final Paint.FontMetricsInt g0() {
        return ((f32) this.b).N1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override // q6a
    public final CharSequence getContentDescription() {
        q30 q30Var = (q30) this.b;
        return kh6.a0("AccDescrPlayerDuration", null, 2131754801, kh6.G(q30Var.s2 / 60, "Minutes", new Object[0]) + ' ' + kh6.G(q30Var.s2 % 60, "Seconds", new Object[0]), kh6.G(q30Var.t2 / 60, "Minutes", new Object[0]) + ' ' + kh6.G(q30Var.t2 % 60, "Seconds", new Object[0]));
    }

    @Override // al2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // g5a
    public final void h(float f2) {
        Point point = bm.q;
        if (point.x > point.y) {
            ((bm3) this.b).movePreviewFragment(f2);
        }
    }

    @Override // vmb
    public final long i(int i) {
        p5f.f(i == 0);
        return 0L;
    }

    @Override // q6a
    public final int i0() {
        return 0;
    }

    @Override // v81
    public final void k(c81 c81Var, l81 l81Var, boolean z) {
        HashSet hashSet;
        int i;
        i81 i81Var = (i81) this.b;
        if (c81Var == null) {
            if (l81Var != null) {
                i81Var.e0.i(l81Var);
                i81Var.N.e();
                i81Var.x0();
                return;
            }
            return;
        }
        if (i81Var.e0.j.size() > 0 || z) {
            m81 m81Var = i81Var.e0;
            HashSet hashSet2 = m81Var.j;
            HashSet hashSet3 = m81Var.l;
            long j = c81Var.a;
            SparseArray sparseArray = c81Var.d;
            if (hashSet3.contains(Long.valueOf(j))) {
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    ArrayList arrayList = ((d81) sparseArray.valueAt(i2)).b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        l81 l81Var2 = (l81) obj;
                        if (hashSet2.remove(l81Var2)) {
                            m81Var.k -= l81Var2.c;
                        }
                    }
                }
            } else {
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    ArrayList arrayList2 = ((d81) sparseArray.valueAt(i4)).b;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        l81 l81Var3 = (l81) obj2;
                        if (hashSet2.add(l81Var3)) {
                            m81Var.k += l81Var3.c;
                        }
                    }
                }
            }
            m81Var.c();
            i81Var.N.e();
            i81Var.x0();
            return;
        }
        if (i81Var.H <= 0 || i81Var.getParentActivity() == null) {
            return;
        }
        c81Var.getClass();
        m81 m81Var2 = new m81(true);
        SparseArray sparseArray2 = c81Var.d;
        Object obj3 = sparseArray2.get(0);
        ArrayList arrayList3 = m81Var2.d;
        if (obj3 != null) {
            arrayList3.addAll(((d81) sparseArray2.get(0)).b);
        }
        if (sparseArray2.get(1) != null) {
            arrayList3.addAll(((d81) sparseArray2.get(1)).b);
        }
        Object obj4 = sparseArray2.get(2);
        ArrayList arrayList4 = m81Var2.e;
        if (obj4 != null) {
            arrayList4.addAll(((d81) sparseArray2.get(2)).b);
        }
        Object obj5 = sparseArray2.get(3);
        ArrayList arrayList5 = m81Var2.f;
        if (obj5 != null) {
            arrayList5.addAll(((d81) sparseArray2.get(3)).b);
        }
        Object obj6 = sparseArray2.get(4);
        ArrayList arrayList6 = m81Var2.g;
        if (obj6 != null) {
            arrayList6.addAll(((d81) sparseArray2.get(4)).b);
        }
        int i6 = 0;
        while (true) {
            int size3 = arrayList3.size();
            hashSet = m81Var2.j;
            if (i6 >= size3) {
                break;
            }
            hashSet.add((l81) arrayList3.get(i6));
            if (((l81) arrayList3.get(i6)).d == 0) {
                m81Var2.r += ((l81) arrayList3.get(i6)).c;
                i = i6;
            } else {
                i = i6;
                m81Var2.s += ((l81) arrayList3.get(i)).c;
            }
            i6 = i + 1;
        }
        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
            hashSet.add((l81) arrayList4.get(i7));
            m81Var2.t += ((l81) arrayList4.get(i7)).c;
        }
        for (int i8 = 0; i8 < arrayList5.size(); i8++) {
            hashSet.add((l81) arrayList5.get(i8));
            m81Var2.u += ((l81) arrayList5.get(i8)).c;
        }
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            hashSet.add((l81) arrayList6.get(i9));
            m81Var2.v += ((l81) arrayList6.get(i9)).c;
        }
        m81Var2.m = true;
        m81Var2.n = true;
        m81Var2.o = true;
        m81Var2.p = true;
        m81Var2.q = true;
        byte b = 14;
        Collections.sort(arrayList3, new wa(b));
        Collections.sort(arrayList4, new wa(b));
        Collections.sort(arrayList5, new wa(b));
        Collections.sort(arrayList6, new wa(b));
        Collections.sort(m81Var2.h, new wa(b));
        nh3 nh3Var = new nh3(i81Var, c81Var, m81Var2, new i37(i81Var, c81Var, (byte) 10));
        i81Var.a0 = nh3Var;
        i81Var.showDialog(nh3Var);
    }

    @Override // zsa
    public final float l0() {
        yv5 yv5Var;
        yv5Var = ((e) ((ju0) this.b)).mSystemInsets;
        return k10.d(9.66f, nh0.h(yv5Var.b), 0);
    }

    @Override // vmb
    public final List m(long j) {
        return j >= 0 ? (List) this.b : Collections.EMPTY_LIST;
    }

    @Override // q6a
    public final void n(boolean z, float f2) {
        if (z) {
            MediaController.z().k0(MediaController.z().v0, f2);
        }
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var == null || !pa7Var.J3()) {
            return;
        }
        ((q30) this.b).R0(pa7Var, false);
    }

    @Override // g5a
    public final void o(yh3 yh3Var) {
        ((bm3) this.b).c5(yh3Var);
    }

    @Override // zsa
    public final int o0() {
        yv5 yv5Var;
        yv5Var = ((e) ((ju0) this.b)).mSystemInsets;
        return yv5Var.d;
    }

    @Override // o3a
    public final void p(int i) {
        bm.f3(new ab2(this, (byte) 7));
    }

    @Override // vmb
    public final int q() {
        return 1;
    }

    @Override // vyb
    public final boolean s() {
        return false;
    }

    @Override // ab4
    public final void t(int i, float f2, float f3, bb4 bb4Var) {
        ((qa2) this.b).j0(f2);
    }

    @Override // xj1
    public final void u(boolean z) {
        ((pwc) this.b).setLanguagePillHidden(z);
    }

    @Override // xj1
    public final void v(RectF rectF) {
        rectF.set(((pwc) this.b).T);
    }

    @Override // zsa
    public final void x(boolean z) {
        nn0 nn0Var = ((ju0) this.b).s;
        if (nn0Var != null) {
            nn0Var.a(z, true);
        }
    }

    @Override // v81
    public final void y() {
        i81 i81Var = (i81) this.b;
        m81 m81Var = i81Var.e0;
        if (m81Var == null || m81Var.j.size() <= 0) {
            return;
        }
        i81Var.e0.d();
        u71 u71Var = i81Var.N;
        if (u71Var != null) {
            u71Var.f(false);
            i81Var.N.e();
        }
    }

    @Override // xj1
    public final View z() {
        return (pwc) this.b;
    }

    @Override // j63
    public final void F0() {
    }

    @Override // y2a
    public final void d() {
    }

    @Override // v81
    public final void dismiss() {
    }

    @Override // al2
    public final void p0() {
    }

    @Override // q6a
    public final void w() {
    }

    @Override // al2
    public final void x0() {
    }

    @Override // r77
    public final void M0(String str) {
    }

    @Override // o3a
    public final void Y1(ArrayList arrayList) {
    }

    @Override // j63
    public final void j0(boolean z) {
    }

    @Override // j63
    public final void z0(boolean z) {
    }

    public /* synthetic */ xu9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public xu9(xm2 xm2Var) {
        this.a = (byte) 18;
        Charset charset = cx5.a;
        this.b = xm2Var;
        xm2Var.a = this;
    }

    public xu9(TextView textView) {
        this.a = (byte) 28;
        this.b = new m14(textView);
    }

    public /* synthetic */ xu9(byte b, boolean z) {
        this.a = b;
    }

    @Override // al2
    public final void l(float f2, float f3) {
    }

    @Override // al2
    public final void E1(View view, float f2, float f3) {
    }

    @Override // r77
    public final void G(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override // al2
    public final void j(View view, float f2, float f3) {
    }

    @Override // al2
    public final void r(View view, float f2, float f3) {
    }

    @Override // r77
    public final void u0(TLRPC.TL_document tL_document, String str, Object obj) {
    }
}
