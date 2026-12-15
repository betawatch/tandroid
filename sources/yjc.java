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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class yjc extends eg9 {
    public ob6 g3;
    public final tjc h3;
    public z06 i3;
    public boolean j3;
    public boolean k3;
    public boolean l3;
    public fh9 m3;
    public boolean n3;

    public yjc(Context context, int i, int i2, boolean z, smc smcVar, xmc xmcVar, ymc ymcVar, ayb aybVar, int i3, int i4) {
        super(context, aybVar);
        byte b = 1;
        this.n3 = true;
        byte b2 = 0;
        if (i3 == -1) {
            wh2 wh2Var = new wh2(this, i4);
            this.g3 = wh2Var;
            setLayoutManager(wh2Var);
        } else {
            wjc wjcVar = new wjc(this, i3, b2);
            wjcVar.O = new kqa(this, wjcVar, b);
            this.g3 = wjcVar;
            setLayoutManager(wjcVar);
        }
        tjc tjcVar = new tjc(this, context, i, i2, z, smcVar, aybVar);
        this.h3 = tjcVar;
        setAdapter(tjcVar);
        if (xmcVar != null) {
            setOnItemClickListener(new y0a(this, xmcVar, (byte) 21));
        }
        if (ymcVar != null) {
            setOnItemLongClickListener(new y0a(this, ymcVar, (byte) 22));
        }
        xjc xjcVar = new xjc(this);
        xjcVar.m = false;
        xjcVar.C = false;
        xjcVar.o(f73.h);
        xjcVar.n(350L);
        setItemAnimator(xjcVar);
    }

    public final void G1(boolean z) {
        if (this.l3 == z) {
            return;
        }
        this.l3 = z;
        this.h3.O = z;
        bm.e0(this, new ip9(this, (byte) 25));
    }

    public final int H1(int i) {
        int i2 = 0;
        while (true) {
            tjc tjcVar = this.h3;
            if (i2 >= tjcVar.E.size()) {
                return -1;
            }
            iic G = tjcVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View I1(int i) {
        int i2 = 0;
        while (true) {
            tjc tjcVar = this.h3;
            if (i2 >= tjcVar.E.size()) {
                i2 = -1;
                break;
            }
            iic G = tjcVar.G(i2);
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
            tjc tjcVar = this.h3;
            if (i >= tjcVar.E.size()) {
                i = -1;
                break;
            }
            iic G = tjcVar.G(i);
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

    public final void L1(smc smcVar, boolean z) {
        this.k3 = z;
        z06 z06Var = new z06(new z20(this, (byte) 8));
        this.i3 = z06Var;
        z06Var.h(this);
        this.h3.N = smcVar;
    }

    @Override // eg9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!g1()) {
            tjc tjcVar = this.h3;
            ArrayList arrayList = tjcVar.H;
            for (int i = 0; i < arrayList.size(); i++) {
                qjc qjcVar = (qjc) arrayList.get(i);
                int i2 = qjcVar.b;
                if (i2 >= 0) {
                    int i3 = qjcVar.a;
                    int u0 = eyb.u0(tjcVar.n ? eyb.b5 : eyb.X5, tjcVar.x);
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
        ob6 ob6Var = this.g3;
        if (ob6Var instanceof pa4) {
            return ((pa4) ob6Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.n3 = z;
    }

    public void setSpanCount(int i) {
        ob6 ob6Var = this.g3;
        if (ob6Var instanceof pa4) {
            ((pa4) ob6Var).x1(i);
            return;
        }
        if (ob6Var == null || i == -1) {
            return;
        }
        getContext();
        wjc wjcVar = new wjc(this, i, (byte) 1);
        wjcVar.O = new kqa(this, wjcVar, (byte) 2);
        this.g3 = wjcVar;
        setLayoutManager(wjcVar);
    }

    @Override // eg9
    public final void z1(int i, float f, boolean z) {
        A1(new d32(this, (byte) 12), new vb((byte) 13), i, f, z);
    }

    public void M1() {
    }

    public void N1() {
    }

    public void O1(fh9 fh9Var) {
    }

    public void P1(fh9 fh9Var) {
    }

    public void Q1(fh9 fh9Var) {
    }

    public void R1() {
    }

    public yjc(Context context, int i, int i2, boolean z, smc smcVar, xmc xmcVar, ymc ymcVar, ayb aybVar) {
        this(context, i, i2, z, smcVar, xmcVar, ymcVar, aybVar, -1, 1);
    }

    public yjc(e eVar, smc smcVar, xmc xmcVar, ymc ymcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, smcVar, xmcVar, ymcVar, eVar.getResourceProvider());
    }
}
