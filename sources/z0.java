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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class z0 extends FrameLayout implements otb {
    public final int a;
    public final rtb b;
    public int c;
    public boolean d;
    public TL_aicompose.AiComposeTone e;
    public boolean f;
    public final af0 h;
    public final TextView n;
    public float r;

    public z0(int i, rtb rtbVar, Context context) {
        super(context);
        this.d = true;
        this.a = i;
        this.b = rtbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        addView(linearLayout, sye.d(-2, -2.0f, 17, 0.0f, 2.0f, 0.0f, 2.0f));
        af0 af0Var = new af0(context);
        this.h = af0Var;
        ds7.i(af0Var);
        linearLayout.addView(af0Var, sye.t(24, 24, 49, 0, 4, 0, 0));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTypeface(ol.o());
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
        af0 af0Var = this.h;
        af0Var.setColorFilter(null);
        af0Var.setImageDrawable(sx3.g(str));
        this.n.setText(charSequence);
        int i2 = this.a;
        byte b = 0;
        if (ConnectionsManager.getInstance(i2).isTestBackend()) {
            i = 0;
            while (i < 4) {
                if (xgc.h(i).o() && !ConnectionsManager.getInstance(i).isTestBackend()) {
                    break;
                } else {
                    i++;
                }
            }
        }
        i = i2;
        if (l != null) {
            af0Var.setAnimatedEmojiDrawable(new dm(9, i2, l.longValue()));
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
            gw6.d0(i).m0(tL_inputStickerSetShortName, null, false, false, new y0(this, str, b));
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.Fi));
        hashSet.add(Integer.valueOf(wtb.i6));
    }

    public final void b(boolean z, float f) {
        if (z || Math.abs(f - this.r) >= 0.01f) {
            this.r = f;
            int i = wtb.G6;
            rtb rtbVar = this.b;
            int v0 = wtb.v0(i, rtbVar);
            int i2 = wtb.Fi;
            int f2 = lo2.f(f, v0, wtb.v0(i2, rtbVar));
            int f3 = lo2.f(f, wtb.v0(i, rtbVar), wtb.v0(i2, rtbVar));
            PorterDuffColorFilter porterDuffColorFilter = !this.f ? new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN) : null;
            af0 af0Var = this.h;
            af0Var.setColorFilter(porterDuffColorFilter);
            af0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
            af0Var.invalidate();
            this.n.setTextColor(f3);
        }
    }

    @Override // otb
    public final void updateColors() {
        b(true, this.r);
        boolean z = this.d;
        rtb rtbVar = this.b;
        int p1 = z ? wtb.p1(0.1f, wtb.v0(wtb.Fi, rtbVar)) : wtb.v0(wtb.i6, rtbVar);
        int i = this.c;
        setBackground(wtb.Y(p1, i, i));
    }
}
