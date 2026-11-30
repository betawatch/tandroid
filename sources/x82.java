// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class x82 extends x53 {
    public final /* synthetic */ a92 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x82(a92 a92Var, Context context, trb trbVar, int i) {
        super(i, trbVar, context);
        this.j2 = a92Var;
    }

    @Override // lu3
    public final void G(int i, int i2) {
        if (i2 > i) {
            this.j2.F.z0(0, hl.M(30.0f), null);
        }
    }

    @Override // lu3, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == R.id.menu_delete || i == 16908320) {
            return this.j2.f0();
        }
        if (i == 16908322 || i == 16908321) {
            return false;
        }
        return super.onTextContextMenuItem(i);
    }
}
