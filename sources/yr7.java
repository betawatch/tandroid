// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yr7 extends t99 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public xr7 f;
    public final ky9 h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public yr7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        ky9 ky9Var = new ky9(true);
        this.h = ky9Var;
        ky9Var.a = new lh6(this, (byte) 22);
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int k = ht2.k(1, i, this.d);
        if (k < 0 || k >= arrayList.size()) {
            return null;
        }
        return arrayList.get(k);
    }

    public final void F(String str) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        byte b = 0;
        if (str != null) {
            aq3 aq3Var = Utilities.g;
            xr7 xr7Var = new xr7(this, str, b);
            this.f = xr7Var;
            aq3Var.d(xr7Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        ky9 ky9Var = this.h;
        int i = this.n.s;
        ky9Var.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // aa9
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // aa9
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((h75) view).setText(nd6.M0(2131754369, "AddToExceptions"));
            return;
        }
        xdc xdcVar = (xdc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            xdcVar.f((bs7) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            xdcVar.setAddButtonVisible(false);
        } else {
            int k = ht2.k(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            xdcVar.d((TLObject) arrayList2.get(k), null, nd6.M0(2131747587, "NotificationsOn"), k != arrayList2.size() - 1);
            xdcVar.setAddButtonVisible(true);
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View xdcVar;
        if (i != 0) {
            xdcVar = new h75(this.c, null);
            xdcVar.setBackgroundColor(0);
            xdcVar.setTag(-33024);
        } else {
            xdcVar = new xdc(4, 0, null, this.c, false, true);
        }
        return new e99(xdcVar);
    }
}
