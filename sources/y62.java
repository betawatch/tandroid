// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class y62 extends to9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final /* synthetic */ Object n;

    public y62(i33 i33Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = i33Var;
        this.f = new ArrayList();
        this.d = context;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                this.f.add((e33) it2.next());
            }
        }
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        switch (this.c) {
            case 0:
                if (vp9Var.f != 1) {
                }
                break;
        }
        return true;
    }

    public final z62 E(int i) {
        int l;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (z62) arrayList2.get(i);
        }
        if (!this.f.isEmpty() || arrayList.isEmpty() || i == size || i == size + 1 || (l = ax2.l(2, i, arrayList2)) >= arrayList.size()) {
            return null;
        }
        return (z62) arrayList.get(l);
    }

    @Override // zo9
    public final int b() {
        switch (this.c) {
            case 0:
                ArrayList arrayList = (ArrayList) this.h;
                int size = this.e.size();
                if (this.f.isEmpty() && !arrayList.isEmpty()) {
                    size += arrayList.size() + 2;
                }
                return size + 1;
            default:
                ArrayList arrayList2 = this.e;
                if (arrayList2 == null) {
                    return 0;
                }
                return arrayList2.size();
        }
    }

    @Override // zo9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                if (i == b() - 1) {
                    return 3;
                }
                int size = this.e.size();
                if (i == size) {
                    return 2;
                }
                return i != size + 1 ? 1 : 0;
            default:
                return 0;
        }
    }

    @Override // zo9
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((g72) this.n).l0();
                break;
            default:
                super.f();
                break;
        }
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                g72 g72Var = (g72) obj;
                int i2 = vp9Var.f;
                View view = vp9Var.a;
                if (i2 == 0) {
                    xr5 xr5Var = (xr5) view;
                    if (!g72Var.t0) {
                        xr5Var.setText(xo6.M0(2131745929, null));
                        break;
                    } else {
                        xr5Var.setText(xo6.M0(2131745928, null));
                        break;
                    }
                } else if (i2 == 1) {
                    z62 E = E(i);
                    aya ayaVar = (aya) view;
                    int i3 = E.a;
                    if (i3 != 0) {
                        ayaVar.d(E.b, E.c, null, null, i3, i != this.e.size() - 1);
                    } else {
                        ayaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                    }
                    File file = E.f;
                    if (file == null) {
                        ayaVar.b(false, !g72Var.m0);
                        break;
                    } else {
                        ayaVar.b(g72Var.j0.containsKey(file.toString()), !g72Var.m0);
                        break;
                    }
                }
                break;
            default:
                e33 e33Var = (e33) this.e.get(i);
                b7c b7cVar = (b7c) vp9Var.a;
                CharSequence m = u24.m(i33.h0(e33Var), b7cVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((i33) obj).h) {
                    str = "+" + e33Var.c;
                }
                b7cVar.c(m, str, false, false);
                break;
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View xr5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                h8c h8cVar = ((g72) this.n).c;
                if (i == 0) {
                    xr5Var = new xr5(context, h8cVar);
                } else if (i == 1) {
                    xr5Var = new aya(1, h8cVar, context);
                } else if (i != 2) {
                    xr5Var = new View(context);
                    xr5Var.setTag(-33024);
                } else {
                    xr5Var = new qva(context, (dg9) null);
                }
                return new eo9(xr5Var);
            default:
                return new eo9(i33.g0(context));
        }
    }

    public y62(g72 g72Var, Context context) {
        this.c = (byte) 0;
        this.n = g72Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
