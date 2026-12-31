// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xv0 extends wu1 {
    public final /* synthetic */ byte je = 1;
    public boolean ke;
    public final /* synthetic */ s8d le;
    public final /* synthetic */ long me;
    public final /* synthetic */ Object ne;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xv0(Bundle bundle, s8d s8dVar, s8d[] s8dVarArr, long j) {
        super(bundle);
        this.le = s8dVar;
        this.ne = s8dVarArr;
        this.me = j;
    }

    @Override // wu1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        byte b = this.je;
        long j = this.me;
        Object obj = this.ne;
        s8d s8dVar = this.le;
        switch (b) {
            case 0:
                super.onBecomeFullyVisible();
                if (!this.ke) {
                    this.ke = true;
                    j41.b0(this).I(R.raw.contact_check, rf6.a0(null, null, 2131751662, iif.r(s8dVar)), pm.S2(rf6.a0(null, null, 2131751663, iif.r(((ww0) obj).b0)), -1, 0, new uu((Object) this, j, (byte) 3), null)).j();
                    break;
                }
                break;
            default:
                super.onBecomeFullyVisible();
                if (!this.ke) {
                    this.ke = true;
                    j41.b0(this).I(R.raw.contact_check, rf6.a0(null, null, 2131751662, iif.r(s8dVar)), pm.S2(rf6.a0(null, null, 2131751663, iif.r(((s8d[]) obj)[0])), -1, 0, new uu((Object) this, j, (byte) 18), null)).j();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xv0(ww0 ww0Var, Bundle bundle, s8d s8dVar, long j) {
        super(bundle);
        this.ne = ww0Var;
        this.le = s8dVar;
        this.me = j;
    }
}
