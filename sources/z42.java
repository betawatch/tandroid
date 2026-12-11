// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class z42 extends xe9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final /* synthetic */ Object n;

    public z42(o03 o03Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = o03Var;
        this.f = new ArrayList();
        this.d = context;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                this.f.add((k03) it2.next());
            }
        }
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        switch (this.c) {
            case 0:
                if (zf9Var.f != 1) {
                }
                break;
        }
        return true;
    }

    public final a52 E(int i) {
        int j;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (a52) arrayList2.get(i);
        }
        if (!this.f.isEmpty() || arrayList.isEmpty() || i == size || i == size + 1 || (j = ku2.j(2, i, arrayList2)) >= arrayList.size()) {
            return null;
        }
        return (a52) arrayList.get(j);
    }

    @Override // df9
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

    @Override // df9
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

    @Override // df9
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((h52) this.n).l0();
                break;
            default:
                super.f();
                break;
        }
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                h52 h52Var = (h52) obj;
                int i2 = zf9Var.f;
                View view = zf9Var.a;
                if (i2 == 0) {
                    yk5 yk5Var = (yk5) view;
                    if (!h52Var.q0) {
                        yk5Var.setText(jh6.M0(2131746026, null));
                        break;
                    } else {
                        yk5Var.setText(jh6.M0(2131746025, null));
                        break;
                    }
                } else if (i2 == 1) {
                    a52 E = E(i);
                    wma wmaVar = (wma) view;
                    int i3 = E.a;
                    if (i3 != 0) {
                        wmaVar.d(E.b, E.c, null, null, i3, i != this.e.size() - 1);
                    } else {
                        wmaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                    }
                    File file = E.f;
                    if (file == null) {
                        wmaVar.b(false, !h52Var.j0);
                        break;
                    } else {
                        wmaVar.b(h52Var.g0.containsKey(file.toString()), !h52Var.j0);
                        break;
                    }
                }
                break;
            default:
                k03 k03Var = (k03) this.e.get(i);
                avb avbVar = (avb) zf9Var.a;
                CharSequence m = ay3.m(o03.b0(k03Var), avbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((o03) obj).h) {
                    str = "+" + k03Var.c;
                }
                avbVar.c(m, str, false, false);
                break;
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View yk5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                ewb ewbVar = ((h52) this.n).c;
                if (i == 0) {
                    yk5Var = new yk5(context, ewbVar);
                } else if (i == 1) {
                    yk5Var = new wma(1, ewbVar, context);
                } else if (i != 2) {
                    yk5Var = new View(context);
                    yk5Var.setTag(-33024);
                } else {
                    yk5Var = new mka(context, (gp9) null);
                }
                return new ie9(yk5Var);
            default:
                return new ie9(o03.a0(context));
        }
    }

    public z42(h52 h52Var, Context context) {
        this.c = (byte) 0;
        this.n = h52Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
