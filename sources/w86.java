// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class w86 extends LimitPreviewView {
    public final /* synthetic */ x86 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w86(x86 x86Var, Context context, int i, int i2, int i3, float f, nvb nvbVar) {
        super(context, i, i2, i3, f, nvbVar);
        this.q0 = x86Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
