// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ww2 extends f6a {
    public final /* synthetic */ ContactsActivity L;

    public ww2(ContactsActivity contactsActivity, Context context, kp6 kp6Var, boolean z, boolean z2, boolean z3) {
        this.L = contactsActivity;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.I = new ArrayList();
        this.c = context;
        this.h = kp6Var;
        this.r = z;
        this.s = z2;
        this.y = 0L;
        this.w = z3;
        this.x = true;
        m6a m6aVar = new m6a(true);
        this.f = m6aVar;
        m6aVar.a = new d6a(this);
    }

    @Override // f6a
    public final void F() {
        if (this.E || this.f.e() || b() != 0) {
            return;
        }
        this.L.c.e(false, true);
    }
}
