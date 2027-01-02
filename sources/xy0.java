// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class xy0 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public String E;
    public Bitmap F;
    public boolean G;
    public String H;
    public float I;
    public l J;
    public ct0 K;
    public boolean L;
    public g8g a;
    public ow0 b;
    public k c;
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
    public yq w;
    public String x;
    public boolean y;
    public boolean z;

    public final void a() {
        try {
            ow0 ow0Var = this.b;
            if (ow0Var != null) {
                ow0Var.destroy();
                this.b = null;
            }
            l lVar = this.J;
            if (lVar != null) {
                lVar.p();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public String b() {
        if (this.J != null) {
            return TextUtils.isEmpty(this.E) ? md6.M0(2131742173, null) : this.E;
        }
        g8g g8gVar = this.a;
        return g8gVar == null ? "" : g8gVar.g == 6 ? g8gVar.e : hif.r(rd7.w1(g8gVar.a).b2(Long.valueOf(this.a.c)));
    }
}
