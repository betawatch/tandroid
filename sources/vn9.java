// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class vn9 {
    public final jl0 a;
    public final int b;
    public final /* synthetic */ yn9 c;

    public vn9(yn9 yn9Var, jl0 jl0Var, int i) {
        this.c = yn9Var;
        this.a = jl0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        if (TextUtils.isEmpty(str) || !mo9.c(inlineButtonType) || (d = d()) == null) {
            return;
        }
        int i = this.b;
        boolean z = i >= 0 && i < d.buttons.size();
        if (z || d.buttons.size() < 8) {
            yn9 yn9Var = this.c;
            lm9 lm9Var = yn9Var.R3;
            if (lm9Var != null) {
                lm9Var.d();
            }
            TL_keyboard.PageButton pageButton = z ? d.buttons.get(i) : new TL_keyboard.PageButton();
            pageButton.text = wr9.f(str);
            pageButton.type = inlineButtonType;
            if (pageButton.style == null) {
                pageButton.style = new TL_keyboard.RichButtonStyle();
            }
            if (!z) {
                d.buttons.add(pageButton);
            }
            yn9Var.g3.O(false);
            lm9 lm9Var2 = yn9Var.R3;
            if (lm9Var2 != null) {
                lm9Var2.h();
            }
            yn9Var.p3.onContentChanged();
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d == null || (i = this.b) < 0 || i >= d.buttons.size()) {
            return;
        }
        yn9 yn9Var = this.c;
        lm9 lm9Var = yn9Var.R3;
        if (lm9Var != null) {
            lm9Var.d();
        }
        d.buttons.remove(i);
        yn9Var.g3.O(false);
        lm9 lm9Var2 = yn9Var.R3;
        if (lm9Var2 != null) {
            lm9Var2.h();
        }
        yn9Var.p3.onContentChanged();
    }

    public final boolean c() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        return d != null && (i = this.b) >= 0 && i < d.buttons.size();
    }

    public final TL_iv.pageBlockButtonRow d() {
        jl0 jl0Var = this.a;
        if (jl0Var == null) {
            return null;
        }
        TL_iv.PageBlock pageBlock = jl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
            return (TL_iv.pageBlockButtonRow) pageBlock;
        }
        return null;
    }
}
