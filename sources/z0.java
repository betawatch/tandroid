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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class z0 extends FrameLayout implements ptb {
    public final int a;
    public final stb b;
    public int c;
    public boolean d;
    public TL_aicompose.AiComposeTone e;
    public boolean f;
    public final bf0 h;
    public final TextView n;
    public float r;

    public z0(int i, stb stbVar, Context context) {
        super(context);
        this.d = true;
        this.a = i;
        this.b = stbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        addView(linearLayout, sye.d(-2, -2.0f, 17, 0.0f, 2.0f, 0.0f, 2.0f));
        bf0 bf0Var = new bf0(context);
        this.h = bf0Var;
        es7.i(bf0Var);
        linearLayout.addView(bf0Var, sye.t(24, 24, 49, 0, 4, 0, 0));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        textView.setSingleLine();
        linearLayout.addView(textView, sye.t(-2, -2, 49, 0, 2, 0, 0));
        d5f.b(this, 0.05f, 1.5f);
        b(true, 0.0f);
    }

    public final void a(String str, CharSequence charSequence, Long l) {
        int i;
        this.f = true;
        bf0 bf0Var = this.h;
        bf0Var.setColorFilter(null);
        bf0Var.setImageDrawable(tx3.g(str));
        this.n.setText(charSequence);
        int i2 = this.a;
        byte b = 0;
        if (ConnectionsManager.getInstance(i2).isTestBackend()) {
            i = 0;
            while (i < 4) {
                if (ygc.h(i).o() && !ConnectionsManager.getInstance(i).isTestBackend()) {
                    break;
                } else {
                    i++;
                }
            }
        }
        i = i2;
        if (l != null) {
            bf0Var.setAnimatedEmojiDrawable(new em(9, i2, l.longValue()));
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
            iw6.d0(i).m0(tL_inputStickerSetShortName, null, false, false, new y0(this, str, b));
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.Fi));
        hashSet.add(Integer.valueOf(wtb.i6));
    }

    public final void b(boolean z, float f) {
        if (z || Math.abs(f - this.r) >= 0.01f) {
            this.r = f;
            int i = wtb.G6;
            stb stbVar = this.b;
            int v0 = wtb.v0(i, stbVar);
            int i2 = wtb.Fi;
            int f2 = mo2.f(f, v0, wtb.v0(i2, stbVar));
            int f3 = mo2.f(f, wtb.v0(i, stbVar), wtb.v0(i2, stbVar));
            PorterDuffColorFilter porterDuffColorFilter = !this.f ? new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN) : null;
            bf0 bf0Var = this.h;
            bf0Var.setColorFilter(porterDuffColorFilter);
            bf0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
            bf0Var.invalidate();
            this.n.setTextColor(f3);
        }
    }

    @Override // ptb
    public final void updateColors() {
        b(true, this.r);
        boolean z = this.d;
        stb stbVar = this.b;
        int p1 = z ? wtb.p1(0.1f, wtb.v0(wtb.Fi, stbVar)) : wtb.v0(wtb.i6, stbVar);
        int i = this.c;
        setBackground(wtb.Y(p1, i, i));
    }
}
