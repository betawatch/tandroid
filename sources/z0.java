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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class z0 extends FrameLayout implements tqb {
    public final int a;
    public final wqb b;
    public int c;
    public boolean d;
    public TL_aicompose.AiComposeTone e;
    public boolean f;
    public final df0 h;
    public final TextView n;
    public float r;

    public z0(int i, wqb wqbVar, Context context) {
        super(context);
        this.d = true;
        this.a = i;
        this.b = wqbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        addView(linearLayout, dve.d(-2, -2.0f, 17, 0.0f, 2.0f, 0.0f, 2.0f));
        df0 df0Var = new df0(context);
        this.h = df0Var;
        op7.i(df0Var);
        linearLayout.addView(df0Var, dve.t(24, 24, 49, 0, 4, 0, 0));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        textView.setSingleLine();
        linearLayout.addView(textView, dve.t(-2, -2, 49, 0, 2, 0, 0));
        s1f.b(this, 0.05f, 1.5f);
        b(true, 0.0f);
    }

    public final void a(String str, CharSequence charSequence, Long l) {
        int i;
        this.f = true;
        df0 df0Var = this.h;
        df0Var.setColorFilter(null);
        df0Var.setImageDrawable(uw3.g(str));
        this.n.setText(charSequence);
        int i2 = this.a;
        byte b = 0;
        if (ConnectionsManager.getInstance(i2).isTestBackend()) {
            i = 0;
            while (i < 4) {
                if (aec.h(i).o() && !ConnectionsManager.getInstance(i).isTestBackend()) {
                    break;
                } else {
                    i++;
                }
            }
        }
        i = i2;
        if (l != null) {
            df0Var.setAnimatedEmojiDrawable(new wm(9, i2, l.longValue()));
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
            iu6.d0(i).m0(tL_inputStickerSetShortName, null, false, false, new y0(this, str, b));
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.Fi));
        hashSet.add(Integer.valueOf(brb.i6));
    }

    public final void b(boolean z, float f) {
        if (z || Math.abs(f - this.r) >= 0.01f) {
            this.r = f;
            int i = brb.G6;
            wqb wqbVar = this.b;
            int v0 = brb.v0(i, wqbVar);
            int i2 = brb.Fi;
            int f2 = co2.f(f, v0, brb.v0(i2, wqbVar));
            int f3 = co2.f(f, brb.v0(i, wqbVar), brb.v0(i2, wqbVar));
            PorterDuffColorFilter porterDuffColorFilter = !this.f ? new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN) : null;
            df0 df0Var = this.h;
            df0Var.setColorFilter(porterDuffColorFilter);
            df0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
            df0Var.invalidate();
            this.n.setTextColor(f3);
        }
    }

    @Override // tqb
    public final void updateColors() {
        b(true, this.r);
        boolean z = this.d;
        wqb wqbVar = this.b;
        int p1 = z ? brb.p1(0.1f, brb.v0(brb.Fi, wqbVar)) : brb.v0(brb.i6, wqbVar);
        int i = this.c;
        setBackground(brb.Y(p1, i, i));
    }
}
