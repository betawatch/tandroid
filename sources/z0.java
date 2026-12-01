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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class z0 extends FrameLayout implements vsb {
    public final int a;
    public final ysb b;
    public int c;
    public boolean d;
    public TL_aicompose.AiComposeTone e;
    public boolean f;
    public final ne0 h;
    public final TextView n;
    public float r;

    public z0(int i, ysb ysbVar, Context context) {
        super(context);
        this.d = true;
        this.a = i;
        this.b = ysbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        addView(linearLayout, uxe.d(-2, -2.0f, 17, 0.0f, 2.0f, 0.0f, 2.0f));
        ne0 ne0Var = new ne0(context);
        this.h = ne0Var;
        nr7.i(ne0Var);
        linearLayout.addView(ne0Var, uxe.t(24, 24, 49, 0, 4, 0, 0));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        textView.setSingleLine();
        linearLayout.addView(textView, uxe.t(-2, -2, 49, 0, 2, 0, 0));
        f4f.b(this, 0.05f, 1.5f);
        b(true, 0.0f);
    }

    public final void a(String str, CharSequence charSequence, Long l) {
        int i;
        this.f = true;
        ne0 ne0Var = this.h;
        ne0Var.setColorFilter(null);
        ne0Var.setImageDrawable(zw3.g(str));
        this.n.setText(charSequence);
        int i2 = this.a;
        byte b = 0;
        if (ConnectionsManager.getInstance(i2).isTestBackend()) {
            i = 0;
            while (i < 4) {
                if (bgc.h(i).o() && !ConnectionsManager.getInstance(i).isTestBackend()) {
                    break;
                } else {
                    i++;
                }
            }
        }
        i = i2;
        if (l != null) {
            ne0Var.setAnimatedEmojiDrawable(new vl(9, i2, l.longValue()));
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
            ov6.d0(i).m0(tL_inputStickerSetShortName, null, false, false, new y0(this, str, b));
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.Fi));
        hashSet.add(Integer.valueOf(ctb.i6));
    }

    public final void b(boolean z, float f) {
        if (z || Math.abs(f - this.r) >= 0.01f) {
            this.r = f;
            int i = ctb.G6;
            ysb ysbVar = this.b;
            int v0 = ctb.v0(i, ysbVar);
            int i2 = ctb.Fi;
            int f2 = yn2.f(f, v0, ctb.v0(i2, ysbVar));
            int f3 = yn2.f(f, ctb.v0(i, ysbVar), ctb.v0(i2, ysbVar));
            PorterDuffColorFilter porterDuffColorFilter = !this.f ? new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN) : null;
            ne0 ne0Var = this.h;
            ne0Var.setColorFilter(porterDuffColorFilter);
            ne0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
            ne0Var.invalidate();
            this.n.setTextColor(f3);
        }
    }

    @Override // vsb
    public final void updateColors() {
        b(true, this.r);
        boolean z = this.d;
        ysb ysbVar = this.b;
        int p1 = z ? ctb.p1(0.1f, ctb.v0(ctb.Fi, ysbVar)) : ctb.v0(ctb.i6, ysbVar);
        int i = this.c;
        setBackground(ctb.Y(p1, i, i));
    }
}
