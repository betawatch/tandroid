// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wa2 extends tn9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final /* synthetic */ ya2 f;

    public wa2(ya2 ya2Var, Context context) {
        this.f = ya2Var;
        this.c = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f == 0;
    }

    @Override // zn9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // zn9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // zn9
    public final void f() {
        super.f();
        this.f.d0();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        Object obj;
        if (vo9Var.f != 0) {
            return;
        }
        qh9 qh9Var = (qh9) vo9Var.a;
        boolean z = i != b() + (-2);
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                obj = arrayList.get(i2);
                if (obj instanceof uh9) {
                    return;
                }
                uh9 uh9Var = (uh9) obj;
                qh9Var.a(uh9Var, this.e, z);
                qh9Var.d.a(this.f.Q.contains(Integer.valueOf(uh9Var.a)), false);
                return;
            }
        }
        obj = null;
        if (obj instanceof uh9) {
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View qh9Var;
        Context context = this.c;
        if (i == 0) {
            qh9Var = new qh9(this.f.c, context, false);
        } else if (i != 1) {
            qh9Var = new View(context);
            qh9Var.setTag(-33024);
        } else {
            qh9Var = new View(context);
            qh9Var.setLayoutParams(new ho9(-1, cn.M(56.0f)));
            qh9Var.setTag(-33024);
        }
        return new en9(qh9Var);
    }
}
