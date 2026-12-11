// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zw7 extends xe9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public yw7 f;
    public final g3a h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public zw7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        g3a g3aVar = new g3a(true);
        this.h = g3aVar;
        g3aVar.a = new cp6(this, (byte) 20);
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int j = ku2.j(1, i, this.d);
        if (j < 0 || j >= arrayList.size()) {
            return null;
        }
        return arrayList.get(j);
    }

    public final void F(String str) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        byte b = 0;
        if (str != null) {
            cr3 cr3Var = Utilities.g;
            yw7 yw7Var = new yw7(this, str, b);
            this.f = yw7Var;
            cr3Var.c(yw7Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        g3a g3aVar = this.h;
        int i = this.n.s;
        g3aVar.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // df9
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // df9
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((ab5) view).setText(jh6.M0(2131754369, "AddToExceptions"));
            return;
        }
        ajc ajcVar = (ajc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            ajcVar.f((cx7) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            ajcVar.setAddButtonVisible(false);
        } else {
            int j = ku2.j(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            ajcVar.d((TLObject) arrayList2.get(j), null, jh6.M0(2131747550, "NotificationsOn"), j != arrayList2.size() - 1);
            ajcVar.setAddButtonVisible(true);
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View ajcVar;
        if (i != 0) {
            ajcVar = new ab5(this.c, null);
            ajcVar.setBackgroundColor(0);
            ajcVar.setTag(-33024);
        } else {
            ajcVar = new ajc(4, 0, null, this.c, false, true);
        }
        return new ie9(ajcVar);
    }
}
