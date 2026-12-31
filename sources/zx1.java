// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class zx1 extends w97 {
    public final /* synthetic */ lwf H0;
    public final /* synthetic */ ChatActivityEnterView I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zx1(ChatActivityEnterView chatActivityEnterView, Context context, wue wueVar, lwf lwfVar) {
        super(context, wueVar);
        this.I0 = chatActivityEnterView;
        this.H0 = lwfVar;
    }

    @Override // w97
    public final void m(long j) {
        this.I0.setEffectId(j);
        lwf lwfVar = this.H0;
        if (lwfVar != null) {
            lwfVar.invalidate();
        }
    }
}
