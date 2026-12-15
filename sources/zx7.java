// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zx7 extends cg9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public yx7 f;
    public final p4a h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public zx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        p4a p4aVar = new p4a(true);
        this.h = p4aVar;
        p4aVar.a = new ts6(this, (byte) 19);
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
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
            sr3 sr3Var = Utilities.g;
            yx7 yx7Var = new yx7(this, str, b);
            this.f = yx7Var;
            sr3Var.c(yx7Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        p4a p4aVar = this.h;
        int i = this.n.s;
        p4aVar.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // ig9
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // ig9
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((ub5) view).setText(hi6.M0(2131754369, "AddToExceptions"));
            return;
        }
        alc alcVar = (alc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            alcVar.f((cy7) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            alcVar.setAddButtonVisible(false);
        } else {
            int i3 = zu2.i(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            alcVar.d((TLObject) arrayList2.get(i3), null, hi6.M0(2131747534, "NotificationsOn"), i3 != arrayList2.size() - 1);
            alcVar.setAddButtonVisible(true);
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View alcVar;
        if (i != 0) {
            alcVar = new ub5(this.c, null);
            alcVar.setBackgroundColor(0);
            alcVar.setTag(-33024);
        } else {
            alcVar = new alc(4, 0, null, this.c, false, true);
        }
        return new nf9(alcVar);
    }
}
