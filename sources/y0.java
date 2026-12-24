// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class y0 extends FrameLayout implements e8c {
    public final int a;
    public final h8c b;
    public int c;
    public boolean d;
    public TL_aicompose.AiComposeTone e;
    public boolean f;
    public final yg0 h;
    public final TextView n;
    public float r;

    public y0(int i, h8c h8cVar, Context context) {
        super(context);
        this.d = true;
        this.a = i;
        this.b = h8cVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        addView(linearLayout, mgf.d(-2, -2.0f, 17, 0.0f, 2.0f, 0.0f, 2.0f));
        yg0 yg0Var = new yg0(context);
        this.h = yg0Var;
        j38.i(yg0Var);
        linearLayout.addView(yg0Var, mgf.t(24, 24, 49, 0, 4, 0, 0));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        textView.setSingleLine();
        linearLayout.addView(textView, mgf.t(-2, -2, 49, 0, 2, 0, 0));
        anf.b(this, 0.05f, 1.5f);
        b(true, 0.0f);
    }

    public final void a(String str, CharSequence charSequence, Long l) {
        int i;
        this.f = true;
        yg0 yg0Var = this.h;
        yg0Var.setColorFilter(null);
        yg0Var.setImageDrawable(u24.g(str));
        this.n.setText(charSequence);
        int i2 = this.a;
        byte b = 0;
        if (ConnectionsManager.getInstance(i2).isTestBackend()) {
            i = 0;
            while (i < 4) {
                if (hwc.h(i).o() && !ConnectionsManager.getInstance(i).isTestBackend()) {
                    break;
                } else {
                    i++;
                }
            }
        }
        i = i2;
        if (l != null) {
            yg0Var.setAnimatedEmojiDrawable(new rn(9, i2, l.longValue()));
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
            x57.e0(i).n0(tL_inputStickerSetShortName, null, false, false, new x0(this, str, b));
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.xi));
        hashSet.add(Integer.valueOf(l8c.c6));
    }

    public final void b(boolean z, float f) {
        if (z || Math.abs(f - this.r) >= 0.01f) {
            this.r = f;
            int i = l8c.A6;
            h8c h8cVar = this.b;
            int u0 = l8c.u0(i, h8cVar);
            int i2 = l8c.xi;
            int f2 = or2.f(f, u0, l8c.u0(i2, h8cVar));
            int f3 = or2.f(f, l8c.u0(i, h8cVar), l8c.u0(i2, h8cVar));
            PorterDuffColorFilter porterDuffColorFilter = !this.f ? new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN) : null;
            yg0 yg0Var = this.h;
            yg0Var.setColorFilter(porterDuffColorFilter);
            yg0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
            yg0Var.invalidate();
            this.n.setTextColor(f3);
        }
    }

    @Override // e8c
    public final void updateColors() {
        b(true, this.r);
        boolean z = this.d;
        h8c h8cVar = this.b;
        int q1 = z ? l8c.q1(0.1f, l8c.u0(l8c.xi, h8cVar)) : l8c.u0(l8c.c6, h8cVar);
        int i = this.c;
        setBackground(l8c.W(q1, i, i));
    }
}
