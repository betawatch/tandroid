// default package

import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xd2 {
    public boolean A;
    public boolean A1;
    public float A2;
    public boolean B;
    public int[] B0;
    public int B1;
    public float B2;
    public boolean C;
    public boolean C0;
    public boolean C1;
    public int C2;
    public float D;
    public boolean D0;
    public boolean D1;
    public int D2;
    public float E;
    public boolean E1;
    public boolean E2;
    public int F;
    public boolean F0;
    public boolean F1;
    public StaticLayout F2;
    public boolean G;
    public boolean G0;
    public boolean G1;
    public boolean G2;
    public StaticLayout H;
    public boolean H0;
    public int H1;
    public int H2;
    public StaticLayout I;
    public ArrayList I0;
    public int I1;
    public int I2;
    public float J;
    public ArrayList J0;
    public boolean J1;
    public int J2;
    public float K;
    public int K0;
    public boolean K1;
    public float K2;
    public float L;
    public boolean L0;
    public boolean L2;
    public float M;
    public gs9 M0;
    public boolean M2;
    public int N;
    public gs9 N0;
    public boolean N2;
    public int O;
    public float O0;
    public boolean O1;
    public boolean O2;
    public int P;
    public qm P0;
    public int P1;
    public boolean P2;
    public int Q;
    public float Q0;
    public int Q1;
    public boolean Q2;
    public boolean R;
    public float R0;
    public boolean R2;
    public float S;
    public StaticLayout S0;
    public boolean S2;
    public boolean T;
    public qm T0;
    public float T1;
    public int T2;
    public StaticLayout U;
    public boolean U0;
    public float U1;
    public int U2;
    public boolean V;
    public StaticLayout V0;
    public float V1;
    public boolean V2;
    public StaticLayout W;
    public StaticLayout W0;
    public float W1;
    public int W2;
    public float X;
    public int X0;
    public boolean X1;
    public int X2;
    public int Y;
    public int Y0;
    public int Y1;
    public boolean Y2;
    public int Z;
    public int Z0;
    public int Z1;
    public boolean Z2;
    public final qd2 a;
    public int a0;
    public boolean a1;
    public boolean a2;
    public boolean a3;
    public float b;
    public boolean b0;
    public boolean b1;
    public boolean b3;
    public float c;
    public boolean c0;
    public i97 c1;
    public int c2;
    public boolean c3;
    public float d;
    public boolean d0;
    public i97 d1;
    public StaticLayout d2;
    public HashSet d3;
    public float e;
    public float e0;
    public boolean e1;
    public StaticLayout e2;
    public HashSet e3;
    public float f;
    public String f0;
    public boolean f1;
    public boolean f2;
    public boolean f3;
    public float g;
    public boolean g0;
    public int g1;
    public boolean g2;
    public boolean g3;
    public boolean h;
    public float h0;
    public int h1;
    public boolean h2;
    public boolean h3;
    public boolean i;
    public float i0;
    public boolean i1;
    public boolean i2;
    public boolean i3;
    public boolean j;
    public float j0;
    public int j1;
    public StaticLayout j2;
    public boolean j3;
    public boolean k;
    public float k0;
    public int k1;
    public boolean k2;
    public StaticLayout k3;
    public String l;
    public float l0;
    public boolean l1;
    public boolean l2;
    public StaticLayout l3;
    public float m;
    public float m0;
    public boolean m1;
    public boolean m2;
    public qm m3;
    public StaticLayout n;
    public float n0;
    public boolean n1;
    public float n2;
    public StaticLayout o;
    public float o0;
    public boolean o1;
    public float o2;
    public boolean p;
    public float p0;
    public float p1;
    public float p2;
    public boolean q;
    public float q0;
    public float q1;
    public int q2;
    public float r;
    public float r0;
    public float r1;
    public int r2;
    public float s;
    public float s0;
    public float s1;
    public boolean s2;
    public float t;
    public boolean t0;
    public boolean t1;
    public int t2;
    public float u;
    public int u1;
    public boolean u2;
    public boolean v;
    public boolean v1;
    public int v2;
    public int w;
    public boolean w0;
    public boolean w1;
    public int w2;
    public int x;
    public boolean x0;
    public boolean x1;
    public boolean x2;
    public int y;
    public boolean y0;
    public int y1;
    public boolean z;
    public boolean z0;
    public boolean z1;
    public final int[] u0 = new int[4];
    public float v0 = 1.0f;
    public float A0 = 1.0f;
    public final Rect E0 = new Rect();
    public float L1 = 1.0f;
    public final ArrayList M1 = new ArrayList();
    public final ArrayList N1 = new ArrayList();
    public float R1 = 0.0f;
    public float S1 = 1.0f;
    public int b2 = -1;
    public final StaticLayout[] y2 = new StaticLayout[2];
    public final StaticLayout[] z2 = new StaticLayout[2];

    public xd2(qd2 qd2Var) {
        this.a = qd2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:420:0x03c8, code lost:
    
        if (r3.equals(r5) != false) goto L226;
     */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x03b4, code lost:
    
        if (r6 == (r11 == null ? 0 : r11.c)) goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0187, code lost:
    
        if (android.text.TextUtils.equals(((nt9) r1).Z.url, ((nt9) r3).Z.url) != false) goto L95;
     */
    /* JADX WARN: Removed duplicated region for block: B:249:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0628  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0656  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0663  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0719  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0724  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x06c4  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        boolean z;
        boolean z2;
        float f;
        int i;
        int i2;
        int i3;
        sd2 sd2Var;
        HashSet hashSet;
        HashSet hashSet2;
        int size;
        boolean z3;
        k97 k97Var;
        int i4;
        k97 k97Var2;
        StaticLayout staticLayout;
        tk1 tk1Var;
        gs9 gs9Var;
        sm smVar;
        qd2 qd2Var = this.a;
        xb9 xb9Var = qd2Var.N;
        ArrayList arrayList = qd2Var.K5;
        if (!this.w0) {
            return false;
        }
        this.w1 = false;
        this.G0 = false;
        boolean z4 = this.F0;
        boolean z5 = qd2Var.a7;
        byte b = 1;
        if (z4 != z5) {
            this.G0 = true;
            z = true;
        } else {
            z = false;
        }
        this.H0 = false;
        k97 k97Var3 = qd2Var.S5;
        ArrayList arrayList2 = k97Var3.B2;
        ArrayList arrayList3 = this.J0;
        if (arrayList2 != arrayList3) {
            boolean z6 = k97Var3.v2 == this.K0 || z4 == z5;
            if (arrayList2 != null && arrayList3 != null && arrayList2.size() == this.J0.size()) {
                for (int i5 = 0; i5 < this.J0.size(); i5++) {
                    String charSequence = ((h97) qd2Var.S5.B2.get(i5)).e == null ? null : ((h97) qd2Var.S5.B2.get(i5)).e.getText().toString();
                    String charSequence2 = ((h97) this.J0.get(i5)).e == null ? null : ((h97) this.J0.get(i5)).e.getText().toString();
                    if (charSequence == null) {
                        if (charSequence2 != null) {
                        }
                        if (!charSequence.equals(charSequence2)) {
                            qm qmVar = qd2Var.Pa;
                            if (qmVar != null) {
                                StaticLayout staticLayout2 = ((h97) qd2Var.S5.B2.get(i5)).e;
                                StaticLayout staticLayout3 = ((h97) this.J0.get(i5)).e;
                                HashMap hashMap = qmVar.b;
                                if (staticLayout3 != null && (smVar = (sm) hashMap.remove(staticLayout3)) != null) {
                                    ArrayList arrayList4 = smVar.b;
                                    smVar.a = staticLayout2;
                                    for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                                        ((pm) arrayList4.get(i6)).c = staticLayout2;
                                    }
                                    hashMap.put(staticLayout2, smVar);
                                }
                            }
                        }
                    } else {
                        if (charSequence2 == null) {
                        }
                        if (!charSequence.equals(charSequence2)) {
                        }
                    }
                }
                if (z6) {
                    this.H0 = true;
                    ArrayList arrayList5 = this.J0;
                    this.I0 = arrayList5;
                    this.O0 = this.p2;
                    this.P0 = um.update(0, (View) qd2Var, this.P0, (ArrayList<h97>) arrayList5, true);
                    qd2Var.Pa = um.update(0, qd2Var, qd2Var.Pa, (ArrayList<h97>) qd2Var.S5.B2);
                    z = true;
                } else {
                    qd2Var.Pa = um.update(0, qd2Var, qd2Var.Pa, (ArrayList<h97>) qd2Var.S5.B2);
                }
            }
            z6 = false;
            if (z6) {
            }
        }
        gs9 gs9Var2 = qd2Var.S5.y2;
        if (gs9Var2 != null && (gs9Var2.s || gs9Var2.u)) {
            this.w1 = true;
            z = true;
        }
        this.L0 = false;
        if (gs9Var2 != this.N0) {
            nn7 nn7Var = qd2Var.Oc;
            boolean z7 = nn7Var != null && nn7Var.h;
            gs9 gs9Var3 = this.M0;
            if (gs9Var3 != null) {
                gs9Var3.f(qd2Var);
                this.M0 = null;
            }
            k97 k97Var4 = qd2Var.S5;
            if (z7) {
                gs9 gs9Var4 = k97Var4.y2;
                if (gs9Var4 != null && (gs9Var = this.N0) != null) {
                    gs9Var4.I(gs9Var);
                }
            } else {
                gs9 gs9Var5 = k97Var4.y2;
                if (gs9Var5 != null) {
                    gs9 gs9Var6 = this.N0;
                    ArrayList arrayList6 = gs9Var5.g;
                    if (gs9Var6 != null) {
                        ArrayList arrayList7 = gs9Var6.g;
                        if (arrayList6.size() == 1 && arrayList7.size() == 1) {
                            cr9 cr9Var = (cr9) arrayList6.get(0);
                            cr9 cr9Var2 = (cr9) arrayList7.get(0);
                            if (cr9Var instanceof nt9) {
                                if (cr9Var2 instanceof nt9) {
                                }
                            }
                        }
                    }
                }
                this.L0 = true;
                gs9 gs9Var7 = this.N0;
                this.M0 = gs9Var7;
                if (gs9Var7 != null) {
                    gs9Var7.b(qd2Var);
                }
            }
        }
        this.P2 = false;
        if (qd2Var.y9 != this.N2) {
            this.P2 = true;
            z = true;
        }
        this.Q2 = false;
        if (qd2Var.z9 != this.O2) {
            this.Q2 = true;
            z = true;
        }
        StaticLayout staticLayout4 = qd2Var.T7;
        if (staticLayout4 != this.F2) {
            CharSequence text = staticLayout4 != null ? staticLayout4.getText() : null;
            StaticLayout staticLayout5 = this.F2;
            if (!TextUtils.equals(text, staticLayout5 != null ? staticLayout5.getText() : null)) {
                this.R0 = this.Q0;
                StaticLayout staticLayout6 = this.F2;
                this.S0 = staticLayout6;
                this.K2 = this.J2;
                this.T0 = um.update(0, (View) qd2Var, false, this.T0, true, staticLayout6);
                z = true;
            }
        }
        boolean z8 = qd2Var.yb;
        if (z8 && !this.a1 && qd2Var.O9 != null) {
            String M0 = fg6.M0(2131751168, "EditedMessage");
            CharSequence text2 = qd2Var.O9.getText();
            int indexOf = text2.toString().indexOf(M0);
            if (indexOf >= 0) {
                if (indexOf == 0) {
                    TextPaint textPaint = svb.T2;
                    int M = ul.M(100.0f) + qd2Var.Q9;
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                    this.V0 = new StaticLayout(M0, textPaint, M, alignment, 1.0f, 0.0f, false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) M0);
                    spannableStringBuilder.append(text2.subSequence(M0.length(), text2.length()));
                    spannableStringBuilder.setSpan(new h03(b), 0, M0.length(), 0);
                    this.W0 = new StaticLayout(spannableStringBuilder, svb.T2, ul.M(100.0f) + qd2Var.Q9, alignment, 1.0f, 0.0f, false);
                    this.Z0 = qd2Var.P9 - this.Y0;
                } else {
                    this.Z0 = 0;
                    this.V0 = null;
                    this.W0 = this.j2;
                }
                this.U0 = true;
                this.X0 = this.Y0;
                this.h1 = this.g1;
                this.i1 = true;
                z = true;
            }
            qd2Var.O2 = null;
        } else if (!z8 && this.a1 && qd2Var.O9 != null) {
            this.W0 = this.j2;
            int i7 = qd2Var.P9;
            int i8 = this.Y0;
            this.Z0 = i7 - i8;
            this.U0 = true;
            this.X0 = i8;
            this.h1 = this.g1;
            this.i1 = true;
            z = true;
        }
        this.m1 = false;
        if (qd2Var.K6 != this.l1) {
            this.m1 = true;
            z = true;
        }
        this.t1 = false;
        if (qd2Var.w1 != this.v) {
            this.t1 = true;
            float f2 = this.d;
            this.p1 = f2;
            float f3 = this.e;
            this.q1 = f3;
            this.r1 = (f2 / 2.0f) + this.b;
            this.s1 = (f3 / 2.0f) + this.c;
            z = true;
        }
        this.v1 = false;
        int i9 = qd2Var.f0;
        int i10 = this.w;
        if (i9 != i10) {
            this.w1 = true;
            this.u1 = i10;
            this.v1 = true;
            z = true;
        }
        this.z1 = false;
        int i11 = qd2Var.V;
        int i12 = this.x;
        if (i11 != i12) {
            this.y1 = i12;
            this.z1 = true;
            z = true;
        }
        this.x1 = false;
        if ((qd2Var.S != null) != this.z) {
            this.x1 = true;
            z = true;
        }
        this.C1 = false;
        int i13 = qd2Var.d0;
        int i14 = this.y;
        if (i13 != i14) {
            this.B1 = i14;
            this.C1 = true;
            z = true;
        }
        this.A1 = false;
        if ((qd2Var.a0 != null) != this.A) {
            this.A1 = true;
            z = true;
        }
        this.M2 = false;
        if ((qd2Var.S5.D == 27 && (tk1Var = qd2Var.s) != null && tk1Var.d()) != this.L2) {
            this.M2 = true;
            z = true;
        }
        this.E1 = false;
        if (qd2Var.u1 != this.D1) {
            this.E1 = true;
            z = true;
        }
        this.G1 = false;
        if (qd2Var.v1 != this.F1) {
            this.G1 = true;
            z = true;
        }
        this.J1 = false;
        if (qd2Var.Q1) {
            int i15 = qd2Var.V1;
            int i16 = this.H1;
            if (i15 != i16) {
                this.J1 = true;
                this.I1 = i16;
                z = true;
            }
        }
        this.o1 = false;
        if (qd2Var.K4 != this.n1) {
            this.o1 = true;
            z = true;
        }
        k97 k97Var5 = qd2Var.S5;
        boolean z9 = k97Var5 != null ? k97Var5.M2 : false;
        i97 i97Var = qd2Var.o3;
        i97 i97Var2 = this.d1;
        if (i97Var != i97Var2) {
            String charSequence3 = i97Var2 == null ? null : i97Var2.a.toString();
            i97 i97Var3 = qd2Var.o3;
            String charSequence4 = i97Var3 == null ? null : i97Var3.a.toString();
            gd2 gd2Var = qd2Var.V2;
            if (gd2Var == null || !gd2Var.d()) {
                if (this.F0 != qd2Var.a7 || this.e1 != z9) {
                    i97 i97Var4 = qd2Var.o3;
                    int i17 = i97Var4 == null ? 0 : i97Var4.c;
                    i97 i97Var5 = this.d1;
                }
                if ((charSequence4 == null) == (charSequence3 == null)) {
                    if (charSequence3 != null) {
                    }
                }
                this.b1 = true;
                i97 i97Var6 = this.d1;
                this.c1 = i97Var6;
                this.P0 = um.update(0, qd2Var, (qm) null, (ArrayList<h97>) (i97Var6 == null ? null : i97Var6.f));
                qm qmVar2 = qd2Var.Pa;
                i97 i97Var7 = qd2Var.o3;
                qd2Var.Pa = um.update(0, qd2Var, qmVar2, (ArrayList<h97>) (i97Var7 == null ? null : i97Var7.f));
                if (this.F0 != qd2Var.a7 || this.e1 != z9) {
                    this.t0 = true;
                    this.r0 = this.f;
                    this.s0 = this.g;
                }
                z = true;
            }
            qd2Var.Q3();
            gd2 gd2Var2 = qd2Var.V2;
            if ((gd2Var2 == null || !gd2Var2.d()) && this.d1 != null) {
                float f4 = this.f;
                if (f4 != qd2Var.u3 || this.g != qd2Var.v3) {
                    this.t0 = true;
                    this.r0 = f4;
                    this.s0 = this.g;
                    z = true;
                }
            }
        } else if (i97Var != null && i97Var2 != null) {
            qd2Var.Q3();
            float f5 = this.f;
            if (f5 != qd2Var.u3 || this.g != qd2Var.v3) {
                this.t0 = true;
                this.r0 = f5;
                this.s0 = this.g;
                z = true;
            }
        }
        ArrayList arrayList8 = this.M1;
        if (!arrayList8.isEmpty() || !arrayList.isEmpty()) {
            if (arrayList8.size() != arrayList.size()) {
                this.E2 = true;
            }
            if (!this.E2) {
                for (int i18 = 0; i18 < arrayList.size(); i18++) {
                    zp0 zp0Var = (zp0) arrayList.get(i18);
                    zp0 zp0Var2 = (zp0) arrayList8.get(i18);
                    if (!zp0Var.b && !zp0Var2.b && (Math.abs(zp0Var.c - zp0Var2.c) > 0.01f || Math.abs(zp0Var.e - zp0Var2.e) > 0.01f || !TextUtils.equals(zp0Var.h.i(), zp0Var2.h.i()))) {
                        this.E2 = true;
                        break;
                    }
                }
            }
            if (this.E2) {
                this.N1.addAll(arrayList8);
            }
        }
        int i19 = this.Q1;
        if (i19 != qd2Var.M5) {
            this.P1 = i19;
            this.O1 = true;
        }
        byte b2 = qd2Var.L1;
        if (b2 == 5 || b2 == 3 || b2 == 1) {
            float f6 = qd2Var.M3;
            float f7 = this.T1;
            if (f6 != f7 || qd2Var.N3 != this.U1) {
                this.V1 = f7;
                this.W1 = this.U1;
                this.X1 = true;
                z = true;
            }
        }
        int i20 = qd2Var.W1;
        int i21 = this.Y1;
        if (i20 != i21) {
            this.Z1 = i21;
            this.a2 = true;
            z = true;
        }
        if (this.B != qd2Var.s6) {
            this.C = true;
            qd2Var.O2 = null;
            z2 = true;
            z = true;
        } else {
            z2 = false;
        }
        if ((this.H != null || qd2Var.va != null) && this.F != qd2Var.getRepliesCount()) {
            this.I = this.H;
            this.G = true;
            qd2Var.O2 = null;
            z2 = true;
            z = true;
        }
        if (this.d2 != null && this.c2 != qd2Var.getMessageObject().k.views) {
            this.e2 = this.d2;
            qd2Var.O2 = null;
            z2 = true;
            z = true;
        }
        if (qd2Var.p7 != null && this.N != qd2Var.getRepliesCount()) {
            StaticLayout staticLayout7 = this.U;
            if (staticLayout7 == null || TextUtils.equals(staticLayout7.getText(), qd2Var.p7.getText())) {
                this.W = null;
            } else {
                this.W = this.U;
            }
            this.Y = this.O;
            this.X = this.S;
            this.Z = this.P;
            this.a0 = this.Q;
            this.b0 = this.R;
            this.c0 = this.T;
            this.V = true;
            z = true;
        }
        if (!TextUtils.equals(this.f0, qd2Var.B5)) {
            this.d0 = true;
            this.e0 = qd2Var.v9;
            z = true;
        }
        if (this.f1 == qd2Var.V9) {
            this.K1 = true;
            this.e2 = null;
        } else {
            if (this.f2 == qd2Var.G3()) {
                if (z2 || (Math.abs(qd2Var.R9 - this.g1) > 1 && this.F0 == qd2Var.a7)) {
                    this.i1 = true;
                    this.X0 = this.Y0;
                    this.h1 = this.g1;
                    this.L = this.M;
                    this.J = this.K;
                    this.E = this.D;
                }
                if (this.h2 != qd2Var.F3()) {
                    this.i2 = true;
                }
                if (this.k != qd2Var.j3) {
                    this.j = true;
                }
                if (this.k2 != qd2Var.Ob) {
                    this.l2 = true;
                    z = true;
                }
                f = this.n2;
                if (f != qd2Var.t0) {
                    this.m2 = true;
                    this.o2 = f;
                    z = true;
                }
                i = this.q2;
                if (i != qd2Var.p0) {
                    this.s2 = true;
                    this.r2 = i;
                    z = true;
                }
                i2 = this.W2;
                if (i2 != qd2Var.P1) {
                    this.V2 = true;
                    this.X2 = i2;
                    z = true;
                }
                i3 = this.T2;
                sd2Var = qd2Var.r0;
                if (i3 != (sd2Var == null ? sd2Var.r : 0)) {
                    this.Y2 = true;
                    this.U2 = i3;
                    z = true;
                }
                if (this.Z2 != (qd2Var.getPrimaryMessageObject() == null && qd2Var.getPrimaryMessageObject().c3)) {
                    this.a3 = true;
                    z = true;
                }
                if (this.R2 != qd2Var.g2()) {
                    this.S2 = true;
                    z = true;
                }
                if (this.b3 != qd2Var.u8) {
                    this.c3 = true;
                    z = true;
                }
                hashSet = this.d3;
                k97 k97Var6 = qd2Var.S5;
                hashSet2 = k97Var6 != null ? k97Var6.K0 : null;
                if (hashSet != null) {
                    if (hashSet2 != null) {
                        size = 0;
                    }
                    z3 = this.g3;
                    k97Var = qd2Var.S5;
                    if (z3 != (k97Var == null && k97Var.L0)) {
                        this.i3 = true;
                        this.h3 = z3;
                        z = true;
                    }
                    if (k97Var != null || this.x2 == k97Var.o5()) {
                        i4 = this.I2;
                        if (i4 != qd2Var.jb) {
                            this.G2 = true;
                            this.H2 = i4;
                        }
                        qd2Var.W3();
                        if (xb9Var.a()) {
                            z = true;
                        }
                        if (qd2Var.S5.h4()) {
                            float M2 = qd2Var.g7 - ul.M(28 - (qd2Var.J ? 2 : 0));
                            if (!xb9Var.p) {
                                M2 -= xb9Var.n;
                            }
                            float f8 = this.r;
                            if (M2 != f8) {
                                this.q = true;
                                this.s = f8;
                                z = true;
                            }
                        }
                        if (qd2Var.S7 != null) {
                            float f9 = qd2Var.W7;
                            float f10 = this.t;
                            if (f9 != f10 && f10 != 0.0f) {
                                this.u = f10;
                                z = true;
                            }
                        }
                        k97Var2 = qd2Var.S5;
                        if ((k97Var2 == null && k97Var2.L2) != this.j3 || qd2Var.n2 == null || (staticLayout = this.k3) == null) {
                            return z;
                        }
                        this.l3 = staticLayout;
                        this.m3 = um.update(0, (View) qd2Var, false, this.m3, staticLayout);
                        return true;
                    }
                    this.u2 = true;
                    StaticLayout[] staticLayoutArr = this.y2;
                    StaticLayout staticLayout8 = staticLayoutArr[0];
                    StaticLayout[] staticLayoutArr2 = this.z2;
                    staticLayoutArr2[0] = staticLayout8;
                    staticLayoutArr2[1] = staticLayoutArr[1];
                    this.A2 = this.B2;
                    this.v2 = this.w2;
                    this.C2 = this.D2;
                    z = true;
                    qd2Var.W3();
                    if (xb9Var.a()) {
                    }
                    if (qd2Var.S5.h4()) {
                    }
                    if (qd2Var.S7 != null) {
                    }
                    k97Var2 = qd2Var.S5;
                    if ((k97Var2 == null && k97Var2.L2) != this.j3) {
                    }
                    return z;
                }
                size = hashSet.size();
                if (size == (hashSet2 != null ? 0 : hashSet2.size()) || hashSet == null || !hashSet.equals(hashSet2)) {
                    this.f3 = true;
                    this.e3 = this.d3;
                    z = true;
                }
                z3 = this.g3;
                k97Var = qd2Var.S5;
                if (z3 != (k97Var == null && k97Var.L0)) {
                }
                if (k97Var != null) {
                }
                i4 = this.I2;
                if (i4 != qd2Var.jb) {
                }
                qd2Var.W3();
                if (xb9Var.a()) {
                }
                if (qd2Var.S5.h4()) {
                }
                if (qd2Var.S7 != null) {
                }
                k97Var2 = qd2Var.S5;
                if ((k97Var2 == null && k97Var2.L2) != this.j3) {
                }
                return z;
            }
            this.U0 = false;
            this.g2 = true;
            this.h1 = this.g1;
            this.W0 = this.j2;
            this.X0 = this.Y0;
        }
        z = true;
        if (this.h2 != qd2Var.F3()) {
        }
        if (this.k != qd2Var.j3) {
        }
        if (this.k2 != qd2Var.Ob) {
        }
        f = this.n2;
        if (f != qd2Var.t0) {
        }
        i = this.q2;
        if (i != qd2Var.p0) {
        }
        i2 = this.W2;
        if (i2 != qd2Var.P1) {
        }
        i3 = this.T2;
        sd2Var = qd2Var.r0;
        if (i3 != (sd2Var == null ? sd2Var.r : 0)) {
        }
        if (this.Z2 != (qd2Var.getPrimaryMessageObject() == null && qd2Var.getPrimaryMessageObject().c3)) {
        }
        if (this.R2 != qd2Var.g2()) {
        }
        if (this.b3 != qd2Var.u8) {
        }
        hashSet = this.d3;
        k97 k97Var62 = qd2Var.S5;
        if (k97Var62 != null) {
        }
        if (hashSet != null) {
        }
        if (size == (hashSet2 != null ? 0 : hashSet2.size())) {
        }
        this.f3 = true;
        this.e3 = this.d3;
        z = true;
        z3 = this.g3;
        k97Var = qd2Var.S5;
        if (z3 != (k97Var == null && k97Var.L0)) {
        }
        if (k97Var != null) {
        }
        i4 = this.I2;
        if (i4 != qd2Var.jb) {
        }
        qd2Var.W3();
        if (xb9Var.a()) {
        }
        if (qd2Var.S5.h4()) {
        }
        if (qd2Var.S7 != null) {
        }
        k97Var2 = qd2Var.S5;
        if ((k97Var2 == null && k97Var2.L2) != this.j3) {
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b() {
        boolean z;
        int i;
        boolean z2;
        k97 k97Var;
        qd2 qd2Var = this.a;
        boolean P3 = qd2Var.S5.P3();
        k97 k97Var2 = qd2Var.S5;
        boolean z3 = true;
        if (!P3) {
            if (!k97Var2.o4() && !qd2Var.S5.Z2()) {
                z3 = false;
            }
            return (z3 ? 4 : 0) | (qd2Var.S5.n4() ? 8 : 0);
        }
        if (!k97Var2.o4() && !qd2Var.S5.Z2()) {
            if (qd2Var.S5.n4()) {
                z2 = true;
                i = 0;
                z = false;
                z3 = false;
            } else if (qd2Var.S5.q4()) {
                k97 k97Var3 = qd2Var.S5;
                i = (k97Var3.r1 || k97Var3.F4()) ? 0 : 1;
                z = false;
                z2 = false;
            } else {
                i = 0;
                z = false;
                z3 = false;
            }
            k97Var = qd2Var.S5;
            if (!k97Var.w1 || k97.b4(k97Var.k)) {
                i = 0;
                z = false;
                z3 = false;
            }
            return i | (!z3 ? 2 : 0) | (z ? 4 : 0) | (z2 ? 8 : 0);
        }
        z = true;
        i = 0;
        z3 = false;
        z2 = z3;
        k97Var = qd2Var.S5;
        if (!k97Var.w1) {
        }
        i = 0;
        z = false;
        z3 = false;
        return i | (!z3 ? 2 : 0) | (z ? 4 : 0) | (z2 ? 8 : 0);
    }

    public final void c() {
        tk1 tk1Var;
        this.w0 = true;
        qd2 qd2Var = this.a;
        ArrayList arrayList = qd2Var.K5;
        am amVar = qd2Var.T0;
        this.b = amVar.L0;
        this.c = amVar.M0;
        this.d = amVar.N0;
        this.e = amVar.O0;
        System.arraycopy(amVar.X0, 0, this.u0, 0, 4);
        j87 j87Var = qd2Var.N6;
        if (j87Var != null) {
            this.E0.set(j87Var.getBounds());
        }
        this.F0 = qd2Var.a7;
        k97 k97Var = qd2Var.S5;
        this.J0 = k97Var != null ? k97Var.B2 : null;
        this.K0 = k97Var != null ? k97Var.v2 : 0;
        this.a1 = qd2Var.yb;
        this.N0 = k97Var != null ? k97Var.y2 : null;
        this.f = qd2Var.u3;
        this.g = qd2Var.v3;
        this.d1 = qd2Var.o3;
        this.e1 = k97Var != null ? k97Var.M2 : false;
        ArrayList arrayList2 = this.M1;
        arrayList2.clear();
        if (!arrayList.isEmpty()) {
            arrayList2.addAll(arrayList);
        }
        this.v = qd2Var.w1;
        this.w = qd2Var.f0;
        this.x = qd2Var.V;
        this.y = qd2Var.d0;
        this.z = qd2Var.S != null;
        this.A = qd2Var.a0 != null;
        this.H1 = qd2Var.V1;
        this.D1 = qd2Var.u1;
        this.F1 = qd2Var.v1;
        k97 k97Var2 = qd2Var.S5;
        this.L2 = k97Var2 != null && k97Var2.D == 27 && (tk1Var = qd2Var.s) != null && tk1Var.d();
        if (qd2Var.p7 != null) {
            this.N = qd2Var.getRepliesCount();
            this.O = qd2Var.x7;
            this.U = qd2Var.p7;
            this.P = qd2Var.s7;
            this.Q = qd2Var.t7;
            this.R = qd2Var.u7;
            this.S = qd2Var.w7;
            this.T = qd2Var.r7;
        }
        this.F = qd2Var.getRepliesCount();
        this.c2 = qd2Var.getMessageObject().k.views;
        this.H = qd2Var.va;
        this.d2 = qd2Var.sa;
        this.B = qd2Var.s6;
        this.f0 = qd2Var.B5;
        this.l1 = qd2Var.K6;
        this.n1 = qd2Var.K4;
        this.T1 = qd2Var.M3;
        this.U1 = qd2Var.N3;
        this.Y1 = qd2Var.W1;
        this.f1 = !qd2Var.V9;
        this.g1 = qd2Var.R9;
        this.j2 = qd2Var.O9;
        this.Y0 = qd2Var.P9;
        this.f2 = qd2Var.G3();
        this.t2 = qd2Var.getTopMediaOffset();
        this.h2 = qd2Var.F3();
        this.k = qd2Var.j3;
        this.k2 = qd2Var.Ob;
        this.n2 = qd2Var.t0;
        this.q2 = qd2Var.p0;
        this.Q1 = qd2Var.M5;
        StaticLayout[] staticLayoutArr = qd2Var.F9;
        StaticLayout staticLayout = staticLayoutArr[0];
        StaticLayout[] staticLayoutArr2 = this.y2;
        staticLayoutArr2[0] = staticLayout;
        staticLayoutArr2[1] = staticLayoutArr[1];
        k97 k97Var3 = qd2Var.S5;
        this.x2 = k97Var3 != null && k97Var3.o5();
        this.B2 = qd2Var.I9;
        int i = qd2Var.jb;
        this.w2 = i;
        this.I2 = i;
        this.D2 = qd2Var.G9;
        this.j1 = qd2Var.getCurrentBackgroundLeft();
        j87 j87Var2 = qd2Var.N6;
        if (j87Var2 != null) {
            this.k1 = j87Var2.getBounds().right;
        }
        k97 k97Var4 = qd2Var.S5;
        this.p2 = k97Var4 != null ? k97Var4.x2 : 0.0f;
        this.Q0 = qd2Var.c8;
        this.F2 = qd2Var.T7;
        this.J2 = qd2Var.d8;
        qd2Var.N.q();
        if (qd2Var.S7 != null) {
            this.t = qd2Var.X7;
        } else {
            this.t = 0.0f;
        }
        this.N2 = qd2Var.y9;
        this.O2 = qd2Var.z9;
        sd2 sd2Var = qd2Var.r0;
        this.T2 = sd2Var != null ? sd2Var.r : 0;
        this.Z2 = qd2Var.getPrimaryMessageObject() != null && qd2Var.getPrimaryMessageObject().c3;
        this.R2 = qd2Var.g2();
        this.W2 = qd2Var.P1;
        this.b3 = qd2Var.u8;
        this.d3 = qd2Var.getPrimaryMessageObject() != null ? qd2Var.getPrimaryMessageObject().K0 : null;
        k97 k97Var5 = qd2Var.S5;
        this.g3 = k97Var5 != null && k97Var5.L0;
        this.j3 = k97Var5 != null && k97Var5.L2;
        this.k3 = qd2Var.n2;
    }

    public final void d() {
        qd2 qd2Var = this.a;
        StaticLayout[] staticLayoutArr = qd2Var.F9;
        StaticLayout staticLayout = staticLayoutArr[0];
        StaticLayout[] staticLayoutArr2 = this.y2;
        staticLayoutArr2[0] = staticLayout;
        staticLayoutArr2[1] = staticLayoutArr[1];
        this.x2 = qd2Var.S5.o5();
        this.B2 = qd2Var.I9;
        int i = qd2Var.jb;
        this.w2 = i;
        this.I2 = i;
        this.D2 = qd2Var.G9;
    }

    public final void e() {
        qd2 qd2Var = this.a;
        am amVar = qd2Var.T0;
        this.h = false;
        this.C = false;
        this.x0 = false;
        this.h0 = 0.0f;
        this.i0 = 0.0f;
        this.j0 = 0.0f;
        this.k0 = 0.0f;
        this.l0 = 0.0f;
        this.m0 = 0.0f;
        if (this.g0) {
            float f = this.p0;
            if (f != 0.0f) {
                float f2 = this.q0;
                if (f2 != 0.0f) {
                    amVar.i0(this.n0, this.o0, f, f2);
                }
            }
        }
        if (this.C0) {
            amVar.s0(this.B0);
        }
        this.n0 = 0.0f;
        this.o0 = 0.0f;
        this.p0 = 0.0f;
        this.q0 = 0.0f;
        this.g0 = false;
        this.A0 = 1.0f;
        this.v0 = 1.0f;
        this.C0 = false;
        this.L1 = 1.0f;
        this.R1 = 0.0f;
        this.S1 = 1.0f;
        this.H0 = false;
        this.L0 = false;
        this.G0 = false;
        this.P2 = false;
        this.Q2 = false;
        this.I0 = null;
        gs9 gs9Var = this.M0;
        if (gs9Var != null) {
            gs9Var.f(qd2Var);
        }
        this.M0 = null;
        this.V0 = null;
        this.W0 = null;
        this.U0 = false;
        this.b1 = false;
        this.D0 = false;
        this.c1 = null;
        um.release(qd2Var, this.P0);
        this.P0 = null;
        this.t0 = false;
        this.K1 = false;
        this.N1.clear();
        this.X1 = false;
        this.E2 = false;
        this.O1 = false;
        this.a2 = false;
        this.S0 = null;
        this.G = false;
        this.I = null;
        this.V = false;
        this.W = null;
        this.e2 = null;
        this.g2 = false;
        this.i2 = false;
        this.i1 = false;
        this.m1 = false;
        this.d0 = false;
        this.t1 = false;
        this.v1 = false;
        this.z1 = false;
        this.x1 = false;
        this.A1 = false;
        this.C1 = false;
        this.w1 = false;
        this.E1 = false;
        this.G1 = false;
        this.M2 = false;
        this.K1 = false;
        this.j = false;
        this.l2 = false;
        this.m2 = false;
        this.s2 = false;
        this.Y2 = false;
        this.a3 = false;
        this.f3 = false;
        this.i3 = false;
        this.S2 = false;
        this.c3 = false;
        this.u2 = false;
        this.G2 = false;
        StaticLayout[] staticLayoutArr = this.z2;
        staticLayoutArr[0] = null;
        staticLayoutArr[1] = null;
        this.q = false;
        xb9 xb9Var = qd2Var.N;
        ArrayList arrayList = xb9Var.s;
        ArrayList arrayList2 = xb9Var.t;
        for (int i = 0; i < arrayList2.size(); i++) {
            ((ub9) arrayList2.get(i)).b();
        }
        arrayList2.clear();
        xb9Var.i = false;
        xb9Var.j = false;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((ub9) arrayList.get(i2)).b = (byte) 0;
        }
        this.l3 = null;
        um.release(qd2Var, this.m3);
    }

    public final void f() {
        float max = Math.max(0.0f, Math.min(1.0f, this.L1));
        this.R1 = (float) Math.pow(1.0f - max, 0.5d);
        this.S1 = (float) Math.pow(max, 0.5d);
    }
}
