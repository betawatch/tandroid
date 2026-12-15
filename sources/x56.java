// default package

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class x56 extends ve3 {
    public final /* synthetic */ LanguageSelectActivity F;

    public x56(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override // ve3
    public final void P(bh9 bh9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        ag9 ag9Var = languageSelectActivity.b;
        int i = ag9Var.D1;
        if (i == -1 || (view = ag9Var.E1) == null) {
            return;
        }
        ag9Var.s1(i, view);
        ag9Var.invalidate();
    }
}
