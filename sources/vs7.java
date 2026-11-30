// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vs7 extends qa9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public us7 f;
    public final jz9 h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public vs7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        jz9 jz9Var = new jz9(true);
        this.h = jz9Var;
        jz9Var.a = new fp6(this, (byte) 19);
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int k = ls2.k(1, i, this.d);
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
            gp3 gp3Var = Utilities.g;
            us7 us7Var = new us7(this, str, b);
            this.f = us7Var;
            gp3Var.d(us7Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        jz9 jz9Var = this.h;
        int i = this.n.s;
        jz9Var.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // xa9
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // xa9
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((p75) view).setText(xd6.M0(2131754369, "AddToExceptions"));
            return;
        }
        tec tecVar = (tec) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            tecVar.f((ys7) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            tecVar.setAddButtonVisible(false);
        } else {
            int k = ls2.k(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            tecVar.d((TLObject) arrayList2.get(k), null, xd6.M0(2131747611, "NotificationsOn"), k != arrayList2.size() - 1);
            tecVar.setAddButtonVisible(true);
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View tecVar;
        if (i != 0) {
            tecVar = new p75(this.c, null);
            tecVar.setBackgroundColor(0);
            tecVar.setTag(-33024);
        } else {
            tecVar = new tec(4, 0, null, this.c, false, true);
        }
        return new ba9(tecVar);
    }
}
