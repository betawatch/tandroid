// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x62 implements o32 {
    public final /* synthetic */ yjf a;
    public final /* synthetic */ l51 b;
    public final /* synthetic */ e c;

    public x62(yjf yjfVar, l51 l51Var, e eVar) {
        this.a = yjfVar;
        this.b = l51Var;
        this.c = eVar;
    }

    @Override // o32
    public final void E() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // o32
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new mm8((String) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override // o32
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new nm8((gba) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override // o32
    public final void Z() {
    }
}
