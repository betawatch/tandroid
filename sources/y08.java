// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class y08 extends ae9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y08(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ae9
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((z08) obj).f();
                break;
            case 1:
                td9 td9Var = (td9) obj;
                td9Var.O0(true);
                if (td9Var.r2) {
                    td9Var.r1 = -1;
                    if (td9Var.U1 == null) {
                        td9Var.F1.setEmpty();
                    }
                }
                td9Var.invalidate();
                break;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.l(null);
                recyclerView.v0.f = true;
                boolean z = e21.a;
                recyclerView.d.h("notifyDataSetChanged()");
                recyclerView.q0(true);
                if (!recyclerView.d.g()) {
                    recyclerView.requestLayout();
                    break;
                }
                break;
        }
    }

    @Override // ae9
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                ((z08) this.b).m(i + 1, i2);
                break;
        }
    }

    @Override // ae9
    public final void c(int i, int i2, Object obj) {
        switch (this.a) {
            case 2:
                RecyclerView recyclerView = (RecyclerView) this.b;
                recyclerView.l(null);
                ia iaVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) iaVar.d;
                if (i2 >= 1) {
                    boolean z = e21.a;
                    StringBuilder o = zt2.o("onItemRangeChanged(", i, ", ", i2, ", ");
                    o.append(obj);
                    o.append(")");
                    iaVar.h(o.toString());
                    arrayList.add(iaVar.i(obj, 4, i, i2));
                    iaVar.b |= 4;
                    if (arrayList.size() == 1) {
                        g();
                        break;
                    }
                }
                break;
            default:
                super.c(i, i2, obj);
                break;
        }
    }

    @Override // ae9
    public final void d(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((z08) obj).p(i + 1, i2);
                break;
            case 1:
                td9 td9Var = (td9) obj;
                td9Var.O0(true);
                View view = td9Var.q1;
                if (view != null && view.getAlpha() == 0.0f) {
                    td9Var.r1 = -1;
                    td9Var.l1();
                    break;
                }
                break;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.l(null);
                ia iaVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) iaVar.d;
                if (i2 >= 1) {
                    boolean z = e21.a;
                    iaVar.h("onItemRangeInserted(" + i + ", " + i2 + ")");
                    arrayList.add(iaVar.i(null, 1, i, i2));
                    iaVar.b = iaVar.b | 1;
                    if (arrayList.size() == 1) {
                        g();
                        break;
                    }
                }
                break;
        }
    }

    @Override // ae9
    public final void e(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((z08) obj).m(i + 1, i2 + 2);
                break;
            case 2:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.l(null);
                ia iaVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) iaVar.d;
                if (i != i2) {
                    boolean z = e21.a;
                    iaVar.h("onItemRangeMoved(" + i + ", " + i2 + ", 1)");
                    arrayList.add(iaVar.i(null, 8, i, i2));
                    iaVar.b = iaVar.b | 8;
                    if (arrayList.size() == 1) {
                        g();
                        break;
                    }
                }
                break;
        }
    }

    @Override // ae9
    public final void f(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((z08) obj).q(i + 1, i2);
                break;
            case 1:
                ((td9) obj).O0(true);
                break;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.l(null);
                ia iaVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) iaVar.d;
                if (i2 >= 1) {
                    boolean z = e21.a;
                    iaVar.h("onItemRangeRemoved(" + i + ", " + i2 + ")");
                    arrayList.add(iaVar.i(null, 2, i, i2));
                    iaVar.b = iaVar.b | 2;
                    if (arrayList.size() == 1) {
                        g();
                        break;
                    }
                }
                break;
        }
    }

    public final void g() {
        int[] iArr = RecyclerView.R0;
        RecyclerView recyclerView = (RecyclerView) this.b;
        if (!recyclerView.I || !recyclerView.H) {
            recyclerView.requestLayout();
            return;
        }
        xd9 xd9Var = recyclerView.n;
        WeakHashMap weakHashMap = zoc.a;
        recyclerView.postOnAnimation(xd9Var);
    }
}
