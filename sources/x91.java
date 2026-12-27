// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class x91 extends e implements a38 {
    public static volatile boolean l0 = false;
    public static long m0;
    public static Long n0;
    public static Long o0;
    public static Long p0;
    public long H;
    public long I;
    public long J;
    public long K;
    public long L;
    public long M;
    public final long N;
    public boolean O;
    public boolean P;
    public i91 Q;
    public FrameLayout R;
    public View S;
    public int T;
    public int U;
    public int V;
    public bp0 W;
    public bp0 X;
    public int[] Y;
    public float[] Z;
    public v91 a;
    public u91 a0;
    public cw b;
    public k91 b0;
    public df c;
    public o91 c0;
    public final boolean[] d;
    public kl3 d0;
    public long e;
    public long e0;
    public long f;
    public k3b f0;
    public c8 g0;
    public long h;
    public ba1 h0;
    public final ArrayList i0;
    public final ArrayList j0;
    public boolean k0;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;
    public long y;

    public x91() {
        super(null);
        this.d = new boolean[]{true, true, true, true, true, true, true, true, true, true, true};
        this.e = -1L;
        this.f = -1L;
        this.h = -1L;
        this.n = -1L;
        this.r = -1L;
        this.s = -1L;
        this.w = -1L;
        this.x = -1L;
        this.y = -1L;
        this.H = -1L;
        this.I = -1L;
        this.J = -1L;
        this.K = -1L;
        this.L = -1L;
        this.M = -1L;
        this.N = -1L;
        this.O = true;
        this.P = true;
        this.V = -1;
        this.i0 = new ArrayList();
        this.j0 = new ArrayList();
    }

    public static boolean B0(int i, String str) {
        if (str == null || hk4.k(i) == null) {
            return false;
        }
        return str.contains(hk4.k(i).getAbsolutePath());
    }

    public static void l0(qhe qheVar) {
        Long l = n0;
        if (l != null) {
            qheVar.a(l);
            if (System.currentTimeMillis() - m0 < 5000) {
                return;
            }
        }
        Utilities.f.b(new eq0(qheVar, (byte) 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m0(String str, int i, int[] iArr, f91 f91Var) {
        File[] listFiles;
        int r0 = r0(i, str);
        if (iArr == null) {
            iArr = new int[]{0};
        }
        File file = new File(str);
        if (!file.exists() || (listFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : listFiles) {
            String name = file2.getName();
            if (!".".equals(name)) {
                if (i > 0 && name.length() >= 4) {
                    String lowerCase = name.toLowerCase();
                    boolean z = lowerCase.endsWith(".mp3") || lowerCase.endsWith(".m4a");
                    boolean z2 = lowerCase.endsWith(".tgs") || lowerCase.endsWith(".webm");
                    boolean z3 = lowerCase.endsWith(".tmp") || lowerCase.endsWith(".temp") || lowerCase.endsWith(".preload");
                    if (z) {
                        if (i == 1) {
                        }
                        if (z2) {
                            if (i == 3) {
                            }
                            if (z3) {
                            }
                        } else {
                            if (i == 5) {
                            }
                            if (z3) {
                                if (i == 4) {
                                }
                            } else if (i == 5) {
                            }
                        }
                    } else {
                        if (i == 2) {
                        }
                        if (z2) {
                        }
                    }
                }
                if (!file2.isDirectory()) {
                    file2.delete();
                    int i2 = iArr[0] + 1;
                    iArr[0] = i2;
                    if (f91Var != null) {
                        f91Var.a(Float.valueOf(i2 / r0));
                    }
                } else if (!"drafts".equals(file2.getName())) {
                    m0(kl4.r(str, "/", name), i, iArr, f91Var);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int r0(int i, String str) {
        File[] listFiles;
        File file = new File(str);
        if (!file.exists() || (listFiles = file.listFiles()) == null) {
            return 0;
        }
        int i2 = 0;
        for (File file2 : listFiles) {
            String name = file2.getName();
            if (!".".equals(name)) {
                if (i > 0 && name.length() >= 4) {
                    String lowerCase = name.toLowerCase();
                    boolean z = lowerCase.endsWith(".mp3") || lowerCase.endsWith(".m4a");
                    boolean z2 = lowerCase.endsWith(".tgs") || lowerCase.endsWith(".webm");
                    boolean z3 = lowerCase.endsWith(".tmp") || lowerCase.endsWith(".temp") || lowerCase.endsWith(".preload");
                    if (z) {
                        if (i == 1) {
                        }
                        if (z2) {
                            if (i == 3) {
                            }
                            if (z3) {
                            }
                        } else {
                            if (i == 5) {
                            }
                            if (z3) {
                                if (i == 4) {
                                }
                            } else if (i == 5) {
                            }
                        }
                    } else {
                        if (i == 2) {
                        }
                        if (z2) {
                        }
                    }
                }
                i2 = file2.isDirectory() ? i2 + r0(i, str + "/" + name) : i2 + 1;
            }
        }
        return i2;
    }

    public static String t0(float f) {
        if (f < 0.001f) {
            return String.format("<%.1f%%", Float.valueOf(0.1f));
        }
        float round = Math.round(f * 100.0f);
        return round <= 0.0f ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf((int) round));
    }

    public static void u0(hc2 hc2Var) {
        Long l;
        Long l2 = o0;
        if (l2 == null || (l = p0) == null) {
            Utilities.f.b(new lu0(hc2Var, (byte) 16));
        } else {
            hc2Var.a(l2, l);
        }
    }

    public static long v0(File file, int i) {
        if (file == null || l0) {
            return 0L;
        }
        if (file.isDirectory()) {
            return Utilities.getDirSize(file.getAbsolutePath(), i, false);
        }
        if (file.isFile()) {
            return file.length();
        }
        return 0L;
    }

    public final /* synthetic */ void A0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        H0();
        this.fragmentView.invalidate();
    }

    public final void C0(int i, int i2) {
        this.T = i;
        this.U = i2;
        cw cwVar = this.b;
        if (cwVar != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() / 2;
            int z = w50.z(48.0f, i, -an.M(8.0f));
            int z2 = w50.z(48.0f, i2, -an.M(8.0f));
            an.A3(cwVar, 0, z, 0, z2);
            cwVar.setPadding(0, (currentActionBarHeight + i) - z, 0, i2 - z2);
            View view = this.S;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = an.M(44.0f) + a.getCurrentActionBarHeight() + i;
                this.S.setLayoutParams(layoutParams);
                H0();
            }
            if (this.f0 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
                this.f0.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                k3b k3bVar = this.f0;
                k3bVar.C();
                k3bVar.requestLayout();
                k3bVar.invalidate();
            }
        }
    }

    public final long D0(int i) {
        switch (i) {
            case 0:
                return this.y;
            case 1:
                return this.H;
            case 2:
                return this.r;
            case 3:
                return this.x;
            case 4:
                return this.s;
            case 5:
                return this.w;
            case 6:
                return this.J;
            case 7:
                return this.f;
            case 8:
                return this.n;
            case 9:
                return this.I;
            default:
                return 0L;
        }
    }

    public final void E0(View view) {
        int i;
        int i2;
        int i3;
        boolean w0 = w0();
        boolean[] zArr = this.d;
        ArrayList arrayList = this.j0;
        if (w0) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                s91 s91Var = (s91) arrayList.get(i4);
                if (s91Var.a != 11 || s91Var.i || (i3 = s91Var.f) < 0 || !zArr[i3]) {
                }
            }
            oz0.H.a();
            if (view != null) {
                an.F3(-3.0f, view, null);
                return;
            }
            return;
        }
        if (this.P) {
            int length = zArr.length;
            boolean[] zArr2 = new boolean[length];
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                s91 s91Var2 = (s91) arrayList.get(i5);
                if (s91Var2.a == 11 && !s91Var2.i && (i2 = s91Var2.f) >= 0) {
                    zArr2[i2] = true;
                }
            }
            for (int i6 = 0; i6 < length; i6++) {
                if (!zArr2[i6]) {
                    zArr[i6] = !w0;
                }
            }
        } else {
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                s91 s91Var3 = (s91) arrayList.get(i7);
                if (s91Var3.a == 11 && s91Var3.i && (i = s91Var3.f) >= 0) {
                    zArr[i] = !w0;
                }
            }
        }
        for (int i8 = 0; i8 < this.b.getChildCount(); i8++) {
            View childAt = this.b.getChildAt(i8);
            if (childAt instanceof al2) {
                this.b.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    s91 s91Var4 = (s91) arrayList.get(U);
                    if (s91Var4.a == 11) {
                        int i9 = s91Var4.f;
                        if (i9 < 0) {
                            ((al2) childAt).c(!w0, true);
                        } else {
                            ((al2) childAt).c(zArr[i9], true);
                        }
                    }
                }
            }
        }
        G0();
    }

    public final void F0() {
        String G;
        int size = this.h0.j.size();
        i91 i91Var = this.Q;
        boolean z = false;
        if (size <= 0) {
            i91Var.f(false);
            return;
        }
        if (i91Var != null) {
            boolean isEmpty = this.h0.l.isEmpty();
            ba1 ba1Var = this.h0;
            if (isEmpty) {
                G = qo6.G(ba1Var.j.size(), "Files", Integer.valueOf(this.h0.j.size()));
            } else {
                ArrayList arrayList = ba1Var.b;
                int size2 = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    q91 q91Var = (q91) obj;
                    if (this.h0.l.contains(Long.valueOf(q91Var.a))) {
                        i += q91Var.b;
                    }
                }
                int size3 = this.h0.j.size() - i;
                ba1 ba1Var2 = this.h0;
                G = size3 > 0 ? qz6.n(qo6.G(ba1Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size())), ", ", qo6.G(size3, "Files", Integer.valueOf(size3))) : qo6.G(ba1Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size()));
            }
            String j0 = an.j0(this.h0.k, false, false);
            n4b n4bVar = this.simpleActionBar;
            boolean z2 = qo6.a0;
            n4bVar.B();
            n4bVar.f.c(j0, !z2 && n4bVar.N() && n4bVar.R, true);
            n4b n4bVar2 = this.simpleActionBar;
            boolean z3 = qo6.a0;
            n4bVar2.B();
            if (n4bVar2.h == null) {
                if (!TextUtils.isEmpty(G)) {
                    ip ipVar = new ip(n4bVar2.getContext(), true, true, true);
                    n4bVar2.h = ipVar;
                    ipVar.setTextSize(an.M(14.0f));
                    n4bVar2.h.setTextColor(n4bVar2.t0);
                    n4bVar2.h.setGravity(19);
                    n4bVar2.h.setEllipsizeByGradient(true);
                    n4bVar2.h.b(0.35f, 320L, d93.h);
                    n4bVar2.addView(n4bVar2.h, n4bVar2.indexOfChild(n4bVar2.b), tzg.e(-1, 18, 51));
                    n4bVar2.t();
                }
                this.Q.f(true);
            }
            ip ipVar2 = n4bVar2.h;
            boolean z4 = (ipVar2 == null || ipVar2.getTag() == null) ? false : true;
            n4bVar2.h.c(G, !z3 && n4bVar2.N() && n4bVar2.R, true);
            n4bVar2.h.setTag(TextUtils.isEmpty(G) ? null : 1);
            ip ipVar3 = n4bVar2.h;
            if (ipVar3 != null && ipVar3.getTag() != null) {
                z = true;
            }
            if (z4 != z) {
                n4bVar2.requestLayout();
            }
            this.Q.f(true);
        }
    }

    public final void G0() {
        u91 u91Var = this.a0;
        boolean z = false;
        if (u91Var != null) {
            if (this.O) {
                u91Var.e(-1L, true, new v81[0]);
            } else if (this.K > 0) {
                v81[] v81VarArr = new v81[11];
                int i = 0;
                while (true) {
                    ArrayList arrayList = this.j0;
                    if (i >= arrayList.size()) {
                        break;
                    }
                    s91 s91Var = (s91) arrayList.get(i);
                    if (s91Var.a == 11) {
                        int i2 = s91Var.f;
                        boolean[] zArr = this.d;
                        if (i2 >= 0) {
                            long j = s91Var.g;
                            boolean z2 = zArr[i2];
                            v81 v81Var = new v81();
                            v81Var.c = j;
                            v81Var.b = z2;
                            v81VarArr[i2] = v81Var;
                        } else if (this.P) {
                            long j2 = s91Var.g;
                            boolean z3 = zArr[10];
                            v81 v81Var2 = new v81();
                            v81Var2.c = j2;
                            v81Var2.b = z3;
                            v81VarArr[10] = v81Var2;
                        }
                    }
                    i++;
                }
                if (System.currentTimeMillis() - this.e0 < 80) {
                    this.a0.n.f(true, 0.0f);
                }
                this.a0.e(this.K, true, v81VarArr);
            } else {
                u91Var.e(0L, true, new v81[0]);
            }
        }
        o91 o91Var = this.c0;
        if (o91Var == null || this.O) {
            return;
        }
        x91 x91Var = o91Var.d;
        boolean[] zArr2 = x91Var.d;
        long j3 = (zArr2[0] ? x91Var.y : 0L) + (zArr2[1] ? x91Var.H : 0L) + (zArr2[2] ? x91Var.r : 0L) + (zArr2[3] ? x91Var.x : 0L) + (zArr2[4] ? x91Var.s : 0L) + (zArr2[5] ? x91Var.w : 0L) + (zArr2[6] ? x91Var.J : 0L) + (zArr2[7] ? x91Var.f : 0L) + (zArr2[8] ? x91Var.n : 0L) + (zArr2[9] ? x91Var.I : 0L);
        ArrayList arrayList2 = x91Var.j0;
        int i3 = 0;
        while (true) {
            if (i3 >= arrayList2.size()) {
                z = true;
                break;
            }
            s91 s91Var2 = (s91) arrayList2.get(i3);
            if (s91Var2.a == 11) {
                int i4 = s91Var2.f;
                if (i4 < 0) {
                    i4 = zArr2.length - 1;
                }
                if (!zArr2[i4]) {
                    break;
                }
            }
            i3++;
        }
        o91Var.a(j3, z);
    }

    public final void H0() {
        View view = this.S;
        if (view == null) {
            return;
        }
        bp0 bp0Var = this.W;
        float f = bp0Var == null ? 0.0f : bp0Var.e;
        bp0 bp0Var2 = this.X;
        view.setTranslationY(((-(1.0f - f)) * a.getCurrentActionBarHeight()) - ((1.0f - (bp0Var2 != null ? bp0Var2.e : 0.0f)) * an.M(44.0f)));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I0(boolean z) {
        boolean z2;
        float[] fArr;
        v91 v91Var;
        i91 i91Var;
        k3b k3bVar;
        ba1 ba1Var;
        k3b k3bVar2 = this.f0;
        boolean z3 = k3bVar2 != null && k3bVar2.i0;
        boolean z4 = (!z || System.currentTimeMillis() - this.e0 >= 80) ? z : false;
        ArrayList arrayList = this.i0;
        arrayList.clear();
        ArrayList arrayList2 = this.j0;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new s91(9, (String) null));
        arrayList2.add(new s91(10, (String) null));
        arrayList2.size();
        if (this.O) {
            arrayList2.add(new s91(12, (String) null));
            arrayList2.add(new s91(12, (String) null));
            arrayList2.add(new s91(12, (String) null));
            arrayList2.add(new s91(12, (String) null));
            arrayList2.add(new s91(12, (String) null));
        } else {
            ArrayList arrayList3 = new ArrayList();
            if (this.y > 0) {
                arrayList3.add(s91.b(0, this.y, qo6.M0(2131748402, null), ord.Uj));
            }
            if (this.H > 0) {
                arrayList3.add(s91.b(1, this.H, qo6.M0(2131748398, null), ord.Qj));
            }
            if (this.r > 0) {
                arrayList3.add(s91.b(2, this.r, qo6.M0(2131748407, null), ord.Rj));
            }
            if (this.x > 0) {
                arrayList3.add(s91.b(3, this.x, qo6.M0(2131748404, null), ord.Yj));
            }
            if (this.s > 0) {
                arrayList3.add(s91.b(4, this.s, qo6.M0(2131748414, null), ord.Vj));
            }
            if (this.w > 0) {
                arrayList3.add(s91.b(5, this.w, qo6.M0(2131748399, null), ord.Sj));
            }
            if (this.J > 0) {
                arrayList3.add(s91.b(6, this.J, qo6.M0(2131748400, null), ord.Wj));
            }
            if (this.f > 0) {
                arrayList3.add(s91.b(7, this.f, qo6.M0(2131748401, null), ord.Zj));
            }
            if (this.n > 0) {
                arrayList3.add(s91.b(8, this.n, qo6.M0(2131748405, null), ord.Yj));
            }
            if (this.I > 0) {
                arrayList3.add(s91.b(9, this.I, qo6.M0(2131748406, null), ord.Tj));
            }
            if (arrayList3.isEmpty()) {
                z2 = false;
                if (z2) {
                    arrayList2.size();
                    arrayList2.add(new s91(13, (String) null));
                    String M0 = qo6.M0(2131744267, null);
                    s91 s91Var = new s91(1);
                    s91Var.e = M0;
                    arrayList2.add(s91Var);
                }
                arrayList2.add(new s91(3, qo6.M0(2131753821, null)));
                arrayList2.add(new s91(0, 0));
                arrayList2.add(new s91(1, 0));
                arrayList2.add(new s91(2, 0));
                arrayList2.add(new s91(3, 0));
                String M02 = qo6.M0(2131748700, null);
                s91 s91Var2 = new s91(1);
                s91Var2.e = M02;
                arrayList2.add(s91Var2);
                if (this.L > 0) {
                    arrayList2.add(new s91(3, qo6.M0(2131748309, null)));
                    arrayList2.add(new s91(14));
                    String M03 = qo6.M0(2131748308, null);
                    s91 s91Var3 = new s91(1);
                    s91Var3.e = M03;
                    arrayList2.add(s91Var3);
                }
                this.V = -1;
                if (z2 && (ba1Var = this.h0) != null && !ba1Var.h()) {
                    this.V = arrayList2.size();
                    arrayList2.add(new s91(8, (String) null));
                }
                v91Var = this.a;
                if (v91Var != null) {
                    if (z4) {
                        v91Var.E(arrayList, arrayList2);
                    } else {
                        v91Var.f();
                    }
                }
                i91Var = this.Q;
                if (i91Var != null) {
                    i91Var.d();
                }
                k3bVar = this.f0;
                if (k3bVar == null) {
                    if (z3 && this.V != -1) {
                        k3bVar.a();
                    }
                    k3b k3bVar3 = this.f0;
                    k3bVar3.C();
                    k3bVar3.requestLayout();
                    k3bVar3.invalidate();
                    return;
                }
                return;
            }
            Collections.sort(arrayList3, new wa((byte) 13));
            ((s91) arrayList3.get(arrayList3.size() - 1)).j = true;
            if (this.Z == null) {
                this.Z = new float[11];
            }
            int i = 0;
            while (true) {
                fArr = this.Z;
                if (i >= fArr.length) {
                    break;
                }
                fArr[i] = D0(i);
                i++;
            }
            int[] iArr = this.Y;
            if (iArr == null) {
                iArr = new int[11];
                this.Y = iArr;
            }
            an.f3(fArr, iArr);
            if (arrayList3.size() > 5) {
                arrayList2.addAll(arrayList3.subList(0, 4));
                long j = 0;
                int i2 = 0;
                for (int i3 = 4; i3 < arrayList3.size(); i3++) {
                    ((s91) arrayList3.get(i3)).i = true;
                    j += ((s91) arrayList3.get(i3)).g;
                    i2 += this.Y[((s91) arrayList3.get(i3)).f];
                }
                this.Y[10] = i2;
                arrayList2.add(s91.b(-1, j, qo6.M0(2131748403, null), ord.Tj));
                if (!this.P) {
                    arrayList2.addAll(arrayList3.subList(4, arrayList3.size()));
                }
            } else {
                arrayList2.addAll(arrayList3);
            }
        }
        z2 = true;
        if (z2) {
        }
        arrayList2.add(new s91(3, qo6.M0(2131753821, null)));
        arrayList2.add(new s91(0, 0));
        arrayList2.add(new s91(1, 0));
        arrayList2.add(new s91(2, 0));
        arrayList2.add(new s91(3, 0));
        String M022 = qo6.M0(2131748700, null);
        s91 s91Var22 = new s91(1);
        s91Var22.e = M022;
        arrayList2.add(s91Var22);
        if (this.L > 0) {
        }
        this.V = -1;
        if (z2) {
            this.V = arrayList2.size();
            arrayList2.add(new s91(8, (String) null));
        }
        v91Var = this.a;
        if (v91Var != null) {
        }
        i91Var = this.Q;
        if (i91Var != null) {
        }
        k3bVar = this.f0;
        if (k3bVar == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.H6));
        hashSet.add(Integer.valueOf(ord.G6));
        hashSet.add(Integer.valueOf(ord.Ej));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackground(null);
        this.simpleActionBar.setTitlesAlpha(0.0f);
        byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        this.simpleActionBar.setTitle(qo6.M0(2131744269, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 15));
        this.simpleActionBar.B().b(1, 0, qo6.M0(2131752592, null), null, 0, null).getTextView().setTextColor(ord.v0(null, ord.xi, false));
        byte b2 = 2;
        byte b3 = 3;
        c8 e = this.simpleActionBar.E().a(2, R.drawable.ic_ab_other).e(3, R.drawable.msg_delete, qo6.M0(2131751999, null));
        this.g0 = e;
        int i = ord.j7;
        e.setIconColor(ord.v0(null, i, false));
        this.g0.setTextColor(ord.v0(null, ord.k7, false));
        this.g0.i(0.12f, i);
        boolean z = a41.a;
        if (this.g0 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) qo6.M0(2131751999, null));
            this.g0.setText(spannableStringBuilder);
        }
        this.a = new v91(this, context, b);
        k3b k3bVar = new k3b(context);
        this.f0 = k3bVar;
        k3bVar.setDebugLoggingEnabled(true);
        this.f0.setCommonInsetsManagedExternally(true);
        this.f0.setGeometry(new g4a((Object) this, (byte) 14));
        k3b k3bVar2 = this.f0;
        this.fragmentView = k3bVar2;
        qsd.h(ord.U6, null, k3bVar2);
        cw cwVar = new cw(b3, context, this);
        this.b = cwVar;
        cwVar.z1();
        this.b.setClipToPadding(false);
        this.b.setVerticalScrollBarEnabled(false);
        cw cwVar2 = this.b;
        k3b k3bVar3 = this.f0;
        k3bVar3.getClass();
        byte b4 = 5;
        cwVar2.setLayoutManager(new uj2((Object) k3bVar3, b4));
        this.f0.v(this.b, new c91(this, b2));
        this.b.setAdapter(this.a);
        h91 h91Var = new h91(this);
        h91Var.n(350L);
        d93 d93Var = d93.h;
        h91Var.o(d93Var);
        h91Var.C = false;
        h91Var.m = false;
        this.b.setItemAnimator(h91Var);
        this.b.setOnItemClickListener(new c91(this, b3));
        this.b.l(new x(this, (byte) 12));
        View view = new View(context);
        this.S = view;
        k3bVar2.addView(view, tzg.e(-1, 0, 48));
        this.W = new bp0(0, new c91(this, (byte) 4), d93Var, 380L, false);
        this.X = new bp0(1, new c91(this, b4), d93Var, 380L, false);
        H0();
        getBaseSimpleGlass().j(k3bVar2, this.b, this.simpleActionBar, this.resourceProvider);
        i91 i91Var = new i91(this, context, this, this.glassEngine, this.f0);
        this.Q = i91Var;
        i91Var.H = true;
        FrameLayout frameLayout = i91Var.c;
        an.F2(frameLayout);
        frameLayout.setTranslationY(0.0f);
        this.R = frameLayout;
        eo0 c = getBaseSimpleGlass().c.c(this.R, null, false);
        c.q(r1g.m(this.resourceProvider));
        c.r(an.M(9.66f));
        c.s(an.M(18.0f));
        frameLayout.setBackground(c);
        k3b k3bVar4 = this.f0;
        i91 i91Var2 = this.Q;
        fpe viewPager = i91Var2.getViewPager();
        i91 i91Var3 = this.Q;
        Objects.requireNonNull(i91Var3);
        k3bVar4.y(i91Var2, viewPager, new tg0(i91Var3, (byte) 24));
        this.f0.z(this.R);
        this.R.setLayoutParams(tzg.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.simpleActionBar.bringToFront();
        this.R.bringToFront();
        this.Q.setDelegate(new kb5(this));
        this.Q.setCacheModel(this.h0);
        getBaseSimpleGlass().p = new vi0(this, new tg0(k3bVar2, (byte) 23), b3);
        this.S.setBackground(getBaseSimpleGlass().b(this.S));
        this.simpleActionBar.setBackground(null);
        C0(this.T, this.U);
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.U4) {
            try {
                df dfVar = this.c;
                if (dfVar != null) {
                    dfVar.dismiss();
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
            this.c = null;
            if (this.a != null) {
                this.e = at7.b0(this.currentAccount).T();
                if (this.g0 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) qo6.M0(2131751999, null));
                    this.g0.setText(spannableStringBuilder);
                }
                I0(true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        k30 k30Var = new k30(this, (byte) 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.b, 16, new Class[]{fqd.class, e6b.class, oob.class, or5.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        arrayList.add(new ssd(this.b, 0, new Class[]{oob.class}, new String[]{"paintFill"}, (Drawable[]) null, (rsd) null, ord.Cj));
        int i = ord.s6;
        arrayList.add(new ssd(this.b, 0, new Class[]{oob.class}, new String[]{"calculationgTextView"}, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, ord.b5));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Qj));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Rj));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Sj));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Tj));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Uj));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Vj));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Wj));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Xj));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return !this.k0 ? super.isLightStatusBar() : an.B(ord.v0(null, ord.U6, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        k3b k3bVar;
        return this.Q == null || motionEvent == null || (k3bVar = this.f0) == null || !k3bVar.c() || this.f0.o(motionEvent.getX(), motionEvent.getY()) || this.Q.getViewPager().b == 0;
    }

    public final void n0(q91 q91Var, gf5[] gf5VarArr, ba1 ba1Var) {
        byte b;
        r91 r91Var;
        HashSet hashSet;
        long j;
        long j2;
        gf5 gf5Var;
        df dfVar = new df(3, null, getParentActivity());
        dfVar.m0 = false;
        dfVar.r(500L);
        HashSet hashSet2 = new HashSet();
        long j3 = this.K;
        int i = 0;
        while (true) {
            b = 8;
            if (i >= 8) {
                break;
            }
            if ((gf5VarArr == null || ((gf5Var = gf5VarArr[i]) != null && gf5Var.b)) && (r91Var = (r91) q91Var.d.get(i)) != null) {
                hashSet2.addAll(r91Var.b);
                hashSet = hashSet2;
                long j4 = q91Var.c;
                long j5 = r91Var.a;
                q91Var.c = j4 - j5;
                this.K -= j5;
                this.M += j5;
                q91Var.d.delete(i);
                if (i == 0) {
                    this.y -= r91Var.a;
                } else if (i == 1) {
                    this.H -= r91Var.a;
                } else if (i == 2) {
                    this.r -= r91Var.a;
                } else if (i == 3) {
                    this.x -= r91Var.a;
                } else if (i == 4) {
                    this.s -= r91Var.a;
                } else if (i == 5) {
                    this.J -= r91Var.a;
                } else {
                    char c = 7;
                    if (i == 7) {
                        int i2 = 0;
                        while (i2 < r91Var.b.size()) {
                            aa1 aa1Var = (aa1) r91Var.b.get(i2);
                            String absolutePath = ((aa1) r91Var.b.get(i2)).a.getAbsolutePath();
                            char c2 = B0(6, absolutePath) ? c : (B0(0, absolutePath) || B0(100, absolutePath)) ? (char) 0 : (B0(2, absolutePath) || B0(101, absolutePath)) ? (char) 1 : (char) 6;
                            int i3 = i2;
                            if (c2 == c) {
                                j2 = j3;
                                this.w -= aa1Var.c;
                            } else {
                                j2 = j3;
                                if (c2 == 0) {
                                    this.y -= aa1Var.c;
                                } else if (c2 == 1) {
                                    this.H -= aa1Var.c;
                                } else {
                                    this.f -= aa1Var.c;
                                }
                            }
                            i2 = i3 + 1;
                            j3 = j2;
                            c = 7;
                        }
                    } else {
                        j = j3;
                        this.f -= r91Var.a;
                        i++;
                        hashSet2 = hashSet;
                        j3 = j;
                    }
                }
            } else {
                hashSet = hashSet2;
            }
            j = j3;
            i++;
            hashSet2 = hashSet;
            j3 = j;
        }
        HashSet hashSet3 = hashSet2;
        long j6 = j3;
        if (q91Var.d.size() == 0) {
            this.h0.b.remove(q91Var);
        }
        I0(true);
        if (ba1Var != null) {
            Iterator it = ba1Var.j.iterator();
            while (it.hasNext()) {
                aa1 aa1Var2 = (aa1) it.next();
                HashSet hashSet4 = hashSet3;
                if (!hashSet4.contains(aa1Var2)) {
                    long j7 = this.K;
                    long j8 = aa1Var2.c;
                    this.K = j7 - j8;
                    this.M += j8;
                    hashSet4.add(aa1Var2);
                    q91Var.b(aa1Var2);
                    byte b2 = aa1Var2.d;
                    if (b2 == 0) {
                        this.y -= aa1Var2.c;
                    } else if (b2 == 1) {
                        this.H -= aa1Var2.c;
                    } else if (b2 == 2) {
                        this.r -= aa1Var2.c;
                    } else if (b2 == 3) {
                        this.x -= aa1Var2.c;
                    } else if (b2 == 4) {
                        this.s -= aa1Var2.c;
                    }
                }
                hashSet3 = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet3;
        Iterator it2 = hashSet5.iterator();
        while (it2.hasNext()) {
            aa1 aa1Var3 = (aa1) it2.next();
            ba1 ba1Var2 = this.h0;
            if (ba1Var2.j.remove(aa1Var3)) {
                ba1Var2.k -= aa1Var3.c;
            }
            ArrayList e = ba1Var2.e(aa1Var3.d);
            if (e != null) {
                e.remove(aa1Var3);
            }
        }
        q51 Q = x51.b0(this).Q(R.raw.ic_delete, 36, qo6.a0(null, null, 2131752588, an.j0(j6 - this.K, false, false)));
        Q.s = false;
        Q.j();
        ArrayList arrayList = new ArrayList(hashSet5);
        uk4 uk4Var = getFileLoader().d;
        uk4Var.getClass();
        uk4Var.i(new e34(uk4Var, arrayList, (byte) 26));
        getFileLoader().c();
        getFileLoader().getClass();
        hk4.N.b(new fy0(this, arrayList, dfVar, b));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o0(o oVar, m91 m91Var) {
        boolean[] zArr;
        int i;
        int i2;
        int i3;
        f91 f91Var;
        long j;
        int i4;
        int i5;
        int i6;
        char c;
        File file;
        byte b = 0;
        int[] iArr = {0};
        boolean[] zArr2 = this.d;
        int i7 = 2;
        int i8 = 3;
        int i9 = 4;
        int i10 = (zArr2[0] ? 2 : 0) + (zArr2[1] ? 2 : 0) + (zArr2[2] ? 2 : 0) + (zArr2[3] ? 2 : 0) + (zArr2[4] ? 1 : 0) + (zArr2[5] ? 2 : 0) + (zArr2[6] ? 1 : 0) + (zArr2[7] ? 1 : 0) + (zArr2[8] ? 1 : 0) + (zArr2[9] ? 1 : 0);
        long currentTimeMillis = System.currentTimeMillis();
        f91 f91Var2 = new f91(oVar, iArr, i10, b);
        zk7 zk7Var = new zk7((Object) oVar, (Object) iArr, i10, currentTimeMillis, (byte) 4);
        long j2 = 0;
        boolean z = true;
        int i11 = 0;
        boolean z2 = false;
        while (i11 < 10) {
            if (zArr2[i11]) {
                zArr = zArr2;
                if (i11 == 0) {
                    j = j2 + this.y;
                    i3 = i9;
                    f91Var = f91Var2;
                    i = 7;
                    i4 = 0;
                } else if (i11 == 1) {
                    j = j2 + this.H;
                    i4 = i7;
                    i3 = i9;
                    f91Var = f91Var2;
                    i = 7;
                } else {
                    if (i11 == i7) {
                        j = j2 + this.r;
                        i4 = i8;
                        i3 = i9;
                        f91Var = f91Var2;
                        i = 7;
                        i2 = 9;
                        i9 = 1;
                    } else {
                        if (i11 == i8) {
                            j = j2 + this.x;
                            i4 = i8;
                            i3 = i9;
                            f91Var = f91Var2;
                            i = 7;
                            i9 = i7;
                        } else if (i11 == i9) {
                            j = j2 + this.s;
                            i3 = i9;
                            f91Var = f91Var2;
                            i = 7;
                            i2 = 9;
                            i9 = 0;
                            i4 = 1;
                        } else if (i11 == 5) {
                            j = j2 + this.w;
                            i3 = i9;
                            f91Var = f91Var2;
                            i = 7;
                            i4 = 6;
                        } else if (i11 == 6) {
                            j = j2 + this.J;
                            i3 = i9;
                            f91Var = f91Var2;
                            i = 7;
                            i4 = 100;
                        } else {
                            i = 7;
                            if (i11 == 7) {
                                j = j2 + this.f;
                                i4 = i9;
                                i3 = i4;
                                f91Var = f91Var2;
                                i2 = 9;
                                i9 = 5;
                            } else if (i11 == 8) {
                                j = j2 + this.n;
                                i4 = i9;
                                i3 = i4;
                                f91Var = f91Var2;
                            } else {
                                i2 = 9;
                                i3 = i9;
                                f91Var = f91Var2;
                                if (i11 == 9) {
                                    i9 = 1;
                                    j = j2 + this.I;
                                    i4 = 0;
                                } else {
                                    j = j2;
                                    i9 = 0;
                                    i4 = -1;
                                }
                            }
                        }
                        i2 = 9;
                    }
                    if (i4 != -1) {
                        f91Var2 = f91Var;
                    } else {
                        if (i11 == i) {
                            try {
                                file = new File(org.telegram.messenger.a.h(), "rasterized/wallpaper");
                                file.mkdirs();
                            } catch (Exception e) {
                                try {
                                    mk4.g(e, true);
                                    file = null;
                                } catch (Exception e2) {
                                    mk4.g(e2, true);
                                }
                            }
                            m0(file.getAbsolutePath(), 0, null, null);
                        }
                        File R0 = i11 == i2 ? an.R0() : i4 == 100 ? new File(hk4.k(i3), "acache") : hk4.k(i4);
                        if (R0 != null) {
                            f91Var2 = f91Var;
                            m0(R0.getAbsolutePath(), i9, null, f91Var2);
                        } else {
                            f91Var2 = f91Var;
                        }
                        iArr[0] = iArr[0] + 1;
                        zk7Var.run();
                        if (i4 == 100) {
                            File k = hk4.k(i3);
                            if (k != null) {
                                m0(k.getAbsolutePath(), 3, null, f91Var2);
                            }
                            iArr[0] = iArr[0] + 1;
                            zk7Var.run();
                        }
                        if (i4 == 0) {
                            i5 = 100;
                        } else if (i4 == 2) {
                            i5 = 101;
                        } else {
                            c = 0;
                            i6 = 101;
                            if (i4 == 3) {
                                File k2 = hk4.k(5);
                                if (k2 != null) {
                                    m0(k2.getAbsolutePath(), i9, null, f91Var2);
                                }
                                iArr[c] = iArr[c] + 1;
                                zk7Var.run();
                            }
                            if (i11 != i2) {
                                this.I = v0(an.R0(), 1);
                            } else {
                                if (i4 == i3) {
                                    this.f = v0(hk4.k(i3), 5);
                                    this.n = v0(hk4.k(i3), i3);
                                } else {
                                    if (i4 == 1) {
                                        this.s = v0(hk4.k(1), i9);
                                    } else if (i4 == 6) {
                                        this.w = v0(hk4.k(6), i9);
                                    } else if (i4 == 3) {
                                        if (i9 == 1) {
                                            long v0 = v0(hk4.k(3), i9);
                                            this.r = v0;
                                            this.r = v0(hk4.k(5), i9) + v0;
                                        } else {
                                            long v02 = v0(hk4.k(3), i9);
                                            this.x = v02;
                                            this.x = v0(hk4.k(5), i9) + v02;
                                        }
                                    } else if (i4 == 0) {
                                        long v03 = v0(hk4.k(0), i9);
                                        this.y = v03;
                                        this.y = v0(hk4.k(100), i9) + v03;
                                    } else if (i4 == 2) {
                                        long v04 = v0(hk4.k(2), i9);
                                        this.H = v04;
                                        this.H = v0(hk4.k(i6), i9) + v04;
                                    } else if (i4 == 100) {
                                        i3 = 4;
                                        this.J = v0(new File(hk4.k(4), "acache"), i9);
                                        long v05 = v0(hk4.k(4), 3);
                                        this.h = v05;
                                        this.J += v05;
                                        z2 = true;
                                    }
                                    i3 = 4;
                                }
                                z2 = true;
                                j2 = j;
                                i3 = 4;
                            }
                        }
                        File k3 = hk4.k(i5);
                        i6 = 101;
                        if (k3 != null) {
                            m0(k3.getAbsolutePath(), i9, null, f91Var2);
                        }
                        c = 0;
                        iArr[0] = iArr[0] + 1;
                        zk7Var.run();
                        if (i4 == 3) {
                        }
                        if (i11 != i2) {
                        }
                    }
                    j2 = j;
                }
                i2 = 9;
                i9 = 0;
                if (i4 != -1) {
                }
                j2 = j;
            } else {
                zArr = zArr2;
                i3 = i9;
                z = false;
            }
            i11++;
            i9 = i3;
            zArr2 = zArr;
            i7 = 2;
            i8 = 3;
        }
        long j3 = this.f + this.n + this.I + this.H + this.s + this.y + this.r + this.x + this.J + this.w;
        n0 = Long.valueOf(j3);
        this.K = j3;
        m0 = System.currentTimeMillis();
        Arrays.fill(zArr2, true);
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockSizeLong = statFs.getBlockSizeLong();
        long availableBlocksLong = statFs.getAvailableBlocksLong();
        this.L = statFs.getBlockCountLong() * blockSizeLong;
        this.M = availableBlocksLong * blockSizeLong;
        if (z) {
            uk4 uk4Var = hk4.I(this.currentAccount).d;
            uk4Var.f.clear();
            uk4.j.clear();
            uk4Var.i(new g24((Object) uk4Var, (byte) 23));
        }
        hk4.I(this.currentAccount).j();
        an.h3(new g91((byte) 0, j2, (a38) this, (Object) m91Var, z2));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        ba1 ba1Var = this.h0;
        if (ba1Var == null || ba1Var.j.isEmpty()) {
            return super.onBackPressed(z);
        }
        if (z) {
            this.h0.d();
            i91 i91Var = this.Q;
            if (i91Var != null) {
                i91Var.f(false);
                this.Q.e();
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        l0 = false;
        getNotificationCenter().b(this, e38.U4);
        this.e = at7.b0(this.currentAccount).T();
        Utilities.e.b(new b91(this, (byte) 2));
        this.e0 = System.currentTimeMillis();
        I0(false);
        G0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, e38.U4);
        try {
            df dfVar = this.c;
            if (dfVar != null) {
                dfVar.dismiss();
            }
        } catch (Exception unused) {
        }
        this.c = null;
        l0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        C0(i2, i4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        td0 td0Var;
        if (i == 4) {
            for (int i2 : iArr) {
                if (i2 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT < 30 || (td0Var = FilesMigrationService.e) == null) {
                return;
            }
            td0Var.z0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        this.a.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            c8 c8Var = this.g0;
            if (c8Var != null) {
                c8Var.setIconColor(ord.v0(null, ord.j7, false));
            }
            kl3 kl3Var = this.d0;
            if (kl3Var != null) {
                kl3Var.p0(ord.v0(null, ord.b5, false));
            }
            try {
                c8 c8Var2 = this.g0;
                if (c8Var2 != null) {
                    c8Var2.setTextColor(ord.v0(null, ord.k7, false));
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.k0) {
            this.k0 = true;
            e38.e().k(e38.A4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    public final void p0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = qo6.M0(2131748410, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) qo6.M0(2131748412, null));
        spannableStringBuilder.append((CharSequence) "\n\n");
        qz6.u("LocalDatabaseClearText2", null, 2131748411, new Object[]{an.j0(this.e, false, false)}, spannableStringBuilder);
        dfVar.X = spannableStringBuilder;
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        alertDialog$Builder.j(qo6.M0(2131752592, null), new n71((byte) 1, this, z));
        showDialog(dfVar);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            qsd.X(textView, ord.k7, null);
        }
    }

    public final void q0() {
        if (this.h0.j.size() == 0 || getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = qo6.M0(2131752021, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131752018, null);
        alertDialog$Builder.j(qo6.M0(2131752024, null), new c91(this, (byte) 0));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        showDialog(dfVar);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            qsd.X(textView, ord.k7, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0(File file, int i, LongSparseArray longSparseArray, ba1 ba1Var) {
        File[] listFiles;
        if (file == null || (listFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : listFiles) {
            if (l0) {
                return;
            }
            if (file2.isDirectory()) {
                s0(file2, i, longSparseArray, ba1Var);
            } else if (!file2.getName().equals(".nomedia")) {
                tk4 f = getFileLoader().d.f(file2, null);
                String lowerCase = file2.getName().toLowerCase();
                int i2 = (lowerCase.endsWith(".mp3") || lowerCase.endsWith(".m4a")) ? 3 : i;
                aa1 aa1Var = new aa1(file2);
                long length = file2.length();
                aa1Var.c = length;
                byte b = i2;
                if (f != null) {
                    aa1Var.b = f.a;
                    aa1Var.g = f.b;
                    int i3 = f.c;
                    aa1Var.h = i3;
                    b = i2;
                    if (i3 == 23) {
                        b = i2;
                        if (length > 0) {
                            b = 7;
                        }
                    }
                }
                aa1Var.d = b;
                long j = aa1Var.b;
                if (j != 0) {
                    q91 q91Var = (q91) longSparseArray.get(j, null);
                    q91 q91Var2 = q91Var;
                    if (q91Var == null) {
                        q91 q91Var3 = new q91(aa1Var.b);
                        longSparseArray.put(aa1Var.b, q91Var3);
                        q91Var2 = q91Var3;
                    }
                    q91Var2.a(aa1Var, b);
                }
                if (b != 6) {
                    ba1Var.e(b).add(aa1Var);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final boolean w0() {
        int i;
        boolean[] zArr = this.d;
        int length = zArr.length;
        boolean[] zArr2 = new boolean[length];
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.j0;
            if (i2 >= arrayList.size()) {
                break;
            }
            s91 s91Var = (s91) arrayList.get(i2);
            if (s91Var.a == 11 && !s91Var.i && (i = s91Var.f) >= 0) {
                zArr2[i] = true;
            }
            i2++;
        }
        for (int i3 = 0; i3 < length; i3++) {
            if (!zArr2[i3] && !zArr[i3]) {
                return false;
            }
        }
        return true;
    }

    public final void x0(df dfVar) {
        hk4.I(this.currentAccount).j();
        try {
            dfVar.dismiss();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void y0(boolean z, long j, m91 m91Var) {
        if (z) {
            nz5.z().f();
        }
        byte b = 1;
        try {
            df dfVar = this.c;
            if (dfVar != null) {
                dfVar.dismiss();
                this.c = null;
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        getMediaDataController().D0.b();
        an.i3(new hv((Object) this, j, (byte) 5), 150L);
        q57.e0(this.currentAccount).x(true);
        uk4 uk4Var = getFileLoader().d;
        uk4Var.d();
        uk4Var.a.b(new b91(this, b));
        m91Var.run();
    }

    public final void z0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        df dfVar = new df(3, null, getParentActivity());
        this.c = dfVar;
        dfVar.m0 = false;
        dfVar.r(500L);
        kq7 w1 = kq7.w1(this.currentAccount);
        w1.L1.b();
        w1.H1.b();
        w1.I1.b();
        w1.J1.b();
        w1.K1.b();
        if (z) {
            at7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new xq7(messagesStorage, (byte) 19));
        } else {
            at7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new xq7(messagesStorage2, (byte) 23));
        }
    }
}
