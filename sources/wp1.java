// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class wp1 extends tz3 {
    public final /* synthetic */ xp1 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wp1(xp1 xp1Var, e eVar, Activity activity, atb atbVar, ArrayList arrayList) {
        super(eVar, activity, atbVar, arrayList);
        this.M1 = xp1Var;
    }

    @Override // tz3, yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        super.dismiss();
        this.M1.p.y6(false, true, 0.0f);
    }
}
