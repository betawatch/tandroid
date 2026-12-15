// default package

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class z56 extends ve3 {
    public final /* synthetic */ LanguageSelectActivity F;

    public z56(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override // ve3
    public final void P(eh9 eh9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        dg9 dg9Var = languageSelectActivity.b;
        int i = dg9Var.D1;
        if (i == -1 || (view = dg9Var.E1) == null) {
            return;
        }
        dg9Var.s1(i, view);
        dg9Var.invalidate();
    }
}
