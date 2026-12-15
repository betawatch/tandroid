// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class z42 extends fg9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final /* synthetic */ Object n;

    public z42(b13 b13Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = b13Var;
        this.f = new ArrayList();
        this.d = context;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                this.f.add((x03) it2.next());
            }
        }
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        switch (this.c) {
            case 0:
                if (hh9Var.f != 1) {
                }
                break;
        }
        return true;
    }

    public final a52 E(int i) {
        int i2;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (a52) arrayList2.get(i);
        }
        if (!this.f.isEmpty() || arrayList.isEmpty() || i == size || i == size + 1 || (i2 = zu2.i(2, i, arrayList2)) >= arrayList.size()) {
            return null;
        }
        return (a52) arrayList.get(i2);
    }

    @Override // lg9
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

    @Override // lg9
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

    @Override // lg9
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((h52) this.n).m0();
                break;
            default:
                super.f();
                break;
        }
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                h52 h52Var = (h52) obj;
                int i2 = hh9Var.f;
                View view = hh9Var.a;
                if (i2 == 0) {
                    yl5 yl5Var = (yl5) view;
                    if (!h52Var.q0) {
                        yl5Var.setText(ki6.M0(2131746010, null));
                        break;
                    } else {
                        yl5Var.setText(ki6.M0(2131746009, null));
                        break;
                    }
                } else if (i2 == 1) {
                    a52 E = E(i);
                    loa loaVar = (loa) view;
                    int i3 = E.a;
                    if (i3 != 0) {
                        loaVar.d(E.b, E.c, null, null, i3, i != this.e.size() - 1);
                    } else {
                        loaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                    }
                    File file = E.f;
                    if (file == null) {
                        loaVar.b(false, !h52Var.j0);
                        break;
                    } else {
                        loaVar.b(h52Var.g0.containsKey(file.toString()), !h52Var.j0);
                        break;
                    }
                }
                break;
            default:
                x03 x03Var = (x03) this.e.get(i);
                ywb ywbVar = (ywb) hh9Var.a;
                CharSequence m = ry3.m(b13.b0(x03Var), ywbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((b13) obj).h) {
                    str = "+" + x03Var.c;
                }
                ywbVar.c(m, str, false, false);
                break;
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View yl5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                cyb cybVar = ((h52) this.n).c;
                if (i == 0) {
                    yl5Var = new yl5(context, cybVar);
                } else if (i == 1) {
                    yl5Var = new loa(1, cybVar, context);
                } else if (i != 2) {
                    yl5Var = new View(context);
                    yl5Var.setTag(-33024);
                } else {
                    yl5Var = new cma(context, (ss9) null);
                }
                return new qf9(yl5Var);
            default:
                return new qf9(b13.a0(context));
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
