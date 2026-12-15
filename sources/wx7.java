// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wx7 extends zf9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public vx7 f;
    public final m4a h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public wx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        m4a m4aVar = new m4a(true);
        this.h = m4aVar;
        m4aVar.a = new rs6(this, (byte) 19);
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int i2 = zu2.i(1, i, this.d);
        if (i2 < 0 || i2 >= arrayList.size()) {
            return null;
        }
        return arrayList.get(i2);
    }

    public final void F(String str) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        byte b = 0;
        if (str != null) {
            qr3 qr3Var = Utilities.g;
            vx7 vx7Var = new vx7(this, str, b);
            this.f = vx7Var;
            qr3Var.c(vx7Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        m4a m4aVar = this.h;
        int i = this.n.s;
        m4aVar.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // fg9
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // fg9
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((sb5) view).setText(fi6.M0(2131754369, "AddToExceptions"));
            return;
        }
        tkc tkcVar = (tkc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            tkcVar.f((zx7) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            tkcVar.setAddButtonVisible(false);
        } else {
            int i3 = zu2.i(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            tkcVar.d((TLObject) arrayList2.get(i3), null, fi6.M0(2131747534, "NotificationsOn"), i3 != arrayList2.size() - 1);
            tkcVar.setAddButtonVisible(true);
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View tkcVar;
        if (i != 0) {
            tkcVar = new sb5(this.c, null);
            tkcVar.setBackgroundColor(0);
            tkcVar.setTag(-33024);
        } else {
            tkcVar = new tkc(4, 0, null, this.c, false, true);
        }
        return new kf9(tkcVar);
    }
}
