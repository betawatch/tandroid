// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class w82 extends v53 {
    public final /* synthetic */ z82 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w82(z82 z82Var, Context context, kqb kqbVar, int i) {
        super(i, kqbVar, context);
        this.j2 = z82Var;
    }

    @Override // hu3
    public final void G(int i, int i2) {
        if (i2 > i) {
            this.j2.F.z0(0, gl.M(30.0f), null);
        }
    }

    @Override // hu3, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == R.id.menu_delete || i == 16908320) {
            return this.j2.e0();
        }
        if (i == 16908322 || i == 16908321) {
            return false;
        }
        return super.onTextContextMenuItem(i);
    }
}
