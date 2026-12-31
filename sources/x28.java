// default package

import android.app.Activity;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x28 extends wu1 {
    public final /* synthetic */ rjf je;
    public final /* synthetic */ g38 ke;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x28(g38 g38Var, rjf rjfVar) {
        super(null);
        this.ke = g38Var;
        this.je = rjfVar;
    }

    @Override // wu1, lz1
    public final long a() {
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wu1, rg6
    public final void c(mfc mfcVar, int i, boolean z, int i2, long j) {
        y9c y9cVar;
        y9c y9cVar2;
        if (mfcVar instanceof xfc) {
            y9cVar2 = new y9c();
            y9cVar2.geo = mfcVar.geo;
        } else {
            if (!(mfcVar instanceof mgc)) {
                return;
            }
            mgc mgcVar = (mgc) mfcVar;
            long j2 = mgcVar.query_id;
            if (j2 == -1 || j2 == -2) {
                y9c y9cVar3 = new y9c();
                y9cVar3.geo = mfcVar.geo;
                myb mybVar = mgcVar.geoAddress;
                y9cVar3.address = mybVar;
                if (mybVar != null) {
                    y9cVar3.flags |= 1;
                }
                Utilities.e.b(new dr7(mfcVar, y9cVar3, (byte) 19));
                y9cVar = y9cVar3;
            } else {
                w9c w9cVar = new w9c();
                w9cVar.query_id = mgcVar.query_id;
                w9cVar.result_id = mgcVar.result_id;
                y9cVar = w9cVar;
            }
            y9cVar2 = y9cVar;
        }
        this.je.a(mfcVar, y9cVar2);
    }

    @Override // wu1
    public final boolean g8() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        return pm.X(this.ke.getContext());
    }

    @Override // wu1, org.telegram.ui.ActionBar.e
    public final wue getResourceProvider() {
        return this.ke.m1;
    }

    @Override // wu1, lz1
    public final s8d h() {
        return zhf.h(this.currentAccount).f();
    }

    @Override // wu1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }
}
