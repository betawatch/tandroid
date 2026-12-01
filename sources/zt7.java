// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zt7 extends sb9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public yt7 f;
    public final l0a h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public zt7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        l0a l0aVar = new l0a(true);
        this.h = l0aVar;
        l0aVar.a = new hp6(this, (byte) 20);
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int k = et2.k(1, i, this.d);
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
            yt7 yt7Var = new yt7(this, str, b);
            this.f = yt7Var;
            aq3Var.d(yt7Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        l0a l0aVar = this.h;
        int i = this.n.s;
        l0aVar.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // bc9
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // bc9
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((n85) view).setText(ve6.M0(2131754369, "AddToExceptions"));
            return;
        }
        yfc yfcVar = (yfc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            yfcVar.f((cu7) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            yfcVar.setAddButtonVisible(false);
        } else {
            int k = et2.k(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            yfcVar.d((TLObject) arrayList2.get(k), null, ve6.M0(2131747611, "NotificationsOn"), k != arrayList2.size() - 1);
            yfcVar.setAddButtonVisible(true);
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View yfcVar;
        if (i != 0) {
            yfcVar = new n85(this.c, null);
            yfcVar.setBackgroundColor(0);
            yfcVar.setTag(-33024);
        } else {
            yfcVar = new yfc(4, 0, null, this.c, false, true);
        }
        return new db9(yfcVar);
    }
}
