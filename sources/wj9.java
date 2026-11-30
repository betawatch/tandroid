// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wj9 implements co9, ki9 {
    public final /* synthetic */ xk9 a;

    public /* synthetic */ wj9(xk9 xk9Var) {
        this.a = xk9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(mi9 mi9Var, ll9 ll9Var, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        xk9 xk9Var = this.a;
        vk9 vk9Var = xk9Var.p3;
        Editable text2 = mi9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(ll9Var);
            spanEnd = text2.getSpanEnd(ll9Var);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            xk9Var.n3(false);
            vk9Var.K(new wk9(xk9Var, mi9Var, i, spanEnd, ll9Var), mi9Var);
            return;
        }
        TL_iv.textButton textbutton = ll9Var.a;
        if (textbutton != null) {
            kj9 kj9Var = xk9Var.R3;
            if (kj9Var != null) {
                kj9Var.d();
            }
            TL_keyboard.RichButtonStyle richButtonStyle = textbutton.style;
            if (richButtonStyle != null) {
                if (richButtonStyle.bg_primary) {
                    c = 2;
                } else if (richButtonStyle.bg_danger) {
                    c = 3;
                } else if (richButtonStyle.bg_success) {
                    c = 0;
                }
                if (richButtonStyle == null) {
                    richButtonStyle = new TL_keyboard.RichButtonStyle();
                }
                richButtonStyle.flags = 0;
                richButtonStyle.bg_primary = c != 1;
                richButtonStyle.bg_danger = c != 2;
                richButtonStyle.bg_success = c != 3;
                richButtonStyle.link = false;
                textbutton.style = richButtonStyle;
                text = mi9Var.getText();
                if (text != null || text.getSpanStart(ll9Var) < 0) {
                }
                om9 om9Var = ll9Var.b;
                if (om9Var != null && ll9Var.c == mi9Var) {
                    om9Var.h = null;
                    om9Var.a.a.f(mi9Var);
                    ll9Var.c = null;
                }
                text.removeSpan(ll9Var);
                ll9 ll9Var2 = new ll9(textbutton);
                ll9Var2.a(xk9Var.n3, xk9Var.o3, mi9Var);
                text.setSpan(ll9Var2, i, spanEnd, 33);
                fu3 fu3Var = mi9Var.U1;
                if (fu3Var != null) {
                    fu3Var.c();
                }
                mi9Var.w2 = true;
                mi9Var.invalidate();
                mi9Var.requestLayout();
                mi9Var.f();
                vk9Var.onContentChanged();
                return;
            }
            c = 1;
            if (richButtonStyle == null) {
            }
            richButtonStyle.flags = 0;
            richButtonStyle.bg_primary = c != 1;
            richButtonStyle.bg_danger = c != 2;
            richButtonStyle.bg_success = c != 3;
            richButtonStyle.link = false;
            textbutton.style = richButtonStyle;
            text = mi9Var.getText();
            if (text != null) {
            }
        }
    }
}
