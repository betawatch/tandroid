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
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class z71 extends e implements kp7 {
    public static volatile boolean i0 = false;
    public static long j0;
    public static Long k0;
    public static Long l0;
    public static Long m0;
    public long E;
    public long F;
    public long G;
    public long H;
    public long I;
    public long J;
    public final long K;
    public boolean L;
    public boolean M;
    public l71 N;
    public FrameLayout O;
    public View P;
    public int Q;
    public int R;
    public int S;
    public fn0 T;
    public fn0 U;
    public int[] V;
    public float[] W;
    public w71 X;
    public n71 Y;
    public r71 Z;
    public x71 a;
    public mg3 a0;
    public fv b;
    public long b0;
    public ie c;
    public rna c0;
    public final boolean[] d;
    public a8 d0;
    public long e;
    public d81 e0;
    public long f;
    public final ArrayList f0;
    public final ArrayList g0;
    public long h;
    public boolean h0;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;
    public long y;

    public z71() {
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
        this.E = -1L;
        this.F = -1L;
        this.G = -1L;
        this.H = -1L;
        this.I = -1L;
        this.J = -1L;
        this.K = -1L;
        this.L = true;
        this.M = true;
        this.S = -1;
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
    }

    public static void d0(rfc rfcVar) {
        Long l = k0;
        if (l != null) {
            rfcVar.a(l);
            if (System.currentTimeMillis() - j0 < 5000) {
                return;
            }
        }
        Utilities.f.c(new jo0(rfcVar, (byte) 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void e0(String str, int i, int[] iArr, i71 i71Var) {
        File[] listFiles;
        int j02 = j0(i, str);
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
                    if (i71Var != null) {
                        i71Var.a(Float.valueOf(i2 / j02));
                    }
                } else if (!"drafts".equals(file2.getName())) {
                    e0(te4.p(str, "/", name), i, iArr, i71Var);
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
    public static int j0(int i, String str) {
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
                i2 = file2.isDirectory() ? i2 + j0(i, str + "/" + name) : i2 + 1;
            }
        }
        return i2;
    }

    public static String l0(float f) {
        if (f < 0.001f) {
            return String.format("<%.1f%%", Float.valueOf(0.1f));
        }
        float round = Math.round(f * 100.0f);
        return round <= 0.0f ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf((int) round));
    }

    public static void m0(q92 q92Var) {
        Long l;
        Long l2 = l0;
        if (l2 == null || (l = m0) == null) {
            Utilities.f.c(new vs0(q92Var, (byte) 14));
        } else {
            q92Var.a(l2, l);
        }
    }

    public static long n0(File file, int i) {
        if (file == null || i0) {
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

    public static boolean t0(int i, String str) {
        if (str == null || ad4.j(i) == null) {
            return false;
        }
        return str.contains(ad4.j(i).getAbsolutePath());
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
    public final void A0(boolean z) {
        boolean z2;
        float[] fArr;
        x71 x71Var;
        l71 l71Var;
        rna rnaVar;
        d81 d81Var;
        rna rnaVar2 = this.c0;
        boolean z3 = rnaVar2 != null && rnaVar2.f0;
        boolean z4 = (!z || System.currentTimeMillis() - this.b0 >= 80) ? z : false;
        ArrayList arrayList = this.f0;
        arrayList.clear();
        ArrayList arrayList2 = this.g0;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new v71(9, (String) null));
        arrayList2.add(new v71(10, (String) null));
        arrayList2.size();
        if (this.L) {
            arrayList2.add(new v71(12, (String) null));
            arrayList2.add(new v71(12, (String) null));
            arrayList2.add(new v71(12, (String) null));
            arrayList2.add(new v71(12, (String) null));
            arrayList2.add(new v71(12, (String) null));
        } else {
            ArrayList arrayList3 = new ArrayList();
            if (this.y > 0) {
                arrayList3.add(v71.b(0, this.y, nd6.M0(2131748485, null), brb.ck));
            }
            if (this.E > 0) {
                arrayList3.add(v71.b(1, this.E, nd6.M0(2131748481, null), brb.Yj));
            }
            if (this.r > 0) {
                arrayList3.add(v71.b(2, this.r, nd6.M0(2131748490, null), brb.Zj));
            }
            if (this.x > 0) {
                arrayList3.add(v71.b(3, this.x, nd6.M0(2131748487, null), brb.gk));
            }
            if (this.s > 0) {
                arrayList3.add(v71.b(4, this.s, nd6.M0(2131748497, null), brb.dk));
            }
            if (this.w > 0) {
                arrayList3.add(v71.b(5, this.w, nd6.M0(2131748482, null), brb.ak));
            }
            if (this.G > 0) {
                arrayList3.add(v71.b(6, this.G, nd6.M0(2131748483, null), brb.ek));
            }
            if (this.f > 0) {
                arrayList3.add(v71.b(7, this.f, nd6.M0(2131748484, null), brb.hk));
            }
            if (this.n > 0) {
                arrayList3.add(v71.b(8, this.n, nd6.M0(2131748488, null), brb.gk));
            }
            if (this.F > 0) {
                arrayList3.add(v71.b(9, this.F, nd6.M0(2131748489, null), brb.bk));
            }
            if (arrayList3.isEmpty()) {
                z2 = false;
                if (z2) {
                    arrayList2.size();
                    arrayList2.add(new v71(13, (String) null));
                    String M0 = nd6.M0(2131744439, null);
                    v71 v71Var = new v71(1);
                    v71Var.e = M0;
                    arrayList2.add(v71Var);
                }
                arrayList2.add(new v71(3, nd6.M0(2131753828, null)));
                arrayList2.add(new v71(0, 0));
                arrayList2.add(new v71(1, 0));
                arrayList2.add(new v71(2, 0));
                arrayList2.add(new v71(3, 0));
                String M02 = nd6.M0(2131748780, null);
                v71 v71Var2 = new v71(1);
                v71Var2.e = M02;
                arrayList2.add(v71Var2);
                if (this.I > 0) {
                    arrayList2.add(new v71(3, nd6.M0(2131748392, null)));
                    arrayList2.add(new v71(14));
                    String M03 = nd6.M0(2131748391, null);
                    v71 v71Var3 = new v71(1);
                    v71Var3.e = M03;
                    arrayList2.add(v71Var3);
                }
                this.S = -1;
                if (z2 && (d81Var = this.e0) != null && !d81Var.h()) {
                    this.S = arrayList2.size();
                    arrayList2.add(new v71(8, (String) null));
                }
                x71Var = this.a;
                if (x71Var != null) {
                    if (z4) {
                        x71Var.E(arrayList, arrayList2);
                    } else {
                        x71Var.f();
                    }
                }
                l71Var = this.N;
                if (l71Var != null) {
                    l71Var.d();
                }
                rnaVar = this.c0;
                if (rnaVar == null) {
                    if (z3 && this.S != -1) {
                        rnaVar.a();
                    }
                    rna rnaVar3 = this.c0;
                    rnaVar3.C();
                    rnaVar3.requestLayout();
                    rnaVar3.invalidate();
                    return;
                }
                return;
            }
            Collections.sort(arrayList3, new ta((byte) 13));
            ((v71) arrayList3.get(arrayList3.size() - 1)).j = true;
            if (this.W == null) {
                this.W = new float[11];
            }
            int i = 0;
            while (true) {
                fArr = this.W;
                if (i >= fArr.length) {
                    break;
                }
                fArr[i] = v0(i);
                i++;
            }
            int[] iArr = this.V;
            if (iArr == null) {
                iArr = new int[11];
                this.V = iArr;
            }
            hm.a3(fArr, iArr);
            if (arrayList3.size() > 5) {
                arrayList2.addAll(arrayList3.subList(0, 4));
                long j = 0;
                int i2 = 0;
                for (int i3 = 4; i3 < arrayList3.size(); i3++) {
                    ((v71) arrayList3.get(i3)).i = true;
                    j += ((v71) arrayList3.get(i3)).g;
                    i2 += this.V[((v71) arrayList3.get(i3)).f];
                }
                this.V[10] = i2;
                arrayList2.add(v71.b(-1, j, nd6.M0(2131748486, null), brb.bk));
                if (!this.M) {
                    arrayList2.addAll(arrayList3.subList(4, arrayList3.size()));
                }
            } else {
                arrayList2.addAll(arrayList3);
            }
        }
        z2 = true;
        if (z2) {
        }
        arrayList2.add(new v71(3, nd6.M0(2131753828, null)));
        arrayList2.add(new v71(0, 0));
        arrayList2.add(new v71(1, 0));
        arrayList2.add(new v71(2, 0));
        arrayList2.add(new v71(3, 0));
        String M022 = nd6.M0(2131748780, null);
        v71 v71Var22 = new v71(1);
        v71Var22.e = M022;
        arrayList2.add(v71Var22);
        if (this.I > 0) {
        }
        this.S = -1;
        if (z2) {
            this.S = arrayList2.size();
            arrayList2.add(new v71(8, (String) null));
        }
        x71Var = this.a;
        if (x71Var != null) {
        }
        l71Var = this.N;
        if (l71Var != null) {
        }
        rnaVar = this.c0;
        if (rnaVar == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.I6));
        hashSet.add(Integer.valueOf(brb.N6));
        hashSet.add(Integer.valueOf(brb.M6));
        hashSet.add(Integer.valueOf(brb.Mj));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackground(null);
        this.simpleActionBar.setTitlesAlpha(0.0f);
        byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new ge0(false));
        this.simpleActionBar.setTitle(nd6.M0(2131744441, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 14));
        this.simpleActionBar.s().b(1, 0, nd6.M0(2131752598, null), null, 0, null).getTextView().setTextColor(brb.w0(null, brb.Fi, false));
        byte b2 = 2;
        byte b3 = 3;
        a8 e = this.simpleActionBar.v().a(2, R.drawable.ic_ab_other).e(3, R.drawable.msg_delete, nd6.M0(2131752009, null));
        this.d0 = e;
        int i = brb.p7;
        e.setIconColor(brb.w0(null, i, false));
        this.d0.setTextColor(brb.w0(null, brb.q7, false));
        this.d0.h(0.12f, i);
        boolean z = f21.a;
        if (this.d0 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) nd6.M0(2131752009, null));
            this.d0.setText(spannableStringBuilder);
        }
        this.a = new x71(this, context, b);
        rna rnaVar = new rna(context);
        this.c0 = rnaVar;
        rnaVar.setDebugLoggingEnabled(true);
        this.c0.setCommonInsetsManagedExternally(true);
        this.c0.setGeometry(new tp9((Object) this, (byte) 13));
        rna rnaVar2 = this.c0;
        this.fragmentView = rnaVar2;
        asb.h(brb.a7, null, rnaVar2);
        fv fvVar = new fv(b3, context, this);
        this.b = fvVar;
        fvVar.t1();
        this.b.setClipToPadding(false);
        this.b.setVerticalScrollBarEnabled(false);
        fv fvVar2 = this.b;
        rna rnaVar3 = this.c0;
        rnaVar3.getClass();
        byte b4 = 5;
        fvVar2.setLayoutManager(new ug2((Object) rnaVar3, b4));
        this.c0.v(this.b, new f71(this, b2));
        this.b.setAdapter(this.a);
        k71 k71Var = new k71(this);
        k71Var.n(350L);
        r53 r53Var = r53.h;
        k71Var.o(r53Var);
        k71Var.C = false;
        k71Var.m = false;
        this.b.setItemAnimator(k71Var);
        this.b.setOnItemClickListener(new f71(this, b3));
        this.b.j(new y(this, (byte) 12));
        View view = new View(context);
        this.P = view;
        rnaVar2.addView(view, dve.e(-1, 0, 48));
        this.T = new fn0(0, new f71(this, (byte) 4), r53Var, 380L, false);
        this.U = new fn0(1, new f71(this, b4), r53Var, 380L, false);
        z0();
        getBaseSimpleGlass().h(rnaVar2, this.b, this.simpleActionBar, this.resourceProvider);
        l71 l71Var = new l71(this, context, this, this.glassEngine, this.c0);
        this.N = l71Var;
        l71Var.E = true;
        FrameLayout frameLayout = l71Var.c;
        hm.B2(frameLayout);
        frameLayout.setTranslationY(0.0f);
        this.O = frameLayout;
        jm0 c = getBaseSimpleGlass().c.c(this.O, null, false);
        c.q(swd.l(this.resourceProvider));
        c.r(hm.L(9.66f));
        c.s(hm.L(18.0f));
        frameLayout.setBackground(c);
        rna rnaVar4 = this.c0;
        l71 l71Var2 = this.N;
        xlc viewPager = l71Var2.getViewPager();
        l71 l71Var3 = this.N;
        Objects.requireNonNull(l71Var3);
        rnaVar4.y(l71Var2, viewPager, new zg0(l71Var3, (byte) 23));
        this.c0.z(this.O);
        this.O.setLayoutParams(dve.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.simpleActionBar.bringToFront();
        this.O.bringToFront();
        this.N.setDelegate(new p15(this));
        this.N.setCacheModel(this.e0);
        getBaseSimpleGlass().o = new eh0(this, new zg0(rnaVar2, (byte) 22), b3);
        this.P.setBackground(getBaseSimpleGlass().a(this.P));
        this.simpleActionBar.setBackground(null);
        u0(this.Q, this.R);
        return this.fragmentView;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.O4) {
            try {
                ie ieVar = this.c;
                if (ieVar != null) {
                    ieVar.dismiss();
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
            this.c = null;
            if (this.a != null) {
                this.e = nh7.a0(this.currentAccount).S();
                if (this.d0 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) nd6.M0(2131752009, null));
                    this.d0.setText(spannableStringBuilder);
                }
                A0(true);
            }
        }
    }

    public final void f0(t71 t71Var, c55[] c55VarArr, d81 d81Var) {
        u71 u71Var;
        HashSet hashSet;
        long j;
        long j2;
        c55 c55Var;
        ie ieVar = new ie(3, null, getParentActivity());
        ieVar.j0 = false;
        ieVar.q(500L);
        HashSet hashSet2 = new HashSet();
        long j3 = this.H;
        int i = 0;
        while (i < 8) {
            if ((c55VarArr == null || ((c55Var = c55VarArr[i]) != null && c55Var.b)) && (u71Var = (u71) t71Var.d.get(i)) != null) {
                hashSet2.addAll(u71Var.b);
                hashSet = hashSet2;
                long j4 = t71Var.c;
                long j5 = u71Var.a;
                t71Var.c = j4 - j5;
                this.H -= j5;
                this.J += j5;
                t71Var.d.delete(i);
                if (i == 0) {
                    this.y -= u71Var.a;
                } else if (i == 1) {
                    this.E -= u71Var.a;
                } else if (i == 2) {
                    this.r -= u71Var.a;
                } else if (i == 3) {
                    this.x -= u71Var.a;
                } else if (i == 4) {
                    this.s -= u71Var.a;
                } else if (i == 5) {
                    this.G -= u71Var.a;
                } else {
                    char c = 7;
                    if (i == 7) {
                        int i2 = 0;
                        while (i2 < u71Var.b.size()) {
                            c81 c81Var = (c81) u71Var.b.get(i2);
                            String absolutePath = ((c81) u71Var.b.get(i2)).a.getAbsolutePath();
                            char c2 = t0(6, absolutePath) ? c : (t0(0, absolutePath) || t0(100, absolutePath)) ? (char) 0 : (t0(2, absolutePath) || t0(101, absolutePath)) ? (char) 1 : (char) 6;
                            int i3 = i2;
                            if (c2 == c) {
                                j2 = j3;
                                this.w -= c81Var.c;
                            } else {
                                j2 = j3;
                                if (c2 == 0) {
                                    this.y -= c81Var.c;
                                } else if (c2 == 1) {
                                    this.E -= c81Var.c;
                                } else {
                                    this.f -= c81Var.c;
                                }
                            }
                            i2 = i3 + 1;
                            j3 = j2;
                            c = 7;
                        }
                    } else {
                        j = j3;
                        this.f -= u71Var.a;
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
        if (t71Var.d.size() == 0) {
            this.e0.b.remove(t71Var);
        }
        A0(true);
        if (d81Var != null) {
            Iterator it = d81Var.j.iterator();
            while (it.hasNext()) {
                c81 c81Var2 = (c81) it.next();
                HashSet hashSet4 = hashSet3;
                if (!hashSet4.contains(c81Var2)) {
                    long j7 = this.H;
                    long j8 = c81Var2.c;
                    this.H = j7 - j8;
                    this.J += j8;
                    hashSet4.add(c81Var2);
                    t71Var.b(c81Var2);
                    byte b = c81Var2.d;
                    if (b == 0) {
                        this.y -= c81Var2.c;
                    } else if (b == 1) {
                        this.E -= c81Var2.c;
                    } else if (b == 2) {
                        this.r -= c81Var2.c;
                    } else if (b == 3) {
                        this.x -= c81Var2.c;
                    } else if (b == 4) {
                        this.s -= c81Var2.c;
                    }
                }
                hashSet3 = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet3;
        Iterator it2 = hashSet5.iterator();
        while (it2.hasNext()) {
            c81 c81Var3 = (c81) it2.next();
            d81 d81Var2 = this.e0;
            if (d81Var2.j.remove(c81Var3)) {
                d81Var2.k -= c81Var3.c;
            }
            ArrayList e = d81Var2.e(c81Var3.d);
            if (e != null) {
                e.remove(c81Var3);
            }
        }
        v31 Q = d41.b0(this).Q(R.raw.ic_delete, 36, nd6.a0(null, null, 2131752594, hm.i0(j6 - this.H, false, false)));
        Q.s = false;
        Q.j();
        ArrayList arrayList = new ArrayList(hashSet5);
        ld4 ld4Var = getFileLoader().d;
        ld4Var.getClass();
        ld4Var.h(new lx3(ld4Var, arrayList, (byte) 23));
        getFileLoader().c();
        getFileLoader().getClass();
        ad4.K.c(new tv0(this, arrayList, ieVar, (byte) 9));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g0(p pVar, p71 p71Var) {
        boolean[] zArr;
        int i;
        int i2;
        int i3;
        i71 i71Var;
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
        i71 i71Var2 = new i71(pVar, iArr, i10, b);
        u97 u97Var = new u97((Object) pVar, (Object) iArr, i10, currentTimeMillis, (byte) 4);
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
                    i71Var = i71Var2;
                    i = 7;
                    i4 = 0;
                } else if (i11 == 1) {
                    j = j2 + this.E;
                    i4 = i7;
                    i3 = i9;
                    i71Var = i71Var2;
                    i = 7;
                } else {
                    if (i11 == i7) {
                        j = j2 + this.r;
                        i4 = i8;
                        i3 = i9;
                        i71Var = i71Var2;
                        i = 7;
                        i2 = 9;
                        i9 = 1;
                    } else {
                        if (i11 == i8) {
                            j = j2 + this.x;
                            i4 = i8;
                            i3 = i9;
                            i71Var = i71Var2;
                            i = 7;
                            i9 = i7;
                        } else if (i11 == i9) {
                            j = j2 + this.s;
                            i3 = i9;
                            i71Var = i71Var2;
                            i = 7;
                            i2 = 9;
                            i9 = 0;
                            i4 = 1;
                        } else if (i11 == 5) {
                            j = j2 + this.w;
                            i3 = i9;
                            i71Var = i71Var2;
                            i = 7;
                            i4 = 6;
                        } else if (i11 == 6) {
                            j = j2 + this.G;
                            i3 = i9;
                            i71Var = i71Var2;
                            i = 7;
                            i4 = 100;
                        } else {
                            i = 7;
                            if (i11 == 7) {
                                j = j2 + this.f;
                                i4 = i9;
                                i3 = i4;
                                i71Var = i71Var2;
                                i2 = 9;
                                i9 = 5;
                            } else if (i11 == 8) {
                                j = j2 + this.n;
                                i4 = i9;
                                i3 = i4;
                                i71Var = i71Var2;
                            } else {
                                i2 = 9;
                                i3 = i9;
                                i71Var = i71Var2;
                                if (i11 == 9) {
                                    i9 = 1;
                                    j = j2 + this.F;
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
                        i71Var2 = i71Var;
                    } else {
                        if (i11 == i) {
                            try {
                                file = new File(a.h(), "rasterized/wallpaper");
                                file.mkdirs();
                            } catch (Exception e) {
                                try {
                                    fd4.g(e, true);
                                    file = null;
                                } catch (Exception e2) {
                                    fd4.g(e2, true);
                                }
                            }
                            e0(file.getAbsolutePath(), 0, null, null);
                        }
                        File O0 = i11 == i2 ? hm.O0() : i4 == 100 ? new File(ad4.j(i3), "acache") : ad4.j(i4);
                        if (O0 != null) {
                            i71Var2 = i71Var;
                            e0(O0.getAbsolutePath(), i9, null, i71Var2);
                        } else {
                            i71Var2 = i71Var;
                        }
                        iArr[0] = iArr[0] + 1;
                        u97Var.run();
                        if (i4 == 100) {
                            File j3 = ad4.j(i3);
                            if (j3 != null) {
                                e0(j3.getAbsolutePath(), 3, null, i71Var2);
                            }
                            iArr[0] = iArr[0] + 1;
                            u97Var.run();
                        }
                        if (i4 == 0) {
                            i5 = 100;
                        } else if (i4 == 2) {
                            i5 = 101;
                        } else {
                            c = 0;
                            i6 = 101;
                            if (i4 == 3) {
                                File j4 = ad4.j(5);
                                if (j4 != null) {
                                    e0(j4.getAbsolutePath(), i9, null, i71Var2);
                                }
                                iArr[c] = iArr[c] + 1;
                                u97Var.run();
                            }
                            if (i11 != i2) {
                                this.F = n0(hm.O0(), 1);
                            } else {
                                if (i4 == i3) {
                                    this.f = n0(ad4.j(i3), 5);
                                    this.n = n0(ad4.j(i3), i3);
                                } else {
                                    if (i4 == 1) {
                                        this.s = n0(ad4.j(1), i9);
                                    } else if (i4 == 6) {
                                        this.w = n0(ad4.j(6), i9);
                                    } else if (i4 == 3) {
                                        if (i9 == 1) {
                                            long n0 = n0(ad4.j(3), i9);
                                            this.r = n0;
                                            this.r = n0(ad4.j(5), i9) + n0;
                                        } else {
                                            long n02 = n0(ad4.j(3), i9);
                                            this.x = n02;
                                            this.x = n0(ad4.j(5), i9) + n02;
                                        }
                                    } else if (i4 == 0) {
                                        long n03 = n0(ad4.j(0), i9);
                                        this.y = n03;
                                        this.y = n0(ad4.j(100), i9) + n03;
                                    } else if (i4 == 2) {
                                        long n04 = n0(ad4.j(2), i9);
                                        this.E = n04;
                                        this.E = n0(ad4.j(i6), i9) + n04;
                                    } else if (i4 == 100) {
                                        i3 = 4;
                                        this.G = n0(new File(ad4.j(4), "acache"), i9);
                                        long n05 = n0(ad4.j(4), 3);
                                        this.h = n05;
                                        this.G += n05;
                                        z2 = true;
                                    }
                                    i3 = 4;
                                }
                                z2 = true;
                                j2 = j;
                                i3 = 4;
                            }
                        }
                        File j5 = ad4.j(i5);
                        i6 = 101;
                        if (j5 != null) {
                            e0(j5.getAbsolutePath(), i9, null, i71Var2);
                        }
                        c = 0;
                        iArr[0] = iArr[0] + 1;
                        u97Var.run();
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
        long j6 = this.f + this.n + this.F + this.E + this.s + this.y + this.r + this.x + this.G + this.w;
        k0 = Long.valueOf(j6);
        this.H = j6;
        j0 = System.currentTimeMillis();
        Arrays.fill(zArr2, true);
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockSizeLong = statFs.getBlockSizeLong();
        long availableBlocksLong = statFs.getAvailableBlocksLong();
        this.I = statFs.getBlockCountLong() * blockSizeLong;
        this.J = availableBlocksLong * blockSizeLong;
        if (z) {
            ld4 ld4Var = ad4.G(this.currentAccount).d;
            ld4Var.f.clear();
            ld4Var.h(new zw3((Object) ld4Var, (byte) 20));
        }
        ad4.G(this.currentAccount).i();
        hm.c3(new j71((byte) 0, j2, (kp7) this, (Object) p71Var, z2));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        t10 t10Var = new t10(this, (byte) 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.b, 16, new Class[]{rpb.class, upa.class, b8b.class, fh5.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.d6));
        arrayList.add(new csb(this.b, 0, new Class[]{b8b.class}, new String[]{"paintFill"}, (Drawable[]) null, (bsb) null, brb.Kj));
        int i = brb.y6;
        arrayList.add(new csb(this.b, 0, new Class[]{b8b.class}, new String[]{"calculationgTextView"}, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, brb.h5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Yj));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Zj));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.ak));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.bk));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.ck));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.dk));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.ek));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.fk));
        return arrayList;
    }

    public final void h0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = nd6.M0(2131748493, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) nd6.M0(2131748495, null));
        spannableStringBuilder.append((CharSequence) "\n\n");
        ow6.s("LocalDatabaseClearText2", null, 2131748494, new Object[]{hm.i0(this.e, false, false)}, spannableStringBuilder);
        ieVar.U = spannableStringBuilder;
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.j(nd6.M0(2131752598, null), new t51((byte) 1, this, z));
        showDialog(ieVar);
        TextView textView = (TextView) ieVar.c(-1);
        if (textView != null) {
            asb.X(textView, brb.q7, null);
        }
    }

    public final void i0() {
        if (this.e0.j.size() == 0 || getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = nd6.M0(2131752031, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131752028, null);
        alertDialog$Builder.j(nd6.M0(2131752034, null), new f71(this, (byte) 0));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        showDialog(ieVar);
        TextView textView = (TextView) ieVar.c(-1);
        if (textView != null) {
            asb.X(textView, brb.q7, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return !this.h0 ? super.isLightStatusBar() : hm.B(brb.w0(null, brb.a7, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        rna rnaVar;
        return this.N == null || motionEvent == null || (rnaVar = this.c0) == null || !rnaVar.c() || this.c0.o(motionEvent.getX(), motionEvent.getY()) || this.N.getViewPager().b == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k0(File file, int i, LongSparseArray longSparseArray, d81 d81Var) {
        File[] listFiles;
        if (file == null || (listFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : listFiles) {
            if (i0) {
                return;
            }
            if (file2.isDirectory()) {
                k0(file2, i, longSparseArray, d81Var);
            } else if (!file2.getName().equals(".nomedia")) {
                kd4 e = getFileLoader().d.e(file2, null);
                String lowerCase = file2.getName().toLowerCase();
                int i2 = (lowerCase.endsWith(".mp3") || lowerCase.endsWith(".m4a")) ? 3 : i;
                c81 c81Var = new c81(file2);
                long length = file2.length();
                c81Var.c = length;
                byte b = i2;
                if (e != null) {
                    c81Var.b = e.a;
                    c81Var.g = e.b;
                    int i3 = e.c;
                    c81Var.h = i3;
                    b = i2;
                    if (i3 == 23) {
                        b = i2;
                        if (length > 0) {
                            b = 7;
                        }
                    }
                }
                c81Var.d = b;
                long j = c81Var.b;
                if (j != 0) {
                    t71 t71Var = (t71) longSparseArray.get(j, null);
                    t71 t71Var2 = t71Var;
                    if (t71Var == null) {
                        t71 t71Var3 = new t71(c81Var.b);
                        longSparseArray.put(c81Var.b, t71Var3);
                        t71Var2 = t71Var3;
                    }
                    t71Var2.a(c81Var, b);
                }
                if (b != 6) {
                    d81Var.e(b).add(c81Var);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final boolean o0() {
        int i;
        boolean[] zArr = this.d;
        int length = zArr.length;
        boolean[] zArr2 = new boolean[length];
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.g0;
            if (i2 >= arrayList.size()) {
                break;
            }
            v71 v71Var = (v71) arrayList.get(i2);
            if (v71Var.a == 11 && !v71Var.i && (i = v71Var.f) >= 0) {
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

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        d81 d81Var = this.e0;
        if (d81Var == null || d81Var.j.isEmpty()) {
            return super.onBackPressed(z);
        }
        if (z) {
            this.e0.d();
            l71 l71Var = this.N;
            if (l71Var != null) {
                l71Var.f(false);
                this.N.e();
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        i0 = false;
        getNotificationCenter().b(this, op7.O4);
        this.e = nh7.a0(this.currentAccount).S();
        Utilities.e.c(new e71(this, (byte) 2));
        this.b0 = System.currentTimeMillis();
        A0(false);
        y0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, op7.O4);
        try {
            ie ieVar = this.c;
            if (ieVar != null) {
                ieVar.dismiss();
            }
        } catch (Exception unused) {
        }
        this.c = null;
        i0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        u0(i2, i4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        ac0 ac0Var;
        if (i == 4) {
            for (int i2 : iArr) {
                if (i2 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT < 30 || (ac0Var = FilesMigrationService.e) == null) {
                return;
            }
            ac0Var.E0();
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
            a8 a8Var = this.d0;
            if (a8Var != null) {
                a8Var.setIconColor(brb.w0(null, brb.p7, false));
            }
            mg3 mg3Var = this.a0;
            if (mg3Var != null) {
                mg3Var.t0(brb.w0(null, brb.h5, false));
            }
            try {
                a8 a8Var2 = this.d0;
                if (a8Var2 != null) {
                    a8Var2.setTextColor(brb.w0(null, brb.q7, false));
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.h0) {
            this.h0 = true;
            op7.e().k(op7.u4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    public final void p0(ie ieVar) {
        ad4.G(this.currentAccount).i();
        try {
            ieVar.dismiss();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void q0(boolean z, long j, p71 p71Var) {
        if (z) {
            dp5.z().f();
        }
        byte b = 1;
        try {
            ie ieVar = this.c;
            if (ieVar != null) {
                ieVar.dismiss();
                this.c = null;
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        getMediaDataController().A0.b();
        hm.d3(new ju((Object) this, j, (byte) 5), 150L);
        iu6.d0(this.currentAccount).w(true);
        ld4 ld4Var = getFileLoader().d;
        ld4Var.d();
        ld4Var.a.c(new e71(this, b));
        p71Var.run();
    }

    public final void r0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        ie ieVar = new ie(3, null, getParentActivity());
        this.c = ieVar;
        ieVar.j0 = false;
        ieVar.q(500L);
        ye7 t1 = ye7.t1(this.currentAccount);
        t1.G1.b();
        t1.C1.b();
        t1.D1.b();
        t1.E1.b();
        t1.F1.b();
        if (z) {
            nh7 messagesStorage = getMessagesStorage();
            messagesStorage.a.c(new lf7(messagesStorage, (byte) 17));
        } else {
            nh7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.c(new lf7(messagesStorage2, (byte) 21));
        }
    }

    public final /* synthetic */ void s0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        z0();
        this.fragmentView.invalidate();
    }

    public final void u0(int i, int i2) {
        this.Q = i;
        this.R = i2;
        fv fvVar = this.b;
        if (fvVar != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2;
            int y = b10.y(48.0f, i, -hm.L(8.0f));
            int y2 = b10.y(48.0f, i2, -hm.L(8.0f));
            hm.v3(fvVar, 0, y, 0, y2);
            fvVar.setPadding(0, (currentActionBarHeight + i) - y, 0, i2 - y2);
            View view = this.P;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = hm.L(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
                this.P.setLayoutParams(layoutParams);
                z0();
            }
            if (this.c0 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
                this.c0.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                rna rnaVar = this.c0;
                rnaVar.C();
                rnaVar.requestLayout();
                rnaVar.invalidate();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final long v0(int i) {
        switch (i) {
            case 0:
                return this.y;
            case 1:
                return this.E;
            case 2:
                return this.r;
            case 3:
                return this.x;
            case 4:
                return this.s;
            case 5:
                return this.w;
            case 6:
                return this.G;
            case 7:
                return this.f;
            case 8:
                return this.n;
            case 9:
                return this.F;
            default:
                return 0L;
        }
    }

    public final void w0(View view) {
        int i;
        int i2;
        int i3;
        boolean o0 = o0();
        boolean[] zArr = this.d;
        ArrayList arrayList = this.g0;
        if (o0) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                v71 v71Var = (v71) arrayList.get(i4);
                if (v71Var.a != 11 || v71Var.i || (i3 = v71Var.f) < 0 || !zArr[i3]) {
                }
            }
            xx0.E.a();
            if (view != null) {
                hm.A3(-3.0f, view, null);
                return;
            }
            return;
        }
        if (this.M) {
            int length = zArr.length;
            boolean[] zArr2 = new boolean[length];
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                v71 v71Var2 = (v71) arrayList.get(i5);
                if (v71Var2.a == 11 && !v71Var2.i && (i2 = v71Var2.f) >= 0) {
                    zArr2[i2] = true;
                }
            }
            for (int i6 = 0; i6 < length; i6++) {
                if (!zArr2[i6]) {
                    zArr[i6] = !o0;
                }
            }
        } else {
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                v71 v71Var3 = (v71) arrayList.get(i7);
                if (v71Var3.a == 11 && v71Var3.i && (i = v71Var3.f) >= 0) {
                    zArr[i] = !o0;
                }
            }
        }
        for (int i8 = 0; i8 < this.b.getChildCount(); i8++) {
            View childAt = this.b.getChildAt(i8);
            if (childAt instanceof ai2) {
                this.b.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0) {
                    v71 v71Var4 = (v71) arrayList.get(S);
                    if (v71Var4.a == 11) {
                        int i9 = v71Var4.f;
                        if (i9 < 0) {
                            ((ai2) childAt).c(!o0, true);
                        } else {
                            ((ai2) childAt).c(zArr[i9], true);
                        }
                    }
                }
            }
        }
        y0();
    }

    public final void x0() {
        String G;
        int size = this.e0.j.size();
        l71 l71Var = this.N;
        boolean z = false;
        if (size <= 0) {
            l71Var.f(false);
            return;
        }
        if (l71Var != null) {
            boolean isEmpty = this.e0.l.isEmpty();
            d81 d81Var = this.e0;
            if (isEmpty) {
                G = nd6.G(d81Var.j.size(), "Files", Integer.valueOf(this.e0.j.size()));
            } else {
                ArrayList arrayList = d81Var.b;
                int size2 = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    t71 t71Var = (t71) obj;
                    if (this.e0.l.contains(Long.valueOf(t71Var.a))) {
                        i += t71Var.b;
                    }
                }
                int size3 = this.e0.j.size() - i;
                d81 d81Var2 = this.e0;
                G = size3 > 0 ? te4.y(nd6.G(d81Var2.l.size(), "Chats", Integer.valueOf(this.e0.l.size())), ", ", nd6.G(size3, "Files", Integer.valueOf(size3))) : nd6.G(d81Var2.l.size(), "Chats", Integer.valueOf(this.e0.l.size()));
            }
            String i02 = hm.i0(this.e0.k, false, false);
            eoa eoaVar = this.simpleActionBar;
            boolean z2 = nd6.a0;
            eoaVar.s();
            eoaVar.f.c(i02, !z2 && eoaVar.A() && eoaVar.M, true);
            eoa eoaVar2 = this.simpleActionBar;
            boolean z3 = nd6.a0;
            eoaVar2.s();
            if (eoaVar2.h == null) {
                if (!TextUtils.isEmpty(G)) {
                    jo joVar = new jo(eoaVar2.getContext(), true, true, true);
                    eoaVar2.h = joVar;
                    joVar.setTextSize(hm.L(14.0f));
                    eoaVar2.h.setTextColor(eoaVar2.l0);
                    eoaVar2.h.setGravity(19);
                    eoaVar2.h.setEllipsizeByGradient(true);
                    eoaVar2.h.b(0.35f, 320L, r53.h);
                    eoaVar2.addView(eoaVar2.h, eoaVar2.indexOfChild(eoaVar2.b), dve.e(-1, 18, 51));
                    eoaVar2.m();
                }
                this.N.f(true);
            }
            jo joVar2 = eoaVar2.h;
            boolean z4 = (joVar2 == null || joVar2.getTag() == null) ? false : true;
            eoaVar2.h.c(G, !z3 && eoaVar2.A() && eoaVar2.M, true);
            eoaVar2.h.setTag(TextUtils.isEmpty(G) ? null : 1);
            jo joVar3 = eoaVar2.h;
            if (joVar3 != null && joVar3.getTag() != null) {
                z = true;
            }
            if (z4 != z) {
                eoaVar2.requestLayout();
            }
            this.N.f(true);
        }
    }

    public final void y0() {
        w71 w71Var = this.X;
        boolean z = false;
        if (w71Var != null) {
            if (this.L) {
                w71Var.e(-1L, true, new y61[0]);
            } else if (this.H > 0) {
                y61[] y61VarArr = new y61[11];
                int i = 0;
                while (true) {
                    ArrayList arrayList = this.g0;
                    if (i >= arrayList.size()) {
                        break;
                    }
                    v71 v71Var = (v71) arrayList.get(i);
                    if (v71Var.a == 11) {
                        int i2 = v71Var.f;
                        boolean[] zArr = this.d;
                        if (i2 >= 0) {
                            long j = v71Var.g;
                            boolean z2 = zArr[i2];
                            y61 y61Var = new y61();
                            y61Var.c = j;
                            y61Var.b = z2;
                            y61VarArr[i2] = y61Var;
                        } else if (this.M) {
                            long j2 = v71Var.g;
                            boolean z3 = zArr[10];
                            y61 y61Var2 = new y61();
                            y61Var2.c = j2;
                            y61Var2.b = z3;
                            y61VarArr[10] = y61Var2;
                        }
                    }
                    i++;
                }
                if (System.currentTimeMillis() - this.b0 < 80) {
                    this.X.n.e(true, 0.0f);
                }
                this.X.e(this.H, true, y61VarArr);
            } else {
                w71Var.e(0L, true, new y61[0]);
            }
        }
        r71 r71Var = this.Z;
        if (r71Var == null || this.L) {
            return;
        }
        z71 z71Var = r71Var.d;
        boolean[] zArr2 = z71Var.d;
        long j3 = (zArr2[0] ? z71Var.y : 0L) + (zArr2[1] ? z71Var.E : 0L) + (zArr2[2] ? z71Var.r : 0L) + (zArr2[3] ? z71Var.x : 0L) + (zArr2[4] ? z71Var.s : 0L) + (zArr2[5] ? z71Var.w : 0L) + (zArr2[6] ? z71Var.G : 0L) + (zArr2[7] ? z71Var.f : 0L) + (zArr2[8] ? z71Var.n : 0L) + (zArr2[9] ? z71Var.F : 0L);
        ArrayList arrayList2 = z71Var.g0;
        int i3 = 0;
        while (true) {
            if (i3 >= arrayList2.size()) {
                z = true;
                break;
            }
            v71 v71Var2 = (v71) arrayList2.get(i3);
            if (v71Var2.a == 11) {
                int i4 = v71Var2.f;
                if (i4 < 0) {
                    i4 = zArr2.length - 1;
                }
                if (!zArr2[i4]) {
                    break;
                }
            }
            i3++;
        }
        r71Var.a(j3, z);
    }

    public final void z0() {
        View view = this.P;
        if (view == null) {
            return;
        }
        fn0 fn0Var = this.T;
        float f = fn0Var == null ? 0.0f : fn0Var.e;
        fn0 fn0Var2 = this.U;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (fn0Var2 != null ? fn0Var2.e : 0.0f)) * hm.L(44.0f)));
    }
}
