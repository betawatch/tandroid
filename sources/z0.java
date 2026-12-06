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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class z0 extends FrameLayout implements kvb {
    public final int a;
    public final nvb b;
    public int c;
    public boolean d;
    public TL_aicompose.AiComposeTone e;
    public boolean f;
    public final gf0 h;
    public final TextView n;
    public float r;

    public z0(int i, nvb nvbVar, Context context) {
        super(context);
        this.d = true;
        this.a = i;
        this.b = nvbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        addView(linearLayout, n0f.d(-2, -2.0f, 17, 0.0f, 2.0f, 0.0f, 2.0f));
        gf0 gf0Var = new gf0(context);
        this.h = gf0Var;
        yt7.i(gf0Var);
        linearLayout.addView(gf0Var, n0f.t(24, 24, 49, 0, 4, 0, 0));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTypeface(ul.o());
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        textView.setSingleLine();
        linearLayout.addView(textView, n0f.t(-2, -2, 49, 0, 2, 0, 0));
        b7f.b(this, 0.05f, 1.5f);
        b(true, 0.0f);
    }

    public final void a(String str, CharSequence charSequence, Long l) {
        int i;
        this.f = true;
        gf0 gf0Var = this.h;
        gf0Var.setColorFilter(null);
        gf0Var.setImageDrawable(yx3.g(str));
        this.n.setText(charSequence);
        int i2 = this.a;
        byte b = 0;
        if (ConnectionsManager.getInstance(i2).isTestBackend()) {
            i = 0;
            while (i < 4) {
                if (uic.h(i).o() && !ConnectionsManager.getInstance(i).isTestBackend()) {
                    break;
                } else {
                    i++;
                }
            }
        }
        i = i2;
        if (l != null) {
            gf0Var.setAnimatedEmojiDrawable(new jm(9, i2, l.longValue()));
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
            yw6.d0(i).m0(tL_inputStickerSetShortName, null, false, false, new y0(this, str, b));
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.Di));
        hashSet.add(Integer.valueOf(svb.i6));
    }

    public final void b(boolean z, float f) {
        if (z || Math.abs(f - this.r) >= 0.01f) {
            this.r = f;
            int i = svb.G6;
            nvb nvbVar = this.b;
            int w0 = svb.w0(i, nvbVar);
            int i2 = svb.Di;
            int f2 = qo2.f(f, w0, svb.w0(i2, nvbVar));
            int f3 = qo2.f(f, svb.w0(i, nvbVar), svb.w0(i2, nvbVar));
            PorterDuffColorFilter porterDuffColorFilter = !this.f ? new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN) : null;
            gf0 gf0Var = this.h;
            gf0Var.setColorFilter(porterDuffColorFilter);
            gf0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
            gf0Var.invalidate();
            this.n.setTextColor(f3);
        }
    }

    @Override // kvb
    public final void updateColors() {
        b(true, this.r);
        boolean z = this.d;
        nvb nvbVar = this.b;
        int r1 = z ? svb.r1(0.1f, svb.w0(svb.Di, nvbVar)) : svb.w0(svb.i6, nvbVar);
        int i = this.c;
        setBackground(svb.Y(r1, i, i));
    }
}
