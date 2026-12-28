// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class zy1 extends vc7 {
    public final /* synthetic */ nkf H0;
    public final /* synthetic */ ChatActivityEnterView I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy1(ChatActivityEnterView chatActivityEnterView, Context context, wie wieVar, nkf nkfVar) {
        super(context, wieVar);
        this.I0 = chatActivityEnterView;
        this.H0 = nkfVar;
    }

    @Override // vc7
    public final void m(long j) {
        this.I0.setEffectId(j);
        nkf nkfVar = this.H0;
        if (nkfVar != null) {
            nkfVar.invalidate();
        }
    }
}
