// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class xm9 implements er9, ll9 {
    public final /* synthetic */ yn9 a;

    public /* synthetic */ xm9(yn9 yn9Var) {
        this.a = yn9Var;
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
    public final void a(nl9 nl9Var, mo9 mo9Var, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        yn9 yn9Var = this.a;
        wn9 wn9Var = yn9Var.p3;
        Editable text2 = nl9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(mo9Var);
            spanEnd = text2.getSpanEnd(mo9Var);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            yn9Var.r3(false);
            wn9Var.v(new xn9(yn9Var, nl9Var, i, spanEnd, mo9Var), nl9Var);
            return;
        }
        TL_iv.textButton textbutton = mo9Var.a;
        if (textbutton != null) {
            lm9 lm9Var = yn9Var.R3;
            if (lm9Var != null) {
                lm9Var.d();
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
                text = nl9Var.getText();
                if (text != null || text.getSpanStart(mo9Var) < 0) {
                }
                qp9 qp9Var = mo9Var.b;
                if (qp9Var != null && mo9Var.c == nl9Var) {
                    qp9Var.h = null;
                    qp9Var.a.a.h(nl9Var);
                    mo9Var.c = null;
                }
                text.removeSpan(mo9Var);
                mo9 mo9Var2 = new mo9(textbutton);
                mo9Var2.a(yn9Var.n3, yn9Var.o3, nl9Var);
                text.setSpan(mo9Var2, i, spanEnd, 33);
                xv3 xv3Var = nl9Var.U1;
                if (xv3Var != null) {
                    xv3Var.o();
                }
                nl9Var.w2 = true;
                nl9Var.invalidate();
                nl9Var.requestLayout();
                nl9Var.f();
                wn9Var.onContentChanged();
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
            text = nl9Var.getText();
            if (text != null) {
            }
        }
    }
}
