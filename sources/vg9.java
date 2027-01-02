// default package

import android.text.Editable;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class vg9 implements i42, m12 {
    public final /* synthetic */ ch9 a;
    public final /* synthetic */ f12 b;

    public /* synthetic */ vg9(ch9 ch9Var, f12 f12Var) {
        this.a = ch9Var;
        this.b = f12Var;
    }

    @Override // i42
    public final void d(fec fecVar, int i, boolean z, int i2, long j) {
        f12 f12Var = this.b;
        if (fecVar == null || fecVar.geo == null) {
            f12Var.V(true);
            return;
        }
        wjc wjcVar = new wjc();
        wjcVar.geo = fecVar.geo;
        wjcVar.zoom = 15;
        wjcVar.w = 600;
        wjcVar.h = 400;
        this.a.T.W1(wjcVar);
        f12Var.V(true);
    }

    @Override // m12
    public final void e(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.T.f2((n57) arrayList.get(0));
        }
        this.b.V(true);
    }
}
