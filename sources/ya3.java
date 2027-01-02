// default package

import android.content.ClipDescription;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.SpannableString;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.util.Log;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ya3 implements iv9, i14, yt7, do4, u9, qrf, cl5, jl5, q34, zfa, s08, gb2, smf {
    public final /* synthetic */ byte a;
    public Object b;

    public ya3(byte b) {
        this.a = b;
        switch (b) {
            case 15:
                this.b = new r18(10);
                break;
            case 19:
                this.b = xp5.p();
                break;
            case 21:
                this.b = Collections.newSetFromMap(new WeakHashMap());
                break;
            case 23:
                this.b = new LinkedHashMap(0, 0.75f, true);
                break;
            default:
                this.b = new oq5();
                break;
        }
    }

    public static i96 F(Looper looper, Object obj, String str) {
        c7i.i(obj, "Listener must not be null");
        c7i.i(looper, "Looper must not be null");
        return new i96(looper, obj, str);
    }

    public static void S(String str, TreeMap treeMap) {
        String[] split = str.split(":", 2);
        if (split.length < 2) {
            return;
        }
        String trim = split[0].trim();
        String trim2 = split[1].trim();
        List list = (List) treeMap.get(trim);
        if (list == null) {
            list = new ArrayList();
            treeMap.put(trim, list);
        }
        list.add(trim2);
    }

    @Override // gb2
    public final boolean A0() {
        return c();
    }

    @Override // do4
    public final Cursor B(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e) {
            Log.w("FontsProvider", "Unable to query the content provider", e);
            return null;
        }
    }

    @Override // i14
    public final void B1() {
        e eVar = ((zu3) this.b).h;
        if (eVar == null) {
            new gn8((e) new sv0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new gn8(eVar, 11, false));
        }
    }

    @Override // gb2
    public final boolean B2(long j) {
        return false;
    }

    @Override // gb2
    public final String D(long j) {
        return null;
    }

    @Override // i14
    public final void D0(String str) {
        uu3 uu3Var = ((zu3) this.b).a;
        int selectionEnd = uu3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = lw3.m(str, uu3Var.getPaint().getFontMetricsInt(), false, null, 0);
            uu3Var.setText(uu3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            uu3Var.setSelection(length, length);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x003b, code lost:
    
        if (r2 == 1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0040, code lost:
    
        if (r2 == 3) goto L18;
     */
    @Override // yt7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D1(Object obj) {
        Integer num = (Integer) obj;
        pi4 pi4Var = (pi4) this.b;
        Handler handler = pi4Var.E0;
        zq3 zq3Var = pi4Var.F0;
        handler.removeCallbacks(zq3Var);
        int intValue = num.intValue();
        if (pi4Var.J0 != null) {
            int i = pi4Var.G0.w;
            Context n = pi4Var.n();
            Drawable drawable = null;
            if (n == null) {
                Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
            } else {
                int i2 = R.drawable.fingerprint_dialog_fp_icon;
                if (i != 0 || intValue != 1) {
                    if (i == 1 && intValue == 2) {
                        i2 = R.drawable.fingerprint_dialog_error;
                    } else {
                        if (i == 2) {
                        }
                        if (i == 1) {
                        }
                    }
                }
                drawable = n.getDrawable(i2);
            }
            if (drawable != null) {
                pi4Var.J0.setImageDrawable(drawable);
                if ((i != 0 || intValue != 1) && ((i == 1 && intValue == 2) || (i == 2 && intValue == 1))) {
                    ni4.a(drawable);
                }
                pi4Var.G0.w = intValue;
            }
        }
        int intValue2 = num.intValue();
        TextView textView = pi4Var.K0;
        if (textView != null) {
            textView.setTextColor(intValue2 == 2 ? pi4Var.H0 : pi4Var.I0);
        }
        handler.postDelayed(zq3Var, 2000L);
    }

    @Override // i14
    public final int G() {
        return 0;
    }

    @Override // u9
    public final void H(Object obj) {
        t9 t9Var = (t9) obj;
        uq4 uq4Var = (uq4) this.b;
        qq4 qq4Var = (qq4) uq4Var.F.pollLast();
        if (qq4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = qq4Var.a;
        int i = qq4Var.b;
        sp4 z = uq4Var.c.z(str);
        if (z != null) {
            z.x(i, t9Var.a, t9Var.b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // gb2
    public final boolean I0(nb2 nb2Var, boolean z) {
        return false;
    }

    @Override // gb2
    public final boolean I2(n57 n57Var) {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x020f, code lost:
    
        r7[r19] = r7[2];
        r3 = r17;
        r2 = r19;
        r0 = r20;
        r1 = r21;
        r8 = -1;
        r11 = 3;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x020e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x020f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0209  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final uk J(float f, float f2, int i, int i2) {
        float f3;
        char c;
        int i3;
        int i4;
        int i5;
        gl0 gl0Var;
        int i6;
        int i7;
        int i8;
        int i9;
        float f4;
        gl0 gl0Var2;
        uk ukVar;
        int i10 = (int) (f2 * f);
        int i11 = 0;
        int max = Math.max(0, i - i10);
        gl0 gl0Var3 = (gl0) this.b;
        int i12 = gl0Var3.a;
        int i13 = gl0Var3.b;
        boolean z = true;
        int min = Math.min(i12 - 1, i + i10) - max;
        float f5 = 3.0f;
        float f6 = f * 3.0f;
        if (min < f6) {
            throw rp7.a();
        }
        int max2 = Math.max(0, i2 - i10);
        int min2 = Math.min(i13 - 1, i2 + i10) - max2;
        if (min2 < f6) {
            throw rp7.a();
        }
        char c2 = 5;
        ArrayList arrayList = new ArrayList(5);
        int i14 = 3;
        int[] iArr = new int[3];
        int i15 = min + max;
        int i16 = (min2 / 2) + max2;
        int[] iArr2 = new int[3];
        int i17 = 0;
        while (i17 < min2) {
            int i18 = ((i17 & 1) == 0 ? (i17 + 1) / 2 : -((i17 + 1) / 2)) + i16;
            boolean z2 = z;
            int c3 = gl0Var3.c(max, i18, i11);
            if (c3 >= i15) {
                i3 = min2;
                i4 = max;
                i5 = i11;
                gl0Var = gl0Var3;
                f3 = f5;
            } else {
                f3 = f5;
                int i19 = -1;
                int c4 = gl0Var3.c(c3, i18, -1);
                if (c4 >= i15) {
                    i3 = min2;
                    i4 = max;
                    i5 = i11;
                    gl0Var = gl0Var3;
                } else {
                    c = c2;
                    int min3 = Math.min(gl0Var3.c(c4, i18, i11), i15);
                    iArr2[i11] = min3 - c4;
                    while (min3 < i15) {
                        int min4 = Math.min(gl0Var3.c(min3, i18, i19), i15);
                        iArr2[z2 ? 1 : 0] = min4 - min3;
                        if (min4 >= i15) {
                            break;
                        }
                        min3 = Math.min(gl0Var3.c(min4, i18, i11), i15);
                        iArr2[2] = min3 - min4;
                        float f7 = f / 2.0f;
                        int i20 = i11;
                        while (true) {
                            if (i20 >= i14) {
                                int i21 = iArr2[i11];
                                int i22 = iArr2[z2 ? 1 : 0];
                                int i23 = i21 + i22 + iArr2[2];
                                i6 = i11;
                                float f8 = (min3 - r18) - (i22 / 2.0f);
                                int i24 = (int) f8;
                                int i25 = i22 << 1;
                                iArr[i6] = i6;
                                iArr[z2 ? 1 : 0] = i6;
                                iArr[2] = i6;
                                i7 = min2;
                                int i26 = i18;
                                while (i26 >= 0 && gl0Var3.b(i24, i26)) {
                                    i8 = i26;
                                    int i27 = iArr[z2 ? 1 : 0];
                                    if (i27 > i25) {
                                        break;
                                    }
                                    iArr[z2 ? 1 : 0] = i27 + 1;
                                    i26 = i8 - 1;
                                }
                                i8 = i26;
                                if (i8 >= 0 && iArr[z2 ? 1 : 0] <= i25) {
                                    int i28 = i8;
                                    while (i28 >= 0 && !gl0Var3.b(i24, i28)) {
                                        int i29 = i28;
                                        int i30 = iArr[i6];
                                        if (i30 > i25) {
                                            break;
                                        }
                                        iArr[i6] = i30 + 1;
                                        i28 = i29 - 1;
                                    }
                                    if (iArr[i6] <= i25) {
                                        int i31 = i18 + 1;
                                        while (i31 < i13 && gl0Var3.b(i24, i31)) {
                                            i9 = max;
                                            int i32 = iArr[z2 ? 1 : 0];
                                            if (i32 > i25) {
                                                break;
                                            }
                                            iArr[z2 ? 1 : 0] = i32 + 1;
                                            i31++;
                                            max = i9;
                                        }
                                        i9 = max;
                                        if (i31 != i13 && iArr[z2 ? 1 : 0] <= i25) {
                                            while (i31 < i13 && !gl0Var3.b(i24, i31)) {
                                                int i33 = iArr[2];
                                                if (i33 > i25) {
                                                    break;
                                                }
                                                iArr[2] = i33 + 1;
                                                i31++;
                                            }
                                            int i34 = iArr[2];
                                            if (i34 <= i25 && Math.abs(((iArr[i6] + iArr[z2 ? 1 : 0]) + i34) - i23) * 5 < (i23 << 1)) {
                                                for (int i35 = i6; i35 < 3; i35++) {
                                                    if (Math.abs(f - iArr[i35]) < f7) {
                                                    }
                                                }
                                                f4 = (i31 - iArr[2]) - (iArr[z2 ? 1 : 0] / 2.0f);
                                                if (Float.isNaN(f4)) {
                                                    gl0Var2 = gl0Var3;
                                                } else {
                                                    float f9 = ((iArr2[i6] + iArr2[z2 ? 1 : 0]) + iArr2[2]) / f3;
                                                    int size = arrayList.size();
                                                    int i36 = i6;
                                                    while (i36 < size) {
                                                        Object obj = arrayList.get(i36);
                                                        i36++;
                                                        uk ukVar2 = (uk) obj;
                                                        gl0Var2 = gl0Var3;
                                                        float f10 = ukVar2.c;
                                                        float f11 = ukVar2.a;
                                                        float f12 = ukVar2.b;
                                                        if (Math.abs(f4 - f12) <= f9 && Math.abs(f8 - f11) <= f9) {
                                                            float abs = Math.abs(f9 - f10);
                                                            if (abs <= 1.0f || abs <= f10) {
                                                                ukVar = new uk((f11 + f8) / 2.0f, (f12 + f4) / 2.0f, (ukVar2.c + f9) / 2.0f);
                                                                break;
                                                            }
                                                        }
                                                        gl0Var3 = gl0Var2;
                                                    }
                                                    gl0Var2 = gl0Var3;
                                                    arrayList.add(new uk(f8, f4, f9));
                                                }
                                                ukVar = null;
                                                if (ukVar != null) {
                                                    return ukVar;
                                                }
                                            }
                                        }
                                        f4 = Float.NaN;
                                        if (Float.isNaN(f4)) {
                                        }
                                        ukVar = null;
                                        if (ukVar != null) {
                                        }
                                    }
                                }
                                i9 = max;
                                f4 = Float.NaN;
                                if (Float.isNaN(f4)) {
                                }
                                ukVar = null;
                                if (ukVar != null) {
                                }
                            } else {
                                if (Math.abs(f - iArr2[i20]) >= f7) {
                                    i7 = min2;
                                    i9 = max;
                                    i6 = i11;
                                    gl0Var2 = gl0Var3;
                                    break;
                                }
                                i20++;
                            }
                        }
                    }
                    i3 = min2;
                    i4 = max;
                    i5 = i11;
                    gl0Var = gl0Var3;
                    i17++;
                    z = z2 ? 1 : 0;
                    f5 = f3;
                    c2 = c;
                    gl0Var3 = gl0Var;
                    i11 = i5;
                    min2 = i3;
                    max = i4;
                    i14 = 3;
                }
            }
            c = c2;
            i17++;
            z = z2 ? 1 : 0;
            f5 = f3;
            c2 = c;
            gl0Var3 = gl0Var;
            i11 = i5;
            min2 = i3;
            max = i4;
            i14 = 3;
        }
        int i37 = i11;
        if (arrayList.isEmpty()) {
            throw rp7.a();
        }
        return (uk) arrayList.get(i37);
    }

    @Override // iv9
    public final xj6 J0() {
        return null;
    }

    @Override // i14
    public final boolean J2() {
        return ((zu3) this.b).y;
    }

    public final ClipDescription K() {
        return ((sr5) this.b).getDescription();
    }

    @Override // gb2
    public final boolean K2(nb2 nb2Var) {
        return false;
    }

    @Override // iv9
    public final void L2(ArrayList arrayList) {
        uw9 uw9Var = (uw9) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            uw9Var.N.add(((hv9) arrayList.get(i)).a);
        }
        ki3 ki3Var = uw9Var.Y;
        if (ki3Var != null) {
            ki3Var.e(uw9Var.H0 > 0, false);
        }
        uw9Var.f();
    }

    public final void M(long j) {
        za3 za3Var = (za3) this.b;
        k74 k74Var = za3Var.o;
        d7i.f(j >= 0 || j == -9223372036854775807L);
        k74Var.b = j;
        x9f x9fVar = za3Var.q;
        x9fVar.getClass();
        x9fVar.e();
        x9fVar.i.d(null, 4, 0, 0).b();
    }

    @Override // smf
    public final void N() {
        ((ik7) this.b).b();
    }

    @Override // gb2
    public final boolean O1(nb2 nb2Var, t1d t1dVar, boolean z) {
        return false;
    }

    @Override // gb2
    public final boolean P1() {
        return false;
    }

    @Override // i14
    public final boolean P2() {
        return false;
    }

    @Override // zfa
    public final void Q() {
        byte b = this.a;
    }

    @Override // gb2
    public final /* synthetic */ boolean Q1(n57 n57Var) {
        return op1.a(n57Var);
    }

    @Override // gb2
    public final boolean R1(nb2 nb2Var, int i) {
        f67 f67Var = (f67) ((xs) this.b).d;
        if (f67Var.a != 2 || i != 1) {
            return false;
        }
        r57 r57Var = f67Var.g0.d;
        if (r57Var.n) {
            return false;
        }
        xcd xcdVar = r57Var.v;
        return xcdVar == null || (xcdVar instanceof mdd);
    }

    @Override // gb2
    public final boolean S0(nb2 nb2Var, oic oicVar) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        r3.N(r9);
        r8 = r3.b;
        r3.O(6);
        r9 = r3.z();
        r10 = r9 + 10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        if (r1 == (-1)) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        if ((r17.k() + r9) <= r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0073, code lost:
    
        dog.g("Id3Peeker", "Skipping ID3 tag with tagLength=" + r10 + " greater than input length=" + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r6 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        r6 = new byte[r10];
        java.lang.System.arraycopy(r3.a, r8, r6, 0, 10);
        r17.j(r6, 10, r9, false);
        r6 = new gn5(r18).c(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        r17.a(r9, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final tg7 T(ab3 ab3Var, en5 en5Var, int i) {
        int i2;
        long j = ab3Var.c;
        r18 r18Var = (r18) this.b;
        int i3 = 0;
        tg7 tg7Var = null;
        loop0: while (true) {
            int i4 = 0;
            while (true) {
                int i5 = i4 % 10;
                int i6 = i5 + 10;
                if (i5 == 0 && i4 != 0) {
                    byte[] bArr = r18Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i7 = i4 == 0 ? 10 : 1;
                try {
                    ab3Var.j(r18Var.a, i6 - i7, i7, false);
                    r18Var.N(i5);
                    r18Var.M(i6);
                    if (r18Var.a() < 3) {
                        g65.l("position=", r18Var.b, ", limit=", r18Var.c);
                        return null;
                    }
                    int D = r18Var.D();
                    r18Var.b -= 3;
                    if (D != 4801587) {
                        if (mog.a(r18Var.i()) != -1) {
                            break loop0;
                        }
                    } else {
                        r18Var.O(3);
                        int A = r18Var.A();
                        if (A >= 2 && A <= 4) {
                            break;
                        }
                    }
                    if (i4 == 0) {
                        r18Var.c(20);
                    }
                    i4++;
                    if (i4 > i) {
                        break loop0;
                    }
                } catch (EOFException unused) {
                }
            }
            i3 += i2;
        }
        ab3Var.f = 0;
        ab3Var.a(i3, false);
        return tg7Var;
    }

    @Override // gb2
    public final boolean W2(int i) {
        return false;
    }

    public final float X(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        ya3 ya3Var;
        int i13;
        int i14 = 1;
        boolean z = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int abs = Math.abs(i7 - i5);
        int abs2 = Math.abs(i8 - i6);
        int i15 = 2;
        int i16 = (-abs) / 2;
        int i17 = i5 < i7 ? 1 : -1;
        int i18 = i6 < i8 ? 1 : -1;
        int i19 = i7 + i17;
        int i20 = i5;
        int i21 = i6;
        int i22 = 0;
        while (true) {
            if (i20 == i19) {
                i9 = i15;
                break;
            }
            if (z) {
                i11 = i20;
                i10 = i21;
            } else {
                i10 = i20;
                i11 = i21;
            }
            boolean z2 = z;
            if (i22 == i14) {
                i12 = i14;
                i13 = abs;
                ya3Var = this;
            } else {
                i12 = 0;
                ya3Var = this;
                i13 = abs;
            }
            if (i12 == ((gl0) ya3Var.b).b(i10, i11)) {
                if (i22 == 2) {
                    return o3i.b(i20, i21, i5, i6);
                }
                i22++;
            }
            i16 += abs2;
            if (i16 > 0) {
                if (i21 == i8) {
                    i9 = 2;
                    break;
                }
                i21 += i18;
                i16 -= i13;
            }
            i20 += i17;
            abs = i13;
            z = z2;
            i14 = 1;
            i15 = 2;
        }
        if (i22 == i9) {
            return o3i.b(i19, i8, i5, i6);
        }
        return Float.NaN;
    }

    @Override // iv9
    public final boolean X1(int i) {
        return i == ((uw9) this.b).h0;
    }

    @Override // gb2
    public final boolean X2(nb2 nb2Var, n57 n57Var) {
        return false;
    }

    public final float Y(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        gl0 gl0Var = (gl0) this.b;
        float X = X(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = gl0Var.a;
            if (i5 >= i7) {
                float f3 = ((i7 - 1) - i) / (i5 - i);
                int i8 = i7 - 1;
                f = f3;
                i5 = i8;
            } else {
                f = 1.0f;
            }
        }
        float f4 = i2;
        int i9 = (int) (f4 - ((i4 - i2) * f));
        if (i9 < 0) {
            f2 = f4 / (i2 - i9);
        } else {
            int i10 = gl0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (X(i, i2, (int) (((i5 - i) * f2) + i), i6) + X) - 1.0f;
    }

    @Override // gb2
    public final boolean Y0(nb2 nb2Var) {
        return false;
    }

    @Override // gb2
    public final int Z0() {
        return 0;
    }

    @Override // gb2
    public final jt1 Z2() {
        return ((f67) ((xs) this.b).d).e;
    }

    @Override // i14
    public final long a() {
        return 0L;
    }

    @Override // i14
    public final boolean a0() {
        return false;
    }

    @Override // i14, f2b
    public final boolean b() {
        return false;
    }

    @Override // smf
    public final void b0() {
        ((ik7) this.b).e.execute(new ht6(this, (byte) 15));
    }

    @Override // qrf
    public final boolean c() {
        switch (this.a) {
            case 11:
                break;
            default:
                f67 f67Var = (f67) ((xs) this.b).d;
                if (f67Var.a == 2) {
                    r57 r57Var = f67Var.g0.d;
                    if (r57Var.n || r57Var.i) {
                    }
                }
                break;
        }
        return true;
    }

    @Override // gb2
    public final boolean c0() {
        return true;
    }

    @Override // gb2
    public final void c2(nb2 nb2Var, xcd xcdVar, String str, boolean z) {
        i4h.u(nb2Var.getContext(), str);
    }

    @Override // do4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // smf
    public final void d(kmf kmfVar) {
        ik7 ik7Var = (ik7) this.b;
        ik7Var.e.execute(new kd7(ik7Var, kmfVar, (byte) 17));
    }

    @Override // gb2
    public final void d0(nb2 nb2Var, CharacterStyle characterStyle, boolean z) {
        f67 f67Var = (f67) ((xs) this.b).d;
        if (f67Var.a != 2 || f67Var.g0.d.w == characterStyle || nb2Var.getMessageObject() == null || !(characterStyle instanceof URLSpan)) {
            return;
        }
        URLSpan uRLSpan = (URLSpan) characterStyle;
        String url = uRLSpan.getURL();
        k67 k67Var = f67Var.g0;
        r57 r57Var = k67Var.d;
        r57Var.w = uRLSpan;
        r57Var.v = null;
        ku1 ku1Var = k67Var.c;
        if (ku1Var != null && url != null) {
            ku1Var.Fb(url, true);
        }
        f67Var.h(nb2Var);
    }

    @Override // gb2
    public final boolean d2(nb2 nb2Var, jlb jlbVar) {
        return false;
    }

    @Override // gb2
    public final boolean e0() {
        return false;
    }

    @Override // i14, f2b
    public final boolean f() {
        return false;
    }

    public final void f0(ck5 ck5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list == null || (str = (String) list.get(0)) == null || str.length() == 0) {
            return;
        }
        synchronized (((r7g) this.b).c) {
        }
        throw new fx7(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), ck5Var);
    }

    @Override // gb2
    public final boolean f1(long j) {
        return false;
    }

    @Override // qrf
    public final void g(int i, boolean z) {
        h05 h05Var = (h05) this.b;
        if (h05Var.k2 == i) {
            return;
        }
        h05Var.n2 = true;
        h05Var.k2 = i;
        h05Var.c2.g();
        h05Var.S1.O(true);
    }

    @Override // gb2
    public final int g0() {
        return 0;
    }

    @Override // s08
    public final float get() {
        te8 te8Var = (te8) this.b;
        x11 currentBrush = te8Var.e.getCurrentBrush();
        int i = te8Var.a;
        return currentBrush == null ? r98.e(i).i : r98.e(i).f("-1", currentBrush.c());
    }

    @Override // smf
    public final void h(int i, int i2) {
        ((ik7) this.b).e.execute(new nu((Object) this, i, i2, (byte) 12));
    }

    @Override // smf
    public final void i(long j, boolean z) {
        if (j == 0) {
            ((ik7) this.b).t = true;
        }
        ik7 ik7Var = (ik7) this.b;
        ik7Var.s = j;
        ik7Var.e.execute(new po2((Object) this, j, z, (byte) 1));
    }

    @Override // gb2
    public final int i0(nb2 nb2Var) {
        return 0;
    }

    @Override // i14
    public final void i1() {
        zu3 zu3Var = (zu3) this.b;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zu3Var.P, zu3Var.getContext());
        String M0 = md6.M0(2131751991, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131751992, null);
        alertDialog$Builder.j(md6.M0(2131752022, null), new ur3((Object) this, (byte) 2));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        e eVar = zu3Var.h;
        if (eVar != null) {
            eVar.showDialog(bfVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override // gb2
    public final boolean i2() {
        return false;
    }

    @Override // zfa
    public final a89 j() {
        switch (this.a) {
            case 22:
                return ((qe6) this.b).U;
            default:
                return null;
        }
    }

    @Override // zfa
    public final jlb k() {
        byte b = this.a;
        return null;
    }

    @Override // gb2
    public final tu1 k0() {
        return null;
    }

    @Override // gb2
    public final boolean l() {
        return true;
    }

    @Override // i14
    public final void l1(long j, dsb dsbVar, String str, boolean z) {
        zu3 zu3Var = (zu3) this.b;
        uu3 uu3Var = zu3Var.a;
        int selectionEnd = uu3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            pn pnVar = dsbVar != null ? new pn(dsbVar, uu3Var.getPaint().getFontMetricsInt()) : new pn(j, uu3Var.getPaint().getFontMetricsInt());
            pnVar.cacheType = zu3Var.d.c;
            spannableString.setSpan(pnVar, 0, spannableString.length(), 33);
            uu3Var.setText(uu3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            uu3Var.setSelection(length, length);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // smf
    public final void m(float f) {
        ((ik7) this.b).e.execute(new tu(this, f, (byte) 3));
    }

    @Override // i14
    public final void m0(int i) {
        zu3 zu3Var = (zu3) this.b;
        if (zu3Var.b()) {
            zu3Var.y = i != 0;
            zu3Var.C();
            gla glaVar = zu3Var.f;
            if (glaVar != null) {
                glaVar.K();
            }
        }
    }

    @Override // zfa
    public final boolean n(qnb qnbVar, boolean z, boolean z2, View view) {
        byte b = this.a;
        return false;
    }

    @Override // s08
    public final void n1(float f) {
        te8 te8Var = (te8) this.b;
        r98.e(te8Var.a).k("-1", f);
        te8Var.e.setBrushSize(f);
    }

    @Override // zfa
    public final void o0() {
        switch (this.a) {
            case 22:
                qe6 qe6Var = (qe6) this.b;
                je6 je6Var = qe6Var.U0;
                int Y = je6Var == null ? 0 : je6Var.Y(8);
                qe6Var.V0.setText(md6.G(Y, "LocationStories", new Object[0]));
                ie6 ie6Var = qe6Var.T;
                boolean z = Y > 0;
                if (ie6Var.d0 != z) {
                    ie6Var.d0 = z;
                    ie6Var.f();
                    qe6Var.U.C0(0, pm.M(200.0f), null);
                    break;
                }
                break;
            default:
                ((do6) this.b).l0();
                break;
        }
    }

    @Override // iv9
    public final xj6 o1() {
        return null;
    }

    @Override // gb2
    public final boolean p0(nb2 nb2Var, boc bocVar) {
        return false;
    }

    @Override // zfa
    public final boolean q0() {
        byte b = this.a;
        return false;
    }

    @Override // gb2
    public final boolean q2(pn pnVar) {
        return false;
    }

    @Override // qrf
    public final boolean r(int i) {
        return false;
    }

    @Override // i14
    public final boolean s0() {
        return false;
    }

    @Override // q34
    public final void t() {
        ((ue8) this.b).n0(null, true);
    }

    @Override // gb2
    public final boolean t1(nb2 nb2Var, t1d t1dVar) {
        return false;
    }

    @Override // gb2
    public final boolean t2(nb2 nb2Var, w8d w8dVar) {
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 18:
                lab labVar = lab.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((la) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            default:
                return super.toString();
        }
    }

    @Override // gb2
    public final String u1(nb2 nb2Var) {
        return null;
    }

    @Override // zfa
    public final boolean v() {
        byte b = this.a;
        return true;
    }

    @Override // gb2
    public final boolean v0() {
        return false;
    }

    public final float w(ki4 ki4Var, ki4 ki4Var2) {
        int i = (int) ki4Var.a;
        int i2 = (int) ki4Var.b;
        int i3 = (int) ki4Var2.a;
        int i4 = (int) ki4Var2.b;
        float Y = Y(i, i2, i3, i4);
        float Y2 = Y((int) ki4Var2.a, i4, (int) ki4Var.a, i2);
        return Float.isNaN(Y) ? Y2 / 7.0f : Float.isNaN(Y2) ? Y / 7.0f : (Y + Y2) / 14.0f;
    }

    @Override // gb2
    public final CharacterStyle w0(nb2 nb2Var) {
        f67 f67Var = (f67) ((xs) this.b).d;
        if (f67Var.a != 2) {
            return null;
        }
        r57 r57Var = f67Var.g0.d;
        if (r57Var.n) {
            return null;
        }
        return r57Var.w;
    }

    @Override // iv9
    public final void x(int i) {
        uw9 uw9Var = (uw9) this.b;
        uw9Var.H0--;
        uw9Var.i0 = i;
        if (uw9Var.j0 != i) {
            uw9Var.s.clear();
        }
        if (uw9Var.k0 != i) {
            uw9Var.M.clear();
        }
        uw9Var.R = true;
        ki3 ki3Var = uw9Var.Y;
        if (ki3Var != null) {
            ki3Var.e(uw9Var.H0 > 0, true);
        }
        uw9Var.f();
        ki3 ki3Var2 = uw9Var.Y;
        if (ki3Var2 != null) {
            ki3Var2.c();
        }
    }

    @Override // i14
    public final float x1() {
        return 0.0f;
    }

    @Override // q34
    public final y34 y() {
        return ((ue8) this.b).w0;
    }

    @Override // i14
    public final boolean z0() {
        uu3 uu3Var = ((zu3) this.b).a;
        if (uu3Var.length() == 0) {
            return false;
        }
        uu3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // gb2
    public final sg8 z2() {
        return null;
    }

    private final void U() {
    }

    private final void W() {
    }

    @Override // qrf
    public final void C() {
    }

    @Override // gb2
    public final void T2() {
    }

    @Override // gb2
    public final void U0() {
    }

    @Override // i14
    public final void Y1() {
    }

    @Override // gb2
    public final void Y2() {
    }

    @Override // qrf
    public final void o() {
    }

    @Override // i14
    public final void o2() {
    }

    @Override // gb2
    public final void p() {
    }

    @Override // gb2
    public final void p2() {
    }

    @Override // gb2
    public final void y1() {
    }

    @Override // gb2
    public final void z() {
    }

    @Override // gb2
    public final void A1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void C0(n57 n57Var) {
    }

    @Override // gb2
    public final void C1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void D2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void E0(String str) {
    }

    @Override // gb2
    public final void H0(nb2 nb2Var) {
    }

    @Override // i14
    public final void H1(int i) {
    }

    @Override // i14
    public final void H2(long j) {
    }

    @Override // gb2
    public final void M1(nb2 nb2Var) {
    }

    @Override // i14
    public final void M2(vzc vzcVar) {
    }

    @Override // gb2
    public final void P(nb2 nb2Var) {
    }

    @Override // i14
    public final void R(ddf ddfVar) {
    }

    @Override // gb2
    public final void U2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void V(nb2 nb2Var) {
    }

    @Override // gb2
    public final void V1(k57 k57Var) {
    }

    @Override // i14
    public final void W1(ArrayList arrayList) {
    }

    @Override // gb2
    public final void a3(nb2 nb2Var) {
    }

    @Override // qrf
    public final void e(float f) {
    }

    @Override // i14
    public final void e1(vzc vzcVar) {
    }

    @Override // gb2
    public final void g2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void h0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void j0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void j1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void n0(n57 n57Var) {
    }

    @Override // gb2
    public final void r1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void s(nb2 nb2Var) {
    }

    @Override // qrf
    public final void u(ArrayList arrayList) {
    }

    @Override // gb2
    public final void u0(int i) {
    }

    @Override // gb2
    public final void v1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void w2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void x2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void z1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void A(nb2 nb2Var, zdc zdcVar) {
    }

    @Override // gb2
    public final void A2(String str, String str2) {
    }

    @Override // i14
    public final void E(Object obj, Object obj2) {
    }

    @Override // gb2
    public final void E2(nb2 nb2Var, v7c v7cVar) {
    }

    @Override // gb2
    public final void F0(nb2 nb2Var, int i) {
    }

    @Override // gb2
    public final void K0(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // gb2
    public final void U1(nb2 nb2Var, boolean z) {
    }

    @Override // gb2
    public final void W0(nb2 nb2Var, hu7 hu7Var) {
    }

    @Override // gb2
    public final void X0(nb2 nb2Var, long j) {
    }

    @Override // gb2
    public final void a2(nb2 nb2Var, int i) {
    }

    @Override // gb2
    public final void h1(nb2 nb2Var, boolean z) {
    }

    @Override // gb2
    public final void j2(nb2 nb2Var, tr0 tr0Var) {
    }

    @Override // gb2
    public final void p1(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    public /* synthetic */ ya3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ ya3(byte b, boolean z) {
        this.a = b;
    }

    public ya3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 10;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public ya3(EditText editText) {
        this.a = (byte) 5;
        this.b = new nf3(editText);
    }

    public ya3(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 16;
        byte b = 25;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new rr5(uri, clipDescription, uri2);
        } else {
            this.b = new qg2(uri, clipDescription, uri2, b);
        }
    }

    @Override // i14
    public final void G2(uzc uzcVar, a5c a5cVar, boolean z) {
    }

    @Override // gb2
    public final void I(nb2 nb2Var, dsb dsbVar, RectF rectF) {
    }

    @Override // gb2
    public final void K1(nb2 nb2Var, float f, float f2) {
    }

    @Override // gb2
    public final void L(nb2 nb2Var, float f, float f2) {
    }

    @Override // gb2
    public final void L0(nb2 nb2Var, int i, int i2) {
    }

    @Override // gb2
    public final void Q2(nb2 nb2Var, float f, float f2) {
    }

    @Override // gb2
    public final void V2(nb2 nb2Var, boolean z, boolean z2) {
    }

    @Override // gb2
    public final void b2(nb2 nb2Var, boolean z, boolean z2) {
    }

    @Override // gb2
    public final void s1(nb2 nb2Var, float f, float f2) {
    }

    @Override // gb2
    public final void v2(nb2 nb2Var, TLObject tLObject, boolean z) {
    }

    public ya3(Context context, Uri uri) {
        this.a = (byte) 8;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    @Override // gb2
    public final void F2(nb2 nb2Var, w8d w8dVar, float f, float f2) {
    }

    @Override // gb2
    public final void O2(nb2 nb2Var, w8d w8dVar, dsb dsbVar, String str) {
    }

    @Override // gb2
    public final void T0(nb2 nb2Var, float f, float f2, boolean z) {
    }

    @Override // gb2
    public final void q1(nb2 nb2Var, boc bocVar, fec fecVar, int i) {
    }

    @Override // gb2
    public final void F1(nb2 nb2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // gb2
    public final void Z(nb2 nb2Var, int i, float f, float f2, boolean z) {
    }

    @Override // gb2
    public final void q(nb2 nb2Var, aqc aqcVar, boolean z, float f, float f2) {
    }

    @Override // gb2
    public final void B0(nb2 nb2Var, jlb jlbVar, int i, float f, float f2, boolean z) {
    }

    @Override // i14
    public final void O(View view, dsb dsbVar, String str, Object obj, j57 j57Var, boolean z, int i) {
    }

    @Override // gb2
    public final void e2(n57 n57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override // i14
    public final void k2(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }
}
