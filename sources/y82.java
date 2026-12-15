// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class y82 extends zf9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final /* synthetic */ a92 f;

    public y82(a92 a92Var, Context context) {
        this.f = a92Var;
        this.c = context;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return bh9Var.f == 0;
    }

    @Override // fg9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // fg9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // fg9
    public final void f() {
        super.f();
        this.f.e0();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
        Object obj;
        if (bh9Var.f != 0) {
            return;
        }
        v99 v99Var = (v99) bh9Var.a;
        boolean z = i != b() + (-2);
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                obj = arrayList.get(i2);
                if (obj instanceof z99) {
                    return;
                }
                z99 z99Var = (z99) obj;
                v99Var.a(z99Var, this.e, z);
                v99Var.d.a(this.f.N.contains(Integer.valueOf(z99Var.a)), false);
                return;
            }
        }
        obj = null;
        if (obj instanceof z99) {
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View v99Var;
        Context context = this.c;
        if (i == 0) {
            v99Var = new v99(this.f.c, context, false);
        } else if (i != 1) {
            v99Var = new View(context);
            v99Var.setTag(-33024);
        } else {
            v99Var = new View(context);
            v99Var.setLayoutParams(new ng9(-1, bm.M(56.0f)));
            v99Var.setTag(-33024);
        }
        return new kf9(v99Var);
    }
}
