// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yy2 extends hda {
    public final /* synthetic */ ContactsActivity O;

    public yy2(ContactsActivity contactsActivity, Context context, fv6 fv6Var, boolean z, boolean z2, boolean z3) {
        this.O = contactsActivity;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.L = new ArrayList();
        this.c = context;
        this.h = fv6Var;
        this.r = z;
        this.s = z2;
        this.y = 0L;
        this.w = z3;
        this.x = true;
        oda odaVar = new oda(true);
        this.f = odaVar;
        odaVar.a = new fda(this);
    }

    @Override // hda
    public final void F() {
        if (this.H || this.f.e() || b() != 0) {
            return;
        }
        this.O.c.e(false, true);
    }
}
