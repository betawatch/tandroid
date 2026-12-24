// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class zbc implements View.OnClickListener {
    public final /* synthetic */ scc a;

    public zbc(scc sccVar) {
        this.a = sccVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        scc sccVar = this.a;
        if (sccVar.N) {
            dk.g0(sccVar, -sccVar.a, null, sccVar.f(), null, false, sccVar.K, new jg1(this, (byte) 7), sccVar.getResourceProvider());
            return;
        }
        sccVar.getMessagesController().k(sccVar.a, sccVar.getUserConfig().f(), null, sccVar, false, new ns4(sccVar, (byte) 3), new ubc(sccVar));
        xw7.e().k(xw7.Q4, new Object[0]);
        sccVar.T0(false);
    }
}
