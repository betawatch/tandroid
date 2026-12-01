// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class v91 extends FrameLayout implements vsb {
    public final tz8 a;
    public final m09 b;
    public TLRPC.Chat c;

    public v91(Context context) {
        super(context);
        String M0 = ve6.M0(2131743086, null);
        m09 m09Var = new m09(context);
        this.b = m09Var;
        int ceil = (int) Math.ceil(m09Var.getPaint().measureText(M0));
        tz8 tz8Var = new tz8(context, null);
        this.a = tz8Var;
        tz8Var.O0 = true;
        tz8Var.G0 = true;
        tz8Var.setPadding(ve6.a0 ? gl.M(44.0f) + ceil : 0, 0, ve6.a0 ? 0 : gl.M(44.0f) + ceil, 0);
        int i = -gl.M(4.0f);
        tz8Var.c0 = 0;
        tz8Var.d0 = i;
        addView(tz8Var, uxe.c(-1.0f, -1));
        m09Var.setText(M0);
        m09Var.setTextSize(1, 14.0f);
        aub.X(m09Var, ctb.Ji, null);
        m09Var.setProgressColor(ctb.w0(null, ctb.Ei, false));
        int i2 = ctb.Yl;
        int w0 = ctb.w0(null, i2, false);
        ctb.w0(null, ctb.Hi, false);
        m09Var.setBackground(usb.e(w0, 16.0f));
        Drawable background = m09Var.getBackground();
        wtb M = aub.M(i2);
        m09Var.setBackground(background);
        aub.j(m09Var, background, M, null, null);
        m09Var.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
        addView(m09Var, uxe.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override // vsb
    public final void updateColors() {
        try {
            this.b.setProgressColor(ctb.w0(null, ctb.Ei, false));
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
