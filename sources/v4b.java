// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.URLSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v4b extends qa9 {
    public int d;
    public int d0;
    public final /* synthetic */ q5b e0;
    public int c = -1;
    public int e = -1;
    public int f = -1;
    public int h = -1;
    public int n = -1;
    public int r = -1;
    public int s = -1;
    public int w = -1;
    public int x = -1;
    public int y = -1;
    public int E = -1;
    public int F = -1;
    public int G = -1;
    public int H = -1;
    public int I = -1;
    public int J = -1;
    public int K = -1;
    public int L = -1;
    public int M = -1;
    public int N = -1;
    public int O = -1;
    public int P = -1;
    public int Q = -1;
    public int R = -1;
    public int S = -1;
    public int T = -1;
    public int U = -1;
    public int V = -1;
    public int W = -1;
    public int X = -1;
    public int Y = -1;
    public int Z = -1;
    public int a0 = -1;
    public final rs b0 = new rs(0);
    public final rs c0 = new rs(0);

    public v4b(q5b q5bVar) {
        this.e0 = q5bVar;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return i == 9 || i == 15;
    }

    public final void E() {
        this.e = -1;
        this.h = -1;
        this.r = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.J = -1;
        this.K = -1;
        this.f = -1;
        this.I = -1;
        this.s = -1;
        this.n = -1;
        this.E = -1;
        this.H = -1;
        this.G = -1;
        this.F = -1;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.S = -1;
        this.T = -1;
        this.U = -1;
        this.V = -1;
        this.W = -1;
        this.X = -1;
        this.Y = -1;
        this.Z = -1;
        this.a0 = -1;
        this.d0 = 0;
        rs rsVar = this.c0;
        rsVar.clear();
        rs rsVar2 = this.b0;
        rsVar2.clear();
        q5b q5bVar = this.e0;
        ArrayList arrayList = q5bVar.z0;
        ArrayList arrayList2 = q5bVar.Q;
        ArrayList arrayList3 = q5bVar.R;
        ArrayList arrayList4 = q5bVar.P;
        if (q5bVar.c0) {
            if (q5bVar.H != null) {
                int i = this.d0;
                this.c = i;
                this.d0 = i + 2;
                this.d = i + 1;
            }
            c5b c5bVar = q5bVar.d;
            if (c5bVar != null && !c5bVar.l) {
                int i2 = this.d0;
                if (i2 > 0) {
                    this.d0 = i2 + 1;
                    rsVar2.add(Integer.valueOf(i2));
                }
                int i3 = this.d0;
                this.d0 = i3 + 1;
                this.e = i3;
            }
            c5b c5bVar2 = q5bVar.I;
            if (c5bVar2 != null && !c5bVar2.l) {
                int i4 = this.d0;
                if (i4 > 0) {
                    this.d0 = i4 + 1;
                    rsVar2.add(Integer.valueOf(i4));
                }
                int i5 = this.d0;
                this.d0 = i5 + 1;
                this.L = i5;
            }
            c5b c5bVar3 = q5bVar.J;
            if (c5bVar3 != null && !c5bVar3.l && !c5bVar3.a) {
                int i6 = this.d0;
                if (i6 > 0) {
                    this.d0 = i6 + 1;
                    rsVar2.add(Integer.valueOf(i6));
                }
                int i7 = this.d0;
                this.d0 = i7 + 1;
                this.M = i7;
            }
            c5b c5bVar4 = q5bVar.K;
            if (c5bVar4 != null && !c5bVar4.l && !c5bVar4.a) {
                int i8 = this.d0;
                if (i8 > 0) {
                    this.d0 = i8 + 1;
                    rsVar2.add(Integer.valueOf(i8));
                }
                int i9 = this.d0;
                this.d0 = i9 + 1;
                this.N = i9;
            }
            c5b c5bVar5 = q5bVar.L;
            if (c5bVar5 != null && !c5bVar5.l && !c5bVar5.a) {
                int i10 = this.d0;
                if (i10 > 0) {
                    this.d0 = i10 + 1;
                    rsVar2.add(Integer.valueOf(i10));
                }
                int i11 = this.d0;
                this.d0 = i11 + 1;
                this.O = i11;
            }
            c5b c5bVar6 = q5bVar.M;
            if (c5bVar6 != null && !c5bVar6.l && !c5bVar6.a) {
                int i12 = this.d0;
                if (i12 > 0) {
                    this.d0 = i12 + 1;
                    rsVar2.add(Integer.valueOf(i12));
                }
                int i13 = this.d0;
                this.d0 = i13 + 1;
                this.P = i13;
            }
            c5b c5bVar7 = q5bVar.e;
            if (c5bVar7 != null && !c5bVar7.l && !c5bVar7.a) {
                int i14 = this.d0;
                if (i14 > 0) {
                    this.d0 = i14 + 1;
                    rsVar2.add(Integer.valueOf(i14));
                }
                int i15 = this.d0;
                this.d0 = i15 + 1;
                this.n = i15;
            }
            c5b c5bVar8 = q5bVar.N;
            if (c5bVar8 != null && !c5bVar8.l && !c5bVar8.a) {
                int i16 = this.d0;
                if (i16 > 0) {
                    this.d0 = i16 + 1;
                    rsVar2.add(Integer.valueOf(i16));
                }
                int i17 = this.d0;
                this.d0 = i17 + 1;
                this.Q = i17;
            }
            if (arrayList4.size() > 0) {
                int i18 = this.d0;
                if (i18 > 0) {
                    this.d0 = i18 + 1;
                    rsVar2.add(Integer.valueOf(i18));
                }
                int i19 = this.d0;
                int i20 = i19 + 1;
                this.R = i19;
                this.d0 = i19 + 2;
                this.S = i20;
                int size = arrayList4.size() + i20;
                this.T = size - 1;
                this.d0 = size;
                int size2 = arrayList4.size();
                int size3 = q5bVar.O.size();
                int i21 = this.d0;
                if (size2 != size3) {
                    this.d0 = i21 + 1;
                    this.a0 = i21;
                } else {
                    this.d0 = i21 + 1;
                    rsVar.add(Integer.valueOf(i21));
                }
            }
            if (arrayList3.size() > 0) {
                int i22 = this.d0;
                if (i22 > 0) {
                    this.d0 = i22 + 1;
                    rsVar2.add(Integer.valueOf(i22));
                }
                int i23 = this.d0;
                int i24 = i23 + 1;
                this.U = i23;
                this.d0 = i23 + 2;
                this.V = i24;
                int size4 = arrayList3.size() + i24;
                this.W = size4 - 1;
                this.d0 = size4 + 1;
                rsVar.add(Integer.valueOf(size4));
            }
            if (arrayList2.size() > 0) {
                int i25 = this.d0;
                if (i25 > 0) {
                    this.d0 = i25 + 1;
                    rsVar2.add(Integer.valueOf(i25));
                }
                int i26 = this.d0;
                int i27 = i26 + 1;
                this.X = i26;
                this.d0 = i26 + 2;
                this.Y = i27;
                int size5 = arrayList2.size() + i27;
                this.Z = size5 - 1;
                this.d0 = size5;
            }
            int i28 = this.d0;
            if (i28 > 0) {
                this.d0 = i28 + 1;
                rsVar.add(Integer.valueOf(i28));
                int i29 = this.d0;
                this.d0 = i29 + 1;
                rsVar2.add(Integer.valueOf(i29));
                return;
            }
            return;
        }
        if (q5bVar.f != null) {
            int i30 = this.d0;
            this.c = i30;
            this.d0 = i30 + 2;
            this.d = i30 + 1;
        }
        c5b c5bVar9 = q5bVar.d;
        if (c5bVar9 != null && !c5bVar9.l) {
            int i31 = this.d0;
            if (i31 > 0) {
                this.d0 = i31 + 1;
                rsVar2.add(Integer.valueOf(i31));
            }
            int i32 = this.d0;
            this.d0 = i32 + 1;
            this.e = i32;
        }
        c5b c5bVar10 = q5bVar.h;
        if (c5bVar10 != null && !c5bVar10.l) {
            int i33 = this.d0;
            if (i33 > 0) {
                this.d0 = i33 + 1;
                rsVar2.add(Integer.valueOf(i33));
            }
            int i34 = this.d0;
            this.d0 = i34 + 1;
            this.h = i34;
        }
        c5b c5bVar11 = q5bVar.y;
        if (c5bVar11 != null && !c5bVar11.l) {
            int i35 = this.d0;
            if (i35 > 0) {
                this.d0 = i35 + 1;
                rsVar2.add(Integer.valueOf(i35));
            }
            int i36 = this.d0;
            this.d0 = i36 + 1;
            this.E = i36;
        }
        c5b c5bVar12 = q5bVar.e;
        if (c5bVar12 != null && !c5bVar12.l) {
            int i37 = this.d0;
            if (i37 > 0) {
                this.d0 = i37 + 1;
                rsVar2.add(Integer.valueOf(i37));
            }
            int i38 = this.d0;
            this.d0 = i38 + 1;
            this.n = i38;
        }
        c5b c5bVar13 = q5bVar.s;
        if (c5bVar13 != null && !c5bVar13.l) {
            int i39 = this.d0;
            if (i39 > 0) {
                this.d0 = i39 + 1;
                rsVar2.add(Integer.valueOf(i39));
            }
            int i40 = this.d0;
            this.d0 = i40 + 1;
            this.w = i40;
        }
        c5b c5bVar14 = q5bVar.w;
        if (c5bVar14 != null && !c5bVar14.l) {
            int i41 = this.d0;
            if (i41 > 0) {
                this.d0 = i41 + 1;
                rsVar2.add(Integer.valueOf(i41));
            }
            int i42 = this.d0;
            this.d0 = i42 + 1;
            this.x = i42;
        }
        c5b c5bVar15 = q5bVar.x;
        if (c5bVar15 != null && !c5bVar15.l) {
            int i43 = this.d0;
            if (i43 > 0) {
                this.d0 = i43 + 1;
                rsVar2.add(Integer.valueOf(i43));
            }
            int i44 = this.d0;
            this.d0 = i44 + 1;
            this.y = i44;
        }
        c5b c5bVar16 = q5bVar.n;
        if (c5bVar16 != null && !c5bVar16.l) {
            int i45 = this.d0;
            if (i45 > 0) {
                this.d0 = i45 + 1;
                rsVar2.add(Integer.valueOf(i45));
            }
            int i46 = this.d0;
            this.d0 = i46 + 1;
            this.r = i46;
        }
        c5b c5bVar17 = q5bVar.r;
        if (c5bVar17 != null && !c5bVar17.k && !c5bVar17.a) {
            int i47 = this.d0;
            if (i47 > 0) {
                this.d0 = i47 + 1;
                rsVar2.add(Integer.valueOf(i47));
            }
            int i48 = this.d0;
            this.d0 = i48 + 1;
            this.s = i48;
        }
        c5b c5bVar18 = q5bVar.E;
        if (c5bVar18 != null && !c5bVar18.l && !c5bVar18.a) {
            int i49 = this.d0;
            if (i49 > 0) {
                this.d0 = i49 + 1;
                rsVar2.add(Integer.valueOf(i49));
            }
            int i50 = this.d0;
            this.d0 = i50 + 1;
            this.F = i50;
        }
        c5b c5bVar19 = q5bVar.F;
        if (c5bVar19 != null && !c5bVar19.l && !c5bVar19.a) {
            int i51 = this.d0;
            if (i51 > 0) {
                this.d0 = i51 + 1;
                rsVar2.add(Integer.valueOf(i51));
            }
            int i52 = this.d0;
            this.d0 = i52 + 1;
            this.G = i52;
        }
        c5b c5bVar20 = q5bVar.G;
        if (c5bVar20 != null && !c5bVar20.l && !c5bVar20.a) {
            int i53 = this.d0;
            if (i53 > 0) {
                this.d0 = i53 + 1;
                rsVar2.add(Integer.valueOf(i53));
            }
            int i54 = this.d0;
            this.d0 = i54 + 1;
            this.H = i54;
        }
        int i55 = this.d0;
        this.d0 = i55 + 1;
        rsVar2.add(Integer.valueOf(i55));
        if (arrayList.size() > 0) {
            int i56 = this.d0;
            int i57 = i56 + 1;
            this.I = i56;
            this.d0 = i56 + 2;
            this.J = i57;
            int size6 = arrayList.size() + i57;
            this.K = size6 - 1;
            this.d0 = size6;
            int size7 = q5bVar.w0.size();
            int size8 = q5bVar.v0.size();
            int i58 = this.d0;
            if (size7 != size8) {
                this.d0 = i58 + 1;
                this.f = i58;
            } else {
                this.d0 = i58 + 1;
                rsVar.add(Integer.valueOf(i58));
            }
            int i59 = this.d0;
            this.d0 = i59 + 1;
            rsVar2.add(Integer.valueOf(i59));
        }
    }

    @Override // xa9
    public final int b() {
        return this.d0;
    }

    @Override // xa9
    public final long c(int i) {
        if (i >= this.J && i < this.K) {
            return ((n5b) this.e0.z0.get(i - r0)).b();
        }
        if (i == this.e) {
            return 1L;
        }
        if (i == this.h) {
            return 2L;
        }
        if (i == this.n) {
            return 3L;
        }
        if (i == this.r) {
            return 4L;
        }
        if (i == this.E) {
            return 5L;
        }
        if (i == this.s) {
            return 6L;
        }
        if (i == this.w) {
            return 7L;
        }
        if (i == this.x) {
            return 8L;
        }
        if (i == this.y) {
            return 9L;
        }
        if (i == this.L) {
            return 10L;
        }
        if (i == this.M) {
            return 11L;
        }
        if (i == this.N) {
            return 12L;
        }
        if (i == this.O) {
            return 13L;
        }
        if (i == this.P) {
            return 14L;
        }
        if (i == this.Q) {
            return 15L;
        }
        if (i == this.F) {
            return 16L;
        }
        if (i == this.G) {
            return 17L;
        }
        return i == this.H ? 18L : -1L;
    }

    @Override // xa9
    public final int d(int i) {
        if (i == this.e || i == this.h || i == this.n || i == this.E || i == this.P || i == this.L) {
            return 0;
        }
        if (i == this.r || i == this.s || i == this.G) {
            return 1;
        }
        if (i == this.w || i == this.x || i == this.M || i == this.O || i == this.F || i == this.H) {
            return 2;
        }
        if (i == this.y || i == this.N || i == this.Q) {
            return 4;
        }
        if (i >= this.J && i <= this.K) {
            return 9;
        }
        if (i == this.f) {
            return 11;
        }
        if (this.c0.contains(Integer.valueOf(i))) {
            return 12;
        }
        if (i == this.I || i == this.c || i == this.U || i == this.R || i == this.X) {
            return 13;
        }
        if (i == this.d) {
            return 14;
        }
        if (i >= this.V && i <= this.W) {
            return 9;
        }
        if (i >= this.S && i <= this.T) {
            return 9;
        }
        if (i < this.Y || i > this.Z) {
            return i == this.a0 ? 15 : 10;
        }
        return 9;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x021b A[LOOP:0: B:100:0x0219->B:101:0x021b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0207  */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        a77 a77Var;
        float f;
        a77 a77Var2;
        n5b n5bVar;
        CharSequence charSequence;
        n5b n5bVar2;
        View view = ub9Var.a;
        q5b q5bVar = this.e0;
        ArrayList arrayList = q5bVar.z0;
        ArrayList arrayList2 = q5bVar.P;
        boolean z = q5bVar.c0;
        int d = d(i);
        if (d >= 0 && d <= 4) {
            ((b5b) view).e(this.e == i ? q5bVar.d : this.h == i ? q5bVar.h : this.r == i ? q5bVar.n : this.w == i ? q5bVar.s : this.x == i ? q5bVar.w : this.s == i ? q5bVar.r : this.n == i ? q5bVar.e : this.E == i ? q5bVar.y : this.F == i ? q5bVar.E : this.G == i ? q5bVar.F : this.H == i ? q5bVar.G : this.L == i ? q5bVar.I : this.M == i ? q5bVar.J : this.N == i ? q5bVar.K : this.O == i ? q5bVar.L : this.P == i ? q5bVar.M : this.Q == i ? q5bVar.N : q5bVar.x, false);
            return;
        }
        if (d != 9) {
            if (d == 13) {
                sk1 sk1Var = (sk1) view;
                sk1Var.c(true);
                sk1Var.b(q5bVar.g0, q5bVar.f0);
                sk1Var.setPadding(0, hl.M(16.0f), 0, hl.M(16.0f));
                if (i == this.c) {
                    sk1Var.setTitle(xd6.M0(2131744544, "StatisticOverview"));
                    return;
                }
                if (i == this.U) {
                    sk1Var.setTitle(xd6.M0(2131743681, "TopAdmins"));
                    return;
                }
                if (i == this.X) {
                    sk1Var.setTitle(xd6.M0(2131743678, "TopInviters"));
                    return;
                } else {
                    if (i == this.R) {
                        sk1Var.setTitle(xd6.M0(2131743677, "TopMembers"));
                        return;
                    }
                    sk1Var.c(false);
                    sk1Var.setPadding(hl.M(2.0f), hl.M(15.0f), hl.M(2.0f), hl.M(6.0f));
                    sk1Var.setTitle(xd6.M0(2131746084, "RecentPostsCapitalize"));
                    return;
                }
            }
            if (d != 14) {
                if (d == 15) {
                    ((rl6) view).b(R.drawable.arrow_more, 5, xd6.G(q5bVar.O.size() - arrayList2.size(), "ShowVotes", new Object[0]), false);
                    return;
                }
                return;
            }
            k5b k5bVar = (k5b) view;
            if (z) {
                k5bVar.setData(q5bVar.H);
                return;
            }
            l5b l5bVar = q5bVar.f;
            TextView[] textViewArr = k5bVar.a;
            TextView[] textViewArr2 = k5bVar.c;
            TextView[] textViewArr3 = k5bVar.b;
            int i2 = 0;
            for (int i3 = 0; i3 < textViewArr.length; i3++) {
                switch (i3) {
                    case 0:
                        textViewArr[i2].setText(l5bVar.b);
                        textViewArr3[i2].setText(l5bVar.c);
                        textViewArr3[i2].setTag(Integer.valueOf(l5bVar.d ? xrb.x6 : xrb.p7));
                        textViewArr2[i2].setText(l5bVar.a);
                        i2++;
                        break;
                    case 1:
                        textViewArr[i2].setText(l5bVar.n);
                        textViewArr3[i2].setText("");
                        textViewArr2[i2].setText(l5bVar.m);
                        i2++;
                        break;
                    case 2:
                        textViewArr[i2].setText(l5bVar.f);
                        textViewArr3[i2].setText(l5bVar.g);
                        textViewArr3[i2].setTag(Integer.valueOf(l5bVar.h ? xrb.x6 : xrb.p7));
                        textViewArr2[i2].setText(l5bVar.e);
                        i2++;
                        break;
                    case 3:
                        textViewArr[i2].setText(l5bVar.z);
                        textViewArr3[i2].setText(l5bVar.A);
                        textViewArr3[i2].setTag(Integer.valueOf(l5bVar.B ? xrb.x6 : xrb.p7));
                        textViewArr2[i2].setText(l5bVar.y);
                        if (!l5bVar.C) {
                            break;
                        }
                        i2++;
                        break;
                    case 4:
                        textViewArr[i2].setText(l5bVar.j);
                        textViewArr3[i2].setText(l5bVar.k);
                        textViewArr3[i2].setTag(Integer.valueOf(l5bVar.l ? xrb.x6 : xrb.p7));
                        textViewArr2[i2].setText(l5bVar.i);
                        i2++;
                        break;
                    case 5:
                        textViewArr[i2].setText(l5bVar.E);
                        textViewArr3[i2].setText(l5bVar.F);
                        textViewArr3[i2].setTag(Integer.valueOf(l5bVar.G ? xrb.x6 : xrb.p7));
                        textViewArr2[i2].setText(l5bVar.D);
                        if (!l5bVar.H) {
                            break;
                        }
                        i2++;
                        break;
                    case 6:
                        textViewArr[i2].setText(l5bVar.p);
                        textViewArr3[i2].setText(l5bVar.q);
                        textViewArr3[i2].setTag(Integer.valueOf(l5bVar.r ? xrb.x6 : xrb.p7));
                        textViewArr2[i2].setText(l5bVar.o);
                        if (!l5bVar.s) {
                            break;
                        }
                        i2++;
                        break;
                    case 7:
                        textViewArr[i2].setText(l5bVar.u);
                        textViewArr3[i2].setText(l5bVar.v);
                        textViewArr3[i2].setTag(Integer.valueOf(l5bVar.w ? xrb.x6 : xrb.p7));
                        textViewArr2[i2].setText(l5bVar.t);
                        if (!l5bVar.x) {
                            break;
                        }
                        i2++;
                        break;
                }
            }
            while (i2 < textViewArr.length) {
                ((ViewGroup) textViewArr2[i2].getParent()).setVisibility(8);
                i2++;
            }
            for (int i4 = 0; i4 < k5bVar.getChildCount(); i4++) {
                ViewGroup viewGroup = (ViewGroup) k5bVar.getChildAt(i4);
                if (viewGroup.getChildAt(0).getVisibility() == 8 && viewGroup.getChildAt(1).getVisibility() == 8) {
                    viewGroup.setVisibility(8);
                }
            }
            k5bVar.updateColors();
            return;
        }
        if (z) {
            int i5 = this.V;
            if (i >= i5 && i <= this.W) {
                ((t5b) view).setData((j5b) q5bVar.R.get(i - i5));
                return;
            }
            int i6 = this.S;
            if (i >= i6 && i <= this.T) {
                ((t5b) view).setData((j5b) arrayList2.get(i - i6));
                return;
            }
            int i7 = this.Y;
            if (i < i7 || i > this.Z) {
                return;
            }
            ((t5b) view).setData((j5b) q5bVar.Q.get(i - i7));
            return;
        }
        int i8 = i - this.J;
        n5b n5bVar3 = (n5b) arrayList.get(i8);
        t5b t5bVar = (t5b) view;
        boolean z2 = i8 == arrayList.size() - 1;
        TextView textView = t5bVar.f;
        TextView textView2 = t5bVar.d;
        rb0 rb0Var = t5bVar.n;
        TLRPC.ChatFull chatFull = t5bVar.x;
        r5b r5bVar = t5bVar.a;
        t5bVar.w = n5bVar3;
        t5bVar.y = !z2;
        a77 a77Var3 = n5bVar3.b;
        ArrayList arrayList3 = a77Var3.p0;
        if (arrayList3 != null) {
            a77Var = a77Var3;
            f = 1.0f;
            r5bVar.j(mp5.f(zc4.x(arrayList3, hl.Z0(false), false, null, false), a77Var3.n0), "50_50", mp5.f(zc4.x(a77Var3.p0, 50, false, null, false), a77Var3.n0), "b1", 0, a77Var);
            r5bVar.setRoundRadius(hl.M(9.0f));
            r5bVar.setScaleX(0.96f);
            r5bVar.setScaleY(0.96f);
        } else {
            a77Var = a77Var3;
            f = 1.0f;
            if (chatFull.chat_photo.sizes.size() <= 0) {
                a77Var2 = a77Var;
                n5bVar = n5bVar3;
                TLRPC.Chat M0 = ef7.s1(wec.t0).M0(Long.valueOf(chatFull.id));
                rb0Var.p(M0);
                r5bVar.g(M0, rb0Var);
                r5bVar.setRoundRadius(hl.M(46.0f) >> 1);
                r5bVar.setScaleX(1.0f);
                r5bVar.setScaleY(1.0f);
                if (a77Var2.w4()) {
                    r5bVar.setScaleX(f);
                    r5bVar.setScaleY(f);
                    r5bVar.setRoundRadius(hl.M(46.0f) >> 1);
                }
                if (!a77Var2.I3()) {
                    charSequence = se4.q(a77Var2.y1(true).trim(), ", ", a77Var2.w1(true).trim());
                } else if (a77Var2.w4()) {
                    charSequence = xd6.M0(2131744384, null);
                } else {
                    charSequence = a77Var2.z;
                    if (charSequence == null) {
                        charSequence = a77Var2.v;
                    }
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence != null ? charSequence : "");
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                }
                t5bVar.b.k(hl.K3(hl.K2(spannableStringBuilder), null));
                t5bVar.c.setText(String.format(xd6.J0(n5bVar.d(), "Views"), hl.p0(n5bVar.d(), 0)));
                n5bVar2 = n5bVar;
                Date date = new Date((n5bVar2.b != null ? 0L : r6.k.date) * 1000);
                t5bVar.e.setText(xd6.a0(null, null, 2131742333, xd6.D0().B0().format(date), xd6.D0().o0().format(date)));
                textView2.setText(hl.p0(n5bVar2.a(), 0));
                textView.setText(hl.p0(n5bVar2.c(), 0));
                textView2.setVisibility(n5bVar2.a() == 0 ? 0 : 8);
                textView.setVisibility(n5bVar2.c() == 0 ? 8 : 0);
                t5bVar.invalidate();
                if (n5bVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
                    t5bVar.setImageViewAction(null);
                    return;
                } else {
                    t5bVar.setImageViewAction(new b19(this, n5bVar2, (byte) 22));
                    return;
                }
            }
            r5bVar.o(mp5.i(chatFull.chat_photo.sizes.get(0), chatFull.chat_photo), "50_50", null, null, t5bVar.x);
            r5bVar.setRoundRadius(hl.M(46.0f) >> 1);
            r5bVar.setScaleX(0.96f);
            r5bVar.setScaleY(0.96f);
        }
        n5bVar = n5bVar3;
        a77Var2 = a77Var;
        if (a77Var2.w4()) {
        }
        if (!a77Var2.I3()) {
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence != null ? charSequence : "");
        while (r7 < r6) {
        }
        t5bVar.b.k(hl.K3(hl.K2(spannableStringBuilder2), null));
        t5bVar.c.setText(String.format(xd6.J0(n5bVar.d(), "Views"), hl.p0(n5bVar.d(), 0)));
        n5bVar2 = n5bVar;
        Date date2 = new Date((n5bVar2.b != null ? 0L : r6.k.date) * 1000);
        t5bVar.e.setText(xd6.a0(null, null, 2131742333, xd6.D0().B0().format(date2), xd6.D0().o0().format(date2)));
        textView2.setText(hl.p0(n5bVar2.a(), 0));
        textView.setText(hl.p0(n5bVar2.c(), 0));
        textView2.setVisibility(n5bVar2.a() == 0 ? 0 : 8);
        textView.setVisibility(n5bVar2.c() == 0 ? 8 : 0);
        t5bVar.invalidate();
        if (n5bVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        q5b q5bVar = this.e0;
        if (i >= 0 && i <= 4) {
            Context context = viewGroup.getContext();
            i2 = ((e) q5bVar).currentAccount;
            View s4bVar = new s4b(q5bVar, context, i2, i, q5bVar.a0);
            s4bVar.setWillNotDraw(false);
            view = s4bVar;
        } else if (i == 9) {
            View t4bVar = new t4b(viewGroup.getContext(), q5bVar.a, q5bVar.getResourceProvider());
            t4bVar.setWillNotDraw(false);
            view = t4bVar;
        } else if (i == 11) {
            view = new cd6(viewGroup.getContext());
        } else if (i == 12) {
            view = new f34(viewGroup.getContext(), hl.M(15.0f));
        } else if (i == 13) {
            View u4bVar = new u4b(viewGroup.getContext(), null);
            u4bVar.setWillNotDraw(false);
            u4bVar.setPadding(u4bVar.getPaddingLeft(), hl.M(16.0f), u4bVar.getRight(), hl.M(16.0f));
            view = u4bVar;
        } else if (i == 14) {
            view = new k5b(viewGroup.getContext(), q5bVar.c0 ? 2 : 4);
        } else if (i == 15) {
            rl6 rl6Var = new rl6(viewGroup.getContext());
            rl6Var.a(xrb.v6, xrb.u6);
            view = rl6Var;
        } else {
            view = new kga(viewGroup.getContext(), 0, 0);
        }
        return uv6.h(view, view, -1, -2);
    }
}
