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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class whc extends ye9 {
    public pa6 g3;
    public final rhc h3;
    public a06 i3;
    public boolean j3;
    public boolean k3;
    public boolean l3;
    public zf9 m3;
    public boolean n3;

    public whc(Context context, int i, int i2, boolean z, qkc qkcVar, vkc vkcVar, wkc wkcVar, ewb ewbVar, int i3, int i4) {
        super(context, ewbVar);
        byte b = 1;
        this.n3 = true;
        byte b2 = 0;
        if (i3 == -1) {
            mh2 mh2Var = new mh2(this, i4);
            this.g3 = mh2Var;
            setLayoutManager(mh2Var);
        } else {
            uhc uhcVar = new uhc(this, i3, b2);
            uhcVar.O = new xoa(this, uhcVar, b);
            this.g3 = uhcVar;
            setLayoutManager(uhcVar);
        }
        rhc rhcVar = new rhc(this, context, i, i2, z, qkcVar, ewbVar);
        this.h3 = rhcVar;
        setAdapter(rhcVar);
        if (vkcVar != null) {
            setOnItemClickListener(new n4a(this, vkcVar, (byte) 19));
        }
        if (wkcVar != null) {
            setOnItemLongClickListener(new n4a(this, wkcVar, (byte) 20));
        }
        vhc vhcVar = new vhc(this);
        vhcVar.m = false;
        vhcVar.C = false;
        vhcVar.o(r63.h);
        vhcVar.n(350L);
        setItemAnimator(vhcVar);
    }

    public final void G1(boolean z) {
        if (this.l3 == z) {
            return;
        }
        this.l3 = z;
        this.h3.O = z;
        am.e0(this, new ox9(this, (byte) 23));
    }

    public final int H1(int i) {
        int i2 = 0;
        while (true) {
            rhc rhcVar = this.h3;
            if (i2 >= rhcVar.E.size()) {
                return -1;
            }
            ggc G = rhcVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View I1(int i) {
        int i2 = 0;
        while (true) {
            rhc rhcVar = this.h3;
            if (i2 >= rhcVar.E.size()) {
                i2 = -1;
                break;
            }
            ggc G = rhcVar.G(i2);
            if (G != null && G.d == i) {
                break;
            }
            i2++;
        }
        return Z0(i2);
    }

    public final View J1(Object obj) {
        int i = 0;
        while (true) {
            rhc rhcVar = this.h3;
            if (i >= rhcVar.E.size()) {
                i = -1;
                break;
            }
            ggc G = rhcVar.G(i);
            if (G != null && G.H == obj) {
                break;
            }
            i++;
        }
        return Z0(i);
    }

    public boolean K1() {
        return false;
    }

    public final void L1(qkc qkcVar, boolean z) {
        this.k3 = z;
        a06 a06Var = new a06(new z20(this, (byte) 8));
        this.i3 = a06Var;
        a06Var.h(this);
        this.h3.N = qkcVar;
    }

    @Override // ye9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!g1()) {
            rhc rhcVar = this.h3;
            ArrayList arrayList = rhcVar.H;
            for (int i = 0; i < arrayList.size(); i++) {
                ohc ohcVar = (ohc) arrayList.get(i);
                int i2 = ohcVar.b;
                if (i2 >= 0) {
                    int i3 = ohcVar.a;
                    int w0 = jwb.w0(rhcVar.n ? jwb.h5 : jwb.d6, rhcVar.x);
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
                            paint.setColor(w0);
                            canvas.drawRect(0.0f, i4, getWidth(), i5, this.t2);
                        }
                    }
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    public int getSpanCount() {
        pa6 pa6Var = this.g3;
        if (pa6Var instanceof y94) {
            return ((y94) pa6Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.n3 = z;
    }

    public void setSpanCount(int i) {
        pa6 pa6Var = this.g3;
        if (pa6Var instanceof y94) {
            ((y94) pa6Var).x1(i);
            return;
        }
        if (pa6Var == null || i == -1) {
            return;
        }
        getContext();
        uhc uhcVar = new uhc(this, i, (byte) 1);
        uhcVar.O = new xoa(this, uhcVar, (byte) 2);
        this.g3 = uhcVar;
        setLayoutManager(uhcVar);
    }

    @Override // ye9
    public final void z1(int i, float f, boolean z) {
        A1(new d32(this, (byte) 12), new ub((byte) 13), i, f, z);
    }

    public void M1() {
    }

    public void N1() {
    }

    public void O1(zf9 zf9Var) {
    }

    public void P1(zf9 zf9Var) {
    }

    public void Q1(zf9 zf9Var) {
    }

    public void R1() {
    }

    public whc(Context context, int i, int i2, boolean z, qkc qkcVar, vkc vkcVar, wkc wkcVar, ewb ewbVar) {
        this(context, i, i2, z, qkcVar, vkcVar, wkcVar, ewbVar, -1, 1);
    }

    public whc(e eVar, qkc qkcVar, vkc vkcVar, wkc wkcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, qkcVar, vkcVar, wkcVar, eVar.getResourceProvider());
    }
}
