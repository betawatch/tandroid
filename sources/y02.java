// default package

import android.content.Context;
import android.os.Build;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y02 extends z79 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public v02 P;
    public int Q;
    public int R;
    public int S;
    public final /* synthetic */ f12 T;
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;
    public final ArrayList h = new ArrayList();
    public final SparseIntArray O = new SparseIntArray();

    public y02(f12 f12Var, Context context) {
        this.T = f12Var;
        this.c = context;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return false;
    }

    public final int E(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.S)) {
            return this.Q;
        }
        return this.Q + (i == i2 + (-1) ? this.R : 0);
    }

    @Override // d89
    public final int b() {
        int i = this.N;
        f12 f12Var = this.T;
        return (f12Var.O2 == null && (f12Var.n1 instanceof ku1) && !f12Var.L0) ? ut6.e0(f12Var.Q2).n1.size() + i : i;
    }

    @Override // d89
    public final int d(int i) {
        if (i < this.N) {
            return (i < this.e || i >= this.f) ? 0 : 1;
        }
        return 1;
    }

    @Override // d89
    public final void f() {
        int i = 0;
        this.N = 0;
        this.d = -1;
        this.n = -1;
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.I = -1;
        this.J = -1;
        this.L = -1;
        this.M = -1;
        this.K = -1;
        this.e = -1;
        this.f = -1;
        this.r = -1;
        f12 f12Var = this.T;
        if (f12Var.L0) {
            this.N = 1;
            this.d = 0;
            int i2 = f12Var.M0;
            if (i2 == 0 || h3h.a(i2, 16)) {
                int i3 = this.N;
                this.N = i3 + 1;
                this.n = i3;
            }
            int i4 = this.T.M0;
            if (i4 == 0 || h3h.a(i4, TLObject.FLAG_13)) {
                int i5 = this.N;
                this.N = i5 + 1;
                this.J = i5;
            }
            int i6 = this.T.M0;
            if (i6 == 0 || h3h.a(i6, TLObject.FLAG_14)) {
                int i7 = this.N;
                this.N = i7 + 1;
                this.K = i7;
            }
            int i8 = this.T.M0;
            if (i8 == 0 || h3h.a(i8, 8)) {
                int i9 = this.N;
                this.N = i9 + 1;
                this.s = i9;
            }
            int i10 = this.T.M0;
            if (i10 == 0 || h3h.a(i10, 64)) {
                int i11 = this.N;
                this.N = i11 + 1;
                this.I = i11;
            }
            int i12 = this.T.M0;
            if (i12 == 0 || h3h.a(i12, 32768)) {
                int i13 = this.N;
                this.N = i13 + 1;
                this.L = i13;
            }
        } else {
            e eVar = f12Var.n1;
            if (!(eVar instanceof ku1)) {
                this.d = 0;
                this.N = 2;
                this.n = 1;
                if (f12Var.a1) {
                    this.N = 3;
                    this.s = 2;
                }
            } else if (f12Var.O2 != null) {
                int i14 = f12Var.N2;
                if (i14 == -1) {
                    this.d = 0;
                    this.n = 1;
                    this.N = 3;
                    this.s = 2;
                } else {
                    if (i14 == 0) {
                        this.N = 1;
                        this.d = 0;
                        i = 1;
                    }
                    if (i14 == 1) {
                        int i15 = i + 1;
                        this.N = i15;
                        this.n = i;
                        i = i15;
                    }
                    if (i14 == 2) {
                        this.N = i + 1;
                        this.s = i;
                    }
                }
            } else {
                w8d l = ((ku1) eVar).l();
                e eVar2 = this.T.n1;
                jlb jlbVar = eVar2 instanceof ku1 ? ((ku1) eVar2).e : null;
                boolean z = l != null && ((ku1) eVar2).getMessagesController().Q1(l.id) > 0;
                int i16 = this.N;
                this.d = i16;
                this.N = i16 + 2;
                this.n = i16 + 1;
                if (rd7.w1(this.T.Q2).r4.D0.f && ((ku1) this.T.n1).k4 == 0 && f12.z0(l)) {
                    int i17 = this.N;
                    this.N = i17 + 1;
                    this.r = i17;
                }
                f12 f12Var2 = this.T;
                if (f12Var2.X2) {
                    int i18 = this.N;
                    this.N = i18 + 1;
                    this.I = i18;
                    rd7.w1(f12Var2.Q2);
                    boolean z2 = i21.a;
                    int i19 = this.N;
                    this.N = i19 + 1;
                    this.M = i19;
                }
                f12 f12Var3 = this.T;
                if (f12Var3.V2) {
                    int i20 = this.N;
                    this.N = i20 + 1;
                    this.w = i20;
                }
                if (f12Var3.X2) {
                    int i21 = this.N;
                    this.N = i21 + 1;
                    this.y = i21;
                }
                int i22 = this.N;
                int i23 = i22 + 1;
                this.N = i23;
                this.s = i22;
                if (f12Var3.W2) {
                    this.N = i22 + 2;
                    this.x = i23;
                }
                e eVar3 = f12Var3.n1;
                if ((eVar3 instanceof ku1) && ((ku1) eVar3).k4 == 0 && l != null && !z && !l.bot && !p29.f(f12Var3.Q2).b.isEmpty()) {
                    int i24 = this.N;
                    this.N = i24 + 1;
                    this.H = i24;
                }
                f12 f12Var4 = this.T;
                if ((f12Var4.S2 || f12Var4.T2) && !z && (jlbVar == null || !lc2.p0(jlbVar))) {
                    e eVar4 = this.T.n1;
                    if ((eVar4 instanceof ku1) && !((ku1) eVar4).f8() && !((ku1) this.T.n1).B()) {
                        ku1 ku1Var = (ku1) this.T.n1;
                        if (ku1Var.k4 != 5) {
                            this.e = this.N;
                            this.h.clear();
                            ArrayList<efb> arrayList = ut6.e0(this.T.Q2).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                efb efbVar = arrayList.get(i);
                                i++;
                                efb efbVar2 = efbVar;
                                if (efbVar2.show_in_attach_menu) {
                                    TLObject tLObject = ku1Var.e;
                                    if (tLObject == null) {
                                        tLObject = ku1Var.l();
                                    }
                                    if (ut6.w(efbVar2, tLObject)) {
                                        this.h.add(efbVar2);
                                    }
                                }
                            }
                            int size2 = this.h.size() + this.N;
                            this.N = size2;
                            this.f = size2;
                        }
                    }
                }
            }
        }
        this.O.clear();
        super.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0279, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x023b, code lost:
    
        if (re.b(r13, android.os.Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE") == 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0277, code lost:
    
        if (re.b(r13, "android.permission.READ_CONTACTS") == 0) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x034c  */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        int i2 = this.T.Q2;
        int i3 = z89Var.f;
        View view = z89Var.a;
        SparseIntArray sparseIntArray = this.O;
        if (i3 != 0) {
            if (i3 != 1) {
                return;
            }
            u02 u02Var = (u02) view;
            u02Var.a.getClass();
            int i4 = this.e;
            if (i >= i4 && i < this.f) {
                int i5 = i - i4;
                u02Var.setTag(Integer.valueOf(i5));
                efb efbVar = (efb) this.h.get(i5);
                w8d b2 = rd7.w1(i2).b2(Long.valueOf(efbVar.bot_id));
                if (b2 != null) {
                    r25 r25Var = u02Var.a;
                    r25Var.getClass();
                    r25Var.H = null;
                    r25Var.I = efbVar;
                    r25Var.S = 0;
                    r25Var.T = 0L;
                    r25Var.a.setText(efbVar.short_name);
                    r25Var.c.setRoundRadius(0);
                    r25Var.c.u(pm.M(24.0f), pm.M(24.0f));
                    r25Var.c.setLayoutParams(f2i.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    r25Var.Q = true;
                    r25Var.b(false);
                    r25Var.a();
                    r25Var.invalidate();
                    u02Var.b = b2;
                    u02Var.c = efbVar;
                    u02Var.a.f(false, false);
                    u02Var.invalidate();
                }
                sparseIntArray.put(this.e + i5, (int) u02Var.a.d());
                u02Var.a.setAdditionalWidth(E(i5 + this.e));
                u02Var.a(false);
                return;
            }
            int i6 = i - this.N;
            u02Var.setTag(Integer.valueOf(i6));
            w8d b22 = rd7.w1(i2).b2(Long.valueOf(((z1d) ut6.e0(i2).n1.get(i6)).peer.user_id));
            if (b22 != null) {
                r25 r25Var2 = u02Var.a;
                r25Var2.H = null;
                r25Var2.I = null;
                r25Var2.S = 0;
                r25Var2.T = 0L;
                r25Var2.a.setText(wu2.m(0, b22.first_name, b22.last_name));
                md0 md0Var = r25Var2.e0;
                if (md0Var == null) {
                    md0Var = new md0((ave) null);
                    r25Var2.e0 = md0Var;
                }
                md0Var.p(b22);
                r25Var2.c.h(b22, r25Var2.e0);
                r25Var2.c.u(-1, -1);
                r25Var2.c.setRoundRadius(pm.M(11.33f));
                r25Var2.c.setLayoutParams(f2i.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
                r25Var2.c.setColorFilter(null);
                r25Var2.Q = false;
                r25Var2.invalidate();
                u02Var.b = b22;
                u02Var.c = null;
                u02Var.a.f(false, false);
                u02Var.invalidate();
            }
            sparseIntArray.put(this.N + i6, (int) u02Var.a.d());
            u02Var.a.setAdditionalWidth(E(i6 + this.N));
            u02Var.a(false);
            return;
        }
        v02 v02Var = (v02) view;
        v02Var.a.getClass();
        int i7 = this.d;
        Context context = this.c;
        if (i != i7) {
            if (i == this.r) {
                v02Var.a(17, md6.M0(2131742539, null), q25.S);
                v02Var.setTag(17);
            } else if (i == this.n) {
                v02Var.a(4, md6.M0(2131752164, null), q25.y);
                v02Var.setTag(4);
                if (Build.VERSION.SDK_INT < 33) {
                }
            } else if (i == this.I) {
                v02Var.a(6, md6.M0(2131752144, null), q25.I);
                v02Var.setTag(6);
            } else if (i == this.s) {
                v02Var.a(3, md6.M0(2131753905, null), q25.M);
                v02Var.setTag(3);
            } else if (i == this.w) {
                v02Var.a(9, md6.M0(2131746716, null), q25.N);
                v02Var.setTag(9);
            } else {
                if (i != this.y) {
                    if (i == this.H) {
                        v02Var.a(11, md6.M0(2131753895, null), q25.P);
                        v02Var.setTag(11);
                    } else if (i == this.x) {
                        v02Var.a(12, md6.M0(2131743458, null), q25.w);
                        v02Var.setTag(12);
                    } else if (i == this.J) {
                        v02Var.a(13, md6.M0(2131752132, null), q25.J);
                        v02Var.setTag(13);
                    } else if (i == this.L) {
                        v02Var.a(15, md6.M0(2131752150, null), q25.Q);
                        v02Var.setTag(15);
                    } else if (i == this.K) {
                        v02Var.a(14, md6.M0(2131752163, null), q25.K);
                        v02Var.setTag(14);
                    } else if (i == this.M) {
                        v02Var.a(16, md6.M0(2131753936, null), q25.R);
                        v02Var.setTag(16);
                        z = !rd7.w1(i2).q5();
                        z2 = false;
                        sparseIntArray.put(i, (int) v02Var.a.d());
                        v02Var.a.setAdditionalWidth(E(i));
                        v02Var.a.e(z2 ? "!" : null, z2, false);
                        v02Var.a.setPremiumBadge((z || yhf.h(i2).p()) ? false : true);
                        v02Var.b(false);
                    }
                    z2 = false;
                    z = true;
                    sparseIntArray.put(i, (int) v02Var.a.d());
                    v02Var.a.setAdditionalWidth(E(i));
                    v02Var.a.e(z2 ? "!" : null, z2, false);
                    v02Var.a.setPremiumBadge((z || yhf.h(i2).p()) ? false : true);
                    v02Var.b(false);
                }
                v02Var.a(5, md6.M0(2131753932, null), q25.f);
                v02Var.setTag(5);
            }
            z2 = false;
            z = false;
            sparseIntArray.put(i, (int) v02Var.a.d());
            v02Var.a.setAdditionalWidth(E(i));
            v02Var.a.e(z2 ? "!" : null, z2, false);
            v02Var.a.setPremiumBadge((z || yhf.h(i2).p()) ? false : true);
            v02Var.b(false);
        }
        v02Var.a(1, md6.M0(2131752162, null), q25.H);
        v02Var.setTag(1);
        z3 = Build.VERSION.SDK_INT < 33 ? false : false;
        z2 = !z3;
        z = false;
        sparseIntArray.put(i, (int) v02Var.a.d());
        v02Var.a.setAdditionalWidth(E(i));
        v02Var.a.e(z2 ? "!" : null, z2, false);
        v02Var.a.setPremiumBadge((z || yhf.h(i2).p()) ? false : true);
        v02Var.b(false);
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        f12 f12Var = this.T;
        View u02Var = i != 0 ? new u02(f12Var, context) : new v02(f12Var, context);
        u02Var.setImportantForAccessibility(1);
        u02Var.setFocusable(true);
        u02Var.setLayoutParams(new l89(-2, -1));
        return new k79(u02Var);
    }

    @Override // d89
    public final void y(z89 z89Var) {
    }
}
