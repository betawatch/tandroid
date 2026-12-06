// default package

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class y36 extends ee3 {
    public final /* synthetic */ LanguageSelectActivity F;

    public y36(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override // ee3
    public final void P(ef9 ef9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        ce9 ce9Var = languageSelectActivity.b;
        int i = ce9Var.D1;
        if (i == -1 || (view = ce9Var.E1) == null) {
            return;
        }
        ce9Var.s1(i, view);
        ce9Var.invalidate();
    }
}
