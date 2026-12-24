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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class yuc extends uo9 {
    public di6 i3;
    public final suc j3;
    public m76 k3;
    public boolean l3;
    public boolean m3;
    public boolean n3;
    public vp9 o3;
    public boolean p3;

    public yuc(Context context, int i, int i2, boolean z, dyc dycVar, iyc iycVar, jyc jycVar, h8c h8cVar, int i3, int i4) {
        super(context, h8cVar);
        this.p3 = true;
        byte b = 0;
        if (i3 == -1) {
            dk2 dk2Var = new dk2(this, i4);
            this.i3 = dk2Var;
            setLayoutManager(dk2Var);
        } else {
            vuc vucVar = new vuc(this, i3, b);
            vucVar.O = new wuc(this, vucVar, b);
            this.i3 = vucVar;
            setLayoutManager(vucVar);
        }
        suc sucVar = new suc(this, context, i, i2, z, dycVar, h8cVar);
        this.j3 = sucVar;
        setAdapter(sucVar);
        if (iycVar != null) {
            setOnItemClickListener(new l9a((Object) this, (Object) iycVar, (byte) 23));
        }
        if (jycVar != null) {
            setOnItemLongClickListener(new l9a((Object) this, (Object) jycVar, (byte) 24));
        }
        xuc xucVar = new xuc(this);
        xucVar.m = false;
        xucVar.C = false;
        xucVar.o(m93.h);
        xucVar.n(350L);
        setItemAnimator(xucVar);
    }

    @Override // uo9
    public final void A1(int i, float f, boolean z) {
        B1(new c52(this, (byte) 12), new vb((byte) 13), i, f, z);
    }

    public final void H1(boolean z) {
        if (this.n3 == z) {
            return;
        }
        this.n3 = z;
        this.j3.R = z;
        cn.e0(this, new fz9(this, (byte) 27));
    }

    public final int I1(int i) {
        int i2 = 0;
        while (true) {
            suc sucVar = this.j3;
            if (i2 >= sucVar.H.size()) {
                return -1;
            }
            htc G = sucVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View J1(int i) {
        int i2 = 0;
        while (true) {
            suc sucVar = this.j3;
            if (i2 >= sucVar.H.size()) {
                i2 = -1;
                break;
            }
            htc G = sucVar.G(i2);
            if (G != null && G.d == i) {
                break;
            }
            i2++;
        }
        return b1(i2);
    }

    public final View K1(Object obj) {
        int i = 0;
        while (true) {
            suc sucVar = this.j3;
            if (i >= sucVar.H.size()) {
                i = -1;
                break;
            }
            htc G = sucVar.G(i);
            if (G != null && G.H == obj) {
                break;
            }
            i++;
        }
        return b1(i);
    }

    public boolean L1() {
        return false;
    }

    public final void M1(dyc dycVar, boolean z) {
        this.m3 = z;
        m76 m76Var = new m76(new k40(this, (byte) 8));
        this.k3 = m76Var;
        m76Var.h(this);
        this.j3.Q = dycVar;
    }

    @Override // uo9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!h1()) {
            suc sucVar = this.j3;
            ArrayList arrayList = sucVar.K;
            for (int i = 0; i < arrayList.size(); i++) {
                puc pucVar = (puc) arrayList.get(i);
                int i2 = pucVar.b;
                if (i2 >= 0) {
                    int i3 = pucVar.a;
                    int u0 = l8c.u0(sucVar.n ? l8c.b5 : l8c.X5, sucVar.x);
                    if (i2 >= i3 && i3 >= 0 && i2 >= 0) {
                        int i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        int i5 = TLObject.FLAG_31;
                        for (int i6 = 0; i6 < getChildCount(); i6++) {
                            View childAt = getChildAt(i6);
                            if (childAt != null) {
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= i3 && U <= i2) {
                                    i4 = Math.min(top, i4);
                                    i5 = Math.max((int) ((childAt.getAlpha() * childAt.getHeight()) + top), i5);
                                }
                            }
                        }
                        if (i4 < i5) {
                            Paint paint = this.w2;
                            if (paint == null) {
                                paint = new Paint(1);
                                this.w2 = paint;
                            }
                            paint.setColor(u0);
                            canvas.drawRect(0.0f, i4, getWidth(), i5, this.w2);
                        }
                    }
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    public int getSpanCount() {
        di6 di6Var = this.i3;
        if (di6Var instanceof df4) {
            return ((df4) di6Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.p3 = z;
    }

    public void setSpanCount(int i) {
        di6 di6Var = this.i3;
        if (di6Var instanceof df4) {
            ((df4) di6Var).x1(i);
            return;
        }
        if (di6Var == null || i == -1) {
            return;
        }
        getContext();
        byte b = 1;
        vuc vucVar = new vuc(this, i, b);
        vucVar.O = new wuc(this, vucVar, b);
        this.i3 = vucVar;
        setLayoutManager(vucVar);
    }

    public void N1() {
    }

    public void O1() {
    }

    public void S1() {
    }

    public void P1(vp9 vp9Var) {
    }

    public void Q1(vp9 vp9Var) {
    }

    public void R1(vp9 vp9Var) {
    }

    public yuc(Context context, int i, int i2, boolean z, dyc dycVar, iyc iycVar, jyc jycVar, h8c h8cVar) {
        this(context, i, i2, z, dycVar, iycVar, jycVar, h8cVar, -1, 1);
    }

    public yuc(e eVar, dyc dycVar, iyc iycVar, jyc jycVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, dycVar, iycVar, jycVar, eVar.getResourceProvider());
    }
}
