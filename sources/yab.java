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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yab extends bh9 {
    public int d;
    public int g0;
    public final /* synthetic */ sbb h0;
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
    public int b0 = -1;
    public int c0 = -1;
    public int d0 = -1;
    public final du e0 = new du(0);
    public final du f0 = new du(0);

    public yab(sbb sbbVar) {
        this.h0 = sbbVar;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        return i == 9 || i == 15;
    }

    public final void E() {
        this.e = -1;
        this.h = -1;
        this.r = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.M = -1;
        this.N = -1;
        this.f = -1;
        this.L = -1;
        this.s = -1;
        this.n = -1;
        this.H = -1;
        this.K = -1;
        this.J = -1;
        this.I = -1;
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
        this.b0 = -1;
        this.c0 = -1;
        this.d0 = -1;
        this.g0 = 0;
        du duVar = this.f0;
        duVar.clear();
        du duVar2 = this.e0;
        duVar2.clear();
        sbb sbbVar = this.h0;
        ArrayList arrayList = sbbVar.C0;
        ArrayList arrayList2 = sbbVar.T;
        ArrayList arrayList3 = sbbVar.U;
        ArrayList arrayList4 = sbbVar.S;
        if (sbbVar.f0) {
            if (sbbVar.K != null) {
                int i = this.g0;
                this.c = i;
                this.g0 = i + 2;
                this.d = i + 1;
            }
            fbb fbbVar = sbbVar.d;
            if (fbbVar != null && !fbbVar.l) {
                int i2 = this.g0;
                if (i2 > 0) {
                    this.g0 = i2 + 1;
                    duVar2.add(Integer.valueOf(i2));
                }
                int i3 = this.g0;
                this.g0 = i3 + 1;
                this.e = i3;
            }
            fbb fbbVar2 = sbbVar.L;
            if (fbbVar2 != null && !fbbVar2.l) {
                int i4 = this.g0;
                if (i4 > 0) {
                    this.g0 = i4 + 1;
                    duVar2.add(Integer.valueOf(i4));
                }
                int i5 = this.g0;
                this.g0 = i5 + 1;
                this.O = i5;
            }
            fbb fbbVar3 = sbbVar.M;
            if (fbbVar3 != null && !fbbVar3.l && !fbbVar3.a) {
                int i6 = this.g0;
                if (i6 > 0) {
                    this.g0 = i6 + 1;
                    duVar2.add(Integer.valueOf(i6));
                }
                int i7 = this.g0;
                this.g0 = i7 + 1;
                this.P = i7;
            }
            fbb fbbVar4 = sbbVar.N;
            if (fbbVar4 != null && !fbbVar4.l && !fbbVar4.a) {
                int i8 = this.g0;
                if (i8 > 0) {
                    this.g0 = i8 + 1;
                    duVar2.add(Integer.valueOf(i8));
                }
                int i9 = this.g0;
                this.g0 = i9 + 1;
                this.Q = i9;
            }
            fbb fbbVar5 = sbbVar.O;
            if (fbbVar5 != null && !fbbVar5.l && !fbbVar5.a) {
                int i10 = this.g0;
                if (i10 > 0) {
                    this.g0 = i10 + 1;
                    duVar2.add(Integer.valueOf(i10));
                }
                int i11 = this.g0;
                this.g0 = i11 + 1;
                this.R = i11;
            }
            fbb fbbVar6 = sbbVar.P;
            if (fbbVar6 != null && !fbbVar6.l && !fbbVar6.a) {
                int i12 = this.g0;
                if (i12 > 0) {
                    this.g0 = i12 + 1;
                    duVar2.add(Integer.valueOf(i12));
                }
                int i13 = this.g0;
                this.g0 = i13 + 1;
                this.S = i13;
            }
            fbb fbbVar7 = sbbVar.e;
            if (fbbVar7 != null && !fbbVar7.l && !fbbVar7.a) {
                int i14 = this.g0;
                if (i14 > 0) {
                    this.g0 = i14 + 1;
                    duVar2.add(Integer.valueOf(i14));
                }
                int i15 = this.g0;
                this.g0 = i15 + 1;
                this.n = i15;
            }
            fbb fbbVar8 = sbbVar.Q;
            if (fbbVar8 != null && !fbbVar8.l && !fbbVar8.a) {
                int i16 = this.g0;
                if (i16 > 0) {
                    this.g0 = i16 + 1;
                    duVar2.add(Integer.valueOf(i16));
                }
                int i17 = this.g0;
                this.g0 = i17 + 1;
                this.T = i17;
            }
            if (arrayList4.size() > 0) {
                int i18 = this.g0;
                if (i18 > 0) {
                    this.g0 = i18 + 1;
                    duVar2.add(Integer.valueOf(i18));
                }
                int i19 = this.g0;
                int i20 = i19 + 1;
                this.U = i19;
                this.g0 = i19 + 2;
                this.V = i20;
                int size = arrayList4.size() + i20;
                this.W = size - 1;
                this.g0 = size;
                int size2 = arrayList4.size();
                int size3 = sbbVar.R.size();
                int i21 = this.g0;
                if (size2 != size3) {
                    this.g0 = i21 + 1;
                    this.d0 = i21;
                } else {
                    this.g0 = i21 + 1;
                    duVar.add(Integer.valueOf(i21));
                }
            }
            if (arrayList3.size() > 0) {
                int i22 = this.g0;
                if (i22 > 0) {
                    this.g0 = i22 + 1;
                    duVar2.add(Integer.valueOf(i22));
                }
                int i23 = this.g0;
                int i24 = i23 + 1;
                this.X = i23;
                this.g0 = i23 + 2;
                this.Y = i24;
                int size4 = arrayList3.size() + i24;
                this.Z = size4 - 1;
                this.g0 = size4 + 1;
                duVar.add(Integer.valueOf(size4));
            }
            if (arrayList2.size() > 0) {
                int i25 = this.g0;
                if (i25 > 0) {
                    this.g0 = i25 + 1;
                    duVar2.add(Integer.valueOf(i25));
                }
                int i26 = this.g0;
                int i27 = i26 + 1;
                this.a0 = i26;
                this.g0 = i26 + 2;
                this.b0 = i27;
                int size5 = arrayList2.size() + i27;
                this.c0 = size5 - 1;
                this.g0 = size5;
            }
            int i28 = this.g0;
            if (i28 > 0) {
                this.g0 = i28 + 1;
                duVar.add(Integer.valueOf(i28));
                int i29 = this.g0;
                this.g0 = i29 + 1;
                duVar2.add(Integer.valueOf(i29));
                return;
            }
            return;
        }
        if (sbbVar.f != null) {
            int i30 = this.g0;
            this.c = i30;
            this.g0 = i30 + 2;
            this.d = i30 + 1;
        }
        fbb fbbVar9 = sbbVar.d;
        if (fbbVar9 != null && !fbbVar9.l) {
            int i31 = this.g0;
            if (i31 > 0) {
                this.g0 = i31 + 1;
                duVar2.add(Integer.valueOf(i31));
            }
            int i32 = this.g0;
            this.g0 = i32 + 1;
            this.e = i32;
        }
        fbb fbbVar10 = sbbVar.h;
        if (fbbVar10 != null && !fbbVar10.l) {
            int i33 = this.g0;
            if (i33 > 0) {
                this.g0 = i33 + 1;
                duVar2.add(Integer.valueOf(i33));
            }
            int i34 = this.g0;
            this.g0 = i34 + 1;
            this.h = i34;
        }
        fbb fbbVar11 = sbbVar.y;
        if (fbbVar11 != null && !fbbVar11.l) {
            int i35 = this.g0;
            if (i35 > 0) {
                this.g0 = i35 + 1;
                duVar2.add(Integer.valueOf(i35));
            }
            int i36 = this.g0;
            this.g0 = i36 + 1;
            this.H = i36;
        }
        fbb fbbVar12 = sbbVar.e;
        if (fbbVar12 != null && !fbbVar12.l) {
            int i37 = this.g0;
            if (i37 > 0) {
                this.g0 = i37 + 1;
                duVar2.add(Integer.valueOf(i37));
            }
            int i38 = this.g0;
            this.g0 = i38 + 1;
            this.n = i38;
        }
        fbb fbbVar13 = sbbVar.s;
        if (fbbVar13 != null && !fbbVar13.l) {
            int i39 = this.g0;
            if (i39 > 0) {
                this.g0 = i39 + 1;
                duVar2.add(Integer.valueOf(i39));
            }
            int i40 = this.g0;
            this.g0 = i40 + 1;
            this.w = i40;
        }
        fbb fbbVar14 = sbbVar.w;
        if (fbbVar14 != null && !fbbVar14.l) {
            int i41 = this.g0;
            if (i41 > 0) {
                this.g0 = i41 + 1;
                duVar2.add(Integer.valueOf(i41));
            }
            int i42 = this.g0;
            this.g0 = i42 + 1;
            this.x = i42;
        }
        fbb fbbVar15 = sbbVar.x;
        if (fbbVar15 != null && !fbbVar15.l) {
            int i43 = this.g0;
            if (i43 > 0) {
                this.g0 = i43 + 1;
                duVar2.add(Integer.valueOf(i43));
            }
            int i44 = this.g0;
            this.g0 = i44 + 1;
            this.y = i44;
        }
        fbb fbbVar16 = sbbVar.n;
        if (fbbVar16 != null && !fbbVar16.l) {
            int i45 = this.g0;
            if (i45 > 0) {
                this.g0 = i45 + 1;
                duVar2.add(Integer.valueOf(i45));
            }
            int i46 = this.g0;
            this.g0 = i46 + 1;
            this.r = i46;
        }
        fbb fbbVar17 = sbbVar.r;
        if (fbbVar17 != null && !fbbVar17.k && !fbbVar17.a) {
            int i47 = this.g0;
            if (i47 > 0) {
                this.g0 = i47 + 1;
                duVar2.add(Integer.valueOf(i47));
            }
            int i48 = this.g0;
            this.g0 = i48 + 1;
            this.s = i48;
        }
        fbb fbbVar18 = sbbVar.H;
        if (fbbVar18 != null && !fbbVar18.l && !fbbVar18.a) {
            int i49 = this.g0;
            if (i49 > 0) {
                this.g0 = i49 + 1;
                duVar2.add(Integer.valueOf(i49));
            }
            int i50 = this.g0;
            this.g0 = i50 + 1;
            this.I = i50;
        }
        fbb fbbVar19 = sbbVar.I;
        if (fbbVar19 != null && !fbbVar19.l && !fbbVar19.a) {
            int i51 = this.g0;
            if (i51 > 0) {
                this.g0 = i51 + 1;
                duVar2.add(Integer.valueOf(i51));
            }
            int i52 = this.g0;
            this.g0 = i52 + 1;
            this.J = i52;
        }
        fbb fbbVar20 = sbbVar.J;
        if (fbbVar20 != null && !fbbVar20.l && !fbbVar20.a) {
            int i53 = this.g0;
            if (i53 > 0) {
                this.g0 = i53 + 1;
                duVar2.add(Integer.valueOf(i53));
            }
            int i54 = this.g0;
            this.g0 = i54 + 1;
            this.K = i54;
        }
        int i55 = this.g0;
        this.g0 = i55 + 1;
        duVar2.add(Integer.valueOf(i55));
        if (arrayList.size() > 0) {
            int i56 = this.g0;
            int i57 = i56 + 1;
            this.L = i56;
            this.g0 = i56 + 2;
            this.M = i57;
            int size6 = arrayList.size() + i57;
            this.N = size6 - 1;
            this.g0 = size6;
            int size7 = sbbVar.z0.size();
            int size8 = sbbVar.y0.size();
            int i58 = this.g0;
            if (size7 != size8) {
                this.g0 = i58 + 1;
                this.f = i58;
            } else {
                this.g0 = i58 + 1;
                duVar.add(Integer.valueOf(i58));
            }
            int i59 = this.g0;
            this.g0 = i59 + 1;
            duVar2.add(Integer.valueOf(i59));
        }
    }

    @Override // gh9
    public final int b() {
        return this.g0;
    }

    @Override // gh9
    public final long c(int i) {
        if (i >= this.M && i < this.N) {
            return ((qbb) this.h0.C0.get(i - r0)).b();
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
        if (i == this.H) {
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
        if (i == this.O) {
            return 10L;
        }
        if (i == this.P) {
            return 11L;
        }
        if (i == this.Q) {
            return 12L;
        }
        if (i == this.R) {
            return 13L;
        }
        if (i == this.S) {
            return 14L;
        }
        if (i == this.T) {
            return 15L;
        }
        if (i == this.I) {
            return 16L;
        }
        if (i == this.J) {
            return 17L;
        }
        return i == this.K ? 18L : -1L;
    }

    @Override // gh9
    public final int d(int i) {
        if (i == this.e || i == this.h || i == this.n || i == this.H || i == this.S || i == this.O) {
            return 0;
        }
        if (i == this.r || i == this.s || i == this.J) {
            return 1;
        }
        if (i == this.w || i == this.x || i == this.P || i == this.R || i == this.I || i == this.K) {
            return 2;
        }
        if (i == this.y || i == this.Q || i == this.T) {
            return 4;
        }
        if (i >= this.M && i <= this.N) {
            return 9;
        }
        if (i == this.f) {
            return 11;
        }
        if (this.f0.contains(Integer.valueOf(i))) {
            return 12;
        }
        if (i == this.L || i == this.c || i == this.X || i == this.U || i == this.a0) {
            return 13;
        }
        if (i == this.d) {
            return 14;
        }
        if (i >= this.Y && i <= this.Z) {
            return 9;
        }
        if (i >= this.V && i <= this.W) {
            return 9;
        }
        if (i < this.b0 || i > this.c0) {
            return i == this.d0 ? 15 : 10;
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
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        dc7 dc7Var;
        float f;
        dc7 dc7Var2;
        qbb qbbVar;
        CharSequence charSequence;
        qbb qbbVar2;
        View view = ci9Var.a;
        sbb sbbVar = this.h0;
        ArrayList arrayList = sbbVar.C0;
        ArrayList arrayList2 = sbbVar.S;
        boolean z = sbbVar.f0;
        int d = d(i);
        if (d >= 0 && d <= 4) {
            ((ebb) view).e(this.e == i ? sbbVar.d : this.h == i ? sbbVar.h : this.r == i ? sbbVar.n : this.w == i ? sbbVar.s : this.x == i ? sbbVar.w : this.s == i ? sbbVar.r : this.n == i ? sbbVar.e : this.H == i ? sbbVar.y : this.I == i ? sbbVar.H : this.J == i ? sbbVar.I : this.K == i ? sbbVar.J : this.O == i ? sbbVar.L : this.P == i ? sbbVar.M : this.Q == i ? sbbVar.N : this.R == i ? sbbVar.O : this.S == i ? sbbVar.P : this.T == i ? sbbVar.Q : sbbVar.x, false);
            return;
        }
        if (d != 9) {
            if (d == 13) {
                gm1 gm1Var = (gm1) view;
                gm1Var.c(true);
                gm1Var.b(sbbVar.j0, sbbVar.i0);
                gm1Var.setPadding(0, nm.M(16.0f), 0, nm.M(16.0f));
                if (i == this.c) {
                    gm1Var.setTitle(fj6.M0(2131744315, "StatisticOverview"));
                    return;
                }
                if (i == this.X) {
                    gm1Var.setTitle(fj6.M0(2131743449, "TopAdmins"));
                    return;
                }
                if (i == this.a0) {
                    gm1Var.setTitle(fj6.M0(2131743446, "TopInviters"));
                    return;
                } else {
                    if (i == this.U) {
                        gm1Var.setTitle(fj6.M0(2131743445, "TopMembers"));
                        return;
                    }
                    gm1Var.c(false);
                    gm1Var.setPadding(nm.M(2.0f), nm.M(15.0f), nm.M(2.0f), nm.M(6.0f));
                    gm1Var.setTitle(fj6.M0(2131745896, "RecentPostsCapitalize"));
                    return;
                }
            }
            if (d != 14) {
                if (d == 15) {
                    ((br6) view).b(R.drawable.arrow_more, 5, fj6.G(sbbVar.R.size() - arrayList2.size(), "ShowVotes", new Object[0]), false);
                    return;
                }
                return;
            }
            nbb nbbVar = (nbb) view;
            if (z) {
                nbbVar.setData(sbbVar.K);
                return;
            }
            obb obbVar = sbbVar.f;
            TextView[] textViewArr = nbbVar.a;
            TextView[] textViewArr2 = nbbVar.c;
            TextView[] textViewArr3 = nbbVar.b;
            int i2 = 0;
            for (int i3 = 0; i3 < textViewArr.length; i3++) {
                switch (i3) {
                    case 0:
                        textViewArr[i2].setText(obbVar.b);
                        textViewArr3[i2].setText(obbVar.c);
                        textViewArr3[i2].setTag(Integer.valueOf(obbVar.d ? yle.r6 : yle.j7));
                        textViewArr2[i2].setText(obbVar.a);
                        i2++;
                        break;
                    case 1:
                        textViewArr[i2].setText(obbVar.n);
                        textViewArr3[i2].setText("");
                        textViewArr2[i2].setText(obbVar.m);
                        i2++;
                        break;
                    case 2:
                        textViewArr[i2].setText(obbVar.f);
                        textViewArr3[i2].setText(obbVar.g);
                        textViewArr3[i2].setTag(Integer.valueOf(obbVar.h ? yle.r6 : yle.j7));
                        textViewArr2[i2].setText(obbVar.e);
                        i2++;
                        break;
                    case 3:
                        textViewArr[i2].setText(obbVar.z);
                        textViewArr3[i2].setText(obbVar.A);
                        textViewArr3[i2].setTag(Integer.valueOf(obbVar.B ? yle.r6 : yle.j7));
                        textViewArr2[i2].setText(obbVar.y);
                        if (!obbVar.C) {
                            break;
                        }
                        i2++;
                        break;
                    case 4:
                        textViewArr[i2].setText(obbVar.j);
                        textViewArr3[i2].setText(obbVar.k);
                        textViewArr3[i2].setTag(Integer.valueOf(obbVar.l ? yle.r6 : yle.j7));
                        textViewArr2[i2].setText(obbVar.i);
                        i2++;
                        break;
                    case 5:
                        textViewArr[i2].setText(obbVar.E);
                        textViewArr3[i2].setText(obbVar.F);
                        textViewArr3[i2].setTag(Integer.valueOf(obbVar.G ? yle.r6 : yle.j7));
                        textViewArr2[i2].setText(obbVar.D);
                        if (!obbVar.H) {
                            break;
                        }
                        i2++;
                        break;
                    case 6:
                        textViewArr[i2].setText(obbVar.p);
                        textViewArr3[i2].setText(obbVar.q);
                        textViewArr3[i2].setTag(Integer.valueOf(obbVar.r ? yle.r6 : yle.j7));
                        textViewArr2[i2].setText(obbVar.o);
                        if (!obbVar.s) {
                            break;
                        }
                        i2++;
                        break;
                    case 7:
                        textViewArr[i2].setText(obbVar.u);
                        textViewArr3[i2].setText(obbVar.v);
                        textViewArr3[i2].setTag(Integer.valueOf(obbVar.w ? yle.r6 : yle.j7));
                        textViewArr2[i2].setText(obbVar.t);
                        if (!obbVar.x) {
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
            for (int i4 = 0; i4 < nbbVar.getChildCount(); i4++) {
                ViewGroup viewGroup = (ViewGroup) nbbVar.getChildAt(i4);
                if (viewGroup.getChildAt(0).getVisibility() == 8 && viewGroup.getChildAt(1).getVisibility() == 8) {
                    viewGroup.setVisibility(8);
                }
            }
            nbbVar.updateColors();
            return;
        }
        if (z) {
            int i5 = this.Y;
            if (i >= i5 && i <= this.Z) {
                ((tbb) view).setData((mbb) sbbVar.U.get(i - i5));
                return;
            }
            int i6 = this.V;
            if (i >= i6 && i <= this.W) {
                ((tbb) view).setData((mbb) arrayList2.get(i - i6));
                return;
            }
            int i7 = this.b0;
            if (i < i7 || i > this.c0) {
                return;
            }
            ((tbb) view).setData((mbb) sbbVar.T.get(i - i7));
            return;
        }
        int i8 = i - this.M;
        qbb qbbVar3 = (qbb) arrayList.get(i8);
        tbb tbbVar = (tbb) view;
        boolean z2 = i8 == arrayList.size() - 1;
        TextView textView = tbbVar.f;
        TextView textView2 = tbbVar.d;
        sd0 sd0Var = tbbVar.n;
        dxb dxbVar = tbbVar.x;
        ux5 ux5Var = tbbVar.a;
        tbbVar.w = qbbVar3;
        tbbVar.y = !z2;
        dc7 dc7Var3 = qbbVar3.b;
        ArrayList arrayList3 = dc7Var3.p0;
        if (arrayList3 != null) {
            dc7Var = dc7Var3;
            f = 1.0f;
            ux5Var.i(au5.f(pg4.y(arrayList3, nm.b1(false), false, null, false), dc7Var3.n0), "50_50", au5.f(pg4.y(dc7Var3.p0, 50, false, null, false), dc7Var3.n0), "b1", 0, dc7Var);
            ux5Var.setRoundRadius(nm.M(9.0f));
            ux5Var.setScaleX(0.96f);
            ux5Var.setScaleY(0.96f);
        } else {
            dc7Var = dc7Var3;
            f = 1.0f;
            if (dxbVar.chat_photo.sizes.size() <= 0) {
                dc7Var2 = dc7Var;
                qbbVar = qbbVar3;
                bxb O0 = mk7.w1(t9f.w0).O0(Long.valueOf(dxbVar.id));
                sd0Var.o(O0);
                ux5Var.g(O0, sd0Var);
                ux5Var.setRoundRadius(nm.M(46.0f) >> 1);
                ux5Var.setScaleX(1.0f);
                ux5Var.setScaleY(1.0f);
                if (dc7Var2.K4()) {
                    ux5Var.setScaleX(f);
                    ux5Var.setScaleY(f);
                    ux5Var.setRoundRadius(nm.M(46.0f) >> 1);
                }
                if (!dc7Var2.W3()) {
                    charSequence = sh4.r(dc7Var2.D1(true).trim(), ", ", dc7Var2.B1(true).trim());
                } else if (dc7Var2.K4()) {
                    charSequence = fj6.M0(2131744155, null);
                } else {
                    charSequence = dc7Var2.z;
                    if (charSequence == null) {
                        charSequence = dc7Var2.v;
                    }
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence != null ? charSequence : "");
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                }
                tbbVar.b.k(nm.O3(nm.O2(spannableStringBuilder), null));
                tbbVar.c.setText(String.format(fj6.J0(qbbVar.d(), "Views"), nm.p0(qbbVar.d(), 0)));
                qbbVar2 = qbbVar;
                Date date = new Date((qbbVar2.b != null ? 0L : r6.k.date) * 1000);
                tbbVar.e.setText(fj6.a0(null, null, 2131742094, fj6.D0().B0().format(date), fj6.D0().o0().format(date)));
                textView2.setText(nm.p0(qbbVar2.a(), 0));
                textView.setText(nm.p0(qbbVar2.c(), 0));
                textView2.setVisibility(qbbVar2.a() == 0 ? 0 : 8);
                textView.setVisibility(qbbVar2.c() == 0 ? 8 : 0);
                tbbVar.invalidate();
                if (qbbVar2.a instanceof tmc) {
                    tbbVar.setImageViewAction(null);
                    return;
                } else {
                    tbbVar.setImageViewAction(new rz8(this, qbbVar2, (byte) 24));
                    return;
                }
            }
            ux5Var.o(au5.i(dxbVar.chat_photo.sizes.get(0), dxbVar.chat_photo), "50_50", null, null, tbbVar.x);
            ux5Var.setRoundRadius(nm.M(46.0f) >> 1);
            ux5Var.setScaleX(0.96f);
            ux5Var.setScaleY(0.96f);
        }
        qbbVar = qbbVar3;
        dc7Var2 = dc7Var;
        if (dc7Var2.K4()) {
        }
        if (!dc7Var2.W3()) {
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence != null ? charSequence : "");
        while (r7 < r6) {
        }
        tbbVar.b.k(nm.O3(nm.O2(spannableStringBuilder2), null));
        tbbVar.c.setText(String.format(fj6.J0(qbbVar.d(), "Views"), nm.p0(qbbVar.d(), 0)));
        qbbVar2 = qbbVar;
        Date date2 = new Date((qbbVar2.b != null ? 0L : r6.k.date) * 1000);
        tbbVar.e.setText(fj6.a0(null, null, 2131742094, fj6.D0().B0().format(date2), fj6.D0().o0().format(date2)));
        textView2.setText(nm.p0(qbbVar2.a(), 0));
        textView.setText(nm.p0(qbbVar2.c(), 0));
        textView2.setVisibility(qbbVar2.a() == 0 ? 0 : 8);
        textView.setVisibility(qbbVar2.c() == 0 ? 8 : 0);
        tbbVar.invalidate();
        if (qbbVar2.a instanceof tmc) {
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View tmaVar;
        int i2;
        sbb sbbVar = this.h0;
        if (i >= 0 && i <= 4) {
            Context context = viewGroup.getContext();
            i2 = ((e) sbbVar).currentAccount;
            tmaVar = new vab(sbbVar, context, i2, i, sbbVar.d0);
            tmaVar.setWillNotDraw(false);
        } else if (i == 9) {
            tmaVar = new wab(viewGroup.getContext(), sbbVar.a, sbbVar.getResourceProvider());
            tmaVar.setWillNotDraw(false);
        } else if (i == 11) {
            tmaVar = new th6(viewGroup.getContext());
        } else if (i == 12) {
            tmaVar = new z54(viewGroup.getContext(), nm.M(15.0f));
        } else if (i == 13) {
            xab xabVar = new xab(viewGroup.getContext(), null);
            xabVar.setWillNotDraw(false);
            xabVar.setPadding(xabVar.getPaddingLeft(), nm.M(16.0f), xabVar.getRight(), nm.M(16.0f));
            tmaVar = xabVar;
        } else if (i == 14) {
            tmaVar = new nbb(viewGroup.getContext(), sbbVar.f0 ? 2 : 4);
        } else if (i == 15) {
            br6 br6Var = new br6(viewGroup.getContext(), null);
            br6Var.a(yle.p6, yle.o6);
            tmaVar = br6Var;
        } else {
            tmaVar = new tma(viewGroup.getContext(), 0, 0);
        }
        return zt6.i(tmaVar, tmaVar, -1, -2);
    }
}
