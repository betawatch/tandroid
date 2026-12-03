// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wm9 implements dr9, kl9 {
    public final /* synthetic */ xn9 a;

    public /* synthetic */ wm9(xn9 xn9Var) {
        this.a = xn9Var;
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
    public final void a(ml9 ml9Var, lo9 lo9Var, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        xn9 xn9Var = this.a;
        vn9 vn9Var = xn9Var.p3;
        Editable text2 = ml9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(lo9Var);
            spanEnd = text2.getSpanEnd(lo9Var);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            xn9Var.r3(false);
            vn9Var.v(new wn9(xn9Var, ml9Var, i, spanEnd, lo9Var), ml9Var);
            return;
        }
        TL_iv.textButton textbutton = lo9Var.a;
        if (textbutton != null) {
            km9 km9Var = xn9Var.R3;
            if (km9Var != null) {
                km9Var.d();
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
                text = ml9Var.getText();
                if (text != null || text.getSpanStart(lo9Var) < 0) {
                }
                pp9 pp9Var = lo9Var.b;
                if (pp9Var != null && lo9Var.c == ml9Var) {
                    pp9Var.h = null;
                    pp9Var.a.a.h(ml9Var);
                    lo9Var.c = null;
                }
                text.removeSpan(lo9Var);
                lo9 lo9Var2 = new lo9(textbutton);
                lo9Var2.a(xn9Var.n3, xn9Var.o3, ml9Var);
                text.setSpan(lo9Var2, i, spanEnd, 33);
                xv3 xv3Var = ml9Var.U1;
                if (xv3Var != null) {
                    xv3Var.o();
                }
                ml9Var.w2 = true;
                ml9Var.invalidate();
                ml9Var.requestLayout();
                ml9Var.f();
                vn9Var.onContentChanged();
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
            text = ml9Var.getText();
            if (text != null) {
            }
        }
    }
}
