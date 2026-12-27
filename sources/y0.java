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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y0 extends FrameLayout implements ypd {
    public final int a;
    public final bqd b;
    public int c;
    public boolean d;
    public TL_aicompose.AiComposeTone e;
    public boolean f;
    public final vg0 h;
    public final TextView n;
    public float r;

    public y0(int i, bqd bqdVar, Context context) {
        super(context);
        this.d = true;
        this.a = i;
        this.b = bqdVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        addView(linearLayout, hyg.d(-2, -2.0f, 17, 0.0f, 2.0f, 0.0f, 2.0f));
        vg0 vg0Var = new vg0(context);
        this.h = vg0Var;
        q28.i(vg0Var);
        linearLayout.addView(vg0Var, hyg.t(24, 24, 49, 0, 4, 0, 0));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTypeface(an.o());
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        textView.setSingleLine();
        linearLayout.addView(textView, hyg.t(-2, -2, 49, 0, 2, 0, 0));
        y4h.b(this, 0.05f, 1.5f);
        b(true, 0.0f);
    }

    public final void a(String str, CharSequence charSequence, Long l) {
        int i;
        this.f = true;
        vg0 vg0Var = this.h;
        vg0Var.setColorFilter(null);
        vg0Var.setImageDrawable(o24.g(str));
        this.n.setText(charSequence);
        int i2 = this.a;
        byte b = 0;
        if (ConnectionsManager.getInstance(i2).isTestBackend()) {
            i = 0;
            while (i < 4) {
                if (aee.h(i).o() && !ConnectionsManager.getInstance(i).isTestBackend()) {
                    break;
                } else {
                    i++;
                }
            }
        }
        i = i2;
        if (l != null) {
            vg0Var.setAnimatedEmojiDrawable(new pn(9, i2, l.longValue()));
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
            c57.e0(i).n0(tL_inputStickerSetShortName, null, false, false, new x0(this, str, b));
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.xi));
        hashSet.add(Integer.valueOf(fqd.c6));
    }

    public final void b(boolean z, float f) {
        if (z || Math.abs(f - this.r) >= 0.01f) {
            this.r = f;
            int i = fqd.A6;
            bqd bqdVar = this.b;
            int u0 = fqd.u0(i, bqdVar);
            int i2 = fqd.xi;
            int f2 = fr2.f(f, u0, fqd.u0(i2, bqdVar));
            int f3 = fr2.f(f, fqd.u0(i, bqdVar), fqd.u0(i2, bqdVar));
            PorterDuffColorFilter porterDuffColorFilter = !this.f ? new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN) : null;
            vg0 vg0Var = this.h;
            vg0Var.setColorFilter(porterDuffColorFilter);
            vg0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
            vg0Var.invalidate();
            this.n.setTextColor(f3);
        }
    }

    @Override // ypd
    public final void updateColors() {
        b(true, this.r);
        boolean z = this.d;
        bqd bqdVar = this.b;
        int q1 = z ? fqd.q1(0.1f, fqd.u0(fqd.xi, bqdVar)) : fqd.u0(fqd.c6, bqdVar);
        int i = this.c;
        setBackground(fqd.W(q1, i, i));
    }
}
