// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class z02 extends qj7 {
    public final /* synthetic */ j9d H0;
    public final /* synthetic */ ChatActivityEnterView I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z02(ChatActivityEnterView chatActivityEnterView, Context context, z6c z6cVar, j9d j9dVar) {
        super(context, z6cVar);
        this.I0 = chatActivityEnterView;
        this.H0 = j9dVar;
    }

    @Override // qj7
    public final void m(long j) {
        this.I0.setEffectId(j);
        j9d j9dVar = this.H0;
        if (j9dVar != null) {
            j9dVar.invalidate();
        }
    }
}
