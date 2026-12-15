// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class z42 extends cg9 {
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

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        switch (this.c) {
            case 0:
                if (eh9Var.f != 1) {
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

    @Override // ig9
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

    @Override // ig9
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

    @Override // ig9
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

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                h52 h52Var = (h52) obj;
                int i2 = eh9Var.f;
                View view = eh9Var.a;
                if (i2 == 0) {
                    vl5 vl5Var = (vl5) view;
                    if (!h52Var.q0) {
                        vl5Var.setText(hi6.M0(2131746010, null));
                        break;
                    } else {
                        vl5Var.setText(hi6.M0(2131746009, null));
                        break;
                    }
                } else if (i2 == 1) {
                    a52 E = E(i);
                    ioa ioaVar = (ioa) view;
                    int i3 = E.a;
                    if (i3 != 0) {
                        ioaVar.d(E.b, E.c, null, null, i3, i != this.e.size() - 1);
                    } else {
                        ioaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                    }
                    File file = E.f;
                    if (file == null) {
                        ioaVar.b(false, !h52Var.j0);
                        break;
                    } else {
                        ioaVar.b(h52Var.g0.containsKey(file.toString()), !h52Var.j0);
                        break;
                    }
                }
                break;
            default:
                x03 x03Var = (x03) this.e.get(i);
                uwb uwbVar = (uwb) eh9Var.a;
                CharSequence m = qy3.m(b13.b0(x03Var), uwbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((b13) obj).h) {
                    str = "+" + x03Var.c;
                }
                uwbVar.c(m, str, false, false);
                break;
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View vl5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                yxb yxbVar = ((h52) this.n).c;
                if (i == 0) {
                    vl5Var = new vl5(context, yxbVar);
                } else if (i == 1) {
                    vl5Var = new ioa(1, yxbVar, context);
                } else if (i != 2) {
                    vl5Var = new View(context);
                    vl5Var.setTag(-33024);
                } else {
                    vl5Var = new zla(context, (ps9) null);
                }
                return new nf9(vl5Var);
            default:
                return new nf9(b13.a0(context));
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
