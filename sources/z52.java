// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z52 extends kn9 {
    public final int r = aee.w0;
    public final Context s;
    public final /* synthetic */ f62 w;

    public z52(f62 f62Var, Context context) {
        this.w = f62Var;
        this.s = context;
    }

    @Override // kn9
    public final int M(int i) {
        if (i == 0 || i == R() - 1) {
            return 1;
        }
        int i2 = i - 1;
        int i3 = this.r;
        HashMap hashMap = a03.r(i3).f0;
        ArrayList arrayList = a03.r(i3).g0;
        if (i2 < arrayList.size()) {
            return ((ArrayList) hashMap.get(arrayList.get(i2))).size();
        }
        return 0;
    }

    @Override // kn9
    public final Object O(int i, int i2) {
        if (i == 0) {
            return null;
        }
        int i3 = i - 1;
        int i4 = this.r;
        HashMap hashMap = a03.r(i4).f0;
        ArrayList arrayList = a03.r(i4).g0;
        if (i3 < arrayList.size()) {
            ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i3));
            if (i2 < arrayList2.size()) {
                return arrayList2.get(i2);
            }
        }
        return null;
    }

    @Override // kn9
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        return i == R() - 1 ? 2 : 0;
    }

    @Override // kn9
    public final int R() {
        return a03.r(this.r).g0.size() + 2;
    }

    @Override // kn9
    public final boolean V(int i, int i2, qo9 qo9Var) {
        if (i == 0 || i == R() - 1) {
            return false;
        }
        int i3 = this.r;
        return i2 < ((ArrayList) a03.r(i3).f0.get(a03.r(i3).g0.get(i + (-1)))).size();
    }

    @Override // kn9
    public final void W(int i, int i2, qo9 qo9Var) {
        TLRPC.User user;
        if (qo9Var.f == 0) {
            e62 e62Var = (e62) qo9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == R() - 2 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof xz2) {
                xz2 xz2Var = (xz2) O;
                user = xz2Var.m;
                if (user == null) {
                    e62Var.setCurrentId(xz2Var.a);
                    e62Var.a(null, a03.m(0, xz2Var.i, xz2Var.j), new x52(xz2Var, (byte) 0), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) O;
            }
            if (user != null) {
                e62Var.a(user, null, new y52(user, (byte) 0), z);
            }
            boolean containsKey = this.w.Q.containsKey(v52.a(O));
            vk2 vk2Var = e62Var.d;
            if (vk2Var.getVisibility() != 0) {
                vk2Var.setVisibility(0);
            }
            vk2Var.a(containsKey, false);
        }
    }

    @Override // kn9, un9
    public final void f() {
        X(false);
        this.w.g0();
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View e62Var;
        Context context = this.s;
        if (i == 0) {
            e62Var = new e62(context, this.w.c);
        } else if (i != 1) {
            e62Var = new View(context);
            e62Var.setTag(-33024);
        } else {
            e62Var = new View(context);
            e62Var.setLayoutParams(new co9(-1, an.M(56.0f)));
            e62Var.setTag(-33024);
        }
        return new zm9(e62Var);
    }
}
