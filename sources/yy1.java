// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class yy1 extends fe7 {
    public final /* synthetic */ h1d E0;
    public final /* synthetic */ ChatActivityEnterView F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yy1(ChatActivityEnterView chatActivityEnterView, Context context, k0c k0cVar, h1d h1dVar) {
        super(context, k0cVar);
        this.F0 = chatActivityEnterView;
        this.E0 = h1dVar;
    }

    @Override // fe7
    public final void m(long j) {
        this.F0.setEffectId(j);
        h1d h1dVar = this.E0;
        if (h1dVar != null) {
            h1dVar.invalidate();
        }
    }
}
