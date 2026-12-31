// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xa2 extends RadioButton {
    public final /* synthetic */ ya2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa2(ya2 ya2Var, Context context) {
        super(context);
        this.y = ya2Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
