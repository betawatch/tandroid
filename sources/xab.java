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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xab extends cg9 {
    public int d;
    public int d0;
    public final /* synthetic */ sbb e0;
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
    public final rt b0 = new rt(0);
    public final rt c0 = new rt(0);

    public xab(sbb sbbVar) {
        this.e0 = sbbVar;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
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
        rt rtVar = this.c0;
        rtVar.clear();
        rt rtVar2 = this.b0;
        rtVar2.clear();
        sbb sbbVar = this.e0;
        ArrayList arrayList = sbbVar.z0;
        ArrayList arrayList2 = sbbVar.Q;
        ArrayList arrayList3 = sbbVar.R;
        ArrayList arrayList4 = sbbVar.P;
        if (sbbVar.c0) {
            if (sbbVar.H != null) {
                int i = this.d0;
                this.c = i;
                this.d0 = i + 2;
                this.d = i + 1;
            }
            ebb ebbVar = sbbVar.d;
            if (ebbVar != null && !ebbVar.l) {
                int i2 = this.d0;
                if (i2 > 0) {
                    this.d0 = i2 + 1;
                    rtVar2.add(Integer.valueOf(i2));
                }
                int i3 = this.d0;
                this.d0 = i3 + 1;
                this.e = i3;
            }
            ebb ebbVar2 = sbbVar.I;
            if (ebbVar2 != null && !ebbVar2.l) {
                int i4 = this.d0;
                if (i4 > 0) {
                    this.d0 = i4 + 1;
                    rtVar2.add(Integer.valueOf(i4));
                }
                int i5 = this.d0;
                this.d0 = i5 + 1;
                this.L = i5;
            }
            ebb ebbVar3 = sbbVar.J;
            if (ebbVar3 != null && !ebbVar3.l && !ebbVar3.a) {
                int i6 = this.d0;
                if (i6 > 0) {
                    this.d0 = i6 + 1;
                    rtVar2.add(Integer.valueOf(i6));
                }
                int i7 = this.d0;
                this.d0 = i7 + 1;
                this.M = i7;
            }
            ebb ebbVar4 = sbbVar.K;
            if (ebbVar4 != null && !ebbVar4.l && !ebbVar4.a) {
                int i8 = this.d0;
                if (i8 > 0) {
                    this.d0 = i8 + 1;
                    rtVar2.add(Integer.valueOf(i8));
                }
                int i9 = this.d0;
                this.d0 = i9 + 1;
                this.N = i9;
            }
            ebb ebbVar5 = sbbVar.L;
            if (ebbVar5 != null && !ebbVar5.l && !ebbVar5.a) {
                int i10 = this.d0;
                if (i10 > 0) {
                    this.d0 = i10 + 1;
                    rtVar2.add(Integer.valueOf(i10));
                }
                int i11 = this.d0;
                this.d0 = i11 + 1;
                this.O = i11;
            }
            ebb ebbVar6 = sbbVar.M;
            if (ebbVar6 != null && !ebbVar6.l && !ebbVar6.a) {
                int i12 = this.d0;
                if (i12 > 0) {
                    this.d0 = i12 + 1;
                    rtVar2.add(Integer.valueOf(i12));
                }
                int i13 = this.d0;
                this.d0 = i13 + 1;
                this.P = i13;
            }
            ebb ebbVar7 = sbbVar.e;
            if (ebbVar7 != null && !ebbVar7.l && !ebbVar7.a) {
                int i14 = this.d0;
                if (i14 > 0) {
                    this.d0 = i14 + 1;
                    rtVar2.add(Integer.valueOf(i14));
                }
                int i15 = this.d0;
                this.d0 = i15 + 1;
                this.n = i15;
            }
            ebb ebbVar8 = sbbVar.N;
            if (ebbVar8 != null && !ebbVar8.l && !ebbVar8.a) {
                int i16 = this.d0;
                if (i16 > 0) {
                    this.d0 = i16 + 1;
                    rtVar2.add(Integer.valueOf(i16));
                }
                int i17 = this.d0;
                this.d0 = i17 + 1;
                this.Q = i17;
            }
            if (arrayList4.size() > 0) {
                int i18 = this.d0;
                if (i18 > 0) {
                    this.d0 = i18 + 1;
                    rtVar2.add(Integer.valueOf(i18));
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
                int size3 = sbbVar.O.size();
                int i21 = this.d0;
                if (size2 != size3) {
                    this.d0 = i21 + 1;
                    this.a0 = i21;
                } else {
                    this.d0 = i21 + 1;
                    rtVar.add(Integer.valueOf(i21));
                }
            }
            if (arrayList3.size() > 0) {
                int i22 = this.d0;
                if (i22 > 0) {
                    this.d0 = i22 + 1;
                    rtVar2.add(Integer.valueOf(i22));
                }
                int i23 = this.d0;
                int i24 = i23 + 1;
                this.U = i23;
                this.d0 = i23 + 2;
                this.V = i24;
                int size4 = arrayList3.size() + i24;
                this.W = size4 - 1;
                this.d0 = size4 + 1;
                rtVar.add(Integer.valueOf(size4));
            }
            if (arrayList2.size() > 0) {
                int i25 = this.d0;
                if (i25 > 0) {
                    this.d0 = i25 + 1;
                    rtVar2.add(Integer.valueOf(i25));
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
                rtVar.add(Integer.valueOf(i28));
                int i29 = this.d0;
                this.d0 = i29 + 1;
                rtVar2.add(Integer.valueOf(i29));
                return;
            }
            return;
        }
        if (sbbVar.f != null) {
            int i30 = this.d0;
            this.c = i30;
            this.d0 = i30 + 2;
            this.d = i30 + 1;
        }
        ebb ebbVar9 = sbbVar.d;
        if (ebbVar9 != null && !ebbVar9.l) {
            int i31 = this.d0;
            if (i31 > 0) {
                this.d0 = i31 + 1;
                rtVar2.add(Integer.valueOf(i31));
            }
            int i32 = this.d0;
            this.d0 = i32 + 1;
            this.e = i32;
        }
        ebb ebbVar10 = sbbVar.h;
        if (ebbVar10 != null && !ebbVar10.l) {
            int i33 = this.d0;
            if (i33 > 0) {
                this.d0 = i33 + 1;
                rtVar2.add(Integer.valueOf(i33));
            }
            int i34 = this.d0;
            this.d0 = i34 + 1;
            this.h = i34;
        }
        ebb ebbVar11 = sbbVar.y;
        if (ebbVar11 != null && !ebbVar11.l) {
            int i35 = this.d0;
            if (i35 > 0) {
                this.d0 = i35 + 1;
                rtVar2.add(Integer.valueOf(i35));
            }
            int i36 = this.d0;
            this.d0 = i36 + 1;
            this.E = i36;
        }
        ebb ebbVar12 = sbbVar.e;
        if (ebbVar12 != null && !ebbVar12.l) {
            int i37 = this.d0;
            if (i37 > 0) {
                this.d0 = i37 + 1;
                rtVar2.add(Integer.valueOf(i37));
            }
            int i38 = this.d0;
            this.d0 = i38 + 1;
            this.n = i38;
        }
        ebb ebbVar13 = sbbVar.s;
        if (ebbVar13 != null && !ebbVar13.l) {
            int i39 = this.d0;
            if (i39 > 0) {
                this.d0 = i39 + 1;
                rtVar2.add(Integer.valueOf(i39));
            }
            int i40 = this.d0;
            this.d0 = i40 + 1;
            this.w = i40;
        }
        ebb ebbVar14 = sbbVar.w;
        if (ebbVar14 != null && !ebbVar14.l) {
            int i41 = this.d0;
            if (i41 > 0) {
                this.d0 = i41 + 1;
                rtVar2.add(Integer.valueOf(i41));
            }
            int i42 = this.d0;
            this.d0 = i42 + 1;
            this.x = i42;
        }
        ebb ebbVar15 = sbbVar.x;
        if (ebbVar15 != null && !ebbVar15.l) {
            int i43 = this.d0;
            if (i43 > 0) {
                this.d0 = i43 + 1;
                rtVar2.add(Integer.valueOf(i43));
            }
            int i44 = this.d0;
            this.d0 = i44 + 1;
            this.y = i44;
        }
        ebb ebbVar16 = sbbVar.n;
        if (ebbVar16 != null && !ebbVar16.l) {
            int i45 = this.d0;
            if (i45 > 0) {
                this.d0 = i45 + 1;
                rtVar2.add(Integer.valueOf(i45));
            }
            int i46 = this.d0;
            this.d0 = i46 + 1;
            this.r = i46;
        }
        ebb ebbVar17 = sbbVar.r;
        if (ebbVar17 != null && !ebbVar17.k && !ebbVar17.a) {
            int i47 = this.d0;
            if (i47 > 0) {
                this.d0 = i47 + 1;
                rtVar2.add(Integer.valueOf(i47));
            }
            int i48 = this.d0;
            this.d0 = i48 + 1;
            this.s = i48;
        }
        ebb ebbVar18 = sbbVar.E;
        if (ebbVar18 != null && !ebbVar18.l && !ebbVar18.a) {
            int i49 = this.d0;
            if (i49 > 0) {
                this.d0 = i49 + 1;
                rtVar2.add(Integer.valueOf(i49));
            }
            int i50 = this.d0;
            this.d0 = i50 + 1;
            this.F = i50;
        }
        ebb ebbVar19 = sbbVar.F;
        if (ebbVar19 != null && !ebbVar19.l && !ebbVar19.a) {
            int i51 = this.d0;
            if (i51 > 0) {
                this.d0 = i51 + 1;
                rtVar2.add(Integer.valueOf(i51));
            }
            int i52 = this.d0;
            this.d0 = i52 + 1;
            this.G = i52;
        }
        ebb ebbVar20 = sbbVar.G;
        if (ebbVar20 != null && !ebbVar20.l && !ebbVar20.a) {
            int i53 = this.d0;
            if (i53 > 0) {
                this.d0 = i53 + 1;
                rtVar2.add(Integer.valueOf(i53));
            }
            int i54 = this.d0;
            this.d0 = i54 + 1;
            this.H = i54;
        }
        int i55 = this.d0;
        this.d0 = i55 + 1;
        rtVar2.add(Integer.valueOf(i55));
        if (arrayList.size() > 0) {
            int i56 = this.d0;
            int i57 = i56 + 1;
            this.I = i56;
            this.d0 = i56 + 2;
            this.J = i57;
            int size6 = arrayList.size() + i57;
            this.K = size6 - 1;
            this.d0 = size6;
            int size7 = sbbVar.w0.size();
            int size8 = sbbVar.v0.size();
            int i58 = this.d0;
            if (size7 != size8) {
                this.d0 = i58 + 1;
                this.f = i58;
            } else {
                this.d0 = i58 + 1;
                rtVar.add(Integer.valueOf(i58));
            }
            int i59 = this.d0;
            this.d0 = i59 + 1;
            rtVar2.add(Integer.valueOf(i59));
        }
    }

    @Override // ig9
    public final int b() {
        return this.d0;
    }

    @Override // ig9
    public final long c(int i) {
        if (i >= this.J && i < this.K) {
            return ((pbb) this.e0.z0.get(i - r0)).b();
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

    @Override // ig9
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
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(eh9 eh9Var, int i) {
        ab7 ab7Var;
        float f;
        ab7 ab7Var2;
        pbb pbbVar;
        CharSequence charSequence;
        pbb pbbVar2;
        View view = eh9Var.a;
        sbb sbbVar = this.e0;
        ArrayList arrayList = sbbVar.z0;
        ArrayList arrayList2 = sbbVar.P;
        boolean z = sbbVar.c0;
        int d = d(i);
        if (d >= 0 && d <= 4) {
            ((dbb) view).e(this.e == i ? sbbVar.d : this.h == i ? sbbVar.h : this.r == i ? sbbVar.n : this.w == i ? sbbVar.s : this.x == i ? sbbVar.w : this.s == i ? sbbVar.r : this.n == i ? sbbVar.e : this.E == i ? sbbVar.y : this.F == i ? sbbVar.E : this.G == i ? sbbVar.F : this.H == i ? sbbVar.G : this.L == i ? sbbVar.I : this.M == i ? sbbVar.J : this.N == i ? sbbVar.K : this.O == i ? sbbVar.L : this.P == i ? sbbVar.M : this.Q == i ? sbbVar.N : sbbVar.x, false);
            return;
        }
        if (d != 9) {
            if (d == 13) {
                cm1 cm1Var = (cm1) view;
                cm1Var.c(true);
                cm1Var.b(sbbVar.g0, sbbVar.f0);
                cm1Var.setPadding(0, bm.M(16.0f), 0, bm.M(16.0f));
                if (i == this.c) {
                    cm1Var.setTitle(hi6.M0(2131744455, "StatisticOverview"));
                    return;
                }
                if (i == this.U) {
                    cm1Var.setTitle(hi6.M0(2131743592, "TopAdmins"));
                    return;
                }
                if (i == this.X) {
                    cm1Var.setTitle(hi6.M0(2131743589, "TopInviters"));
                    return;
                } else {
                    if (i == this.R) {
                        cm1Var.setTitle(hi6.M0(2131743588, "TopMembers"));
                        return;
                    }
                    cm1Var.c(false);
                    cm1Var.setPadding(bm.M(2.0f), bm.M(15.0f), bm.M(2.0f), bm.M(6.0f));
                    cm1Var.setTitle(hi6.M0(2131746007, "RecentPostsCapitalize"));
                    return;
                }
            }
            if (d != 14) {
                if (d == 15) {
                    ((bq6) view).b(R.drawable.arrow_more, 5, hi6.G(sbbVar.O.size() - arrayList2.size(), "ShowVotes", new Object[0]), false);
                    return;
                }
                return;
            }
            mbb mbbVar = (mbb) view;
            if (z) {
                mbbVar.setData(sbbVar.H);
                return;
            }
            nbb nbbVar = sbbVar.f;
            TextView[] textViewArr = mbbVar.a;
            TextView[] textViewArr2 = mbbVar.c;
            TextView[] textViewArr3 = mbbVar.b;
            int i2 = 0;
            for (int i3 = 0; i3 < textViewArr.length; i3++) {
                switch (i3) {
                    case 0:
                        textViewArr[i2].setText(nbbVar.b);
                        textViewArr3[i2].setText(nbbVar.c);
                        textViewArr3[i2].setTag(Integer.valueOf(nbbVar.d ? cyb.r6 : cyb.j7));
                        textViewArr2[i2].setText(nbbVar.a);
                        i2++;
                        break;
                    case 1:
                        textViewArr[i2].setText(nbbVar.n);
                        textViewArr3[i2].setText("");
                        textViewArr2[i2].setText(nbbVar.m);
                        i2++;
                        break;
                    case 2:
                        textViewArr[i2].setText(nbbVar.f);
                        textViewArr3[i2].setText(nbbVar.g);
                        textViewArr3[i2].setTag(Integer.valueOf(nbbVar.h ? cyb.r6 : cyb.j7));
                        textViewArr2[i2].setText(nbbVar.e);
                        i2++;
                        break;
                    case 3:
                        textViewArr[i2].setText(nbbVar.z);
                        textViewArr3[i2].setText(nbbVar.A);
                        textViewArr3[i2].setTag(Integer.valueOf(nbbVar.B ? cyb.r6 : cyb.j7));
                        textViewArr2[i2].setText(nbbVar.y);
                        if (!nbbVar.C) {
                            break;
                        }
                        i2++;
                        break;
                    case 4:
                        textViewArr[i2].setText(nbbVar.j);
                        textViewArr3[i2].setText(nbbVar.k);
                        textViewArr3[i2].setTag(Integer.valueOf(nbbVar.l ? cyb.r6 : cyb.j7));
                        textViewArr2[i2].setText(nbbVar.i);
                        i2++;
                        break;
                    case 5:
                        textViewArr[i2].setText(nbbVar.E);
                        textViewArr3[i2].setText(nbbVar.F);
                        textViewArr3[i2].setTag(Integer.valueOf(nbbVar.G ? cyb.r6 : cyb.j7));
                        textViewArr2[i2].setText(nbbVar.D);
                        if (!nbbVar.H) {
                            break;
                        }
                        i2++;
                        break;
                    case 6:
                        textViewArr[i2].setText(nbbVar.p);
                        textViewArr3[i2].setText(nbbVar.q);
                        textViewArr3[i2].setTag(Integer.valueOf(nbbVar.r ? cyb.r6 : cyb.j7));
                        textViewArr2[i2].setText(nbbVar.o);
                        if (!nbbVar.s) {
                            break;
                        }
                        i2++;
                        break;
                    case 7:
                        textViewArr[i2].setText(nbbVar.u);
                        textViewArr3[i2].setText(nbbVar.v);
                        textViewArr3[i2].setTag(Integer.valueOf(nbbVar.w ? cyb.r6 : cyb.j7));
                        textViewArr2[i2].setText(nbbVar.t);
                        if (!nbbVar.x) {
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
            for (int i4 = 0; i4 < mbbVar.getChildCount(); i4++) {
                ViewGroup viewGroup = (ViewGroup) mbbVar.getChildAt(i4);
                if (viewGroup.getChildAt(0).getVisibility() == 8 && viewGroup.getChildAt(1).getVisibility() == 8) {
                    viewGroup.setVisibility(8);
                }
            }
            mbbVar.updateColors();
            return;
        }
        if (z) {
            int i5 = this.V;
            if (i >= i5 && i <= this.W) {
                ((vbb) view).setData((lbb) sbbVar.R.get(i - i5));
                return;
            }
            int i6 = this.S;
            if (i >= i6 && i <= this.T) {
                ((vbb) view).setData((lbb) arrayList2.get(i - i6));
                return;
            }
            int i7 = this.Y;
            if (i < i7 || i > this.Z) {
                return;
            }
            ((vbb) view).setData((lbb) sbbVar.Q.get(i - i7));
            return;
        }
        int i8 = i - this.J;
        pbb pbbVar3 = (pbb) arrayList.get(i8);
        vbb vbbVar = (vbb) view;
        boolean z2 = i8 == arrayList.size() - 1;
        TextView textView = vbbVar.f;
        TextView textView2 = vbbVar.d;
        ad0 ad0Var = vbbVar.n;
        TLRPC.ChatFull chatFull = vbbVar.x;
        tbb tbbVar = vbbVar.a;
        vbbVar.w = pbbVar3;
        vbbVar.y = !z2;
        ab7 ab7Var3 = pbbVar3.b;
        ArrayList arrayList3 = ab7Var3.p0;
        if (arrayList3 != null) {
            ab7Var = ab7Var3;
            f = 1.0f;
            tbbVar.j(st5.f(wf4.x(arrayList3, bm.a1(false), false, null, false), ab7Var3.n0), "50_50", st5.f(wf4.x(ab7Var3.p0, 50, false, null, false), ab7Var3.n0), "b1", 0, ab7Var);
            tbbVar.setRoundRadius(bm.M(9.0f));
            tbbVar.setScaleX(0.96f);
            tbbVar.setScaleY(0.96f);
        } else {
            ab7Var = ab7Var3;
            f = 1.0f;
            if (chatFull.chat_photo.sizes.size() <= 0) {
                ab7Var2 = ab7Var;
                pbbVar = pbbVar3;
                TLRPC.Chat M0 = lj7.s1(dlc.t0).M0(Long.valueOf(chatFull.id));
                ad0Var.p(M0);
                tbbVar.g(M0, ad0Var);
                tbbVar.setRoundRadius(bm.M(46.0f) >> 1);
                tbbVar.setScaleX(1.0f);
                tbbVar.setScaleY(1.0f);
                if (ab7Var2.y4()) {
                    tbbVar.setScaleX(f);
                    tbbVar.setScaleY(f);
                    tbbVar.setRoundRadius(bm.M(46.0f) >> 1);
                }
                if (!ab7Var2.K3()) {
                    charSequence = io4.p(ab7Var2.z1(true).trim(), ", ", ab7Var2.x1(true).trim());
                } else if (ab7Var2.y4()) {
                    charSequence = hi6.M0(2131744295, null);
                } else {
                    charSequence = ab7Var2.z;
                    if (charSequence == null) {
                        charSequence = ab7Var2.v;
                    }
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence != null ? charSequence : "");
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                }
                vbbVar.b.k(bm.M3(bm.M2(spannableStringBuilder), null));
                vbbVar.c.setText(String.format(hi6.J0(pbbVar.d(), "Views"), bm.p0(pbbVar.d(), 0)));
                pbbVar2 = pbbVar;
                Date date = new Date((pbbVar2.b != null ? 0L : r6.k.date) * 1000);
                vbbVar.e.setText(hi6.a0(null, null, 2131742240, hi6.D0().B0().format(date), hi6.D0().o0().format(date)));
                textView2.setText(bm.p0(pbbVar2.a(), 0));
                textView.setText(bm.p0(pbbVar2.c(), 0));
                textView2.setVisibility(pbbVar2.a() == 0 ? 0 : 8);
                textView.setVisibility(pbbVar2.c() == 0 ? 8 : 0);
                vbbVar.invalidate();
                if (pbbVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
                    vbbVar.setImageViewAction(null);
                    return;
                } else {
                    vbbVar.setImageViewAction(new ky8(this, pbbVar2, (byte) 24));
                    return;
                }
            }
            tbbVar.o(st5.i(chatFull.chat_photo.sizes.get(0), chatFull.chat_photo), "50_50", null, null, vbbVar.x);
            tbbVar.setRoundRadius(bm.M(46.0f) >> 1);
            tbbVar.setScaleX(0.96f);
            tbbVar.setScaleY(0.96f);
        }
        pbbVar = pbbVar3;
        ab7Var2 = ab7Var;
        if (ab7Var2.y4()) {
        }
        if (!ab7Var2.K3()) {
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence != null ? charSequence : "");
        while (r7 < r6) {
        }
        vbbVar.b.k(bm.M3(bm.M2(spannableStringBuilder2), null));
        vbbVar.c.setText(String.format(hi6.J0(pbbVar.d(), "Views"), bm.p0(pbbVar.d(), 0)));
        pbbVar2 = pbbVar;
        Date date2 = new Date((pbbVar2.b != null ? 0L : r6.k.date) * 1000);
        vbbVar.e.setText(hi6.a0(null, null, 2131742240, hi6.D0().B0().format(date2), hi6.D0().o0().format(date2)));
        textView2.setText(bm.p0(pbbVar2.a(), 0));
        textView.setText(bm.p0(pbbVar2.c(), 0));
        textView2.setVisibility(pbbVar2.a() == 0 ? 0 : 8);
        textView.setVisibility(pbbVar2.c() == 0 ? 8 : 0);
        vbbVar.invalidate();
        if (pbbVar2.a instanceof TL_stats.TL_postInteractionCountersStory) {
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View zlaVar;
        int i2;
        sbb sbbVar = this.e0;
        if (i >= 0 && i <= 4) {
            Context context = viewGroup.getContext();
            i2 = ((e) sbbVar).currentAccount;
            zlaVar = new uab(sbbVar, context, i2, i, sbbVar.a0);
            zlaVar.setWillNotDraw(false);
        } else if (i == 9) {
            zlaVar = new vab(viewGroup.getContext(), sbbVar.a, sbbVar.getResourceProvider());
            zlaVar.setWillNotDraw(false);
        } else if (i == 11) {
            zlaVar = new mh6(viewGroup.getContext());
        } else if (i == 12) {
            zlaVar = new t54(viewGroup.getContext(), bm.M(15.0f));
        } else if (i == 13) {
            wab wabVar = new wab(viewGroup.getContext(), null);
            wabVar.setWillNotDraw(false);
            wabVar.setPadding(wabVar.getPaddingLeft(), bm.M(16.0f), wabVar.getRight(), bm.M(16.0f));
            zlaVar = wabVar;
        } else if (i == 14) {
            zlaVar = new mbb(viewGroup.getContext(), sbbVar.c0 ? 2 : 4);
        } else if (i == 15) {
            bq6 bq6Var = new bq6(viewGroup.getContext(), null);
            bq6Var.a(cyb.p6, cyb.o6);
            zlaVar = bq6Var;
        } else {
            zlaVar = new zla(viewGroup.getContext(), 0, 0);
        }
        return d37.h(zlaVar, zlaVar, -1, -2);
    }
}
