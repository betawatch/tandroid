// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class wy0 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public String E;
    public Bitmap F;
    public boolean G;
    public String H;
    public float I;
    public o J;
    public vs0 K;
    public boolean L;
    public x5d a;
    public lw0 b;
    public m c;
    public Object d;
    public boolean e;
    public String f;
    public int g;
    public int h;
    public int i;
    public boolean j;
    public float k = Float.MAX_VALUE;
    public boolean l = true;
    public Bitmap m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean t;
    public boolean u;
    public boolean v;
    public xp w;
    public String x;
    public boolean y;
    public boolean z;

    public final void a() {
        try {
            lw0 lw0Var = this.b;
            if (lw0Var != null) {
                lw0Var.destroy();
                this.b = null;
            }
            o oVar = this.J;
            if (oVar != null) {
                oVar.p();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public String b() {
        if (this.J != null) {
            return TextUtils.isEmpty(this.E) ? qf6.M0(2131742467, null) : this.E;
        }
        x5d x5dVar = this.a;
        return x5dVar == null ? "" : x5dVar.g == 6 ? x5dVar.e : mhc.r(ah7.s1(x5dVar.a).X1(Long.valueOf(this.a.c)));
    }
}
