// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w44 extends i54 {
    public final /* synthetic */ i54 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w44(i54 i54Var, e eVar, Context context, krd krdVar, ArrayList arrayList) {
        super(eVar, context, krdVar, arrayList);
        this.P1 = i54Var;
    }

    @Override // i54
    public final void C0() {
        this.P1.dismiss();
    }
}
