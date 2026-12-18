// default package

import android.content.Context;
import android.os.Build;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class w32 extends an9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public t32 P;
    public int Q;
    public int R;
    public int S;
    public final /* synthetic */ d42 T;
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

    public w32(d42 d42Var, Context context) {
        this.T = d42Var;
        this.c = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return false;
    }

    public final int E(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.S)) {
            return this.Q;
        }
        return this.Q + (i == i2 + (-1) ? this.R : 0);
    }

    @Override // gn9
    public final int b() {
        int i = this.N;
        d42 d42Var = this.T;
        return (d42Var.O2 == null && (d42Var.n1 instanceof zw1) && !d42Var.L0) ? l47.d0(d42Var.Q2).n1.size() + i : i;
    }

    @Override // gn9
    public final int d(int i) {
        if (i < this.N) {
            return (i < this.e || i >= this.f) ? 0 : 1;
        }
        return 1;
    }

    @Override // gn9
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
        d42 d42Var = this.T;
        if (d42Var.L0) {
            this.N = 1;
            this.d = 0;
            int i2 = d42Var.M0;
            if (i2 == 0 || dfe.a(i2, 16)) {
                int i3 = this.N;
                this.N = i3 + 1;
                this.n = i3;
            }
            int i4 = this.T.M0;
            if (i4 == 0 || dfe.a(i4, TLObject.FLAG_13)) {
                int i5 = this.N;
                this.N = i5 + 1;
                this.J = i5;
            }
            int i6 = this.T.M0;
            if (i6 == 0 || dfe.a(i6, TLObject.FLAG_14)) {
                int i7 = this.N;
                this.N = i7 + 1;
                this.K = i7;
            }
            int i8 = this.T.M0;
            if (i8 == 0 || dfe.a(i8, 8)) {
                int i9 = this.N;
                this.N = i9 + 1;
                this.s = i9;
            }
            int i10 = this.T.M0;
            if (i10 == 0 || dfe.a(i10, 64)) {
                int i11 = this.N;
                this.N = i11 + 1;
                this.I = i11;
            }
            int i12 = this.T.M0;
            if (i12 == 0 || dfe.a(i12, 32768)) {
                int i13 = this.N;
                this.N = i13 + 1;
                this.L = i13;
            }
        } else {
            e eVar = d42Var.n1;
            if (!(eVar instanceof zw1)) {
                this.d = 0;
                this.N = 2;
                this.n = 1;
                if (d42Var.a1) {
                    this.N = 3;
                    this.s = 2;
                }
            } else if (d42Var.O2 != null) {
                int i14 = d42Var.N2;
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
                TLRPC.User j = ((zw1) eVar).j();
                e eVar2 = this.T.n1;
                TLRPC.Chat chat = eVar2 instanceof zw1 ? ((zw1) eVar2).e : null;
                boolean z = j != null && ((zw1) eVar2).getMessagesController().M1(j.id) > 0;
                int i16 = this.N;
                this.d = i16;
                this.N = i16 + 2;
                this.n = i16 + 1;
                if (ep7.s1(this.T.Q2).q4.x0.f && ((zw1) this.T.n1).j4 == 0 && d42.y0(j)) {
                    int i17 = this.N;
                    this.N = i17 + 1;
                    this.r = i17;
                }
                d42 d42Var2 = this.T;
                if (d42Var2.X2) {
                    int i18 = this.N;
                    this.N = i18 + 1;
                    this.I = i18;
                    ep7.s1(d42Var2.Q2);
                    boolean z2 = g31.a;
                    int i19 = this.N;
                    this.N = i19 + 1;
                    this.M = i19;
                }
                d42 d42Var3 = this.T;
                if (d42Var3.V2) {
                    int i20 = this.N;
                    this.N = i20 + 1;
                    this.w = i20;
                }
                if (d42Var3.X2) {
                    int i21 = this.N;
                    this.N = i21 + 1;
                    this.y = i21;
                }
                int i22 = this.N;
                int i23 = i22 + 1;
                this.N = i23;
                this.s = i22;
                if (d42Var3.W2) {
                    this.N = i22 + 2;
                    this.x = i23;
                }
                e eVar3 = d42Var3.n1;
                if ((eVar3 instanceof zw1) && ((zw1) eVar3).j4 == 0 && j != null && !z && !j.bot && !bh9.f(d42Var3.Q2).b.isEmpty()) {
                    int i24 = this.N;
                    this.N = i24 + 1;
                    this.H = i24;
                }
                d42 d42Var4 = this.T;
                if ((d42Var4.S2 || d42Var4.T2) && !z && (chat == null || !dg2.p0(chat))) {
                    e eVar4 = this.T.n1;
                    if ((eVar4 instanceof zw1) && !((zw1) eVar4).a8() && !((zw1) this.T.n1).B()) {
                        zw1 zw1Var = (zw1) this.T.n1;
                        if (zw1Var.j4 != 5) {
                            this.e = this.N;
                            this.h.clear();
                            ArrayList<TLRPC.TL_attachMenuBot> arrayList = l47.d0(this.T.Q2).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i);
                                i++;
                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                if (tL_attachMenuBot2.show_in_attach_menu) {
                                    TLObject tLObject = zw1Var.e;
                                    if (tLObject == null) {
                                        tLObject = zw1Var.j();
                                    }
                                    if (l47.v(tL_attachMenuBot2, tLObject)) {
                                        this.h.add(tL_attachMenuBot2);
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
    
        if (ud.b(r13, android.os.Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE") == 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0277, code lost:
    
        if (ud.b(r13, "android.permission.READ_CONTACTS") == 0) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x034c  */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        int i2 = this.T.Q2;
        int i3 = co9Var.f;
        View view = co9Var.a;
        SparseIntArray sparseIntArray = this.O;
        if (i3 != 0) {
            if (i3 != 1) {
                return;
            }
            s32 s32Var = (s32) view;
            s32Var.a.getClass();
            int i4 = this.e;
            if (i >= i4 && i < this.f) {
                int i5 = i - i4;
                s32Var.setTag(Integer.valueOf(i5));
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.h.get(i5);
                TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(tL_attachMenuBot.bot_id));
                if (X1 != null) {
                    fa5 fa5Var = s32Var.a;
                    fa5Var.getClass();
                    fa5Var.H = null;
                    fa5Var.I = tL_attachMenuBot;
                    fa5Var.S = 0;
                    fa5Var.T = 0L;
                    fa5Var.a.setText(tL_attachMenuBot.short_name);
                    fa5Var.c.setRoundRadius(0);
                    fa5Var.c.u(cm.M(24.0f), cm.M(24.0f));
                    fa5Var.c.setLayoutParams(zdf.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    fa5Var.Q = true;
                    fa5Var.b(false);
                    fa5Var.a();
                    fa5Var.invalidate();
                    s32Var.b = X1;
                    s32Var.c = tL_attachMenuBot;
                    s32Var.a.f(false, false);
                    s32Var.invalidate();
                }
                sparseIntArray.put(this.e + i5, (int) s32Var.a.d());
                s32Var.a.setAdditionalWidth(E(i5 + this.e));
                s32Var.a(false);
                return;
            }
            int i6 = i - this.N;
            s32Var.setTag(Integer.valueOf(i6));
            TLRPC.User X12 = ep7.s1(i2).X1(Long.valueOf(((TLRPC.TL_topPeer) l47.d0(i2).n1.get(i6)).peer.user_id));
            if (X12 != null) {
                fa5 fa5Var2 = s32Var.a;
                fa5Var2.H = null;
                fa5Var2.I = null;
                fa5Var2.S = 0;
                fa5Var2.T = 0L;
                fa5Var2.a.setText(gz2.m(0, X12.first_name, X12.last_name));
                ld0 ld0Var = fa5Var2.e0;
                if (ld0Var == null) {
                    ld0Var = new ld0((f6c) null);
                    fa5Var2.e0 = ld0Var;
                }
                ld0Var.q(X12);
                fa5Var2.c.g(X12, fa5Var2.e0);
                fa5Var2.c.u(-1, -1);
                fa5Var2.c.setRoundRadius(cm.M(11.33f));
                fa5Var2.c.setLayoutParams(zdf.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
                fa5Var2.c.setColorFilter(null);
                fa5Var2.Q = false;
                fa5Var2.invalidate();
                s32Var.b = X12;
                s32Var.c = null;
                s32Var.a.f(false, false);
                s32Var.invalidate();
            }
            sparseIntArray.put(this.N + i6, (int) s32Var.a.d());
            s32Var.a.setAdditionalWidth(E(i6 + this.N));
            s32Var.a(false);
            return;
        }
        t32 t32Var = (t32) view;
        t32Var.a.getClass();
        int i7 = this.d;
        Context context = this.c;
        if (i != i7) {
            if (i == this.r) {
                t32Var.a(17, on6.M0(2131742711, null), ea5.S);
                t32Var.setTag(17);
            } else if (i == this.n) {
                t32Var.a(4, on6.M0(2131752199, null), ea5.y);
                t32Var.setTag(4);
                if (Build.VERSION.SDK_INT < 33) {
                }
            } else if (i == this.I) {
                t32Var.a(6, on6.M0(2131752179, null), ea5.I);
                t32Var.setTag(6);
            } else if (i == this.s) {
                t32Var.a(3, on6.M0(2131753937, null), ea5.M);
                t32Var.setTag(3);
            } else if (i == this.w) {
                t32Var.a(9, on6.M0(2131746791, null), ea5.N);
                t32Var.setTag(9);
            } else {
                if (i != this.y) {
                    if (i == this.H) {
                        t32Var.a(11, on6.M0(2131753927, null), ea5.P);
                        t32Var.setTag(11);
                    } else if (i == this.x) {
                        t32Var.a(12, on6.M0(2131743629, null), ea5.w);
                        t32Var.setTag(12);
                    } else if (i == this.J) {
                        t32Var.a(13, on6.M0(2131752168, null), ea5.J);
                        t32Var.setTag(13);
                    } else if (i == this.L) {
                        t32Var.a(15, on6.M0(2131752185, null), ea5.Q);
                        t32Var.setTag(15);
                    } else if (i == this.K) {
                        t32Var.a(14, on6.M0(2131752198, null), ea5.K);
                        t32Var.setTag(14);
                    } else if (i == this.M) {
                        t32Var.a(16, on6.M0(2131753968, null), ea5.R);
                        t32Var.setTag(16);
                        z = !ep7.s1(i2).m5();
                        z2 = false;
                        sparseIntArray.put(i, (int) t32Var.a.d());
                        t32Var.a.setAdditionalWidth(E(i));
                        t32Var.a.e(z2 ? "!" : null, z2, false);
                        t32Var.a.setPremiumBadge((z || ztc.h(i2).p()) ? false : true);
                        t32Var.b(false);
                    }
                    z2 = false;
                    z = true;
                    sparseIntArray.put(i, (int) t32Var.a.d());
                    t32Var.a.setAdditionalWidth(E(i));
                    t32Var.a.e(z2 ? "!" : null, z2, false);
                    t32Var.a.setPremiumBadge((z || ztc.h(i2).p()) ? false : true);
                    t32Var.b(false);
                }
                t32Var.a(5, on6.M0(2131753964, null), ea5.f);
                t32Var.setTag(5);
            }
            z2 = false;
            z = false;
            sparseIntArray.put(i, (int) t32Var.a.d());
            t32Var.a.setAdditionalWidth(E(i));
            t32Var.a.e(z2 ? "!" : null, z2, false);
            t32Var.a.setPremiumBadge((z || ztc.h(i2).p()) ? false : true);
            t32Var.b(false);
        }
        t32Var.a(1, on6.M0(2131752197, null), ea5.H);
        t32Var.setTag(1);
        z3 = Build.VERSION.SDK_INT < 33 ? false : false;
        z2 = !z3;
        z = false;
        sparseIntArray.put(i, (int) t32Var.a.d());
        t32Var.a.setAdditionalWidth(E(i));
        t32Var.a.e(z2 ? "!" : null, z2, false);
        t32Var.a.setPremiumBadge((z || ztc.h(i2).p()) ? false : true);
        t32Var.b(false);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        d42 d42Var = this.T;
        View s32Var = i != 0 ? new s32(d42Var, context) : new t32(d42Var, context);
        s32Var.setImportantForAccessibility(1);
        s32Var.setFocusable(true);
        s32Var.setLayoutParams(new on9(-2, -1));
        return new lm9(s32Var);
    }

    @Override // gn9
    public final void y(co9 co9Var) {
    }
}
