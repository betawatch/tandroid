// default package

import android.content.Context;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zy2 extends ez2 {
    public final /* synthetic */ ContactsActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy2(ContactsActivity contactsActivity, Context context, int i, boolean z, fv6 fv6Var, int i2) {
        super(context, i, z, fv6Var, i2);
        this.S = contactsActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    @Override // jo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        int size;
        boolean z;
        boolean z2;
        u4b u4bVar;
        boolean z3 = false;
        this.M = false;
        byte b = this.J;
        int i = this.r;
        int i2 = this.w;
        int i3 = 2;
        if (b != 2) {
            size = (i2 == 2 ? b03.r(i).n0 : b03.r(i).l0).size();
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
            boolean isEmpty = b03.r(i).e0.isEmpty();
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
            u4bVar = contactsActivity.n;
            if (u4bVar != null) {
                zy2 zy2Var = contactsActivity.b;
                if (zy2Var != null && !zy2Var.M) {
                    z3 = true;
                }
                u4bVar.Y(z3, true);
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
        boolean isEmpty2 = b03.r(i).e0.isEmpty();
        this.N = !isEmpty2;
        if (this.M) {
        }
        this.O = z2;
        if (z2) {
        }
        ContactsActivity contactsActivity2 = this.S;
        contactsActivity2.m0();
        u4bVar = contactsActivity2.n;
        if (u4bVar != null) {
        }
        contactsActivity2.n0();
        return i3;
    }

    @Override // jo9, to9
    public final void f() {
        X(false);
        ContactsActivity contactsActivity = this.S;
        oo9 oo9Var = contactsActivity.d;
        if (oo9Var == null || oo9Var.getAdapter() != this) {
            return;
        }
        int b = b();
        boolean z = contactsActivity.J;
        oo9 oo9Var2 = contactsActivity.d;
        if (z) {
            oo9Var2.setFastScrollVisible(b != 2);
        } else {
            oo9Var2.setFastScrollVisible(b != 0);
        }
    }
}
