// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class y82 extends cg9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final /* synthetic */ a92 f;

    public y82(a92 a92Var, Context context) {
        this.f = a92Var;
        this.c = context;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return eh9Var.f == 0;
    }

    @Override // ig9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // ig9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // ig9
    public final void f() {
        super.f();
        this.f.e0();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(eh9 eh9Var, int i) {
        Object obj;
        if (eh9Var.f != 0) {
            return;
        }
        y99 y99Var = (y99) eh9Var.a;
        boolean z = i != b() + (-2);
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                obj = arrayList.get(i2);
                if (obj instanceof ca9) {
                    return;
                }
                ca9 ca9Var = (ca9) obj;
                y99Var.a(ca9Var, this.e, z);
                y99Var.d.a(this.f.N.contains(Integer.valueOf(ca9Var.a)), false);
                return;
            }
        }
        obj = null;
        if (obj instanceof ca9) {
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View y99Var;
        Context context = this.c;
        if (i == 0) {
            y99Var = new y99(this.f.c, context, false);
        } else if (i != 1) {
            y99Var = new View(context);
            y99Var.setTag(-33024);
        } else {
            y99Var = new View(context);
            y99Var.setLayoutParams(new qg9(-1, bm.M(56.0f)));
            y99Var.setTag(-33024);
        }
        return new nf9(y99Var);
    }
}
