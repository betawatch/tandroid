// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class vec extends ub9 {
    public a86 f3;
    public final qec g3;
    public nx5 h3;
    public boolean i3;
    public boolean j3;
    public boolean k3;
    public zc9 l3;
    public boolean m3;

    public vec(Context context, int i, int i2, boolean z, ohc ohcVar, thc thcVar, uhc uhcVar, atb atbVar, int i3, int i4) {
        super(context, atbVar);
        byte b = 1;
        this.m3 = true;
        byte b2 = 0;
        if (i3 == -1) {
            rg2 rg2Var = new rg2(this, i4);
            this.f3 = rg2Var;
            setLayoutManager(rg2Var);
        } else {
            tec tecVar = new tec(this, i3, b2);
            tecVar.O = new zla(this, tecVar, b);
            this.f3 = tecVar;
            setLayoutManager(tecVar);
        }
        qec qecVar = new qec(this, context, i, i2, z, ohcVar, atbVar);
        this.g3 = qecVar;
        setAdapter(qecVar);
        if (thcVar != null) {
            setOnItemClickListener(new u1a(this, thcVar, (byte) 18));
        }
        if (uhcVar != null) {
            setOnItemLongClickListener(new u1a(this, uhcVar, (byte) 19));
        }
        uec uecVar = new uec(this);
        uecVar.m = false;
        uecVar.C = false;
        uecVar.o(q53.h);
        uecVar.n(350L);
        setItemAnimator(uecVar);
    }

    public final void F1(boolean z) {
        if (this.k3 == z) {
            return;
        }
        this.k3 = z;
        this.g3.O = z;
        gl.e0(this, new lm9(this, (byte) 23));
    }

    public final int G1(int i) {
        int i2 = 0;
        while (true) {
            qec qecVar = this.g3;
            if (i2 >= qecVar.E.size()) {
                return -1;
            }
            hdc G = qecVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View H1(int i) {
        int i2 = 0;
        while (true) {
            qec qecVar = this.g3;
            if (i2 >= qecVar.E.size()) {
                i2 = -1;
                break;
            }
            hdc G = qecVar.G(i2);
            if (G != null && G.d == i) {
                break;
            }
            i2++;
        }
        return Y0(i2);
    }

    public final View I1(Object obj) {
        int i = 0;
        while (true) {
            qec qecVar = this.g3;
            if (i >= qecVar.E.size()) {
                i = -1;
                break;
            }
            hdc G = qecVar.G(i);
            if (G != null && G.H == obj) {
                break;
            }
            i++;
        }
        return Y0(i);
    }

    public boolean J1() {
        return false;
    }

    public final void K1(ohc ohcVar, boolean z) {
        this.j3 = z;
        nx5 nx5Var = new nx5(new c20(this, (byte) 8));
        this.h3 = nx5Var;
        nx5Var.h(this);
        this.g3.N = ohcVar;
    }

    @Override // ub9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!g1()) {
            qec qecVar = this.g3;
            ArrayList arrayList = qecVar.H;
            for (int i = 0; i < arrayList.size(); i++) {
                nec necVar = (nec) arrayList.get(i);
                int i2 = necVar.b;
                if (i2 >= 0) {
                    int i3 = necVar.a;
                    int v0 = etb.v0(qecVar.n ? etb.h5 : etb.d6, qecVar.x);
                    if (i2 >= i3 && i3 >= 0 && i2 >= 0) {
                        int i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        int i5 = TLObject.FLAG_31;
                        for (int i6 = 0; i6 < getChildCount(); i6++) {
                            View childAt = getChildAt(i6);
                            if (childAt != null) {
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= i3 && S <= i2) {
                                    i4 = Math.min(top, i4);
                                    i5 = Math.max((int) ((childAt.getAlpha() * childAt.getHeight()) + top), i5);
                                }
                            }
                        }
                        if (i4 < i5) {
                            Paint paint = this.t2;
                            if (paint == null) {
                                paint = new Paint(1);
                                this.t2 = paint;
                            }
                            paint.setColor(v0);
                            canvas.drawRect(0.0f, i4, getWidth(), i5, this.t2);
                        }
                    }
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    public int getSpanCount() {
        a86 a86Var = this.f3;
        if (a86Var instanceof w84) {
            return ((w84) a86Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.m3 = z;
    }

    public void setSpanCount(int i) {
        a86 a86Var = this.f3;
        if (a86Var instanceof w84) {
            ((w84) a86Var).x1(i);
            return;
        }
        if (a86Var == null || i == -1) {
            return;
        }
        getContext();
        tec tecVar = new tec(this, i, (byte) 1);
        tecVar.O = new zla(this, tecVar, (byte) 2);
        this.f3 = tecVar;
        setLayoutManager(tecVar);
    }

    @Override // ub9
    public final void y1(int i, float f, boolean z) {
        z1(new l22(this, (byte) 11), new rb((byte) 13), i, f, z);
    }

    public void L1() {
    }

    public void M1() {
    }

    public void Q1() {
    }

    public void N1(zc9 zc9Var) {
    }

    public void O1(zc9 zc9Var) {
    }

    public void P1(zc9 zc9Var) {
    }

    public vec(Context context, int i, int i2, boolean z, ohc ohcVar, thc thcVar, uhc uhcVar, atb atbVar) {
        this(context, i, i2, z, ohcVar, thcVar, uhcVar, atbVar, -1, 1);
    }

    public vec(e eVar, ohc ohcVar, thc thcVar, uhc uhcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, ohcVar, thcVar, uhcVar, eVar.getResourceProvider());
    }
}
