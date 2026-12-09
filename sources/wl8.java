// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wl8 implements h31, im0, q45, mpc, dn9, hq9, xn9, oa4, xnc, o3a, q6a, bt5, OnCompleteListener, sy4, g9 {
    public final /* synthetic */ byte a;
    public Object b;

    public wl8(byte b) {
        this.a = b;
        switch (b) {
            case 16:
                this.b = new HashSet();
                break;
            default:
                this.b = new xu9((byte) 22);
                break;
        }
    }

    @Override // oa4
    public final void A() {
        ((oa4) this.b).A();
    }

    @Override // mpc
    public final int B() {
        tf9 tf9Var = (tf9) this.b;
        return tf9Var.n - tf9Var.B();
    }

    @Override // h31
    public final void C(i31 i31Var, s21 s21Var, t21 t21Var, dx dxVar) {
        ((xl8) this.b).g(false, s21Var, t21Var, dxVar);
    }

    @Override // im0
    public final int C0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        wm0 wm0Var = profileActivity.a6;
        return vo2.f(profileActivity.m2(), 352321535, wm0Var.a(wm0Var.d));
    }

    @Override // hq9
    public final wz5 D(View view) {
        return wz5.K((so9) this.b, view);
    }

    @Override // o3a
    public final boolean D1(int i) {
        return i == ((kma) this.b).r;
    }

    @Override // xn9
    public final boolean E(yn9 yn9Var) {
        return false;
    }

    @Override // o3a
    public final wn6 E0() {
        return null;
    }

    @Override // im0
    public final int E1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        wm0 wm0Var = profileActivity.a6;
        return nwb.r1(profileActivity.m2(), wm0Var.a(wm0Var.b));
    }

    @Override // hq9
    public final void F() {
        so9 so9Var = (so9) this.b;
        so9Var.E0();
        lk3 lk3Var = so9Var.z0;
        if (lk3Var == null) {
            return;
        }
        lk3Var.setLocked(so9Var.j0());
    }

    @Override // dn9
    public final pub F0() {
        switch (this.a) {
            case 9:
                dq9 dq9Var = ((um9) this.b).P;
                if (dq9Var != null) {
                    return dq9Var.a.getTextSelectionHelper();
                }
                return null;
            default:
                cq9 cq9Var = ((gr9) this.b).O;
                if (cq9Var != null) {
                    return cq9Var.a.getTextSelectionHelper();
                }
                return null;
        }
    }

    @Override // im0
    public final float G0() {
        return -1.0f;
    }

    @Override // hq9
    public final void H(gq9 gq9Var, View view) {
        so9 so9Var = (so9) this.b;
        wz5 K = wz5.K(so9Var, view);
        K.h0 = true;
        so9Var.y0 = wq9.c(K, so9Var, so9Var.getParentActivity(), so9Var.getResourceProvider(), gq9Var, false);
    }

    @Override // mpc
    public final View I(int i) {
        return ((tf9) this.b).q(i);
    }

    @Override // im0
    public final float I0() {
        return -1.0f;
    }

    @Override // q45
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        s09 s09Var = (s09) this.b;
        RectF rectF = s09Var.q;
        r45 r45Var = s09Var.h;
        if (s09Var.b == null) {
            return;
        }
        r45Var.b.set(s09Var.f);
        rectF.set(f, f2, f3, f4);
        r45Var.a(0.0f, 0.0f, 1.0f, canvas, rectF);
    }

    @Override // xn9
    public final void L(CharSequence charSequence) {
        rp9 rp9Var = ((rt9) this.b).F;
        if (rp9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        rp9Var.a.B4(charSequence.toString());
    }

    @Override // dn9
    public final void L0(CharSequence charSequence) {
        switch (this.a) {
            case 9:
                dq9 dq9Var = ((um9) this.b).P;
                if (dq9Var != null && charSequence != null && charSequence.length() > 0) {
                    dq9Var.a.B4(charSequence.toString());
                    break;
                }
                break;
            default:
                cq9 cq9Var = ((gr9) this.b).O;
                if (cq9Var != null && charSequence != null && charSequence.length() > 0) {
                    cq9Var.a.B4(charSequence.toString());
                    break;
                }
                break;
        }
    }

    @Override // mpc
    public final int M(View view) {
        return tf9.v(view) + ((ViewGroup.MarginLayoutParams) ((uf9) view.getLayoutParams())).bottomMargin;
    }

    public final void N(mh9 mh9Var) {
        for (int i = 0; i < mh9Var.d; i++) {
            ((HashSet) this.b).add(new hha(((Integer) mh9Var.get(i)).intValue()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x05c2 A[Catch: ti2 | vr4 -> 0x0653, TryCatch #1 {ti2 | vr4 -> 0x0653, blocks: (B:287:0x05a8, B:288:0x05be, B:290:0x05c2, B:291:0x05c5, B:293:0x05c9, B:295:0x05d3, B:297:0x05d9, B:302:0x05de), top: B:286:0x05a8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xo3 O(jj2 jj2Var) {
        fl4 fl4Var;
        fl4 fl4Var2;
        fl4 fl4Var3;
        float f;
        float f2;
        fk fkVar;
        float f3;
        float f4;
        float f5;
        byte b;
        gm9[] gm9VarArr;
        ti2 ti2Var;
        al0 al0Var;
        int i;
        ec3 ec3Var;
        int i2;
        edf edfVar;
        xo3 xo3Var;
        ArrayList arrayList;
        String str;
        int i3;
        boolean z;
        double d;
        double abs;
        int i4;
        int i5;
        int i6;
        xu9 xu9Var = (xu9) this.b;
        al0 al0Var2 = (al0) jj2Var.c;
        if (al0Var2 == null) {
            al0Var2 = ((j37) jj2Var.b).M();
            jj2Var.c = al0Var2;
        }
        oo6 oo6Var = new oo6(al0Var2);
        int i7 = 0;
        hl4 hl4Var = new hl4(al0Var2, (byte) 0);
        ArrayList arrayList2 = (ArrayList) hl4Var.c;
        int i8 = al0Var2.b;
        int i9 = al0Var2.a;
        int i10 = (i8 * 3) / 388;
        int i11 = 3;
        if (i10 < 3) {
            i10 = 3;
        }
        char c = 5;
        int[] iArr = new int[5];
        int i12 = i10 - 1;
        boolean z2 = false;
        while (true) {
            int i13 = 4;
            char c2 = c;
            int i14 = 1;
            if (i12 >= i8 || z2) {
                break;
            }
            Arrays.fill(iArr, i7);
            int i15 = i11;
            int i16 = i7;
            while (i16 < i9) {
                int i17 = i7 & 1;
                if (al0Var2.b(i16, i12)) {
                    if (i17 == i14) {
                        i7++;
                    }
                    iArr[i7] = iArr[i7] + i14;
                    i4 = i13;
                } else if (i17 != 0) {
                    i4 = i13;
                    iArr[i7] = iArr[i7] + 1;
                } else if (i7 == i13) {
                    if (!hl4.q(iArr)) {
                        i4 = i13;
                        int i18 = i14;
                        iArr[0] = iArr[2];
                        iArr[i18] = iArr[i15];
                        iArr[2] = iArr[i4];
                        iArr[i15] = i18;
                        iArr[i4] = 0;
                    } else if (hl4Var.u(i12, i16, iArr)) {
                        if (hl4Var.a) {
                            z2 = hl4Var.w();
                            i4 = i13;
                            i5 = 2;
                        } else {
                            if (arrayList2.size() > i14) {
                                int size = arrayList2.size();
                                int i19 = 0;
                                fl4 fl4Var4 = null;
                                while (true) {
                                    if (i19 >= size) {
                                        i4 = i13;
                                        i5 = 2;
                                        i6 = 0;
                                        break;
                                    }
                                    Object obj = arrayList2.get(i19);
                                    i19++;
                                    i4 = i13;
                                    fl4 fl4Var5 = (fl4) obj;
                                    int i20 = size;
                                    if (fl4Var5.d >= 2) {
                                        if (fl4Var4 != null) {
                                            hl4Var.a = true;
                                            i5 = 2;
                                            i6 = ((int) (Math.abs(fl4Var4.a - fl4Var5.a) - Math.abs(fl4Var4.b - fl4Var5.b))) / 2;
                                            break;
                                        }
                                        fl4Var4 = fl4Var5;
                                    }
                                    i13 = i4;
                                    size = i20;
                                }
                            } else {
                                i4 = i13;
                                i6 = 0;
                                i5 = 2;
                            }
                            if (i6 > iArr[i5]) {
                                i12 += (i6 - r8) - 2;
                                i16 = i9 - 1;
                            }
                        }
                        i7 = 0;
                        Arrays.fill(iArr, 0);
                        i10 = i5;
                    } else {
                        i4 = i13;
                        iArr[0] = iArr[2];
                        iArr[1] = iArr[i15];
                        iArr[2] = iArr[i4];
                        iArr[i15] = 1;
                        iArr[i4] = 0;
                    }
                    i7 = i15;
                } else {
                    i4 = i13;
                    i7++;
                    iArr[i7] = iArr[i7] + 1;
                }
                i16++;
                i13 = i4;
                i14 = 1;
            }
            if (hl4.q(iArr) && hl4Var.u(i12, i9, iArr)) {
                int i21 = iArr[0];
                if (hl4Var.a) {
                    z2 = hl4Var.w();
                }
                i10 = i21;
            }
            i12 += i10;
            c = c2;
            i11 = i15;
            i7 = 0;
        }
        if (arrayList2.size() < i11) {
            throw nu7.a();
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (((fl4) it.next()).d < 2) {
                it.remove();
            }
        }
        Collections.sort(arrayList2, hl4.e);
        fl4[] fl4VarArr = new fl4[3];
        int i22 = 0;
        double d2 = Double.MAX_VALUE;
        for (int i23 = 2; i22 < arrayList2.size() - i23; i23 = 2) {
            fl4 fl4Var6 = (fl4) arrayList2.get(i22);
            float f6 = fl4Var6.c;
            i22++;
            int i24 = i22;
            while (i24 < arrayList2.size() - 1) {
                fl4 fl4Var7 = (fl4) arrayList2.get(i24);
                double K = hl4.K(fl4Var6, fl4Var7);
                i24++;
                for (int i25 = i24; i25 < arrayList2.size(); i25++) {
                    fl4 fl4Var8 = (fl4) arrayList2.get(i25);
                    if (fl4Var8.c <= 1.4f * f6) {
                        double K2 = hl4.K(fl4Var7, fl4Var8);
                        double K3 = hl4.K(fl4Var6, fl4Var8);
                        if (K < K2) {
                            if (K2 <= K3) {
                                K3 = K2;
                                K2 = K3;
                            } else if (K >= K3) {
                                d = K3;
                                K3 = K;
                                abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                                if (abs >= d2) {
                                    fl4VarArr[0] = fl4Var6;
                                    fl4VarArr[1] = fl4Var7;
                                    fl4VarArr[2] = fl4Var8;
                                    d2 = abs;
                                }
                            }
                            d = K;
                            abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                            if (abs >= d2) {
                            }
                        } else {
                            if (K2 < K3) {
                                d = K2;
                                if (K < K3) {
                                    K2 = K3;
                                    K3 = K;
                                    abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                                    if (abs >= d2) {
                                    }
                                }
                            } else {
                                d = K3;
                                K3 = K2;
                            }
                            K2 = K;
                            abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                            if (abs >= d2) {
                            }
                        }
                    }
                }
            }
        }
        if (d2 == Double.MAX_VALUE) {
            throw nu7.a();
        }
        float a = gm9.a(fl4VarArr[0], fl4VarArr[1]);
        float a2 = gm9.a(fl4VarArr[1], fl4VarArr[2]);
        float a3 = gm9.a(fl4VarArr[0], fl4VarArr[2]);
        if (a2 >= a && a2 >= a3) {
            fl4Var = fl4VarArr[0];
            fl4Var2 = fl4VarArr[1];
            fl4Var3 = fl4VarArr[2];
        } else if (a3 < a2 || a3 < a) {
            fl4Var = fl4VarArr[2];
            fl4Var2 = fl4VarArr[0];
            fl4Var3 = fl4VarArr[1];
        } else {
            fl4Var = fl4VarArr[1];
            fl4Var2 = fl4VarArr[0];
            fl4Var3 = fl4VarArr[2];
        }
        float f7 = fl4Var.a;
        float f8 = fl4Var.b;
        if (j07.B(fl4Var2.a, f7, fl4Var3.b - f8, (fl4Var2.b - f8) * (fl4Var3.a - f7)) < 0.0f) {
            fl4 fl4Var9 = fl4Var3;
            fl4Var3 = fl4Var2;
            fl4Var2 = fl4Var9;
        }
        fl4VarArr[0] = fl4Var2;
        fl4VarArr[1] = fl4Var;
        fl4VarArr[2] = fl4Var3;
        float b0 = oo6Var.b0(fl4Var, fl4Var3);
        float f9 = fl4Var.a;
        float f10 = fl4Var3.b;
        float f11 = fl4Var3.a;
        float b02 = oo6Var.b0(fl4Var, fl4Var2);
        float f12 = fl4Var2.b;
        float f13 = fl4Var2.a;
        float f14 = (b02 + b0) / 2.0f;
        if (f14 < 1.0f) {
            throw nu7.a();
        }
        float a4 = gm9.a(fl4Var, fl4Var3) / f14;
        int i26 = (int) (a4 + (a4 < 0.0f ? -0.5f : 0.5f));
        float a5 = gm9.a(fl4Var, fl4Var2) / f14;
        int i27 = (((int) (a5 + (a5 >= 0.0f ? 0.5f : -0.5f))) + i26) / 2;
        int i28 = i27 + 7;
        int i29 = i28 & 3;
        if (i29 == 0) {
            i28 = i27 + 8;
        } else if (i29 == 2) {
            i28 = i27 + 6;
        } else if (i29 == 3) {
            i28 = i27 + 5;
        }
        int i30 = i28;
        int[] iArr2 = omc.e;
        if (i30 % 4 != 1) {
            throw vr4.a();
        }
        try {
            omc c3 = omc.c((i30 - 17) / 4);
            int i31 = (c3.a << 2) + 10;
            if (c3.b.length > 0) {
                float f15 = (f11 - f9) + f13;
                f2 = f11;
                float f16 = (f10 - f8) + f12;
                float f17 = 1.0f - (3.0f / i31);
                int A = (int) bh4.A(f15, f9, f17, f9);
                int A2 = (int) bh4.A(f16, f8, f17, f8);
                f = f9;
                for (int i32 = 4; i32 <= 16; i32 <<= 1) {
                    try {
                        fkVar = oo6Var.m0(f14, i32, A, A2);
                        break;
                    } catch (nu7 unused) {
                    }
                }
            } else {
                f = f9;
                f2 = f11;
            }
            fkVar = null;
            float f18 = i30 - 3.5f;
            if (fkVar != null) {
                f3 = fkVar.a;
                f4 = fkVar.b;
                f5 = f18 - 3.0f;
            } else {
                f3 = (f2 - f) + f13;
                f4 = (f10 - f8) + f12;
                f5 = f18;
            }
            float f19 = f4;
            float f20 = fl4Var.a;
            float f21 = fl4Var.b;
            float f22 = fl4Var3.a;
            float f23 = fl4Var3.b;
            float f24 = fl4Var2.a;
            float f25 = fl4Var2.b;
            we8 a6 = we8.a(3.5f, 3.5f, f18, 3.5f, f5, f5, 3.5f, f18);
            fk fkVar2 = fkVar;
            float f26 = a6.e;
            float f27 = a6.i;
            float f28 = f26 * f27;
            float f29 = a6.f;
            float f30 = a6.h;
            float f31 = f28 - (f29 * f30);
            float f32 = a6.g;
            float f33 = f29 * f32;
            float f34 = a6.d;
            float f35 = f33 - (f34 * f27);
            float f36 = (f34 * f30) - (f26 * f32);
            float f37 = a6.c;
            float f38 = f37 * f30;
            float f39 = a6.b;
            float f40 = f38 - (f39 * f27);
            float f41 = a6.a;
            float f42 = (f27 * f41) - (f37 * f32);
            float f43 = (f32 * f39) - (f30 * f41);
            float f44 = (f39 * f29) - (f37 * f26);
            float f45 = (f37 * f34) - (f29 * f41);
            float f46 = (f41 * f26) - (f39 * f34);
            we8 a7 = we8.a(f20, f21, f22, f23, f3, f19, f24, f25);
            float f47 = a7.a;
            float f48 = a7.d;
            float f49 = a7.g;
            float f50 = (f49 * f44) + (f48 * f40) + (f47 * f31);
            float f51 = (f49 * f45) + (f48 * f42) + (f47 * f35);
            float f52 = (f49 * f46) + (f48 * f43) + (f47 * f36);
            float f53 = a7.b;
            float f54 = a7.e;
            float f55 = a7.h;
            float f56 = (f55 * f44) + (f54 * f40) + (f53 * f31);
            float f57 = (f55 * f45) + (f54 * f42) + (f53 * f35);
            float f58 = (f55 * f46) + (f54 * f43) + (f53 * f36);
            float f59 = a7.c;
            float f60 = a7.f;
            float f61 = a7.i;
            float f62 = (f44 * f61) + (f40 * f60) + (f31 * f59);
            float f63 = (f45 * f61) + (f42 * f60) + (f35 * f59);
            float f64 = (f61 * f46) + (f60 * f43) + (f59 * f36);
            if (i30 <= 0 || i30 <= 0) {
                throw nu7.a();
            }
            al0 al0Var3 = new al0(i30, i30);
            int i33 = i30 << 1;
            fl4 fl4Var10 = fl4Var;
            float[] fArr = new float[i33];
            int i34 = 0;
            while (i34 < i30) {
                int i35 = i30;
                float f65 = i34 + 0.5f;
                int i36 = 0;
                while (i36 < i33) {
                    int i37 = i36;
                    fArr[i37] = (i37 / 2) + 0.5f;
                    fArr[i37 + 1] = f65;
                    i36 = i37 + 2;
                }
                int i38 = i33 - 1;
                fl4 fl4Var11 = fl4Var2;
                int i39 = 0;
                while (i39 < i38) {
                    float f66 = fArr[i39];
                    int i40 = i39 + 1;
                    int i41 = i39;
                    float f67 = fArr[i40];
                    fl4 fl4Var12 = fl4Var3;
                    float g = lu2.g(f63, f67, f62 * f66, f64);
                    fArr[i41] = (((f51 * f67) + (f50 * f66)) + f52) / g;
                    fArr[i40] = (((f67 * f57) + (f66 * f56)) + f58) / g;
                    i39 = i41 + 2;
                    fl4Var3 = fl4Var12;
                }
                fl4 fl4Var13 = fl4Var3;
                int i42 = al0Var2.b;
                float f68 = f63;
                int i43 = 0;
                boolean z3 = true;
                while (i43 < i38 && z3) {
                    int i44 = (int) fArr[i43];
                    int i45 = i43 + 1;
                    int i46 = i38;
                    int i47 = (int) fArr[i45];
                    int i48 = i43;
                    if (i44 < -1 || i44 > i9 || i47 < -1 || i47 > i42) {
                        throw nu7.a();
                    }
                    if (i44 == -1) {
                        fArr[i48] = 0.0f;
                    } else if (i44 == i9) {
                        fArr[i48] = i9 - 1;
                    } else {
                        z = false;
                        if (i47 != -1) {
                            fArr[i45] = 0.0f;
                        } else if (i47 == i42) {
                            fArr[i45] = i42 - 1;
                        } else {
                            z3 = z;
                            i43 = i48 + 2;
                            i38 = i46;
                        }
                        z3 = true;
                        i43 = i48 + 2;
                        i38 = i46;
                    }
                    z = true;
                    if (i47 != -1) {
                    }
                    z3 = true;
                    i43 = i48 + 2;
                    i38 = i46;
                }
                int i49 = i33 - 2;
                boolean z4 = true;
                while (i49 >= 0 && z4) {
                    int i50 = (int) fArr[i49];
                    int i51 = i49 + 1;
                    int i52 = i49;
                    int i53 = (int) fArr[i51];
                    if (i50 < -1 || i50 > i9 || i53 < -1 || i53 > i42) {
                        throw nu7.a();
                    }
                    if (i50 == -1) {
                        fArr[i52] = 0.0f;
                    } else if (i50 == i9) {
                        fArr[i52] = i9 - 1;
                    } else {
                        z4 = false;
                        if (i53 != -1) {
                            fArr[i51] = 0.0f;
                        } else if (i53 == i42) {
                            fArr[i51] = i42 - 1;
                        } else {
                            i49 = i52 - 2;
                        }
                        z4 = true;
                        i49 = i52 - 2;
                    }
                    z4 = true;
                    if (i53 != -1) {
                    }
                    z4 = true;
                    i49 = i52 - 2;
                }
                for (int i54 = 0; i54 < i33; i54 += 2) {
                    try {
                        if (al0Var2.b((int) fArr[i54], (int) fArr[i54 + 1])) {
                            al0Var3.c(i54 / 2, i34);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused2) {
                        throw nu7.a();
                    }
                }
                i34++;
                i30 = i35;
                fl4Var2 = fl4Var11;
                f63 = f68;
                fl4Var3 = fl4Var13;
            }
            fl4 fl4Var14 = fl4Var2;
            fl4 fl4Var15 = fl4Var3;
            if (fkVar2 == null) {
                b = 3;
                gm9VarArr = new gm9[]{fl4Var14, fl4Var10, fl4Var15};
            } else {
                b = 3;
                gm9VarArr = new gm9[]{fl4Var14, fl4Var10, fl4Var15, fkVar2};
            }
            gm9[] gm9VarArr2 = gm9VarArr;
            hl4 hl4Var2 = new hl4(al0Var3, b);
            try {
                ec3Var = xu9Var.F(hl4Var2);
            } catch (ti2 e) {
                ti2Var = e;
                e = null;
                try {
                    hl4Var2.E();
                    hl4Var2.c = null;
                    hl4Var2.d = null;
                    hl4Var2.a = true;
                    hl4Var2.D();
                    hl4Var2.C();
                    al0Var = (al0) hl4Var2.b;
                    i = 0;
                    while (i < al0Var.a) {
                        int i55 = i + 1;
                        for (int i56 = i55; i56 < al0Var.b; i56++) {
                            if (al0Var.b(i, i56) != al0Var.b(i56, i)) {
                                al0Var.a(i56, i);
                                al0Var.a(i, i56);
                            }
                        }
                        i = i55;
                    }
                    ec3 F = xu9Var.F(hl4Var2);
                    F.e = new edf((byte) 24);
                    ec3Var = F;
                    i2 = ec3Var.f;
                    edfVar = ec3Var.e;
                    if (edfVar != null) {
                    }
                    xo3Var = new xo3(ec3Var.a, gm9VarArr2);
                    arrayList = ec3Var.b;
                    if (arrayList != null) {
                    }
                    str = ec3Var.c;
                    if (str != null) {
                    }
                    if (i2 >= 0) {
                        xo3Var.D(fm9.d, Integer.valueOf(i3));
                        xo3Var.D(fm9.e, Integer.valueOf(i2));
                    }
                    xo3Var.D(fm9.c, ec3Var.d);
                    xo3Var.D(fm9.f, "]Q" + ((int) ec3Var.h));
                    return xo3Var;
                } catch (ti2 | vr4 unused3) {
                    if (e != null) {
                        throw e;
                    }
                    throw ti2Var;
                }
            } catch (vr4 e2) {
                e = e2;
                ti2Var = null;
                hl4Var2.E();
                hl4Var2.c = null;
                hl4Var2.d = null;
                hl4Var2.a = true;
                hl4Var2.D();
                hl4Var2.C();
                al0Var = (al0) hl4Var2.b;
                i = 0;
                while (i < al0Var.a) {
                }
                ec3 F2 = xu9Var.F(hl4Var2);
                F2.e = new edf((byte) 24);
                ec3Var = F2;
                i2 = ec3Var.f;
                edfVar = ec3Var.e;
                if (edfVar != null) {
                }
                xo3Var = new xo3(ec3Var.a, gm9VarArr2);
                arrayList = ec3Var.b;
                if (arrayList != null) {
                }
                str = ec3Var.c;
                if (str != null) {
                }
                if (i2 >= 0) {
                }
                xo3Var.D(fm9.c, ec3Var.d);
                xo3Var.D(fm9.f, "]Q" + ((int) ec3Var.h));
                return xo3Var;
            }
            i2 = ec3Var.f;
            edfVar = ec3Var.e;
            if (edfVar != null) {
                edfVar.getClass();
                if (gm9VarArr2.length >= 3) {
                    gm9 gm9Var = gm9VarArr2[0];
                    gm9VarArr2[0] = gm9VarArr2[2];
                    gm9VarArr2[2] = gm9Var;
                }
            }
            xo3Var = new xo3(ec3Var.a, gm9VarArr2);
            arrayList = ec3Var.b;
            if (arrayList != null) {
                xo3Var.D(fm9.a, arrayList);
            }
            str = ec3Var.c;
            if (str != null) {
                xo3Var.D(fm9.b, str);
            }
            if (i2 >= 0 && (i3 = ec3Var.g) >= 0) {
                xo3Var.D(fm9.d, Integer.valueOf(i3));
                xo3Var.D(fm9.e, Integer.valueOf(i2));
            }
            xo3Var.D(fm9.c, ec3Var.d);
            xo3Var.D(fm9.f, "]Q" + ((int) ec3Var.h));
            return xo3Var;
        } catch (IllegalArgumentException unused4) {
            throw vr4.a();
        }
    }

    public final void P(kv9 kv9Var) {
        d6c d6cVar = (d6c) this.b;
        d6cVar.b = kv9Var;
        Iterator it = ((LinkedList) d6cVar.c).iterator();
        while (it.hasNext()) {
            ((zfd) it.next()).b();
        }
        ((LinkedList) d6cVar.c).clear();
    }

    @Override // xn9
    public final void Q(Editable editable) {
        rt9 rt9Var = (rt9) this.b;
        vl0 vl0Var = rt9Var.a;
        if (vl0Var != null) {
            vl0Var.s = true;
            vl0Var.r = rt9Var.r.r2;
        }
        rt9Var.w();
        rp9 rp9Var = rt9Var.F;
        if (rp9Var == null || rt9Var.a == null) {
            return;
        }
        rp9Var.a();
    }

    public final void R(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.s(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override // dn9
    public final oub T0() {
        switch (this.a) {
            case 9:
                return (um9) this.b;
            default:
                return (gr9) this.b;
        }
    }

    @Override // im0
    public final int U() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        wm0 wm0Var = profileActivity.a6;
        return vo2.f(profileActivity.m2(), 553648127, wm0Var.a(wm0Var.c));
    }

    @Override // xn9
    public final boolean V(boolean z) {
        return false;
    }

    @Override // dn9
    public final vl0 Y0() {
        switch (this.a) {
            case 9:
                return ((um9) this.b).a;
            default:
                return ((gr9) this.b).a;
        }
    }

    @Override // o3a
    public final wn6 Z0() {
        return null;
    }

    @Override // im0
    public final int Z1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        wm0 wm0Var = profileActivity.a6;
        return nwb.r1(profileActivity.m2(), wm0Var.a(wm0Var.e));
    }

    @Override // hq9
    public final boolean a(float f) {
        so9 so9Var = (so9) this.b;
        FrameLayout frameLayout = so9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= r3[1]) {
                z = true;
            }
        }
        so9Var.z0(z, true);
        return z;
    }

    @Override // bt5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ia9 y;
        boolean[] zArr = (boolean[]) this.b;
        if (!z || (y = imageReceiver.y()) == null) {
            return;
        }
        byte b = 0;
        if (zArr[0]) {
            return;
        }
        y.J(0, false, false);
        bm.f3(new lm1(y, b));
        zArr[0] = true;
    }

    @Override // hq9
    public final void b(fu9 fu9Var, String str) {
        so9 so9Var = (so9) this.b;
        d6c d6cVar = so9Var.A0;
        if (d6cVar == null) {
            d6cVar = new d6c(new qj9(this, (byte) 3), so9Var.getResourceProvider());
            so9Var.A0 = d6cVar;
        }
        d6cVar.e(fu9Var, str);
    }

    @Override // h31
    public final void c(i31 i31Var, s21 s21Var, ct0 ct0Var, s62 s62Var) {
        ((xl8) this.b).g(true, s21Var, ct0Var, s62Var);
    }

    @Override // dn9
    public final void d(yn9 yn9Var) {
        switch (this.a) {
            case 9:
                dq9 dq9Var = ((um9) this.b).P;
                if (dq9Var != null) {
                    jq9 jq9Var = dq9Var.a;
                    jq9Var.p4(yn9Var);
                    jq9Var.q3.m(yn9Var, true);
                    break;
                }
                break;
            case 10:
            default:
                rp9 rp9Var = ((rt9) this.b).F;
                if (rp9Var != null) {
                    jq9 jq9Var2 = rp9Var.a;
                    jq9Var2.p4(yn9Var);
                    jq9Var2.q3.m(yn9Var, true);
                    break;
                }
                break;
            case 11:
                cq9 cq9Var = ((gr9) this.b).O;
                if (cq9Var != null) {
                    jq9 jq9Var3 = cq9Var.a;
                    jq9Var3.p4(yn9Var);
                    jq9Var3.q3.m(yn9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // dn9
    public final boolean d1() {
        switch (this.a) {
            case 9:
                dq9 dq9Var = ((um9) this.b).P;
                if (dq9Var != null && dq9Var.a.c5()) {
                    break;
                }
                break;
            default:
                cq9 cq9Var = ((gr9) this.b).O;
                if (cq9Var != null && cq9Var.a.c5()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // hq9
    public final void e(int i) {
        ((so9) this.b).q0(74, i);
    }

    @Override // mpc
    public final int f(View view) {
        return tf9.y(view) - ((ViewGroup.MarginLayoutParams) ((uf9) view.getLayoutParams())).topMargin;
    }

    @Override // hq9
    public final void g() {
        so9 so9Var = (so9) this.b;
        xp9 xp9Var = so9Var.Q.w3;
        so9Var.C0((xp9Var != null && xp9Var.w() && so9Var.Q.L4()) ? 1 : 0, true);
        so9Var.D0();
        so9Var.B0();
    }

    @Override // dn9
    public final void g2() {
        switch (this.a) {
            case 9:
                dq9 dq9Var = ((um9) this.b).P;
                if (dq9Var != null) {
                    dq9Var.a.d4();
                    break;
                }
                break;
            default:
                cq9 cq9Var = ((gr9) this.b).O;
                if (cq9Var != null) {
                    cq9Var.a.d4();
                    break;
                }
                break;
        }
    }

    @Override // q6a
    public final CharSequence getContentDescription() {
        alc alcVar;
        mva mvaVar = (mva) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(mvaVar.s)) {
                sb.append(mvaVar.s);
            }
            lva lvaVar = mvaVar.r;
            if (lvaVar != null && (alcVar = lvaVar.e) != null) {
                CharSequence charSequence = (CharSequence) alcVar.g(0, Integer.valueOf(mvaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) mvaVar.r.e.g(-1, Integer.valueOf(mvaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) mvaVar.r.e.g(1, Integer.valueOf(mvaVar.r.a()));
                if (!TextUtils.isEmpty(charSequence2) && !TextUtils.isEmpty(charSequence3)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence2);
                    sb.append(" – ");
                    sb.append(charSequence3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Throwable th) {
            mf4.g(th, true);
            return mvaVar.s;
        }
    }

    @Override // xn9
    public final boolean h() {
        rt9 rt9Var = (rt9) this.b;
        rp9 rp9Var = rt9Var.F;
        if (rp9Var == null || rt9Var.a == null) {
            return false;
        }
        return rp9Var.a.c5();
    }

    @Override // q6a
    public final int i0() {
        lva lvaVar = ((mva) this.b).r;
        if (lvaVar == null) {
            return 0;
        }
        return lvaVar.c != null ? (r0.length - 1) * lvaVar.d : lvaVar.a() - lvaVar.b();
    }

    @Override // hq9
    public final void j() {
        so9 so9Var = (so9) this.b;
        so9Var.J0 = so9Var.L0;
        so9Var.z0(false, false);
        so9Var.C0(2, true);
    }

    @Override // xn9
    public final void k(int i, int i2) {
        wo9 wo9Var;
        rt9 rt9Var = (rt9) this.b;
        rp9 rp9Var = rt9Var.F;
        if (rp9Var == null || rt9Var.a == null || (wo9Var = rp9Var.a.S3) == null) {
            return;
        }
        wo9Var.f(i, i2);
    }

    @Override // dn9
    public final void k1(int i, int i2) {
        wo9 wo9Var;
        wo9 wo9Var2;
        switch (this.a) {
            case 9:
                dq9 dq9Var = ((um9) this.b).P;
                if (dq9Var != null && (wo9Var = dq9Var.a.S3) != null) {
                    wo9Var.f(i, i2);
                    break;
                }
                break;
            default:
                cq9 cq9Var = ((gr9) this.b).O;
                if (cq9Var != null && (wo9Var2 = cq9Var.a.S3) != null) {
                    wo9Var2.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // xnc
    public final boolean l() {
        return ((h6a) this.b).W.i != null;
    }

    @Override // oa4
    public final jac m0(int i, int i2) {
        jac m0 = ((oa4) this.b).m0(i, i2);
        return i2 != 1 ? m0 : new kz9(m0);
    }

    @Override // q6a
    public final void n(boolean z, float f) {
        int round;
        mva mvaVar = (mva) this.b;
        lva lvaVar = mvaVar.r;
        if (lvaVar == null || mvaVar.n == null) {
            return;
        }
        if (lvaVar.c != null) {
            double length = f * (r0.length - 1);
            int j = Utilities.j((int) Math.floor(length), mvaVar.r.c.length - 1, 0);
            int j2 = Utilities.j((int) Math.ceil(length), mvaVar.r.c.length - 1, 0);
            int[] iArr = mvaVar.r.c;
            round = Math.round(bm.X1(Math.round(((float) (length - Math.floor(length))) * mvaVar.r.d) / mvaVar.r.d, iArr[j], iArr[j2]));
        } else {
            round = Math.round(((mvaVar.r.a() - mvaVar.r.b()) * f) + lvaVar.b());
        }
        int i = mvaVar.h;
        if (i != Integer.MIN_VALUE) {
            round = Math.max(round, i);
        }
        int i2 = mvaVar.f;
        if (i2 != round) {
            if (mvaVar.c(i2) != mvaVar.c(round)) {
                bm.Z3(mvaVar.e);
            }
            mvaVar.f = round;
            mvaVar.e(round, true);
            glc glcVar = mvaVar.n;
            if (glcVar != null) {
                glcVar.a(Integer.valueOf(mvaVar.f));
            }
        }
    }

    @Override // dn9
    public final void o() {
        switch (this.a) {
            case 9:
                um9 um9Var = (um9) this.b;
                dq9 dq9Var = um9Var.P;
                if (dq9Var != null) {
                    dq9Var.a.a4(um9Var.a);
                    break;
                }
                break;
            default:
                gr9 gr9Var = (gr9) this.b;
                cq9 cq9Var = gr9Var.O;
                if (cq9Var != null) {
                    cq9Var.a.a4(gr9Var.a);
                    break;
                }
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        gc1 gc1Var = (gc1) this.b;
        Exception exception = task.getException();
        if (exception != null) {
            gc1Var.resumeWith(new cm9(exception));
        } else if (task.isCanceled()) {
            gc1Var.m(null);
        } else {
            gc1Var.resumeWith(task.getResult());
        }
    }

    @Override // hq9
    public final void onContentChanged() {
        so9 so9Var = (so9) this.b;
        if (so9Var.z0 != null) {
            boolean p3 = so9Var.Q.p3();
            so9Var.M0 = p3;
            so9Var.z0.h(p3);
            so9Var.z0.invalidate();
        }
        lk3 lk3Var = so9Var.z0;
        if (lk3Var != null) {
            lk3Var.setLocked(so9Var.j0());
        }
        Runnable runnable = so9Var.N0;
        bm.r(runnable);
        bm.g3(runnable, 1000L);
    }

    @Override // sy4
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((dzb) this.b).c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        return true;
    }

    @Override // sy4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        dzb dzbVar = (dzb) this.b;
        Scroller scroller = dzbVar.c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        dzbVar.c.fling((int) dzbVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) dzbVar.Y1, 0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        dzbVar.z0.postInvalidate();
        return true;
    }

    @Override // sy4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        dzb dzbVar = (dzb) this.b;
        Scroller scroller = dzbVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        dzbVar.Z1 = Utilities.i(dzbVar.Z1 + f, dzbVar.Y1, 0.0f);
        dzbVar.X0();
        dzbVar.z0.invalidate();
        return true;
    }

    @Override // sy4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // o3a
    public final void p(int i) {
        kma kmaVar = (kma) this.b;
        nma nmaVar = kmaVar.L;
        kmaVar.s = i;
        if (kmaVar.w != i) {
            kmaVar.d.clear();
        }
        int i2 = kmaVar.K;
        if (kmaVar.b() != 0 || kmaVar.e.e() || kmaVar.J) {
            nmaVar.o2.b(i2);
        } else {
            nmaVar.H1.e(false, true);
        }
        kmaVar.f();
        int i3 = nma.P2;
        nmaVar.y0(true);
    }

    @Override // im0
    public final int p0() {
        return 0;
    }

    @Override // im0
    public final float q1() {
        return 0.0f;
    }

    @Override // xnc
    public final void r(boolean z, float[] fArr) {
        ((h6a) this.b).W.d(z, fArr);
    }

    @Override // im0
    public final int r1() {
        return 0;
    }

    @Override // hq9
    public final void s(vl0 vl0Var) {
        so9 so9Var = (so9) this.b;
        if (vl0Var != null && (vl0Var.b instanceof TL_iv.pageBlockMap) && bm.K1(so9Var)) {
            f32 f32Var = new f32(so9Var.getParentActivity(), so9Var, false, false, false, so9Var.getResourceProvider());
            f32Var.d3 = new xsf((byte) 24);
            f32Var.Q0 = true;
            f32Var.B2.setVisibility(8);
            f32Var.v4 = new ic8((Object) so9Var, (Object) vl0Var, (Object) f32Var, (byte) 6);
            f32Var.v0();
            f32Var.show();
        }
    }

    @Override // xn9
    public final void t(yn9 yn9Var, int i, int i2) {
        rp9 rp9Var;
        pub textSelectionHelper;
        rt9 rt9Var = (rt9) this.b;
        if (rt9Var.H || i == i2 || (rp9Var = rt9Var.F) == null || (textSelectionHelper = rp9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == rt9Var) {
            return;
        }
        rt9Var.post(new q01((Object) this, (Object) yn9Var, i2, (Object) textSelectionHelper, i, (byte) 5));
    }

    @Override // hq9
    public final void v(iq9 iq9Var, View view) {
        so9 so9Var = (so9) this.b;
        wz5 K = wz5.K(so9Var, view);
        K.h0 = true;
        so9Var.getParentActivity();
        so9Var.getResourceProvider();
        so9Var.y0 = wq9.b(K, so9Var, iq9Var, false);
    }

    @Override // mpc
    public final int x() {
        return ((tf9) this.b).F();
    }

    @Override // oa4
    public final void x0(w6a w6aVar) {
        ((oa4) this.b).x0(w6aVar);
    }

    @Override // xn9
    public final boolean y(yn9 yn9Var) {
        return false;
    }

    @Override // hq9
    public final void z() {
        so9 so9Var = (so9) this.b;
        so9Var.z0(false, true);
        int i = so9Var.J0;
        so9Var.C0(i != 2 ? i : 0, true);
    }

    @Override // dn9
    public final void z1() {
        switch (this.a) {
            case 9:
                dq9 dq9Var = ((um9) this.b).P;
                if (dq9Var != null) {
                    jq9 jq9Var = dq9Var.a;
                    wo9 wo9Var = jq9Var.S3;
                    if (wo9Var != null) {
                        wo9Var.g();
                    }
                    jq9Var.q3.onContentChanged();
                    break;
                }
                break;
            default:
                cq9 cq9Var = ((gr9) this.b).O;
                if (cq9Var != null) {
                    jq9 jq9Var2 = cq9Var.a;
                    wo9 wo9Var2 = jq9Var2.S3;
                    if (wo9Var2 != null) {
                        wo9Var2.g();
                    }
                    jq9Var2.q3.onContentChanged();
                    break;
                }
                break;
        }
    }

    @Override // xn9
    public final void G() {
    }

    @Override // bt5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // xn9
    public final void T(yn9 yn9Var) {
    }

    @Override // o3a
    public final void Y1(ArrayList arrayList) {
    }

    @Override // sy4
    public final void i() {
    }

    @Override // sy4
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // hq9
    public final void q() {
    }

    @Override // hq9
    public final void u(int i) {
    }

    @Override // q6a
    public final void w() {
    }

    public /* synthetic */ wl8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ wl8(byte b, boolean z) {
        this.a = b;
    }

    public wl8(ArrayList arrayList) {
        this.a = (byte) 20;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }

    @Override // hq9
    public final void m(yn9 yn9Var, boolean z) {
    }

    @Override // bt5
    public final void z0(int i, Drawable drawable) {
    }
}
