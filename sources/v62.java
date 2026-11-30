// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class v62 implements p32 {
    public final /* synthetic */ gfc a;
    public final /* synthetic */ g41 b;
    public final /* synthetic */ e c;

    public v62(g41 g41Var, gfc gfcVar, e eVar) {
        this.a = gfcVar;
        this.b = g41Var;
        this.c = eVar;
    }

    @Override // p32
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new ej8((String) arrayList.get(0)));
        }
        this.b.a(true);
    }

    @Override // p32
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new fj8((daa) arrayList.get(0)));
        }
        this.b.a(true);
    }

    @Override // p32
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // p32
    public final void R() {
    }
}
