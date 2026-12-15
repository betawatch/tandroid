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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class wjc extends dg9 {
    public nb6 g3;
    public final rjc h3;
    public y06 i3;
    public boolean j3;
    public boolean k3;
    public boolean l3;
    public eh9 m3;
    public boolean n3;

    public wjc(Context context, int i, int i2, boolean z, qmc qmcVar, vmc vmcVar, wmc wmcVar, yxb yxbVar, int i3, int i4) {
        super(context, yxbVar);
        byte b = 1;
        this.n3 = true;
        byte b2 = 0;
        if (i3 == -1) {
            wh2 wh2Var = new wh2(this, i4);
            this.g3 = wh2Var;
            setLayoutManager(wh2Var);
        } else {
            ujc ujcVar = new ujc(this, i3, b2);
            ujcVar.O = new jqa(this, ujcVar, b);
            this.g3 = ujcVar;
            setLayoutManager(ujcVar);
        }
        rjc rjcVar = new rjc(this, context, i, i2, z, qmcVar, yxbVar);
        this.h3 = rjcVar;
        setAdapter(rjcVar);
        if (vmcVar != null) {
            setOnItemClickListener(new x0a(this, vmcVar, (byte) 21));
        }
        if (wmcVar != null) {
            setOnItemLongClickListener(new x0a(this, wmcVar, (byte) 22));
        }
        vjc vjcVar = new vjc(this);
        vjcVar.m = false;
        vjcVar.C = false;
        vjcVar.o(f73.h);
        vjcVar.n(350L);
        setItemAnimator(vjcVar);
    }

    public final void G1(boolean z) {
        if (this.l3 == z) {
            return;
        }
        this.l3 = z;
        this.h3.O = z;
        bm.e0(this, new hp9(this, (byte) 25));
    }

    public final int H1(int i) {
        int i2 = 0;
        while (true) {
            rjc rjcVar = this.h3;
            if (i2 >= rjcVar.E.size()) {
                return -1;
            }
            gic G = rjcVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View I1(int i) {
        int i2 = 0;
        while (true) {
            rjc rjcVar = this.h3;
            if (i2 >= rjcVar.E.size()) {
                i2 = -1;
                break;
            }
            gic G = rjcVar.G(i2);
            if (G != null && G.d == i) {
                break;
            }
            i2++;
        }
        return a1(i2);
    }

    public final View J1(Object obj) {
        int i = 0;
        while (true) {
            rjc rjcVar = this.h3;
            if (i >= rjcVar.E.size()) {
                i = -1;
                break;
            }
            gic G = rjcVar.G(i);
            if (G != null && G.H == obj) {
                break;
            }
            i++;
        }
        return a1(i);
    }

    public boolean K1() {
        return false;
    }

    public final void L1(qmc qmcVar, boolean z) {
        this.k3 = z;
        y06 y06Var = new y06(new z20(this, (byte) 8));
        this.i3 = y06Var;
        y06Var.h(this);
        this.h3.N = qmcVar;
    }

    @Override // dg9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!g1()) {
            rjc rjcVar = this.h3;
            ArrayList arrayList = rjcVar.H;
            for (int i = 0; i < arrayList.size(); i++) {
                ojc ojcVar = (ojc) arrayList.get(i);
                int i2 = ojcVar.b;
                if (i2 >= 0) {
                    int i3 = ojcVar.a;
                    int u0 = cyb.u0(rjcVar.n ? cyb.b5 : cyb.X5, rjcVar.x);
                    if (i2 >= i3 && i3 >= 0 && i2 >= 0) {
                        int i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        int i5 = TLObject.FLAG_31;
                        for (int i6 = 0; i6 < getChildCount(); i6++) {
                            View childAt = getChildAt(i6);
                            if (childAt != null) {
                                int T = RecyclerView.T(childAt);
                                int top = childAt.getTop();
                                if (T >= i3 && T <= i2) {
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
                            paint.setColor(u0);
                            canvas.drawRect(0.0f, i4, getWidth(), i5, this.t2);
                        }
                    }
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    public int getSpanCount() {
        nb6 nb6Var = this.g3;
        if (nb6Var instanceof oa4) {
            return ((oa4) nb6Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.n3 = z;
    }

    public void setSpanCount(int i) {
        nb6 nb6Var = this.g3;
        if (nb6Var instanceof oa4) {
            ((oa4) nb6Var).x1(i);
            return;
        }
        if (nb6Var == null || i == -1) {
            return;
        }
        getContext();
        ujc ujcVar = new ujc(this, i, (byte) 1);
        ujcVar.O = new jqa(this, ujcVar, (byte) 2);
        this.g3 = ujcVar;
        setLayoutManager(ujcVar);
    }

    @Override // dg9
    public final void z1(int i, float f, boolean z) {
        A1(new d32(this, (byte) 12), new vb((byte) 13), i, f, z);
    }

    public void M1() {
    }

    public void N1() {
    }

    public void O1(eh9 eh9Var) {
    }

    public void P1(eh9 eh9Var) {
    }

    public void Q1(eh9 eh9Var) {
    }

    public void R1() {
    }

    public wjc(Context context, int i, int i2, boolean z, qmc qmcVar, vmc vmcVar, wmc wmcVar, yxb yxbVar) {
        this(context, i, i2, z, qmcVar, vmcVar, wmcVar, yxbVar, -1, 1);
    }

    public wjc(e eVar, qmc qmcVar, vmc vmcVar, wmc wmcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, qmcVar, vmcVar, wmcVar, eVar.getResourceProvider());
    }
}
