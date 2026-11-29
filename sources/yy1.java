// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class yy1 extends r87 {
    public final /* synthetic */ oqc E0;
    public final /* synthetic */ ChatActivityEnterView F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yy1(ChatActivityEnterView chatActivityEnterView, Context context, wqb wqbVar, oqc oqcVar) {
        super(context, wqbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = oqcVar;
    }

    @Override // r87
    public final void m(long j) {
        this.F0.setEffectId(j);
        oqc oqcVar = this.E0;
        if (oqcVar != null) {
            oqcVar.invalidate();
        }
    }
}
