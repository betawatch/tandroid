// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xy2 extends ica {
    public final /* synthetic */ ContactsActivity O;

    public xy2(ContactsActivity contactsActivity, Context context, dv6 dv6Var, boolean z, boolean z2, boolean z3) {
        this.O = contactsActivity;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.L = new ArrayList();
        this.c = context;
        this.h = dv6Var;
        this.r = z;
        this.s = z2;
        this.y = 0L;
        this.w = z3;
        this.x = true;
        pca pcaVar = new pca(true);
        this.f = pcaVar;
        pcaVar.a = new gca(this);
    }

    @Override // ica
    public final void F() {
        if (this.H || this.f.e() || b() != 0) {
            return;
        }
        this.O.c.e(false, true);
    }
}
