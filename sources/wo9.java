// default package

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class wo9 implements zr7 {
    public final int a;
    public final no3 b;
    public s87 c;
    public okc d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public wo9(int i, ks6 ks6Var, no3 no3Var) {
        this.a = i;
        this.b = no3Var;
    }

    public static boolean c(ks6 ks6Var) {
        if (!ks6Var.b) {
            ArrayList arrayList = ks6Var.q;
            ArrayList arrayList2 = (arrayList == null || arrayList.isEmpty()) ? ks6Var.p : ks6Var.q;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    mkc mkcVar = (mkc) arrayList2.get(i);
                    if (mkcVar != null) {
                        if (mkcVar.a == 0) {
                            byte b = mkcVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = mkcVar.k;
                        if (arrayList3 != null && !arrayList3.isEmpty()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void a() {
        if (this.n || this.h) {
            return;
        }
        this.h = true;
        if (this.c != null && this.d != null) {
            try {
                MediaController.y().d(this.c);
            } catch (Throwable unused) {
            }
        }
        d();
    }

    public final void b() {
        if (this.n) {
            return;
        }
        this.n = true;
        d();
        no3 no3Var = this.b;
        xn9 xn9Var = (xn9) no3Var.d;
        IdentityHashMap identityHashMap = xn9Var.i4;
        m47 m47Var = (m47) no3Var.b;
        identityHashMap.remove(m47Var);
        m47Var.a = (byte) 3;
        xn9Var.y4((jl0) no3Var.c, m47Var);
        xn9Var.p3.onContentChanged();
    }

    public final void d() {
        ds7 f = ds7.f(this.a);
        f.n(this, ds7.a2);
        f.n(this, ds7.b2);
        f.n(this, ds7.c2);
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        no3 no3Var = this.b;
        jl0 jl0Var = (jl0) no3Var.c;
        m47 m47Var = (m47) no3Var.b;
        xn9 xn9Var = (xn9) no3Var.d;
        if (this.h || this.n || i2 != this.a || objArr.length == 0 || objArr[0] != this.c) {
            return;
        }
        if (i != ds7.b2) {
            if (i == ds7.c2) {
                b();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[3]).longValue();
        m47Var.f = ((Float) objArr[4]).floatValue();
        View J1 = xn9Var.J1(jl0Var);
        if (J1 instanceof uo9) {
            J1.requestLayout();
            J1.invalidate();
        }
        if (longValue > 0) {
            this.n = true;
            d();
            String str = this.e;
            okc okcVar = this.d;
            int i3 = okcVar.k;
            int i4 = okcVar.l;
            int ceil = (int) Math.ceil(okcVar.r / 1000.0d);
            xn9Var.i4.remove(m47Var);
            m47Var.b = true;
            m47Var.e = str;
            if (i3 > 0) {
                m47Var.j = i3;
            }
            if (i4 > 0) {
                m47Var.k = i4;
            }
            m47Var.l = 0;
            m47Var.m = 0;
            m47Var.f = 0.0f;
            xn9Var.v4(jl0Var);
            xn9Var.V4((jl0) no3Var.c, m47Var, str, true, m47Var.j, m47Var.k, ceil);
        }
    }
}
