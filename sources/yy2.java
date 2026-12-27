// default package

import android.content.Context;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yy2 extends dz2 {
    public final /* synthetic */ ContactsActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yy2(ContactsActivity contactsActivity, Context context, int i, boolean z, dv6 dv6Var, int i2) {
        super(context, i, z, dv6Var, i2);
        this.S = contactsActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    @Override // kn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        int size;
        boolean z;
        boolean z2;
        v3b v3bVar;
        boolean z3 = false;
        this.M = false;
        byte b = this.J;
        int i = this.r;
        int i2 = this.w;
        int i3 = 2;
        if (b != 2) {
            size = (i2 == 2 ? a03.r(i).n0 : a03.r(i).l0).size();
            if (size == 0) {
                this.M = true;
            }
            if (i2 == 0) {
                size++;
            }
            z = this.I;
            if (z) {
                size++;
            }
            boolean isEmpty = a03.r(i).e0.isEmpty();
            this.N = !isEmpty;
            z2 = !this.M && this.x && !z && i2 == 0;
            this.O = z2;
            if (z2) {
                i3 = size;
            } else if (isEmpty) {
                i3 = 1;
            }
            ContactsActivity contactsActivity = this.S;
            contactsActivity.m0();
            v3bVar = contactsActivity.n;
            if (v3bVar != null) {
                yy2 yy2Var = contactsActivity.b;
                if (yy2Var != null && !yy2Var.M) {
                    z3 = true;
                }
                v3bVar.Y(z3, true);
            }
            contactsActivity.n0();
            return i3;
        }
        this.M = this.H.isEmpty();
        size = 1;
        if (i2 == 0) {
        }
        z = this.I;
        if (z) {
        }
        boolean isEmpty2 = a03.r(i).e0.isEmpty();
        this.N = !isEmpty2;
        if (this.M) {
        }
        this.O = z2;
        if (z2) {
        }
        ContactsActivity contactsActivity2 = this.S;
        contactsActivity2.m0();
        v3bVar = contactsActivity2.n;
        if (v3bVar != null) {
        }
        contactsActivity2.n0();
        return i3;
    }

    @Override // kn9, un9
    public final void f() {
        X(false);
        ContactsActivity contactsActivity = this.S;
        pn9 pn9Var = contactsActivity.d;
        if (pn9Var == null || pn9Var.getAdapter() != this) {
            return;
        }
        int b = b();
        boolean z = contactsActivity.J;
        pn9 pn9Var2 = contactsActivity.d;
        if (z) {
            pn9Var2.setFastScrollVisible(b != 2);
        } else {
            pn9Var2.setFastScrollVisible(b != 0);
        }
    }
}
