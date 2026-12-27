// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vx9 implements a2a, hw9 {
    public final /* synthetic */ uy9 a;

    public /* synthetic */ vx9(uy9 uy9Var) {
        this.a = uy9Var;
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
    public final void a(jw9 jw9Var, iz9 iz9Var, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        uy9 uy9Var = this.a;
        sy9 sy9Var = uy9Var.s3;
        Editable text2 = jw9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(iz9Var);
            spanEnd = text2.getSpanEnd(iz9Var);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            uy9Var.t3(false);
            sy9Var.l0(new ty9(uy9Var, jw9Var, i, spanEnd, iz9Var), jw9Var);
            return;
        }
        TL_iv.textButton textbutton = iz9Var.a;
        if (textbutton != null) {
            jx9 jx9Var = uy9Var.U3;
            if (jx9Var != null) {
                jx9Var.d();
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
                text = jw9Var.getText();
                if (text != null || text.getSpanStart(iz9Var) < 0) {
                }
                m0a m0aVar = iz9Var.b;
                if (m0aVar != null && iz9Var.c == jw9Var) {
                    m0aVar.h = null;
                    m0aVar.a.a.h(jw9Var);
                    iz9Var.c = null;
                }
                text.removeSpan(iz9Var);
                iz9 iz9Var2 = new iz9(textbutton);
                iz9Var2.a(uy9Var.q3, uy9Var.r3, jw9Var);
                text.setSpan(iz9Var2, i, spanEnd, 33);
                l04 l04Var = jw9Var.X1;
                if (l04Var != null) {
                    l04Var.h();
                }
                jw9Var.z2 = true;
                jw9Var.invalidate();
                jw9Var.requestLayout();
                jw9Var.f();
                sy9Var.onContentChanged();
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
            text = jw9Var.getText();
            if (text != null) {
            }
        }
    }
}
