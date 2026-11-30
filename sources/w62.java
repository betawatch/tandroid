// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class w62 implements p32 {
    public final /* synthetic */ ngc a;
    public final /* synthetic */ g41 b;
    public final /* synthetic */ e c;

    public w62(g41 g41Var, ngc ngcVar, e eVar) {
        this.a = ngcVar;
        this.b = g41Var;
        this.c = eVar;
    }

    @Override // p32
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new nk8((String) arrayList.get(0)));
        }
        this.b.a(true);
    }

    @Override // p32
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new ok8((jba) arrayList.get(0)));
        }
        this.b.a(true);
    }

    @Override // p32
    public final void y() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // p32
    public final void R() {
    }
}
