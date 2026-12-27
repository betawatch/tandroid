// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z48 extends on9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public y48 f;
    public final pca h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public z48(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        pca pcaVar = new pca(true);
        this.h = pcaVar;
        pcaVar.a = new as6(this, (byte) 23);
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int l = rw2.l(1, i, this.d);
        if (l < 0 || l >= arrayList.size()) {
            return null;
        }
        return arrayList.get(l);
    }

    public final void F(String str) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        byte b = 0;
        if (str != null) {
            iv3 iv3Var = Utilities.g;
            y48 y48Var = new y48(this, str, b);
            this.f = y48Var;
            iv3Var.c(y48Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        pca pcaVar = this.h;
        int i = this.n.s;
        pcaVar.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // un9
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // un9
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((kh5) view).setText(oo6.M0(2131754369, "AddToExceptions"));
            return;
        }
        xde xdeVar = (xde) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            xdeVar.f((c58) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            xdeVar.setAddButtonVisible(false);
        } else {
            int l = rw2.l(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            xdeVar.d((TLObject) arrayList2.get(l), null, oo6.M0(2131747457, "NotificationsOn"), l != arrayList2.size() - 1);
            xdeVar.setAddButtonVisible(true);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View xdeVar;
        if (i != 0) {
            xdeVar = new kh5(this.c, null);
            xdeVar.setBackgroundColor(0);
            xdeVar.setTag(-33024);
        } else {
            xdeVar = new xde(4, 0, null, this.c, false, true);
        }
        return new zm9(xdeVar);
    }
}
